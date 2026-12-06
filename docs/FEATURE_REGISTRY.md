# Pik Prema Ishq Kadal — Feature Registry

Status Legend: `NOT_STARTED` | `IN_PROGRESS` | `BLOCKED` | `IMPLEMENTED_UNVERIFIED` | `VERIFIED`  
Micro-Feature Details: See [MICRO_FEATURE_REGISTRY.md](MICRO_FEATURE_REGISTRY.md) (`P0`/`P1`/`P2`/`FUTURE` + 6-state UI rule), [PIK_HIERARCHICAL_FEATURE_ARCHITECTURE.md](PIK_HIERARCHICAL_FEATURE_ARCHITECTURE.md) (4-level hierarchy + 24-point template), and [PIK_FEATURE_MASTER_LIST_27.md](PIK_FEATURE_MASTER_LIST_27.md) (27-area inventory + Established vs. Extension tiers).

| ID | Priority | Feature | Status | Acceptance Criteria |
| :--- | :--- | :--- | :--- | :--- |
| **F-01** | P0 | Modular Android Repo & Gradle Version Catalog | `IMPLEMENTED_UNVERIFIED` | `app/`, `core/*`, `feature/*`, `domain/`, `data/`, `build-logic/` scaffolded (34 modules); Gradle build pending local Android SDK / CI |
| **F-02** | P0 | Authentication & Session Management | `IMPLEMENTED_UNVERIFIED` | `AuthRepository` + `AuthViewModel` + unit tests + `user_sessions` SQL; live OTP/Passkey providers `BLOCKED` on keys |
| **F-03** | P0 | Core PostgreSQL Schema, Migrations & RLS | `IMPLEMENTED_UNVERIFIED` | `0001_p0_core_schema.sql` + rollback + `PikDatabase` Room scaffold; DB execution pending Postgres/Docker |
| **F-04** | P0 | Pik Design System (`core-designsystem`) | `IMPLEMENTED_UNVERIFIED` | `PikTheme`, `PikUiState` (6-state UI), `PikRoute`/`PikTopLevelTab` (6 tabs); Compose UI tests pending Android SDK |
| **F-05** | P1 | Profile & 18+ / Identity / Photo Verification | `IMPLEMENTED_UNVERIFIED` | `VerificationState` + `AgeGateEvaluator` (`18+` Model A) + `user_profiles` SQL; live verification provider `BLOCKED` on keys |
| **F-06** | P1 | Adaptive Questionnaire Engine | `IMPLEMENTED_UNVERIFIED` | `AdaptiveQuestionnaireEngine` ($Q_i$ non-repeat, 4 separate metrics) + unit tests + `questionnaire_*` SQL |
| **F-07** | P1 | 3-Mode Discovery & Compatibility Matching | `IMPLEMENTED_UNVERIFIED` | `DiscoveryPolicyFilter` (Friends/Dating/Casual isolation) + `MutualMatchEvaluator` + unit tests + SQL |
| **F-08** | P1 | Real-Time Messaging Engine | `IMPLEMENTED_UNVERIFIED` | `ChatMessageStateMachine`, `E2eeCipherProvider`, 4 primary reactions, `encrypted_messages` ciphertext-only SQL |
| **F-09** | P2 | Social Feed, Stories & Media Pipeline | `IMPLEMENTED_UNVERIFIED` | `StoryExpirationEvaluator` + `social_posts`/`stories` SQL + RLS; signed URL media worker pending cloud bucket |
| **F-10** | P2 | Audio & Video Calls (WebRTC) | `IMPLEMENTED_UNVERIFIED` | `CallSignallingClient` & `IceServerConfig` contracts; live STUN/TURN/SFU `BLOCKED` on credentials |
| **F-11** | P2 | Connection Portal & Rank State Machine | `IMPLEMENTED_UNVERIFIED` | `ConnectionRankStateMachine` (18 ranks, mutual confirm, breakup archive, discovery pause) + unit tests + SQL |
| **F-12** | P2 | Financial Ledger, Gifts & Breakup Settlement | `IMPLEMENTED_UNVERIFIED` | `FinancialLedgerEngine` (`BigDecimal`, gift!=debt, breakup settlement) + unit tests + `NUMERIC(12,2)` SQL |
| **F-13** | P3 | Multi-Engine Recommendations | `IMPLEMENTED_UNVERIFIED` | `explore_proposals` SQL (Food, Movie, Gift, `Date Roulette`, `City Secrets`) + `PikPulseRanker` |
| **F-14** | P3 | Relationship Analytics & Insights (Non-AI) | `IMPLEMENTED_UNVERIFIED` | `RelationshipAnalyticsEngine` (deterministic consent-gated analytics, private-only balance hint; AI chatbot/LLM removed per `ADR-039`) + unit tests |
| **F-15** | P3 | Commitments, Promises, Self-Care & FCM | `IMPLEMENTED_UNVERIFIED` | `PromiseRecurrenceCalculator` (`WEEKLY`/`EVERY_4_DAYS`/`CUSTOM`, TZ-aware) + unit tests + `promises` SQL |
| **F-16** | P3 | Safety, Moderation & Web Admin Panel (W, X) | `IMPLEMENTED_UNVERIFIED` | `SafetyConsentStateHolder` + `ModerationAppealStateMachine` (human review + appeal) + `moderation_cases` SQL |
| **F-17** | P4 | Scale, Load Testing, Security Audit & DR | `IMPLEMENTED_UNVERIFIED` | R8 log-stripping (`proguard-rules.pro`), `PikTelemetryTracker`, `P4_LAUNCH_AND_MASTG_RUNBOOK.md`; live pen-test/MASTG/DR pending |
| **F-18** | P2/P3 | Pik Celebrations & Experiences (Module Y) | `IMPLEMENTED_UNVERIFIED` | `CelebrationCulturalFilter` (belief-separated public vs. community-restricted) + unit test |
| **F-19** | P2/P3 | Pik Experience Ecosystem (10 Interactive Features) | `IMPLEMENTED_UNVERIFIED` | Core habit/non-punitive scaffolding (`SoloModeHabitTracker`) + `Time Capsule`/Game specs; full interactive UIs staged |
| **F-20** | P1–P3 | Trust, Safety Shield, Consent Centre, Data Vault & Platform Systems | `IMPLEMENTED_UNVERIFIED` | `SafetyConsentStateHolder` + `DsarAccountLifecycleCoordinator` (DSAR export/Tombstone) + unit test |
| **F-21** | P1–P4 | Pik Pulse Unified Recommendation Infrastructure | `IMPLEMENTED_UNVERIFIED` | `PikPulseRanker` (10 surfaces, pre-rank safety filter, UCB exploration) + unit test + `pulse_user_features` SQL |
| **F-22** | P1–P4 | Pik Chat 11/10 Flagship Experience | `IMPLEMENTED_UNVERIFIED` | Phase 1 core (`ChatMessageStateMachine`, `E2eeCipherProvider`, 4 reactions, themes, notification modes); rich experiences staged |
| **F-23** | FUTURE | Pik Events Ecosystem *(Post-Final)* | `NOT_STARTED` | **Deferred until core/final app is completed.** Public & private events, meetups, invitations, RSVPs, capacity/waitlist, location privacy until RSVP, host moderation ([PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md)) |
| **F-24** | FUTURE | Pik Creator Studio & Monetisation *(Post-Final)* | `NOT_STARTED` | **Deferred until core/final app is completed.** Creator profiles, publishing studio, community management, analytics, KYC/tax-compliant payouts ([PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md)) |
| **F-25** | REMOVED | ~~Pik Personal AI Assistant~~ *(Superseded by `ADR-039`)* | `REMOVED` | **Permanently excluded (`ADR-039`).** All AI chatbot, AI companion, and LLM assistant features removed from Pik scope. |
| **F-26** | FUTURE | Pik Safety Centre Expansion *(Post-Final)* | `NOT_STARTED` | **Deferred until core/final app is completed** (core 18+ gate, block/report, `Consent Centre` & `F-16` moderation remain in V1/P1). Unified scam/impersonation intelligence centre & appeals portal ([PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md)) |
| **F-27** | FUTURE | Pik Business & Experience Partners *(Post-Final)* | `NOT_STARTED` | **Deferred until core/final app is completed.** KYB-verified local businesses, restaurants, activity/event partners, clear `Sponsored`/`Partner` disclosures, booking handoff ([PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md)) |
| **F-28** | P1 | PIK Customer Support System (Human-Operated) | `IMPLEMENTED_UNVERIFIED` | Help Centre, FAQ search, 15 support categories, ticket lifecycle (`Submitted`→`Closed`/`Reopened`/`Escalated`), RBAC staff console, E2EE/secret isolation ([PIK_CUSTOMER_SUPPORT_ARCHITECTURE.md](PIK_CUSTOMER_SUPPORT_ARCHITECTURE.md)) |
| **F-29** | P1 | Feature Eligibility, User Levels & Entitlements | `IMPLEMENTED_UNVERIFIED` | 5-dimension `FeatureEligibilityEvaluator` + `eligibility.mjs` + `0008` SQL (Age/Safety, Mode/Couple, Level, Tier, Consent/Test Override) ([PIK_FEATURE_ELIGIBILITY_AND_TESTING_ARCHITECTURE.md](PIK_FEATURE_ELIGIBILITY_AND_TESTING_ARCHITECTURE.md)) |

## Signature Differentiator Features (Tracked Under Core Modules)
All 16 signature features are mandatory and tracked here (`NOT_STARTED`):
- `Memory Lane` (F-11) | `First Everything` (F-11) | `Interest Exchange` (F-15) | `Date Roulette` (F-13)
- `Vibe Check` (F-09) | `Conversation Rescue` (F-14) | `Shared Bucket List` (F-11) | `Surprise Mode` (F-13)
- `Compatibility Evolution` (F-14) | `Relationship Journal` (F-11) | `Love Language Explorer` (F-14) | `Promise Garden` (F-15)
- `Gift Memory` (F-12/F-13) | `Solo Mode` (F-15) | `Connection Repair` (F-11) | `Social Circle` (F-09)

## Module Coverage Map (A–X)
A: Auth/Verification (`F-02`, `F-05`) · B–C: Pik Intelligence/Evolution (`F-06`) · D: Discovery (`F-07`) · E–G: Social/Chat/Calls (`F-08`, `F-09`, `F-10`) · H: Connection Portal (`F-11`) · I–J: Relationship Intelligence & Balance (`F-14`) · K–L: Financial & Breakup (`F-12`) · M–P: Recommendations (`F-13`) · Q–S: Self-Love, Hygiene & Interest Exchange (`F-15`) · T–U: Promises & Notifications (`F-15`) · V: Gamification/Badges (`F-11`) · W–X: Safety & Admin (`F-16`).
