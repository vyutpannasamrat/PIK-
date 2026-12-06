# PIK PREMA ISHQ KADAL — WORKSPACE ENGINEERING RULES

You are building **Pik Prema Ishq Kadal (Pik)** — a production-oriented, modular, AI-assisted, real-time Android social platform (18+, Friends / Dating / Casual connections) with relationship intelligence, behavioural analytics, recommendation systems, and financial management.

These rules are **permanent and mandatory** for every session in this workspace.

---

## 1. Mandatory Session Workflow (Pik Engineering Brain)

Before starting any implementation task:
1. Read [docs/PRODUCT_VISION.md](docs/PRODUCT_VISION.md)
2. Read [docs/FEATURE_REGISTRY.md](docs/FEATURE_REGISTRY.md)
3. Read [docs/CURRENT_STATUS.md](docs/CURRENT_STATUS.md)
4. Inspect the relevant source code and [docs/DECISION_LOG.md](docs/DECISION_LOG.md).

After every significant task:
1. Run relevant tests (a successful build alone does NOT establish feature completion).
2. Update [docs/FEATURE_REGISTRY.md](docs/FEATURE_REGISTRY.md) and [docs/CURRENT_STATUS.md](docs/CURRENT_STATUS.md).
3. Update technical docs (`SYSTEM_ARCHITECTURE.md`, `DATABASE_SCHEMA.md`, `API_CONTRACTS.md`, `EVENT_CATALOG.md`) if contracts changed.
4. Record architectural decisions in [docs/DECISION_LOG.md](docs/DECISION_LOG.md), plus incomplete work, known issues, and the next task.
5. Never assume a feature is implemented just because its UI exists.

---

## 2. Confirmed Product & Scope Rules

- **Android-first**, **strictly 18+**.
- Supports **Friends**, **Dating**, and **Casual** connections with **separate social and dating experiences** within one integrated application (separate recommendation policies, not just labels on one feed), including **same-profession and cross-profession discovery**.
- **All 24 Product Modules (A–X) + Module Y (`Pik Celebrations & Experiences`) & 16 Signature Features** (`Memory Lane`, `First Everything`, `Interest Exchange`, `Date Roulette`, `Vibe Check`, `Conversation Rescue`, `Shared Bucket List`, `Surprise Mode`, `Compatibility Evolution`, `Relationship Journal`, `Love Language Explorer`, `Promise Garden`, `Gift Memory`, `Solo Mode`, `Connection Repair`, `Social Circle`) are mandatory. **No feature may be silently removed or replaced with a mock, fake button, or placeholder.**
- **Celebrations & Cultural Respect Rule**: Separate religious belief (optional/private) from cultural connection and celebration preferences (`docs/PIK_CELEBRATIONS_AND_EXPERIENCES.md`). Never infer religion, caste, or ethnicity from festival participation, name, location, or photos; distinguish open public events from community-restricted rituals.
- **Design Identity**: Never use generic dating-app templates, generic blue-and-white SaaS UIs, or repetitive purple gradient cards. Build a bold, expressive, youthful, playful, accessible design system with custom typography, dark/light themes, and **4 primary expressive chat reactions** (`Happy`, `Sad`, `Rose`, `Angry` with fading animations).
- Target geography initially includes **India** (currency examples in ₹, `Asia/Kolkata` timezone support, Indian data/consumer/age-verification legal review required before launch).

---

## 3. Android Engineering Stack & Structure

- **Language & UI**: Kotlin, Jetpack Compose, Material 3 + custom design system, Navigation 3.
- **Architecture**: Clean Architecture + MVVM (Presentation -> Domain -> Data), unidirectional data flow, lifecycle-aware state collection (`StateFlow` / `SharedFlow`), Kotlin Coroutines.
- **Core Libraries**: Hilt (DI), Room (local DB), DataStore (preferences), Retrofit + OkHttp, Kotlin Serialization, WorkManager, Paging 3, Coil, CameraX, Media3, Macrobenchmark.
- **Build**: Modular Gradle projects with a version catalog (`gradle/libs.versions.toml`).
- **Repository Layout**:
  - `app/`
  - `core/`: `core-common`, `core-designsystem`, `core-database`, `core-network`, `core-security`, `core-navigation`, `core-analytics`, `core-notifications`, `core-testing`
  - `feature/`: `authentication`, `onboarding`, `verification`, `profile`, `discovery`, `matching`, `social`, `feed`, `stories`, `chat`, `calls`, `connection`, `intelligence`, `expenses`, `gifts`, `recommendations`, `promises`, `selfcare`, `achievements`, `settings`, `safety`
  - `domain/`, `data/`, `build-logic/`, `docs/`
- **Module Isolation**: Features must be independently testable with their own UI, domain logic, data access, and contracts. One feature module (e.g., `expenses`) must **never** directly access another feature's database tables (e.g., `chat`); communicate via defined interfaces and domain events.

---

## 4. Backend & Data Engineering Rules

- **Database**: PostgreSQL (with PostGIS for geospatial, pgvector for vector search). Evaluate **Supabase** as the initial managed backend (auth, Postgres, storage, realtime, server functions) while keeping modules clean so services can be extracted only when measured traffic/ownership justifies it. **Never start with 20 microservices.**
- **Backend Modules**: Identity, Verification, Profile, Questionnaire, Discovery, Matching, Messaging, Media, Social, Connection, Intelligence, Financial, Recommendations, Commitments, Notification, Safety, Administration.
- **API Standard**: REST `/api/v1/*` + WebSockets / managed realtime. Every endpoint MUST enforce authentication, resource-level authorization, input validation, rate limiting, consistent error responses, request correlation IDs, idempotency for sensitive mutations, API versioning, and audit logging.
- **Zero Client Trust**: Never trust the client to calculate financial settlements, award verification badges, or promote relationship ranks.
- **Database Rules**:
  - UUID primary keys, foreign keys, unique & check constraints, optimistic concurrency control.
  - Exact decimal types for money — **never floating-point**.
  - Store timestamps in **UTC**; preserve user timezones for scheduling.
  - Database migrations with rollback strategies; row-level security (RLS) where appropriate.
  - Immutable audit logs for sensitive actions; soft deletion only where justified; keep media outside the primary relational DB.
  - **Transactional Outbox** pattern for event publication; assume **at-least-once** delivery and build **idempotent consumers**.

---

## 5. Realtime, Media & Calling

- **Messaging**: Server-authoritative state (`PENDING -> SENT -> DELIVERED -> READ` + failure/retry), conversation sequence numbers, idempotency keys, cursor-based pagination, Room offline cache, FCM push notifications.
- **E2EE Trade-off**: Do NOT promise both unrestricted server-side AI message analysis and full end-to-end encryption.
- **Media Pipeline**: Camera/Gallery -> local validation -> upload authorization (signed URLs) -> object storage -> async media processing queue (compression/thumbnails, WebP/JPEG, H.264) -> moderation -> metadata persistence -> authorized delivery. Stories require a server-side expiration scheduler/cleanup.
- **Calls**: WebRTC with signalling server, STUN, TURN relay, and SFU for multi-party calls.

---

## 6. Relationship Analytics, Customer Support & Financial Rules

- **No AI Chatbots / No LLMs (`ADR-039`)**: Pik permanently excludes all AI chatbots, AI assistants, AI companions, and external LLM providers (OpenAI, ChatGPT, Gemini, Claude, etc.). All customer support is strictly **human-operated** (`F-28`).
- **Relationship Analytics Engine (`F-14`, Non-AI)**: Deterministic, consent-gated analytics modules (Profile Analytics, Compatibility Scoring, Local Discovery, Gift Memory Rules, Connection Insights, Personal Growth, Safety Rules). Preserves the **Analysis** component as a non-AI deterministic subsystem.
- **Measurements & Ethics**:
  - **Scientific Evidence Mandate**: *Systematically collect, evaluate and synthesise existing scientific evidence, then build models whose limitations are explicitly documented.*
  - Track 4 distinct profile metrics: *Profile completeness*, *Evidence confidence*, *Preference stability*, *Profile freshness*.
  - Contradiction engine is a **temporal preference model**, NOT a lie detector.
  - Never claim to diagnose psychological conditions, detect lies, or predict relationship success with a single score.
  - Incompatible intentions act as **hard filters**; missing data is NOT incompatibility.
- **Financial Ledger**:
  - Double-entry-inspired immutable ledger.
  - **Gifts must be recorded separately and NEVER automatically counted as debt.**
  - Ending a connection freezes new shared records and enters the mutual-review breakup settlement workflow; breaking up never automatically creates a payment obligation.
- **Connection State Machine**: Non-linear progression (`Randoms`, `Stranger`, `Pik`, `Hi`, `Hello`, `Friend`, `CloseFriend`, `BestFriend`, `Crush`, `Date`, `Partner`, `Love`, `TrueLove`, `Prema`, `Ishq`, `Kadal`, `PartnerForLife`, `ReadyToSettle`) with material-based animations (loose bricks -> cement -> iron -> threads -> bridge -> glowing/living monument), mutual consent, explicit confirmation, reversal/rejection/expiry/termination, breakup archive (never silent deletion), and pausing external discovery when an exclusive partner is confirmed. Rank definitions stored on backend.
- **Private Balance & Health**: Message balance comparisons are shown privately only to the less-active participant (never public/shaming); prolonged unread/left-on-read patterns flag connection loosening privately; overlapping availability hours are surfaced constructively.

---

## 7. Security, Quality & Autonomous Development

- **Security**: Follow **OWASP MASVS** for Android (Keystore, encrypted local storage, TLS) and API security standards. Keep **Age Verification**, **Identity Verification**, and **Photo Verification** as separate concepts. Never store raw ID documents unless legally/operationally required. Human review + appeals required for consequential moderation decisions. Never log passwords, tokens, private messages, or sensitive PII.
- **Environments & DevOps**: Maintain `local`, `staging`, and `production` with separate DBs/secrets/buckets. GitHub Actions CI/CD, Docker, Terraform/OpenTofu, OpenTelemetry observability, tested backup/recovery drills (RTO/RPO).
- **Build Priority**: Follow vertical slices in order: **P0** (Repo/Arch, Auth, DB/Migrations, Design System) -> **P1** (Profile/Verification, Questionnaire, Discovery, Chat) -> **P2** (Social, Connection Portal, Financial Tracker) -> **P3** (Recommendations, AI Intelligence, Personal Growth) -> **P4** (Scale, Load Testing, Security Audit, Launch).
- **Third-Party Blockers**: Never invent credentials, API keys, verification providers, or payment results. Create interfaces, config docs, and test doubles, then mark production integration as `BLOCKED`. Never fake success responses.

Full specifications live in `docs/` ([README.md](docs/README.md)):
- [PRODUCT_CHARTER_AND_VISION.md](docs/01_PRODUCT/PRODUCT_CHARTER_AND_VISION.md) | [FEATURE_MASTER_CATALOG.md](docs/01_PRODUCT/FEATURE_MASTER_CATALOG.md) | [EXPERIENCES_AND_CELEBRATIONS.md](docs/01_PRODUCT/EXPERIENCES_AND_CELEBRATIONS.md)
- [SYSTEM_AND_ANDROID_ARCHITECTURE.md](docs/02_ARCHITECTURE/SYSTEM_AND_ANDROID_ARCHITECTURE.md) | [DATA_AND_API_SPECIFICATION.md](docs/02_ARCHITECTURE/DATA_AND_API_SPECIFICATION.md) | [CUSTOMER_SUPPORT_SYSTEM.md](docs/02_ARCHITECTURE/CUSTOMER_SUPPORT_SYSTEM.md) | [FEATURE_ELIGIBILITY_AND_LEVELS.md](docs/02_ARCHITECTURE/FEATURE_ELIGIBILITY_AND_LEVELS.md)
- [SECURITY_E2EE_AND_PRIVACY.md](docs/03_SECURITY_AND_PRIVACY/SECURITY_E2EE_AND_PRIVACY.md) | [TRUST_SAFETY_AND_MODERATION.md](docs/03_SECURITY_AND_PRIVACY/TRUST_SAFETY_AND_MODERATION.md)
- [RELATIONSHIP_ANALYTICS_AND_MODELS.md](docs/04_ANALYTICS_AND_RESEARCH/RELATIONSHIP_ANALYTICS_AND_MODELS.md) | [PSYCHOLOGY_AND_SCIENTIFIC_FOUNDATION.md](docs/04_ANALYTICS_AND_RESEARCH/PSYCHOLOGY_AND_SCIENTIFIC_FOUNDATION.md) | [RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md](docs/04_ANALYTICS_AND_RESEARCH/RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md)
- [ENGINEERING_BACKLOG_AND_READINESS.md](docs/05_GOVERNANCE_AND_DELIVERY/ENGINEERING_BACKLOG_AND_READINESS.md) | [DECISION_LOG.md](docs/05_GOVERNANCE_AND_DELIVERY/DECISION_LOG.md) | [CURRENT_STATUS.md](docs/05_GOVERNANCE_AND_DELIVERY/CURRENT_STATUS.md) | [CLEANUP_AND_REMOVAL_LOG.md](docs/05_GOVERNANCE_AND_DELIVERY/CLEANUP_AND_REMOVAL_LOG.md)
