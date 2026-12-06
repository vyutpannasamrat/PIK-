# Pik Prema Ishq Kadal — Database Schema & Data Engineering

## 1. Critical Database Engineering Rules
Every table and migration MUST enforce:
- **UUID primary keys** (`uuid`).
- **Foreign key constraints**, **unique constraints**, and **check constraints**.
- **Transaction management** & **optimistic concurrency control** (version columns where concurrent updates occur, e.g., shared expenses).
- **Database migrations** with explicit rollback strategies.
- **Appropriate indexes** driven by query plans.
- **Soft deletion** only where justified; **data retention policies** for all sensitive tables.
- **Row-Level Security (RLS)** and tenant/resource-level authorization.
- **UTC timestamps** (`created_at`, `updated_at`), preserving user timezones separately for scheduling.
- **Exact decimal monetary types** (`NUMERIC` / `DECIMAL`) — **never floating-point** (`FLOAT`/`DOUBLE`).
- **Immutable audit records** for sensitive actions and financial ledger entries.
- **Geospatial**: PostgreSQL + **PostGIS** for location discovery.
- **Partitioning**: Partition high-volume `messages` (and event) tables by time or suitable partition key when measured volume warrants it.
- **Analytics Aggregation**: Use separate aggregated tables rather than repeatedly scanning raw `messages`.
- **Media Storage**: Keep binary media outside the primary relational database (Object Storage + CDN; store only metadata and object keys in Postgres).

---

## 2. Logical Schema Inventory

This is the logical schema inventory. Tables may be consolidated or separated after workload and access-pattern analysis, but every domain entity must have clear ownership and access permissions.

### 2.1 Identity & Profiles
- `users`, `user_credentials`, `user_sessions`, `user_devices`
- `user_profiles`, `profile_photos`, `profile_preferences`, `profile_privacy_settings`, `profile_versions`
- `age_verifications`, `identity_verifications`, `verification_events`

### 2.2 Pik Intelligence
- `question_bank`, `question_categories`, `question_versions`, `question_options`, `question_dependencies`, `question_assignments`
- `user_answers`, `answer_history`
- `interest_catalog`, `user_interests`, `user_interest_evidence`
- `profile_confidence`, `profile_level_history`

### 2.3 Discovery & Matching
- `discovery_preferences`, `discovery_candidates`, `discovery_impressions`
- `likes`, `passes`, `connection_requests`, `matches`, `compatibility_results`, `recommendation_impressions`

### 2.4 Social
- `posts`, `post_media`, `stories`, `story_views`, `reactions`, `comments`, `follows`, `social_groups`, `group_members`

### 2.5 Chat & Messaging
- `conversations`, `conversation_members`, `messages`, `message_attachments`, `message_reactions`, `message_receipts`, `message_edits`, `message_deletions`, `typing_presence`

### 2.6 Connection Portal
- `connections`, `connection_states`, `connection_events`, `connection_ranks`, `rank_history`, `badges`, `user_badges`, `shared_milestones`, `connection_preferences`

### 2.7 Financial Management
- `expense_groups`, `expenses`, `expense_participants`, `expense_splits`, `payments`, `reimbursements`, `gifts`, `gift_recipients`, `settlements`, `settlement_items`, `settlement_confirmations`

### 2.8 Personal Growth
- `personal_goals`, `selfcare_plans`, `routines`, `routine_completions`, `shared_activities`, `activity_history`

### 2.9 Promises & Notifications
- `commitments`, `commitment_participants`, `reminders`, `reminder_schedules`, `reminder_deliveries`, `notification_preferences`, `notification_events`

### 2.10 Safety, Privacy & Operations
- `reports`, `blocks`, `moderation_cases`, `moderation_actions`, `consent_records`, `data_access_logs`, `audit_events`, `deletion_requests`, `user_exports`

### 2.11 Event Outbox
- `outbox_events` (transactional outbox for reliable event publication)

---

## 3. Core Entity Relationships

```mermaid
erDiagram
    USERS ||--|| USER_PROFILES : "has"
    USERS ||--o{ USER_ANSWERS : "answers"
    USERS ||--o{ USER_INTERESTS : "owns"
    USERS ||--o{ CONNECTIONS : "participates"
    CONNECTIONS ||--o{ CONNECTION_EVENTS : "records"
    USERS ||--o{ CONVERSATION_MEMBERS : "joins"
    CONVERSATIONS ||--o{ CONVERSATION_MEMBERS : "contains"
    CONVERSATIONS ||--o{ MESSAGES : "stores"
    USERS ||--o{ EXPENSES : "creates"
    EXPENSES ||--o{ EXPENSE_SPLITS : "contains"
    USERS ||--o{ COMMITMENTS : "creates"
```
