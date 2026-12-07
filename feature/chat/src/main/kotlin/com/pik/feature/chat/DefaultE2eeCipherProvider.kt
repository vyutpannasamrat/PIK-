package com.pik.feature.chat

import com.pik.core.database.E2eeKeyDao
import com.pik.core.database.E2eeSessionEntity
import com.pik.core.security.KeystoreCryptoManager
import java.nio.ByteBuffer
import java.security.SecureRandom
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.Mac
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Standards-based non-AGPLv3 E2EE cipher provider (ADR-038 / REM-001):
 * - RFC 5869 HKDF-SHA256 symmetric chain-key ratcheting
 * - AES-256-GCM with explicit 12-byte SecureRandom IV + AAD ("conversationId|counter")
 * - Keystore-wrapped session keys persisted in SQLCipher-encrypted Room (E2eeKeyDao)
 */
@Singleton
class DefaultE2eeCipherProvider @Inject constructor(
    private val e2eeKeyDao: E2eeKeyDao,
    private val keystoreCryptoManager: KeystoreCryptoManager,
) : E2eeCipherProvider {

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

    private suspend fun getOrCreateSession(conversationId: String): E2eeSessionEntity {
        e2eeKeyDao.getSession(conversationId)?.let { return it }
        val rootKey = keystoreCryptoManager.generateRandomBytes(32)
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
        private val secureRandom = SecureRandom()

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
