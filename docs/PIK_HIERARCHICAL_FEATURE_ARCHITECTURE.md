# PIK PREMA ISHQ KADAL — COMPLETE HIERARCHICAL FEATURE ARCHITECTURE (`v1.0`)

**Status**: Consolidated Working Feature Architecture (`v1.0`)  
**Rule**: **No feature is deleted.** Organise, deduplicate, specify, and build what is already in the Pik Engineering Brain—stop inventing new top-level features.  
**Cross-References**: [FEATURE_REGISTRY.md](FEATURE_REGISTRY.md) (`F-01`–`F-27`) | [MICRO_FEATURE_REGISTRY.md](MICRO_FEATURE_REGISTRY.md) | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md) (`ADR-017`/`ADR-018`) | [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) (`ADR-019`)

---

## Architecture Overview: Four Levels & Six Pillars

Every capability is structured into **4 levels**:
1. **Main Feature**: Major pillar (`01 Discover`, `02 Connect`, `03 Chat`, `04 Social`, `05 Explore`, `06 Grow`) or Shared Platform System (`Pik AI`, `Pik Pulse`, `Pik Trust`, `Pik Identity`, `Pik Infrastructure`, `Pik Administration`).
2. **Medium Feature**: Module inside a main feature.
3. **Small Feature**: Individual capability inside a module.
4. **Micro-Feature**: Tiny interactions, settings, states, conveniences, and behaviours.

*(Note per `ADR-016`: `Pik Events` [`F-23`], `Pik Creator` [`F-24`], `Pik Personal AI` [`F-25`], `Pik Safety Centre Expansion` [`F-26`], and `Pik Business` [`F-27`] are preserved in this hierarchy as **Post-Final / `FUTURE`** scope and are not implemented before `F-01`–`F-22`.)*

---

## 1. DISCOVER (`01`) — Find People, Connections and Communities

### 1.1 People Discovery
- **Profile discovery**: Browse recommended people, recently active profiles (opt-in visibility), new profiles, by username/interests/profession/language/hobbies/location (with permission).
- **Discovery filters**: Age eligibility/range, location/distance, language, interests, profession, education preferences, friendship/dating/social intent, activity preferences, profile completeness, verification status.
- **Discovery actions**: View profile, follow, send connection request, save, hide, report, block, share profile.
- **Micro-features**: Autocomplete & typo tolerance, recent searches & clear-history, filter chips & clear-all, sort & reset, skeleton loading, infinite scroll & pull-to-refresh, save/unsave animation, hide-suggestion feedback, *"Why am I seeing this?"*, shared-interest badges, mutual-connection preview, profile preview before connecting, no-results suggestions, retry on failure, suppress repeatedly dismissed profiles.

### 1.2 Friendship Discovery
- **Small**: Find people seeking friendship, shared hobbies, study/gaming/fitness partners, travel companions, local activity buddies, professional & learning connections.
- **Micro-features**: Friendship-intent filter, shared-hobby indicators, activity availability preferences, suggested introduction prompts, mutual-interest display, request cancellation, request expiry settings, block & report shortcuts.

### 1.3 Dating Discovery
- **Small**: Discover eligible adult (18+) users, set dating preferences & relationship intentions, discover mutual preferences, view compatibility explanations, like/express interest, send connection request, match when mutual, manage dating visibility.
- **Micro-features**: Adult eligibility checks, intent confirmation, preference controls, like confirmation, undo where permitted, mutual-match notification, unmatch confirmation, visibility pause, report & block, zero automatic assumptions about attraction or exclusivity.

### 1.4 Global Search
- **Small**: Search people, usernames, posts, hashtags, communities, groups, events (`FUTURE` for `F-23`), places, professions, interests.
- **Micro-features**: Autocomplete, typo correction, search history, recent-search deletion, voice search, multilingual search, transliteration, search suggestions, filter chips, result categories, empty-state suggestions, loading & retry, save search, clear all filters.

### 1.5 Communities Discovery
- **Small**: Discover public communities, hobby/regional/professional/learning/gaming/travel/activity-based groups.
- **Micro-features**: Community preview, member-count display, community rules preview, join button, request-to-join state, pending request indicator, community categories, similar-community suggestions, hide/report/leave community.

---

## 2. CONNECT (`02`) — Profiles, Compatibility and Relationships

### 2.1 Account and Personal Identity
- **Small**: Personal profile, username, display name, profile picture/video, cover image, bio, location visibility, language/profession/education, interests/hobbies, personal/friendship/dating/social preferences.
- **Micro-features**: Username availability & suggestions, photo crop/position, multi-photo selection, bio char counter & spellcheck, save draft, preview profile, undo edits, completeness indicator, visibility preview, field-level privacy controls, reorder sections, add/remove custom interests, report incorrect profile, change confirmation.

### 2.2 Adaptive Questionnaires
- **Small**: Personality, interest, lifestyle, communication, friendship, dating, values/priorities, activity/hobby, future-goal, and social-preference questionnaires.
- **Micro-features**: Non-repeating questions, contextual follow-ups, adaptive depth, multiple-choice/select, scales/ratings, optional free-text, skip, save/resume later, change previous answer, mark private, explain why asked, progress indicator, estimated time, avoid leading questions, language selection, accessibility.

### 2.3 Profile Intelligence and Verification
- **Small**: Profile understanding level, completion, identity verification, optional photo/account verification, preference confidence, evidence confidence, profile evolution, updates, verification history.
- **Micro-features**: Verification status/retry/expiry/explanation, privacy consent, confidence explanation, correct inaccurate info, revoke optional verification, never present profile level as an honesty score, separate stated preferences from inferred suggestions.

### 2.4 Compatibility
- **Small**: Shared interests, lifestyle, communication, activity, language, mutual intentions, shared values, distance, social/friendship/dating compatibility.
- **Micro-features**: Explain compatibility factors, show shared interests, show differences respectfully, allow preference changes, control matching criteria, hide selected attributes, recommendation feedback, no guaranteed success percentages, no claims of determining love/loyalty, avoid sensitive-trait inference.

### 2.5 Connection Portal
- **Proposed non-mandatory stages**: `Randoms`, `Strangers`, `Pik`, `Hi Hello`, `Friend`, `Close Friends`, `Crush`, `Best Friends`, `Date`, `Partner`, `Love`, `True Love`, `Prema`, `Ishq`, `Kadal`, `Partner for Life`, `Ready to Settle`.
- **Medium modules**: Friendship progression, Romantic progression, Mutual relationship status, Shared milestones, Connection badges, Relationship history.
- **Micro-features**: Mutual confirmation, accept/decline proposed stage, change/remove stage, keep stage private, friendship-only pathway, nonlinear progression, custom labels, milestone reminders/history, no automatic promotion, no forced romance, no assumed exclusivity.

### 2.6 Connection Intelligence
- **Small**: Interaction history, message frequency & count comparisons, reply-time summaries, frequency changes, shared activity history, unanswered-message summaries, conversation continuity, milestones.
- **Micro-features**: Select reporting period, show exact counts & collection period, missing-data warnings, descriptive trends (not unsupported conclusions), explain uncertainty, exclude unavailable data, hide/disable analytics, no score based on reply time, no inference of attraction/loyalty/love.

### 2.7 Trust Intelligence
- **Small**: Identity/profile consistency checks, optional verification, safety alerts, boundary/privacy settings, suspicious-account indicators, user-controlled preferences, descriptive communication changes.
- **Micro-features**: Explain every warning, dismiss warnings, report false warnings, show evidence & uncertainty, never claim lie detection, no secret external-chat monitoring, no unsupported accusations.

### 2.8 Shared Finance and Gifts
- **Small**: Shared expenses (food, travel, dates), gifts, present history, bill splitting, reimbursements, shared budgets, financial summaries.
- **Micro-features**: Add/edit/delete expense, attach receipt, equal/custom/percentage split, record payer, mark paid/reimbursed, notes, currency, export records, mutual agreement for shared liabilities, keep gifts strictly separate from debts, breakup settlement summary of mutually agreed outstanding amounts only.

---

## 3. CHAT (`03`) — Pik's Flagship Feature *(Highest Priority, E2EE by Default)*

### 3.1 One-to-One Messaging
- **Small**: Text, rich-text, images, videos, documents, files, voice notes, GIFs, stickers, emojis, location sharing, contact cards, links, polls, interactive cards, scheduled/disappearing/translated messages.
- **Micro-features**: Autocorrect compatibility, predictive text, spelling/grammar/sentence completion, auto-caps, optional auto-punctuation, repeated-word detection, personal dictionary, name/slang recognition, text expansion, undo autocorrect, draft auto-save & recovery, multilingual typing, transliteration, Telugu-English & Hindi-English code-switching, voice typing, emoji prediction/search/recents/favourites/skin-tones, GIF/sticker search/recents/custom stickers, clipboard suggestions, link & attachment previews, rich formatting (bold/italic/underline/strikethrough/monospace/code/lists), optional AI rewriting with mandatory preview.

### 3.2 Message Actions
- **Small**: Reply, reply privately, quote, forward, copy, edit, delete for self/everyone, pin/unpin, star, bookmark, react, translate, read aloud, multi-select, report, jump to original.
- **Micro-features**: Swipe to reply, long-press actions, double-tap reaction, reaction picker & custom ordering, participant list, copy confirmation, edit/forwarded/deleted/pinned indicators, edit history, undo, selection counter, multi-select toolbar, destructive confirmation, double-tap guard.

### 3.3 Message Delivery and Status
- **Small**: `Sending`, `Sent`, `Delivered`, `Read`, `Failed`, `Retrying`, `Queued offline`, `Scheduled`, `Expired`, `Edited`, `Deleted`.
- **Micro-features**: Delivery animation, read-receipt/typing/last-seen settings, retry button, upload progress, delivery/relative/full-on-demand timestamps, unread separator, new-message & scroll-to-latest buttons, unseen counter, offline queue, duplicate-send prevention, ordering after reconnect.

### 3.4 Voice Messages
- **Small**: Record, pause, resume, cancel, lock, preview, send, play, speed, transcribe, translate, bookmark, search transcripts, reply to voice note.
- **Micro-features**: Waveform, timer, hold-to-record, swipe-up-to-lock, swipe-down-to-cancel, progress, `1x`/`1.5x`/`2x`, background/earphone/speaker playback, resume position, optional noise reduction, transcription progress/correction/copy, download controls.

### 3.5 Images, Videos and Files
- **Small**: Camera, gallery, multi-select, albums, video record/trim, image edit/draw/text/filters, document/file sharing, media gallery, saved media.
- **Micro-features**: Crop, rotate, blur regions, compression vs. original quality, video thumbnail/preview/mute, upload/download progress/cancel/resume/retry, size warning, file-type validation, save to device/Pik, sort by date, filter by sender, private media permissions, temp-file cleanup.

### 3.6 Group Chat
- **Small**: Create group, description, icon, add/remove members, roles (Admin/Moderator), announcements, polls, pinned messages, media, files, replies, search, settings.
- **Micro-features**: Invite links, QR invites, join requests/approval, role permissions, admin/ownership transfer, member search, mention members/all with limits, reply threads, mute, custom sound, archive, leave confirmation, report group/member, deletion safeguards.

### 3.7 Audio and Video Calls
- **Small**: 1:1 audio, 1:1 video, group calls, call history, incoming/outgoing/missed calls.
- **Micro-features**: Mute, speaker, camera toggle/switch, Bluetooth switch, call waiting, reconnection, network-quality indicator, low-data mode, PiP, background controls, call privacy, block unwanted calls, missed-call alert, failure explanation.

### 3.8 Chat Personalisation
- **Small**: Individual chat themes, wallpapers, bubble colours, chat icons, custom notification sounds, personal stickers, custom reactions, chat preferences, saved messages, folders.
- **Micro-features**: Theme preview/reset, per-conversation theme, independent user-side preferences (never forcing another user's theme), wallpaper crop/brightness, disable animations, sound preview, favourite packs, safe theme export.

### 3.9 Chat Organisation and Search
- **Small**: Pinned, archived, muted, favourites, folders, unread/group filters, search by text/sender/date/link/image/file/voice transcript.
- **Micro-features**: Recent searches, suggestions, typo-tolerant search, date picker, filter chips, highlighting, jump to message, clear history, mark read/unread, swipe actions, draft indicator, last-message preview controls, sorting, single-chat & cross-chat local search.

### 3.10 Pik Chat Signature Experiences
- **Small**: `Pik Moments`, `Pik Play Together`, `Pik Conversation Canvas`, `Pik Voice World`, `Pik Chat Topics`, `Pik Reply Assistant`, `Pik Conversation Memory`, `Pik Time Capsule`, `Pik Shared World`, `Pik Daily Connection`.
- **Micro-features**: Create, preview, edit, save, share, invite/accept/decline/remove participant, visibility, expiry, save result, delete, report, notification preferences, accessibility alternatives, loading/failure states, explicit consent.

---

## 4. SOCIAL (`04`) — Feed, Stories, Videos and Communities

### 4.1 Social Feed
- **Small**: Text, photo, video, multi-photo, carousel, text-background posts, hashtags, mentions, location/interest tags, comments, likes, reactions, sharing, saving, following, reposting.
- **Micro-features**: Drafts, scheduled posts, preview, edit, delete, audience/comment/reaction/share/download controls, alt text, captions, content warnings, mention/hashtag autocomplete, char counters, crop/reorder, upload progress/retry, duplicate guard, copy link, translate, read aloud, collections, report/hide/not interested.

### 4.2 Comments and Reactions
- **Small**: Comment, reply, like/react to comment, mention, pin, edit, delete.
- **Micro-features**: Sorting, reply expansion/collapse, loading, count, char counter, mention suggestions, emoji picker, comment/keyword filters, hide user, report, undo, duplicate-submit guard.

### 4.3 Stories
- **Small**: Photo/video/text stories, templates, close-friends/private/public stories, highlights, archive.
- **Micro-features**: Camera, gallery, crop/rotate, text/font/draw tools, stickers/GIFs/polls/questions/countdown/mentions/links/licensed music/location, preview, audience selector, expiry countdown, upload retry, reactions/replies, mute/hide/report, private save, highlight ordering.

### 4.4 Reels and Short Videos
- **Small**: Record, upload, multi-clip, edit/trim, captions, licensed music, effects/filters, voice-over, text, cover, drafts, publish, discover, follow creators.
- **Micro-features**: Timer, speed, camera switch, flash, clip reorder/trim, transition previews, audio mixing/volume, subtitle edit, cover crop, upload progress/retry, autoplay/speed/pause, double-tap like, save/share/comment/report/hide/not interested, watch-history controls, data-saving playback, reduce-motion.

### 4.5 Communities and Groups
- **Small**: Create community/group, join/leave, invite, approve members, manage admins/mods, rules, announcements, discussions, files, polls, events.
- **Micro-features**: Description, icon, banner, invite link, QR invite, member search, roles/permissions, pinned content, notification settings, mention controls, moderation history, remove/ban, appeal, report, leave confirmation, ownership transfer.

### 4.6 Creator Experience *(Core creator tools in Social; full monetisation/studio `F-24` is `FUTURE`)*
- **Small**: Creator profile, posts, videos, audience building, drafts, scheduled content, analytics, notifications, audience management, moderation, eligible monetisation (`FUTURE`).
- **Micro-features**: Preview, follower count, reach, impressions, engagement/completion summaries, draft management, comment filters, block/report, deletion, revenue/payment status (`FUTURE`).

---

## 5. EXPLORE (`05`) — Places, Activities, Events and Experiences

### 5.1 Places and Restaurants
- **Small**: Search restaurants, cafés, entertainment, tourist attractions, activity providers by distance, category, price, hours, rating, accessibility, dietary preferences.
- **Micro-features**: Autocomplete, typo correction, location permission, distance/price/rating/open-now filters, sort, save/favourite/compare, photos, menus, price estimates, hours, directions, share, report/mark closed, private notes, visited history.

### 5.2 Dates and Shared Activities
- **Small**: Date, activity, food, movie, indoor/outdoor/travel/creative/learning/sports/group activity recommendations.
- **Micro-features**: Mutual-interest matching, budget/date/time/distance/availability preferences, suggest, vote, shortlist, confirm, reschedule, cancel, share, add to calendar, reminder, directions, private notes, expense tracking.

### 5.3 Events *(Basic event sharing in Explore; standalone `F-23` Pik Events is `FUTURE`)*
- **Small**: Discover/create public & private events, invite, RSVP, group attendance, discussion, chat, photos, recommendations.
- **Micro-features**: Date, time, timezone, location, capacity, waitlist, invite links, QR invites, RSVP/attendance confirmation, reminders, cancellation alert, ticket links, accessibility info, report, share, add to calendar.

### 5.4 Festivals and Occasions (`Pik Celebrations`, Module Y)
- **Small**: Global/regional festivals, cultural/personal occasions, birthdays, anniversaries, shared occasions, festival activities/outfits/travel.
- **Micro-features**: Calendar selection, local date conversion, predicted vs. confirmed date labels, reminder schedule/cancel, custom occasion, belief preferences separated from celebration preferences, cultural-context info, outfit saving, activity voting, trip planning, share, zero inference of religion/beliefs.

### 5.5 Travel and Trips
- **Small**: Trip discovery, destinations, shared planning, bucket lists, itineraries, transport/accommodation/activity/budget planning, expense splitting, memories.
- **Micro-features**: Destination search, dates, group size, budget, preferences, saved destinations, map preview, itinerary reorder/add/remove, travel reminders, packing checklist, share/export itinerary, emergency info, location-sharing consent/stop, trip cancellation.

### 5.6 Recommendations and Shared Planning
- **Small**: Food, places, films, activities, gifts, travel, festivals, events, hobbies.
- **Micro-features**: Save, dismiss, explain, not interested, change preferences, budget/distance/date filters, compare, vote, shortlist, confirm, share, calendar, report incorrect info.

---

## 6. GROW (`06`) — Personal Development, Memories and Goals

### 6.1 Personal Development
- **Small**: Self-improvement, learning, skills, reading, hobbies, fitness, grooming, hygiene, lifestyle, interests, reflection, goal setting.
- **Micro-features**: Create/edit/delete/pause/resume/archive goal, deadline, reminder, frequency, progress, notes, milestone, evidence, charts, weekly/monthly summaries, export, private by default, selective sharing.

### 6.2 Habits and Routines
- **Small**: Daily/weekly/custom/learning/fitness/personal-care/sleep/social routines.
- **Micro-features**: Name, category, frequency, reminder time, quiet hours, complete, skip, pause, edit, delete, history, streaks with pause & missed-day recovery, weekly review, zero shame or punishment.

### 6.3 Promises and Commitments
- **Small**: Personal promises, shared commitments, reminders, goals, milestones, recurring activities, shared responsibilities.
- **Micro-features**: Create, invite, accept/decline, due date, custom recurrence (weekly, 4-day, custom), mark complete/incomplete, reschedule, cancel, notes, history, shared confirmation, privacy settings.

### 6.4 Memories
- **Small**: Personal/shared memories, photos, videos, voice notes, saved messages, places, events, milestones, albums.
- **Micro-features**: Create, caption, date, people, location (with permission), tags, create/edit/reorder album, search, filter by date/person, timeline/calendar/map views, share, hide, archive, export, delete, restore within retention window.

### 6.5 Time Capsules and Recaps
- **Small**: Future messages/photos/voice notes, shared/personal/milestone recaps, user-selected collections.
- **Micro-features**: Opening date, preview, recipients & consent, edit before opening, cancel/delete, opening alert, save opened capsule, export, privacy/expiry controls.

### 6.6 Games and Challenges
- **Small**: `Would You Rather`, `Two Truths and a Lie`, `Guess My Answer`, `Emoji Decoder`, `Draw and Guess`, `Song Association`, `Trivia`, custom quizzes, daily questions, shared/group challenges.
- **Micro-features**: Start, invite, accept/decline, category, difficulty, submit answer, timer, score, rematch, share result, save favourite, report content, disable notifications, zero punitive streaks.

---

## 7–10. SHARED PLATFORM SYSTEMS

- **7. Pik AI** (`7.1` Writing, `7.2` Profile, `7.3` Conversation, `7.4` Recommendation, `7.5` Safety Intelligence) — Strictly opt-in, preview-before-apply, explainable, zero covert E2EE analysis, human review for consequential moderation.
- **8. Pik Pulse** (`8.1` People, `8.2` Feed, `8.3` Video, `8.4` Story, `8.5` Trends, `8.6` Exploration & Experimentation) — Unified preference store, hard safety/intent filters before ranking, bias audits, reset controls.
- **9. Pik Trust** (`9.1` Authentication, `9.2` Data protection, `9.3` Messaging privacy [E2EE], `9.4` Permissions & privacy, `9.5` Privacy dashboard, `9.6` Internal security, `9.7` User safety) — OWASP MASVS v2 L2 baseline (`SECURITY_AND_PRIVACY.md`).
- **10. Shared Platform** (`10.1` Onboarding & lifecycle, `10.2` Notifications, `10.3` Universal settings, `10.4` Help & support, `10.5` Monetisation & subscriptions, `10.6` Accessibility, `10.7` Localisation, `10.8` Performance & reliability, `10.9` Administration & moderation).

---

## 11. Universal Micro-Feature Library (Inherited by Every Module)

1. **Input & Keyboard (`11.1`)**: Focus/clear/counter, Gboard/system IME compatibility, autocorrect/grammar/undo, predictive/completion, personal dictionary/shortcuts, multilingual/transliteration/code-switching, emoji/stickers, voice input, safe clipboard, Android Autofill, TalkBack.
2. **Navigation (`11.2`)**: Bottom/top nav, system back gesture, validated deep links, nested nav, scroll restoration, tab switching, swipe nav, contextual menus, unsaved-work guard.
3. **Interaction (`11.3`)**: Single/double tap, long press, 4-way swipe, drag/drop, pinch-zoom, pull-to-refresh, infinite scroll, tap-outside dismiss, press-hold, multi-select, optional haptics/sound/animation.
4. **15-State Feedback Matrix (`11.4`)**: Every interactive component defines **`Default`**, **`Hover/Focus`**, **`Pressed`**, **`Selected`**, **`Disabled`**, **`Loading`**, **`Success`**, **`Error`**, **`Offline`**, **`Empty`**, **`Permission Denied`**, **`Expired`**, **`Retry`**, **`Saving`**, **`Saved`**.
5. **Media (`11.5`)**, **Time & Date (`11.6`)**, and **Error Recovery (`11.7`)**.

---

## 12. Data, Backend & Engineering Features

- **12 Backend Systems**: Identity, Messaging, Social, Discovery, Media, Notification, AI, Recommendation (`Pik Pulse`), Trust, Finance, Event (`FUTURE`), Analytics.
- **54 Core Data Entities**: `User`, `UserProfile`, `UserPreference`, `UserInterest`, `UserVerification`, `Questionnaire`, `QuestionnaireQuestion`, `QuestionnaireResponse`, `Connection`, `ConnectionRequest`, `RelationshipStage`, `CompatibilityResult`, `Conversation`, `ConversationMember`, `Message`, `MessageAttachment`, `MessageReaction`, `MessageDraft`, `MessageDelivery`, `Group`, `GroupMember`, `Post`, `PostMedia`, `Comment`, `Reaction`, `Story`, `StoryViewer`, `Reel`, `Community`, `Event`, `EventParticipant`, `Place`, `Activity`, `SharedPlan`, `Expense`, `Gift`, `Reminder`, `Promise`, `Goal`, `Habit`, `Memory`, `Album`, `SavedItem`, `Notification`, `Block`, `Report`, `ModerationCase`, `SecurityEvent`, `Device`, `Session`, `ConsentRecord`, `AIInteractionPermission`, `RecommendationFeedback`.

---

## 13. 24-Point Feature Requirement Template & Tracking Lifecycle (`14`)

Every feature spec defines: *(1) Unique ID, (2) Main, (3) Medium, (4) Small, (5) Micro-features, (6) Description, (7) User journey, (8) UI screens, (9) Buttons/gestures, (10) Settings, (11) Permissions, (12) Privacy impact, (13) Security requirements, (14) Data entities, (15) API dependencies, (16) Offline behaviour, (17) Loading states, (18) Error states, (19) Accessibility, (20) Acceptance criteria, (21) Priority [`P0`–`P3`], (22) Dependencies, (23) Development status, (24) Testing status.*

- **Reference Example**: `CHAT-INPUT-EMOJI-001` (*Emoji Prediction* — detects relevant words locally, displays dismissible suggestions above composer, supports multiple languages, never auto-replaces text, logs zero message content, handles all 6 states).
- **Master Lifecycle Statuses**: `IDEA -> PLANNED -> SPECIFIED -> DESIGNED -> IN_DEVELOPMENT -> TESTING -> RELEASED` (or `DEPRECATED` / `REMOVED` with documented reason — **never** silent disappearance).
