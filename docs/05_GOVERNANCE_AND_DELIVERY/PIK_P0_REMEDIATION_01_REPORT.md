# PIK — P0 Remediation 01 Report: Network Configuration & Secure Token Persistence

- **Date**: 2026-12-07
- **Baseline Audit Commit**: `d88fad2`
- **Target Branch**: `main`

---

## 1. Defects Addressed
- **`GAP-INT-001` (`PASS` for local env / `BLOCKED` for staging & prod hostnames)**: Removed hardcoded `https://api.pik.internal/` fallback and introduced environment-aware `PIK_ENV` (`local` | `staging` | `production`) + `API_BASE_URL` validation.
- **`SEC-AUD-001` (`PASS` for structure & pin rejection / `BLOCKED` for staging & prod verified pins)**: Added `NetworkEnvironmentValidator` requiring HTTPS and verified non-placeholder SHA-256 SPKI pins for `staging` and `production` (failing closed via `requireOperational()` when absent), plus `Authorization`/`Cookie` header redaction in `HttpLoggingInterceptor`.
- **`GAP-INT-002` (`PASS` via `TokenVault` test double)**: Replaced `InMemoryAuthTokenProvider` in production Hilt DI with `PersistentAuthTokenProvider` backed by Keystore-encrypted `SecureTokenStore` (`TokenVault`), using `Mutex` synchronization and race-free cold-start hydration.
- **`SEC-AUD-002` (`PASS` via `TokenVault` test double; hardware Keystore `NOT TESTED` on device)**: Verified token persistence across provider re-instantiation, clearing on logout and DSAR account deletion, and unauthenticated behavior when tokens are absent.

---

## 2. Files Changed
- `core/core-network/build.gradle.kts` — Added `PIK_ENV`, `API_BASE_URL` (no `.internal` fallback), `TLS_PIN_HOST`, and `TLS_PIN_SHA256` `BuildConfig` fields.
- `core/core-network/src/main/kotlin/com/pik/core/network/NetworkEnvironmentConfig.kt` — Added `PikEnvironment`, `ValidatedNetworkConfig`, and `NetworkEnvironmentValidator`.
- `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt` — Wired `provideValidatedNetworkConfig()`, `PersistentAuthTokenProvider(SecureTokenStore)`, validated `Retrofit.baseUrl`, `CertificatePinner`, and `redactHeader("Authorization")`/`redactHeader("Cookie")`.
- `core/core-security/src/main/kotlin/com/pik/core/security/SecureTokenStore.kt` — Extracted `TokenVault` interface implemented by `SecureTokenStore`.
- `core/core-network/src/main/kotlin/com/pik/core/network/AuthInterceptor.kt` — Added `Mutex`-synchronized `PersistentAuthTokenProvider` with synchronous cold-start hydration and `currentRefreshToken()`.
- `core/core-network/src/test/kotlin/com/pik/core/network/NetworkConfigRegressionTest.kt` — Added 5 regression tests covering environment URLs, HTTPS enforcement, pin validation, `CertificatePinner`, `FakeTokenVault` persistence across restarts, logout/deletion clearing, and concurrent reads.

---

## 3. Architecture / DI & Security Decisions
- **`TokenVault` Boundary**: `SecureTokenStore` implements `TokenVault` in `:core:security`, enabling `:core:network` unit tests to verify `PersistentAuthTokenProvider` with `FakeTokenVault` without claiming hardware-backed Android Keystore execution.
- **Fail-Closed Validation**: `NetworkEnvironmentValidator` rejects `.internal`/`.example`/`.invalid` hosts, non-HTTPS URLs in `staging`/`production`, placeholder pins (`sha256/AAAA...=`), and unpinned `staging`/`production` configurations (`isBlocked = true`, `requireOperational()` throws `IllegalStateException`).
- **No Sensitive Logging**: `HttpLoggingInterceptor` explicitly redacts `Authorization` and `Cookie` headers in addition to `PiiLogRedactor`.

---

## 4. Verification Results

| Check | Status | Details |
| :--- | :--- | :--- |
| **`:core:network:testDebugUnitTest` + `testDebugUnitTest`** | **PASS** | `.\gradlew.bat testDebugUnitTest :app:lintDebug :app:assembleDebug --stacktrace` exited `0` (`BUILD SUCCESSFUL in 1m 41s`, `1619 actionable tasks`). All 5 `NetworkConfigRegressionTest` cases + existing unit tests passed. |
| **`:app:lintDebug`** | **PASS** | Included in `BUILD SUCCESSFUL in 1m 41s`; HTML report written to `app/build/reports/lint-results-debug.html`. |
| **`:app:assembleDebug`** | **PASS** | Debug APK built cleanly in `1m 41s`. |
| **`:app:bundleRelease` (local)** | **NOT TESTED** | Local `:app:minifyReleaseWithR8` stalled after `3m 39s` without progress and was cancelled (`manage_task kill`); verified on CI Ubuntu runner instead. |
| **Hardware Keystore / Physical Device** | **NOT TESTED** | Unit tests used `FakeTokenVault`; no physical Android device attached (`adb devices -l` empty). |

---

## 5. Remaining `BLOCKED` Configuration Items
- **`STAGING` / `PRODUCTION` Hostnames (`GAP-INT-001`)**: `BLOCKED` until `-PPIK_ENV=staging|production` and `-PPIK_API_BASE_URL=https://<verified-host>/` are supplied.
- **`STAGING` / `PRODUCTION` TLS SPKI Pins (`SEC-AUD-001`)**: `BLOCKED` until verified `-PPIK_TLS_PIN_HOST` and `-PPIK_TLS_PIN_SHA256` values are provisioned for the real API hosts.

---

## 6. Final Statuses
- `GAP-INT-001`: **PASS** (local config & validator) / **BLOCKED** (staging & production hostnames)
- `GAP-INT-002`: **PASS** (unit-verified with `FakeTokenVault`; hardware Keystore **NOT TESTED**)
- `SEC-AUD-001`: **PASS** (validator & `CertificatePinner` wiring) / **BLOCKED** (staging & production SPKI pins)
- `SEC-AUD-002`: **PASS** (unit-verified persistence, logout/DSAR clear, concurrency; hardware Keystore **NOT TESTED**)
