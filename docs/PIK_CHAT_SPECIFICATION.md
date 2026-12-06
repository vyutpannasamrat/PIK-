# PIK CHAT — THE 11/10 MESSAGING SPECIFICATION

**Status**: Approved Product & Architecture Specification  
**Module Scope**: `feature/chat` (`F-08` Core Messaging + `F-22` Pik Chat 11/10 Flagship Experience)  
**Primary Principle**: Messaging is not just one feature inside Pik—it is the habit-forming centre of Pik. People should return because conversations are enjoyable, effortless, expressive, personal, playful, and emotionally comfortable—**never** because the app creates anxiety about unread messages, streaks, response times, or losing attention.

---

## 1. Strategic Positioning & Differentiation

| Platform | Core Strength | Pik Chat Integration |
| :--- | :--- | :--- |
| **WhatsApp** | Exceptionally practical, fast, reliable everyday utility | Sub-second delivery, offline-first Room cache, clean voice/media/replies, zero clutter |
| **Instagram DM** | Tightly connected to social content, reels, stories, and sharing | Seamless sharing of Pik Posts, Stories, Reels, Dates, Celebrations, and Experiences |
| **Snapchat** | Casual, visual, low-stakes, playful communication | Ephemeral/expressive moments, living themes, playful reactions, shared visual canvas |
| **Pik Chat** | Combines all three + shared relationship intelligence & play | Shared memories, co-play games, living themes, consent-gated AI assistance, zero streak anxiety |

---

## 2. Five Human Needs & Empirical Grounding

Grounded in **Self-Determination Theory (SDT)** and empirical instant-messaging research (including 46-user IM studies and 2019/2023 notification field experiments):
1. **Relatedness**: Feeling genuinely connected, heard, and remembered without performative pressure.
2. **Autonomy**: Full control over pace, visibility, notification rhythm, privacy boundaries, and AI involvement.
3. **Competence**: Effortless expression—finding the right words, tone, language, or activity without friction.
4. **Playfulness**: Low-stakes micro-interactions, co-play games, expressive animations, and visual surprises.
5. **Continuity**: Conversations that carry shared history (memories, promises, plans, milestones) rather than disappearing into an endless scroll.

### Five Core Conversation States
Every interaction in Pik Chat maps cleanly to one of five states:
1. **Open**: Entering a calm, legible, theme-matched space with clear context.
2. **Express**: Typing, speaking, reacting (`Happy`, `Sad`, `Rose`, `Angry`), drawing, or sharing media effortlessly.
3. **Understand**: Multilingual clarity, tone/context support (strictly user-invoked), and shared memory recall.
4. **Continue**: Seamless transition from chat into shared plans, games, dates, expenses, or promises.
5. **Return**: Low-pressure re-entry (smart notification modes, `Pik Reply Rhythm`, zero shaming).

---

## 3. Eight Pillars of Pik Chat

1. **Zero-Anxiety Design**: No public "left on read" shaming, no punitive streak counters, no artificial urgency timers.
2. **Reliability First**: Server-authoritative message state (`PENDING -> SENT -> DELIVERED -> READ` + failure/retry), sequence numbers, idempotency keys, cursor pagination, and offline Room persistence.
3. **Expressive Identity**: Custom typography, 4 signature fading reactions (`Happy`, `Sad`, `Rose`, `Angry`), and 4 living chat themes.
4. **Social + Relationship Native**: Share profiles, posts, reels, celebrations, dates, bucket-list items, and promises natively inside the thread.
5. **Play Together**: Built-in synchronous and asynchronous micro-games and rituals inside the chat.
6. **Consent-Gated Intelligence**: AI assists **only** when explicitly invoked by the user, with minimal context and clear E2EE/privacy boundaries (never promise both unrestricted server-side AI analysis and full E2EE).
7. **Calm Presence & Boundaries**: Respects `Consent Centre` rules, availability windows, and user-chosen notification modes.
8. **Zero-Friction Adoption**: Deep links and shareable game/experience invites without forced contact-list uploads.

---

## 4. Six-Layer Architecture (`A`–`F`)

### Layer A — Messaging Engine Baseline
- **Delivery & Ordering**: WebSockets / managed realtime + REST `/api/v1/chats/*` fallback; per-conversation monotonic sequence numbers; client-generated idempotency keys.
- **State Machine**: `PENDING -> SENT -> DELIVERED -> READ` (plus `FAILED` with one-tap retry).
- **Offline & Sync**: Room local cache for instant launch, draft persistence, queued outbound mutations, cursor-based history pagination, and FCM push wakeup.
- **Media Pipeline**: Camera/Gallery -> local validation -> signed upload URL -> object storage -> async compression/thumbnails -> moderation -> authorized delivery.

### Layer B — Expressive Composer
- Rich text, swipe-to-reply, edit/delete with clear audit state, multi-attachment picker (photos, video, voice, location with explicit consent, celebration invites, gift memories, split expenses).
- **4 Primary Expressive Reactions**: `Happy`, `Sad`, `Rose`, `Angry` with custom physics and fading animations (stored via structured reaction events).
- Adaptive composer bar that stays clean by default and expands on intent.

### Layer C — Five Signature Experiences + Three Exploratory Concepts

#### Five Signature Experiences
1. **Pik Moments**: Turn any meaningful message, photo, or exchange into a saved milestone linked to `Memory Lane` / `First Everything` / `Connection` without leaving chat.
2. **Pik Play Together**: Lightweight in-chat co-play (`Human Bingo`, `20 Questions`, `Date Roulette`, `Would You Rather`, `Personality Arcade` micro-rounds) playable live or async.
3. **Pik Conversation Canvas**: A shared, persistent mini-space pinned to the thread for doodles, mood boards, shared bucket-list items, and date plans.
4. **Pik Voice World**: High-clarity voice notes with waveform scrubbing, playback speed (`1x`/`1.5x`/`2x`), optional opt-in transcription, and seamless handoff to WebRTC voice/video calls.
5. **Pik Chat Themes**: Living visual atmospheres tailored per conversation or globally (see Section 6).

#### Three Exploratory Concepts (P2–P3 Validation)
1. **Pik Replay**: Opt-in curated highlight reel of a connection's favorite moments, milestones, and shared inside jokes.
2. **Pik Message Studio**: Creative message framing (postcards, celebration cards, surprise reveal envelopes with timed/tap-to-open reveals).
3. **Pik Live Together**: Synchronized co-browsing/co-watching of Pik Reels, Celebrations, or local date discoveries inside an active chat session.

### Layer D — Conversation Intelligence (Strictly Consent-Gated & E2EE-Compatible)
- **E2EE by Default + AI Boundary**: Private 1:1 and group chats are **end-to-end encrypted by default** (Section 10.1 of [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md)), so Pik's servers cannot secretly read or analyse private conversations.
- **Explicit Invocation Only**: Features such as `Conversation Rescue`, tone clarity, multilingual translation, or `First Impression` tips run **only** via **on-device processing** or **explicit user-authorised sharing** of the selected snippet when the user taps an explicit action.
- **Observational Discipline**: Follows Volume V (`Linguistics & Communication`): messages are observable evidence, never treated as proof of internal emotion, deception, or commitment.

### Layer E — Presence Without Pressure & `Pik Reply Rhythm`
- **No Shaming Mechanics**: Message balance insights (from `PIK_PSYCHOLOGY_AND_RELATIONSHIP_INTELLIGENCE.md`) are surfaced privately only to the less-active participant as gentle reflection, never as public scores or guilt triggers.
- **Pik Reply Rhythm**: Users can optionally signal their current communication pace (e.g., *Deep Focus*, *Slow & Thoughtful*, *Up for Live Chat*) and view overlapping availability hours constructively.
- **Granular Read/Typing Controls**: Configurable per-connection or via `Consent Centre`.

### Layer F — Chat Organisation & Control
- **Connection-Aware Filtering**: Separate/filterable views for `Friends`, `Dating`, `Casual`, `Groups/Social Circles`, and `Unread/Pinned`—honoring Pik's separate social and dating experiences.
- **Safety Integration**: One-tap mute, block, report, media-save restriction, and `Safety Shield` date check-in shortcuts directly in thread settings.

---

## 5. Smart Notification Modes

Informed by 2019 & 2023 notification batching and interruption field experiments, Pik Chat provides 6 explicit notification modes:
1. **Instant**: Real-time push for immediate 1:1 conversations.
2. **Quiet**: Silent delivery to inbox without sound, vibration, or lock-screen clutter.
3. **While using Pik**: In-app banners/badges only; zero OS push interruptions when closed.
4. **Scheduled**: Batched digests delivered at user-chosen windows (e.g., 12:30 PM & 8:30 PM in user's local timezone).
5. **Priority**: Bypass quiet/scheduled rules **only** for user-starred close connections or `Safety Shield` alerts.
6. **Off**: Complete notification silence for a thread or globally.

---

## 6. Four Visual Chat Themes

Aligned with `DESIGN_SYSTEM.md` (bold, expressive, youthful, accessible; no generic blue-and-white SaaS or repetitive purple gradients):
1. **Dark Universe**: Deep cosmic obsidian surfaces, high-contrast typography, subtle constellation accents.
2. **Clean Light**: Crisp warm-paper daylight palette with sharp editorial contrast and calm whitespace.
3. **Playful Chat**: Vibrant coral/amber/mint expressive accents with tactile bubble physics.
4. **Personal Universe**: Dynamic theme reflecting the shared `Connection` rank material progression (loose bricks -> cement -> iron -> threads -> bridge -> living monument) and user-selected accent palette.

---

## 7. Four-Phase Delivery Plan

| Phase | Scope | Priority Alignment |
| :--- | :--- | :--- |
| **Phase 1: Core Reliable Chat** | Layer A (realtime + Room offline cache, `PENDING->SENT->DELIVERED->READ`, cursor pagination), Layer B (text, replies, media, 4 fading reactions), `Dark Universe` & `Clean Light`, Notification Modes (`Instant`, `Quiet`, `Off`) | **P1** (`F-08`) |
| **Phase 2: Expressive & Social Chat** | `Pik Voice World`, `Pik Moments`, `Pik Chat Themes` (`Playful Chat`, `Personal Universe`), Connection-aware inbox filters, `Consent Centre` & `Safety Shield` inline controls | **P2** (`F-08` / `F-22`) |
| **Phase 3: Play, Canvas & Intelligence** | `Pik Play Together`, `Pik Conversation Canvas`, `Pik Reply Rhythm`, `Scheduled` & `While using Pik` notification batching, user-invoked Layer D Intelligence | **P2–P3** (`F-22`) |
| **Phase 4: Exploratory & Rich Media** | `Pik Replay`, `Pik Message Studio`, `Pik Live Together`, Macrobenchmark latency tuning & scale hardening | **P3–P4** (`F-22`) |

---

## 8. Pik Chat Quality Scorecard

Every release of Pik Chat is evaluated against five non-negotiable quality gates:
1. **Speed & Reliability**: Local thread open < 100 ms (Room cache); p95 realtime send-to-ack < 300 ms; 0% silent message loss on reconnect.
2. **Emotional Comfort**: Zero streak-anxiety mechanics; 100% explicit consent for AI features and location sharing.
3. **Expressiveness**: All 4 primary reactions (`Happy`, `Sad`, `Rose`, `Angry`) and 4 themes meet WCAG AA contrast and 60fps animation targets.
4. **Habits Without Addiction**: Healthy retention measured by meaningful mutual exchanges (`WMCE`) rather than raw notification-driven opens.
5. **Organic Adoption**: Deep links (`pik.app/chat/...`, `pik.app/play/...`) and shareable game invites work without forced contact-book scraping.

---

## 9. Fifteen Additions to Make Pik Chat Extraordinary

### 9.1 Conversation Experience
1. **Pik Voice Identity**: Personal voice identity through voice notes, expressive audio reactions, voice snippets, and custom voice greetings—preserving the authenticity of the user's actual voice (no unauthorized synthetic voice cloning).
2. **Interactive Messages**: Structured in-thread interactive cards beyond text/media—polls, questions, countdowns, quizzes, mini challenges, RSVP cards, and collaborative responses.
3. **Pik Conversation Scrapbook**: Automatically organises memories that users **deliberately** save (photos, important messages, voice notes, plans, memorable moments) with co-contribution from both participants.
4. **Living Reactions**: Richer expression built on Pik's 4 primary reactions (`Happy`, `Sad`, `Rose`, `Angry`)—animated reactions, custom reaction combinations, contextual stickers, and personalised response effects, with animations strictly optional and lightweight.

### 9.2 Intelligent Conversations (User-Controlled)
5. **Pik Context Engine**: Understands only context users **explicitly** choose to share or save (e.g., saving an upcoming exam mention and offering a private or shared reminder to ask how it went).
6. **Pik Conversation Bridge**: Overcomes awkward silences without forcing conversation via shared-interest prompts, interesting questions, games/challenges, relevant public trends, and mutual-interest suggestions.
7. **Pik Communication Preferences**: Lets users describe their natural style—text vs. calls, long vs. short messages, voice notes vs. typing, serious vs. playful, immediate vs. relaxed—helping connections understand differences without labelling anyone a "bad communicator".
8. **Pik Personal Language**: Custom expressions, personal dictionaries, inside jokes, favourite emojis, nicknames, and shared slang so each chat gradually feels like its own space.

### 9.3 Messaging as a Shared Experience
9. **Pik Together**: A shared real-time room for compatible, **licensed** music experiences, games, drawing, planning, and co-activities.
10. **Pik Shared World**: A private collaborative space for two or more people containing bucket lists, goals, plans, favourite places, recommendations, and memories.
11. **Pik Daily Connection**: Optional daily activities (question, photo challenge, interesting fact, mini game, or shared goal) with **zero streak punishment** for missing a day.

### 9.4 Personal Experience
12. **Chat as a Personal Universe**: Per-conversation visual identity—custom themes/backgrounds, personal chat icons, shared photo collections, custom sounds, shared memories, unique stickers, and personal conversation milestones.
13. **Pik Time Capsule**: Messages, photos, or voice notes sealed for a chosen future date or milestone, with clear visibility and deletion controls for both parties.
14. **Pik Conversation Chapters**: Voluntary, **user-defined** chapters marking meaningful stages (*First conversation*, *First shared activity*, *First trip*, *Important achievement*, *Memorable occasion*)—never automatically inferred relationship milestones.

### 9.5 Technical Excellence — The Invisible Quality Layer
15. **The Invisible Quality Layer** (10 non-negotiable engineering guarantees):

| System | Required Experience |
| :--- | :--- |
| **Instant delivery** | Messages arrive reliably and quickly |
| **Offline messaging** | Queue outbound mutations and send automatically when connectivity returns |
| **Draft recovery** | Never lose an unfinished message across app restarts or crashes |
| **Media optimisation** | High-quality media without unnecessary data use (WebP/JPEG, H.264) |
| **Multi-device sync** | Consistent conversations and state across devices |
| **Search** | Fast local + authorized search across messages, links, images, and files |
| **Security** | Strong encryption, session management, and account protection (honoring E2EE vs. AI trade-off) |
| **Accessibility** | Screen-reader (`TalkBack`), dynamic font-size, reduced-motion, and WCAG AA contrast support |
| **Battery efficiency** | No unnecessary background polling or wake locks |
| **Reliability** | Graceful recovery from crashes and network failures |

---

## 10. Five Strategic Systems Around Pik Chat & North-Star Formula

1. **Priority 1 — Pik Identity**: A messaging identity that feels recognisably yours (language, expressions, themes, stickers, voice, personality).
2. **Priority 2 — Pik Social Memory**: A user-controlled memory system (`Scrapbook`, `Time Capsule`, `Chapters`, `Context Engine`) that preserves meaningful moments and continues conversations naturally.
3. **Priority 3 — Pik Shared Experiences**: Make chat a place where people *do* things together (`Pik Together`, `Shared World`, `Daily Connection`), not simply exchange text.
4. **Priority 4 — Pik Communication Intelligence**: Optional suggestions, accessibility, multilingual translation, and `Communication Preferences` that help people understand each other.
5. **Priority 5 — Pik Trust Architecture**: Genuine user control over privacy, consent, identity, message retention, AI access, and personal data.

**North-Star Formula**: *WhatsApp's reliability + Snapchat's playfulness + Instagram's expression + Pik's shared experiences and intelligence — with zero artificial urgency, streak anxiety, or read-receipt pressure.*
