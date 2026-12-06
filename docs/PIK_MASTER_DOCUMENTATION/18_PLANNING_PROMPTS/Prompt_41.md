Prompt 41 — Complete technical architecture and technology selection
Stage 5 — System Architecture
 Research in progress


Original objective from Pik_Pre_Development_Planning.md:
Evaluate architectural styles, application frameworks, backend languages, databases, caching, messaging, storage, hosting, deployment and observability technologies for Pik. Compare alternatives using reliability, performance, scalability, maintainability, security, ecosystem maturity, developer productivity and cost. Design an Android-first architecture with a credible evolution path. Distinguish initial requirements from future scaling needs.

This prompt is a technology-selection and architecture-evaluation exercise. It is not permission to start implementation or to lock in every technology choice.

The key architectural challenge is that Pik is not simply a dating application or a chat client. Its product scope spans identity and profiles, multi-intent discovery, social connections, messaging, media, recommendations, AI assistance, events and activities, memories, financial records, safety and moderation. The architecture must support these capabilities as one coherent product while keeping their responsibilities, data access and failure modes appropriately separated.

Research approach: Compare credible alternatives, identify where each fits, distinguish current needs from future scale, and record recommendations as proposed decisions requiring approval.
1. Architecture requirements derived from Pik's product scope
The Product Bible establishes several important architectural constraints:
- Pik is Android-first, but the backend should leave room for future iOS and web clients.
- It is a multi-intent social connection ecosystem, not a single-purpose matching application.
- Its domain model includes accounts, profiles, adaptive questionnaire answers, interests, intent preferences, verification, connections, content, conversations, messages, consent, recommendations, activities, experience plans, expenses, gifts, goals, memories, reports and blocks.
- Private message content must remain separate from general recommendation features.
- Consent, purpose limitation, encryption, least-privilege access, retention and deletion must be part of the data design.
- AI capabilities require distinct boundaries and controls, rather than one unrestricted intelligence layer.
- API and event contracts must address authentication, authorisation, idempotency, rate limits, pagination, validation and auditing. Pik_Prema_Ishq_Kadal_Product_Bible.docx
   Pik_Prema_Ishq_Kadal_Product_Bible.docx
The Product Bible also suggests a pragmatic initial direction: modular backend, PostgreSQL, object storage, Redis and managed push notifications, with search, vector retrieval, event streaming and analytical stores added only when justified. It identifies Kotlin and Jetpack Compose for Android and Java/Spring Boot or Python/FastAPI as backend candidates. Pik_Prema_Ishq_Kadal_Product_Bible.docx


These are strong starting hypotheses. Prompt 41 evaluates them rather than treating them as already approved.
1.1 Non-functional requirements
Requirement	Why Pik needs it	Architectural implication
Reliability	Users depend on accounts, connections, chat and safety features	Clear failure boundaries and recoverability
Performance	Discovery, feeds, chat and media need responsive interactions	Efficient APIs, caching and media delivery
Scalability	Traffic and media volume may grow unevenly	Horizontal scaling and independently scalable workloads
Maintainability	Many product domains will evolve	Explicit modules and ownership
Security	Personal, interpersonal and financial information is processed	Least privilege, encryption and auditability
Privacy	User consent and visibility vary by feature and purpose	Purpose-bound access and deletion propagation
Data integrity	Connections, expenses and consent need correct state	Transactional relational storage
Extensibility	Future clients and product capabilities are expected	Stable APIs and versioned contracts
Observability	Failures can span app, API, database and third parties	Correlated logs, metrics and distributed traces
Cost efficiency	Early traffic and engineering capacity are uncertain	Managed services and avoidance of premature infrastructure
1.2 Architecture quality framework
Use the six AWS Well-Architected pillars as one evaluation lens: operational excellence, security, reliability, performance efficiency, cost optimisation and sustainability. Google's Well-Architected Framework provides a similar cross-cloud assessment approach. These are evaluation frameworks, not prescriptions to use either cloud provider. AWS Well-Architected+2


For Pik, security and privacy are design constraints, not qualities to trade away for lower cost. Reliability and cost should be balanced against actual launch requirements, not hypothetical global-scale traffic.
2. Architectural style comparison
The most consequential decision is not the programming language. It is how Pik divides responsibilities and manages change.
2.1 Main architectural alternatives
Architecture	Strengths	Weaknesses	Pik suitability
Layered monolith	Simple deployment and debugging	Can accumulate tightly coupled modules	Good if disciplined
Modular monolith	Strong internal boundaries without distributed-service overhead	Requires module governance	Strong initial candidate
Microservices	Independent deployment and scaling	Network failures, distributed transactions, operational burden	Future option
Serverless functions	Managed execution and elastic scaling	Execution model constraints, vendor coupling and distributed workflow complexity	Selective use
Event-driven architecture	Loose coupling and asynchronous processing	Event ordering, duplication and debugging complexity	Add selectively
Service-oriented architecture	Explicit service contracts and integration	Can become heavyweight without clear boundaries	Possible later
Fully distributed architecture	Independent components across regions and teams	High cost and coordination burden	Not justified initially
2.2 Modular monolith
A modular monolith is one deployable backend application containing well-defined internal domain modules.

Conceptually:
Android application

Kotlin · Jetpack Compose · API client
Backend application — modular monolith
Identity & Accounts
Profiles & Preferences
Discovery & Connections
Chat & Social
Explore & Experiences
Money & Memories
AI & Recommendations
Trust & Moderation
Explicit module interfaces · Shared platform capabilities
PostgreSQL

Transactional records
Object storage

Images and media
Redis

Cache and ephemeral state
External providers

Push, maps, AI and verification
Advantages for Pik
- One primary backend deployment to operate initially.
- Easier transactions across closely related domains.
- Simpler local development and integration testing.
- Fewer network boundaries.
- Domain modules can be extracted later if justified.
- Lower initial operational overhead than a fleet of microservices.
Risks
- Poor module boundaries can turn it into a tightly coupled monolith.
- One deployment may affect multiple domains.
- Independent scaling of individual modules is limited.
- Shared database access can erode domain ownership.
Required controls
- Each module owns its business rules.
- Other modules interact through explicit interfaces.
- Avoid arbitrary cross-module table access.
- Keep infrastructure and domain logic separate.
- Define event contracts for asynchronous work.
- Enforce dependency rules in automated architecture tests.
2.3 Microservices
Microservices are independently deployable services organised around business capabilities.

Potential future service boundaries could include:
- Identity and account service.
- Messaging service.
- Media processing service.
- Discovery and recommendation service.
- Trust and moderation service.
- AI orchestration service.
- Notification service.
But each service introduces network communication, deployment, observability, authentication, data ownership and failure handling requirements.

Pik should not split every product pillar into a microservice simply because it has many features. A product module is not automatically an independently deployable service.
2.4 Recommendation
Proposed initial direction
Start with a modular monolith, supported by asynchronous workers and separately managed infrastructure components.

Define module boundaries from the beginning so that high-load or operationally distinct capabilities can be extracted later.

Do not adopt microservices as the default initial architecture.
3. Android application technology selection
Pik's initial client is Android-first. Its client architecture should support rich interactions, accessibility, offline behaviour, media, notifications and a large number of feature areas.
3.1 Android framework comparison
Option	Advantages	Limitations	Assessment
Kotlin + Jetpack Compose	Native Android, declarative UI, strong Android integration	Android-specific expertise required	Preferred
Kotlin + XML Views	Mature and widely documented	More imperative UI maintenance	Viable for legacy or specialised cases
Flutter	Cross-platform UI and shared code	Dart ecosystem and native integration trade-offs	Not preferred for Android-first strategy
React Native	JavaScript/TypeScript ecosystem	Native bridge and platform-specific integration considerations	Alternative, not preferred
Native Java	Mature Android ecosystem	Kotlin offers more modern language ergonomics	Not preferred for new client
Android's official architecture guidance recommends a layered approach with UI and data layers, an optional domain layer, unidirectional data flow and state holders. It also recommends Jetpack Compose for new Android applications. developer.android.com+1

3.2 Proposed Android stack
Concern	Candidate	Role
Language	Kotlin	Main application language
UI	Jetpack Compose	Declarative interface
Design system	Material 3 with custom Pik components	Consistent visual language
Navigation	AndroidX Navigation / Navigation 3 evaluation	Screen and deep-link navigation
State	ViewModel + StateFlow	Lifecycle-aware UI state
Asynchronous work	Kotlin Coroutines and Flow	Concurrent operations
Dependency injection	Hilt	Dependency management
Local database	Room	Structured local persistence
Preferences	DataStore	Small settings and preference storage
Networking	Retrofit + OkHttp or Ktor Client	HTTP communication
Serialization	Kotlin Serialization	Typed API payloads
Background work	WorkManager	Deferrable background tasks
Pagination	Paging 3	Large feeds and lists
Image loading	Coil	Image loading and caching
Camera	CameraX	Capture and media workflows
Audio/video	Media3	Media playback
Push notifications	Firebase Cloud Messaging or another suitable provider	Push delivery
Performance	Macrobenchmark and Android profiling tools	App performance evaluation
These are candidates for detailed validation, not a final dependency lockfile.
3.3 Android module architecture
A feature-oriented structure is preferable to a single enormous application module.

Potential module groups:
- app — application entry point and composition.
- core:common — shared utilities.
- core:designsystem — design tokens and shared components.
- core:network — API clients and networking configuration.
- core:database — Room and local persistence.
- core:datastore — preferences.
- core:auth — authentication integration.
- core:media — media capture and playback abstractions.
- core:analytics — privacy-conscious analytics interface.
- feature:discover
- feature:connect
- feature:chat
- feature:social
- feature:explore
- feature:grow
- feature:ai
- feature:pulse
- feature:trust
- feature:profile
A feature should not directly depend on the internal implementation of another feature. Shared functionality should be exposed through carefully defined contracts.
3.4 Offline-first design
Android's official guidance recommends a local data source as the source of truth for data exposed by repositories in an offline-first application. Repositories coordinate local and network sources, including synchronisation and conflict resolution. developer.android.com+2


For Pik, this matters because mobile users may experience:
- Weak mobile data.
- Intermittent connectivity.
- Network transitions.
- Background restrictions.
- Battery optimisation.
- Delayed push delivery.
Proposed offline-capable features:
Feature	Offline behaviour
Previously viewed profiles	Cached, with freshness indicator
Draft messages	Stored locally until send can be attempted
Draft posts	Saved locally
Saved memories	Available if already downloaded
Profile editing	Local draft, synchronised when online
Chat history	Cached under device and privacy policies
Safety controls	Show clear online status; do not falsely claim a server-side block succeeded
Financial records	Display last synchronised state; never claim an unsent change is final
Offline actions that change shared server state must be treated as pending until acknowledged by the authoritative backend.
3.5 Client security boundary
The Android application must not contain:
- Database administrator credentials.
- Cloud provider secret keys.
- Private signing keys for backend operations.
- Unrestricted AI provider API keys.
- Moderation override credentials.
- Privileged access to another user's private data.
The client is an untrusted environment. Authorisation and business-critical validation must be enforced server-side.
4. Backend language and framework selection
The Product Bible identifies Java/Spring Boot and Python/FastAPI as the main initial candidates and cautions against unnecessary polyglot complexity. Pik_Prema_Ishq_Kadal_Product_Bible.docx

4.1 Java with Spring Boot
Java + Spring Boot

Enterprise-oriented application framework

Spring Boot supports standalone production-grade applications and provides production features such as health checks, metrics and externalised configuration. spring.io+1

Strengths
- Mature ecosystem for enterprise backend development.
- Strong dependency injection and application structure.
- Broad security and persistence integrations.
- Established database transaction tooling.
- Strong type system and static analysis ecosystem.
- Suitable for complex business domains.
- Mature operational and monitoring integrations.
Trade-offs
- More framework concepts and configuration to learn.
- Can consume more memory than lightweight alternatives, depending on configuration.
- Requires disciplined package and module design.
- Build and startup characteristics should be benchmarked for the selected deployment.
Pik fit: Strong for a domain-rich transactional backend involving accounts, connections, consent, financial records, moderation workflows and complex authorisation.
4.2 Python with FastAPI
Python + FastAPI

Python API framework

Particularly attractive for teams working heavily with Python, data processing and machine-learning integrations.
Strengths
- Python's strong AI/ML and data ecosystem.
- Type-annotated API development.
- Convenient integration with model-serving libraries.
- Productive for data-heavy services and experimentation.
- Suitable for asynchronous HTTP workloads when implemented correctly.
Trade-offs
- Type hints do not provide the same compile-time guarantees as Java's type system.
- CPU-intensive Python workloads require careful process and worker design.
- Developers must be disciplined about application layering.
- Async usage does not automatically make blocking operations non-blocking.
- Data and AI dependencies can complicate the main application environment.
Pik fit: Strong for dedicated AI, recommendation, ranking, data-processing and model-serving components. It is also a viable primary backend if the engineering team has substantially stronger Python expertise.
4.3 Other alternatives
Technology	Potential use	Assessment
Go	High-throughput networking services and workers	Strong specialist option
Node.js / TypeScript	API services and real-time web ecosystems	Viable
.NET / C#	Enterprise APIs and transactional systems	Viable
Rust	Performance-sensitive infrastructure	Specialised; higher learning cost
PHP / Laravel	Rapid web application development	Not preferred for Pik's current Android-first architecture
4.4 Decision framework
Criterion	Spring Boot	FastAPI
Complex transactional domain	Strong	Strong with discipline
AI/ML ecosystem integration	Good through services	Excellent
Static typing	Strong	Type hints, runtime validation
Enterprise security ecosystem	Very mature	Good
Rapid API prototyping	Good	Excellent
Data science integration	Through Python services	Native ecosystem advantage
Long-running backend application	Strong	Strong
Engineering team fit	Depends on skills	Depends on skills
4.5 Proposed backend direction
Preferred candidate: Java + Spring Boot for the main transactional backend, with Python reserved for independently justified AI/ML services.

Reasons:
1. Pik's core backend is dominated by domain rules and state transitions.
2. Accounts, consent, connections, expenses and moderation require strict transactional behaviour.
3. A single primary backend language reduces operational and maintenance complexity.
4. Python remains available where it provides a material advantage for model development and serving.
This is a recommendation, not a final decision. The team's demonstrated expertise, hiring capacity and benchmark results must be included before approval.
5. Database and data-platform selection
The Product Bible explicitly recommends a relational core initially, with specialised stores added only when justified by scale and query patterns. Pik_Prema_Ishq_Kadal_Product_Bible.docx

5.1 Primary database candidates
Database	Strengths	Limitations	Pik fit
PostgreSQL	Relational integrity, transactions, JSONB, extensions	Requires schema and query discipline	Strongest initial candidate
MySQL	Mature relational database	Different extension and query capabilities	Viable
MongoDB	Flexible document model	Relational consistency and complex joins require different modelling	Selective use
CockroachDB	Distributed SQL and multi-region capabilities	Additional operational and design complexity	Future evaluation
DynamoDB	Managed key-value/document workloads	Access-pattern-driven modelling and vendor-specific design	Specific high-scale workloads
Cassandra	High-write distributed workloads	Data modelling and operational complexity	Not justified initially
5.2 Why PostgreSQL is a strong fit
Pik contains many entities with explicit relationships:
- A user owns a profile.
- A profile contains user-controlled answers.
- A connection has multiple participants and a lifecycle.
- A conversation has messages.
- A consent record has a purpose and version.
- An expense has allocations and acceptance states.
- A report has a subject, reporter and review lifecycle.
These relationships benefit from relational constraints and transactions.

PostgreSQL can also support structured and semi-structured data, which helps where the product needs flexible metadata without abandoning relational ownership.
5.3 Proposed database domains
Domain	Candidate data
Identity	Users, account states, authentication references
Profile	Profiles, profile answers, languages
Discovery	Preferences, interest relationships
Connections	Requests, accepted connections, mutual labels
Messaging	Conversations, message metadata, delivery state
Social	Posts, interactions, visibility
Explore	Places, activities, plans
Finance	Expense records, allocations, acceptance states
Memories	Memory metadata and ownership
Trust	Reports, blocks, verification state
Consent	Purpose, scope, version, withdrawal
Recommendations	Impression metadata, model version, feedback
Private media bytes should generally live in object storage, not as large binary objects inside the transactional database.
5.4 Geospatial support
PostGIS is a strong candidate for location-based discovery and place queries when the user has explicitly enabled the relevant location functionality.

Use it for:
- Distance and geographic filtering.
- Nearby places.
- Geographic bounding areas.
- Location-aware activity discovery.
- Geographic indexing.
Location access should remain purpose-limited and user-controlled. Do not build continuous location tracking into the architecture simply because geospatial queries are available.
5.5 When to introduce another database
A second database should be considered only when a specific workload demonstrates that PostgreSQL cannot meet its requirements economically or operationally.

Examples:
- Search engine for advanced full-text and faceted search.
- Dedicated analytical warehouse for large event datasets.
- Vector index for retrieval workloads where relational or existing vector capabilities are insufficient.
- Distributed database for proven geographic or throughput constraints.
Proposed decision: PostgreSQL as the initial transactional system of record, with PostGIS where opt-in geographic functionality requires it.
6. Caching and ephemeral state
6.1 Redis
Redis

An in-memory data platform suitable for caching, short-lived state, rate limiting, queues, pub/sub and streams.
Redis documents use cases including cache-aside, rate limiting, sessions, job queues, pub/sub and streaming. Docs+1


Potential Pik applications:
- Frequently requested profile summaries.
- Discovery result caches.
- Rate-limit counters.
- Short-lived authentication/session metadata.
- Online presence.
- Typing indicators.
- Temporary notification state.
- Expiring verification challenges.
- Short-lived recommendation caches.
6.2 What Redis must not become
Redis should not replace PostgreSQL as the authoritative store for:
- Account ownership.
- Consent records.
- Financial records.
- Connection state.
- Blocking and reporting records.
- Durable message history.
- Verification decisions.
- Account deletion records.
A cache can expire, be evicted or become stale. Those behaviours are unacceptable as the sole source of truth for important user and business records.
6.3 Redis Pub/Sub versus Redis Streams
Redis Pub/Sub delivers messages to currently subscribed consumers; its documented delivery is at-most-once. A disconnected subscriber can miss a published message. Redis Streams support persistence, consumer groups and replay patterns. Docs+1

Use case	Candidate
Typing indicator	Pub/Sub
Ephemeral presence update	Pub/Sub
Cache invalidation signal	Pub/Sub
Durable background work	Streams or a dedicated queue
Replayable application events	Streams or Kafka, depending on scale
Financial transaction record	PostgreSQL transaction, not Redis Pub/Sub
6.4 Recommendation
Use Redis selectively for performance and ephemeral state. Define expiry, invalidation and failure behaviour for every cache.

Do not introduce Redis merely because the application contains real-time features.
7. Messaging, asynchronous processing and event architecture
Pik has both immediate interactions and work that can be performed asynchronously.

Examples of asynchronous work:
- Media processing.
- Push notification delivery.
- Image moderation.
- Email and SMS delivery.
- Recommendation refresh.
- Analytics ingestion.
- Search indexing.
- AI summarisation.
- Memory generation.
- Scheduled reminders.
7.1 Messaging technology comparison
Technology	Primary strength	Trade-off	Pik use
PostgreSQL outbox + worker	Simple transactional event handoff	Polling and worker design	Strong initial pattern
Redis Streams	Lightweight persisted streams	Retention and operational limits must be designed	Early asynchronous workloads
RabbitMQ	Task queues and routing	Broker operations and delivery semantics	Background job workflows
Apache Kafka	Durable, replayable event streams	Operational complexity and infrastructure cost	Future event platform
Cloud-managed queues	Reduced broker operations	Provider coupling and pricing	Strong managed alternative
7.2 Kafka
Kafka is an event-streaming platform designed to publish, store, process and distribute durable event streams. Its use cases include real-time data pipelines and event-driven applications. Apache Kafka+1


Kafka could eventually support:
- Large-scale event ingestion.
- Recommendation feature pipelines.
- Activity and engagement analytics.
- Search-index updates.
- Multiple independent event consumers.
- Reprocessing historical event streams.
- Data warehouse pipelines.
However, Kafka introduces:
- Broker and cluster management.
- Topic and partition design.
- Consumer lag monitoring.
- Schema evolution.
- Duplicate handling.
- Replay and retention policies.
- Security and access control.
- Additional infrastructure cost.
For an early product, these may be more operational work than the initial workload warrants.
7.3 Transactional outbox pattern
A critical architectural problem occurs when a database update succeeds but publishing its event fails.

Example:
1. User accepts a connection.
2. The backend updates PostgreSQL.
3. The backend attempts to publish connection.accepted.
4. The database update succeeds, but the event publication fails.
5. A notification or recommendation refresh never happens.
A transactional outbox addresses this by recording the domain change and its outgoing event in the same database transaction. A background publisher later forwards the event to the required consumers.
Illustrative connection acceptance flow
User accepts connection
Single PostgreSQL transaction

Update connection state + insert outbox event
Background publisher reads outbox
Notification worker
Analytics consumer
Recommendation worker
This pattern does not guarantee that every downstream operation happens exactly once. Consumers still need idempotency and retry handling.
7.4 Event design requirements
Every event should define:
- Unique event ID.
- Event type.
- Schema version.
- Aggregate or entity ID.
- Occurrence timestamp.
- Producer identity.
- Correlation ID.
- Minimal payload.
- Data classification.
- Retention and replay policy.
Events must not include private message bodies or unnecessary sensitive data in general analytics streams. The Product Bible explicitly identifies event versioning, authentication, idempotency and sensitive-data minimisation as requirements. Pik_Prema_Ishq_Kadal_Product_Bible.docx

7.5 Proposed initial event strategy
- PostgreSQL transactional outbox for durable domain-event handoff.
- Background workers for asynchronous jobs.
- Redis Pub/Sub only for ephemeral fan-out where message loss is acceptable.
- Evaluate managed queue services or Kafka when measured workload justifies them.
8. Media and object storage
Pik will process user-generated content, including profile images, photos, videos, voice messages and shared memories.

These files have different access, moderation, retention and delivery requirements.
8.1 Storage alternatives
Option	Advantages	Trade-offs
Amazon S3	Mature object storage ecosystem	Egress and request pricing need modelling
Google Cloud Storage	Managed storage and integration with Google Cloud	Provider-specific architecture
Cloudflare R2	S3-compatible API and no egress fees according to its documentation	Evaluate region, integrations and operational fit
Supabase Storage	Integrated with Supabase and PostgreSQL-oriented workflows	Platform coupling and workload limits
Self-hosted MinIO	Control and S3-compatible interface	Storage operations, redundancy and upgrades become your responsibility
Cloudflare documents R2 as S3-compatible object storage with no egress fees, and provides storage classes for frequently and infrequently accessed objects. This is a pricing advantage to evaluate, not proof that R2 is automatically the cheapest overall option. Cloudflare R2 docs+1

8.2 Proposed media pipeline
Android client

Capture or select media
Backend authorises upload

Ownership, limits, purpose and upload permission
Private object storage

Original media, metadata and checksum
Processing and moderation

Validation, scanning, transformations and policy checks
Controlled media delivery

Authorised access, signed URLs and CDN where appropriate
8.3 Media security requirements
- Validate file type and actual content.
- Enforce size and duration limits.
- Scan uploads for malicious content where applicable.
- Strip or govern EXIF metadata, especially location information.
- Apply moderation policies.
- Use private buckets by default.
- Generate short-lived access URLs where appropriate.
- Separate original files from processed derivatives.
- Apply retention and deletion policies.
- Propagate deletion to derivatives and caches.
- Prevent public enumeration of media object identifiers.
8.4 Recommendation
Use managed S3-compatible object storage and a CDN strategy selected after regional latency, privacy, pricing and vendor evaluation.

Do not store all media in PostgreSQL. Store media metadata and ownership references in PostgreSQL, with the media itself in object storage.
9. Search, recommendations and AI infrastructure
Pik's discovery and intelligence features create specialised workloads, but they should not force the entire backend into a complex distributed architecture.
9.1 Search technology
Technology	Strength	Initial assessment
PostgreSQL full-text search	Integrated with transactional data	Start here where adequate
OpenSearch	Search, filtering and ranking workloads	Add when query complexity or volume requires it
Elasticsearch	Mature search ecosystem	Alternative, evaluate operational and licensing details
Dedicated vector database	Embedding similarity workloads	Only after retrieval requirements are proven
PostgreSQL vector extension	Combines relational filters and vector similarity	Candidate for early retrieval experiments
Search requirements include:
- Language-aware search.
- Mixed-language text.
- Interest taxonomy.
- Profile visibility rules.
- Safety and eligibility filters.
- Geographic constraints where consented.
- Relevance ranking.
- Search-result freshness.
- Abuse and scraping protection.
9.2 Recommendation architecture
Recommendations should be separated from the transactional source of truth.

A possible pipeline:
1. Collect permitted interaction and preference events.
2. Apply consent and purpose filters.
3. Build eligible features.
4. Generate candidate recommendations.
5. Apply eligibility, privacy and safety constraints.
6. Rank candidates.
7. Explain relevant recommendation reasons.
8. Record recommendation impressions and feedback.
9. Evaluate quality and unintended outcomes.
The Product Bible already calls for explainability, diversity, user controls, model versioning, evaluation and rollback. It also rejects hidden sensitive inference and deterministic relationship prediction. Pik_Prema_Ishq_Kadal_Product_Bible.docx

9.3 AI service separation
A dedicated AI service can eventually handle:
- Model inference.
- Embeddings.
- Retrieval.
- Translation.
- Summarisation.
- User-initiated writing assistance.
- Recommendation feature generation.
It should not gain unrestricted access to private conversations, profiles or financial information.

The backend must enforce access scopes and consent before any context is sent to an AI provider.
9.4 Recommendation
- Start with PostgreSQL-backed search and interpretable recommendation rules.
- Introduce OpenSearch when measured search requirements justify it.
- Introduce vector retrieval when a validated use case requires semantic similarity.
- Keep model-serving interfaces versioned and independently testable.
- Do not select a vector database solely because Pik includes AI.
10. Hosting and cloud deployment selection
A cloud provider should be selected based on operational capability, regional availability, compliance requirements, total cost and engineering experience—not brand preference.
10.1 Cloud provider alternatives
Provider	Strengths	Considerations
AWS	Broad service ecosystem, mature managed infrastructure	Many services and configuration choices
Google Cloud	Strong managed container, analytics and AI ecosystem	Product fit and regional pricing must be evaluated
Microsoft Azure	Enterprise integration and broad infrastructure	Ecosystem and operational familiarity
Cloudflare	Edge networking, CDN, R2 and serverless edge capabilities	Not a complete replacement for all backend infrastructure
Supabase	Integrated PostgreSQL-oriented backend platform	Evaluate platform limits and service coupling
Self-hosted infrastructure	Control and portability	Highest operational responsibility
10.2 Managed containers versus Kubernetes
Option	Benefits	Costs and risks
Managed container runtime	Simple deployment and autoscaling	Runtime constraints and provider dependence
Managed container orchestration	More deployment control and service management	More configuration and operational responsibilities
Kubernetes	Flexible orchestration and ecosystem	Cluster operations, security, upgrades and networking complexity
Virtual machines	Direct infrastructure control	Manual capacity and operational management
Serverless functions	Event-driven execution and low idle cost	Execution limits and distributed workflow design
Google Cloud Run, for example, supports request-driven autoscaling and can scale to zero when idle, with configurable minimum and maximum instance counts. AWS ECS with Fargate offers managed container execution and autoscaling. docs.cloud.google.com+1

10.3 Proposed deployment evolution
Initial launch
Proposed
- One primary backend deployment.
- Separate background worker process.
- Managed PostgreSQL.
- Managed object storage.
- Managed Redis if required.
- Managed push notification provider.
- Container-based deployment.
Growth
- Independently scale API and workers.
- Add read replicas where justified.
- Add a dedicated search system if needed.
- Add durable event infrastructure.
- Add more sophisticated media processing.
Large-scale evolution
- Extract services with clear ownership.
- Evaluate multi-region deployment.
- Introduce advanced event-streaming infrastructure.
- Add dedicated analytics and ML infrastructure.
- Introduce orchestration complexity only where justified.
10.4 Kubernetes decision
Kubernetes should not be a launch requirement.

It becomes relevant when Pik has enough services, deployment frequency, scaling requirements and platform engineering capacity to justify it.

Starting with Kubernetes does not automatically make a system more scalable, secure or reliable.
11. API architecture and client communication
Pik's Android application should communicate with the backend through stable, versioned interfaces.
11.1 REST versus GraphQL versus gRPC
Technology	Advantages	Disadvantages	Pik assessment
REST	Familiar, easy to document, broad tooling	Multiple requests can be needed for complex screens	Preferred initial API
GraphQL	Flexible client-selected data retrieval	More complex caching, authorisation and query governance	Consider selectively
gRPC	Efficient service-to-service communication and strong contracts	Less convenient as the primary Android-facing API	Future internal use
WebSocket	Bidirectional, persistent real-time communication	Connection lifecycle and scaling complexity	Chat and live updates
Server-Sent Events	Server-to-client streaming	One-way communication	Selective live feeds
11.2 Proposed API structure
Use a versioned REST API, with domain-oriented resource groups.

Illustrative endpoints:
Domain	Example
Accounts	/v1/accounts, /v1/sessions
Profiles	/v1/me/profile
Questions	/v1/questionnaire/next
Discovery	/v1/discovery/people
Connections	/v1/connections
Social	/v1/content, /v1/feed
Chat	/v1/conversations, /v1/messages
Explore	/v1/activities, /v1/experience-plans
Expenses	/v1/expenses
Memories	/v1/memories
Safety	/v1/reports, /v1/blocks
Privacy	/v1/privacy/consents, /v1/data-export
These examples align with the Product Bible's conceptual API domains. They are not a final API contract. Pik_Prema_Ishq_Kadal_Product_Bible.docx

11.3 API contract requirements
Every endpoint should define:
- HTTP method and resource.
- Authentication requirement.
- Object-level authorisation.
- Request schema.
- Response schema.
- Validation rules.
- Error codes.
- Rate limits.
- Pagination.
- Idempotency behaviour.
- Audit requirements.
- Data classification.
- Version compatibility.
- Deprecation policy.
11.4 Real-time communication
Chat and live interaction may require WebSocket connections.

However, the persistent message record should be stored in the authoritative backend database. WebSocket delivery is a communication mechanism, not the permanent source of truth.

A robust message lifecycle should distinguish:
1. Message accepted by the backend.
2. Message durably stored.
3. Message queued for delivery.
4. Message delivered to a recipient device.
5. Message read, if read receipts are enabled.
6. Message deleted or otherwise changed, subject to policy.
The client must not display a durable delivery confirmation merely because it successfully wrote bytes to a socket.
11.5 API security
The OWASP API Security Top 10 highlights risks including broken object-level authorisation, broken authentication, unrestricted resource consumption, broken function-level authorisation and unsafe consumption of APIs. OWASP Foundation+1


For Pik, object-level authorisation is particularly important:
- A user must not access another user's private profile fields by changing an ID.
- A conversation participant must not access an unrelated conversation.
- An expense participant must not alter another person's accepted allocation.
- A user must not read a private memory without permission.
- A block must affect relevant interactions consistently across applicable surfaces.
Proposed decision: REST for the initial client API, WebSockets for appropriate real-time interactions, and versioned asynchronous event contracts for internal workflows.
12. Security, privacy and data governance architecture
Security must be embedded in every layer.
12.1 Trust boundaries
Pik should explicitly distinguish:
1. Android client — untrusted.
2. Public API gateway — exposed to the internet.
3. Application backend — trusted business logic.
4. Database and object storage — protected data infrastructure.
5. Background workers — privileged processing components.
6. Third-party services — external trust boundaries.
7. Internal operations and moderation tools — restricted privileged access.
12.2 Security architecture requirements
Area	Required control
Authentication	Secure identity and session lifecycle
Authorisation	Server-side object and function permissions
Transport	TLS for network communications
Storage	Encryption at rest and key management
Secrets	Managed secrets, rotation and access control
API protection	Validation, rate limiting and abuse protection
Data access	Least privilege
Audit	Records for sensitive actions
Media	Private access and controlled delivery
Backups	Encryption and restoration testing
Admin access	Strong authentication and role separation
Third-party APIs	Restricted credentials and outbound controls
12.3 Privacy architecture
The Product Bible's privacy principles should become technical controls:
- Keep consent records with purpose and version.
- Separate private message content from general recommendation data.
- Maintain explicit retention and deletion rules.
- Restrict access to sensitive information.
- Avoid collecting information without a defined product purpose.
- Propagate deletion to relevant downstream systems.
- Record high-impact moderation and financial changes.
12.4 Sensitive-data boundaries
The architecture should treat these as distinct data classes:
Data category	Example	Architectural handling
Account identity	Account ID, authentication reference	Restricted identity domain
Public profile	Display name and visible interests	Visibility-controlled access
Private profile	Hidden answers and preferences	Explicit permission checks
Private communication	Message content and attachments	Conversation-scoped access
Financial	Expense allocations and gift records	Restricted transactional domain
Safety	Reports, blocks and review evidence	Highly restricted access
Consent	Purpose, scope and withdrawal	Auditable consent records
Derived AI data	Embeddings and model features	Purpose-limited, governed access
A user's explicit permission to use information for one feature must not be assumed to grant permission for every other feature.
12.5 Security decision
Security architecture must be reviewed against OWASP API guidance, Android platform security guidance, privacy requirements and relevant legal obligations before launch.

The exact legal controls, applicable Indian requirements and cross-border data-processing arrangements require separate specialist review in the later legal and privacy planning work.
13. Observability and operational architecture
Pik needs to know not just whether a server is running, but whether users can complete important product journeys.
13.1 The three observability signals
Metrics

What is happening?
Logs

What happened?
Traces

Where did it happen?
OpenTelemetry is a vendor-neutral observability framework for generating, collecting and exporting traces, metrics and logs. Its context propagation enables signals from different components to be correlated across process boundaries. OpenTelemetry+1

13.2 Proposed technology
Area	Candidate
Instrumentation	OpenTelemetry
Metrics	Prometheus-compatible ecosystem or managed cloud metrics
Dashboards	Grafana or managed equivalent
Distributed traces	OpenTelemetry-compatible trace backend
Logs	Structured JSON logs and centralised log management
Error monitoring	Sentry or cloud-native error reporting
Mobile performance	Android performance and crash monitoring
Alerting	Managed alerting and incident notification
Tool selection should consider data residency, retention, cost, operational support and integration with the chosen cloud.
13.3 Important operational metrics
Android client
- Crash-free sessions.
- Application start time.
- Screen-render latency.
- Network failure rate.
- API timeout rate.
- Battery and data consumption.
- Media upload success.
- Offline synchronisation failures.
Backend
- API request rate.
- Error rate.
- Latency percentiles.
- Database query latency.
- Connection pool saturation.
- Worker queue backlog.
- Failed job count.
- Retry count.
- Cache hit and miss rates.
Product workflows
- Connection request processing.
- Message persistence and delivery.
- Report submission and acknowledgement.
- Block enforcement.
- Consent update propagation.
- Media moderation completion.
- Account deletion progress.
13.4 Privacy-safe telemetry
Do not log:
- Passwords or authentication tokens.
- Private message bodies.
- Sensitive profile answers.
- Unnecessary precise location.
- Financial credentials.
- Unredacted identity verification evidence.
Telemetry should use appropriate pseudonymous identifiers, data minimisation and controlled retention.
13.5 Service-level objectives
Define service-level objectives (SLOs) after the workload and launch requirements are known.

Potential SLO categories:
- API availability.
- API latency.
- Message persistence latency.
- Media upload completion.
- Push-notification processing.
- Safety report acknowledgement.
- Data restoration capability.
Do not invent availability guarantees before cloud architecture, service dependencies and operational capacity have been validated.
14. Architecture blueprint — proposed target state
The following is a logical architecture, not an implementation diagram or an approved technology lock.
Pik — proposed logical architecture
Android client

Kotlin · Compose · local database · API client · push
HTTPS / WebSocket
API edge and security layer

TLS · authentication · rate limits · request validation
Primary backend — modular application
Identity & profiles
Discovery & connections
Chat & social
Explore & experiences
Money & memories
Trust & moderation
AI orchestration
Consent & privacy
PostgreSQL

System of record
Redis

Cache and ephemeral state
Object storage

Media and derivatives
Outbox and workers

Async processing
External and specialist capabilities
Push provider
Maps and places
AI / model services
Verification provider
CDN and media delivery
Observability platform
All integrations must be mediated through explicit interfaces and security policies.
14.1 Architectural boundaries
Boundary	Responsibility
Client	Presentation, local state, cached data and user interaction
API edge	Request admission, authentication integration and rate limiting
Backend modules	Business rules, validation and domain state
PostgreSQL	Durable transactional records
Redis	Performance and short-lived state
Object storage	Binary media
Workers	Deferred and retryable processing
External providers	Specialised services through controlled integrations
Observability	System health, behaviour and incident diagnosis
14.2 Data ownership principle
Every important entity should have one authoritative owner.

For example:
- Account identity is owned by the identity domain.
- Connection lifecycle is owned by the connection domain.
- Message persistence is owned by messaging.
- Expense acceptance is owned by the financial domain.
- Consent state is owned by privacy/consent.
- Report lifecycle is owned by trust and moderation.
Other modules should consume authorised data through defined interfaces rather than modifying another domain's tables directly.
15. Reliability, resilience and disaster recovery foundations
Pik must be designed to fail safely.
15.1 Failure scenarios
Failure	Required behaviour
PostgreSQL unavailable	Reject or defer writes; never falsely confirm success
Redis unavailable	Fall back where feasible; preserve authoritative data
Push provider unavailable	Queue and retry notifications
AI provider unavailable	Disable AI-dependent action gracefully
Media processing fails	Preserve upload state and explain retry
WebSocket disconnects	Reconnect and reconcile message state
Background worker stops	Resume pending jobs safely
Search service unavailable	Use a safe fallback where possible
External verification fails	Show pending/unavailable, not verified
Region outage	Follow documented recovery plan
15.2 Core resilience patterns
- Timeouts on network calls.
- Bounded retries with exponential backoff and jitter.
- Idempotency keys for retryable writes.
- Circuit breakers where appropriate.
- Bulkheads for independent workloads.
- Database backups and restoration tests.
- Durable job state.
- Graceful degradation.
- Dead-letter handling for repeatedly failing jobs.
- Operational runbooks.
15.3 Recovery objectives
Define two distinct recovery measures:
- RTO (Recovery Time Objective): the maximum acceptable time to restore a service.
- RPO (Recovery Point Objective): the maximum acceptable data-loss window.
The exact RTO and RPO values should be set through business-impact analysis and cost review. They cannot responsibly be chosen merely to make the architecture appear enterprise-grade.

Google Cloud's reliability guidance illustrates that the infrastructure components and redundancy configuration directly influence the availability achievable by a complete workload. docs.cloud.google.com+1

16. Technology decision matrix
The following matrix evaluates initial candidates for Pik. Ratings are qualitative and provisional, not measured benchmark results.

Scale: Strong / Good / Conditional / Weak for the proposed initial product context.
Technology	Reliability	Maintainability	Scale path	Initial cost/effort
Kotlin + Compose	Strong	Strong	Strong	Good
Java + Spring Boot	Strong	Strong	Strong	Good
Python + FastAPI	Good	Good	Strong with workload design	Good
PostgreSQL	Strong	Strong	Strong with managed operations	Strong
Redis	Good	Good	Strong	Good
Kafka	Strong when operated well	Conditional	Strong	Weak initially
Object storage	Strong when configured well	Strong	Strong	Strong
REST API	Strong	Strong	Strong	Strong
WebSockets	Conditional on lifecycle design	Good	Strong with infrastructure	Good
Modular monolith	Strong initial fit	Strong with discipline	Strong evolution path	Strong
Microservices	Conditional on operational maturity	Conditional	Strong	Weak initially
Kubernetes	Strong with mature operations	Complex	Strong	Weak initially
Managed containers	Strong candidate	Strong	Good	Strong
OpenTelemetry	Strong ecosystem fit	Good	Strong	Good
16.1 Weighted evaluation model
Use a formal weighted model before final technology approval.

Proposed weights:
Criterion	Weight
Security and privacy	20%
Reliability	15%
Maintainability	15%
Performance	12%
Developer productivity	12%
Total cost of ownership	10%
Scalability and evolution	10%
Ecosystem maturity	6%
Total	100%
For each candidate, use a documented 1–5 score with evidence. Do not assign final scores until engineering benchmarks, pricing estimates and team capability assessments exist.
17. Cost and engineering-effort strategy
The lowest cloud invoice does not necessarily produce the lowest total cost of ownership.

Pik must consider:
- Compute.
- Database capacity and backups.
- Network egress.
- Media storage and delivery.
- Cache infrastructure.
- Queue and event infrastructure.
- Logs and trace retention.
- AI provider usage.
- Third-party verification and notification fees.
- Engineering time.
- On-call and incident-response burden.
- Migration and vendor lock-in.
17.1 Cost-risk comparison
Architecture choice	Early cost impact	Long-term consideration
Modular monolith	Lower operational overhead	Requires internal modularity
Many microservices	Higher operational overhead	Independent scaling and ownership
PostgreSQL-first	Lower system complexity	Requires tuning as workload grows
Kafka from day one	Higher infrastructure and operations	Powerful event replay and pipelines
Managed containers	Reduced infrastructure management	Provider cost and runtime constraints
Kubernetes from day one	Higher platform effort	Greater orchestration flexibility
Object storage + CDN	Efficient media separation	Delivery and transformation costs
Dedicated search cluster	Additional cost	Better specialised search capabilities
17.2 Cost governance
Before approving a hosting design, create:
1. Expected active users and traffic assumptions.
2. Read/write workload estimates.
3. Media storage and delivery estimates.
4. AI usage assumptions.
5. Database growth assumptions.
6. Third-party cost assumptions.
7. Backup and retention costs.
8. Monitoring and logging costs.
9. Low, expected and high usage scenarios.
10. A monthly cost model with explicit uncertainty.
Do not publish a single monthly infrastructure estimate without these inputs.
18. Proposed technology selection
The following is the recommended candidate configuration for Pik's initial architecture.
Proposed initial technology baseline
Recommended for evaluation
Layer	Proposed candidate
Android	Kotlin
UI	Jetpack Compose
Client architecture	Layered architecture, UDF, ViewModel
Local database	Room
Client state	StateFlow and Coroutines
Networking	Retrofit + OkHttp
Backend	Java + Spring Boot
Backend architecture	Modular monolith
API	Versioned REST
Real-time	WebSockets for suitable workflows
Transactional database	PostgreSQL
Geospatial	PostGIS when required
Cache	Redis, selectively
Media	S3-compatible object storage
Background processing	Outbox + workers
Push	Managed push provider
Search	PostgreSQL initially
Advanced search	OpenSearch, if justified
AI services	Python services when justified
Event streaming	Kafka at a later scale threshold
Deployment	Managed containers
Observability	OpenTelemetry
This baseline deliberately avoids introducing every possible technology at the beginning.
18.1 Why this configuration is coherent
1. Kotlin and Jetpack Compose align with Android-first development.
2. A modular monolith gives Pik domain separation without premature distributed-system complexity.
3. Spring Boot provides a mature environment for transactional business logic.
4. PostgreSQL supports the relational nature of Pik's core records.
5. Redis adds performance and ephemeral-state capabilities without becoming the source of truth.
6. Object storage separates large media from transactional data.
7. An outbox and worker pattern provides reliable asynchronous processing.
8. Python can be introduced for AI workloads without making the main backend polyglot.
9. Kafka and Kubernetes remain options for future evidence-based decisions.
10. OpenTelemetry creates a vendor-neutral foundation for observability.
19. Architecture evolution roadmap
Technology selection should distinguish the initial product from future growth.
Phase	Architecture focus	Conditions to progress
Foundation	Modular backend, PostgreSQL, Android client	Core domain and API contracts established
Initial launch	Managed containers, media storage, Redis where needed	Security and reliability checks passed
Early growth	Separate worker scaling, query optimisation, search improvements	Observed bottlenecks and operational evidence
Expansion	Dedicated event streaming, specialist AI/search services	Throughput and team ownership justify separation
Large-scale operation	Selective microservices, advanced orchestration, regional resilience	Measured scale, availability and deployment needs
19.1 Extraction criteria for future services
A module should be considered for extraction only when one or more of these conditions are demonstrated:
- It requires a different scaling profile.
- It needs independent deployment cadence.
- It has a distinct reliability or security boundary.
- It has a different technology requirement.
- It has a clear owning team.
- Its operational benefit exceeds distributed-system overhead.
Potential future extraction candidates:
Candidate	Reason to consider separation
Media processing	CPU-intensive asynchronous workload
AI inference	Independent model lifecycle and resource requirements
Search and recommendations	Distinct indexing and ranking workloads
Messaging	Real-time connections and delivery lifecycle
Notifications	Independent retry and provider integration
Trust processing	Sensitive workflows and restricted access
A service extraction must include data ownership, API contracts, failure handling, observability and migration strategy.
20. Contradictions, dependencies and open decisions
20.1 Architecture contradictions to resolve
Area	Potential conflict	Required resolution
Android-only versus future clients	Native-only assumptions may enter backend contracts	Keep backend APIs client-independent
Modular monolith versus microservices	Desire for future scale may encourage premature service splitting	Establish boundaries without immediate extraction
Real-time versus durable messaging	WebSocket delivery may be mistaken for message persistence	Separate delivery from durable message state
AI access versus privacy	Recommendation systems may request more context than permitted	Enforce purpose-bound data access
Offline editing versus server authority	Client changes may conflict with shared state	Define reconciliation and pending states
Search versus privacy	Search indexing can expose hidden fields	Apply visibility and deletion policies
Cache versus source of truth	Cached records can become stale	Define authoritative ownership and invalidation
Shared data versus domain ownership	Modules may directly modify each other's records	Use module contracts
20.2 Critical dependencies
- Final feature and requirement registry.
- Approved data classification.
- Consent and privacy requirements.
- Account and identity lifecycle.
- Messaging and media requirements.
- Safety and moderation workflow definitions.
- AI/ML data and model governance.
- API and event contract specifications.
- Legal and jurisdictional review.
- Engineering team capability assessment.
- Cloud region and hosting evaluation.
- Expected launch traffic and cost assumptions.
20.3 Unresolved research register
Research topic	Unanswered question	Why it matters	Next action
Backend language	Is the engineering team stronger in Java or Python?	Maintainability and delivery speed	Skills and hiring assessment
Cloud provider	Which provider best fits Indian users, services and cost?	Hosting and compliance	Regional architecture and price comparison
Managed PostgreSQL	Which service meets backup, recovery and security requirements?	Data reliability	Provider evaluation
Object storage	Which provider offers best total media-delivery cost?	Media-heavy workloads	Model storage and egress
Real-time chat	What message volume and connection concurrency are expected?	WebSocket architecture	Load assumptions and prototype
Search	What languages, filters and ranking complexity are required?	Discovery experience	Search benchmark
AI services	Which tasks require inference and which can use deterministic rules?	Cost and privacy	AI workload inventory
Event platform	At what event volume does Kafka become justified?	Operational cost	Workload modelling
Availability	What SLOs are necessary for launch?	Infrastructure design	Business-impact analysis
Disaster recovery	What RTO and RPO are acceptable?	Backup and recovery cost	Recovery requirements
Data residency	What legal and contractual requirements apply?	Provider and region selection	Specialist legal review
Security	What assurance and audit requirements are needed?	Architecture controls	Threat modelling and security review
Multi-region	Is regional failover required at initial launch?	Cost and complexity	Availability and risk assessment
20.4 Important limitation
This report does not contain production load tests, cloud quotations, security penetration-test results, final database sizing, or a completed threat model.

Consequently, it cannot establish final technology performance, exact hosting costs or production readiness.
21. Proposed architectural decisions
ID	Proposed decision	Status
P41-D01	Android-first native Kotlin application	Proposed
P41-D02	Jetpack Compose as the primary UI framework	Proposed
P41-D03	Layered Android architecture with unidirectional data flow	Proposed
P41-D04	Offline-first local persistence where appropriate	Proposed
P41-D05	Modular monolith for initial backend	Proposed
P41-D06	Java + Spring Boot as primary backend candidate	Proposed
P41-D07	Python for separately justified AI/ML workloads	Proposed
P41-D08	PostgreSQL as transactional system of record	Proposed
P41-D09	PostGIS for opt-in location-based functionality	Proposed
P41-D10	Redis for cache and ephemeral state	Proposed
P41-D11	Object storage for user-generated media	Proposed
P41-D12	REST as initial Android-facing API	Proposed
P41-D13	WebSockets for suitable real-time interactions	Proposed
P41-D14	Transactional outbox for durable asynchronous event handoff	Proposed
P41-D15	Managed queues or Kafka after workload justification	Proposed
P41-D16	PostgreSQL-first search strategy	Proposed
P41-D17	Advanced search and vector retrieval only when justified	Proposed
P41-D18	Managed container deployment for initial backend	Proposed
P41-D19	No mandatory Kubernetes adoption at launch	Proposed
P41-D20	OpenTelemetry as the observability foundation	Proposed
P41-D21	Security and privacy enforced across all architectural layers	Proposed
P41-D22	Explicit domain ownership and module contracts	Proposed
P41-D23	No production-scale claims without benchmarks	Proposed
P41-D24	Cloud and provider selection requires cost and regional review	Proposed
22. Prompt 41 acceptance criteria
ID	Acceptance requirement	Status
P41-01	Architectural styles compared	Covered
P41-02	Initial backend architecture evaluated	Covered
P41-03	Microservices trade-offs documented	Covered
P41-04	Android frameworks compared	Covered
P41-05	Backend languages and frameworks compared	Covered
P41-06	Database alternatives evaluated	Covered
P41-07	Cache and ephemeral-state architecture evaluated	Covered
P41-08	Messaging and event alternatives evaluated	Covered
P41-09	Media storage evaluated	Covered
P41-10	Search and AI infrastructure considered	Covered
P41-11	Hosting alternatives compared	Covered
P41-12	Deployment strategies compared	Covered
P41-13	Observability strategy defined	Covered
P41-14	Security and privacy boundaries defined	Covered
P41-15	Reliability and recovery foundations documented	Covered
P41-16	Proposed logical architecture produced	Covered
P41-17	Cost and operational trade-offs assessed	Covered
P41-18	Initial and future architecture distinguished	Covered
P41-19	Proposed decision register produced	Covered
P41-20	Research gaps documented	Covered
Completion assessment
Prompt 41
Complete technical architecture and technology selection
Research report produced
Outstanding before technical architecture approval:
- Engineering-team skills and hiring assessment.
- Cloud-provider and region comparison.
- Detailed cost model.
- Architecture threat model.
- Database workload and capacity estimates.
- API and event contract design.
- Prototype and load testing.
- Formal review and approval of proposed decisions.
Development status: No application implementation is authorised by this report.
23. Research source register
The principal external sources used in this report are listed below.

Android and application architecture
- Android Developers — Guide to App Architecture
- Android Developers — Architecture Recommendations
- Android Developers — Data Layer
- Android Developers — Offline-first Architecture
Backend and data infrastructure
- Spring Boot — Official Project
- Supabase — Architecture
- Redis — Use Cases
- Redis — Pub/Sub
- Apache Kafka — Introduction
Cloud and storage
- AWS — Well-Architected Framework
- Google Cloud — Well-Architected Framework
- Google Cloud Run — Instance Autoscaling
- AWS ECS — Fargate and Autoscaling
- Cloudflare R2 — Architecture
Observability and security
- OpenTelemetry — Documentation
- OpenTelemetry — Context Propagation
- OWASP — API Security Project
- OWASP — API Security Top 10, 2023
Primary Pik project references
- Pik_Pre_Development_Planning.md — original Prompt 41 and the 80-prompt execution rules.
- Pik_Prema_Ishq_Kadal_Product_Bible.docx — product domains, entity model, AI/ML boundaries, API/event examples and suggested initial technology direction.
24. Stage 5 progress and next prompt
The original planning document identifies Prompts 41–50 as the System Architecture stage. Prompt 41 is now covered by this report.
Next in sequence
