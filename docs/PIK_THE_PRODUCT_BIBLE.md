# PIK PREMA • ISHQ • KADAL — THE PRODUCT BIBLE (Version 1.0 | 04 December 2026)

> **Status**: Product vision and requirements baseline (`v1.0`). It is NOT evidence that any feature is already implemented.
> **One-Line Definition**: *More than meeting people. More to experience together.*
> **Product Statement**: *Pik Prema Ishq Kadal is a place to discover people, express who you are, build the kind of connection you want, communicate, play, explore the world, share experiences and create memories. It does not assume every connection is romantic. It does not decide how people should feel. It gives people tools to meet, understand, communicate and experience more — while keeping choice, consent, privacy and safety at the centre.*

---

## 1. Experience Loop, Principles & Non-Goals (Ch. 1–3)
- **9-Step Experience Loop**: `Discover -> Understand -> Connect -> Communicate -> Play -> Explore -> Experience -> Remember -> Grow`.
- **10 Product Principles**: Multi-intent by default, Mutual agency, Explainable intelligence, Privacy by design, Consent before inference, Human worth is not a score, Accessible & inclusive, Real-world utility, Healthy engagement, Evidence humility.
- **7 Non-Goals**: Never claim to detect lies/diagnose/guarantee love; never infer sensitive traits (religion/caste/ethnicity/orientation/health) from name/photo/language/location/festivals; never scrape external private chats; never treat response time/read receipts/volume as proof of attraction/loyalty; never turn gifts into debts; never force a romance ladder; never expose precise location without explicit revocable consent.

---

## 2. Audience, Personas, Navigation & Core Journeys (Ch. 4–6)
- **6 Personas**: New-to-City Explorer, Friendship Builder, Dating Explorer, Quiet Communicator, Experience Planner, Community Joiner.
- **6 Primary Navigation Areas (UX Hypothesis)**: `Home` (Feed/Stories) · `Discover` (People/Intents/Groups) · `Create` (Post/Story/Reel/Event/Memory) · `Inbox` (1:1/Group/Calls/Requests) · `Explore` (Places/Food/Movies/Events/Travel/Festivals) · `You / Profile` (Identity/Preferences/Privacy/History/Settings).
- **4 Core Journeys**: New user onboarding (with age assurance + skippable adaptive profile) · Discovery-to-connection · Chat-to-experience · Connection change/ending (mutual labels only when both confirm; gifts stay gifts).

---

## 3. Core Product Systems Summary (Ch. 7–22)
- **Profile & Adaptive Questions (Ch. 7)**: Neutral UI wording (*"Profile details added"*, *"Recently updated"* — never *"low quality"* or *"untrustworthy"*); keep Profile Depth, Answer Freshness, Verification Status, and Evidence Confidence strictly separate.
- **Discovery & Social Graph (Ch. 8)**: Separate private connection edges and public follow edges; reciprocal $R(A,B)=\sqrt{S(A,B)\times S(B,A)}$ is an unvalidated prototype hypothesis, not a success probability.
- **Social Network & Messaging (Ch. 9–10)**: Audience controls, *"why am I seeing this?"* + tuning/reset controls; original 4 chat reactions (`happy`, `sad`, `rose`, `angry`) preserved; permitted vs. prohibited insight wording (e.g., *"sent 5 messages for every 10"* OK; *"cares more"* / *"losing interest"* / *"failing"* PROHIBITED).
- **Connection Portal & Trust Intelligence (Ch. 11–12)**: `Randoms -> Ready to Settle` with Bricks/Cement/Iron/Rope/Break-and-Repair UI metaphors; Trust Intelligence cites observable facts/uncertainty and never replaces human moderation.
- **Pik Pulse, Explore & Celebrations (Ch. 13–15)**: 10 Pulse surfaces (`Pik Discover`..`Pik Grow`); Explore constraints & plan workflow; Celebrations Festival Universe + belief-separated Vibe Profile + Festive Style Studio + `Dream -> Interested -> Planning -> Booked -> Experienced -> Memory`.
- **Games, Self-Love, Promises, Finance, Memories, Communities, Safety (Ch. 16–22)**: Chat mini-games & exploratory extensions (`Parallel Universe`, `Mystery Missions`, `Date Roulette`, `City Secrets`, `Personality Arcade`, `Human Museum`); Pik Grow (non-medical); Promises (weekly/4-day/custom); Expenses & Gifts (gifts excluded from breakup liabilities); Memories & Time Capsules; Social Circles; Safety/Privacy/18+ age-assurance compliance.

---

## 4. Testable Functional Requirements Baseline (Ch. 23)

| ID | Area | Requirement | Acceptance Criterion |
| :--- | :--- | :--- | :--- |
| `PIK-ACC-001` | Account | Create, recover, secure, delete account | Account lifecycle works; recovery protected; deletion explains retention exceptions |
| `PIK-AGE-001` | Age safety | Dating access restricted to eligible adults | Ineligible accounts blocked from dating discovery and dating messaging |
| `PIK-VER-001` | Verification | Verification labels identify exact check | UI never implies verification guarantees safety or honesty |
| `PIK-PRO-001` | Profile | Edit, hide, delete profile fields | Field visibility enforced on every API and client surface |
| `PIK-QST-001` | Adaptive questions | Avoid unnecessary repeats; support skip/update | History & profile state update; user can review answers |
| `PIK-DIS-001` | Discovery | Select connection intent & discovery filters | Respects intent, age, blocks, privacy, distance controls |
| `PIK-MAT-001` | Matching | Mutual interest required for mutual match | One-sided interest never shown as mutual connection |
| `PIK-SOC-001` | Social content | Create/manage posts, stories, short videos | Audience permissions, deletion, reporting work consistently |
| `PIK-CHAT-001` | Messaging | Exchange messages and supported media | Delivery state, retry, moderation, block rules tested |
| `PIK-CHAT-002` | Chat prompts | Suggestions use permitted shared context | No private message content processed without explicit separate consent |
| `PIK-CON-001` | Connection Portal | Select, change, end connection labels | Mutual labels require confirmation from both participants |
| `PIK-TRU-001` | Trust Intelligence | Cite observable evidence & uncertainty | No unsupported lie, loyalty, love, or character conclusions |
| `PIK-EXP-001` | Explore | Propose and mutually confirm activities | Budget, time, distance, source freshness visible |
| `PIK-FIN-001` | Expenses | Record and agree expense splits | Only accepted amounts included in settlement summaries |
| `PIK-FIN-002` | Gifts | Gifts remain separate from debts | Excluded from liabilities unless explicitly reclassified by mutual agreement |
| `PIK-CAL-001` | Calendar | Create plans and reminders | Time zone, recurrence, visibility, notification controls work |
| `PIK-SAF-001` | Safety | Block and report accounts/content | Blocks enforced across discovery, chat, and social surfaces |
| `PIK-PRV-001` | Privacy | Control personalisation & visibility | Consent withdrawal updates processing and downstream use |
| `PIK-DAT-001` | Data rights | Export and request deletion of data | Export complete for defined classes; deletion follows retention policy |
| `PIK-REC-001` | Recommendations | Tune or reset recommendations | Why-this explanation and negative feedback controls work |

---

## 5. UX, Data, AI, API, Quality & North-Star Metric (Ch. 24–29)
- **UX**: One primary action per screen where possible, progressive disclosure, inline privacy controls, WCAG accessibility, consistent empty/loading/offline/error/retry states.
- **Data (25 Core Entities)**: `User`, `Profile`, `ProfileAnswer`, `Interest`, `UserInterest`, `IntentPreference`, `Verification`, `Connection`, `ConnectionMilestone`, `Follow`, `Content`, `ContentInteraction`, `Conversation`, `Message`, `ConsentRecord`, `RecommendationImpression`, `Activity`, `ExperiencePlan`, `Expense`, `ExpenseShare`, `Gift`, `Goal`, `Memory`, `Report`, `Block`.
- **North-Star Metric Hypothesis**: **Weekly Meaningful Connection Experiences (WMCE)** — user-consented, user-recognised meaningful outcomes (mutually accepted connection, completed shared activity, positive group participation, saved shared memory) — NEVER raw message volume or screen time.

---

## 6. Delivery Roadmap, MVP Boundary, Risks & Open Decisions (Ch. 30–32)
- **6 Phases**: `0. Product foundation` -> `1. MVP: identity & connection` -> `2. Social layer` -> `3. Experience layer` -> `4. Connection & growth` -> `5. Intelligence expansion` -> `6. Scale & globalisation`.
- **Defensible MVP Boundary**: Account + age safety, user-controlled profile, intent selection, interest-based discovery, mutual connection, reliable chat, block/report, privacy controls, and basic activity proposals.
- **10 Key Risks**: Scope overload, cold start, trust misuse, privacy exposure, moderation capacity, calendar accuracy, financial disputes, recommendation bias, legal compliance, technology sprawl.
- **10 Open Product Decisions**: Brand/logo/pronunciation, launch geography/cohort, professional networking timing, verification/age-assurance provider by jurisdiction, chat E2EE vs. launch scope, connection label customizability, posts/stories in MVP vs. Phase 2, retention periods, calendar/place providers & licensing, moderation staffing & appeals.
- **Change Governance**: Statuses `PROPOSED`, `APPROVED`, `IN_DESIGN`, `IN_DEVELOPMENT`, `IN_TEST`, `RELEASED`, `DEFERRED`, `REJECTED`, `RETIRED`. **First Governance Rule**: *No silent scope loss.*

---

## 7. Appendices
- **Appendix A (Module Register `A01`–`A24`)**: Core (`A01`–`A07`, `A10`, `A23`, `A24`), Staged (`A15`), Later (`A08`–`A09`, `A11`–`A14`, `A16`–`A22`).
- **Appendix B (9 Required Evidence Gates Before Advanced Intelligence Ships)**: Construct definition -> Evidence review -> Licensing confirmed -> Population/language limits documented -> Provenance/consent recorded -> Offline/online validation approved -> Fairness/privacy/safety/red-team testing -> User explanation & opt-out controls -> Human review & appeal route.
- **Appendix C (Status Disclaimer)**: Baseline vision & requirements document; not a technical implementation report, legal opinion, clinical validation, or security certification.
