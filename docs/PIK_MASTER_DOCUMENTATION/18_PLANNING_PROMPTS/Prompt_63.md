Prompt 63 — Edge-case and failure-scenario audit
Original objective: Develop a comprehensive scenario catalogue covering network failure, device changes, duplicate actions, deleted accounts, blocked users, expired content, unavailable services, interrupted uploads, inconsistent data, simultaneous actions and partial transactions. Assess recovery, consistency, privacy and user feedback for every relevant scenario.
1. Research approach
Pik must be tested as a distributed, stateful application—not simply as a collection of screens. A user action can involve an Android client, API gateway, backend service, database, event broker, media provider, notification service and external integration. Any boundary can fail independently.

Use a combination of:
- Failure Mode and Effects Analysis (FMEA).
- Fault-tree analysis.
- State-transition testing.
- Boundary-value and property-based testing.
- Concurrency and race-condition testing.
- Fault injection and resilience testing.
- Recovery and data-integrity verification.
FMEA should record the failure mode, cause, effect, severity, likelihood, detectability, mitigation and accountable owner. A numerical risk priority number can help prioritise, but it must not replace judgement: a low-frequency privacy breach can still be unacceptable.

Google SRE recommends testing reliability rather than relying solely on assumptions about how a system behaves. AWS's Well-Architected guidance also recommends staged resilience tests and fault injection to validate behaviour under degraded conditions. Stress Testing: Build Confidence in System+1

2. Master edge-case catalogue
Failure scenario	Pik example	Expected system behaviour
Network loss	Message send interrupted	Preserve draft and show pending/failed state accurately
Weak connectivity	Profile image loads partially	Retry safely without duplicating content
Device change	User logs in on a new phone	Reauthenticate, sync authorised data and revoke old sessions if requested
Duplicate action	User taps Send twice	Idempotency prevents duplicate creation
Simultaneous actions	Two users edit a shared plan	Resolve conflict using defined ownership and version rules
Deleted account	User is deleted while another user views their profile	Remove or restrict access consistently
Blocked account	Blocked person opens an old deep link	Enforce block permissions server-side
Expired content	User opens an expired story	Show a clear expired state, not stale content
Unavailable provider	Place or map service is down	Preserve core app operation and explain unavailable functionality
Interrupted upload	Video upload stops halfway	Resume or restart safely; do not publish incomplete media
Partial transaction	Subscription or payment callback is delayed	Reconcile provider state; do not claim success prematurely
Inconsistent replicas	A profile change appears on one device but not another	Converge to the authoritative state
Delayed notification	Push arrives after a connection was removed	Recheck current permissions before opening content
Clock/time-zone change	Shared event crosses time zones	Preserve the intended instant and display local time correctly
App process death	User closes Pik during a multi-step form	Restore safe progress without duplicating submissions
3. Pik-specific failure priorities
A. Identity and permissions

Test account deletion during an active session, password/passkey changes during token refresh, blocked users with old chat links, group-member removal during message delivery, and revoked consent while a background task is pending.

Required invariant: A stale client or delayed event must never restore access that the server has revoked.

B. Chat and media

Test duplicate sends, out-of-order events, failed delivery acknowledgements, offline message queues, multi-device edits, media upload cancellation, and messages arriving after a block or deletion.

Message states must distinguish queued, sent to server, delivered to recipient device and read where those states are supported. A client must not display “delivered” merely because a local send action was accepted.

C. Shared experiences and financial records

Test two users editing the same plan, one user withdrawing consent, a place becoming unavailable, duplicate expense submissions, conflicting settlement updates and delayed payment-provider callbacks.

Financial actions require stricter handling than ordinary content actions. Do not blindly retry a non-idempotent payment operation. Reconcile its status with the provider before initiating another charge.

D. AI and recommendations

Test model timeout, stale context, wrong-user context, retrieval failure, provider outage, prompt injection, model-version change and recommendation data arriving after a user's preference or block list changes.

The AI service must fail closed for sensitive context access. A model outage should not disable account security, blocking or reporting.
4. Recovery and consistency rules
Pik should define an explicit recovery policy for every operation:
- Retry: Safe only when the operation is idempotent or has a stable idempotency key.
- Resume: Suitable for interrupted uploads and supported long-running operations.
- Compensate: Use a compensating action when a multi-step workflow cannot be rolled back atomically.
- Reconcile: Compare local, server and provider states after uncertain outcomes.
- Reject: Refuse actions that are no longer authorised.
- Escalate: Send high-impact unresolved cases to human support.
Android's official offline-first guidance distinguishes online-only, queued and lazy writes. It also explains that local/network synchronisation requires explicit conflict-resolution design. This is directly relevant to Pik's offline drafts, saved items, profile edits and shared goals. developer.android.com+1

5. Required test artefacts
1. Edge-case catalogue with stable scenario IDs.
2. FMEA register.
3. State-transition diagrams for high-risk workflows.
4. Retry and idempotency policy.
5. Conflict-resolution policy.
6. Recovery and reconciliation test cases.
7. Data-integrity invariants.
8. User-facing error-message catalogue.
9. Fault-injection test plan.
10. Risk-based release-blocking criteria.
Proposed release blockers: unauthorised access after blocking or deletion; duplicate charges; incorrect settlement state; exposure of private content; loss of user-created data; or inability to report serious abuse.

Research gaps: The final catalogue cannot be closed until the complete feature registry, API contracts, event catalogue and data ownership model are available.

Status: EXPANDED_COVERAGE — FEATURE-LEVEL SCENARIO MAPPING PENDING
