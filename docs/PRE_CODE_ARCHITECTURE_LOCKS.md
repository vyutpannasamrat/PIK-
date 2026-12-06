# PIK PREMA ISHQ KADAL — PRE-CODE ARCHITECTURAL LOCKS (`GAP-PROD-001`–`007`)

**Status**: Approved Pre-Code Architecture Baseline (`ADR-018` + `ADR-019`)  
**Purpose**: Close all 7 critical pre-code gaps identified in [PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md) before scaffolding `F-01`–`F-04` (P0).

---

## 1. `GAP-PROD-001` — Ethical Monetisation & Entitlements Lock
- **Non-Paywall Guarantee**: Privacy, E2EE, 18+ age verification, block/report, `Consent Centre`, `Safety Shield`, and core `Friends` / `Dating` / `Casual` discovery and messaging are **never** paywalled.
- **V1/V2 Monetisation Model (Optional `Pik Plus` Subscription)**:
  - *Included Free*: Full core messaging, 4 reactions, 1:1/group E2EE, adaptive questionnaire, discovery & matching, basic `Explore` proposals, `Consent Centre`, and `Safety Shield`.
  - *Optional `Pik Plus`*: Cosmetic/convenience upgrades—extended `Personal Universe` chat themes & custom sticker packs, high-res `Scrapbook` / `Memory Lane` archive expansion, advanced `Celebrations` travel/itinerary templates, and convenience discovery filters.
- **Zero Client Trust**: All entitlements are verified server-side via Google Play Billing / store webhooks; the Android client never grants premium access locally.
- *(Note: `F-24` Creator payouts and `F-27` Business partner placements remain **Future / Post-Final** per `ADR-016`.)*

---

## 2. `GAP-PROD-002` — Permission-Aware Global Search Lock
Because private messages are **E2EE by default** (`ADR-018`), search is strictly split into two isolated engines:
1. **On-Device Encrypted Search (Room FTS)**:
   - Indexes decrypted local E2EE chat messages, `Scrapbook` captions, and shared links **exclusively on the user's device** inside the Keystore-encrypted Room database. Zero plaintext search queries or message text leave the device.
2. **Server-Side Federated Search (PostgreSQL `tsvector` + `pg_trgm` + RLS)**:
   - Searches **People** (filtered by active mode `Friends`/`Dating`/`Casual`, blocks, and profile visibility), **Posts/Reels** (audience-checked), **Explore/Celebrations**, and **Social Circles**.
   - Hard safety/block/18+ filters execute **before** ranking or snippet return.

---

## 3. `GAP-PROD-003` — Group Chat & `Social Circles` Governance Lock
- **E2EE Group Messaging**: Uses a standard forward-secure group E2EE protocol (e.g., Sender Keys / MLS-compatible group ratcheting) with a practical V1/V2 group cap (e.g., **64 members** for E2EE group chat) to keep key rotation fast on mobile.
- **Governance & Roles**: `Owner`, `Moderator`, `Member`. Supports invite-link revocation, explicit community-rules acceptance before posting, per-group slow mode, per-group notification mode (`Instant` / `Quiet` / `Scheduled` / `Off`), and silent group exit.
- **Mode Isolation**: Dating-only profiles and private dating photos are **never** exposed in `Social Circles` unless the user explicitly enables their `Friends`/Social profile surface.

---

## 4. `GAP-PROD-004` — E2EE Launch Scope *(Resolved via `ADR-018` + `NG-03`)*
- **Locked**: E2EE by default for 1:1 chats, group chats, voice notes, photos, videos, and files. AI assistance in chat runs via **on-device processing** or **explicit user-authorised snippet sharing**.
- **Domain Boundary (`NG-03` / `REM-061`)**: `ChatMessage` must name its local-only field `decryptedBody` (never `plaintextBody`) and mark it `@Ignore` / `@Transient` so it can never be accidentally persisted to unencrypted tables or serialized to backend APIs.

---

## 5. `GAP-PROD-005` — Cold-Start Launch City & Density Strategy Lock
- **Focused Launch Cohort**: Initial rollout targets **one primary Indian metro** (e.g., Bengaluru, `Asia/Kolkata` timezone, `₹` currency) rather than sparse nationwide launch.
- **Immediate Solo & Curated Value**: New users receive curated `City Secrets`, upcoming belief-separated `Pik Celebrations`, `Solo Mode` (`Pik Grow`), `Interest Exchange` prompts, and seeded `Social Circles` on Day 1.
- **Honest Empty States**: Zero fake/bot profiles; when strict filters return 0 matches, offer one-tap filter relaxation.

---

## 6. `GAP-PROD-006` — DSAR Export & Shared-Record Deletion Lock (`PIK-DAT-001`)
- **Data Export**: Asynchronous backend + WorkManager job producing an encrypted/signed **JSON + Media ZIP** bundle covering profile, questionnaire history, connections, expenses/gifts, promises, and user-authored posts/memories (local E2EE chat history exported directly from the user's device).
- **Account Deletion Cascading Rules**:
  - *Immediate*: Revoke all refresh/access tokens, delete credentials, and schedule purge of private profile fields, questionnaire answers, and unshared media.
  - *Shared Chat / Memories*: Replace User A's identity with a non-identifying **Tombstone** (`"Deleted Account"`) so User B's local E2EE thread and personal `Scrapbook` copy are not silently corrupted.
  - *Financial Ledger (`F-12`)*: Immutable accounting entries subject to active-dispute or statutory retention are **pseudonymised** rather than erased until settlement/retention expiry.

---

## 7. `GAP-PROD-007` — 6-Tab Screen Contracts & Navigation Lock (`core-navigation`)

Navigation 3 (`F-04`) locks six top-level destinations:

| Tab / Route | Owned Feature Modules | Core Screens & Responsibilities |
| :--- | :--- | :--- |
| **1. `Home`** | `feature/feed`, `feature/stories` | Stories strip, Social Feed, *"Why am I seeing this?"* tuning, `Vibe Check` |
| **2. `Discover`** | `feature/discovery`, `feature/matching`, `feature/social` | Mode switcher (`Friends` \| `Dating` \| `Casual`), compatibility cards, mutual-match confirmation, `Social Circles` |
| **3. `Create`** | Modal Action Sheet | Quick create: Post, Story, Reel, `Pik Moment`, `Activity/Date Proposal` |
| **4. `Inbox`** | `feature/chat`, `feature/calls` | Connection-filtered `Pik Chat` threads (`All`, `Friends`, `Dating`, `Casual`, `Circles`), E2EE 1:1/Group chat, `Pik Together` room, WebRTC Calls |
| **5. `Explore`** | `feature/recommendations` | `Pik Explore` (Food, Movies, Places, `Date Roulette`, `City Secrets`), `Pik Celebrations` (Module Y) |
| **6. `You`** | `feature/profile`, `feature/verification`, `feature/connection`, `feature/expenses`, `feature/promises`, `feature/selfcare`, `feature/intelligence`, `feature/settings` | Profile & separate Age/Identity/Photo badges, Adaptive Questionnaire, `Pik Connection` Portal, `Pik Finance` Ledger & Gifts, `Promise Garden`, `Solo Mode`, `Consent Centre`, `Security & Privacy` |

*(Auth, 18+ Age Gate, and Onboarding sit in `feature/authentication` + `feature/onboarding` as pre-main-graph routes.)*
