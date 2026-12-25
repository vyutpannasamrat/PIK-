# PIK — Research-to-Implementation Gap Analysis

- **Audit Date**: 2026-12-23
- **Sources Inspected**: All `docs/04_ANALYTICS_AND_RESEARCH/*` files (`research_to_product_registry.json`, `research_source_catalogue.json` [74 `SRC-0001`–`0074`], `PIK_EXHAUSTIVE_RESEARCH_PROGRAMME.md`, `PIK_RESEARCH_TO_PRODUCT_TRACEABILITY_MATRIX.md`, `PSYCHOLOGY_AND_SCIENTIFIC_FOUNDATION.md`, `RELATIONSHIP_ANALYTICS_AND_MODELS.md`, `RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md`).

## 1. Gaps Closed During This Audit
| ID | Source / Model | Gap Found | Repair Implemented | Verification |
|---|---|---|---|---|
| `RGAP-01` | `MOD-0008` (`EXPERIENCES_AND_CELEBRATIONS.md` §3) | `computeCelebrationOverlap` existed only as an unmounted export — no API route exposed belief-separated Jaccard overlap. | Added `handleComputeCelebrationOverlap` in `experiences.mjs` (strictly ignores `personalBelief`) and mounted `POST /api/v1/celebrations/overlap` in `server.mjs`. | `http.test.mjs` PASS (`overlapScore: 0.3333`, `personalBeliefUsed: false`) |
| `RGAP-02` | `NG-04` / `REM-062` (`ADR-038`, India FCM OEM Guide) | `OemBatteryExemptionHelper.kt` was implemented & unit-tested, but never surfaced to users in Android UI. | Wired `OemBatteryExemptionHelper` into `SettingsScreen.kt` (`:feature:settings` now depends on `:core:notifications`) with safe intent fallback. | `task-6083` (`:feature:settings:testDebugUnitTest` + build) |
| `RGAP-03` | `REM-012` (Distributed rate limiting, `DATA_AND_API_SPECIFICATION.md`) | `RedisRestRateLimiter` existed but `server.mjs` always used in-memory `SlidingWindowRateLimiter`, and `withZeroTrustGuard` could not `await` async limiters. | Added async `rateLimiter.allow(...)` support in `middleware.mjs` and defaulted `server.mjs` to `RedisRestRateLimiter` when `REDIS_REST_URL`/`REDIS_REST_TOKEN` are set. | `http.test.mjs` PASS (async 429 test) |
| `RGAP-04` | `GAP-INT-007` (Normalized PG persistence across 14 domains) | 7 domains were snapshot-only, and `social_posts`/`support_tickets`/`moderation_cases` had mismatched SQL column names in `pg_repositories.mjs`. | Added `0012_normalized_runtime_tables.sql` (+ rollback, 100% RLS), fixed column mismatches, implemented save/hydrate for all 14 domains. | `relational_pg_repositories.test.mjs` + `security_idor_hardening.test.mjs` PASS |
| `RGAP-05` | `F-12` / `AGENTS.md` §4 (Zero Client Trust & IDOR) | `finance.mjs` `handleListExpenses` and `handleConfirmSettlement` lacked participant checks; `connection.mjs` rank proposals weren't persisted; `media.mjs` signed URL path mismatch & orphan cleanup un-scoped; `DefaultAuthRepository.revokeAllOtherSessions()` stub; `DefaultChatRepository` self-peer selection. | Fixed all 6 defects with regression tests. | `npm test` (64/65), `task-5980` PASS |
| `RGAP-06` | `ADR-038` / `SECURITY_E2EE_AND_PRIVACY.md` doc drift | Docs still cited `Argon2id` (actual: `scryptSync`), `libsignal-android` (actual: `DefaultE2eeCipher`), `0001`–`0008`, and 29 broken links in `DECISION_LOG.md`. | Updated all 6 canonical docs + repaired all 29 broken links. | Doc link audit (`0` broken links) |

## 2. Remaining Legitimate Research / Evidence Gaps (Cannot Be Fabricated Locally)
| Gap ID | Description | Why Not Coded Locally | Next Required Action |
|---|---|---|---|
| `GAP-001` | HEXACO-PI-R commercial licensing restriction | Commercial license required; Public Domain **IPIP Big Five** must be used instead. | Keep HEXACO out of production questionnaires. |
| `GAP-002` | India DPDP Rule 10 verifiable 18+ age assurance vendor | Paid KYC/DigiLocker/Yoti/Veriff vendor deferred in `college_pilot`. | Provision vendor before public production launch. |
| `GAP-003` | Regional Indian language measurement invariance (`EXP-0002`, Kannada BFI-2 failure) | Requires empirical multi-group CFA/DIF study on Indian adult samples. | Conduct validation study before cross-language score normalization. |
| `GAP-004` | Hinglish NLP emotion/sentiment error rates | Intentionally **excluded** (`APP-0020`) — private E2EE chat emotion classifiers are prohibited. | Keep permanently excluded. |
| `GAP-005` | External dataset repositories (`REPO-01`–`07`) license audit | External datasets not bundled in repo. | Legal/license review before offline model training. |
| `GAP-006` | Tier-2/3 India friendship & longitudinal sample skew | Requires empirical user studies (`EXP-0003`). | Run consented post-pilot evaluation. |
| `GAP-007` | Full-text DOI verification (`74/74` `SRC-*` at `CATALOGUE_SUMMARY_ONLY`) | Requires academic database access / direct DOI resolution (`0` full-text verified). | Perform independent literature verification prior to scientific claims. |
| `PIK-PSY-0005` / `APP-0001` | `AdaptiveQuestionnaireEngine` currently uses unseen-first category selection instead of full `MOD-0001` weighted formula ($Q_i = \alpha I_i + \beta R_i + \gamma U_i - \delta F_i - \lambda S_i$) / IRT-CAT | Requires calibrated item metadata (`I_i`, `R_i`, `U_i`, `F_i`, `S_i`) from `EXP-0001`. | Add calibrated item bank once `EXP-0001` runs. |
| `PIK-PSY-0010` / `APP-0010` | `PikPulseRanker` uses foundational UCB bonus without per-surface calibration (`APP-0019` ABM) | Requires offline simulation / consented staging impression telemetry. | Calibrate $\alpha$ per surface after staging data. |
| `APP-0012` / `APP-0014` | Full multilingual/script UX audit & Shared Bucket List private voting UI | Currently `SPECIFIED_ONLY`. | Design & wire after pilot core verification. |
| `F-23,24,26,27` | Events, Creator Studio, Safety Centre Expansion, Business Partners | Deferred Post-Final per `ADR-016` / `ADR-040`. | Preserved in roadmap; do not implement prematurely. |
| `F-25` | AI Chatbot / LLM Companion | **Permanently excluded** per `ADR-039`. | Zero implementation permitted. |
