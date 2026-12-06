Prompt 43 — Backend architecture and service boundaries
Stage 5 — System Architecture
 Research report


Original objective:
Design backend responsibilities, domain boundaries, service ownership, business logic, authentication, authorisation, profile services, messaging, social content, recommendations, payments, notifications and administration. Evaluate modular monolith versus microservices, service extraction criteria, API gateways, internal communication, resilience and deployment topology. Pik_Pre_Development_Planning.md


1. Executive architecture recommendation
Pik should begin with a modular monolith, designed around explicit business domains and enforceable module boundaries, rather than launching with dozens of independently deployed microservices.

The backend should separate product capabilities into domain modules while retaining a manageable initial deployment topology. Services can be extracted later when there is evidence that independent scaling, fault isolation, deployment cadence, security boundaries or team ownership justify the additional operational cost.

This is not a recommendation to build one unstructured backend. It is a recommendation to build one deployable system with strong internal architecture.

AWS's architecture guidance explicitly identifies the trade-off: modular monoliths can evolve towards distributed services, while microservices add deployment, tracing, debugging and operational complexity. AWS Well-Architected Framework

2. Backend responsibilities
The backend is responsible for all authoritative decisions involving identity, permissions, shared state, safety, financial records and platform-wide consistency.

The Android client must never be treated as the authority for these decisions.
Responsibility	Backend ownership
Identity	Account identity and authentication
Access	Authorisation and eligibility
Profiles	Profile records, visibility and questionnaires
Discover	Search eligibility and discovery candidates
Connect	Requests, connection lifecycle and relationship permissions
Chat	Message persistence, delivery state and membership
Social	Posts, stories, comments, reactions and visibility
Explore	Places, activities, invitations and plans
Grow	Shared goals, promises, routines and memories
AI	AI orchestration, access control and audit
Pulse	Notification preferences and event routing
Trust	Reports, blocks, moderation and safety actions
Shared platform	Billing integrations, configuration and administration
2.1 Domain ownership principle
Every business entity needs one authoritative owner.

For example:
- The Connect domain owns connection status.
- Chat owns conversation membership and message records.
- Trust owns block and report decisions.
- Profile owns profile visibility settings.
- Pulse owns notification preferences and delivery orchestration.
Other domains may consume these records through contracts, but must not independently create conflicting copies of their business rules.
3. Proposed backend domain architecture
API edge

Mobile API · authentication · rate limiting · request validation
Pik application domain modules
Identity & Access
Profile
Discover
Connect
Chat
Social
Explore
Grow
AI
Pulse
Trust & Safety
Billing & Entitlements
Administration
Transactional data

PostgreSQL · Redis
Media and events

Object storage · event broker
External providers

Push · maps · payments · AI models · email/SMS
4. Modular monolith versus microservices
Dimension	Modular monolith	Microservices
Deployment	One main deployable application	Multiple independently deployed services
Initial complexity	Lower	Higher
Transactions	Easier across modules if carefully designed	Usually require distributed consistency
Scaling	Application-level scaling	Independent service scaling
Fault isolation	Requires internal resilience boundaries	Stronger process-level isolation
Observability	Simpler initial tracing	Distributed tracing is essential
Team autonomy	Moderate	Higher with mature ownership
Infrastructure cost	Usually lower initially	Higher operational overhead
Technology flexibility	More constrained	More independent choices
Suitability for early Pik	Recommended	Selective future extraction
Recommendation
Start with:
- One modular backend application.
- Clear domain modules.
- Separate read and write responsibilities where justified.
- Database ownership boundaries.
- Event-driven internal integration for selected asynchronous workflows.
- Independently scalable workers for media processing and other heavy workloads when needed.
Do not split every pillar into a separate service simply because Pik has ten pillars. Product pillars are user-facing organisation; service boundaries should follow data ownership, transaction boundaries, change patterns and operational requirements.
5. Proposed service extraction sequence
Potential future extraction candidates:
1. Media processing and delivery.
2. Real-time messaging infrastructure.
3. Search and recommendation computation.
4. Notification delivery.
5. AI inference and orchestration.
6. Analytics and event processing.
Extraction should require measurable justification:
- Sustained resource contention.
- Different availability requirements.
- Independent scaling requirements.
- Distinct security or compliance boundaries.
- Independent release cadence.
- Clear data ownership.
- A team capable of operating the service.
6. API gateway and request edge
The API edge should provide:
- TLS termination.
- Request routing.
- Authentication-token validation.
- Rate limiting.
- Request-size limits.
- API version routing.
- Request correlation IDs.
- Basic abuse controls.
- Safe error translation.
It must not become the place where every product rule is implemented.

Object-level authorisation belongs close to the data and domain operation. OWASP specifically identifies broken object-level authorisation, broken authentication and property-level authorisation among the leading API security risks. OWASP Developer Guide+1

7. Internal communication
Use two primary communication patterns.

Synchronous commands and queries

Suitable for:
- Reading a profile.
- Updating settings.
- Accepting a connection request.
- Creating a post.
- Loading a conversation.
Asynchronous domain events

Suitable for:
- A new message requiring notification.
- A post requiring media processing.
- A profile update requiring search-index refresh.
- A report requiring moderation workflow.
- An account deletion requiring data cleanup across domains.
Use an outbox pattern for reliable event publication: write the business change and its event record in the same database transaction, then publish the event asynchronously. Consumers must be idempotent.

Do not assume that an event broker alone guarantees exactly-once business effects.
8. Authentication and authorisation
Authentication answers: Who is the user?

Authorisation answers: What may this user do to this resource in this context?

Pik needs both.

Recommended controls:
- Central identity and session management.
- Short-lived access credentials with controlled renewal.
- Device/session management.
- Role-based permissions for staff and administrators.
- Resource-level access checks.
- Relationship-aware access policies.
- Explicit account and age eligibility checks.
- Service-to-service identity.
- Auditable privileged actions.
A profile being visible does not imply that every field is visible. A connection does not imply unrestricted access to messages, private media or financial records.
9. Domain-specific backend responsibilities
Domain	Core backend capabilities
Identity	Registration, login, session, account recovery
Profile	Profile attributes, questionnaires, visibility, verification references
Discover	Candidate eligibility, filtering and search
Connect	Requests, acceptance, relationship states and permissions
Chat	Message storage, conversation membership and delivery
Social	Content lifecycle, visibility, reactions and comments
Explore	Places, activities, plans and invitations
Grow	Goals, shared commitments and progress records
AI	Context authorisation, inference orchestration and evaluation
Pulse	Event-to-notification mapping and user preferences
Trust	Reporting, blocking, appeals and moderation records
Billing	Subscription state and payment-provider integration
Administration	Operational tools, access control and audit trails
10. Resilience and deployment topology
Initial topology should be deliberately simple:
- Stateless API application instances.
- Managed relational database.
- Redis only for justified cache or coordination use.
- Object storage for media.
- Background worker processes.
- Managed message broker when asynchronous volume justifies it.
- Centralised logs, metrics and traces.
- Separate development, staging and production environments.
Critical dependencies need timeouts, bounded retries, circuit breakers where appropriate, idempotency and graceful degradation.
Proposed Prompt 43 decisions
ID	Decision	Status
P43-D01	Begin with a modular monolith	Proposed
P43-D02	Organise backend around business domains	Proposed
P43-D03	Keep domain ownership explicit	Proposed
P43-D04	Use a controlled API edge	Proposed
P43-D05	Enforce resource-level authorisation	Proposed
P43-D06	Use asynchronous events for selected workflows	Proposed
P43-D07	Apply transactional outbox where reliability requires it	Proposed
P43-D08	Extract services only when justified by evidence	Proposed
P43-D09	Keep AI, search and media boundaries independently evolvable	Proposed
P43-D10	Make Trust and administrative actions auditable	Proposed
Outstanding: Final backend language/framework, hosting provider, service-level objectives, team ownership and deployment topology require architecture review and workload estimates.
