# Pik Experiences, Chat, Celebrations & Financial Specifications

## 1. Pik Chat 11/10 (`F-08` / `F-22`)
- **Zero-Anxiety Design**: No public "left on read" shaming, no punitive streak counters, no artificial urgency timers.
- **State Machine & Ordering**: Server-authoritative `PENDING → SENT → DELIVERED → READ` (+ `FAILED`/`RETRY`), per-conversation monotonic sequence numbers (`assign_next_message_sequence` `SELECT ... FOR UPDATE`), client idempotency keys, cursor pagination, and offline Room persistence.
- **Expressive Identity**: 4 primary fading reactions (`Happy`, `Sad`, `Rose`, `Angry`), custom living themes (`DARK_UNIVERSE`, `CLEAN_LIGHT`, `PLAYFUL_CHAT`, `PERSONAL_UNIVERSE`), and 6 notification modes (`Instant`, `Quiet`, `While-using`, `Scheduled`, `Priority`, `Off`).
- **E2EE & Non-AI Rule (`ADR-039`)**: No AI reply suggestions or silent chat scraping; private message bodies exist only on-device (`@Transient decryptedBody`).

## 2. Ten Experience Ecosystem Concepts (`F-19`)
1. **Parallel Universe**: Branching interactive story from shared preferences *(strictly entertainment, never a psychological test)*.
2. **Mystery Missions**: Online, Local (strictly opt-in location, never unsafe), and Long-term collaborative missions.
3. **Time Capsule**: Future-unlocking capsules *(shared capsules require mutual consent of all participants)*.
4. **Date Roulette**: Budget/time/distance/energy-filtered 3-option generator + `Surprise Mode`.
5. **Human Bingo**: Bingo cards built from shared interests & differences.
6. **Dream Board**: `Dream → Interested → Planning → Booked → Experienced → Memory`.
7. **Personality Arcade**: Multiplayer chat mini-games (*Guess My Answer*, *Two Truths and a Lie*, *Would You Rather*, etc. — never diagnostic).
8. **City Secrets**: Community-moderated local discovery map & budget quests.
9. **Alternate Reality Calendar**: Official cultural dates + clearly labeled user-created milestones.
10. **The Human Museum**: Curated personal sections (*My Childhood*, *My Soundtrack*, *My Places*, *My People*, *My Firsts*, *My Obsessions*, *My Future*).

## 3. Pik Celebrations & Experiences (`Module Y` / `F-18`)
- **UNESCO & Cultural Respect Rule**: Distinguish open public celebrations from community-restricted rituals; **never** infer religion, caste, or ethnicity from festival participation, name, location, or photos.
- **Six Sections**:
  1. `Festival Universe` (15 categories, 21-field profile, India + international coverage).
  2. `Vibe & Belief Profile` (strictly separates `personal_belief` [private/optional], `cultural_connection`, and `celebration_preferences`; Jaccard overlap `MOD-0008` uses preferences only).
  3. `Festive Style Studio` (9 outfit modes, 4 coordination modes, wardrobe intelligence).
  4. `Festival Travel` (experience-led travel + *Cinema to Reality* with independent destination verification).
  5. `Date & Activity Studio` (Creative, Nature, Adventure, Food, Entertainment, Playful).
  6. `Shared Memories & Goals` (opt-in reminder sequence `30d..Festival day..After`).

## 4. `DUO WALLET` Financial Ledger & Commitments (`F-12`, `F-15`)
- **Double-Entry Financial Rules**: Exact decimal types (`BigDecimal` / `NUMERIC(12,2)`) — never floats; currency-aware (`INR ₹`); immutable ledger; explicit mutual agreement before debt is recorded.
- **Gifts Are Not Debt**: Stored separately in `gift_records` (`GiftMemoryPolicy`); never auto-converted to debt.
- **Breakup Settlement Workflow**: Ending a connection freezes new shared records and enters mutual-review settlement (excluding gifts) without creating automatic payment obligations.
- **Promises & Durable Scheduler**: Server-side UTC scheduler preserving user timezones (`Asia/Kolkata`) and quiet hours (`WEEKLY`, `EVERY_4_DAYS`, `CUSTOM`).
