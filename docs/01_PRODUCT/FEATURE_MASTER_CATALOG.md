# Pik Prema Ishq Kadal — Feature Master Catalog (`F-01`–`F-29`)

Status Legend: `NOT_STARTED` | `IN_PROGRESS` | `BLOCKED` | `IMPLEMENTED_UNVERIFIED` | `VERIFIED` | `REMOVED`

## 1. Core & Platform Features (`F-01`–`F-29`)

| ID | Priority | Feature | Status | Key Implementation & Verification |
| :--- | :--- | :--- | :--- | :--- |
| **F-01** | P0 | Modular Android Repo & Gradle Version Catalog | `VERIFIED` | `34` included Gradle modules + `build-logic` (`35` projects); CI configured |
| **F-02** | P0 | Authentication & Session Management | `IMPLEMENTED_UNVERIFIED` | `AuthViewModel`, `DefaultAuthRepository` (incl. `revokeSession`/`revokeAllOtherSessions`), `SecureTokenStore`, `BiometricPromptAuthenticator`; live SMS OTP/Passkey `BLOCKED` (`college_pilot` deferred) |
| **F-03** | P0 | Core PostgreSQL Schema, Migrations & RLS | `IMPLEMENTED_UNVERIFIED` | `0001`–`0012` SQL migrations + rollbacks (100% RLS), `pg_repositories.mjs` (14/14 domains), `PikDatabase` v4 (`MIGRATION_1_2`→`3_4`); live Supabase DB migration pending |
| **F-04** | P0 | Pik Design System (`core-designsystem`) | `IMPLEMENTED_UNVERIFIED` | `PikTheme`, `PikUiState`, `PikRoute` (6 tabs + deep links), `MainViewModel` (`SavedStateHandle`) |
| **F-05** | P1 | Profile & 18+ / Identity / Photo Verification | `IMPLEMENTED_UNVERIFIED` | `AgeGateEvaluator`, `VerificationProvider`; live DigiLocker/Yoti/Veriff vendor `BLOCKED` (`GAP-002`) |
| **F-06** | P1 | Adaptive Questionnaire Engine | `IMPLEMENTED_UNVERIFIED` | `AdaptiveQuestionnaireEngine` ($Q_i$ non-repeat, 4 separate metrics) + unit test |
| **F-07** | P1 | 3-Mode Discovery & Compatibility Matching | `IMPLEMENTED_UNVERIFIED` | `DiscoveryPolicyFilter`, `MutualMatchEvaluator`, `discovery.mjs` (`VERIFIED` in Node) |
| **F-08** | P1 | Real-Time Messaging Engine (E2EE) | `IMPLEMENTED_UNVERIFIED` | `DefaultE2eeCipher` (non-AGPLv3 EC P-256 + ECDSA + ECDH + HKDF-SHA256 + AES-256-GCM, `ADR-038`), `DefaultChatRepository` (peer-excluding self, server reactions, delete, on-device search), `chat.mjs` (`VERIFIED` in Node); formal crypto audit & live device test pending |
| **F-09** | P2 | Social Feed, Stories & Media Pipeline | `IMPLEMENTED_UNVERIFIED` | `SocialCirclePrivacyGuard`, `StoryExpirationEvaluator`, `ExifMetadataStripper`, `AttachmentUploadWorker` |
| **F-10** | P2 | Audio & Video Calls (WebRTC) | `IMPLEMENTED_UNVERIFIED` | `CallSignallingClient` contract; live STUN/TURN/SFU credentials `BLOCKED` |
| **F-11** | P2 | Connection Portal & Rank State Machine | `IMPLEMENTED_UNVERIFIED` | `ConnectionRankStateMachine` (18 ranks, mutual confirm, breakup archive), `connection.mjs` (`VERIFIED` in Node) |
| **F-12** | P2 | Financial Ledger, Gifts & Breakup Settlement | `IMPLEMENTED_UNVERIFIED` | `FinancialLedgerEngine` (`BigDecimal`), `GiftMemoryPolicy` (gift $\neq$ debt), `finance.mjs` (`VERIFIED` in Node) |
| **F-13** | P3 | Multi-Engine Recommendations | `IMPLEMENTED_UNVERIFIED` | `explore_proposals` SQL + `PikPulseRanker` |
| **F-14** | P3 | Relationship Analytics & Insights *(Non-AI)* | `IMPLEMENTED_UNVERIFIED` | `RelationshipAnalyticsEngine` (consent-gated analytics, private-only balance hint; AI chatbots removed per `ADR-039`) |
| **F-15** | P3 | Commitments, Promises, Self-Care & FCM | `IMPLEMENTED_UNVERIFIED` | `PromiseRecurrenceCalculator`, `SoloModeHabitTracker`, `PikNotificationChannels`, `promises.mjs` (`VERIFIED` in Node) |
| **F-16** | P3 | Safety, Moderation & Web Admin Panel | `IMPLEMENTED_UNVERIFIED` | `SafetyConsentStateHolder`, `ModerationAppealStateMachine`, `moderation.mjs` (`VERIFIED` in Node) |
| **F-17** | P4 | Scale, Load Testing, Security Audit & DR | `IMPLEMENTED_UNVERIFIED` | R8 rules, `PikTelemetryTracker`, `StrictMode`, `InAppUpdatePolicy`; live pen-test/MASTG/DR pending |
| **F-18** | P2/P3 | Pik Celebrations & Experiences (`Module Y`) | `IMPLEMENTED_UNVERIFIED` | `CelebrationCulturalFilter`, `celebration_profiles` SQL, `MOD-0008` Jaccard overlap (`VERIFIED` in Node) |
| **F-19** | P2/P3 | Pik Experience Ecosystem (10 Concepts) | `IMPLEMENTED_UNVERIFIED` | `ExperienceEcosystemModels`, `experience_sessions` SQL, `experiences.mjs` (`VERIFIED` in Node) |
| **F-20** | P1–P3 | Trust, Safety Shield, Consent Centre & DSAR | `IMPLEMENTED_UNVERIFIED` | `DsarAccountLifecycleCoordinator`, `dsar.mjs` (Tombstone + per-entry `pseudonym_id` + ML feature purge, `VERIFIED` in Node) |
| **F-21** | P1–P4 | Pik Pulse Unified Recommendation Engine | `IMPLEMENTED_UNVERIFIED` | `PikPulseRanker` (10 surfaces, pre-rank safety gate, UCB bandit) |
| **F-22** | P1–P4 | Pik Chat 11/10 Flagship Experience | `IMPLEMENTED_UNVERIFIED` | 4 fading reactions (`Happy`, `Sad`, `Rose`, `Angry`), custom themes, zero-anxiety design |
| **F-23** | FUTURE | Pik Events Ecosystem *(Post-Final)* | `NOT_STARTED` | Preserved in complete product plan (`ADR-016` / `ADR-040`) |
| **F-24** | FUTURE | Pik Creator Studio & Monetisation *(Post-Final)* | `NOT_STARTED` | Preserved in complete product plan (`ADR-016` / `ADR-040`) |
| **F-25** | REMOVED | ~~Pik Personal AI Assistant~~ | `REMOVED` | Permanently excluded (`ADR-039`); replaced by `F-28` + non-AI `F-14` |
| **F-26** | FUTURE | Pik Safety Centre Expansion *(Post-Final)* | `NOT_STARTED` | Preserved in complete product plan (`ADR-016` / `ADR-040`) |
| **F-27** | FUTURE | Pik Business & Experience Partners *(Post-Final)* | `NOT_STARTED` | Preserved in complete product plan (`ADR-016` / `ADR-040`) |
| **F-28** | P1 | PIK Customer Support System *(Human-Operated)* | `IMPLEMENTED_UNVERIFIED` | `HelpSupportScreen`, `SupportStateMachine`, `support.mjs` (`VERIFIED` in Node `18/18`), `0007` SQL |
| **F-29** | P1 | Feature Eligibility, User Levels & Entitlements | `IMPLEMENTED_UNVERIFIED` | `FeatureEligibilityEvaluator`, `eligibility.mjs` (`VERIFIED` in Node), `0008` SQL |

## 2. Sixteen Signature Features
`Memory Lane` (`F-11`) · `First Everything` (`F-11`) · `Interest Exchange` (`F-15`) · `Date Roulette` (`F-13`) · `Vibe Check` (`F-09`) · `Conversation Rescue` *(non-AI topic prompts, `F-14`)* · `Shared Bucket List` (`F-11`) · `Surprise Mode` (`F-13`) · `Compatibility Evolution` (`F-14`) · `Relationship Journal` (`F-11`) · `Love Language Explorer` (`F-14`) · `Promise Garden` (`F-15`) · `Gift Memory` (`F-12`/`F-13`) · `Solo Mode` (`F-15`) · `Connection Repair` (`F-11`) · `Social Circle` (`F-09`).

## 3. Micro-Feature Registry Highlights
`EXPL-PLC-001` (Explore Places) · `CELEB-EXP-001` (Celebrations) · `MEM-EXP-001` (Shared Memories & Tombstone) · `GROW-SLF-001` (Non-punitive Habits) · `FIN-LED-001` (`DUO WALLET` & Gifts) · `SUP-HLP-001` (Human Customer Support) · `NOTIF-SYS-001` (6 Anti-Fatigue Modes) · `TRST-SEC-001` (MASVS v2 L2) · `SAFE-MOD-001` (Safety Shield & Appeals) · `SET-PREF-001` (DSAR Export/Delete) · `A11Y-ALL-001` (TalkBack & 48dp) · `PERF-REL-001` (Offline Queue) · `LOC-REG-001` (`Asia/Kolkata`, `₹`) · `OPS-ADM-001` (Admin RBAC).
