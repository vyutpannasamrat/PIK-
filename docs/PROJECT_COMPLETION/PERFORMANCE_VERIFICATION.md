# PIK — Performance Verification Report

- **Audit Date**: 2026-12-23
- **Important Honesty Note**: Android startup/FPS/jank/memory budgets (`< 2 s` cold start, `60/90/120 Hz`, `0` ANRs) are **engineering targets** and have **NOT** yet been measured on representative physical hardware (`adb devices -l` empty; Macrobenchmark not run). Only measured local backend metrics and verified architectural optimizations are claimed below.

---

## 1. Measured Backend Performance (`npm test` on `2026-12-25`, Windows Host, Local Loopback)

| Benchmark | Workload | Measured Result |
|---|---|---|
| 50-Request Parallel Concurrency Load Test (`resilience_backup_load.test.mjs`) | 50 simultaneous HTTP requests | `totalMs=341.27`, **`avgMs=3.77`**, **`p95Ms=5.85`** |
| Multi-Account 20-Journey E2E (`e2e_20_journeys.test.mjs`) | `36` sequential HTTP requests across auth, profile, matching, chat, social, finance, DSAR | **`avgMs=18.60`**, `maxMs=124.24` |
| Full Backend Suite (68 tests incl. server starts, scrypt, restart drills, outbox drain) | 28 test files | `3176.78 ms` total |

*(Prior `2026-12-23` run alongside concurrent Gradle activity recorded `avgMs=9.58, p95Ms=30.77` on 50-req load test.)*

---

## 2. Implemented Performance & Request-Governance Architecture

### Android (`core-network`, `core-designsystem`, `app`)
- **High-refresh-rate display negotiation**: `MainActivity.preferHighRefreshRate()` (`MainActivity.kt:351-364`) selects the highest supported refresh mode matching current physical resolution on Android 11+ (`API 30+`).
- **Reduced motion compliance**: `rememberReduceMotion()` wired into `PikNavRoot` `NavHost` and `PikMainShell` `Crossfade` via `PikMotion`.
- **API Request Governance & Quota Protection**:
  - `ApiRequestGovernor.kt` — single-flight deduplication, idempotency keys, controlled retries (never infinite loops).
  - `RequestFlowController.kt` — debouncing, throttling, coroutine cancellation on obsolete calls.
- **Chat cursor pagination**: `DefaultChatRepository.getMessagesPage(beforeSeq, limit)` + `ChatThreadScreen` `Load earlier messages` button prevents loading unbounded chat history.
- **Release R8 shrinking**: `isMinifyEnabled = true`, `isShrinkResources = true` in `app/build.gradle.kts:22-23`.

### Backend (`backend/api/src/`)
- **HTTP response compression**: `sendJson` applies `gzipSync` for JSON payloads `>= 1024` bytes when client accepts `gzip`, setting `Vary: Accept-Encoding` (`server.mjs:58-70`).
- **Bounded collections & pagination**:
  - `realtime.mjs` ring buffer capped at `1,000` events with `limit`/`hasMore`.
  - `social.mjs` feed, stories, and group posts enforce `limit`/`offset`/`hasMore`.
  - `chat.mjs` supports `beforeSeq`/`limit`/`hasMore`.
- **Distributed rate limiting**: `RedisRestRateLimiter` auto-selected in `server.mjs:84-86` when Redis env vars exist, with async `allow()` awaited cleanly in `middleware.mjs`.
- **Atomic media quota reservation**: `pendingReservedBytesByUser` in `media.mjs` prevents parallel upload quota races before `await s3Storage.ensureBucketExists()`.
- **Request body cap**: `MAX_BODY_BYTES = 1_048_576` (`1 MiB`) in `server.mjs:29`.

---

## 3. Unmeasured Targets Requiring Physical Android Devices

| Metric | Target | Current Measurement |
|---|---|---|
| Cold startup | `< 2 s` | **NOT MEASURED** (no physical device / emulator) |
| Warm startup | `< 1 s` | **NOT MEASURED** |
| Frame rate / jank | `60 FPS` min / `90–120 Hz` | **NOT MEASURED** (Macrobenchmark + Perfetto pending) |
| UI interaction latency | `< 100 ms` feedback | **NOT MEASURED** |
| Memory growth / ANRs | Zero sustained leak / zero ANRs | **NOT MEASURED** |
| Production DB query latency & PgBouncer pool | Index scan under load | **NOT MEASURED** (remote Supabase unmigrated) |
