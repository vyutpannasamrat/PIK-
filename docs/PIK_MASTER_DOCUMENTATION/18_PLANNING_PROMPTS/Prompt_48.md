Prompt 48 — Pik Pulse and recommendation architecture
Stage 5 — System Architecture
 Research report


Original objective:
Design people discovery, compatibility ranking, feed ranking, story ranking, video ranking, trend detection, activity recommendations and exploration algorithms. Investigate collaborative filtering, content-based ranking, graph methods, contextual bandits, learning-to-rank, multi-objective optimisation, cold-start solutions, fairness, diversity and feedback loops. Define evaluation metrics, experiments and recommendation transparency. Pik_Pre_Development_Planning.md


1. Recommendation system scope
Pik Pulse should not be one universal algorithm. Each recommendation surface has a different purpose, risk profile and definition of success.
Recommendation surface	Primary objective
People discovery	Find relevant, mutually eligible people
Compatibility	Present useful areas of potential common interest
Feed	Show relevant and diverse social content
Stories	Surface timely content from permitted accounts
Video	Recommend relevant videos without compulsive engagement optimisation
Explore	Recommend places, events and activities
Trends	Identify useful community and interest trends
Grow	Suggest optional shared activities and goals
The platform should use shared infrastructure for candidate generation, feature computation, evaluation and experimentation, while retaining separate ranking objectives and policy constraints for each surface.
2. Recommendation architecture
User context and explicit preferences
Eligibility and safety filtering

Blocks · visibility · age · location consent · account status
Candidate generation

Content · collaborative · graph · geographic sources
Ranking and multi-objective optimisation
Diversity, policy and transparency checks
Recommendation response and feedback capture
3. Candidate generation methods
3.1 Content-based filtering
Uses explicit attributes and item characteristics.

Examples:
- Shared interests.
- Preferred activities.
- Content topics.
- Place categories.
- Stated language preferences.
- User-selected distance range.
Advantages:
- More explainable.
- Useful for new users.
- Does not require extensive interaction history.
Limitations:
- Can create repetitive recommendations.
- May overemphasise declared interests.
- May fail to discover unexpected but useful content.
3.2 Collaborative filtering
Uses patterns in user-item interactions.

Potential uses:
- Content recommendations.
- Activity discovery.
- Similar-interest suggestions.
Limitations:
- Cold-start problem.
- Popularity bias.
- Sparse data.
- Risk of reinforcing existing patterns.
3.3 Graph-based methods
Can represent relationships among:
- Users.
- Interests.
- Communities.
- Content.
- Activities.
- Places.
Graph signals should not override blocks, visibility restrictions or consent boundaries. A mutual connection does not automatically grant access to private information.
3.4 Learning-to-rank
Can combine candidate features to order results for a defined objective.

Potential signals:
- Explicit relevance feedback.
- Recency.
- Topic match.
- Distance within user-selected limits.
- Content quality signals.
- Diversity constraints.
- User-selected preferences.
The ranking model should not optimise for a single engagement metric.
3.5 Contextual bandits
May be evaluated for controlled exploration among eligible recommendation choices.

They can help balance exploration and exploitation, but should only be introduced with clear guardrails, experiment boundaries and monitoring.

Recent research describes the need to balance relevance, diversity and multiple recommendation criteria rather than assuming one bandit algorithm is best in every situation. sciencedirect.com

4. Multi-objective ranking
Pik needs a multi-objective approach.

Potential objectives:
- Relevance.
- User-stated preference match.
- Diversity.
- Freshness.
- Quality.
- Safety.
- Fair exposure.
- User control.
- Low repetition.
A conceptual scoring model could be:
\[
Score = w_rR + w_dD + w_fF + w_qQ - w_sS - w_pP
\]
Where:
- \(R\): relevance.
- \(D\): diversity.
- \(F\): freshness.
- \(Q\): quality.
- \(S\): safety penalty.
- \(P\): repetition penalty.
This is an illustrative framework, not a production ranking formula. Safety and eligibility should primarily be hard constraints, not merely low-weight penalties.
5. People discovery and compatibility
People recommendations are especially sensitive because they can influence real-world relationships.

The system should:
- Enforce adult-only dating boundaries as defined by the product's approved eligibility policy.
- Respect stated connection intentions.
- Enforce blocks and visibility restrictions before ranking.
- Avoid inferring sensitive traits.
- Avoid presenting a numerical compatibility score as scientific certainty.
- Allow users to change discovery preferences.
- Provide explanations based on explicit, user-visible information.
Compatibility should be described as possible shared interests or preferences—not a prediction of relationship success.
6. Feed, story and video ranking
Each surface requires different freshness and ranking rules.
Surface	Ranking emphasis
Feed	Relevance, quality, diversity and recency
Stories	Timeliness and user-selected relationship relevance
Video	Topic relevance, quality and user control
Discover	Mutual eligibility and stated preferences
Explore	Location/interest relevance and availability
Do not optimise watch time or session length without considering negative user outcomes.
7. Cold-start architecture
Cold-start conditions include:
- New users.
- New content.
- New creators.
- New activities.
- New locations.
- New communities.
Use:
- Explicit onboarding preferences.
- User-selected topics.
- Contextual category defaults.
- Diverse initial recommendations.
- Popularity only as one limited signal.
- Gradual personalisation based on voluntary feedback.
Fairness research specifically highlights cold-start as a situation where insufficient interaction history can create unequal recommendation performance. nature.com+1

8. Fairness and diversity
Fairness must be evaluated from more than one perspective:
- User-side fairness: different user groups receive comparable recommendation quality.
- Item/provider-side fairness: eligible creators and content are not unfairly suppressed.
- Exposure fairness: recommendation visibility is not dominated by a small set of accounts.
- Contextual fairness: ranking quality is assessed across relevant use cases.
Do not infer protected attributes to perform fairness measurement without a separately approved legal and privacy basis. Where possible, use voluntary, appropriately protected research data and aggregate reporting.

Research on dynamic recommendation systems shows that repeated model updates can change fairness outcomes over time, so fairness must be monitored continuously rather than checked only before launch. doi.org+1

9. Feedback loops and user control
Pik should collect explicit feedback such as:
- Show more like this.
- Show less like this.
- Not relevant.
- Already seen.
- Hide this creator.
- Not interested in this category.
- Why am I seeing this?
- Reset recommendations.
Feedback should be purpose-bound and reversible where possible.

A user should not have to interact with content they dislike to correct the recommendation system.
10. Recommendation transparency
Provide concise explanations grounded in permitted signals.

Examples:
- “Because you selected hiking.”
- “Based on your interest in Telugu cinema.”
- “Near the location you selected.”
- “Popular among people following this activity category.”
Avoid statements such as “You are emotionally compatible” or “This person is perfect for you.”
11. Evaluation and experimentation
Offline evaluation
- Precision@K.
- Recall@K.
- NDCG@K.
- Mean reciprocal rank.
- Coverage.
- Diversity.
- Novelty.
- Repetition rate.
Online evaluation
- Explicit positive feedback.
- Hide/not-interested rate.
- Recommendation complaints.
- Meaningful content discovery.
- User-reported relevance.
- Diversity exposure.
- Return-to-use outcomes.
- Negative well-being indicators.
Experiment governance
Every experiment needs:
- Hypothesis.
- Population and eligibility.
- Control and treatment.
- Primary and guardrail metrics.
- Duration.
- Sample-size methodology.
- Stop conditions.
- Privacy review.
- Analysis plan.
Do not launch a ranking experiment that violates a user's safety or privacy preferences merely to improve engagement metrics.
Proposed Prompt 48 decisions
- Separate ranking objectives by product surface.
- Apply safety and eligibility as hard constraints.
- Combine explicit preferences with carefully evaluated predictive signals.
- Use multi-objective ranking.
- Measure fairness and diversity.
- Provide user-facing explanations and controls.
- Use cold-start strategies that do not rely entirely on popularity.
- Evaluate with offline metrics and controlled online experiments.
Outstanding: Feature definitions, ranking models, training data, fairness methodology, exposure policy, experiment thresholds and recommendation service deployment.
