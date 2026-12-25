# Pik Security, E2EE & Privacy Architecture

## 1. 8-Layer OWASP MASVS v2 L2 Foundation (`ADR-017` / `ADR-018`)
1. **Secure Storage**: Hardware-backed Android Keystore / StrongBox (`KeystoreCryptoManager`, fixed `[12-byte IV][ciphertext+tag]` payload), SQLCipher 4.6.1 (`EncryptedDatabaseFactory` + Room v4 `MIGRATION_1_2`→`3_4`), `SecureTokenStore` (DataStore + Keystore), `FLAG_SECURE` (`SecureScreenFlag.enable`), `SensitiveClipboardHelper`, `PiiLogRedactor`.
2. **Cryptography**: Backend password hashing uses Node built-in `scryptSync` with per-user 16-byte random salt (`timingSafeEqual`; `Argon2id` remains future KDF upgrade option); AES-256-GCM per-attachment encryption (`AttachmentAesGcmCipher`) with explicit 96-bit `SecureRandom` nonce, AAD (`attachmentId|conversationId`), and Keystore key wrapping.
3. **Authentication**: Phone OTP, Email/Argon2id, Passkeys/FIDO2, Google Sign-In, `BiometricPromptAuthenticator` (Class 3), short-lived JWTs + rotating `token_family_id` refresh tokens.
4. **Network**: TLS 1.2/1.3 (`ConnectionSpec.MODERN_TLS`), `usesCleartextTraffic="false"`, `CertificatePinner` support, debug-only PII-redacting `HttpLoggingInterceptor`, zero embedded API keys in APK.
5. **Platform**: Least-privilege permissions, `allowBackup="false"`, `FileProvider` scoped cache paths, R8/ProGuard keeping `net.zetetic`, `tink`, `biometric`, `coil3`.
6. **Attack Resistance**: `GooglePlayIntegrityVerifier` (server-verified verdict, `BLOCKED` pending Cloud project number), distributed rate limiting (`RedisRestRateLimiter`), `StrictMode` in debug builds.

## 2. E2EE & Hybrid Data Policy (`ADR-033` / `ADR-038`)
- **Implemented Protocol (`DefaultE2eeCipher.kt`, non-AGPLv3 per `ADR-038`)**: EC P-256 (`secp256r1`) Identity + Signed PreKey + One-Time PreKeys, `SHA256withECDSA` signature verification, `ECDH` + RFC 5869 `HKDF-SHA256` root & symmetric chain-key ratcheting, and `AES-256-GCM` with explicit 12-byte `SecureRandom` IV + AAD (`conversationId|counter`). Keystore-wrapped session & prekey material persisted in SQLCipher Room (`E2eeKeyDao`). Server prekey directory exposed at `/api/v1/keys/prekeys` with atomic OPK pop. *(Note: `libsignal-android` remains deferred pending AGPLv3 commercial license decision; formal cryptographic review required before public launch.)*
- **Zero Plaintext Server Access**: `encrypted_messages` stores `ciphertext_b64` only; `ChatMessage.decryptedBody` is `@Transient` on-device only and `chat.mjs` rejects `plaintextBody`.

## 3. Threat Model & India DPDP Act 2023 (`TM-01`–`10`, `DPDP-01`–`07`)
- **Age Verification (`DPDP-02` / `GAP-002`)**: Self-declaration invalid under DPDP Rule 10; requires verifiable age assurance (DigiLocker/Yoti/Veriff — `BLOCKED` on vendor selection & legal review). Keep Age, Identity, and Photo verification strictly separate.
- **DSAR Export & Account Deletion (`GAP-PROD-006`)**: `DsarAccountLifecycleCoordinator` & `dsar.mjs` revoke sessions, purge private profiles/answers and `pulse_user_features`, replace shared memory author with `"Deleted Account"` Tombstone, and pseudonymise immutable financial ledgers with per-entry `pseudonym_id`.
- **Audit Retention**: `archive_old_security_audit_logs` moves audit logs older than 90 days to `security_audit_logs_archive`.
