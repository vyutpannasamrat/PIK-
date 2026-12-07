# PIK — Security and Privacy Final Report

- **Date**: 2026-12-07
- **Branch**: `main`

## Verified Controls
- **Zero-Trust Auth & Cryptography**: HS256 JWT verification with `timingSafeEqual` (`middleware.mjs`); per-user 16-byte random salt + `scryptSync(..., 64)` (`auth.mjs`); `TokenVault`-backed `PersistentAuthTokenProvider` (`SecureTokenStore` + `KeystoreCryptoManager`) with `Mutex` synchronization; `Authorization` and `Cookie` headers redacted in `HttpLoggingInterceptor`.
- **Network & TLS Hardening**: `cleartextTrafficPermitted="false"` (`network_security_config.xml`), `ConnectionSpec.MODERN_TLS` (TLS 1.2/1.3), `NetworkEnvironmentValidator` rejecting `.internal` hosts, non-HTTPS `staging`/`production` URLs, placeholder pins, and unpinned `staging`/`production` configs.
- **Privacy, Safety & Financial Integrity**: `18+` hard gate (`403 UNDERAGE_RESTRICTED`), `DISCOVERY_DATING` explicit consent, non-AI deterministic analytics (`ADR-039`), server-side `FIN-SEC-001` settlement validation, DSAR tombstones & pseudonymised ledgers.

## Unverified / Blocked Security Gates
- **Hardware Android Keystore on Physical Device**: **NOT TESTED** (`FakeTokenVault` used in JVM unit tests).
- **Verified Staging/Production TLS SPKI Pins**: **BLOCKED** pending provisioned API hostnames.
- **Independent OWASP MASVS v2 / MASTG Penetration Test**: **NOT EXECUTED** (never claimed as passed).
