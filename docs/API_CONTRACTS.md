# Pik Prema Ishq Kadal — API, Realtime & Media Contracts

## 1. REST API Structure
Use REST APIs for standard business operations and WebSockets / managed realtime channels for live updates.

### Base Endpoints (`/api/v1/*`)
- `/api/v1/auth` — registration, login, OTP, Google sign-in, token refresh, session revocation, MFA
- `/api/v1/users` — user account, devices, exports, deletion requests
- `/api/v1/profiles` — profile CRUD, photos, preferences, privacy settings, version history
- `/api/v1/verification` — 18+ age verification, identity verification, photo verification
- `/api/v1/questions` — adaptive question retrieval
- `/api/v1/answers` — answer submission and history
- `/api/v1/discovery` — separate Friends / Dating / Casual candidate feeds (cursor-paginated)
- `/api/v1/matches` — likes, passes, connection requests, mutual matches, compatibility
- `/api/v1/connections` — connection portal, rank state machine transitions, milestones, badges
- `/api/v1/messages` — conversation history (cursor-paginated), send, edit, delete, reactions, search
- `/api/v1/media` — signed upload URLs, media metadata, authorized delivery URLs
- `/api/v1/stories` — story creation, viewing, reactions, server-enforced expiration
- `/api/v1/expenses` — shared expenses, splits, payments, reimbursements, settlements, disputes
- `/api/v1/gifts` — gift records, Gift Memory, gift recommendations
- `/api/v1/recommendations` — food/restaurants, movies, local trends, conversation starters
- `/api/v1/commitments` — promises, goals, routines, shared calendar, recurrence rules
- `/api/v1/analytics` — opt-in message balance, response-time distributions, connection-health trends
- `/api/v1/notifications` — preferences, quiet hours, in-app notification inbox
- `/api/v1/safety` — blocks, reports, appeals, consent management
- `/api/v1/festivals`, `/api/v1/celebration-preferences`, `/api/v1/outfits`, `/api/v1/activities`, `/api/v1/trips`, `/api/v1/shared-experiences`, `/api/v1/reminders` — Pik Celebrations & Experiences (Module Y)

### Mandatory Endpoint Requirements
Every endpoint MUST implement:
1. Authentication (short-lived access tokens + securely managed revocable refresh tokens).
2. Resource-level authorization (verify caller owns or participates in the resource).
3. Strict input validation.
4. Rate limiting and backpressure.
5. Consistent error response schema.
6. Request correlation IDs (`X-Correlation-ID`).
7. Idempotency keys for sensitive mutations (messages, payments, settlements, connection transitions).
8. API versioning (`/api/v1/...`).
9. Audit logging for sensitive actions.
10. **Zero Client Trust**: Clients never compute settlements, award verification badges, or promote relationship ranks.

---

## 2. Real-Time Messaging Engine

### 2.1 Message Lifecycle
1. **Message composition**: Sender writes/records message.
2. **Local persistence**: Client stores `PENDING` message in Room DB.
3. **Server validation**: Auth, conversation membership, block status, and permissions verified.
4. **Database persistence**: Server assigns UUID, conversation sequence number, and UTC timestamp.
5. **Realtime distribution**: Connected recipient devices receive via WebSocket / realtime channel.
6. **Delivery acknowledgement**: Server and recipient acknowledge delivery separately.
7. **Read acknowledgement**: Read status updated subject to user privacy settings.

### 2.2 Delivery State Machine
`PENDING` -> `SENT` -> `DELIVERED` -> `READ` (plus `FAILED` / `RETRY` states).

### 2.3 Messaging Capabilities
- WebSockets for live chat; Room + server persistence for offline delivery & multi-device sync.
- Conversation sequence numbers for ordering; idempotency keys for duplicate prevention.
- Cursor-based pagination; dedicated indexed message search.
- Reply threads, quote & mention, edit history, delete-for-me, delete-for-everyone (within defined rules), scheduled messages, pinned messages, voice transcription (with consent), translation, spam prevention, message requests, disappearing messages.
- **Optional E2EE Trade-off**: If true end-to-end encryption is enabled for a conversation, server-side message content analysis and AI conversation recommendations are restricted. Never promise both unrestricted private-message AI analysis and full E2EE.

---

## 3. Media Pipeline (Instagram / Snapchat Style)
```text
Camera / Gallery -> Local validation -> Upload authorization (signed URL) -> Object storage
  -> Media processing queue -> Compression / Thumbnails -> Moderation -> Metadata persistence -> Authorized delivery
```
- **Formats**: JPEG / WebP for images; H.264 (or supported codecs) + adaptive streaming for larger videos.
- **Security**: Signed URLs, expiring media permissions, storage lifecycle rules.
- **Stories**: Server-side expiration scheduler and cleanup process (never rely solely on the Android client to delete expired content).

---

## 4. Audio & Video Calls (WebRTC)
- Signalling server + session management.
- STUN + TURN relay infrastructure.
- Network quality adaptation, call state management, call reconnection, call notifications, abuse reporting, and permission handling.
- Multi-party calls: Use an **SFU (Selective Forwarding Unit)** rather than full-mesh streams.
