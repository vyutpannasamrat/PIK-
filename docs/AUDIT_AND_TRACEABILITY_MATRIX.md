# STAGE 0 (STEP 0.1) — 26-DOCUMENT AUDIT & BIDIRECTIONAL TRACEABILITY MATRIX

**Status**: Stage 0 · Step 0.1 Complete (`Prompt_70.md` + `Prompt_61.md` Traceability Gate)  
**Scope**: `F-01`–`F-22` (Active V1–P4 Build) · `F-23`–`F-27` (`FUTURE` Post-Final per `ADR-016`)

---

## 1. 26-Document Knowledge Base Completeness & Consistency Audit

### Pass 1 — Completeness Check (`00`–`25`)

| KB # | Knowledge Base Document | Actual Workspace File(s) Observed | Status | Stage 0 Action |
| :---: | :--- | :--- | :--- | :--- |
| **00** | Product Constitution | [PRODUCT_CONSTITUTION.md](PRODUCT_CONSTITUTION.md) (191 lines) | `COMPLETE_BASELINE` | Approved Draft (`PIK-DOC-00`) |
| **01** | Product Requirements | [PRODUCT_VISION.md](PRODUCT_VISION.md) (99 lines), [PIK_THE_PRODUCT_BIBLE.md](PIK_THE_PRODUCT_BIBLE.md) (63 lines) | `COMPLETE_BASELINE` | Traceable via `PIK-ACC-001`..`REC-001` |
| **02** | Master Feature Registry | [FEATURE_REGISTRY.md](FEATURE_REGISTRY.md) (40 lines), [MICRO_FEATURE_REGISTRY.md](MICRO_FEATURE_REGISTRY.md) (86 lines) | `COMPLETE_BASELINE` | `F-01`–`F-27` + 26 micro-domains |
| **03** | Feature Specifications | [PIK_HIERARCHICAL_FEATURE_ARCHITECTURE.md](PIK_HIERARCHICAL_FEATURE_ARCHITECTURE.md) (172 lines), [PIK_CHAT_SPECIFICATION.md](PIK_CHAT_SPECIFICATION.md) (144 lines), [PIK_CELEBRATIONS_AND_EXPERIENCES.md](PIK_CELEBRATIONS_AND_EXPERIENCES.md) (55 lines), [PIK_EXPERIENCE_ECOSYSTEM.md](PIK_EXPERIENCE_ECOSYSTEM.md) (35 lines), [PIK_FEATURE_MASTER_LIST_27.md](PIK_FEATURE_MASTER_LIST_27.md) (53 lines) | `COMPLETE_BASELINE` | Detailed specs locked |
| **04** | Research Library | [SCIENTIFIC_FRAMEWORKS.md](SCIENTIFIC_FRAMEWORKS.md) (318 lines), [GLOBAL_MARKET_AND_PROBLEM_DISCOVERY.md](GLOBAL_MARKET_AND_PROBLEM_DISCOVERY.md) (81 lines), [RESEARCH_300_TOPICS_AND_R_PLAYBOOK.md](RESEARCH_300_TOPICS_AND_R_PLAYBOOK.md) (172 lines), `docs/research/` (5 files), `PIK_MASTER_DOCUMENTATION/` | `COMPLETE_BASELINE` | 74 sources + Volumes II–V |
| **05** | User Personas | [TARGET_USERS_AND_SEGMENTATION.md](TARGET_USERS_AND_SEGMENTATION.md) (87 lines) | `COMPLETE_BASELINE` | `SEG-01`–`12`, `P-01`–`12`, `JTBD-01`–`15` |
| **06** | User Journeys | [PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md](PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md) (39 lines), `Prompt_33`–`36.md` | `COMPLETE_BASELINE` | Covered across Pillar docs & Prompts |
| **07** | UX/UI System | [DESIGN_SYSTEM.md](DESIGN_SYSTEM.md) (55 lines) | `COMPLETE_BASELINE` | M3 + 6-state UI + 4 chat themes |
| **08** | Information Architecture | [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) (51 lines) | `COMPLETE_BASELINE` | 6-Tab Nav3 locked (`GAP-PROD-007`) |
| **09** | Data Architecture | [DATABASE_SCHEMA.md](DATABASE_SCHEMA.md) (64 lines) | `COMPLETE_BASELINE` | Expanded in P0 (`F-03` SQL migrations) |
| **10** | Backend Architecture | [SYSTEM_ARCHITECTURE.md](SYSTEM_ARCHITECTURE.md) (160 lines), [MASTER_BUILD_PLAN.md](MASTER_BUILD_PLAN.md) (62 lines) | `COMPLETE_BASELINE` | 17-domain Supabase modular monolith |
| **11** | API Catalogue | [API_CONTRACTS.md](API_CONTRACTS.md) (69 lines), [EVENT_CATALOG.md](EVENT_CATALOG.md) (51 lines) | `COMPLETE_BASELINE` | REST `/api/v1/*` + WS + Outbox |
| **12** | AI Architecture | [AI_MODELS.md](AI_MODELS.md) (100 lines), [PIK_PSYCHOLOGY_AND_RELATIONSHIP_INTELLIGENCE.md](PIK_PSYCHOLOGY_AND_RELATIONSHIP_INTELLIGENCE.md) (60 lines), [PIK_PSYCHOLOGY_ENGINE_CATALOG.md](PIK_PSYCHOLOGY_ENGINE_CATALOG.md) (366 lines) | `COMPLETE_BASELINE` | 8 modules + E2EE consent boundary |
| **13** | Pik Pulse | [PIK_PULSE_RECOMMENDATION_ENGINE.md](PIK_PULSE_RECOMMENDATION_ENGINE.md) (33 lines) | `COMPLETE_BASELINE` | 10 rankers + UCB bandits |
| **14** | Security Architecture | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md) (145 lines) | `PARTIAL_NEEDS_EXPANSION` | **Step 0.2**: Formal Threat Model (`MASVS v2 L2`) |
| **15** | Privacy Framework | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md), [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) | `COMPLETE_BASELINE` | E2EE default + DSAR Tombstones |
| **16** | Testing Strategy | [TESTING_AND_DEVOPS.md](TESTING_AND_DEVOPS.md) (43 lines) | `PARTIAL_NEEDS_EXPANSION` | **Step 0.3**: Executable QA & Test Plan |
| **17** | Performance Requirements | [TESTING_AND_DEVOPS.md](TESTING_AND_DEVOPS.md), [PIK_CHAT_SPECIFICATION.md](PIK_CHAT_SPECIFICATION.md) | `COMPLETE_BASELINE` | <100ms thread open, <300ms p95 ack |
| **18** | Legal & Compliance | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md), [TARGET_USERS_AND_SEGMENTATION.md](TARGET_USERS_AND_SEGMENTATION.md) | `PARTIAL_NEEDS_EXPANSION` | **Step 0.2**: India DPDP Act 2023 + `18+` Checklist |
| **19** | Monetisation | [FINANCIAL_AND_COMMITMENTS.md](FINANCIAL_AND_COMMITMENTS.md) (32 lines), [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) | `COMPLETE_BASELINE` | Ethical `Pik Plus`, zero safety paywall |
| **20** | Product Analytics | [PIK_SCIENTIFIC_EVIDENCE_AND_DATA_ENGINE.md](PIK_SCIENTIFIC_EVIDENCE_AND_DATA_ENGINE.md) (73 lines) | `COMPLETE_BASELINE` | `WMCE` north-star, zero PII telemetry |
| **21** | Dependency Register | [PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md) (134 lines) | `COMPLETE_BASELINE` | Mermaid dependency graph locked |
| **22** | Risk Register | [PIK_THE_PRODUCT_BIBLE.md](PIK_THE_PRODUCT_BIBLE.md) (10 risks), `Prompt_60.md`, `Prompt_68.md` | `COMPLETE_BASELINE` | Mitigations tracked across ADRs |
| **23** | Decision Register | [DECISION_LOG.md](DECISION_LOG.md) (85 lines, `ADR-001`–`ADR-028`) | `COMPLETE_BASELINE` | Active & current |
| **24** | Change Log | [CURRENT_STATUS.md](CURRENT_STATUS.md) (15 lines), [DECISION_LOG.md](DECISION_LOG.md) | `COMPLETE_BASELINE` | Active & current |
| **25** | Release Strategy | [MASTER_BUILD_PLAN.md](MASTER_BUILD_PLAN.md), [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) | `PARTIAL_NEEDS_EXPANSION` | **Step 0.3–0.4**: Cost baseline + P0–P4 Backlog |

### Pass 2 — Cross-Document Consistency Verification
- **Naming Harmonisation**: `ISHQ CONNECT` == `Pik Chat` (`F-08`/`F-22`), `DUO WALLET` == `Pik Finance` (`F-12`), `ISHQ CALENDAR` == `Pik Celebrations` (`F-18`) + `Promises/Calendar` (`F-15`).
- **No Contradictions Found** on: `18+` Model A (`ADR-024`), E2EE by default with zero silent server-side AI (`ADR-018`), `F-23`–`F-27` deferred to Post-Final (`ADR-016`), 34 Android + 17 Backend module isolation (`ADR-028`), and 6-State UI mandate (`ADR-020`).

---

## 2. Bidirectional Traceability Matrix (`Need -> Req -> Feature -> Modules -> Stage -> Test`)

| Product Bible Req | Problem / JTBD | Feature ID | Android Module(s) | Backend Module(s) | Stage | Verification / Test Gate |
| :--- | :--- | :--- | :--- | :--- | :---: | :--- |
| Infrastructure / Arch | `PM-10`, `JTBD-12` | **`F-01`** | `:app`, `:build-logic`, `:core:common`, `:core:testing`, `:domain`, `:data` | Repo / CI-CD | **P0** | Clean Gradle compile + convention plugin checks |
| `PIK-ACC-001` | `PM-06`, `PM-10` | **`F-02`** | `:feature:authentication`, `:core:security` | `Identity` | **P0** | Auth, MFA/Passkey, token rotation & revocation tests |
| Data / Outbox / RLS | `PM-06`, `PM-07` | **`F-03`** | `:core:database`, `:core:network` | Core PostgreSQL / RLS | **P0** | Migration up/down rollback + RLS isolation tests |
| UX / Navigation | `JTBD-11`, `JTBD-12` | **`F-04`** | `:core:designsystem`, `:core:navigation` | — | **P0** | Compose UI 6-state & TalkBack semantic tests |
| `PIK-AGE-001`, `PIK-VER-001`, `PIK-PRO-001` | `PM-06`, `PM-12`, `JTBD-08`, `JTBD-13` | **`F-05`** | `:feature:onboarding`, `:feature:verification`, `:feature:profile` | `Verification`, `Profile` | **P1** | `18+` hard-gate tests + field visibility API tests |
| `PIK-QST-001` | `PM-04`, `JTBD-01`–`04` | **`F-06`** | `:feature:profile`, `:feature:intelligence` | `Questionnaire` | **P1** | $Q_i$ non-repeat, skip/update & 4-metric unit tests |
| `PIK-DIS-001`, `PIK-MAT-001` | `PM-02`, `PM-04`, `JTBD-01`–`05`, `14` | **`F-07`** | `:feature:discovery`, `:feature:matching` | `Discovery`, `Matching` | **P1** | Friends/Dating/Casual isolation + block/age filter tests |
| `PIK-CHAT-001`, `PIK-CHAT-002` | `PM-03`, `PM-08`, `JTBD-10` | **`F-08` + `F-22`** | `:feature:chat`, `:core:notifications` | `Messaging`, `Notification` | **P1–P3** | E2EE handshake, Room offline queue, state machine, 4 reactions |
| `PIK-SOC-001` | `PM-02`, `PM-09`, `JTBD-07` | **`F-09`** | `:feature:social`, `:feature:feed`, `:feature:stories` | `Social`, `Media` | **P2** | Signed-URL upload, story expiry job, audience ACL tests |
| Calls (`CHAT-CALL-001`) | `PM-08`, `JTBD-10` | **`F-10`** | `:feature:calls` | `Messaging` (WebRTC) | **P2** | ICE/TURN reconnect & block-caller integration tests |
| `PIK-CON-001` | `PM-03`, `PM-05`, `JTBD-15` | **`F-11`** | `:feature:connection` | `Connection` | **P2** | Mutual-confirm rank transitions & breakup archive tests |
| `PIK-FIN-001`, `PIK-FIN-002` | `PM-09`, `JTBD-09` | **`F-12`** | `:feature:expenses`, `:feature:gifts` | `Financial` | **P2** | Exact-decimal split, gift!=debt & settlement invariants |
| `PIK-EXP-001` | `PM-05`, `PM-09`, `JTBD-09` | **`F-13`** | `:feature:recommendations` | `Recommendations` | **P1/P3** | Mutual proposal confirm & constraint filter tests |
| `PIK-TRU-001` | `PM-03`, `PM-06` | **`F-14`** | `:feature:intelligence` | `Intelligence` | **P3** | Explicit-consent gate, zero silent E2EE read, non-diagnostic copy |
| `PIK-CAL-001` | `PM-09`, `PM-11`, `JTBD-10` | **`F-15`** | `:feature:promises`, `:feature:selfcare`, `:feature:achievements` | `Commitments`, `Notification` | **P2** | Timezone/recurrence scheduler & non-punitive habit tests |
| `PIK-SAF-001`, `PIK-PRV-001`, `PIK-DAT-001` | `PM-06`, `PM-07`, `PM-12`, `JTBD-08` | **`F-16` + `F-20`** | `:feature:safety`, `:feature:settings`, `:core:security` | `Safety`, `Administration` | **P1–P3** | Cross-surface block enforcement, human-review & DSAR export tests |
| `PIK-REC-001` | `PM-04`, `PM-11` | **`F-21`** | `:feature:recommendations`, `:core:analytics` | `Recommendations` (`Pik Pulse`) | **P1–P3** | Pre-rank safety filter, UCB exploration & reset-tuning tests |
| Celebrations & Interactive | `PM-05`, `PM-09`, `PM-12` | **`F-18`, `F-19`** | `:feature:recommendations`, `:feature:connection`, `:feature:chat` | `Recommendations`, `Connection` | **P2** | Belief-separation & mutual-consent tests |
| Scale, Security & DR | `PM-10`, All | **`F-17`** | All `34` Android modules | All `17` Backend domains | **P4** | **OWASP MASTG** rooted test, load/soak, pen-test & DR drill |
| *Post-Final Scope* | — | **`F-23`–`F-27`** | *Deferred (`ADR-016`)* | *Deferred (`ADR-016`)* | **FUTURE** | *Not scheduled until `F-01`–`F-22` complete* |
