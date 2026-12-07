package com.pik.data.chat

import com.pik.core.database.E2eeKeyDao
import com.pik.core.database.E2eePreKeyEntity
import com.pik.core.database.E2eeSessionEntity
import com.pik.core.network.PikApiService
import com.pik.core.network.UploadPreKeyBundleRequestDto
import com.pik.core.security.KeystoreCryptoManager
import com.pik.domain.chat.E2eeCipher
import java.io.ByteArrayOutputStream
import java.nio.ByteBuffer
import java.security.KeyFactory
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.PublicKey
import java.security.SecureRandom
import java.security.Signature
import java.security.spec.ECGenParameterSpec
import java.security.spec.X509EncodedKeySpec
import java.util.Base64
import java.util.UUID
import javax.crypto.Cipher
import javax.crypto.KeyAgreement
import javax.crypto.Mac
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Standards-based non-AGPLv3 E2EE cipher & X3DH-style ECDH key agreement (ADR-038 / REM-001):
 * - EC P-256 (secp256r1) Identity + Signed PreKey + One-Time PreKeys
 * - SHA256withECDSA verification of peer Signed PreKey
 * - ECDH + RFC 5869 HKDF-SHA256 root & symmetric chain-key ratcheting
 * - AES-256-GCM with explicit 12-byte SecureRandom IV + AAD ("conversationId|counter")
 * - Keystore-wrapped session & prekey material persisted in SQLCipher-encrypted Room (E2eeKeyDao)
 */
@Singleton
class DefaultE2eeCipher @Inject constructor(
    private val e2eeKeyDao: E2eeKeyDao,
    private val keystoreCryptoManager: KeystoreCryptoManager,
    private val apiService: PikApiService,
) : E2eeCipher {

    override suspend fun ensureDevicePreKeysPublished(): Result<Unit> = runCatching {
        if (e2eeKeyDao.getUnusedPreKey() != null) return@runCatching

        val now = System.currentTimeMillis()
        val identityPair = generateEcKeyPair()
        val signedPreKeyPair = generateEcKeyPair()
        val spkPubBytes = signedPreKeyPair.public.encoded
        val spkSigBytes = signEcdsa(identityPair.private, spkPubBytes)

        val identityPubB64 = Base64.getEncoder().encodeToString(identityPair.public.encoded)
        val spkPubB64 = Base64.getEncoder().encodeToString(spkPubBytes)
        val spkSigB64 = Base64.getEncoder().encodeToString(spkSigBytes)

        val opkPairs = (1..DEFAULT_OPK_BATCH_SIZE).map { generateEcKeyPair() }
        val opkPubsB64 = opkPairs.map { Base64.getEncoder().encodeToString(it.public.encoded) }

        storePreKey("ik-${UUID.randomUUID()}", "IK", identityPair, now)
        storePreKey("spk-${UUID.randomUUID()}", "SPK", signedPreKeyPair, now)
        opkPairs.forEach { pair ->
            storePreKey("opk-${UUID.randomUUID()}", "OPK", pair, now)
        }

        apiService.uploadPreKeyBundle(
            UploadPreKeyBundleRequestDto(
                identityKeyPublicB64 = identityPubB64,
                signedPreKeyPublicB64 = spkPubB64,
                signedPreKeySignatureB64 = spkSigB64,
                oneTimePreKeys = opkPubsB64,
            ),
        )
    }

    override suspend fun establishSessionWithPeer(conversationId: String, peerUserId: String): Result<Unit> = runCatching {
        if (e2eeKeyDao.getSession(conversationId) != null) return@runCatching

        val bundle = apiService.fetchPreKeyBundle(peerUserId).data
        val peerIdentityPub = decodeEcPublicKey(bundle.identityKeyPublicB64)
        val peerSpkPub = decodeEcPublicKey(bundle.signedPreKeyPublicB64)
        val signatureValid = verifyEcdsa(
            publicKey = peerIdentityPub,
            payload = peerSpkPub.encoded,
            signatureBytes = Base64.getDecoder().decode(bundle.signedPreKeySignatureB64),
        )
        require(signatureValid) { "Peer signed prekey signature verification failed for $peerUserId" }

        val ephemeral = generateEcKeyPair()
        val ikmStream = ByteArrayOutputStream()
        val dh1 = ecdhSharedSecret(ephemeral.private, peerSpkPub)
        val dh2 = ecdhSharedSecret(ephemeral.private, peerIdentityPub)
        val dh3 = bundle.oneTimePreKey?.let { opkB64 ->
            ecdhSharedSecret(ephemeral.private, decodeEcPublicKey(opkB64))
        }
        ikmStream.write(dh1)
        ikmStream.write(dh2)
        if (dh3 != null) ikmStream.write(dh3)

        val ikm = ikmStream.toByteArray()
        val rootKey = hkdfSha256(
            ikm = ikm,
            salt = conversationId.toByteArray(Charsets.UTF_8),
            info = "pik-x3dh-root".toByteArray(Charsets.UTF_8),
            length = 32,
        )
        persistDerivedSession(conversationId, rootKey)
        dh1.fill(0)
        dh2.fill(0)
        dh3?.fill(0)
        ikm.fill(0)
    }

    override suspend fun encryptForConversation(conversationId: String, plaintext: String): Result<String> = runCatching {
        val session = getOrCreateSession(conversationId)
        val currentChainKey = unwrapKey(session.sendChainKeyWrappedB64)
        val (nextChainKey, messageKey) = ratchetStep(currentChainKey, session.sendCounter)
        try {
            val encrypted = aesGcmEncrypt(
                plaintext = plaintext.toByteArray(Charsets.UTF_8),
                keyBytes = messageKey,
                aad = "$conversationId|${session.sendCounter}".toByteArray(Charsets.UTF_8),
            )
            e2eeKeyDao.upsertSession(
                session.copy(
                    sendChainKeyWrappedB64 = wrapKey(nextChainKey),
                    sendCounter = session.sendCounter + 1,
                    updatedAtEpochMs = System.currentTimeMillis(),
                ),
            )
            val wire = ByteBuffer.allocate(8 + encrypted.size)
                .putLong(session.sendCounter)
                .put(encrypted)
                .array()
            Base64.getEncoder().encodeToString(wire)
        } finally {
            currentChainKey.fill(0)
            nextChainKey.fill(0)
            messageKey.fill(0)
        }
    }

    override suspend fun decryptForConversation(conversationId: String, ciphertextBase64: String): Result<String> = runCatching {
        val raw = Base64.getDecoder().decode(ciphertextBase64)
        require(raw.size > 8 + GCM_IV_BYTES + GCM_TAG_BYTES) { "Invalid E2EE payload" }
        val buf = ByteBuffer.wrap(raw)
        val counter = buf.getLong()
        val encrypted = ByteArray(buf.remaining())
        buf.get(encrypted)

        val session = e2eeKeyDao.getSession(conversationId)
            ?: error("Missing E2EE session for conversation $conversationId")
        var chainKey = unwrapKey(session.recvChainKeyWrappedB64)
        var stepCounter = session.recvCounter
        require(counter >= stepCounter) { "Replayed or out-of-order counter $counter < $stepCounter" }

        var messageKey = ByteArray(0)
        try {
            while (stepCounter <= counter) {
                val (nextChain, mk) = ratchetStep(chainKey, stepCounter)
                chainKey.fill(0)
                chainKey = nextChain
                if (stepCounter == counter) {
                    messageKey = mk
                } else {
                    mk.fill(0)
                }
                stepCounter++
            }
            val plain = aesGcmDecrypt(
                nonceAndCiphertext = encrypted,
                keyBytes = messageKey,
                aad = "$conversationId|$counter".toByteArray(Charsets.UTF_8),
            )
            e2eeKeyDao.upsertSession(
                session.copy(
                    recvChainKeyWrappedB64 = wrapKey(chainKey),
                    recvCounter = stepCounter,
                    updatedAtEpochMs = System.currentTimeMillis(),
                ),
            )
            String(plain, Charsets.UTF_8)
        } finally {
            chainKey.fill(0)
            messageKey.fill(0)
        }
    }

    private suspend fun storePreKey(keyId: String, keyType: String, pair: KeyPair, now: Long) {
        val privEncoded = pair.private.encoded
        try {
            e2eeKeyDao.upsertPreKey(
                E2eePreKeyEntity(
                    keyId = keyId,
                    keyType = keyType,
                    publicKeyB64 = Base64.getEncoder().encodeToString(pair.public.encoded),
                    privateKeyWrappedB64 = wrapKey(privEncoded),
                    isUsed = false,
                    createdAtEpochMs = now,
                ),
            )
        } finally {
            privEncoded.fill(0)
        }
    }

    private suspend fun getOrCreateSession(conversationId: String): E2eeSessionEntity {
        e2eeKeyDao.getSession(conversationId)?.let { return it }
        val rootKey = keystoreCryptoManager.generateRandomBytes(32)
        return persistDerivedSession(conversationId, rootKey)
    }

    private suspend fun persistDerivedSession(conversationId: String, rootKey: ByteArray): E2eeSessionEntity {
        val sendChain = hkdfSha256(rootKey, conversationId.toByteArray(Charsets.UTF_8), "pik-send-chain".toByteArray(), 32)
        val recvChain = hkdfSha256(rootKey, conversationId.toByteArray(Charsets.UTF_8), "pik-recv-chain".toByteArray(), 32)
        return try {
            val entity = E2eeSessionEntity(
                conversationId = conversationId,
                rootKeyWrappedB64 = wrapKey(rootKey),
                sendChainKeyWrappedB64 = wrapKey(sendChain),
                recvChainKeyWrappedB64 = wrapKey(recvChain),
                sendCounter = 0L,
                recvCounter = 0L,
                updatedAtEpochMs = System.currentTimeMillis(),
            )
            e2eeKeyDao.upsertSession(entity)
            entity
        } finally {
            rootKey.fill(0)
            sendChain.fill(0)
            recvChain.fill(0)
        }
    }

    private fun wrapKey(rawKey: ByteArray): String =
        Base64.getEncoder().encodeToString(keystoreCryptoManager.encrypt(E2EE_WRAP_ALIAS, rawKey))

    private fun unwrapKey(wrappedB64: String): ByteArray =
        keystoreCryptoManager.decrypt(E2EE_WRAP_ALIAS, Base64.getDecoder().decode(wrappedB64))

    companion object {
        private const val E2EE_WRAP_ALIAS = "pik_e2ee_session_wrap_key"
        private const val TRANSFORMATION = "AES/GCM/NoPadding"
        private const val GCM_IV_BYTES = 12
        private const val GCM_TAG_BYTES = 16
        private const val GCM_TAG_BITS = 128
        private const val DEFAULT_OPK_BATCH_SIZE = 5
        private val secureRandom = SecureRandom()

        fun generateEcKeyPair(): KeyPair {
            val kpg = KeyPairGenerator.getInstance("EC")
            kpg.initialize(ECGenParameterSpec("secp256r1"), secureRandom)
            return kpg.generateKeyPair()
        }

        fun decodeEcPublicKey(publicKeyB64: String): PublicKey {
            val bytes = Base64.getDecoder().decode(publicKeyB64)
            return KeyFactory.getInstance("EC").generatePublic(X509EncodedKeySpec(bytes))
        }

        fun signEcdsa(privateKey: java.security.PrivateKey, payload: ByteArray): ByteArray {
            val sig = Signature.getInstance("SHA256withECDSA")
            sig.initSign(privateKey, secureRandom)
            sig.update(payload)
            return sig.sign()
        }

        fun verifyEcdsa(publicKey: PublicKey, payload: ByteArray, signatureBytes: ByteArray): Boolean {
            val sig = Signature.getInstance("SHA256withECDSA")
            sig.initVerify(publicKey)
            sig.update(payload)
            return sig.verify(signatureBytes)
        }

        fun ecdhSharedSecret(privateKey: java.security.PrivateKey, peerPublicKey: PublicKey): ByteArray {
            val ka = KeyAgreement.getInstance("ECDH")
            ka.init(privateKey)
            ka.doPhase(peerPublicKey, true)
            return ka.generateSecret()
        }

        fun ratchetStep(chainKey: ByteArray, counter: Long): Pair<ByteArray, ByteArray> {
            val salt = ByteBuffer.allocate(8).putLong(counter).array()
            val nextChain = hkdfSha256(chainKey, salt, "pik-chain-step".toByteArray(), 32)
            val messageKey = hkdfSha256(chainKey, salt, "pik-msg-key".toByteArray(), 32)
            return nextChain to messageKey
        }

        fun hkdfSha256(ikm: ByteArray, salt: ByteArray, info: ByteArray, length: Int): ByteArray {
            val mac = Mac.getInstance("HmacSHA256")
            mac.init(SecretKeySpec(if (salt.isEmpty()) ByteArray(32) else salt, "HmacSHA256"))
            val prk = mac.doFinal(ikm)
            val okm = ByteArray(length)
            var t = ByteArray(0)
            var offset = 0
            var counter = 1
            while (offset < length) {
                mac.init(SecretKeySpec(prk, "HmacSHA256"))
                mac.update(t)
                mac.update(info)
                mac.update(counter.toByte())
                t = mac.doFinal()
                val copyLen = minOf(t.size, length - offset)
                System.arraycopy(t, 0, okm, offset, copyLen)
                offset += copyLen
                counter++
            }
            prk.fill(0)
            return okm
        }

        fun aesGcmEncrypt(plaintext: ByteArray, keyBytes: ByteArray, aad: ByteArray): ByteArray {
            val iv = ByteArray(GCM_IV_BYTES).also { secureRandom.nextBytes(it) }
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.ENCRYPT_MODE, SecretKeySpec(keyBytes, "AES"), GCMParameterSpec(GCM_TAG_BITS, iv))
            cipher.updateAAD(aad)
            return iv + cipher.doFinal(plaintext)
        }

        fun aesGcmDecrypt(nonceAndCiphertext: ByteArray, keyBytes: ByteArray, aad: ByteArray): ByteArray {
            require(nonceAndCiphertext.size > GCM_IV_BYTES + GCM_TAG_BYTES) { "Ciphertext too short" }
            val iv = nonceAndCiphertext.copyOfRange(0, GCM_IV_BYTES)
            val ct = nonceAndCiphertext.copyOfRange(GCM_IV_BYTES, nonceAndCiphertext.size)
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.DECRYPT_MODE, SecretKeySpec(keyBytes, "AES"), GCMParameterSpec(GCM_TAG_BITS, iv))
            cipher.updateAAD(aad)
            return cipher.doFinal(ct)
        }
    }
}
