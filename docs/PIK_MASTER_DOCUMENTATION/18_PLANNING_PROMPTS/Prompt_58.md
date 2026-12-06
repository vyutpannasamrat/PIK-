Prompt 58 — AI safety, algorithmic fairness and explainability
Research objective: Ensure AI, recommendations, moderation and user profiling do not create discriminatory, misleading, invasive or unsafe outcomes.
1. Pik's AI systems require separate risk controls
The following systems should not be treated as one model:
System	Main risk
Pik AI assistant	Hallucinations, privacy leakage, manipulative or unsafe advice
Pik Pulse recommendations	Biased exposure, unfair ranking and engagement optimisation
Compatibility engine	False scientific authority and unsupported personality claims
Trust Intelligence	False accusations, biased risk classifications and wrongful restrictions
Content moderation	Incorrect removal, missed harmful content and inconsistent enforcement
Age assurance	Incorrect classification and exclusion
NIST's AI Risk Management Framework and Generative AI Profile provide useful governance structures for identifying, measuring and managing AI risks across the lifecycle. They are risk-management references, not proof that a particular model is safe. nist.gov+1

2. Prohibited or restricted inference categories
Pik should not infer or score sensitive personal characteristics merely because they might improve engagement or compatibility.

Proposed prohibited inferences include:
- Religion or belief from festival participation.
- Sexual orientation from browsing or interaction patterns.
- Mental-health conditions from messaging behaviour.
- Honesty or fidelity from response frequency.
- Attraction from profile views or message timing.
- Financial vulnerability from gift and expense records.
- A person's safety or trustworthiness from a single automated score.
A user voluntarily providing information for a specific feature does not automatically authorise its use in unrelated recommendation or enforcement systems.
3. Fairness evaluation
Evaluate each model for:
- Accuracy and calibration.
- False-positive and false-negative rates.
- Ranking exposure and distribution.
- Cold-start performance.
- Language and regional variation.
- Accessibility-related performance differences.
- User ability to correct inaccurate preferences.
- Impact of model changes over time.
For example, a people-discovery system should not evaluate only how many profiles users click. It should also assess whether recommendations are relevant, diverse, respectful of user preferences and safe.
4. Explainability and appeal
Every consequential AI-assisted decision should expose:
1. What system made the decision.
2. Whether the result was automated or human-reviewed.
3. The principal reason or policy category.
4. What information the user can correct.
5. Whether the decision can be appealed.
6. What the appeal process can change.
Recommendation explanations should be understandable: “Shown because you both selected hiking and prefer nearby activities” is more useful than “AI compatibility: 92%.”

A compatibility percentage must not be presented as a scientifically established probability of relationship success.
5. AI security
Pik should defend against:
- Prompt injection.
- Retrieval and context poisoning.
- Personal-data leakage.
- Cross-user context contamination.
- Unsafe generated content.
- Model extraction and abuse.
- Unauthorised tool execution.
- Manipulation of moderation or recommendation inputs.
The AI assistant must not autonomously message users, publish content, make relationship decisions or override privacy settings.
6. Proposed Pik decisions
- Maintain separate AI, Pulse and Trust model governance.
- Require model cards, data provenance and evaluation records.
- Use human review for consequential enforcement.
- Prohibit sensitive inference without a separately reviewed lawful and necessary purpose.
- Provide correction and appeal mechanisms.
- Test fairness across relevant languages, regions and user groups.
- Do not optimise the product solely for time spent or compulsive engagement.
Research gaps
- Model-specific benchmark datasets are not selected.
- Fairness metrics must be defined for each system.
- International discrimination and AI regulations require jurisdictional review.
- The model release and rollback process remains to be specified.
Research status: EXPANDED_COVERAGE — REQUIRES_SPECIALIST_REVIEW
