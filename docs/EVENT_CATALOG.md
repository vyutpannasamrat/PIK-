# Pik Prema Ishq Kadal — Event Catalog & Event-Driven Architecture

## 1. Core Event-Driven Rules
- Modules communicate asynchronously via **domain events** rather than tightly coupled synchronous cross-module calls.
- **Transactional Outbox Pattern**: Persist domain events into `outbox_events` within the same database transaction as the state mutation so committed transactions never silently lose events.
- **At-Least-Once Delivery**: Assume events may be delivered more than once; every consumer MUST be **idempotent**.
- **Event Versioning**: Every event schema includes `event_type`, `event_version`, `event_id` (stable UUID), and UTC `created_at`.

---

## 2. Domain Events

### 2.1 `MATCH_CREATED`
```json
{
  "event_type": "MATCH_CREATED",
  "event_version": 1,
  "event_id": "evt_001",
  "user_a": "uuid_a",
  "user_b": "uuid_b",
  "mode": "DATING",
  "created_at": "2026-12-04T12:00:00Z"
}
```
**Subscribers**:
- `Notification` -> Send match notification (respecting quiet hours/preferences)
- `Chat` -> Create or enable conversation
- `Connection` -> Create initial connection record (`Pik` / `Stranger`)
- `Analytics` -> Record matching event
- `Recommendation` -> Prepare relevant shared suggestions

### 2.2 `EXPENSE_CREATED`
Flow: `EXPENSE_CREATED` -> Expense ledger -> Expense event -> Settlement projection -> Financial summary -> Notification (if enabled).

### 2.3 Connection & Safety Events
- `CONNECTION_RANK_REQUESTED` / `CONNECTION_RANK_CONFIRMED` / `CONNECTION_TERMINATED` (triggers breakup settlement freeze on Financial module)
- `USER_BLOCKED` / `USER_DELETED` (triggers session revocation, pending upload cleanup, feed/chat isolation)

---

## 3. Communication & Analytics Events
Structured interaction events stored separately from raw message contents:
- `MESSAGE_SENT`
- `MESSAGE_DELIVERED`
- `MESSAGE_READ`
- `MESSAGE_REPLIED`
- `CONVERSATION_OPENED`
- `CALL_STARTED`
- `CALL_ENDED`
- `REACTION_ADDED`

**Required Fields**:
- `event_id` (UUID)
- `user_id` (UUID)
- `conversation_id` (UUID)
- `event_type`
- `server_timestamp` (UTC — authoritative; never trust device clocks alone)
- `client_timestamp` (optional, for reference only)
- `device_session_id`
- `processing_status`
