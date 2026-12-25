# PIK — Zero-Cost College Pilot Deployment & Deferral Guide

**Status**: Active for controlled non-production college pilot  
**Last Updated**: 2026-12-07

---

## 1. Environment Variable Reference

| Variable | College Pilot Value | Production Requirement | Purpose |
|---|---|---|---|
| `PIK_ENV` | `local` / `staging` | `production` | Runtime environment (`local`, `test`, `staging`, `production`) |
| `PIK_DEPLOYMENT_MODE` | `college_pilot` | `standard` (`college_pilot` forbidden) | Explicit deployment mode |
| `PIK_PILOT_ELIGIBILITY_PROCESS` | `college_email_allowlist_and_18plus_dob` | N/A | Required in `college_pilot` to confirm approved eligibility workflow |
| `PIK_PILOT_ALLOWLIST_DOMAINS` | e.g. `.edu,.ac.in` | Optional / empty | Restricts pilot registration to approved institutional domains |
| `PIK_ALLOW_PILOT_TEST_OTP` | `false` (or `true` in local pilot only) | Forbidden (`false` enforced) | Enables isolated non-SMS per-request random test OTP |
| `SMS_OTP_PROVIDER` | empty (`""`) | Required (e.g. `twilio`, `msg91`) | Paid SMS OTP vendor identifier |
| `SMS_OTP_API_KEY` | empty (`""`) | Required | Paid SMS OTP vendor API key |
| `KYC_PROVIDER_API_KEY` | empty (`""`) | Required | Paid KYC / 18+ age verification vendor API key |
| `S3_ENDPOINT` | `http://minio:9000` (Docker) or `http://127.0.0.1:9000` (host) | Cloud S3/R2 endpoint | S3-compatible object storage endpoint |
| `S3_BUCKET` | `pik-media` | Production bucket | Private media bucket name |
| `S3_ACCESS_KEY_ID` | MinIO root/access key (in `.env`) | Cloud S3 access key | S3 SigV4 access key (backend-only) |
| `S3_SECRET_ACCESS_KEY` | MinIO secret key (in `.env`) | Cloud S3 secret key | S3 SigV4 secret key (backend-only) |
| `TURN_SERVER_URL` | empty (`""`) | Required (`turns:...`) | WebRTC TURN relay server URL |
| `TURN_USERNAME` | empty (`""`) | Required | Ephemeral TURN username |
| `TURN_CREDENTIAL` | empty (`""`) | Required | Ephemeral TURN credential |

---

## 2. Authentication Architecture (College Pilot vs Production)

- **Active in College Pilot**: Email + password registration (`scrypt` salted hash), HS256 JWT access tokens (15 min TTL), rotating refresh tokens (14-day TTL with reuse family revocation), account lockout after failed attempts, session listing/revocation, and account deletion.
- **Deferred in College Pilot (`SMS_OTP_PROVIDER` / `SMS_OTP_API_KEY` empty)**:
  - `createSmsOtpProvider` (`backend/api/src/providers.mjs`) never calls any external SMS API and never returns a fake SMS delivery success.
  - `POST /api/v1/auth/otp/request` returns `503 OTP_DEFERRED_IN_COLLEGE_PILOT` by default.
  - If `PIK_ALLOW_PILOT_TEST_OTP=true` in non-production `college_pilot`, a random 6-digit per-request OTP (5-min TTL, max 5 attempts) can be issued locally and sets `phoneStatus = "PILOT_SELF_TESTED"` (`externallyVerified: false`). It **cannot** be enabled in production.
  - Android `DefaultAuthRepository` keeps `requestOtp` / `verifyOtp` honestly gated without fake success responses.

---

## 3. Identity & KYC Architecture

- **Provider Abstraction Preserved**: `createKycProvider` (`backend/api/src/providers.mjs`) and `AuthRepository.startAgeVerification()` / `getVerificationStatus()` preserve replaceable vendor boundaries.
- **Strict 18+ Enforcement Preserved**: `handleRegister` continues to reject `< 18` DOBs (`403 UNDERAGE_RESTRICTED`).
- **No Fake KYC Verification**: In `college_pilot`, `handleStartVerification` never calls paid KYC APIs, never sets `verificationStatus = "VERIFIED"`, and returns `kycVerified: false`, `deferred: true`, `ageVerificationType: "SELF_DECLARED_PILOT_ONLY"`.
- **Mode Isolation Preserved**: `DATING` and `CASUAL` modes remain gated on `ageEligible18Plus === true` (`user.verificationStatus === "VERIFIED"`) in `backend/api/src/profile.mjs`, so self-declared pilot users are restricted to `FRIENDS` mode unless an approved verification outcome is recorded.

---

## 4. College Pilot Deployment Instructions

1. Copy `.env.example` to `.env` (git-ignored) and set:
   ```env
   PIK_ENV=staging
   PIK_DEPLOYMENT_MODE=college_pilot
   PIK_PILOT_ELIGIBILITY_PROCESS=college_email_allowlist_and_18plus_dob
   PIK_PILOT_ALLOWLIST_DOMAINS=.edu,.ac.in
   SMS_OTP_PROVIDER=
   SMS_OTP_API_KEY=
   KYC_PROVIDER_API_KEY=
   ```
2. Provision `SUPABASE_URL`, `SUPABASE_SERVICE_ROLE_KEY`, `SUPABASE_JWT_SECRET`, and `REDIS_REST_URL` / `REDIS_REST_TOKEN` (if using distributed rate limiting).
3. Start the backend server (`node backend/api/src/server.mjs`) and verify `GET /api/v1/health` reports `"deploymentMode": "college_pilot"`, `"smsOtpStatus": "DEFERRED"`, and `"kycStatus": "DEFERRED"`.

---

## 5. Production Integration Prerequisites

Production startup (`PIK_ENV=production` or `NODE_ENV=production`) **fails closed** in `validateDeploymentConfig` if any of the following are violated:
1. `PIK_DEPLOYMENT_MODE` is `college_pilot` (`PRODUCTION_COLLEGE_PILOT_FORBIDDEN`).
2. `PIK_ALLOW_PILOT_TEST_OTP` is `true` (`PRODUCTION_TEST_AUTH_FORBIDDEN`).
3. `SMS_OTP_PROVIDER` / `SMS_OTP_API_KEY` are missing (`PRODUCTION_SMS_OTP_NOT_CONFIGURED`).
4. `KYC_PROVIDER_API_KEY` is missing (`PRODUCTION_KYC_NOT_CONFIGURED`).
5. `TURN_SERVER_URL` / `TURN_USERNAME` / `TURN_CREDENTIAL` are missing (`PRODUCTION_TURN_NOT_CONFIGURED`).
6. PostgreSQL / Supabase DB is unconfigured (`PRODUCTION_DB_NOT_CONFIGURED`).

---

## 6. Security Limitations & Accepted Pilot Restrictions

- **Self-declared age only**: Without a paid KYC vendor, 18+ age in `college_pilot` relies on DOB attestation + institutional email allowlist (`PIK_PILOT_ALLOWLIST_DOMAINS`). It is **not** independently verified.
- **No SMS phone ownership verification**: Phone numbers submitted during `college_pilot` remain `DEFERRED_COLLEGE_PILOT` (or `PILOT_SELF_TESTED` in local test OTP mode) and are never marked `VERIFIED`.
- **Dating & Casual modes blocked for unverified users**: Because self-declared DOB does not set `verificationStatus = "VERIFIED"`, `DATING` and `CASUAL` modes remain blocked unless independently verified.

---

## 7. Media Storage (MinIO) & Calls/TURN Architecture

### MinIO Object Storage (Active for College Pilot)
- **Docker Compose**: [docker-compose.yml](file:///C:/Users/vyutp/Downloads/pik/docker-compose.yml) defines `minio` (bound to `127.0.0.1:9000` / `127.0.0.1:9001`, persistent volume `pik_minio_data`), `minio-init` (initializes private `pik-media` bucket with `mc anonymous set none`), and `pik-api` (`S3_ENDPOINT=http://minio:9000`).
- **Backend S3 SigV4 Adapter**: [s3_storage.mjs](file:///C:/Users/vyutp/Downloads/pik/backend/api/src/s3_storage.mjs) + [media.mjs](file:///C:/Users/vyutp/Downloads/pik/backend/api/src/media.mjs) enforce private bucket access, owner/viewer authorization, 25 MiB max file size, binary magic-byte verification (JPEG/PNG/WebP/MP4), path-traversal rejection, HMAC-signed expiring URLs, and fail-closed `503 STORAGE_UNAVAILABLE` without falling back to temporary local disk.
- **Zero credentials in Android**: S3 credentials live strictly in backend `.env`; Android uploads/downloads only via authenticated `/api/v1/media/*` endpoints.

### Calls & WebRTC TURN (Deferred)
- **Deferred in College Pilot**: `TURN_SERVER_URL`, `TURN_USERNAME`, and `TURN_CREDENTIAL` remain empty (`turnStatus: "DEFERRED"`).
- **No Fake Call State**: [CallsViewModel.kt](file:///C:/Users/vyutp/Downloads/pik/feature/calls/src/main/kotlin/com/pik/feature/calls/CallsViewModel.kt) + [CallsScreen.kt](file:///C:/Users/vyutp/Downloads/pik/feature/calls/src/main/kotlin/com/pik/feature/calls/CallsScreen.kt) disable calling controls when `TurnConfigProvider.isTurnConfigured()` is `false` and never transition to `RINGING`/`CONNECTING`/`CONNECTED`.
- **Future Compatibility**: `TurnConfigProvider` in [WebRtcCallSignalling.kt](file:///C:/Users/vyutp/Downloads/pik/feature/calls/src/main/kotlin/com/pik/feature/calls/WebRtcCallSignalling.kt) supports injecting coturn/managed TURN servers (UDP/TCP/TLS + short-lived rotating credentials).

---

## 8. Status Matrix

| Capability | Status |
|---|---|
| `college_pilot` explicit config + production fail-closed guard | **Implemented & Tested** (`backend/api/test/college_pilot.test.mjs`) |
| Email + password auth, JWT rotation, 18+ DOB gate, consents, moderation, E2EE | **Implemented & Tested** |
| Provider-independent `createSmsOtpProvider` & `createKycProvider` abstractions | **Implemented & Tested** |
| Local MinIO S3-compatible media storage (`pik-media`, SigV4, magic-byte & auth checks) | **Implemented & Tested** (mocked S3 HTTP in `minio_media_turn.test.mjs`; live Docker MinIO ready via `docker-compose.yml`) |
| Live paid SMS OTP delivery | **Deferred** (Zero-cost pilot) / **Blocked** on vendor credentials for Production |
| Live paid KYC / government ID 18+ verification | **Deferred** (Zero-cost pilot) / **Blocked** on vendor credentials for Production |
| TURN relay & live audio/video WebRTC calling | **Deferred** (Zero-cost pilot) / **Blocked** on coturn/TURN provisioning for Production |
| Production launch readiness | **Not Production-Ready** while `college_pilot` or deferred credentials apply |

---

## 9. Windows PowerShell Runbook

```powershell
# 1. Start local MinIO + API (requires Docker Desktop running + S3 keys in .env)
docker compose up -d minio minio-init

# 2. Start backend directly on Windows (load git-ignored backend/api/.env)
Set-Location backend/api
Get-Content .env | ForEach-Object { if ($_ -match '^([^#=]+)=(.*)$') { [Environment]::SetEnvironmentVariable($matches[1].Trim(), $matches[2].Trim(), 'Process') } }
node src/server.mjs

# 3. Apply SQL migrations 0001–0011 to Supabase/PostgreSQL (requires psql)
Get-ChildItem backend/supabase/migrations/*.sql | Where-Object { $_.Name -notmatch 'rollback' } | Sort-Object Name | ForEach-Object { psql $env:DATABASE_URL -v ON_ERROR_STOP=1 -f $_.FullName }

# 4. Run backend tests
Set-Location backend/api; npm test

# 5. Run Android tests, lint, debug APK, unsigned release APK, and AAB
.\gradlew.bat testDebugUnitTest --stacktrace
.\gradlew.bat lintDebug
.\gradlew.bat assembleDebug assembleRelease bundleRelease --stacktrace

# 6. Start emulator, install debug APK, and inspect logs
& "$env:LOCALAPPDATA\Android\Sdk\emulator\emulator.exe" -avd Medium_Phone_API_37.0 -no-snapshot-load
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" devices -l
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r app/build/outputs/apk/debug/app-debug.apk
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell am start -n com.pik.app/.MainActivity
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" logcat -s AndroidRuntime:E Pik:D
```
