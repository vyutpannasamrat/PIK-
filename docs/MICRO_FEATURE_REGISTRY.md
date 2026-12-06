# PIK PREMA ISHQ KADAL — MICRO-FEATURE MASTER REGISTRY

**Status**: Approved Permanent Micro-Feature Registry (`v1.0`)  
**Rule**: Maintain **one** deduplicated, structured registry for all micro-features mapped to the 6 Pik pillars (`Discover`, `Connect`, `Chat`, `Social`, `Explore`, `Grow`) + `Foundation`.  
**Mandatory 6-State UI Rule**: Every screen, button, input, menu, gesture, and notification in Pik must define explicit **`Loading`**, **`Success`**, **`Empty`**, **`Error`**, **`Offline`**, and **`Disabled`** states wherever applicable.  
**Keyboard Rule**: Pik works seamlessly with Android's existing IME keyboards (including Gboard) and enhances the **in-app composer**—never requiring a custom system keyboard.  
**Scope Alignment (`ADR-016` & `ADR-018`)**: Private chats are **E2EE by default** (no silent server-side AI scanning). `Pik Events` (`F-23`), `Pik Creator` (`F-24`), and `Pik Business` (`F-27`) items are tagged `FUTURE` until the core/final build (`F-01`–`F-22`) is complete.

---

## 1. Registry Schema & Priority Definitions

- **Priorities**:
  - **`P0` (Essential)**: Must ship in the first production release (V1).
  - **`P1` (Experience Enhancement)**: Added once the P0 foundation is reliable (V2).
  - **`P2` (Advanced Capabilities)**: Introduced when validated by real usage (V3).
  - **`FUTURE`**: Deferred to Post-Final expansion (`F-23`–`F-27` per `ADR-016`).
- **Statuses**: `Planned` | `In Progress` | `Blocked` | `Verified`

---

## 2. Universal App-Wide & Polish Micro-Features (`UNIV-*` / `POL-*`)

| Feature ID | Feature | Parent System / Pillar | Description | Priority | Platform | User Control | Privacy Impact | Dependencies | Acceptance Criteria | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `UNIV-NAV-001` | Pull-to-refresh & Infinite scroll | All Pillars | Pull down to refresh; cursor-paged infinite scroll with skeleton placeholders | P0 | Android | Automatic | None | `core-designsystem`, Paging 3 | Smooth 60fps scroll; no duplicate items on refresh | Planned |
| `UNIV-NAV-002` | Smart back navigation & Deep links | `core-navigation` / All | Restore previous screen & scroll position; validated deep links (`pik.app/...`) | P0 | Android | System back | Intent/URI validation (`ADR-017`) | Navigation 3 | Deep link validated & auth-checked before opening | Planned |
| `UNIV-ACT-001` | Double-tap, Long-press & Swipe actions | All Pillars | Quick react, contextual menu, swipe to reply/archive/save/dismiss | P0 | Android | Haptic toggle | None | `core-designsystem` | Accessible alternatives exist for every gesture | Planned |
| `UNIV-ACT-002` | Undo / Redo & Auto-save | All Pillars | Reverse supported actions; auto-save drafts across restarts | P0 | Android | Action-level | Local encrypted Room | Room | Drafts survive process death without data loss | Planned |
| `UNIV-NET-001` | Offline indicator, Retry & Toast/Inline validation | All Pillars | Connectivity banner, explicit retry buttons, inline form errors, brief toasts | P0 | Android | Always on | Zero PII in toasts | `core-network` | All 6 UI states (`Loading/Success/Empty/Error/Offline/Disabled`) verified | Planned |
| `UNIV-SHR-001` | Universal sharing, Copy link & QR sharing | All Pillars | Share supported public/permitted items externally, copy URL, QR code | P1 | Android | Visibility rules | Respects private/E2EE boundaries | `core-common` | Blocked/private profiles cannot be exported via QR | Planned |
| `UNIV-THM-001` | Theme, Dynamic colour, Font scale, Motion & Haptics | `core-designsystem` / Foundation | Light/Dark/System, Material dynamic colour, text scaling, reduce motion, haptic toggle | P0 | Android | Settings | None | Material 3 | WCAG AA contrast & reduced-motion respected everywhere | Planned |
| `UNIV-RES-001` | Data saver & Battery saver modes | `core-network` / Foundation | Throttle media prefetch/autoplay and background sync on user toggle | P0 | Android | Settings | None | WorkManager, Coil | Zero background polling when Battery Saver active | Planned |
| `POL-UI-001` | Premium micro-interaction polish | `core-designsystem` / All | Relative/long-press full timestamps, date/unread dividers, image zoom, blurhash, double-tap submit guard | P0–P1 | Android | Reduce motion | None | Compose | Zero accidental double submissions or duplicate sends | Planned |

---

## 3. Keyboard, In-App Composer & Pik Chat Micro-Features (`CHAT-*`)

| Feature ID | Feature | Parent System / Pillar | Description | Priority | Platform | User Control | Privacy Impact | Dependencies | Acceptance Criteria | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `CHAT-TYP-001` | System IME & Autocorrect compatibility | `Pik Chat` / Chat | Seamless Gboard/IME integration (autocorrect, double-space period, voice typing, multilingual/transliteration) | P0 | Android | OS + Composer | Zero keylogging; no custom OS IME | Compose TextField | Works smoothly with Telugu/Hindi/English IMEs & code-switching | Planned |
| `CHAT-TYP-002` | Personal dictionary, Text expansion & Clipboard chips | `Pik Chat` / Chat | Custom slang/names, `omw -> On my way!`, opt-in clipboard paste suggestion | P1 | Android | Enable/disable | Encrypted local-only dictionary | Room, Keystore | Personal dictionary never synced in plaintext | Planned |
| `CHAT-AI-001` | Optional Smart Writing Assistance | `Pik Chat` / Chat | User-triggered rewrite, tone shift, grammar, translate, polite reply with mandatory preview | P2 | Android/API | Explicit tap + preview | **Zero silent E2EE access** (`ADR-018`) | On-device ML / opt-in API | Never silently rewrites text; preview required before insert | Planned |
| `CHAT-EXP-001` | Emoji prediction, Search & Variants | `Pik Chat` / Chat | Word-based emoji suggestions, search by name/meaning, skin-tone/variants, recently used/favourites | P0 | Android | Enable/disable | Local-only matching | Composer, Emoji lib | Suggestions relevant, fast, and one-tap dismissible | Planned |
| `CHAT-EXP-002` | Stickers, GIFs & Custom photo stickers | `Pik Chat` / Chat | GIF/sticker search & recommendations, saved/recent collections, photo-to-sticker | P1 | Android/API | Enable/disable | Safe search & media moderation | Media pipeline | Animated stickers obey Reduce Motion | Planned |
| `CHAT-EXP-003` | 4 Primary + Living Reactions | `Pik Chat` / Chat | `Happy`, `Sad`, `Rose`, `Angry` fading animations + custom combos & participant list | P0 (4) / P1 (Living) | Android | Animation toggle | E2EE reaction payload | `Pik Chat` engine | Reactions render at 60fps; optional lightweight mode | Planned |
| `CHAT-COMP-001` | Rich Composer, Drafts & Undo Send | `Pik Chat` / Chat | Auto-expanding field, draft recovery, reply/quote/edit preview, undo send window, formatting (bold/italic/code/lists) | P0 | Android | Enter-to-send toggle | Local encrypted drafts | Room, E2EE engine | Unfinished drafts survive force-close; undo send cancels dispatch | Planned |
| `CHAT-COMP-002` | Scheduled messages & Send later | `Pik Chat` / Chat | Schedule E2EE message delivery in user timezone | P1 | Android/API | Edit/cancel schedule | Encrypted payload | WorkManager / Queue | Timezone-safe delivery; clear scheduled badge | Planned |
| `CHAT-INT-001` | Reply, Edit, Delete, Pin, Star & Search in chat | `Pik Chat` / Chat | Private reply in group, forward, edit/delete-for-everyone, pin, star, multi-select, local FTS search | P0 | Android/API | Per-action | Local FTS (`GAP-PROD-002`) | Room FTS, E2EE | Jump-to-original works; delete-for-everyone respects window | Planned |
| `CHAT-STAT-001` | Server-authoritative Status & Privacy | `Pik Chat` / Chat | `Sending/Sent/Delivered/Read/Failed/Retrying/Queued`, Edited/Encrypted/Expiry badges | P0 | Android/API | Read/typing toggles | Configurable visibility | WebSockets, Room | Never exposes read/typing state when user disables it | Planned |
| `CHAT-LIST-001` | Chat List Folders, Pin, Archive & Mute | `Pik Chat` / Chat | Unread badges, mark read/unread, pin/reorder, archive, custom sounds/wallpapers, mode filters | P0–P1 | Android | Per-chat settings | Generic lock-screen preview default | Room, Notification | Swipe to archive/unread; mode isolation preserved | Planned |
| `CHAT-VOX-001` | Voice Messages & Playback | `Pik Chat` / Chat | Tap/hold/lock/pause/resume/cancel recording, waveform, `1x/1.5x/2x`, resume position, noise reduction | P0 (Core) / P1 (FX) | Android | Quality/auto-delete | E2EE audio blob | Media3, AudioRecord | Swipe-up locks, swipe-down cancels cleanly | Planned |
| `CHAT-VOX-002` | Opt-in Voice Transcription & Translation | `Pik Chat` / Chat | Searchable on-device/consented transcript & transcript translation | P1–P2 | Android | Opt-in toggle | On-device preferred (`ADR-018`) | Speech-to-text | Zero server upload unless user explicitly consents | Planned |
| `CHAT-MED-001` | Photo/Video Editor, Albums & Gallery | `Pik Chat` / Chat | Multi-select, crop/rotate/draw/text/blur, compress vs. original, video trim/mute, in-chat media gallery | P0 (Core) / P1 (Edit) | Android | Auto-download/quality | E2EE media + safe MIME check | CameraX, Media3, Coil | Upload/download progress & retry/cancel work offline-to-online | Planned |
| `CHAT-CALL-001` | WebRTC Audio, Video & Group Calls | `Pik Calls` / Chat | 1:1 & group calls, PiP, Bluetooth switch, reconnection, quality indicator, block callers | P1 | Android/API | Call privacy settings | DTLS-SRTP encrypted | WebRTC, STUN/TURN/SFU | Reconnects gracefully on Wi-Fi/cellular handoff | Planned |

---

## 4. Profiles, Discovery, Social, Stories, Reels & Groups (`PROF-*`..`GRP-*`)

| Feature ID | Feature | Parent System / Pillar | Description | Priority | Platform | User Control | Privacy Impact | Dependencies | Acceptance Criteria | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `PROF-EDIT-001` | Profile Editor, Media & Visibility | `Pik Identity` / Connect | Crop/reposition photos, video, username checker, bio formatting, pinned interests, preview, version history | P0 | Android/API | Per-field visibility | Private answers never public | `F-05` | Visibility enforced on API & UI | Planned |
| `PROF-INT-001` | Adaptive Questionnaire & Transparency | `Pik Identity` / Connect | Save/skip/edit answers, private-only flag, 4 profile metrics, *"Why recommended?"* & preference reset | P0 | Android/API | Skip/private/reset | Explicit consent for matching | `F-06` | Skipping never penalises user with negative labels | Planned |
| `DISC-SRCH-001` | Global Federated Search & Discovery Cards | `Pik Discover` / Discover | Autocomplete, typo-tolerance, tabs (`People/Posts/Groups/Places/Hashtags`), voice search, compatibility & hide/not-interested | P0 (Core) / P1 (Adv) | Android/API | Clear history, filters | Hard block/18+/mode filters | `F-07`, `GAP-PROD-002` | Dating profiles isolated from Friends/Casual search | Planned |
| `FEED-SOC-001` | Social Feed, Carousels & Controls | `Pik Feed` / Social | Text/photo/video/carousel posts, alt text, audience selector, comments/mentions, keyword/hashtag mute, following vs. recommended | P1 | Android/API | Audience, mute, reset | Respects audience & blocks | `F-09` | *"Why am I seeing this?"* and reset work on every card | Planned |
| `STOR-SOC-001` | Ephemeral Stories & Highlights | `Pik Stories` / Social | Capture/text/templates, interactive stickers (poll/question/countdown), close-friends/hide list, archive, server expiry | P1 | Android/API | Audience & sharing | Server-side expiry cleanup | `F-09` | Expired stories purged on schedule; view list respects privacy | Planned |
| `REEL-SOC-001` | Short Video & Reels Studio | `Pik Reels` / Social | Multi-clip trim/speed/voice-over, auto-captions, licensed music, watch-history & data-saver controls | P1–P2 | Android/API | Autoplay/history | Licensed audio only | `F-09`, Media3 | Captions & reduce-motion supported | Planned |
| `GRP-COM-001` | `Social Circles` & Group Governance | `Pik Communities` / Connect | Create group, rules acceptance, invite link/QR, approval queue, Owner/Mod roles, slow-mode, group search/gallery | P1 | Android/API | Group notifications | Dating persona isolated (`GAP-PROD-003`) | `F-20`, `F-09` | Bans/mutes enforced server-side with audit trail | Planned |

---

## 5. Explore, Celebrations, Memories, Grow, AI & Finance (`EXPL-*`..`FIN-*`)

| Feature ID | Feature | Parent System / Pillar | Description | Priority | Platform | User Control | Privacy Impact | Dependencies | Acceptance Criteria | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `EXPL-PLC-001` | Explore Places, Voting & Date Plans | `Pik Explore` / Explore | Search by category/price/diet/accessibility, collections, voting, date/group plan, timed location sharing | P0 (Basic) / P1 (Full) | Android/API | Stop location anytime | Coarse/explicit location only | `F-13` | Mutual confirmation required for shared plans | Planned |
| `CELEB-EXP-001` | Celebrations, Festivals & Bucket Lists | `Pik Celebrations` / Explore | Belief-separated festival reminders, custom occasions, shared bucket-list voting & completion | P1 | Android/API | Festival preferences | Never infers religion (`AGENTS.md`) | `F-18` | Belief & cultural preferences stored separately | Planned |
| `MEM-EXP-001` | Shared Memories, Albums & Time Capsules | `Pik Memories` / Connect | Save photos/messages/voice/places, timeline/calendar/map views, future-delivery time capsules, export/restore | P1 | Android/API | Dual-party visibility | Tombstone on account delete (`GAP-PROD-006`) | `F-11`, `F-22` | Both parties control shared memory visibility | Planned |
| `GROW-SLF-001` | `Pik Grow` Habits, Goals & Journaling | `Pik Grow` / Grow | Personal/shared goals, non-punitive habit streaks, grooming/self-care reminders, private reflections, export | P1–P2 | Android/API | Pause/archive/share | Private by default; non-medical | `F-15` | Missing a day never triggers punitive streak loss | Planned |
| `SUP-HLP-001` | `Pik Customer Support` (Human-Operated) | `Pik Support` / You → Settings | Help Centre, FAQ search, 15 support categories, ticket lifecycle (`Submitted`→`Closed`/`Reopened`/`Escalated`), RBAC staff console *(replaces `AI-INT-001` per `ADR-039`)* | P1 | Android/API/Web | User ticket control | Zero E2EE/secret access for staff | `F-28` | Human-only replies; IDOR & internal-note isolation verified | Implemented (Unverified) |
| `FIN-LED-001` | Expenses, Splits & Separate Gifts | `Pik Finance` / Connect | Equal/custom/percentage splits, receipt attach, shared budgets, gift wishlist/memory strictly separate from debt | P1 | Android/API | Mutual liability sign-off | Reauth for sensitive actions | `F-12` | Exact decimal math; gifts never auto-convert to debt | Planned |

---

## 6. Notifications, Trust, Settings, Accessibility, Performance, Localization & Ops (`NOTIF-*`..`OPS-*`)

| Feature ID | Feature | Parent System / Pillar | Description | Priority | Platform | User Control | Privacy Impact | Dependencies | Acceptance Criteria | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `NOTIF-SYS-001` | Smart Notifications & Anti-Fatigue | Foundation / All | 6 modes (`Instant/Quiet/While-using/Scheduled/Priority/Off`), per-chat mute, hide previews, suppress seen alerts | P0 | Android/API | Full granularity | Generic lock-screen text default | FCM, `F-15`, `F-22` | Zero fake urgency or manufactured unread badges | Planned |
| `TRST-SEC-001` | Account Protection, Privacy & Leak Prevention | `Pik Trust` / Foundation | Passkeys, MFA, Biometric/PIN lock, session list/remote logout, `FLAG_SECURE`, Encrypted Room, zero-PII logs | P0 | Android/API | Security/Privacy dashboards | OWASP MASVS v2 L2 (`ADR-017/018`) | `core-security`, `F-02` | Passes MASTG dynamic inspection on rooted test device | Planned |
| `SAFE-MOD-001` | Reporting, Block, Filters & Date Check-in | `Pik Trust` / Foundation | Report message/post/account, block/restrict, hidden words, scam-link warnings, `Safety Shield` check-in, appeals | P0 (Core) / P1 (Check-in) | Android/API | Block/mute/check-in | Human review + appeal route | `F-16`, `F-20` | Blocks enforced immediately across all 6 pillars | Planned |
| `SET-PREF-001` | Settings, Storage, DSAR Export & Delete | Foundation / You | Account/region/timezone, storage/cache manager, data export ZIP, account deletion | P0 | Android/API | Full self-service | DSAR SLA + Tombstone (`GAP-PROD-006`) | `F-02`, `F-05` | Export & deletion verified end-to-end | Planned |
| `A11Y-ALL-001` | Accessibility & Inclusive Input | Foundation / All | TalkBack semantics, 48dp+ touch targets, high contrast, captions, transcripts, colour-independent indicators | P0 | Android | OS + In-app | None | `core-designsystem` | Zero unlabeled interactive elements in UI tests | Planned |
| `PERF-REL-001` | Startup, Offline Queue & Crash Recovery | Foundation / All | Fast startup, lazy media/thumbnails, resumable uploads, exponential backoff, idempotency keys, low-end tuning | P0 | Android | Data/Battery saver | Encrypted local queue | Room, WorkManager | 0% silent message/draft loss on crash or offline | Planned |
| `LOC-REG-001` | Indian & Global Localisation | Foundation / All | Multi-language UI, local date/time/number/`₹` formats, regional calendars, RTL support, local legal notices | P0 (EN+IN) / P1+ | Android/API | Language/region | Country-specific consent notices | `core-common` | `Asia/Kolkata` & `₹` formatting verified | Planned |
| `OPS-ADM-001` | Admin RBAC, Moderation & Observability | `Module X` / Ops | Admin MFA, JIT elevated access, audit logs, moderation/appeals queues, OpenTelemetry, backup/restore drills | P0 (Obs) / P1 (Queues) | Web/Backend | Admin RBAC | Zero unrestricted PII DB access | `F-16`, `F-17` | All admin actions immutably logged | Planned |

---

## 7. Future / Post-Final Micro-Feature Placeholders (`FUTURE` per `ADR-016`)

| Feature ID | Feature | Parent System | Priority | Notes | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `EVNT-FUT-001` | Public/private events, RSVPs, waitlists, ticket links & event chat | `F-23` (`Pik Events`) | **FUTURE** | Deferred until `F-01`–`F-22` complete (`ADR-016`) | Planned (Future) |
| `CREA-FUT-001` | Creator studio, scheduled publishing, audience analytics & payouts | `F-24` (`Pik Creator`) | **FUTURE** | Deferred until `F-01`–`F-22` complete (`ADR-016`) | Planned (Future) |
| `BIZ-FUT-001` | Business profiles, menus/services, offers, booking links & reviews | `F-27` (`Pik Business`) | **FUTURE** | Deferred until `F-01`–`F-22` complete (`ADR-016`) | Planned (Future) |
