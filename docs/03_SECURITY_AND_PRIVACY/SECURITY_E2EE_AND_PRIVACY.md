# Pik Security, E2EE & Privacy Architecture

## 1. 8-Layer OWASP MASVS v2 L2 Foundation (`ADR-017` / `ADR-018`)
1. **Secure Storage**: Hardware-backed Android Keystore / StrongBox (`KeystoreCryptoManager`, fixed `[12-byte IV][ciphertext+tag]` payload), SQLCipher 4.6.1 (`EncryptedDatabaseFactory` + `MIGRATION_1_2`), `SecureTokenStore` (DataStore + Keystore), `FLAG_SECURE` (`SecureScreenFlag.enable`), `SensitiveClipboardHelper`, `PiiLogRedactor` (redacts PII/tokens/sensitive query params while allowlisting `page`, `limit`, `sort`, `cursor`, `mode`).
2. **Cryptography**: Argon2id password hashing, AES-256-GCM per-attachment encryption (`AttachmentAesGcmCipher`) with explicit 96-bit `SecureRandom` nonce, AAD (`attachmentId|conversationId`), and Keystore key wrapping.
3. **Authentication**: Phone OTP, Email/Argon2id, Passkeys/FIDO2, Google Sign-In, `BiometricPromptAuthenticator` (Class 3), short-lived JWTs + rotating `token_family_id` refresh tokens.
4. **Network**: TLS 1.2/1.3 (`ConnectionSpec.MODERN_TLS`), `usesCleartextTraffic="false"`, `CertificatePinner` support, debug-only PII-redacting `HttpLoggingInterceptor`, zero embedded API keys in APK.
5. **Platform**: Least-privilege permissions, `allowBackup="false"`, `FileProvider` scoped cache paths, R8/ProGuard keeping `net.zetetic`, `tink`, `biometric`, `coil3`.
6. **Attack Resistance**: `GooglePlayIntegrityVerifier` (server-verified verdict, `BLOCKED` pending Cloud project number), distributed rate limiting (`RedisRestRateLimiter`), `StrictMode` in debug builds.

## 2. Signal E2EE & Hybrid Data Policy (`ADR-033`)
- **Protocol**: Signal `X3DH` / `PQXDH` + `Double Ratchet` (`libsignal-android` adapter boundary via `E2eeCipherProvider`; live AAR/key-server integration pending SDK/deployment).
- **Zero Plaintext Server Access**: `encrypted_messages` stores `ciphertext_b64` only; `ChatMessage.decryptedBody` is `@Transient` on-device only and `chat.mjs` rejects `plaintextBody`.

## 3. Threat Model & India DPDP Act 2023 (`TM-01`–`10`, `DPDP-01`–`07`)
- **Age Verification (`DPDP-02` / `GAP-002`)**: Self-declaration invalid under DPDP Rule 10; requires verifiable age assurance (DigiLocker/Yoti/Veriff — `BLOCKED` on vendor selection & legal review). Keep Age, Identity, and Photo verification strictly separate.
- **DSAR Export & Account Deletion (`GAP-PROD-006`)**: `DsarAccountLifecycleCoordinator` & `dsar.mjs` revoke sessions, purge private profiles/answers and `pulse_user_features`, replace shared memory author with `"Deleted Account"` Tombstone, and pseudonymise immutable financial ledgers with per-entry `pseudonym_id`.
- **Audit Retention**: `archive_old_security_audit_logs` moves audit logs older than 90 days to `security_audit_logs_archive`.
