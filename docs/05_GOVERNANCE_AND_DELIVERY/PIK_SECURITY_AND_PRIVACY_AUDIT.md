# PIK — Security and Privacy Audit

- **Audit Date**: 2026-12-07
- **Target Commit**: `56f535e` (`main`)

---

## 1. Verified Security & Privacy Controls (Backend & Android)
- **Zero-Trust JWT & RBAC (`middleware.mjs`, `admin_ops.mjs`)**:
  - `verifySupabaseHs256Jwt` checks `alg === "HS256"`, `sub`, expiry, and uses `timingSafeEqual` on HMAC signature (`middleware.mjs:22-50`).
  - `auth.mjs` hashes passwords with per-user 16-byte random salt + `scryptSync(..., 64)` (`auth.mjs:15-24`) and fails closed on unconfigured OTP providers (`UNCONFIGURED`, no fake OTP bypass).
- **Rate Limiting & Input Validation (`middleware.mjs`, `pg_adapter.mjs`)**:
  - `SlidingWindowRateLimiter` and `RedisRestRateLimiter` enforce per-user/route limits; `pg_adapter.mjs` validates domain/record schemas and uses parameterized SQL (`$1..$N`) + optimistic concurrency (`version`).
- **Age (`18+`) & Consent Gates**:
  - `auth.mjs` rejects underage registration (`403 UNDERAGE_RESTRICTED`); `discovery.mjs` enforces `DISCOVERY_DATING` DPDP consent before returning Dating candidates.
- **Financial Arithmetic & Gift Separation (`finance.mjs`, `FinancialLedgerEngine.kt`)**:
  - Uses exact decimal / integer minor-unit arithmetic (no floating-point), server-side expense lookup (`FIN-SEC-001` rejects client-supplied `req.body.expenses`), and excludes gifts from debt.
- **DSAR & Audit Integrity (`dsar.mjs`, `admin_ops.mjs`)**:
  - DSAR deletion awaits async external processors, retains `PENDING_RETRY` on partial failure, tombstones shared memories, and pseudonymises active financial ledgers.
- **No AI Chatbots / No PII Console Leaks**:
  - Zero LLM/AI chatbot endpoints (`ADR-039`); backend `console.log`/`console.error` only logs port/startup failure (`server.mjs:535,539`).

---

## 2. Security & Privacy Defects Found

### SEC-AUD-001 (`P0`): Certificate Pinning Disabled in `NetworkModule`
- **Location**: `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt:44-49`
- **Actual**: `provideOkHttpClient` passes `pinConfigs = emptyList()`, disabling `CertificatePinner` in release builds.
- **Recommended Fix**: Inject environment-specific SHA-256 SPKI pins for staging/production API hosts.

### SEC-AUD-002 (`P0`): Ephemeral Token Provider Used Instead of Keystore-Backed `SecureTokenStore`
- **Location**: `core/core-network/src/main/kotlin/com/pik/core/network/NetworkModule.kt:40`
- **Actual**: Uses `InMemoryAuthTokenProvider` rather than `SecureTokenStore`.
- **Recommended Fix**: Persist access/refresh tokens via `SecureTokenStore` (`EncryptedSharedPreferences` / Android Keystore) and expose through `AuthTokenProvider`.

### SEC-AUD-003 (`P1`): `ConsentCentreScreen` Consent Withdrawals & Blocks Not Persisted to Backend
- **Location**: `feature/safety/src/main/kotlin/com/pik/feature/safety/ConsentCentreScreen.kt:30-79`
- **Actual**: Blocking a user or withdrawing consent in `ConsentCentreScreen` only mutates local Compose state, so backend discovery/chat block enforcement is unaware of actions taken from this screen.
- **Recommended Fix**: Wire `ConsentCentreScreen` to `SafetyViewModel` (`DefaultSafetyRepository`).
