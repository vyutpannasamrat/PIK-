# PIK — Execution Health & Recovery Log

Maintained per Final Mission Addendum §10. Tracks long-running operations, timeouts, failures, classifications, and recovery actions.

| Task ID | Command | Start (IST) | Expected | Actual | Timeout | Status | Classification | Recovery / Next Action |
|---|---|---|---|---|---|---|---|---|
| `task-5645` | Static scan `TODO/FIXME/NotImplemented/placeholder/onClick={}` | 20:55:57 | <30s | ~16s | 120s | DONE | OK | Case-insensitive `TODO` matched `toDomain()`; re-ran filtered scan (`task-5657`) |
| `task-5652` | Live Redis, Supabase REST & Postgres connectivity probe | 20:56:24 | <30s | ~16s | 30s | DONE | OK / ENV | Redis `200 PONG`; Supabase REST timed out at 8s, succeeded at 15s (`200 OK`, 0 tables); `pg` module not installed (`ERR_MODULE_NOT_FOUND`) |
| `task-5657` | Filtered main-source scan for empty handlers / TODO / FIXME | 20:56:45 | <30s | ~14s | 120s | DONE | OK | Caught `HomeFeedScreen.kt:75`, `ConnectionPortalScreen.kt:38`, `CallsScreen.kt:39` — all 3 fixed |
| `task-5695` | `cd backend/api; npm test` | 20:58:30 | <15s | ~4.4s | 120s | DONE | OK (`59` pass, `0` fail, `1` skip) | Skipped live PG test (`DATABASE_URL` unset in shell & `pg` absent) |
| `task-5696` | `.\gradlew.bat :feature:feed:testDebugUnitTest --stacktrace` | 20:58:30 | <180s | 95s | 180s | DONE | OK (`BUILD SUCCESSFUL`) | Passed |
| `task-5713` | Baseline repository file counts | 21:00:56 | <30s | ~32s | 120s | DONE | OK | `docs=42`, `ktMain=141`, `ktTest=50`, `backendSrc=30`, `backendTests=27`, `migrations=20` (+2 now = `22`), `workflows=1` |
| `redis-smoke` | Live `RedisRestRateLimiter` (`cap=2`, `5s TTL`) | 21:02:46 | <10s | ~3s | 30s | DONE | OK (`r1=true, r2=true, r3=false`) | Passed against live Upstash Redis |
| `backend-full` | `cd backend/api; npm test` (after `0011` RLS + `server.mjs` + `pg_repositories.mjs`) | 21:02:54 | <15s | 6.6s | 120s | DONE | OK (`60` pass, `0` fail, `1` skip) | Passed |
| `task-5770` | `.\gradlew.bat testDebugUnitTest lintDebug assembleDebug assembleRelease bundleRelease --stacktrace` | 21:02:54 | 5–12 min | 13m 4s | 900s | FAILED | CODE_DEFECT (`:app:lintDebug`) | Caught 1 lint error: `PikFirebaseMessagingService must extend android.app.Service [Instantiatable]` because `core-notifications` used `implementation` instead of `api` for `firebase-messaging`. All `testDebugUnitTest` & `:app:assembleDebug` (`44,386,881` bytes) passed. Fixed in `core/core-notifications/build.gradle.kts` (`api(libs.firebase.messaging)`). |
| `task-5810` | `.\gradlew.bat :app:lintDebug :app:assembleRelease :app:bundleRelease --stacktrace` | 21:16:43 | 5–10 min | 14m 35s | 600s initial | DONE | OK (`BUILD SUCCESSFUL`) | `:app:lintDebug` (0 errors), `:app:lintVitalRelease` (0 errors), `minifyReleaseWithR8`, `app-release-unsigned.apk` (`25,296,843` bytes), `app-release.aab` (`16,862,413` bytes) passed |
| `task-5785` | `cd backend/api; npm test` (after `connection.mjs` zero-trust + `0011` RLS + headers) | 21:04:29 | <15s | 7.4s | 120s | DONE | OK (`61` pass, `0` fail, `1` skip) | Passed; live PG skipped (`DATABASE_URL` unset in shell & `pg` absent) |
