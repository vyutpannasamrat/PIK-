# STAGE 0 (STEP 0.4) — P0–P4 ENGINEERING BACKLOG & STAGE 0 READINESS REVIEW

**Status**: Stage 0 · Step 0.4 Complete (`Prompt_73.md`, `Prompt_74.md`, `Prompt_80.md`)  
**Cross-References**: [MASTER_BUILD_PLAN.md](MASTER_BUILD_PLAN.md) | [AUDIT_AND_TRACEABILITY_MATRIX.md](AUDIT_AND_TRACEABILITY_MATRIX.md) | [THREAT_MODEL_AND_DPDP_CHECKLIST.md](THREAT_MODEL_AND_DPDP_CHECKLIST.md) | [INFRA_COST_AND_QA_PLAN.md](INFRA_COST_AND_QA_PLAN.md)

---

## 1. Actionable Engineering Backlog (`P0`–`P4` Tickets)

### Stage 1 (`P0`) — Foundation & Security (`F-01`–`F-04`)
- **`PIK-P0-01`** (`F-01`): Initialize 34-module Android Gradle workspace (`:app`, `:build-logic`, 9 `:core:*`, `:domain`, `:data`, 21 `:feature:*`) + `gradle/libs.versions.toml` + Hilt + Detekt/Lint/SCA.
- **`PIK-P0-02`** (`F-03`): Initialize Supabase/PostgreSQL `local`/`staging`/`prod` migrations (UUID PKs, `PostGIS`, `pgvector`, `RLS`, `Transactional Outbox`, rollback scripts).
- **`PIK-P0-03`** (`F-02`, `TM-01/03/05/06/08`): Implement `:core:security` (Keystore/StrongBox wrapper, `FLAG_SECURE`, PII log redactor, TLS 1.2/1.3 OkHttp, `allowBackup="false"`, `BiometricPrompt`) + `:core:database` (Encrypted Room + FTS).
- **`PIK-P0-04`** (`F-04`): Implement `:core:designsystem` (bold non-generic M3 tokens, Dark/Light/System, WCAG AA, 6-state UI components: `Loading/Success/Empty/Error/Offline/Disabled`) + `:core:navigation` (6-tab Nav3: `Home/Discover/Create/Inbox/Explore/You`).
- **`PIK-P0-05`** (`F-02`): Implement `Identity` backend + `:feature:authentication` (Phone/Email/Google/Passkeys/TOTP MFA, `Argon2id`, rotating refresh tokens, session revocation).

### Stage 2 (`P1`) — V1 MVP Core (`F-05`–`F-08`, `F-22 P1`, `F-13 Basic`, `F-16 Core`)
- **`PIK-P1-01`** (`F-05`): `18+` Model A gate + `:feature:onboarding` + `:feature:verification` (separate Age/Identity/Photo states + vendor interface/test double) + `:feature:profile` (field-level visibility).
- **`PIK-P1-02`** (`F-06`): Adaptive Questionnaire engine (`Q_i`, non-repeat, skip/update/private flags, 4 profile metrics).
- **`PIK-P1-03`** (`F-07`): 3-mode Discovery (`Friends` | `Dating` | `Casual` isolated policies) + `ISHQ Match` + Dual Global Search (`Room FTS` + Postgres `tsvector`/`RLS`).
- **`PIK-P1-04`** (`F-08`, `F-22 P1`): Core E2EE 1:1 & Group Chat (forward secrecy + post-compromise keys, Room offline queue, `PENDING->SENT->DELIVERED->READ`, Gboard composer, 4 fading reactions `Happy/Sad/Rose/Angry`, `Dark Universe`/`Clean Light`, `Instant/Quiet/Off` notifications).
- **`PIK-P1-05`** (`F-16 Core`, `F-13 Basic`): Block/Report/`Consent Centre` basics + basic mutual activity proposals.

### Stage 3 (`P2`) — V2 Social, Calls, Connection Portal, Finance & Rich Chat
- **`PIK-P2-01`** (`F-09`): `:feature:feed`, `:feature:stories`, `:feature:social` + signed-URL async media pipeline + story expiration scheduler.
- **`PIK-P2-02`** (`F-10`): `:feature:calls` WebRTC 1:1 & group calls (`STUN/TURN/SFU` interfaces + test doubles).
- **`PIK-P2-03`** (`F-11`): `:feature:connection` `Connection Portal` (18-rank mutual-consent state machine + material animations + breakup archive).
- **`PIK-P2-04`** (`F-12`): `:feature:expenses` & `:feature:gifts` `DUO WALLET` (exact-decimal ledger, gifts strictly separate from debt, breakup settlement).
- **`PIK-P2-05`** (`F-15`, `F-18`, `F-19`, `F-20`): `ISHQ CALENDAR` & `Pik Celebrations` (Module Y, belief-separated), `Promise Garden`, `Pik Grow`, `Safety Shield` date check-ins, `Social Circles`.
- **`PIK-P2-06`** (`F-22 P2–3`): `Pik Voice World`, `Scrapbook`, `Pik Play Together`, `Pik Shared World`, `Time Capsule`, `Conversation Canvas`, `Scheduled`/`While using Pik` notifications, `Playful Chat`/`Personal Universe` themes, ethical `Pik Plus` Play Billing server verification.

### Stage 4 (`P3`) — V3 Intelligence, Pulse & Admin (`F-13 Full`, `F-14`, `F-21`, `F-22 P4`, `F-16 Admin`)
- **`PIK-P3-01`** (`F-21`): Full 10-surface `Pik Pulse` + UCB contextual bandits + fairness/diversity audits.
- **`PIK-P3-02`** (`F-14`): `RelationshipAnalyticsEngine` (deterministic non-AI analytics, private-only message balance; AI chatbots/LLMs removed per `ADR-039`).
- **`PIK-SUP-01..04`** (`F-28`): Human-operated Customer Support (`0007_customer_support.sql`, `/api/v1/support/*` + RBAC `/api/v1/admin/support/*`, Android `:feature:support` Help Centre/Tickets, Staff Support Console).
- **`PIK-P3-03`** (`F-13 Full`, `F-22 P4`): Full `Explore` (`Date Roulette`, `City Secrets`) + `Pik Replay` / `Message Studio` / `Live Together`.
- **`PIK-P3-04`** (`F-16 Admin`): Web Admin RBAC moderation, appeals & immutable audit-log dashboard.

### Stage 5 (`P4`) — Scale, OWASP MASTG Audit & Launch (`F-17`)
- **`PIK-P4-01`** (`F-17`): Macrobenchmark tuning, load/soak tests, **OWASP MASTG** rooted-device dynamic testing, independent pen-test, DSAR ZIP/Tombstone E2E test, DR drills, 9-item **Pik Security Acceptance Gate**, and single-metro India launch (`Asia/Kolkata`, `₹`).

*(Post-Final `FUTURE`: `F-23`–`F-27` excluded from this backlog per `ADR-016`.)*

---

## 2. `Prompt_80.md` 17-Blocker Closure Register

| # | Blocker (`Prompt_80.md`) | Current State | Evidence / Notes |
| :---: | :--- | :--- | :--- |
| 1–2 | 26-Doc Audit & Traceability Matrix | **CLOSED** | [AUDIT_AND_TRACEABILITY_MATRIX.md](AUDIT_AND_TRACEABILITY_MATRIX.md) |
| 3–4 | Product & Technical Baseline Freeze | **CLOSED (Engineering)** | [MASTER_BUILD_PLAN.md](MASTER_BUILD_PLAN.md), [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) |
| 5–6 | Scientific Review & Prototype Usability Validation | **PRE-LAUNCH GATE** | Required before public V1 launch (`PR-01`–`PR-12`), does not block P0/P1 engineering build |
| 7 | Technical Feasibility Benchmarks | **P0/P4 GATE** | Macrobenchmark & E2EE latency verified in P0/P1/P4 |
| 8 | Security Threat Model (`MASVS v2 L2`) | **CLOSED** | [THREAT_MODEL_AND_DPDP_CHECKLIST.md](THREAT_MODEL_AND_DPDP_CHECKLIST.md) (`TM-01`–`10`) |
| 9 | Launch Jurisdiction Legal Review (India DPDP) | **PRE-LAUNCH GATE** | Technical checklist `DPDP-01`–`07` closed; qualified Indian legal counsel sign-off required before public launch |
| 10 | Quantified Infra & Cost Model | **CLOSED** | [INFRA_COST_AND_QA_PLAN.md](INFRA_COST_AND_QA_PLAN.md) |
| 11–14 | Backlog, Roadmap, Coding Standards & QA Plan | **CLOSED** | This doc + `MASTER_BUILD_PLAN.md` + `INFRA_COST_AND_QA_PLAN.md` + `AGENTS.md` |
| 15–16 | Production Infra Ownership & Moderation Staffing | **PRE-LAUNCH GATE** | Local/staging in P0; prod staffing & on-call before beta/launch |
| 17 | **Final Product-Owner `GO` Authorisation** | **AWAITING USER `GO`** | Ready for Founder/Product-Owner `GO` to start **Stage 1 (`P0` / `F-01`–`F-04`)** |
