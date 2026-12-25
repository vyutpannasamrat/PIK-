# PIK — Runtime Verification Report

- **Audit Date**: 2026-12-23
- **Host OS**: Windows (PowerShell 5.1)
- **Rule**: No runtime check is reported as passed unless actually executed in this environment.

---

## 1. Local & Live Environment Probe Results

| Service / Tool | Probe Executed | Actual Result | Classification |
|---|---|---|---|
| **Node.js Backend Test Suite** (`cd backend/api; npm test`) | Executed `2026-12-25` | `68 tests: 67 passed, 0 failed, 1 skipped` (`duration_ms 3176.7751`) — real ephemeral `127.0.0.1` HTTP servers, outbox drain RBAC, `server.shutdown()`, E2EE `CHAT_ATTACHMENT`, restart persistence, concurrency load test, cross-feature E2E | **VERIFIED (local Node runtime)** |
| **Upstash Redis REST** | Live probe (`2026-12-25`, credentials loaded from `.env`, never printed) | **`200 PONG`**; `RedisRestRateLimiter` **`r1=true, r2=true, r3=false`** | **VERIFIED (live external service)** |
| **Supabase REST API / PostgreSQL** | Live probe (`2026-12-25`) | `DATABASE_URL` TCP port `5432` **open**; Supabase REST `200 OK` with **`0` exposed tables/views** (`0001`–`0012` not applied) | **REACHABLE / UNMIGRATED (`BLOCKED`)** |
| **Live PostgreSQL (`DATABASE_URL` + `pg`)** | `node --test test/*.test.mjs` | `Live PostgreSQL disposable database integration test` **SKIPPED** (`pg` npm package not installed; unsafe against remote Supabase) | **ENVIRONMENT / DRIVER UNAVAILABLE** |
| **Docker Desktop / Local MinIO** | `docker info` + TCP probe (`2026-12-25`) | Linux engine pipe not running; port `9000` `ECONNREFUSED`; `S3_ACCESS_KEY_ID` / `S3_SECRET_ACCESS_KEY` empty | **BLOCKED (engine stopped & keys unset)** |
| **Android Emulator (`Medium_Phone_API_37.0`)** | Started emulator + `adb devices -l` (`2026-12-25`) | `ADBKEY=True`; **`emulator-5554 unauthorized transport_id:1`** (awaiting interactive Allow USB debugging dialog) | **BLOCKED (interactive ADB auth)** |
| **Android Gradle Build / Tests / Lint / R8** | `task-6464`: `testDebugUnitTest :app:assembleDebug :app:assembleRelease :app:bundleRelease` + `:app:lintDebug --no-parallel` | **PASS**: `93/93` tests (`52` XML files), **`0` lint errors / `96` warnings** (`MonochromeLauncherIcon=0`), fresh `release-artifacts/` copied & SHA-256 verified | **VERIFIED (off-device)** |

---

## 2. Failure & Recovery Scenarios Verified (`npm test`)

| Scenario | Test Coverage | Observed Behaviour |
|---|---|---|
| Storage unconfigured / outage | `cross_feature_integration.test.mjs`, `minio_media_turn.test.mjs` | Returns HTTP `503`; no temp-file fallback; no orphan `READY` metadata |
| Database / startup hydration failure | `postgres_integration.test.mjs` | `/api/v1/health` reports `503`; write failures / `VERSION_CONFLICT` propagate as `503` / `409` |
| Duplicate `POST` mutation | `http.test.mjs`, `cross_feature_integration.test.mjs` | Replays cached response with `x-idempotency-replayed: true` |
| Revoked / expired / tampered JWT | `api.test.mjs`, `cross_feature_integration.test.mjs` | Rejected with HTTP `401` (`SESSION_REVOKED` / invalid token) |
| Rate limit reached (sync & async Redis) | `http.test.mjs`, `api.test.mjs` | Returns HTTP `429` |
| Server restart mid-lifecycle | `core_connection_ecosystem_e2e.test.mjs`, `social_explore_grow_e2e.test.mjs`, `cross_feature_integration.test.mjs`, `resilience_backup_load.test.mjs` | Hydrates auth, chat, prekeys, social, matching, connections, DSAR deletion, support, finance cleanly across restarts |
| DSAR partial external processor failure | `dsar_privacy.test.mjs` | Preserves `PENDING_RETRY` and retries idempotently |
| Backup & restore drill | `resilience_backup_load.test.mjs` | Recovers persisted support and finance data |

---

## 3. Exact Limitations Preventing Live Mobile Runtime Verification

1. No authorized Android emulator or physical Android phone attached via `adb`.
2. Docker Desktop Linux engine stopped and MinIO credentials unset.
3. Remote Supabase database unmigrated (`0` tables), local `DATABASE_URL` unset, `pg` package uninstalled.
4. External pilot-deferred integrations (`SMS_OTP_*`, `KYC_PROVIDER_API_KEY`, `TURN_*`, `FCM_SERVICE_ACCOUNT_JSON_PATH`, release keystore).
