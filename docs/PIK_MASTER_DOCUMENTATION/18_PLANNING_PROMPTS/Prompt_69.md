Prompt 69 — Product metrics, experimentation and success validation
Original objective: Define measurable outcomes for reliability, usability, user satisfaction, meaningful connection, safety, privacy, recommendation quality and business sustainability. Design controlled experiments, observational measurement, qualitative evaluation and longitudinal monitoring. Identify harmful proxy metrics and guardrails against optimising for compulsive engagement.
1. North-star principle
Pik should not define success as the maximum number of swipes, messages, screen minutes or daily notifications.

Those are activity measures. They do not prove that users have found useful connections, had positive experiences or remained safe.

A better north-star concept is:

Meaningful, mutually wanted social experiences completed with user control and safety.

This is a proposed strategic metric concept, not yet a validated metric definition.
2. Metric hierarchy
User and product outcomes
Meaningful connection, satisfaction, autonomy and safety
Discovery quality

Relevant recommendations, preference fit and diversity
Connection quality

Mutual acceptance and voluntary continuation
Experience quality

Useful activities and user-confirmed plans
Safety and autonomy

Protection, consent, control and trust
Operational and business sustainability

Reliability, cost, retention, support and revenue quality
3. Proposed metric catalogue
Category	Candidate metrics
Acquisition	Eligible registrations, onboarding completion, acquisition source
Activation	Completion of essential profile and first useful action
Discovery	Relevant profile feedback, recommendation satisfaction, preference coverage
Connection	Mutual acceptance, voluntary continuation, user-reported experience quality
Chat	Successful message delivery, communication reliability, unwanted-contact reports
Social	Meaningful interaction, content satisfaction and audience-control usage
Explore	User-confirmed plans, cancellation experience and activity satisfaction
Grow	Voluntary goal participation and user-perceived usefulness
AI	Task success, correction rate, unsafe-output rate and cost per successful task
Pulse	Relevance, diversity, fairness and recommendation-control usage
Trust	Report response time, appeal outcomes, repeat abuse and false-positive rate
Privacy	Consent withdrawal completion, deletion processing and access-control incidents
Reliability	Availability, latency, failure rate and recovery time
Finance	Revenue, contribution margin, cost per MAU and paid retention
4. Safety guardrail metrics
Pik must not optimise one metric while ignoring harm.

Examples:
- Increase in unwanted-contact reports after a discovery change.
- Increase in repeated requests after rejection.
- Block and report rates by discovery source.
- False-positive moderation rate.
- Appeal overturn rate.
- User-reported pressure or discomfort.
- Location-sharing revocation failures.
- Deletion-processing failures.
- AI privacy or safety incidents.
- Disparate recommendation exposure.
An increase in reports does not automatically prove the product has become less safe: it can also reflect improved reporting access. Metrics require qualitative context and careful interpretation.
5. Experimentation framework
Every experiment should define:
1. Hypothesis.
2. Target population.
3. Eligibility and exclusion criteria.
4. Control and treatment.
5. Randomisation unit.
6. Primary metric.
7. Secondary metrics.
8. Safety and privacy guardrails.
9. Sample-size and power approach.
10. Duration and stopping conditions.
11. Analysis plan.
12. Decision rule.
Experiments should avoid manipulating intimate or sensitive experiences merely to increase engagement. A user should not be exposed to harmful or coercive treatment for the sake of a test.
6. Longitudinal evaluation
Some Pik outcomes cannot be understood from a single session.

For example, a user may initially enjoy frequent recommendations but later feel overwhelmed. A compatibility feature may produce high click-through but poor user satisfaction after a connection begins.

Use longitudinal measurement to examine:
- Preference changes.
- Connection quality over time.
- User-reported autonomy.
- Social fatigue.
- Safety incidents.
- Retention by user intent.
- Whether recommendations remain relevant.
- Whether users feel more in control.
7. Engineering metrics
DORA's four software delivery metrics include change lead time, deployment frequency, change failure rate and failed deployment recovery time. They can help assess engineering delivery performance, but they do not measure user value or product safety. services.google.com


For reliability, define service-level indicators and objectives for critical systems. Google SRE's error-budget approach can help balance release speed and reliability based on measured service performance. Embracing risk and reliability engineering book+1


Proposed decision: Adopt a balanced scorecard covering user outcomes, safety, privacy, reliability and financial sustainability. Do not make time spent, messages sent or swipes the sole north-star measure.

Research gaps: The north-star metric needs qualitative research and pilot data. Exact targets, event definitions, baselines and experiment sample sizes remain unapproved.

Status: INITIAL_COVERAGE — METRIC DEFINITIONS AND BASELINES PENDING
Stage 7 — Product Validation (final)
