# PIK PREMA ISHQ KADAL — COMPLETE ECOSYSTEM ARCHITECTURE & PRODUCT GAP AUDIT

**Status**: Approved Master Architecture & Gap Audit Baseline (`v1.0`)  
**Scope**: All **20 Core Ecosystem Systems (`01`–`20`)**, **5 New Independent Systems (`F-23`–`F-27`)**, **18 Cross-Cutting Engineering & Business Areas**, and a rigorous **Product Gap Audit** prior to starting Android/Backend implementation (`F-01`).

> **Governance Rule**: Do not start coding the complete application until the full product architecture, feature registry, cross-module dependencies, legal/privacy gates, and V1/V2/V3 release boundaries are locked. No approved feature may be silently dropped.

---

## 1. The 20-System Pik Product Universe (`01`–`20`)

Every system in the 20-system universe maps directly to a tracked feature in [FEATURE_REGISTRY.md](FEATURE_REGISTRY.md) and isolated Android/Backend modules:

| # | Pik System | Core Scope | Feature ID(s) | Release Target |
| :--- | :--- | :--- | :--- | :--- |
| **01** | **Pik Identity** | Profiles, personality, separate Age/Identity/Photo verification, adaptive questionnaires (`Q_i`) | `F-02`, `F-05`, `F-06` | V1 |
| **02** | **Pik Discover** | Discover people, Friends / Dating / Casual modes, same/cross-profession discovery, communities | `F-07` | V1 |
| **03** | **Pik Match** | Compatibility, hard intent/age/block filters, mutual-interest confirmation (never 1-sided) | `F-07` | V1 |
| **04** | **Pik Chat** | 11/10 flagship messaging (6 layers `A`–`F`, 5 signatures, 15 additions, zero-anxiety design) | `F-08`, `F-22`, `F-10` | V1 (Core) / V2–V3 (Rich) |
| **05** | **Pik Feed** | Posts, photos, videos, comments, sharing, audience controls, *"why am I seeing this?"* | `F-09` | V2 |
| **06** | **Pik Stories** | Temporary updates, server-side expiration scheduler, personal moments | `F-09` | V2 |
| **07** | **Pik Reels** | Short-form videos and creator discovery | `F-09`, `F-24` | V2–V3 |
| **08** | **Pik Pulse** | Unified preference feature store + 10 specialised surface rankers + UCB exploration | `F-21` | V1 (Baseline) / V2–V3 (Full) |
| **09** | **Pik Connection** | Non-linear rank state machine (`Randoms -> ReadyToSettle`), material animations, repair/breakup archive | `F-11` | V2 |
| **10** | **Pik Trust** | Verification, `Safety Shield`, `Consent Centre`, observational Trust Intelligence (non-diagnostic) | `F-16`, `F-20`, `F-26` | V1 (Core Safety) / V2–V3 (Shield+) |
| **11** | **Pik Explore** | Places, food, movies, activities, `Date Roulette`, `City Secrets`, mutual plan confirmation | `F-13`, `F-19` | V1 (Basic Proposals) / V2–V3 (Full) |
| **12** | **Pik Celebrations** | Belief-separated global festival calendar, `Festive Style Studio`, festival travel, creative dates | `F-18` | V2 |
| **13** | **Pik Finance** | Exact-decimal immutable ledger, expense splits, gifts strictly separate from debt, breakup settlement | `F-12` | V2 |
| **14** | **Pik Memories** | `Memory Lane`, `First Everything`, `Conversation Scrapbook`, `Time Capsule`, `Conversation Chapters` | `F-11`, `F-19`, `F-22` | V2–V3 |
| **15** | **Pik Games** | `Pik Play Together`, `Human Bingo`, `Personality Arcade`, `Mystery Missions`, `Parallel Universe` | `F-19`, `F-22` | V2–V3 |
| **16** | **Pik Grow** | `Solo Mode`, self-development, `Interest Exchange`, `Love Language Explorer`, lifestyle habits | `F-15` | V2–V3 |
| **17** | **Pik Promises** | `Promise Garden`, commitments, goals, timezone-aware reminders, recurrence rules | `F-15` | V2 |
| **18** | **Pik Communities** | `Social Circles`, groups, clubs, community rules, roles, group moderation | `F-09`, `F-20`, `F-23` | V2 |
| **19** | **Pik Calendar** | Personal occasions, shared plans, `Alternate Reality Calendar`, overlapping availability | `F-15`, `F-19`, `F-20` | V2 |
| **20** | **Pik AI** | Orchestrator routing to 8 independent intelligence modules (consent-gated, evidence-humble) | `F-14`, `F-25` | V2–V3 |

---

## 2. Five New Independent Systems (`F-23`–`F-27`)

> **Scope Rule**: These five systems (`F-23`–`F-27`) are **NOT** to be implemented now. They are strictly **future development**, to be discussed, planned, and implemented **only after** the core/final Pik build (`F-01`–`F-22`) is completed. *(Core 18+ age gate, block/report, `Consent Centre`, and `F-16` moderation remain in V1/P1–P3 as already specified.)*

| ID | System | Scope & Core Capabilities | Dependencies | Key Privacy / Legal / Trust Rules | Target |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **F-23** | **Pik Events** | Public & private events, meetup creation, invitations, RSVPs, capacity/waitlist, attendance check-in, post-event memory linking | `F-02`, `F-05`, `F-07`, `F-08`, `F-18`, `F-20`, `F-27` | 18+ gate for adult/dating events; location precision masked until RSVP/mutual consent; host moderation & block enforcement | **Future (Post-Final)** |
| **F-24** | **Pik Creator** | Creator profiles, publishing studio (Posts/Reels/Guides/Celebrations), audience & community management, creator analytics, monetisation & payouts | `F-02`, `F-05`, `F-09`, `F-21`, `F-26` | Creator KYC & tax/payout compliance (India PAN/GST/TDS rules); original-content & copyright moderation; separate from private 1:1 dating graph | **Future (Post-Final)** |
| **F-25** | **Pik Personal AI** | Permission-based personal assistant for planning, recommendations, reminders, `Conversation Bridge` / `Rescue`, and daily reflection | `F-06`, `F-14`, `F-15`, `F-21`, `F-22` | Explicit per-capability opt-in; zero silent scraping of private chats; minimal context window; transparent *"Why this suggestion?"* + instant opt-out | **Future (Post-Final)** |
| **F-26** | **Pik Safety Centre** | Unified standalone safety hub expanding `F-16`/`F-20` with proactive scam/impersonation intelligence, unified appeals portal, and support workflows | `F-02`, `F-05`, `F-16`, `F-20` | Consequential moderation decisions require human review + appeal route; raw ID docs never stored unless legally required; immutable audit logs | **Future (Post-Final)** |
| **F-27** | **Pik Business** | Local business, restaurant, activity provider, event organiser, and experience partner portal (verified listings, offers, booking/RSVP handoff, partner analytics) | `F-03`, `F-13`, `F-18`, `F-23`, `F-26` | Business KYB verification; strict separation between sponsored/partner placements and organic `Pik Pulse` compatibility; clear disclosure labels (`Sponsored` / `Partner`) | **Future (Post-Final)** |

---

## 3. Eighteen Cross-Cutting Engineering & Business Areas

| Area | Current Documentation Coverage | Identified Gap / Action Required Before Implementation |
| :--- | :--- | :--- |
| **1. Onboarding** | `PRODUCT_VISION.md`, `PIK_THE_PRODUCT_BIBLE.md` | Need screen-level onboarding flow: 18+ age gate, skippable adaptive profile, permission priming (location/notifications/mic), zero-contact-scraping guarantee |
| **2. Identity** | `F-05`, `SECURITY_AND_PRIVACY.md` | Define exact state machine for Age vs. Identity vs. Photo verification + neutral UI copy rules |
| **3. Discovery** | `F-07`, `PIK_PULSE_RECOMMENDATION_ENGINE.md` | Need cold-start fallback rules (new city / low density) and explicit `Friends` vs. `Dating` vs. `Casual` policy isolation spec |
| **4. Social networking** | `F-09`, `PIK_THE_PRODUCT_BIBLE.md` | Define clear data model separation between asymmetric `Follow` edges and symmetric/mutual `Connection` edges |
| **5. Relationship pathways** | `F-11`, `FINANCIAL_AND_COMMITMENTS.md` | Finalize 18-rank transition matrix, mutual-confirmation expiry timers, and exclusive-mode discovery pause rules |
| **6. Creator ecosystem** | `PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md` | Needs dedicated `F-24` (`Pik Creator`) spec: payout ledger, creator tiering, copyright/DMCA takedown workflow |
| **7. Events** | `PIK_CELEBRATIONS_AND_EXPERIENCES.md` | Needs dedicated `F-23` (`Pik Events`) spec: public vs. invite-only vs. circle events, RSVP states, anti-spam caps |
| **8. Groups** | `F-20` (`Social Circles`) | Needs role/RBAC spec (Owner, Moderator, Member), group rules acceptance, and group-level reporting |
| **9. Notifications** | `PIK_CHAT_SPECIFICATION.md`, `F-15` | Extend the 6 smart notification modes (`Instant`, `Quiet`, `While using Pik`, `Scheduled`, `Priority`, `Off`) across Events, Promises, and Safety alerts |
| **10. Search** | Partially in `F-07`, `F-22` | **Major Gap**: No unified Global Search spec yet across People, Posts, Places, Groups, Events, and Local Encrypted/Cached Messages |
| **11. AI architecture** | `AI_MODELS.md`, `F-14`, `F-25` | Formalize on-device vs. server inference split, prompt-injection safeguards, and consent-token enforcement |
| **12. Safety** | `SECURITY_AND_PRIVACY.md`, `F-16`, `F-26` | Consolidate into `Pik Safety Centre` (`F-26`): automated triage + human moderation SLA + appeals state machine |
| **13. Privacy** | `SECURITY_AND_PRIVACY.md`, `PIK-PRV-001`, `PIK-DAT-001` | Specify concrete DSAR export bundle format (JSON/ZIP) and cascading deletion/anonymisation rules (especially for shared chats & financial ledgers) |
| **14. Monetisation** | **Missing dedicated spec** | **Major Gap**: No pricing tiers, subscription entitlements (e.g., Pik Plus/Gold equivalents without paywalling core safety), creator revenue share, or `Pik Business` ad/booking fees defined |
| **15. Administration** | `F-16` (`Module X`) | Define web admin RBAC roles, moderation queue UI requirements, fraud/scam investigation tooling, and KPI dashboards |
| **16. Infrastructure** | `SYSTEM_ARCHITECTURE.md`, `TESTING_AND_DEVOPS.md` | Lock Supabase-first modular monolith boundaries, media CDN/transcoding worker topology, and RTO/RPO targets |
| **17. Legal** | `AGENTS.md`, `SECURITY_AND_PRIVACY.md` | India DPDP Act 2023 (Rule 10 verifiable adult consent, grievance officer, data fiduciary notices), GST/TDS for creators/businesses, safety check-in liability disclaimers |
| **18. Accessibility** | `DESIGN_SYSTEM.md`, `PIK_CHAT_SPECIFICATION.md` | Formalize TalkBack semantics, minimum 48dp touch targets, reduced-motion toggles, and Indian multilingual script/IME support (Devanagari, Tamil, Telugu, etc.) |

---

## 4. Complete Pik Product Gap Audit

### 4.1 Product Bible (`PIK-ACC-001`–`PIK-REC-001`) & Prior Spec Cross-Check
- All **20 baseline functional requirements** (`PIK-ACC-001`..`PIK-REC-001`) are mapped to `F-01`–`F-22`, with **3 new extensions** (`F-23` Events, `F-24` Creator, `F-25` Personal AI, `F-26` Safety Centre, `F-27` Business) closing the platform ecosystem gaps.
- **No silent scope loss**: All 24+Y modules (`A`–`Y`) and all 16 Signature Features remain intact and tracked in [FEATURE_REGISTRY.md](FEATURE_REGISTRY.md).

### 4.2 Top 7 Critical Gaps Discovered (All Resolved via `ADR-018` & `ADR-019`)
All 7 pre-code gaps are now locked in [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) and [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md):
1. **`GAP-PROD-001` (Monetisation & Entitlements)** — *RESOLVED*: Ethical `Pik Plus` cosmetic/convenience tier; core privacy, E2EE, safety, and messaging never paywalled.
2. **`GAP-PROD-002` (Global Search)** — *RESOLVED*: Dual engine—on-device Room FTS for E2EE chats + server PostgreSQL `tsvector`/`pg_trgm` + RLS for public/permitted entities.
3. **`GAP-PROD-003` (Group Chat & Governance)** — *RESOLVED*: E2EE group messaging (64-member cap), `Owner`/`Moderator`/`Member` roles, slow-mode, and strict Dating-mode isolation.
4. **`GAP-PROD-004` (E2EE vs. AI Scope)** — *RESOLVED via `ADR-018`*: E2EE by default for 1:1/group chats & media; chat AI via on-device processing or explicit user-shared snippets.
5. **`GAP-PROD-005` (Cold-Start City)** — *RESOLVED*: Single-metro launch cohort (`Asia/Kolkata`, `₹`), Day-1 `Solo Mode`/`City Secrets`/`Celebrations`, zero fake profiles.
6. **`GAP-PROD-006` (DSAR Deletion vs. Shared Records)** — *RESOLVED*: Async JSON+Media ZIP export, non-identifying Tombstones for shared memories, and pseudonymised immutable financial ledger retention.
7. **`GAP-PROD-007` (6-Tab Screen Contracts)** — *RESOLVED*: Locked `Home`, `Discover`, `Create`, `Inbox`, `Explore`, `You` Navigation 3 routes and feature-module ownership.

### 4.3 Competitor Parity vs. Pik Differentiators

| Capability | WhatsApp | Instagram | Snapchat | Hinge / Bumble | Meetup / Eventbrite | **Pik Prema Ishq Kadal** |
| :--- | :---: | :---: | :---: | :---: | :---: | :--- |
| Fast offline-first chat & calls | Yes | Partial | Partial | Basic | No | **Yes** (`F-08`, `F-10`, `F-22`) |
| Social Feed, Stories & Reels | Status only | Yes | Stories | No | No | **Yes** (`F-09`) |
| Multi-intent (Friends + Dating + Casual) | No | No | No | Partial (Bumble BFF) | Friends/Events | **Yes, isolated policies** (`F-07`) |
| Zero-anxiety chat (no streak shaming) | Yes | Yes | **No** | Partial | N/A | **Yes, explicit principle** (`F-22`) |
| Shared Experiences, Games & Finance | No | No | Mini-games | Prompts only | Events only | **Yes** (`F-12`, `F-18`, `F-19`, `F-23`) |
| Non-linear Relationship & Memory Portal | No | No | Memories | No | No | **Yes** (`F-11`, `F-22`) |
| Belief-separated Cultural Celebrations | No | No | No | No | Partial | **Yes** (`F-18`) |

### 4.4 Cross-Module Dependency Graph

```mermaid
flowchart TD
    F01["F-01 Repo & Gradle"] --> F02["F-02 Auth & Sessions"]
    F01 --> F04["F-04 Design System & Nav3"]
    F03["F-03 Postgres, Migrations & RLS"] --> F02
    F02 --> F05["F-05 Profile & 18+ Verification"]
    F05 --> F06["F-06 Adaptive Questionnaire"]
    F05 --> F26["F-26 Pik Safety Centre"]
    F05 --> F07["F-07 3-Mode Discovery & Match"]
    F06 --> F07
    F07 --> F08["F-08 / F-22 Pik Chat"]
    F05 --> F09["F-09 Feed, Stories & Reels"]
    F08 --> F10["F-10 WebRTC Calls"]
    F08 --> F11["F-11 Connection Portal"]
    F11 --> F12["F-12 Financial Ledger & Gifts"]
    F07 --> F21["F-21 Pik Pulse Engine"]
    F09 --> F21
    F21 --> F13["F-13 Explore & Recommendations"]
    F21 --> F18["F-18 Pik Celebrations"]
    F08 --> F23["F-23 Pik Events"]
    F18 --> F23
    F09 --> F24["F-24 Pik Creator"]
    F14["F-14 Pik AI Orchestrator"] --> F25["F-25 Pik Personal AI"]
    F23 --> F27["F-27 Pik Business"]
    F13 --> F27
```

### 4.5 Technical Feasibility & Complexity Rating
- **Low–Medium Complexity (V1 Core)**: `F-01`–`F-06`, `F-07` (rule-based + PostGIS), `F-08` (Phase 1 chat), `F-26` (core block/report/age gate).
- **Medium–High Complexity (V2 Experience)**: `F-09` (media transcoding + moderation), `F-10` (WebRTC TURN/SFU), `F-11` (rank state machine), `F-12` (exact-decimal ledger), `F-18` (festival calendar), `F-22` (Phase 2–3 `Pik Together` real-time rooms, `Voice Identity`), `F-23` (`Pik Events`).
- **High Complexity (V3 Scale & AI)**: `F-21` (10-surface `Pik Pulse` ranking + UCB bandits), `F-24` (`Pik Creator` payouts/analytics), `F-25` (`Pik Personal AI` consent-gated context engine), `F-27` (`Pik Business` KYB + bookings), `F-17` (DR/load testing/OWASP MASVS audit).

### 4.6 Privacy, Safety & Legal Gates (Mandatory)
1. **18+ Verifiable Adult Consent (DPDP Act 2023)**: Hard gate before dating discovery, dating messaging, or adult events; separate Age vs. Identity vs. Photo verification.
2. **Consent Before Inference**: `Pik Personal AI` (`F-25`) and `Pik Context Engine` (`F-22`) require explicit opt-in; never infer religion, caste, ethnicity, or health.
3. **Financial & Payout Compliance**: Exact-decimal ledger (`F-12`), gifts never converted to debt, Indian KYC/PAN/GST/TDS compliance for `F-24` (`Pik Creator`) and `F-27` (`Pik Business`).
4. **Human-in-the-Loop Moderation**: `Pik Safety Centre` (`F-26`) handles consequential bans/suspensions with human review and appeal workflows.

### 4.7 Recommended Release Phasing (`V1` -> `V2` -> `V3+`)
- **V1 (MVP — Safe Identity, Discovery & Reliable Chat)**:
  - `F-01`–`F-04` (P0 foundation)
  - `F-05` (18+ gate + profile), `F-06` (core adaptive onboarding), `F-07` (Friends/Dating/Casual discovery + mutual match), `F-08` + `F-22 Phase 1` (reliable offline-first chat, 4 reactions, `Dark Universe`/`Clean Light`), `F-26` Core (block, report, `Consent Centre` basics), `F-13` Basic (mutual activity proposals).
- **V2 (Social, Connection, Celebrations & Shared Experiences)**:
  - `F-09` (Feed, Stories, Reels baseline), `F-10` (WebRTC calls), `F-11` (Connection Portal), `F-12` (Expenses & Gifts), `F-15` (Promises & Calendar), `F-18` (Pik Celebrations), `F-19` (Core interactive games), `F-20` (`Safety Shield` date check-ins, `Social Circles`), `F-22 Phase 2–3` (`Pik Voice World`, `Scrapbook`, `Pik Play Together`, `Pik Shared World`), `F-23` (`Pik Events`).
- **V3+ (Ecosystem Scale, Creator, Personal AI & Business)**:
  - `F-21` (Full 10-surface `Pik Pulse` + bandits), `F-22 Phase 4` (`Pik Replay`, `Message Studio`, `Live Together`), `F-24` (`Pik Creator` & monetisation), `F-25` (`Pik Personal AI`), `F-27` (`Pik Business` partners), `F-17` (Scale, Load Testing, Security Audit & DR).

---

## 5. Recommended Next Steps (Before Writing App Code)
1. **Close the 7 Critical Gaps** (`Monetisation`, `Global Search`, `Group Chat`, `E2EE Launch Scope`, `Cold-Start City`, `DSAR Shared-Record Rules`, `6-Tab Screen Contracts`).
2. **Author Individual Specs for the 5 New Systems** (`F-23` Events, `F-24` Creator, `F-25` Personal AI, `F-26` Safety Centre, `F-27` Business) or lock their V1/V2 API & schema boundaries.
3. **Lock P0 Engineering Foundation (`F-01`–`F-04`)**: Gradle module graph, PostgreSQL core schema + RLS, auth/session model, and `core-designsystem` tokens.
