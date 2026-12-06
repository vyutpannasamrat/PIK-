# PIK PREMA ISHQ KADAL — MASTER BUILD PLAN (STAGES & MODULES)

**Status**: Approved Build Blueprint (`v1.0`)  
**Rule**: No application code starts until **Stage 0 (`Prompt_80.md` GO Gate)** is satisfied (`ADR-026`). `F-23`–`F-27` remain **Post-Final (`FUTURE`)** per `ADR-016`.

---

## 1. Exact Module Architecture (`51` Total Code Modules)

### 1.1 Android Application — `34` Gradle Modules
| Group | Count | Exact Modules | Responsibility |
| :--- | :---: | :--- | :--- |
| **`app/`** | `1` | `:app` | Application entry, Hilt root, Navigation 3 host (6 tabs: `Home`, `Discover`, `Create`, `Inbox`, `Explore`, `You`), release R8/Play Integrity config |
| **`build-logic/`** | `1` | `:build-logic` | Convention plugins (Compose, Hilt, Room, Kotlin Serialization, Detekt/Lint, OWASP dependency checks) |
| **`core/`** | `9` | `:core:common`, `:core:designsystem`, `:core:database`, `:core:network`, `:core:security`, `:core:navigation`, `:core:analytics`, `:core:notifications`, `:core:testing` | Keystore/StrongBox crypto, `FLAG_SECURE`, Encrypted Room + FTS, TLS 1.2/1.3 + signed URLs, M3 custom tokens + 6-state UI components, Nav3 routes, redacting telemetry, 6-mode FCM/local notifications, test doubles |
| **`domain/` & `data/`** | `2` | `:domain`, `:data` | Shared domain contracts/events (preventing cross-feature DB coupling) & repository/sync coordinators |
| **`feature/`** | `21` | `:feature:authentication`, `:feature:onboarding`, `:feature:verification`, `:feature:profile`, `:feature:discovery`, `:feature:matching`, `:feature:social`, `:feature:feed`, `:feature:stories`, `:feature:chat`, `:feature:calls`, `:feature:connection`, `:feature:intelligence`, `:feature:expenses`, `:feature:gifts`, `:feature:recommendations`, `:feature:promises`, `:feature:selfcare`, `:feature:achievements`, `:feature:settings`, `:feature:safety` | Independently testable Clean Architecture + MVVM (`Presentation -> Domain -> Data`) vertical feature modules |
| **Total Android** | **`34`** | — | **Strict isolation**: One `feature/*` module never reads another feature's Room tables directly |

### 1.2 Backend Platform — `17` Modular Monolith Domains (Supabase / PostgreSQL)
Starts as a clean **modular monolith** on PostgreSQL (`PostGIS` + `pgvector` + `RLS` + `Transactional Outbox`), never 20 microservices:
1. `Identity` · 2. `Verification` · 3. `Profile` · 4. `Questionnaire` · 5. `Discovery` · 6. `Matching` · 7. `Messaging` · 8. `Media` · 9. `Social` · 10. `Connection` · 11. `Intelligence` · 12. `Financial` · 13. `Recommendations` (`Pik Pulse`) · 14. `Commitments` · 15. `Notification` · 16. `Safety` · 17. `Administration` (`Web RBAC`).

---

## 2. Six Sequential Build Stages (`Stage 0` + `P0`–`P4`)

```mermaid
flowchart LR
    S0["Stage 0: Pre-Code GO Gate"] --> P0["Stage 1 (P0): Foundation & Security"]
    P0 --> P1["Stage 2 (P1): V1 MVP Core"]
    P1 --> P2["Stage 3 (P2): V2 Social, Portal & Rich Chat"]
    P2 --> P3["Stage 4 (P3): V3 Intelligence & Pulse"]
    P3 --> P4["Stage 5 (P4): Scale, MASTG Audit & Launch"]
    P4 --> PF["Post-Final (FUTURE): F-23 to F-27"]
```

### Stage 0 — Pre-Code Readiness & GO/NO-GO Gate (`Prompt_80.md`)
- **Goal**: Close the 17 mandatory blockers from [Prompt_80.md](PIK_MASTER_DOCUMENTATION/18_PLANNING_PROMPTS/Prompt_80.md) before writing app code.
- **Deliverables**: 26-doc completeness/consistency audit, bidirectional traceability matrix (`Need -> Req -> Feature -> UX -> Arch -> Test`), threat model (`OWASP MASVS v2 L2`), India DPDP Act 2023 + `18+` legal checklist, infra/op-cost model, actionable P0–P4 backlog, executable QA plan, and explicit **GO** sign-off.
- **Exit Gate**: Formal `GO` recorded in [DECISION_LOG.md](DECISION_LOG.md).

### Stage 1 (`P0`) — Engineering, Security & Data Foundation
- **Features**: `F-01`, `F-02`, `F-03`, `F-04`.
- **Android Modules**: `:app`, `:build-logic`, all `9` `:core:*` modules, `:domain`, `:data`, `:feature:authentication`, `:feature:settings`.
- **Backend Modules**: `Identity`, Core PostgreSQL migrations + `RLS` + `Transactional Outbox` + `local`/`staging`/`prod` environments + CI/CD.
- **Scope**: 34-module Gradle + `libs.versions.toml` scaffold, `core-security` (Keystore/StrongBox, `Argon2id` server-side, `BiometricPrompt`, `FLAG_SECURE`, TLS 1.2/1.3, zero-PII log redaction), `core-database` (Encrypted Room + FTS), `core-designsystem` (M3 tokens + 6-state UI system: `Loading/Success/Empty/Error/Offline/Disabled`), `core-navigation` (6-tab Nav3), Auth/Sessions (Phone/Email/Google/Passkeys/TOTP MFA/session revocation).
- **Exit Gate**: Clean Gradle build + passing unit/migration/rollback tests + zero secrets in APK.

### Stage 2 (`P1`) — Safe Identity, Discovery, Matching & Core E2EE Chat (`V1 MVP`)
- **Features**: `F-05`, `F-06`, `F-07`, `F-08` + `F-22 (Phase 1)`, `F-13 (Basic Proposals)`, `F-16 (Core Safety)`.
- **Android Modules**: `:feature:onboarding`, `:feature:verification`, `:feature:profile`, `:feature:discovery`, `:feature:matching`, `:feature:chat`, `:feature:safety`, `:feature:recommendations` (basic).
- **Backend Modules**: `Verification`, `Profile`, `Questionnaire`, `Discovery`, `Matching`, `Messaging`, `Safety`, `Notification`.
- **Scope**: Strict `18+` gate (`Model A`) + separate Age/Identity/Photo verification; Adaptive Questionnaire (`Q_i` + 4 profile metrics + private-answer hiding); 3-mode Discovery (`Friends` | `Dating` | `Casual` isolated policies + `ISHQ Match`); Core E2EE 1:1 & Group Chat (Room offline queue, `PENDING->SENT->DELIVERED->READ`, Gboard/IME composer, 4 fading reactions `Happy`/`Sad`/`Rose`/`Angry`, `Dark Universe` & `Clean Light`, `Instant`/`Quiet`/`Off` notifications); Block/Report/`Consent Centre` basics; dual Global Search (`Room FTS` + Postgres `tsvector`/`RLS`).
- **Exit Gate**: E2EE key exchange & offline-to-online sync tests pass; `18+` & block filters enforced at API/DB level; internal alpha test passes.

### Stage 3 (`P2`) — Social, Calls, Connection Portal, Finance, Celebrations & Rich Chat (`V2`)
- **Features**: `F-09`, `F-10`, `F-11`, `F-12`, `F-15`, `F-18`, `F-19`, `F-20`, `F-22 (Phase 2–3)`.
- **Android Modules**: `:feature:social`, `:feature:feed`, `:feature:stories`, `:feature:calls`, `:feature:connection`, `:feature:expenses`, `:feature:gifts`, `:feature:promises`, `:feature:selfcare`, `:feature:achievements`.
- **Backend Modules**: `Media`, `Social`, `Connection`, `Financial`, `Commitments` (+ Story expiry scheduler).
- **Scope**: Feed, 24h Stories, Reels + signed-URL async media/moderation pipeline; WebRTC 1:1 & group calls (`STUN/TURN/SFU`); `Connection Portal` (18-rank state machine + material animations + breakup archive); `DUO WALLET` (exact-decimal ledger, gifts strictly separate from debt, breakup settlement); `ISHQ CALENDAR` & `Pik Celebrations` (Module Y, belief-separated); `Promise Garden` & `Pik Grow`; `Safety Shield` date check-ins; `Social Circles`; `Pik Chat` rich layer (`Pik Voice World`, `Scrapbook`, `Pik Play Together`, `Pik Shared World`, `Time Capsule`, `Conversation Canvas`, `Scheduled` & `While using Pik` notifications, `Playful Chat` & `Personal Universe` themes).
- **Exit Gate**: Financial settlement & gift-isolation invariants verified; WebRTC reconnect & story expiration tests pass; ethical `Pik Plus` Play Billing server verification tested.

### Stage 4 (`P3`) — Intelligence, Recommendations & Exploratory Rich Media (`V3`)
- **Features**: `F-13 (Full)`, `F-14`, `F-21`, `F-22 (Phase 4)`, `F-16 (Full Admin Web)`.
- **Android Modules**: `:feature:intelligence` + full `:feature:recommendations`.
- **Backend Modules**: `Intelligence`, `Recommendations` (full `Pik Pulse`), `Administration`.
- **Scope**: Full 10-surface `Pik Pulse` preference store + UCB contextual bandits + fairness/diversity audits; `RelationshipAnalyticsEngine` (deterministic non-AI analytics; AI chatbots/LLMs removed per `ADR-039`); full `Explore` (Food, Movie, Gift + `Gift Memory`, `Date Roulette`, `City Secrets`); `Pik Chat` Phase 4 (`Pik Replay`, `Message Studio`, `Live Together`); full Web Admin RBAC moderation, appeals, Customer Support console (`F-28`) & audit dashboard.
- **Exit Gate**: Analytics consent/opt-out & 9 Evidence Gates (Product Bible Appendix B) verified; admin & support audit logs immutable.

### Stage 5 (`P4`) — Scale, Security Audit, Performance & Launch Readiness
- **Features**: `F-17`.
- **Scope**: Macrobenchmark startup/scroll & low-end device tuning; load/soak tests; **OWASP MASTG** dynamic testing on rooted test devices; independent penetration test; DSAR export ZIP & Tombstone deletion E2E verification; backup/restore DR drills (RTO/RPO); OpenTelemetry dashboards; **9-Item Pik Security Acceptance Gate** (`SECURITY_AND_PRIVACY.md`); single-metro India launch (`Asia/Kolkata`, `₹`).
- **Exit Gate**: Zero unresolved Critical/High vulnerabilities + all 9 Security Gate items checked -> Production Launch.

### Post-Final (`FUTURE` per `ADR-016` & `ADR-039` — Do Not Build Now)
Only after Stages 1–5 (`F-01`–`F-22`, `F-28`) are complete: `F-23` (`Pik Events`), `F-24` (`Pik Creator`), `F-26` (`Pik Safety Centre Expansion`), `F-27` (`Pik Business`). *(`F-25 Pik Personal AI` permanently removed per `ADR-039`.)*
