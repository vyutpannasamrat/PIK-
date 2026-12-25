# PIK — Security Integration Verification (OWASP MASVS v2 Mapping)

- **Audit Date**: 2026-12-23
- **Standard**: OWASP MASVS v2 (evidence-backed; **not** a substitute for an independent external MASTG penetration test)

---

## 1. MASVS Control-by-Control Evidence

| Category | Control | Actual Implementation | Verification Evidence | Status |
|---|---|---|---|---|
| **STORAGE** | Encrypted local DB | `EncryptedDatabaseFactory.kt` (Room + SQLCipher) + wrapped keys in `e2ee_sessions` / `e2ee_prekeys` | Code review + `93/93` unit tests (`task-6464`) | IMPLEMENTED & UNIT-TESTED |
| **STORAGE** | Encrypted token storage | `SecureTokenStore.kt` + `KeystoreCryptoManager.kt` (AES-256-GCM, explicit 12-byte IV via `GCMParameterSpec`) | `KeystoreCryptoManager` tests | IMPLEMENTED & UNIT-TESTED |
| **STORAGE** | No plaintext message body persisted | `ChatMessage.decryptedBody` marked `@Transient` (excluded from serialization/Room DAOs); backend stores ciphertext only | `chat.mjs` rejects plaintext (`api.test.mjs`), `DefaultE2eeCipherTest.kt` | PASS (unit + Node) |
| **STORAGE** | Sensitive backup exclusion | `data_extraction_rules.xml` & `file_paths.xml` | Manifest & XML inspection + `:app:lintDebug` | PASS (static) |
| **CRYPTO** | Non-AGPLv3 E2EE (`ADR-038`) | `DefaultE2eeCipher.kt` (ECDH P-256 + ECDSA + HKDF-SHA256 + AES-256-GCM), atomic server OPK consumption | `DefaultE2eeCipherTest.kt`, `chat_safety.test.mjs` (`E2EE prekey bundle upload and atomic one-time prekey consumption`) | PASS (unit + Node); **external crypto audit required** |
| **CRYPTO** | Attachment encryption | `AttachmentAesGcmCipher.kt` + `ExifMetadataStripper.kt` | Unit tests | PASS (unit); live `PickVisualMedia` wiring pending |
| **CRYPTO** | Password hashing | `node:crypto` `scryptSync` with per-user salt (NOT Argon2id — accurately documented in `SECURITY_E2EE_AND_PRIVACY.md`) | `auth_onboarding.test.mjs` | PASS (Node) |
| **AUTH** | HS256 JWT + active session check | `middleware.mjs` verifies signature with `timingSafeEqual`, checks `exp`, `server.mjs` `guardWithActiveSession` verifies `auth.isSessionActive(sid)` | `api.test.mjs` (`REM-035`), `cross_feature_integration.test.mjs` (post-delete `401`) | PASS (Node) |
| **AUTH** | Session revocation & refresh rotation | `DefaultAuthRepository` wired to `/api/v1/auth/sessions/revoke` without wiping current device when revoking others; server rotates refresh hashes | `DefaultAuthRepositoryTest.kt`, `auth_onboarding.test.mjs` | PASS (unit + Node) |
| **AUTH** | 18+ age gate & no fake KYC | Underage → `403 UNDERAGE_RESTRICTED`; `college_pilot` never marks unverified phone/age as verified; prod rejects `college_pilot` & missing SMS/KYC/TURN | `auth_onboarding.test.mjs`, `college_pilot.test.mjs`, `minio_media_turn.test.mjs` | PASS (Node) |
| **AUTHZ** | Zero client trust & IDOR prevention | `connection.mjs` ignores spoofed `bothConfirmed=true`; `finance.mjs` rejects client `req.body.expenses` & checks participant `403`; `media.mjs` checks owner/staff on cleanup; `discovery` overrides client `consents` & merges server `blocksByUserId`; `support.mjs` isolates internal staff notes | `security_idor_hardening.test.mjs`, `cross_feature_integration.test.mjs`, `eligibility_experiences.test.mjs`, `support.test.mjs` | PASS (Node) |
| **AUTHZ** | Database RLS | `61/61` tables across `0001`–`0012` have `ENABLE ROW LEVEL SECURITY` | Automated migration scan + `security_idor_hardening.test.mjs` | PASS (SQL static); live PG RLS pending migration apply |
| **NETWORK** | Security headers & CORS | `X-Content-Type-Options: nosniff`, `X-Frame-Options: DENY`, `Referrer-Policy: no-referrer`, `Cache-Control: no-store`, `Idempotency-Key` in CORS allow-headers | `server.mjs:61-72`, `http.test.mjs`, `security_idor_hardening.test.mjs` | PASS (Node) |
| **NETWORK** | TLS / pinning / cleartext policy | `network_security_config.xml` + `NetworkModule.kt` conditional SPKI pinning | `NetworkConfigRegressionTest.kt` | PASS (unit); prod SPKI pins await deploy domain |
| **NETWORK** | Abuse & rate control | `RedisRestRateLimiter` wired in `server.mjs` + `await` inside `withZeroTrustGuard`; cold-intro spam limit (`REM-052`); `ApiRequestGovernor` on Android | `http.test.mjs`, `api.test.mjs`, live Upstash `r1=true, r2=true, r3=false` | PASS (unit + Node + live Redis) |
| **PLATFORM** | Screenshot / recents leakage | `SecureScreenFlag.enable(this)` (`FLAG_SECURE`) in `MainActivity.onCreate()` | Code review (`MainActivity.kt:75`) | IMPLEMENTED (physical device screenshot check pending) |
| **PLATFORM** | Release obfuscation | `isMinifyEnabled = true`, `isShrinkResources = true`, `proguard-rules.pro` | `task-6464` R8 release APK & AAB build PASS (`0` lint errors) | PASS (unsigned; prod keystore external) |
| **PRIVACY** | Consent, blocks, deletion, audit chain | `consent_records`, bidirectional `isBlockedBetween` across 6 pillars, DSAR multi-store cascade, `admin_chained_audit_logs`, `PiiLogRedactor` | `cross_feature_integration.test.mjs`, `dsar_privacy.test.mjs`, `admin_ops.test.mjs` | PASS (Node) |
| **MEDIA** | Signed URLs & validation | HMAC-signed `?mediaId=...&uid=...&exp=...&sig=...`, MIME + magic bytes, 25 MiB limit, atomic byte-quota reservation, path traversal block, `503` on storage outage | `minio_media_turn.test.mjs`, `security_idor_hardening.test.mjs` | PASS (mocked HTTP); live MinIO blocked |
| **SECRETS** | Zero tracked secrets | `.env`, `backend/api/.env`, `pik.secrets.env`, `local.properties`, `app/google-services.json` gitignored | Final `git ls-files` scan scheduled at wrap-up | PASS (previous scans `0` matches; re-verified at close) |

---

## 2. Explicit Non-Claims & Remaining Security Blockers

- **NO external OWASP MASTG penetration test** has been executed.
- **NO formal independent cryptographic audit** of `DefaultE2eeCipher` (or `libsignal-android` AGPLv3 commercial licensing resolution) has occurred.
- **No CSAM/PhotoDNA or malware scanner** is configured (`csam_scan_status = 'NOT_CONFIGURED'`, `malware_scan_status = 'NOT_CONFIGURED'`).
- **Live Play Integrity** server-side verdict check, **production SPKI pins**, **release signing keystore**, and **live Supabase RLS negative tests** remain pending external infrastructure/credentials.
