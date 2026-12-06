Prompt 49 — Events, analytics, search and data infrastructure
Stage 5 — System Architecture
 Research report


Original objective:
Design event schemas, event collection, streaming, queues, analytical storage, search, indexing, recommendation feedback, data warehouses and reporting. Examine Kafka, Spark, ClickHouse, OpenSearch and other suitable technologies. Define data contracts, schema evolution, event retention, observability, analytics separation and data lineage. Pik_Pre_Development_Planning.md


1. Data infrastructure objectives
Pik requires several distinct data workloads:
1. Transactional application operations.
2. Real-time event delivery.
3. Search and discovery indexing.
4. Product analytics.
5. Recommendation feedback.
6. Operational observability.
7. Business reporting.
8. AI evaluation and governance.
These workloads should not all query the primary transactional database directly.
2. Event architecture
Use domain events for meaningful business changes, not every low-level UI interaction.

Potential events:
- user.registered
- profile.updated
- connection.requested
- connection.accepted
- message.accepted
- message.delivered
- post.published
- media.processing.completed
- report.submitted
- goal.updated
- notification.delivered
- subscription.changed
Event names, schemas and ownership should be centrally governed.
3. Event schema
Every event should contain:
Field	Purpose
Event ID	Deduplication
Event type	Business meaning
Schema version	Compatibility
Event timestamp	Event creation time
Producer	Originating domain
Aggregate ID	Relevant business entity
Actor reference	Initiating account where permitted
Correlation ID	Cross-service trace
Causation ID	Previous event/command
Data classification	Privacy handling
Payload	Minimal event data
Do not put full message bodies, private profile answers or raw media in general analytics events.
4. Event delivery architecture
Transactional backend domain
Transactional outbox
Event broker

Kafka or an appropriate managed equivalent
Search indexer
Analytics pipeline
Recommendation feedback
Notification workers
Operational consumers
AI evaluation
5. Kafka, Spark, ClickHouse and OpenSearch
Technology	Proposed role	Key consideration
Apache Kafka	Durable event streaming	Partitioning, consumer groups, retention
Apache Spark	Batch and streaming processing	Processing latency and operational overhead
ClickHouse	Analytical queries and reporting	Data modelling and ingestion strategy
OpenSearch	Text search and filtering	Index lifecycle and access filtering
PostgreSQL	Transactional source of truth	Do not overload with analytics
Redis	Cache and transient coordination	No replacement for durable events
Kafka documents at-most-once, at-least-once and exactly-once processing semantics, and emphasises that guarantees depend on both publishing and consumption behaviour. Apache Kafka


Spark Structured Streaming supports fault-tolerant streaming and checkpointing, but end-to-end guarantees depend on the source and sink semantics. Spark 4.3.0 Documentation+1

Recommendation
Do not deploy Kafka, Spark, ClickHouse and OpenSearch simultaneously just because they are available.

Introduce each when its workload is justified:
- Start with transactional events and modest asynchronous workers.
- Add a broker when independent event consumers and throughput justify it.
- Add a dedicated analytical store when query load and data volume require it.
- Add search infrastructure when product search outgrows the relational search model.
- Add Spark when transformations, batch processing or streaming workloads justify a distributed compute engine.
6. Search architecture
Search should support:
- People discovery.
- Posts and stories.
- Interests and topics.
- Places and activities.
- Communities.
- Help and product documentation.
Search must enforce the same visibility and access rules as the source domain.

Indexing should be asynchronous and eventually consistent. A removed or restricted record must be removed from search results promptly according to a defined service objective.
7. Analytics separation
Separate:

Operational data: Used to execute Pik's product.

Product analytics: Used to understand feature usage and outcomes.

Business analytics: Used for revenue, subscriptions and growth reporting.

Security analytics: Used to detect suspicious activity and investigate incidents.

AI evaluation data: Used to assess quality, safety and model performance.

Each purpose needs separate access controls, retention and data minimisation.
8. Data contracts and schema evolution
Every event and data pipeline should have:
- Schema owner.
- Schema version.
- Compatibility policy.
- Required/optional field definitions.
- Data classification.
- Consumer list.
- Retention.
- Deletion propagation behaviour.
- Validation tests.
A producer should not silently remove or redefine fields consumed by downstream services.
9. Data lineage
Pik should be able to trace:
- Which domain created a record.
- Which event carried the change.
- Which consumer processed it.
- Which index or analytical table was updated.
- Which model used the derived feature.
- Which retention rule applies.
Lineage becomes particularly important when users request access, correction or deletion.
10. Analytics governance
Do not measure every possible interaction simply because it is technically available.

For each event, define:
- Business purpose.
- Why it is necessary.
- Data fields.
- User visibility/consent requirements.
- Access group.
- Retention.
- Deletion behaviour.
- Whether it can be linked to an individual.
- Whether it is suitable for AI training or evaluation.
Proposed Prompt 49 decisions
- Use governed domain events.
- Use an outbox pattern for reliable event publication.
- Maintain schema versioning and contracts.
- Separate analytics from transactional workloads.
- Treat Kafka, Spark, ClickHouse and OpenSearch as workload-dependent choices.
- Enforce access rules in search and derived indexes.
- Maintain data lineage and retention controls.
Outstanding: Event catalogue, topic design, retention periods, schema registry, analytical data model, warehouse selection and workload estimates.
