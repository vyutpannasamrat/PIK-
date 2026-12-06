Prompt 46 — Real-time communication, media and notification infrastructure
Stage 5 — System Architecture
 Research report


Original objective:
Design messaging delivery, WebSockets or equivalent real-time transport, message queues, event ordering, delivery acknowledgements, retries, deduplication, offline queues, synchronisation, voice/video transport, media processing, storage and push notifications. Address multi-device consistency, group delivery, call signalling, network switching and unreliable connectivity. Pik_Pre_Development_Planning.md


1. Real-time infrastructure overview
Pik's real-time architecture should separate five concerns:
1. Durable business records: messages, memberships, calls and delivery state.
2. Real-time transport: low-latency delivery to connected devices.
3. Asynchronous event processing: notifications, moderation, media processing and downstream updates.
4. Media transport and storage: image, audio and video handling.
5. Offline synchronisation: recovery when devices disconnect or miss events.
A WebSocket connection is a transport channel, not a durable message database. Persist messages independently.
2. Messaging delivery architecture
Sender device
Authenticated real-time/API gateway
Chat domain service

Membership · permissions · validation · idempotency
Message store

Durable record
Event outbox

Delivery event
Realtime fan-out and push notification workers
Recipient devices
2.1 Message lifecycle
A message should move through explicit states:
- Draft.
- Submitted.
- Accepted by server.
- Persisted.
- Delivered to recipient device.
- Read, where supported.
- Edited, where supported.
- Deleted or removed according to policy.
- Failed or rejected.
Do not use one generic “sent” state to imply all these outcomes.
2.2 Message identifiers and ordering
Every message should have:
- Client-generated operation ID.
- Server-generated message ID.
- Conversation ID.
- Sender ID.
- Server-assigned ordering sequence.
- Creation and acceptance timestamps.
- Optional reply/reference ID.
- Attachment references.
- Current lifecycle state.
The server should be authoritative for conversation ordering. Device timestamps are not reliable enough to establish global order.
2.3 Delivery guarantees
Pik should explicitly distinguish:
- At-most-once transport.
- At-least-once delivery attempts.
- Exactly-once logical effects through deduplication and idempotency.
Socket.IO's delivery documentation illustrates why this matters: it preserves ordering but its default arrival guarantee is at-most-once; stronger recovery requires application-level persistence, identifiers and acknowledgements. Socket.IO+1


The architecture should therefore:
- Persist the message before confirming acceptance.
- Use stable message IDs.
- Deduplicate repeated client submissions.
- Track delivery acknowledgements separately.
- Reconcile missed events after reconnect.
- Avoid treating a successful socket write as proof of recipient delivery.
3. WebSocket and event transport
WebSockets are appropriate for:
- Live chat messages.
- Typing indicators.
- Presence changes.
- Conversation updates.
- Call signalling.
- Real-time collaboration states.
They are not appropriate as the only mechanism for durable state.
Connection lifecycle
The client needs to handle:
- Connect.
- Authenticate.
- Subscribe to authorised channels.
- Heartbeat.
- Temporary network loss.
- Reconnect with backoff.
- Reauthenticate if required.
- Resume from last acknowledged sequence.
- Reconcile missed records.
- Disconnect on logout or account restriction.
Use a per-device connection identity and verify membership before subscribing to conversation events.
4. Offline queues and synchronisation
When a user is offline:
- New messages may be drafted locally.
- Eligible sends may be queued.
- The UI must clearly mark pending messages.
- The client should retry with the same operation ID.
- The server should deduplicate retries.
- The recipient should receive the durable message after acceptance.
Do not queue every operation blindly. Some operations—such as a payment or a safety-sensitive state transition—may require a fresh server-side check before execution.
5. Multi-device consistency
A user may use Pik on several devices simultaneously.

The system must define:
- Message ordering.
- Read receipt policy.
- Draft ownership.
- Notification suppression when a conversation is active.
- Session revocation.
- Device-level delivery state.
- Conflict handling for edits and deletes.
- Reconnection and missed-event recovery.
Read receipts should have explicit product semantics. For example, the product must decide whether a read receipt is conversation-level or device-level, and whether users can disable it.
6. Group messaging
Group chat requires:
- Conversation membership.
- Roles and administrative permissions.
- Join and leave history.
- Message fan-out.
- Member-specific delivery state.
- Group-level notification preferences.
- Blocking and safety behaviour.
- Removal and re-entry policies.
For large groups, avoid a synchronous fan-out operation that blocks message acceptance while every recipient device is contacted. Persist the message and fan out asynchronously.
7. Voice and video calls
A call architecture typically separates:
- Call setup and signalling.
- Participant authorisation.
- Session negotiation.
- Media transport.
- Quality monitoring.
- Call state and termination.
WebRTC is a candidate for real-time audio/video. A production system may require a Selective Forwarding Unit (SFU) for group calls, rather than relying exclusively on peer-to-peer media paths.

Important components:
- Signalling channel.
- Session description exchange.
- ICE connectivity.
- STUN/TURN infrastructure.
- Media relay or SFU.
- Call permissions.
- Network adaptation.
- Call quality metrics.
- Abuse reporting and blocking integration.
Do not store call media by default. Recording, if ever introduced, requires a separate legal, consent and retention assessment.
8. Media processing and storage
Proposed media pipeline
1. User selects media.
2. Client validates file type and size.
3. Backend authorises upload.
4. Client uploads to controlled object storage.
5. Backend verifies completion.
6. Processing workers generate safe derivatives.
7. Moderation and policy checks occur.
8. Approved media metadata is recorded.
9. Authorised users retrieve media through controlled delivery.
Media infrastructure
Component	Responsibility
Object storage	Original and derived media
Upload coordinator	Upload lifecycle and retry
Media processor	Transcoding, resizing and metadata
Moderation pipeline	Content-policy checks
CDN	Efficient authorised delivery
Metadata database	Ownership, visibility and lifecycle
Deletion worker	Derivative and cache cleanup
The media store should not become an independent source of user permissions. Authorisation must be enforced through the application and controlled media delivery.
9. Push notifications
Push notifications are a fallback delivery mechanism and an attention mechanism—not the source of truth for message history.

Use push for:
- New messages when the app is not actively connected.
- Connection requests.
- Invitations.
- Relevant social interactions.
- Account and security alerts.
- User-configured reminders.
Avoid putting private message bodies or sensitive profile information in push payloads.
10. Network switching and unreliable connectivity
Test:
- Wi-Fi to mobile-data transitions.
- Mobile data to Wi-Fi transitions.
- Temporary packet loss.
- High latency.
- Captive portals.
- Background/foreground transitions.
- Device sleep.
- Expired authentication.
- Server restart.
- Duplicate reconnect attempts.
The client should reconnect with exponential backoff and recover from the last acknowledged durable sequence.
Proposed Prompt 46 decisions
ID	Decision	Status
P46-D01	Persist messages independently of real-time transport	Proposed
P46-D02	Use WebSocket-based real-time delivery where appropriate	Proposed
P46-D03	Use server-assigned conversation ordering	Proposed
P46-D04	Deduplicate retryable message submissions	Proposed
P46-D05	Reconcile missed events after reconnection	Proposed
P46-D06	Use asynchronous fan-out for scalable group delivery	Proposed
P46-D07	Evaluate WebRTC and SFU infrastructure for calls	Proposed
P46-D08	Use object storage and media processing pipeline	Proposed
P46-D09	Keep push payloads privacy-minimal	Proposed
P46-D10	Test network switching and multi-device consistency	Proposed
Outstanding: Exact real-time provider, broker, WebRTC/SFU vendor, group size limits, media retention and call quality thresholds require prototype testing.
