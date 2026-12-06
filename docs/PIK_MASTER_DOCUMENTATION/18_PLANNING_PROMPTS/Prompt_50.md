Prompt 50 — Scalability, resilience, deployment and disaster recovery
Stage 5 — System Architecture
 Research report


Original objective:
Establish capacity planning, performance targets, load models, caching, horizontal scaling, database partitioning, replication, backups, failover, disaster recovery, deployment pipelines, rollback, observability and incident response. Define availability, latency, throughput, recovery objectives, cost modelling and architecture evolution criteria. Pik_Pre_Development_Planning.md


1. Scalability strategy
Pik should be designed for measured growth, not hypothetical internet-scale traffic from its first release.

The architecture should support three stages:
Stage	Architecture priority
Initial launch	Simplicity, observability, reliable backups
Growth	Horizontal scaling, cache optimisation, read scaling
Mature platform	Workload isolation, service extraction, regional resilience
The system should be able to scale individual workloads without prematurely creating an unnecessarily complex distributed platform.
2. Capacity planning
Capacity planning must start with user and workload assumptions.

Define:
- Registered users.
- Daily active users.
- Peak concurrent users.
- Requests per active user.
- Messages per active user.
- Media uploads per day.
- Average and peak upload sizes.
- Feed reads and writes.
- Search requests.
- AI interactions.
- Notification volume.
- Data retention period.
- Geographic distribution.
2.1 Workload classes
Workload	Main pressure
API requests	CPU, network and database connections
Chat	Persistent connections, message writes and fan-out
Feed	Read volume, ranking and pagination
Media	Storage, bandwidth and transcoding
AI	Inference latency and variable cost
Search	Index size and query complexity
Analytics	Event throughput and compute
Notifications	Queue backlog and provider limits
Do not estimate capacity from total registered users alone. Concurrent usage and workload mix are more important for infrastructure sizing.
3. Performance objectives
Pik should define service-level indicators (SLIs), service-level objectives (SLOs) and error budgets.

Candidate SLIs:
- API availability.
- API latency.
- Message acceptance latency.
- Message delivery latency.
- Feed response latency.
- Search latency.
- Media upload success.
- Notification processing delay.
- AI response latency.
- Database availability.
Google's SRE guidance describes error budgets as a way to balance reliability and release velocity against an agreed SLO. sre.google

Proposed starting objectives for validation
These are engineering hypotheses, not proven product requirements.
Service	Candidate objective
Core API availability	99.9% monthly
Core API latency	p95 below 500 ms for selected lightweight operations
Message acceptance	p95 below 1 second under normal conditions
Feed initial response	p95 below 1.5 seconds under normal conditions
Search	p95 below 1 second for common queries
Critical account actions	Strong consistency and clear failure state
Media upload	Success rate and completion time measured by file-size class
AI assistance	Task-specific latency and cost budgets
Targets must be benchmarked on realistic workloads and adjusted to the actual service tier and cost constraints.
4. Horizontal scaling
Stateless application instances can scale horizontally behind a load balancer.

Requirements:
- Session state should not depend on one server's memory.
- Shared state belongs in durable infrastructure.
- Background workers should scale independently.
- Database connections must be bounded.
- Real-time connections need deliberate capacity planning.
- Autoscaling should use relevant workload metrics.
Avoid scaling purely from CPU if the bottleneck is database connections, network I/O, queue backlog or external provider latency.
5. Caching strategy
Potential cache layers:
Layer	Example
Client cache	Previously loaded profiles and content
CDN	Public or appropriately authorised media
Application cache	Stable reference data
Redis	Selected short-lived shared cache
Database buffer cache	Frequently accessed records
Search index	Search-specific representation
Cache policy must include:
- TTL.
- Invalidation.
- Ownership.
- Data classification.
- Stale-data behaviour.
- Access control.
- Deletion propagation.
Never let a stale cache override blocks, account restrictions, privacy changes or revoked permissions.
6. Database scalability
PostgreSQL should remain the transactional system of record unless measured requirements justify a different design.

Potential techniques:
- Query optimisation.
- Proper indexing.
- Connection pooling.
- Read replicas.
- Table partitioning.
- Archival.
- Workload isolation.
- Transaction reduction.
- Batch writes for suitable operations.
Partitioning is not a substitute for query design. PostgreSQL's documentation notes that partitioning benefits depend on how workloads access the partitioned data. postgresql.org

7. Replication and failover
The database architecture should define:
- Primary instance.
- Replication topology.
- Replication lag monitoring.
- Failover policy.
- Connection redirection.
- Recovery testing.
- Read-after-write expectations.
- Backup independence.
Read replicas may be stale. Critical operations such as connection acceptance, payment reconciliation and account security changes must use an appropriate authoritative read path.
8. Backup and disaster recovery
Define two mandatory recovery objectives:
- RPO: maximum acceptable data loss measured in time.
- RTO: maximum acceptable service recovery time.
Candidate recovery classification
Data/workload	Recovery priority
Identity and account records	Critical
Consent and privacy state	Critical
Trust and safety records	Critical
Messages	High
Connection state	High
Payment references	Critical
Media derivatives	Rebuildable where originals exist
Search indexes	Rebuildable from authoritative data
Analytics aggregates	Often rebuildable from retained events
Temporary cache	Rebuildable
Backup controls
- Automated database backups.
- Point-in-time recovery where supported.
- Encrypted backups.
- Separate backup access controls.
- Cross-zone or cross-region protection where justified.
- Backup integrity verification.
- Restore testing.
- Documented recovery runbooks.
- Retention and deletion policy alignment.
A backup that has never been restored is not a validated recovery capability.
9. Deployment architecture
Recommended environments:
1. Local development.
2. Shared development.
3. Staging.
4. Production.
Deployment pipeline:
- Source review.
- Automated unit and integration tests.
- Security and dependency checks.
- Database migration validation.
- Contract tests.
- Build and package.
- Staging deployment.
- Smoke tests.
- Progressive production rollout.
- Monitoring.
- Rollback or forward fix.
9.1 Release strategies
- Rolling deployment.
- Blue-green deployment.
- Canary deployment.
- Feature flags.
- Gradual feature exposure.
Database changes should follow an expand-and-contract approach when older application versions must continue working during rollout.
10. Observability
Use three primary telemetry categories:

Metrics
- Latency.
- Throughput.
- Error rate.
- Resource utilisation.
- Queue depth.
- Database saturation.
- Cache hit ratio.
Logs
- Structured application events.
- Security events.
- Deployment events.
- Error details with sensitive fields redacted.
Traces
- Request propagation across backend modules and services.
- Database and provider latency.
- Slow operations.
- Failure location.
Every request should have a correlation ID. Sensitive message content, tokens and private profile fields should not be included in ordinary logs.
11. Incident response
Pik should define incident severity and ownership.
Severity	Example	Response
SEV-1	Major outage or critical security incident	Immediate incident command
SEV-2	Major feature degradation	Urgent mitigation
SEV-3	Limited feature failure	Scheduled urgent repair
SEV-4	Minor defect	Normal backlog
Incident procedures should include:
- Detection.
- Triage.
- Containment.
- Recovery.
- User communication.
- Regulatory escalation assessment.
- Evidence preservation.
- Post-incident review.
- Corrective actions.
12. Cost modelling
Track cost per workload and per meaningful unit of activity.

Examples:
- Cost per active user.
- Cost per thousand messages.
- Cost per GB of media delivered.
- Cost per AI interaction.
- Cost per million events processed.
- Cost per search request.
- Cost per backup and retained GB.
Use budget alerts and usage caps for expensive external services.
Proposed Prompt 50 decisions
- Scale based on measured workload.
- Keep API instances stateless.
- Isolate background workers.
- Use caching with explicit invalidation rules.
- Keep PostgreSQL as the transactional baseline.
- Define SLOs and error budgets.
- Establish RPO and RTO by data category.
- Test backup restoration and disaster recovery.
- Use progressive deployment and rollback.
- Maintain centralised observability and incident response.
Outstanding: Cloud provider, production sizing, exact SLOs, RPO/RTO, regional strategy, load-test results, cost model and operational staffing.
