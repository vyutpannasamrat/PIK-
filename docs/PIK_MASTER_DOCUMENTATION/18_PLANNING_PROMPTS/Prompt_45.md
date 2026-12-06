Prompt 45 — API catalogue, contracts and integration architecture
Stage 5 — System Architecture
 Research report


Original objective:
Define API design standards, endpoint naming, request and response structures, validation, authentication, authorisation, pagination, versioning, idempotency, rate limits, error codes and backwards compatibility. Catalogue internal and external integrations, webhooks, callback handling and service-to-service contracts. Produce an API specification standard and integration register. Pik_Pre_Development_Planning.md


1. API architecture recommendation
Pik should adopt a contract-first API design process.

The API contract should be reviewed before the mobile application, backend module or external integration is implemented.

Use OpenAPI for HTTP API descriptions. The OpenAPI Specification 3.2.1, published in September 2026, provides a language-independent description format for HTTP APIs and their operations. spec.openapis.org

1.1 API principles
1. Predictable resource naming.
2. Explicit authentication.
3. Resource-level authorisation.
4. Stable request and response schemas.
5. Consistent validation.
6. Pagination for collections.
7. Idempotency for retryable mutations.
8. Rate limiting and abuse protection.
9. Version and compatibility policy.
10. Machine-readable documentation.
11. Correlation IDs and traceability.
12. Privacy-safe error responses.
2. API domain catalogue
The following catalogue is a proposed logical inventory. It is not a claim that these endpoints already exist.
Domain	Example resource groups
Identity	/auth, /sessions, /devices
Profile	/profiles, /questionnaires, /interests
Discover	/discovery, /search, /recommendations
Connect	/connection-requests, /connections
Chat	/conversations, /messages, /calls
Social	/posts, /stories, /comments, /reactions
Explore	/places, /activities, /events, /plans
Grow	/goals, /promises, /routines, /memories
AI	/ai/interactions, /ai/feedback
Pulse	/notifications, /notification-preferences
Trust	/reports, /blocks, /appeals, /privacy
Billing	/subscriptions, /entitlements, /payment-events
Administration	/admin/users, /admin/moderation, /admin/audit
Use nouns for resources and HTTP methods for actions where possible. For operations that are not naturally CRUD, use explicit action endpoints or commands with documented semantics.
3. HTTP method conventions
Method	Typical use	Idempotency expectation
GET	Read resource	Safe and idempotent
POST	Create or execute command	Not inherently idempotent
PUT	Replace resource representation	Idempotent semantics
PATCH	Partial update	Depends on operation
DELETE	Delete resource	Should be safe to retry with consistent outcome
The API must document actual semantics, rather than assuming a method name automatically makes an operation safe.
4. Request and response contracts
Every API operation should define:
- Purpose.
- Authentication requirement.
- Authorisation policy.
- Request schema.
- Response schema.
- Validation rules.
- Success status.
- Error responses.
- Pagination rules where applicable.
- Rate-limit class.
- Idempotency behaviour.
- Audit requirements.
- Data classification.
- Deprecation policy.
4.1 Consistent response model
A standard response envelope may include:
- data: successful result.
- meta: pagination or request metadata.
- error: structured error details.
- request_id: trace identifier.
Do not return internal stack traces, database errors or sensitive implementation details.
4.2 Validation
Validation should occur at multiple levels:
1. Syntax and schema validation.
2. Field-level validation.
3. Authentication.
4. Resource authorisation.
5. Business-rule validation.
6. Database constraints.
7. External provider validation where necessary.
A syntactically valid request is not necessarily a permitted business action.
5. Pagination and filtering
Use cursor-based pagination for high-volume, continuously changing feeds and message histories.

A cursor should represent a stable position, not an arbitrary page number.
Use case	Suggested approach
Chat history	Cursor based on stable sequence
Social feed	Cursor based on server ordering
Discovery	Cursor with ranking snapshot or continuation token
Search	Cursor or bounded offset depending on index
Administrative reporting	Filtered pages with strict limits
Small fixed catalogues	Simple bounded pagination
Filters must be validated and allowlisted. Clients must not be able to submit arbitrary database fields or expressions.
6. API versioning and compatibility
Recommended approach:
- Explicit major API version where necessary.
- Additive changes preferred.
- Avoid changing the meaning of existing fields.
- Mark deprecated fields with timelines.
- Maintain contract tests.
- Support older app versions for a documented period.
- Publish migration guidance.
- Monitor usage before removing old endpoints.
A version change is not a substitute for backwards-compatible design.
7. Idempotency
Critical retryable operations should support idempotency.

Examples:
- Send a message.
- Create a post.
- Submit an expense.
- Accept an invitation.
- Start a payment flow.
- Upload media metadata.
- Create a subscription request.
The client supplies an idempotency key. The backend stores the key, request scope and outcome for an appropriate period. Repeating the same operation with the same key should return the same logical result, not create another business object.
8. Rate limiting and abuse controls
Rate limits should be contextual rather than one global number.
API category	Relevant controls
Authentication	Attempt limits and abuse detection
Profile changes	Per-user mutation limits
Discovery	Query and candidate-generation limits
Messaging	Send frequency and abuse controls
Media upload	Size, frequency and quota limits
AI	Cost and usage budgets
Search	Query limits and complexity limits
Reports	Anti-abuse controls without blocking legitimate safety reports
Payments	Provider and transaction controls
Administrative APIs	Strict privileged access and audit
A safety-reporting mechanism must not be made unusable through overly aggressive rate limits.
9. API security
The API security baseline should include:
- Strong authentication.
- Object-level authorisation.
- Property-level authorisation.
- Function-level authorisation.
- Input validation.
- Resource consumption limits.
- SSRF protection.
- Secure API inventory.
- Safe external API consumption.
- Secrets management.
- Security testing.
These align with the OWASP API Security Top 10 categories. OWASP Developer Guide+1

10. External integration register
Integration	Purpose	Key control
Payment provider	Subscription and payment processing	Signed callbacks and reconciliation
Maps/places provider	Location and place data	Consent and provider terms
Push provider	Notification delivery	Minimal payloads
SMS/email provider	OTP and account communication	Abuse limits and delivery audit
Media/object storage	Upload and retrieval	Signed access and lifecycle rules
AI model provider	Inference	Data minimisation and provider review
Analytics provider	Product measurement	Event minimisation and consent
Crash monitoring	Reliability	PII and secret redaction
Calendar provider	Optional scheduling	Explicit authorisation and revocation
Identity/verification provider	Eligibility and verification	Data minimisation and deletion terms
11. Webhooks and callbacks
Every webhook integration needs:
- Signature verification.
- Timestamp validation.
- Replay protection.
- Idempotent processing.
- Event ID tracking.
- Retry policy.
- Dead-letter handling.
- Schema versioning.
- Reconciliation.
- Monitoring and alerting.
Never trust a browser or mobile redirect as proof that a payment succeeded. Confirm the authoritative result through the provider's verified server-side mechanism.
12. API contract governance
Create an API review checklist covering:
- Naming.
- Resource ownership.
- Authentication.
- Authorisation.
- Request validation.
- Response consistency.
- Error semantics.
- Pagination.
- Idempotency.
- Rate limits.
- Versioning.
- Data classification.
- Logging and monitoring.
- Test coverage.
- External dependency behaviour.
Proposed Prompt 45 decisions
- OpenAPI contract-first workflow.
- Stable resource-oriented API conventions.
- Cursor pagination for high-volume collections.
- Explicit idempotency support for critical mutations.
- Resource-level and property-level authorisation.
- Signed, replay-resistant webhooks.
- Version and deprecation policy.
- Integration register and contract testing.
Outstanding: Actual endpoint schemas, field definitions, authentication protocol, rate-limit numbers, external provider selections and generated OpenAPI document.
