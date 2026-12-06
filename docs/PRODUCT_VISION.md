# Pik Prema Ishq Kadal — Product Vision

## 1. Overview
**Pik Prema Ishq Kadal (Pik)** is a modular, AI-assisted, real-time social technology platform — not simply a dating application. It combines social networking, relationship intelligence, behavioural analytics, multi-domain recommendation systems, commitments/personal growth, and shared financial management.

> **Core Differentiator**: *"Other apps help you find someone. Pik helps you discover someone, understand them, build a connection, experience things together and grow as individuals."*

## 2. Confirmed Product Decisions
- **Platform**: Android-first native application.
- **Age Policy**: Strictly **18+** with dedicated age-verification enforcement.
- **Connection Modes**: **Friends**, **Dating**, and **Casual** connections.
- **Experience Separation**: Separate social and dating experiences within one integrated application, backed by distinct recommendation policies rather than superficial feed labels.
- **Scalability Objective**: Architected to grow from hundreds of users to millions without rewriting the application, with actual capacity validated through load testing, infrastructure sizing, and production monitoring.
- **Initial Launch Geography**: India-first considerations (INR `₹`, `Asia/Kolkata` timezone support, compliance review against Indian data protection, consumer protection, platform rules, and age-verification obligations).

## 3. Core Functional Pillars (24 Required Modules A–X)
1. **Authentication & Profile Verification (A)**: Multi-modal auth, separate Age / Identity / Photo verification, scientific onboarding verification.
2. **Pik Intelligence & Adaptive Questionnaires (B, C)**: Progressive profile understanding without 200-question onboarding friction; temporal preference & contradiction tracking; Personal Knowledge Graph; evolving profile levels.
3. **Friends, Date & Casual/Interests Discovery (D)**: Independent Friends, Dating, and Casual/Interests feeds with hard intent/age/safety filters, profession-based discovery (same-profession and cross-profession), and multi-dimensional compatibility.
4. **Social Feed, Stories & Messaging (E, F, G)**: Unlimited chat (with abuse protections), Snap-like camera/filters, Instagram-like feeds & stories (server-side expiry), WebRTC audio/video calling, 4 primary expressive reactions (Happy, Sad, Rose, Angry + fading effects), custom chat themes.
5. **Connection Portal & Ranking System (H, V)**: Mutual-consent non-linear relationship progression (`Randoms` through `ReadyToSettle`, plus safety/behaviour flags), material-based animated ranks, badges, and shared milestones. Discovery recommendations pause when a committed partner is confirmed.
6. **Relationship Analytics & Communication Insights (I, J — Non-AI)**: Opt-in private message balance (exact counts shown privately only to the less-active participant), overlapping availability hours, response-time distributions, and unread/left-on-read connection-loosening alerts *(AI Conversation Assistant removed per `ADR-039`; replaced by Human Customer Support `F-28`)*.
7. **Financial Ledger & Breakup Separation (K, L)**: Double-entry-inspired shared expense ledger, custom splits, separate gift tracking (Gift Memory), settlements, and respectful breakup archive & mutual-review settlement workflow.
8. **Multi-Engine Recommendations (M, N, O, P)**: Food/restaurants/cafes, movies/cinemas, gifts (+ Gift Memory), travel/events, and local popular conversation topics.
9. **Self-Love, Hygiene, Grooming & Shared Growth (Q, R, S)**: Self-care plans, hygiene/skincare/grooming reminders, fitness/lifestyle goals, Solo Mode, and Interest Exchange (learning what the other person loves to impress/connect).
10. **Promises, Commitments & Notifications (T, U)**: Recurring promises/goals (every 4 days, weekly, custom), shared calendars/mutual availability, Promise Garden, and FCM push scheduler.
11. **Safety, Moderation & Admin Operations (W, X)**: Reporting, blocking, spam/abuse detection, human-reviewed moderation cases, appeals, and a dedicated web admin portal.

## 3.1 Signature Differentiator Features (All Mandatory)
| Feature | Function |
| :--- | :--- |
| **Memory Lane** | Timeline of shared memories and important moments |
| **First Everything** | First chat, call, date, movie, and trip |
| **Interest Exchange** | Learn something the other person loves / do to impress them |
| **Date Roulette** | Random mutually suitable date activity |
| **Vibe Check** | Voluntary daily mood-sharing |
| **Conversation Rescue** | Suggestions when conversations become quiet |
| **Shared Bucket List** | Things both want to experience |
| **Surprise Mode** | Plan a surprise based on preferences |
| **Compatibility Evolution** | Show how compatibility insights change over time |
| **Relationship Journal** | Private or mutually shared notes |
| **Love Language Explorer** | Explore preferred ways of expressing affection without rigid labels |
| **Promise Garden** | Visual garden that grows as shared commitments are completed |
| **Gift Memory** | Remember gifts, occasions, and preferences |
| **Solo Mode** | Self-improvement without needing a partner |
| **Connection Repair** | Voluntary activities to reconnect after disagreements |
| **Social Circle** | Shared groups and communities around hobbies |

## 3.2 Complete 24-Module Inventory (A–X — None May Be Discarded)
- **A.** Authentication and Profile Verification
- **B.** Pik Intelligence and Adaptive Questionnaires
- **C.** Profile Evolution and Confidence Levels
- **D.** Friends, Date and Interests Discovery
- **E.** Social Feed and Stories
- **F.** Messaging and Media Sharing
- **G.** Audio and Video Calling
- **H.** Connection Portal and Ranking System
- **I.** Relationship Intelligence
- **J.** Communication Balance Analytics
- **K.** Expense and Gift Management
- **L.** Breakup and Separation Management
- **M.** Restaurant, Food and Date Recommendations
- **N.** Movie and Entertainment Recommendations
- **O.** Gift Recommendation Engine
- **P.** Local Conversation Topic Recommendations
- **Q.** Self-Love and Personal Growth
- **R.** Hygiene, Grooming and Lifestyle Management
- **S.** Interest Exchange and Shared Activities
- **T.** Promises and Commitments
- **U.** Reminders and Notifications
- **V.** Gamification, Badges and Achievements
- **W.** Safety, Privacy and Moderation
- **X.** Administration and Analytics
- **Y.** Pik Celebrations & Experiences (Global/Indian Festivals, Belief-Separated Vibe Profile, Festive Style Studio, Festival Travel / *Cinema to Reality*, Creative Date & Activity Studio, Shared Bucket Lists — see [PIK_CELEBRATIONS_AND_EXPERIENCES.md](PIK_CELEBRATIONS_AND_EXPERIENCES.md))
- **Experience Ecosystem (10 Connected Features)**: Parallel Universe, Mystery Missions, Time Capsule, Date Roulette, Human Bingo, Dream Board, Personality Arcade, City Secrets, Alternate Reality Calendar, and The Human Museum (see [PIK_EXPERIENCE_ECOSYSTEM.md](PIK_EXPERIENCE_ECOSYSTEM.md)).
- **Trust, Safety, Consent, Voice, Accessibility & Data Vault Systems (15 Capabilities / 5 Foundational Engines / 15 Pillars)**: Safety Shield (date check-ins), Consent Centre, Social Circles, Group Adventures, First Impression Simulator, Memory Intelligence, Relationship Repair Studio, Personal Calendar, Voice Universe, Creator Studio, Social Reputation, Global Connect, Accessibility & Inclusion, Digital Well-Being, and Data Vault (see [PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md](PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md)).
- **Positioning, Pitch & 8-Layer Product Packaging**: See [PIK_POSITIONING_PITCH_AND_CATALOGUE.md](PIK_POSITIONING_PITCH_AND_CATALOGUE.md).
- **The Product Bible (v1.0 Master Requirements Baseline, `PIK-ACC-001`..`PIK-REC-001`, WMCE Metric, MVP Boundary & Appendices A–C)**: See [PIK_THE_PRODUCT_BIBLE.md](PIK_THE_PRODUCT_BIBLE.md).
- **Pik Chat 11/10 Flagship Messaging Specification (6 Layers `A`–`F`, 5 Signature Experiences, Smart Notification Modes & Quality Scorecard)**: See [PIK_CHAT_SPECIFICATION.md](PIK_CHAT_SPECIFICATION.md).
- **Document 00 — Product Constitution (`v0.1` Draft: Identity, WHO/SDT Research Foundation, Category Boundaries & 6 Hypotheses)**: See [PRODUCT_CONSTITUTION.md](PRODUCT_CONSTITUTION.md).
- **PIK-DOC-01 — Global Market, User Needs & Problem Discovery (`PM-01`–`PM-12`, India/Global Evidence & Trends)**: See [GLOBAL_MARKET_AND_PROBLEM_DISCOVERY.md](GLOBAL_MARKET_AND_PROBLEM_DISCOVERY.md).
- **PIK-DOC-02 — Target Users, Personas & User Segmentation (`SEG-01`–`12`, `P-01`–`12`, `JTBD-01`–`15`, `EX-01`–`15`, `OPP-01`–`15`, `PR-01`–`12`, `GAP-016`–`030`)**: See [TARGET_USERS_AND_SEGMENTATION.md](TARGET_USERS_AND_SEGMENTATION.md).
- **27-Area Product Feature Master List (Named Modules `ISHQ Match`..`DUO WALLET` & Established vs. Extension Tiers)**: See [PIK_FEATURE_MASTER_LIST_27.md](PIK_FEATURE_MASTER_LIST_27.md).
- **Complete 20-System Ecosystem, 5 Independent Systems (`F-23`–`F-27`), 18 Cross-Cutting Areas & Product Gap Audit**: See [PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md).

## 3.3 Mandatory 19 Questionnaire Categories
Personality · Interests · Hobbies · Communication preferences · Food · Movies · Music · Travel · Lifestyle · Profession · Ambitions · Values · Habits · Social preferences · Relationship expectations · Spending preferences · Activities · Entertainment · Personal development.

## 4. Build Strategy: Vertical Slices (P0 -> P4)
Build the architecture and data model first, then implement one complete vertical slice at a time (Android screen -> backend -> database -> security -> tests -> deployment):

| Priority | Deliverable | Completion Criteria |
| :--- | :--- | :--- |
| **P0** | Architecture & repository | Modular Gradle project + backend skeleton builds |
| **P0** | Authentication | Real registration, login, session & token management |
| **P0** | Database | Migrations, constraints, indexes, and RLS/access policies |
| **P0** | Design system | Reusable Compose Material 3 + custom components |
| **P1** | Profile & verification | Working profile CRUD and age/identity/photo verification flow |
| **P1** | Questionnaire engine | Adaptive questions persisted and scored in database |
| **P1** | Discovery | Real candidate retrieval, filtering, and multi-dimensional matching |
| **P1** | Chat | Real persisted realtime messages with delivery/read state machine |
| **P2** | Social | Stories (with server expiration), feeds, and media pipeline |
| **P2** | Connection portal | Working mutual-consent rank state machine & animations |
| **P2** | Financial tracker | Transactional expense ledger, gifts, and settlement engine |
| **P3** | Recommendations | Food, movie, gift, and local trend integrations |
| **P3** | AI intelligence | Tested models, orchestrator, and conversation/insight assistants |
| **P3** | Personal growth | Working goals, self-care routines, commitments, and reminders |
| **P4** | Scale & launch | Load testing, security audit, DR drills, and production deployment |
