Prompt 47 — Pik AI architecture and intelligence systems
Stage 5 — System Architecture
 Research report


Original objective:
Design AI system boundaries, model selection, inference, retrieval, feature engineering, embeddings, evaluation, human oversight, consent, data access and monitoring. Separate deterministic business rules from machine-learning predictions and generative AI. Define safe use cases, prohibited inferences, prompt/data security and model lifecycle governance. Pik_Pre_Development_Planning.md


1. AI architecture philosophy
Pik AI must not become an invisible authority over users' identities, relationships, emotions or eligibility.

The AI architecture should have three clearly separated categories:
1. Deterministic business rules.
2. Predictive machine-learning systems.
3. Generative AI assistance.
They may cooperate, but must not be interchangeable.
1.1 Deterministic rules
Use ordinary software logic for decisions that must be exact and auditable.

Examples:
- Age eligibility.
- Account status.
- Consent enforcement.
- Block and report restrictions.
- Visibility permissions.
- Subscription entitlements.
- Payment calculations.
- Data retention.
- Safety escalation rules.
A language model must never override these rules.
1.2 Predictive machine learning
Potential uses:
- Ranking candidate recommendations.
- Detecting likely duplicate or spam content.
- Detecting unusual platform activity.
- Estimating content relevance.
- Ranking places or activities.
- Identifying potentially harmful content for review.
Predictions should be probabilistic, evaluated and constrained by policy.
1.3 Generative AI
Potential uses:
- Conversational assistance.
- Date/activity idea generation.
- Gift and experience suggestions.
- Drafting and rewriting assistance.
- Explaining app features.
- Helping users organise goals.
- Summarising user-selected information.
Generative AI should be optional and transparent. It must not pretend to know a user's emotional state or the true intentions of another person.
2. Proposed AI architecture
Pik Android / Web clients
AI API gateway and policy enforcement

Authentication · consent · rate limits · data minimisation
Deterministic services

Rules and eligibility
AI orchestration

Model routing and context
Retrieval

Authorised data only
Model inference

LLM / ML models
Output validation, safety checks and audit
User-facing result with feedback and controls
3. AI use-case classification
Use case	System type	Risk approach
Gift recommendations	Generative + retrieval	User-controlled inputs
Date suggestions	Retrieval + ranking + generative	Location and budget consent
Profile-writing assistance	Generative	User reviews before publishing
Questionnaire adaptation	Deterministic + ML support	No manipulative profiling
Discovery ranking	Predictive ranking	Fairness and transparency
Feed ranking	Predictive ranking	User controls and diversity
Safety triage	ML-assisted	Human review for consequential action
Moderation support	ML-assisted	Appeals and human oversight
Goal suggestions	Generative	Avoid psychological diagnosis
Relationship advice	Generative	Clear limitations and non-clinical framing
Account eligibility	Deterministic	Never delegated to LLM
4. Model selection
Pik should not commit to a single model provider before evaluating workload, privacy, cost and quality.

Evaluate candidates using:
- Task accuracy.
- Language support.
- Telugu/Hindi/English quality.
- Latency.
- Cost per successful task.
- Context-window requirements.
- Structured-output reliability.
- Tool-calling reliability.
- Safety performance.
- Data-processing terms.
- Regional availability.
- Model version stability.
- Monitoring and audit support.
Use smaller, cheaper models for simple classification and routing where validated. Reserve more capable models for tasks where measurable quality improvements justify cost.
5. Retrieval-augmented generation
RAG can allow Pik AI to answer from approved knowledge and authorised user-provided context.

A typical pipeline:
1. Identify the user's request.
2. Determine whether retrieval is necessary.
3. Check consent and access rights.
4. Retrieve only relevant authorised records.
5. Apply filtering and ranking.
6. Build a minimal context package.
7. Generate a response.
8. Validate output and citations where applicable.
9. Return the response.
10. Record minimal evaluation telemetry.
Critical rule: Retrieval is not authorisation. Every retrieved record must already be permitted for the current user and purpose.

OWASP's RAG security guidance highlights risks across ingestion, embedding generation, vector storage, retrieval and generation. RAG introduces its own security surface and does not automatically make a system safe. OWASP Cheat Sheet Series

6. Embeddings and vector search
Possible uses:
- Semantic search over public content.
- Similarity between user-selected interests.
- Place and activity retrieval.
- Search over a user's explicitly selected saved items.
- Knowledge retrieval for Pik AI.
Avoid embedding highly sensitive data by default.

A vector record should have:
- Source record ID.
- Owner and access scope.
- Purpose.
- Embedding model/version.
- Creation timestamp.
- Deletion status.
- Data classification.
- Expiry/retention metadata.
When a source record is deleted or access is revoked, its vector representation and derived indexes must be updated according to the applicable deletion policy.
7. Feature engineering and data access
Potential recommendation features should be purpose-specific and proportionate.

Acceptable candidate signals, subject to consent and validation:
- Explicit interests.
- User-selected activity categories.
- Stated distance preferences.
- Chosen relationship intentions.
- Explicit content feedback.
- Interaction history used for the disclosed purpose.
Do not infer or score:
- Mental health diagnoses.
- Sexual behaviour or orientation.
- Personality disorders.
- Emotional vulnerability.
- Hidden relationship intentions.
- Financial vulnerability.
- Sensitive traits from photographs or private messages.
Do not treat conversational content as an unrestricted training dataset.
8. Prompt and data security
Controls should include:
- Strict separation between system instructions and untrusted user content.
- Tool allowlists.
- Permission checks before every tool operation.
- Output validation.
- Context minimisation.
- Prompt-injection testing.
- Retrieval isolation.
- Secret redaction.
- Model-provider data-processing review.
- No unrestricted access to internal APIs.
- Audit of high-impact tool actions.
Never allow a model to autonomously change a user's privacy, financial or relationship settings without explicit confirmation and backend authorisation.
9. Human oversight
Human review should be required where AI assistance could materially affect:
- Account access.
- Verification status.
- Moderation enforcement.
- Safety restrictions.
- Appeals.
- Serious abuse reports.
AI may help prioritise or summarise cases, but the platform needs a documented human decision process, review evidence and appeal route.
10. AI evaluation and monitoring
Measure each AI use case separately.
Evaluation dimension	Example measurement
Quality	Human-rated usefulness
Accuracy	Task-specific correctness
Safety	Unsafe output rate
Privacy	Unauthorised data disclosure
Retrieval	Relevant authorised evidence retrieved
Fairness	Performance disparity across permitted groups
Reliability	Schema and tool-call success
Latency	p50/p95 response time
Cost	Cost per completed task
User autonomy	Override and opt-out effectiveness
NIST's AI Risk Management Framework and its Generative AI Profile provide useful lifecycle risk-management guidance covering design, development, deployment and evaluation. nist.gov+1

11. AI lifecycle governance
Every deployed model or prompt configuration should have:
- Owner.
- Version.
- Approved use case.
- Prohibited use cases.
- Data sources.
- Evaluation report.
- Safety assessment.
- Privacy review.
- Deployment approval.
- Monitoring plan.
- Rollback plan.
- Retirement plan.
Proposed Prompt 47 decisions
- Separate deterministic rules, ML predictions and generative AI.
- Keep AI orchestration behind a controlled service boundary.
- Use RAG only with permission-filtered retrieval.
- Avoid sensitive trait inference.
- Require human oversight for consequential Trust actions.
- Evaluate model performance by task.
- Maintain versioned models, prompts and evaluation records.
- Make AI use transparent and user-controllable.
Outstanding: Model providers, exact models, inference region, training policy, embedding model, RAG storage, cost budget and formal AI risk classification.
