Prompt 44 — Complete database and data modelling
Stage 5 — System Architecture
 Research report


Original objective:
Design Pik's logical and physical data architecture. Identify entities, attributes, primary keys, foreign keys, indexes, constraints, cardinality, relationships, event data, audit records, historical data, retention and deletion. Examine PostgreSQL, PostGIS, Redis, vector databases, search indexes, analytical stores and object storage. Produce an entity catalogue, ER diagrams and data lifecycle specifications. Pik_Pre_Development_Planning.md


1. Database strategy
Pik should use a relational database as its transactional system of record, with supporting infrastructure introduced only for workloads that justify it.

Recommended baseline:
- PostgreSQL: transactional and relational data.
- PostGIS: spatial queries and location-based discovery.
- Redis: selected cache, rate-limit and ephemeral coordination workloads.
- Object storage: photographs, videos, audio and other media.
- Search index: full-text and discovery search where PostgreSQL is insufficient.
- Vector index: AI retrieval and semantic similarity where justified.
- Analytical store: reporting and high-volume event analysis when required.
Do not treat these technologies as interchangeable databases. Each has a distinct consistency, query and operational profile.
2. Logical data architecture
Pik's entities should be organised by domain ownership.
2.1 Identity and account entities
Entity	Purpose	Key relationships
User	Core account identity	One-to-one with account profile
UserCredential	Authentication credential metadata	Belongs to user
UserSession	Device/session records	Many per user
UserDevice	Registered devices	Many per user
AccountStatusHistory	Account state changes	Many per user
UserConsent	Purpose-specific consent records	Many per user
UserPreference	Personal settings	Many per user
Do not put every profile attribute into the core User record. Identity and profile data have different access patterns and privacy requirements.
2.2 Profile entities
Entity	Purpose
Profile	Public and private profile attributes
ProfileField	Typed profile attribute definition
ProfileFieldValue	User's value for a field
Questionnaire	Questionnaire definition and version
QuestionnaireQuestion	Question definition
QuestionnaireResponse	User's answer
Interest	Controlled interest catalogue
UserInterest	User-to-interest relationship
VerificationRecord	Verification process metadata and status
ProfileVisibilityRule	Visibility configuration
ProfileRevision	Historical profile version
Adaptive questionnaires require versioned question definitions. A user's answer must be traceable to the exact question version and purpose at the time it was collected.
2.3 Discover and Connect entities
- DiscoveryPreference
- DiscoveryFilter
- DiscoveryImpression
- ProfileRecommendation
- ConnectionRequest
- Connection
- ConnectionStateHistory
- ConnectionPreference
- ConnectionInteraction
- BlockRecord
- UserReport
- AppealRecord
A connection should have explicit lifecycle states, timestamps and actor information. Avoid using a single boolean such as is_connected to represent requests, pending states, acceptance, expiry and termination.
2.4 Chat entities
- Conversation
- ConversationMember
- Message
- MessageRevision
- MessageAttachment
- MessageReaction
- MessageReceipt
- MessageDeliveryAttempt
- MessageDraftMetadata
- ConversationMuteSetting
- ConversationEvent
- CallSession
- CallParticipant
Messages should have stable identifiers, server ordering metadata and idempotency protection. Delivery state should distinguish server acceptance, recipient delivery and read acknowledgement.
2.5 Social entities
- Post
- PostMedia
- Story
- StoryView
- Comment
- Reaction
- ShareRecord
- FeedImpression
- ContentVisibility
- ContentModerationRecord
- ContentReport
Content lifecycle should distinguish draft, processing, published, restricted, removed and deleted.
2.6 Explore and Grow entities
Explore
- Place
- PlaceCategory
- Activity
- Event
- Festival
- ExperiencePlan
- PlanParticipant
- Invitation
- Availability
- SharedBudget
- Expense
- ExpenseAllocation
- ExpenseSettlement
Grow
- SharedGoal
- GoalParticipant
- GoalMilestone
- Promise
- Routine
- RoutineCheckIn
- Memory
- MemoryParticipant
- SharedProgressEvent
Financial records must be auditable and should not be modelled as informal chat metadata.
2.7 AI and recommendation entities
- AIInteraction
- AIConsentReference
- AIContextReference
- AIModelVersion
- AIOutputEvaluation
- RecommendationCandidate
- RecommendationExposure
- RecommendationFeedback
- RankingExperiment
- UserFeedbackPreference
- EmbeddingReference
Avoid storing unnecessary raw conversation content in analytics or AI logs.
2.8 Platform entities
- Notification
- NotificationPreference
- NotificationDelivery
- Subscription
- Entitlement
- PaymentProviderReference
- PaymentEvent
- AuditLog
- SecurityEvent
- SupportCase
- AdministrativeAction
- DataExportJob
- DataDeletionJob
3. Entity relationship overview
USER
PROFILE
CONSENT
SESSION
DEVICE
PREFERENCES
VERIFICATION
CONNECTION

Requests · participants · history
CONVERSATION

Members · messages · receipts
SOCIAL CONTENT

Posts · stories · reactions
EXPLORE / GROW

Plans · goals · expenses
TRUST · AUDIT · NOTIFICATION · ENTITLEMENT

Cross-domain platform records
This is a logical overview, not a final physical ER diagram. Exact attributes, cardinalities and deletion dependencies must be finalised through schema design.
4. Primary keys and identifiers
Use stable identifiers that do not expose sequential account counts or reveal sensitive information.

Recommended rules:
- Primary keys should be immutable.
- Foreign keys should enforce valid relationships.
- Public-facing identifiers should not reveal internal database structure.
- IDs must not be treated as authorisation tokens.
- Multi-tenant or account-specific records should include explicit ownership context.
- Event and message IDs should support deduplication.
- External provider IDs should be stored separately from internal IDs.
UUIDs or another suitable opaque identifier strategy can be used, with indexing and storage overhead considered.
5. Constraints and data integrity
Use database constraints for invariants that must always hold:
- NOT NULL for required fields.
- UNIQUE for unique account identifiers where policy requires.
- Foreign keys for relationships.
- CHECK constraints for bounded values.
- Unique compound constraints for duplicate prevention.
- Transactions for multi-record updates.
Examples:
- One active membership per user/conversation.
- A connection request cannot have an invalid state.
- A message cannot belong to a nonexistent conversation.
- An expense allocation cannot exceed the applicable validated total.
- A user cannot create duplicate reactions of the same type on the same content.
Business rules that depend on external state must still be validated in the backend transaction.
6. Indexing strategy
Potential indexes include:
Table	Candidate index
Profile	User ID and visibility
ProfileFieldValue	Profile ID + field ID
Connection	Participant IDs + state
ConversationMember	User ID + conversation ID
Message	Conversation ID + server sequence
Message	Conversation ID + timestamp
Post	Author ID + publication timestamp
Notification	User ID + unread state + creation time
Expense	Plan ID + participant ID
AuditLog	Subject ID + timestamp
RecommendationExposure	User ID + experiment + timestamp
Indexes must be selected from measured query patterns. Excessive indexing slows writes and increases storage.

PostgreSQL's partitioning documentation explains that partitioning can improve performance for certain large-table workloads, but it requires deliberate partition keys and operational management. It is not a default optimisation for every table. postgresql.org

7. Spatial architecture with PostGIS
Location-based features include:
- Nearby discovery.
- Place search.
- Date recommendations.
- Activity search.
- Distance-based filtering.
- Map displays.
PostGIS should be evaluated for geospatial indexing and distance queries.

Privacy requirements:
- Collect location only when needed.
- Avoid retaining precise location indefinitely.
- Separate user location from public profile location.
- Use coarse or approximate locations for display when possible.
- Restrict access to sensitive location records.
- Make location-derived recommendations understandable and controllable.
8. Redis, search and vector storage
Technology	Appropriate role	Not a substitute for
PostgreSQL	Transactional system of record	High-volume transient cache
PostGIS	Spatial data and queries	Consent/visibility authority
Redis	Cache, ephemeral coordination, rate limits	Durable authoritative records
OpenSearch or equivalent	Search and retrieval index	Transactional database
Vector database/index	Semantic retrieval and similarity	Permission enforcement
Object storage	Media bytes and large objects	Relational metadata
The backend must check permissions before returning search or vector-retrieved records. A vector similarity match does not grant access to the matched data.
9. Historical data, audit and retention
Pik needs multiple forms of historical records:
- Profile revisions.
- Connection state history.
- Consent changes.
- Message edits and deletion markers.
- Payment/expense changes.
- Administrative actions.
- Moderation decisions.
- Security events.
- AI model and prompt configuration references.
Historical records must not become a loophole for retaining personal data after a valid deletion request. Define lawful retention exceptions, pseudonymisation and deletion propagation per data category.
10. Data lifecycle specification
Data category	Create	Update	Delete/retain
Account	Registration	Account changes	Deletion workflow
Profile	Onboarding	User edits	Delete or retain only lawful records
Questionnaire	Response	Correct/re-answer	Purpose-specific retention
Messages	Send	Edit where supported	Deletion policy and legal exceptions
Media	Upload	Metadata changes	Object and derivative cleanup
Location	Feature use	New consented sample	Short, purpose-based retention
Consent	User action	New version/withdrawal	Evidence retention as legally required
Payment reference	Provider callback	Reconciliation	Financial/legal retention schedule
Security log	Security event	Append-only	Defined compliance retention
Analytics	Product event	Derived aggregation	Retention and de-identification policy
Proposed Prompt 44 decisions
- PostgreSQL as the primary transactional database.
- PostGIS for spatial features.
- Redis only for justified ephemeral/cache workloads.
- Object storage for media.
- Separate search and vector infrastructure when required.
- Domain-owned entity catalogues.
- Explicit lifecycle and deletion dependencies.
- Versioned questionnaires and consent records.
- Auditable financial and safety records.
Outstanding: Final ERD, field-level classification, SQL schemas, cardinalities, retention periods, partitioning decisions and data volume estimates require subsequent design and legal review.
