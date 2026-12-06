PROMPT 31 — RESEARCH METHODOLOGY, EXPERIMENTAL DESIGN, DATA COLLECTION AND EVIDENCE-BASED PRODUCT VALIDATION
Product: Pik — Pik Prema Ishq
Research scope: Scientific research methodology, qualitative and quantitative methods, mixed-method research, hypothesis formation, sampling, surveys, interviews, experiments, causal inference, A/B testing, longitudinal research, data quality, research ethics, reproducibility and product validation.

Primary product areas: All ten Pik pillars, with particular relevance to Discover, Connect, Chat, Social, Explore, Grow, Pik AI, Pik Pulse and Pik Trust.
1. Executive purpose
Pik has a broad product vision and a large proposed feature ecosystem. However, a well-defined feature is not necessarily a feature users need. A plausible product hypothesis is not necessarily true. Positive interview feedback is not proof of demand, and high engagement in a prototype does not prove that a product creates meaningful value.

This prompt establishes how Pik should generate and evaluate evidence before committing to product decisions.

The central research question is:

How can Pik distinguish what users say they want, what they actually need, what they do in real situations and what the product demonstrably improves?

The answer requires a structured research programme combining qualitative discovery, quantitative measurement, behavioural observation, controlled experiments and longitudinal evaluation.

The goal is not to make every product decision wait for a perfect study. It is to ensure that the strength of a product claim never exceeds the strength of its evidence.
2. Research methodology: choosing the right way to answer a question
Research methodology is the systematic process used to decide:
- What needs to be understood.
- Which evidence is relevant.
- How information should be collected.
- How it should be analysed.
- What conclusions the evidence can support.
- What limitations must be acknowledged.
Pik should not use one research method for every product question.

For example:
- To understand why people hesitate to send a connection request, interviews may be appropriate.
- To estimate how common that hesitation is in a defined population, a well-designed survey may be appropriate.
- To compare two connection-request interfaces, usability testing or a controlled experiment may be appropriate.
- To understand whether a feature produces sustained value, longitudinal research may be necessary.
2.1 Three broad research approaches
Approach	Main purpose	Typical methods
Qualitative	Understand experiences, meanings, motivations and context	Interviews, observation, diary studies, focus groups
Quantitative	Measure distributions, relationships and differences	Surveys, experiments, behavioural datasets, statistical models
Mixed methods	Combine depth of understanding with measurement	Sequential interviews and surveys, explanatory studies, integrated research
2.2 Qualitative research
Qualitative research examines experiences and meanings that cannot be adequately represented by a numerical measure alone.

Pik can use it to understand:
- Why users want different types of connections.
- What makes people uncomfortable during onboarding.
- Why people avoid sharing personal information.
- How users interpret profile labels.
- What users consider a meaningful interaction.
- How people experience rejection or ending a connection.
- Why people may distrust recommendations.
- How people understand shared-expense agreements.
Methods include:

In-depth interviews: One-to-one discussions exploring a participant's experiences, decisions and needs.

Contextual inquiry: Research conducted in or around the environment where an activity naturally occurs.

Focus groups: Facilitated discussions among several participants. Useful for exploring shared language and contrasting viewpoints, but not for estimating population prevalence.

Diary studies: Participants record experiences over a period of time. Useful for changing preferences, repeated activities and real-world interaction patterns.

Participant observation: Researchers observe a process or activity, subject to appropriate consent and privacy safeguards.

Co-design workshops: Participants contribute to the development of concepts and workflows.

The GOV.UK user-research guidance provides a practical catalogue of these methods and recommends choosing them according to research goals and the stage of the service. GOV.UK+1

2.3 Quantitative research
Quantitative research examines measurable patterns.

Pik can use it to estimate:
- How many users encounter a particular problem.
- How frequently a workflow fails.
- Whether a new onboarding design improves completion.
- Whether a recommendation system improves relevant discovery.
- Whether users understand connection states.
- Whether a privacy setting is discoverable.
- Whether a feature's benefits persist over time.
Methods include:
- Structured surveys.
- Randomised experiments.
- Quasi-experiments.
- Cohort analysis.
- Longitudinal measurement.
- Statistical modelling.
- Descriptive analytics.
Quantitative data can establish the size or distribution of a pattern, but it does not automatically explain why the pattern exists.
2.4 Mixed-method research
Mixed-method research integrates qualitative and quantitative evidence.

Example: Pik wants to understand why users abandon adaptive questionnaires.
Illustrative mixed-method research design
Phase 1 — Qualitative discovery

Interview participants who completed, skipped or abandoned the questionnaire.
Phase 2 — Hypothesis development

Identify possible causes: length, wording, privacy concerns, irrelevant questions or unclear value.
Phase 3 — Quantitative measurement

Survey or analyse an appropriate sample to estimate the frequency of each reported barrier.
Phase 4 — Controlled evaluation

Test a revised questionnaire design against the existing design.
Phase 5 — Integrated conclusion

Combine explanations, prevalence estimates and experimental results.
The benefit is that Pik can understand both the nature of the problem and whether the proposed intervention improves it.
3. Research questions, hypotheses and assumptions
A research project must begin with a clearly defined question.

A vague objective such as "make Pik better" cannot be tested rigorously.
3.1 Research question
A research question specifies what the study intends to understand.

Examples:
- What makes users reluctant to complete a profile?
- Which privacy explanations do users understand?
- Does progressive onboarding reduce unnecessary questionnaire abandonment?
- Does showing connection intentions before sending a request reduce misunderstandings?
- Does a recommendation explanation improve users' ability to control their discovery experience?
3.2 Hypothesis
A hypothesis is a testable statement about an expected relationship or difference.

Example:

Research question: Does progressive onboarding improve completion?

Hypothesis: Users assigned to a progressive onboarding flow will have a higher profile-completion rate than users assigned to a single long onboarding flow, without reducing their understanding of the information they provide.

This is more useful than merely hypothesising that progressive onboarding will be "better".
3.3 Null and alternative hypotheses
Suppose Pik compares two onboarding experiences.
- \(H_0\): There is no difference in the specified outcome between the two groups.
- \(H_1\): There is a difference in the specified outcome.
For a directional hypothesis:
\[
H_1: p_A > p_B
\]
Where \(p_A\) and \(p_B\) represent completion probabilities in the two groups.

A directional hypothesis should be selected before seeing the results and justified by prior evidence or theory.
3.4 Hypothesis categories
Type	Purpose	Pik example
Descriptive	Estimate a characteristic	What percentage of users understand profile visibility?
Associational	Examine relationships	Is privacy concern associated with questionnaire abandonment?
Causal	Estimate the effect of an intervention	Does a clearer permission explanation improve informed choice?
Predictive	Forecast a future outcome	Which users are likely to find an activity recommendation relevant?
Exploratory	Discover possible patterns	What reasons do users give for ending a conversation?
Predictive accuracy does not establish causal influence. A model may predict an outcome without identifying what would change it.
3.5 Research hypothesis versus product assumption
Pik must maintain a distinction:
- Product assumption: A belief that guides early design.
- Research hypothesis: A statement intended for systematic evaluation.
- Research finding: An observation from a study.
- Validated conclusion: A conclusion supported by appropriate evidence for a defined population and use.
A hypothesis should not become an accepted product fact merely because it appears in a planning document.
3.6 Proposed hypothesis record
Field	Description
Hypothesis ID	Stable identifier
Research question	What needs to be answered
Hypothesis	Testable prediction
Rationale	Existing evidence or theory
Population	Who the result concerns
Intervention or exposure	What is being compared
Primary outcome	Main measurement
Secondary outcomes	Additional measurements
Guardrails	Outcomes that must not worsen
Study design	Method
Analysis plan	Statistical or qualitative method
Limitations	What the study cannot establish
Decision rule	How findings affect product decisions
Status	Proposed, registered, running, analysed, concluded
4. Sampling strategies and participant recruitment
Sampling determines which people provide evidence.

The quality of a study depends not only on the number of participants but also on whether the participants are appropriate for the research question.
4.1 Target population
The target population is the group to which the study's conclusions are intended to apply.

Example:

If Pik wants to understand adult users seeking friendship in India, the target population is not automatically all Indian adults.

The intended population may need further definition by:
- Eligibility.
- Connection intention.
- Language.
- Device access.
- Geographic context.
- Experience with similar platforms.
- Relevant accessibility requirements.
4.2 Sampling frame
A sampling frame is the practical source from which potential participants are selected.

Examples:
- A research recruitment panel.
- A university participant pool.
- A community organisation.
- A customer research list.
- A suitable online recruitment platform.
A sampling frame may exclude people who are not represented in it.

For example, recruiting only from existing social-media users may underrepresent people who avoid social platforms.
4.3 Probability sampling
Probability sampling gives eligible members of a defined population a known chance of selection.

Common approaches:
Method	Description	Potential use
Simple random	Select participants randomly	Defined population survey
Stratified	Sample separately within defined strata	Ensure representation of relevant groups
Cluster	Select groups or clusters	Geographically distributed populations
Systematic	Select at defined intervals from a list	Ordered sampling frame
Probability sampling can support population inference when the sampling frame, selection process, nonresponse and weighting are appropriately handled.
4.4 Non-probability sampling
Non-probability sampling does not provide every population member with a known selection probability.

Common methods:
- Convenience sampling.
- Purposive sampling.
- Quota sampling.
- Snowball sampling.
- Volunteer sampling.
These methods can be useful, particularly for qualitative research, early discovery and hard-to-reach populations.

However, a large convenience sample does not automatically represent the broader population.

AAPOR's survey-research guidance stresses the importance of selecting an appropriate sample, understanding nonresponse and designing questions carefully. It also cautions that survey quality cannot be judged by size or prominence alone. AAPOR

4.5 Qualitative sample size
Qualitative research generally does not use statistical power calculations in the same way as a conventional quantitative experiment.

Sample size depends on:
- Research question complexity.
- Participant diversity.
- Method.
- Depth of data.
- Analytic approach.
- Whether new interviews continue to contribute relevant insights.
For example, the GOV.UK guidance suggests approximately 4–8 participants for a round of interviews or usability testing, followed by additional rounds when needed. This is practical service-design guidance, not a universal scientific sample-size rule. GOV.UK+1

4.6 Quantitative sample size
Quantitative studies require a sample-size rationale.

Relevant factors include:
- Expected effect size.
- Outcome variability.
- Desired statistical power.
- Significance level.
- Allocation ratio.
- Study design.
- Expected attrition.
- Clustering or repeated measurements.
- Number of primary comparisons.
A sample size should be calculated or justified before interpreting the study.
4.7 Statistical power
Statistical power is the probability that a study detects an effect of a specified size under the assumed model when that effect exists.
\[
\text{Power}=1-\beta
\]
Where \(\beta\) is the probability of a Type II error under the specified assumptions.

Power depends on the effect size, variability, sample size and test design.

Pik should not choose a sample size solely because a certain number of participants sounds large.
4.8 Sample-size illustration
Suppose Pik wants to compare two independent groups on a binary completion outcome.

The calculation needs:
- Baseline completion rate.
- Minimum meaningful absolute difference.
- Significance level.
- Target power.
- Allocation ratio.
- Expected missing data or attrition.
Without these assumptions, an exact sample-size claim would be unjustified.

Recommended rule: Define the smallest effect that would actually change a product decision, then calculate the study size around that effect.
4.9 Recruitment bias
Potential recruitment problems include:
- Only recruiting enthusiastic early adopters.
- Excluding people with low digital literacy.
- Recruiting mainly from one language group.
- Recruiting participants from the same social network.
- Overrepresenting users already familiar with dating or social applications.
- Excluding people who abandoned similar products.
- Recruiting only people who agree with the product concept.
Pik should deliberately recruit people with differing needs and levels of interest.
5. Interviews, focus groups, surveys and observation
These methods answer different questions and should not be treated as interchangeable.
5.1 In-depth interviews
Interviews are appropriate when Pik needs to understand individual experiences, motivations, barriers and decision-making.

Example interview question:
Tell me about the last time you tried to make a new friend through an online platform. What happened from the beginning?

Useful follow-ups:
- What did you expect?
- What did you do next?
- What felt uncomfortable?
- What made you continue or stop?
- What information did you need?
- What did you do outside the platform?
These questions encourage recall of actual experiences rather than hypothetical praise.

The GOV.UK guidance recommends planning interviews around the research question and using them to understand users' circumstances and needs. GOV.UK

5.2 Focus groups
Focus groups are useful for exploring:
- Language users naturally employ.
- Shared expectations.
- Differences in interpretation.
- Reactions to proposed concepts.
- Community norms.
Limitations:
- Dominant participants can influence the discussion.
- Participants may avoid disagreement.
- Sensitive subjects may not be discussed openly.
- Group opinions do not establish individual behaviour.
Pik should not use focus-group consensus as evidence that a feature is universally wanted.
5.3 Surveys
Surveys are appropriate when Pik has a defined question and needs structured information from a broader sample.

Good survey design requires:
- One concept per question.
- Clear language.
- Appropriate response categories.
- Neutral wording.
- Logical question ordering.
- Defined population and sampling method.
- Testing before deployment.
- Monitoring for missing and unusual responses.
AAPOR's guidance specifically recommends simple, specific and unbiased questions, alongside quality checks throughout the survey lifecycle. AAPOR

5.4 Contextual observation
Observation can reveal differences between reported and actual behaviour.

Example:

A participant says they understand a privacy setting, but during a task they select the wrong audience.

The observation reveals a usability issue that a satisfaction survey might miss.

Observation should be limited to the agreed research activity. Pik must not covertly monitor private conversations or unrelated personal activity.
5.5 Diary studies
Diary studies are useful when an experience unfolds over time.

Potential Pik research topics:
- How users' activity preferences change.
- What makes people return to a community.
- How users decide whether to send a connection request.
- How shared plans develop.
- How users experience notification frequency.
- Why users pause or end connections.
Diary methods need careful design because participant reporting may become incomplete, burdensome or influenced by the act of recording.
5.6 Method selection matrix
Research need	Preferred method	Additional evidence
Understand a user problem	Interviews	Contextual observation
Discover unfamiliar needs	Interviews and observation	Diary study
Estimate prevalence	Survey	Appropriate sampling
Test navigation	Tree testing	First-click testing
Test interaction usability	Moderated usability testing	Task metrics
Compare two designs	Controlled experiment	Qualitative follow-up
Understand long-term use	Longitudinal study	Cohort analysis
Investigate a community experience	Observation and interviews	Survey
Assess measurement quality	Psychometric study	Cognitive interviews
Investigate a safety workflow	Scenario-based testing	Expert review
6. Experimental design
Experimental design is the systematic process of comparing conditions to estimate the effect of an intervention.

It is especially important when Pik wants to know whether a feature caused an observed improvement.
6.1 Basic experiment structure
A conventional controlled experiment includes:
1. A defined research question.
2. An eligible participant population.
3. A specified intervention.
4. A comparison condition.
5. An outcome measurement.
6. A participant allocation method.
7. An analysis plan.
8. Ethical and operational safeguards.
6.2 Randomised controlled experiment
Participants are randomly allocated to different conditions.

Example:
- Group A: existing onboarding.
- Group B: progressive onboarding.
The groups are compared on predefined outcomes.

Randomisation helps balance measured and unmeasured confounders in expectation, although it does not guarantee perfect balance in every realised sample.
6.3 Randomisation
Randomisation prevents the research team from deliberately or unintentionally assigning participants according to their characteristics.

Without randomisation, users who receive the new feature may differ from those who do not.

For example:

If more experienced users are assigned to the new questionnaire, higher completion may reflect experience rather than the questionnaire design.
6.4 Control groups
A control group provides a comparison condition.

Possible controls:
- Existing product experience.
- Standard workflow.
- Alternative interface.
- No intervention.
- A suitable active alternative.
The control condition must be ethically acceptable and must not remove essential privacy or safety protections.
6.5 Blocking and stratification
Blocking groups participants according to relevant characteristics before random assignment.

For example, Pik may stratify an experiment by:
- Language.
- Device capability.
- Connection intention.
- New versus returning users.
This can improve balance and support planned subgroup analysis.

It does not justify collecting sensitive attributes unnecessarily.
6.6 Factorial experiments
Factorial designs examine more than one experimental factor simultaneously.

Example:

Pik tests:
- Onboarding format: progressive versus single-page.
- Explanation style: concise versus detailed.
A 2 × 2 design produces four experimental conditions.

This can estimate the main effects and interaction between the two factors, provided the design and sample size support the analysis.
6.7 Within-subject and between-subject designs
Between-subject: Each participant experiences one assigned condition.

Within-subject: Each participant experiences multiple conditions.

Within-subject designs can reduce between-person variability, but they can introduce order, learning and carryover effects.

Pik should randomise or counterbalance the order where appropriate.
6.8 Quasi-experimental design
A quasi-experiment evaluates an intervention without full random assignment.

Possible methods:
- Difference-in-differences.
- Interrupted time series.
- Regression discontinuity.
- Matching and adjustment.
- Natural experiments.
These methods rely on assumptions that must be examined.

For example, difference-in-differences depends on a defensible parallel-trends assumption. A before-and-after improvement alone does not prove the intervention caused the change.
6.9 Experimental design decision table
Design	Random allocation	Main strength	Main limitation
Randomised experiment	Yes	Strong causal identification under suitable conditions	Operational and ethical constraints
Quasi-experiment	Not necessarily	Can evaluate real-world changes	Stronger assumptions
Observational study	No	Useful for natural behaviour	Confounding
Before-and-after study	Usually no	Simple monitoring	Time trends and external changes
Longitudinal cohort	No	Tracks changes over time	Attrition and confounding
7. A/B testing and online controlled experiments
A/B testing is a form of controlled experimentation in which eligible units are assigned to alternative versions of a product experience.

It can help Pik compare:
- Profile layouts.
- Onboarding flows.
- Recommendation explanations.
- Search layouts.
- Notification controls.
- Questionnaire presentation.
- Content organisation.
7.1 A/B testing workflow
Proposed Pik A/B testing process
1. Define the problem — State the user problem, not merely the metric to increase.
2. Specify the hypothesis — Identify the intervention and expected outcome.
3. Select primary and guardrail metrics — Define what counts as success and what must not deteriorate.
4. Design the experiment — Define eligibility, randomisation unit, duration and sample-size rationale.
5. Predefine the analysis — Specify exclusions, stopping rules and statistical tests.
6. Run quality checks — Verify allocation, instrumentation and data integrity.
7. Analyse results — Report effect estimates, uncertainty and limitations.
8. Make a decision — Adopt, reject, revise or run further research.
7.2 Randomisation unit
The randomisation unit must match the experiment.

Possible units:
- Individual user.
- Account.
- Community.
- Group.
- Geographic cluster.
For Pik, randomising individuals may be inappropriate when a feature changes how connected users interact.

Example:

If one user receives a new messaging feature and their conversation partner does not, both users may influence each other's outcomes.
7.3 Interference and spillover
A key assumption in many standard experiments is that one participant's treatment does not affect another participant's outcome.

Social products frequently violate this assumption.

Examples:
- A new messaging feature affects both participants in a conversation.
- A new group feature affects all members of a community.
- A recommendation change alters the content available to other users.
- A new connection-request policy changes the experience of both sender and recipient.
This is known as interference or spillover.

Research on online controlled experiments identifies network interference as a major challenge for social platforms and other interconnected services. tandfonline.com+1


Pik should consider:
- Cluster randomisation.
- Network-aware experimental designs.
- Group-level randomisation.
- Exposure-based analysis.
- Carefully designed holdout groups.
7.4 Novelty effects
A new feature may initially attract attention because it is unfamiliar.

This does not establish sustained value.

A feature may show:
- High initial use.
- Declining usage after novelty fades.
- Delayed adoption after users learn its purpose.
- Different effects across user segments.
Research on online experiments describes both novelty and primacy effects and warns that treatment effects can change over time. tandfonline.com

7.5 A/B testing metrics
Pik should define three metric categories.

Primary metric: The main outcome used to evaluate the hypothesis.

Secondary metrics: Additional outcomes that provide context.

Guardrail metrics: Measures that must not deteriorate beyond predefined acceptable limits.

Example: testing a new connection-request flow.
Metric category	Example
Primary	Successful completion of the intended connection-request task
Secondary	User understanding of request status
Guardrail	Accidental requests, unwanted contact reports, privacy-setting errors
Longer-term	Whether users continue to find the workflow understandable
Increasing the number of connection requests is not sufficient evidence of a better experience.
7.6 Sample-ratio mismatch
If an experiment is designed for a 50:50 split but observed allocation differs materially, the research team must investigate.

Possible causes:
- Randomisation bugs.
- Eligibility errors.
- Tracking failures.
- Differential loading.
- Incorrect exclusions.
- User duplication.
Pik should not interpret experiment results until allocation integrity is checked.
7.7 Multiple testing
Testing many outcomes, segments and variations increases the probability of false-positive findings.

Safeguards include:
- Predefining primary outcomes.
- Separating confirmatory and exploratory analysis.
- Appropriate multiple-comparison procedures.
- Reporting all tested outcomes.
- Avoiding selective presentation of positive results.
7.8 Stopping rules
Repeatedly checking results and stopping as soon as a favourable result appears can inflate false-positive rates.

Pik should specify:
- Planned sample size.
- Planned duration.
- Interim-analysis rules.
- Early stopping conditions.
- Safety stopping conditions.
If sequential testing methods are used, the statistical procedure must account for repeated evaluation.
7.9 A/B testing limitations
A/B testing does not automatically establish:
- Long-term retention.
- Meaningful connection outcomes.
- Better user wellbeing.
- Reduced harassment.
- Improved trust.
- Universal preference.
It estimates the effect of a particular intervention under a particular experimental context.
8. Correlation, causation and confounding variables
One of the most important research principles for Pik is that an observed relationship between two variables does not automatically mean one caused the other.
8.1 Correlation
Correlation describes how two variables vary together.

Example:

Users who complete more profile questions may also receive more connection requests.

This does not establish that completing more questions causes more connection requests.

Other explanations might include:
- More active users complete more questions and send more requests.
- Users with more available time complete more questions.
- A third factor influences both.
- The relationship is partly created by how the sample was selected.
8.2 Causation
A causal claim states that changing one factor would produce a change in another outcome, under specified conditions.

For example:
Does making the profile questionnaire shorter cause more eligible users to complete it?

This requires a design capable of distinguishing the effect of questionnaire length from other explanations.
8.3 Confounding
A confounder is a variable that creates or distorts an apparent relationship between an exposure and an outcome.

Example:

Pik observes that users who participate in communities have higher retention.

Possible confounders:
- Existing social motivation.
- User tenure.
- Number of existing connections.
- Geographic availability of communities.
- Time spent using the platform.
- Prior interest in group activities.
It is possible that users who were already more likely to remain active are also more likely to join communities.

Therefore, community participation and retention being associated does not prove that joining a community caused retention.
8.4 Causal diagram illustration
Potential confounding in community participation research
Existing social motivation
Community participation
Retention
Illustrative causal structure: existing motivation may influence both participation and retention, making a simple association misleading.
8.5 Reverse causality
Reverse causality occurs when the assumed direction of influence may be wrong.

Example:

Pik observes that users with more active connections use shared experiences more often.

Possible explanations:
- Shared experiences help maintain connections.
- Users with already active connections are more likely to plan shared experiences.
- Both may occur.
A cross-sectional survey cannot reliably establish the direction of this relationship.
8.6 Selection bias
Selection bias occurs when the way participants enter a study changes the relationship being examined.

Example:

If Pik interviews only users who completed onboarding, it excludes those who abandoned it.

The research may then incorrectly conclude that the onboarding experience is clear and acceptable.
8.7 Practical causal-inference rules
- Define the causal question precisely.
- Identify plausible confounders.
- Prefer randomisation where feasible and ethical.
- Use appropriate quasi-experimental designs when randomisation is unavailable.
- Examine selection and missing-data mechanisms.
- Report uncertainty.
- Avoid causal language for purely observational findings.
9. Statistical inference and interpretation
Statistical analysis helps distinguish observed patterns from uncertainty due to sampling and measurement.

It does not replace research design.
9.1 Descriptive statistics
Useful descriptive measures include:
- Counts.
- Percentages.
- Means.
- Medians.
- Standard deviations.
- Interquartile ranges.
- Distributions.
- Missing-response proportions.
For Pik, distributions are often more informative than a single average.

Example:

If users report how many questionnaire questions they consider acceptable, the median and distribution may be more useful than the mean alone.
9.2 Effect size
An effect size describes the magnitude of an observed difference or relationship.

For two group means, one common standardised measure is Cohen's \(d\):
\[
d=\frac{\bar{x}_A-\bar{x}_B}{s_{\text{pooled}}}
\]
For binary outcomes, an absolute percentage-point difference may be easier to interpret.

Example:
- Existing completion: 60%.
- New completion: 64%.
- Absolute difference: 4 percentage points.
A result should communicate the actual magnitude, not merely whether a statistical test crossed a threshold.
9.3 Confidence intervals
A confidence interval describes uncertainty around an estimate under the assumptions of the statistical procedure.

It is not the probability that the fixed parameter lies inside one particular calculated interval.

For product decisions, Pik should report:
- The estimated effect.
- Its confidence interval.
- The analysis method.
- The practical relevance of the effect.
- The limitations.
9.4 P-values
A p-value measures how incompatible the observed data are with a specified null model, under the assumptions of the test.

It does not represent:
- The probability that the hypothesis is true.
- The probability that the result happened by chance.
- The size of the effect.
- The commercial value of a feature.
- The probability that the result will replicate.
The American Statistical Association's statement on p-values warns against using a threshold as a substitute for scientific reasoning.

Pik recommendation: No feature should be approved solely because a p-value is below 0.05.
9.5 Statistical significance versus practical significance
A very small effect may be statistically detectable with a large sample but too small to matter to users.

Conversely, a potentially meaningful effect may remain uncertain in a small sample.

Pik should define a minimum practically important effect before a study begins.
9.6 Missing data
Missing information may be:
- Missing completely at random.
- Missing at random conditional on observed variables.
- Missing not at random.
These mechanisms have different implications.

Example:

Users may skip a questionnaire item specifically because it asks about an uncomfortable subject.

Treating skipped answers as random missingness could produce biased conclusions.
9.7 Multiple comparisons
When many hypotheses are tested, some may appear significant by chance.

Pik should:
- Define primary outcomes.
- Distinguish planned and exploratory analyses.
- Consider family-wise error or false-discovery-rate control where appropriate.
- Report the number of comparisons.
- Avoid selectively presenting favourable results.
9.8 Statistical analysis plan
Before analysing a confirmatory experiment, Pik should document:
- Research question.
- Hypotheses.
- Primary outcome.
- Secondary outcomes.
- Population and exclusions.
- Randomisation method.
- Sample-size rationale.
- Missing-data treatment.
- Statistical model.
- Subgroup analyses.
- Multiple-testing approach.
- Stopping rules.
- Sensitivity analyses.
The 2025 CONSORT guidance emphasises transparent reporting of trial design, protocol, statistical analysis plans, participant flow, changes and results. Although CONSORT is a clinical-trial reporting guideline rather than a general product-experiment rule, its transparency principles are valuable for Pik's more formal controlled studies. bmj.com+2

10. Longitudinal research and cohort analysis
Many of Pik's intended outcomes unfold over time.

A single session cannot establish whether users form meaningful connections, sustain communities or find repeated experiences useful.

Longitudinal research observes participants or defined cohorts across multiple time points.
10.1 Cross-sectional versus longitudinal research
Dimension	Cross-sectional	Longitudinal
Time	One defined measurement period	Multiple measurement periods
Main purpose	Describe a snapshot	Examine change
Temporal ordering	Limited	Better visibility
Cost	Usually lower	Usually higher
Attrition	Less relevant after collection	Important risk
Causal inference	Usually limited	Still requires suitable design
10.2 Cohort analysis
A cohort is a group of users sharing a defined entry or experience criterion.

Examples:
- Users who joined in the same month.
- Users who completed a particular onboarding version.
- Users who joined a particular type of community.
- Users who began using a specific feature.
Cohort analysis can reveal whether patterns change between groups entering at different times.
10.3 Retention cohorts
Retention cohorts can describe whether users return after a defined period.

However, retention alone is not proof of product value.

A user may return because of:
- Genuine usefulness.
- Habit.
- Social obligation.
- Unresolved notifications.
- Anxiety about missing something.
- Confusion about account settings.
Pik must distinguish voluntary return from behaviour driven by pressure or friction.
10.4 Longitudinal measurement for connection outcomes
Potential research milestones:
1. User declares a connection intention.
2. User discovers another person.
3. Both users voluntarily confirm a connection.
4. They interact or participate in a shared activity.
5. Each user independently reports whether the experience was useful or meaningful.
6. Users choose whether to continue, pause or end the connection.
These are possible research observations, not a deterministic relationship score.
10.5 Attrition
Participants may stop responding to longitudinal research.

Attrition can create bias if those who leave differ systematically from those who remain.

Pik should examine:
- Follow-up response rates.
- Differences between completers and non-completers.
- Reasons for withdrawal, when voluntarily supplied.
- Missing-data patterns.
- Whether research incentives influence continued participation.
10.6 Repeated measures
Repeated measurement can identify change within participants.

However, it can also introduce:
- Practice effects.
- Testing effects.
- Participant fatigue.
- Changing interpretation of questions.
- Changes in external circumstances.
A user who changes their declared preference is not necessarily inconsistent or unreliable.
10.7 Longitudinal research recommendation
Pik should use longitudinal research for claims about sustained usefulness, connection development and long-term user experience.

It should not claim that a feature creates lasting friendships merely because users used it for several weeks.
11. Observational research and product analytics
Product analytics can reveal patterns in actual product use, but it must be interpreted carefully.
11.1 Descriptive analytics
Examples:
- Number of users starting a workflow.
- Number completing it.
- Error rates.
- Time taken to complete a task.
- Frequency of optional feature use.
- Search success.
- Recommendation feedback.
- Privacy-setting changes.
These measures help identify product friction.
11.2 Event data versus human meaning
An event such as connection_request_accepted establishes that a defined product action occurred.

It does not establish:
- Attraction.
- Trust.
- Affection.
- Friendship quality.
- Emotional commitment.
Similarly, an event such as message_sent does not establish that communication was meaningful.
11.3 Event instrumentation
Each analytics event should have:
- Event identifier.
- Event definition.
- Trigger condition.
- Permitted properties.
- Data owner.
- Purpose.
- Retention policy.
- Consent or permission requirements where applicable.
- Quality checks.
- Known limitations.
11.4 Instrumentation errors
Potential problems include:
- Duplicate events.
- Missing events.
- Incorrect timestamps.
- Client/server disagreement.
- Version mismatch.
- Failed offline synchronisation.
- Bot activity.
- Inconsistent event definitions.
Before analysing an experiment, Pik must confirm that the underlying event instrumentation is reliable.
11.5 Privacy-preserving analytics
Pik should minimise the collection of sensitive content.

For example, evaluating a message-composer interface does not require retaining the actual private message text if task completion and interface interaction can answer the research question.

The research system should use the least intrusive data sufficient for the defined objective.
11.6 Avoid engagement-only metrics
Metrics such as:
- Daily active users.
- Time spent.
- Number of messages.
- Number of notifications opened.
- Number of profiles viewed.
may describe usage, but none is a sufficient measure of human-connection quality.

Pik should evaluate usefulness, comprehension, safety, autonomy and user-reported outcomes alongside product activity.
12. Evidence quality and research reproducibility
Pik needs a formal method for deciding how much confidence to place in a research finding.
12.1 Evidence hierarchy is context-dependent
There is no universal ranking that makes one method superior for every question.

For example:
- An interview may be stronger than an experiment for discovering unfamiliar user needs.
- A randomised experiment may be stronger for estimating the causal effect of an interface change.
- A longitudinal study may be more appropriate for examining sustained outcomes.
- A psychometric validation study may be necessary for evaluating a questionnaire.
The appropriate evidence depends on the claim.
12.2 Proposed evidence grading
Grade	Evidence	Appropriate interpretation
E0	Assumption or untested idea	Not established
E1	Anecdote or isolated observation	Possible signal
E2	Structured qualitative study	Contextual understanding
E3	Descriptive quantitative study	Measured pattern in a defined sample
E4	Replicated or triangulated evidence	Stronger support for the finding
E5	Appropriate controlled or robust causal evidence	Support for a causal claim within the studied context
E6	Independent replication and sustained evidence	Stronger confidence in broader applicability
These grades are a proposed internal governance framework, not an externally recognised universal scientific grading standard.

A study's design quality, sample, measurement and limitations must still be evaluated.
12.3 Preregistration
Preregistration records a research plan before results are examined.

It can specify:
- Research questions.
- Hypotheses.
- Outcomes.
- Sample-size rationale.
- Analysis methods.
- Exclusion criteria.
- Stopping rules.
This helps distinguish confirmatory research from exploratory analysis.
12.4 Exploratory versus confirmatory research
Exploratory: Seeks possible patterns, explanations or new hypotheses.

Confirmatory: Tests predefined hypotheses using a predefined method.

Exploratory research is valuable. The problem arises when exploratory findings are presented as though they were predicted and independently confirmed.
12.5 Reproducibility
Pik should maintain:
- Study protocols.
- Research instruments.
- Data dictionaries.
- Analysis plans.
- Versioned datasets or controlled extracts.
- Analysis scripts where appropriate.
- Decision records.
- Researcher notes.
- Limitations and deviations.
Reproducibility does not require exposing private user data publicly.

A controlled, privacy-preserving research record is preferable to unrestricted data sharing.
12.6 Reporting standard
For formal randomised experiments, CONSORT 2025 provides a useful reporting framework: it includes a 30-item checklist and a participant-flow diagram. It is specifically intended for randomised-trial reporting and should not be represented as a universal checklist for every Pik usability test. bmj.com+1

13. Research ethics and human-participant protection
Pik's research may involve sensitive topics:
- Friendship.
- Romantic intentions.
- Social isolation.
- Rejection.
- Personal identity.
- Family and cultural experiences.
- Financial arrangements.
- Safety incidents.
- Private communication.
Research ethics must be considered before participant recruitment or data collection.
13.1 Informed consent
Participants should understand:
- The research purpose.
- What participation involves.
- What information will be collected.
- How information will be used.
- Potential risks and discomfort.
- Whether sessions are recorded.
- Who can access the information.
- How long information will be retained.
- Whether participation is compensated.
- How to withdraw.
Consent must be voluntary and understandable.

The 2024 Declaration of Helsinki is the current official version of the World Medical Association's principles for medical research involving human participants. It stresses voluntary consent, privacy and confidentiality. Its direct scope is medical research, so it should not be treated as automatically governing every ordinary consumer-product usability study. The World Medical Association+1

13.2 India-specific research considerations
The Indian Council of Medical Research's National Ethical Guidelines provide detailed guidance for biomedical and health research involving human participants, including social and behavioural research within their scope.

They discuss voluntary informed consent, culturally appropriate communication, privacy and the need to recognise situations where power differences make refusal difficult. icmr.gov.in+1


Pik must determine whether a particular study falls within applicable institutional, health-research or other ethics-review requirements rather than assuming all product research is covered by the ICMR framework.
13.3 Consent must not be bundled
A participant agreeing to a usability session does not automatically agree to:
- Recording the session.
- Publishing quotations.
- Reusing information for unrelated research.
- Training AI models.
- Sharing data with external vendors.
- Contacting them for future studies.
These require appropriate separate disclosure and permission.
13.4 Research withdrawal
Participants should be able to stop a session or withdraw from research without retaliation.

Where deletion or withdrawal has limits—for example, data already incorporated into an irreversibly anonymised aggregate—the limits should be explained before participation.
13.5 Sensitive research topics
For Pik, researchers should:
- Avoid unnecessary probing into traumatic experiences.
- Allow participants to skip questions.
- Avoid asking participants to disclose private conversations unnecessarily.
- Avoid contacting a participant's connection without independent consent.
- Avoid presenting hypothetical relationship scenarios as personal assessments.
- Provide appropriate support information if a study unexpectedly raises a serious concern.
13.6 Research with minors
Pik's dating features are intended for adults.

Research involving minors requires a separate legal, ethical and safeguarding review. Adult dating research must not include minors.
13.7 Incentives
Compensation should be reasonable and transparent.

It should not become coercive or so large that it undermines voluntary participation, particularly for vulnerable participants.
13.8 Researcher-participant power imbalance
Participants may feel pressure to agree because of:
- Institutional authority.
- Employment relationships.
- Educational relationships.
- Community leadership.
- Financial dependence.
- Researcher influence.
Recruitment and consent procedures should reduce these pressures.
14. Researching emotionally sensitive product experiences
Pik is different from a conventional utility application because some workflows concern personal relationships.

A research session can unintentionally expose participants to uncomfortable memories or interpersonal conflict.
14.1 Sensitive research areas
Area	Research concern	Recommended method
Rejection	Embarrassment or distress	Optional scenario-based testing
Blocking	Prior harassment or abuse	Private, non-judgemental research
Breakups	Distressing personal experiences	Avoid unnecessary personal disclosure
Dating intentions	Privacy and social stigma	Confidential recruitment and interviews
Shared expenses	Financial pressure or conflict	Neutral scenario-based testing
Gifts	Expectations and perceived obligation	Explore meanings without imposing norms
Social comparison	Shame or self-esteem concerns	Avoid popularity-based experiments
Safety reports	Potentially traumatic experiences	Specialist review and minimal questioning
Private messaging	Third-party privacy	Use fictional or researcher-created examples
14.2 Scenario-based research
Rather than asking a participant to reveal a personal experience, Pik can use hypothetical scenarios.

Example:
Imagine you have received a connection request from someone whose intentions are unclear. What information would help you decide whether to accept?

This can reveal interface and comprehension requirements without requiring the participant to disclose an actual relationship history.

Scenario-based research has limits: stated responses to hypothetical situations may not predict real-world behaviour.
14.3 Independent participant perspectives
When studying two connected users, each participant should be recruited and consented independently.

One participant cannot consent to exposing another person's private messages or personal information.
14.4 Researcher safeguards
- Clear session boundaries.
- Permission to skip questions.
- No pressure to disclose.
- No judgement of participants' decisions.
- Secure notes and recordings.
- Appropriate escalation procedures for research-related safety concerns.
- Specialist review where the study involves trauma, abuse or other high-risk experiences.
15. Research validation across Pik's ten pillars
The following programme translates the methodology into concrete product research questions.
Pillar	Main research questions	Suitable methods
Discover	Can users express identity and preferences accurately? Can they find relevant people?	Interviews, surveys, usability testing, controlled discovery experiments
Connect	Do users understand intentions, requests and mutual progression?	Scenario testing, interviews, workflow experiments
Chat	Are communication controls understandable and useful?	Usability testing, diary studies, experiments
Social	Do users understand audiences, privacy and content controls?	Usability tests, interviews, controlled interface studies
Explore	Are recommendations relevant, feasible and transparent?	Interviews, surveys, task testing, field studies
Grow	Do users find goal-setting and reminders useful without pressure?	Longitudinal studies, interviews, controlled experiments
Pik AI	Do users understand AI-generated content, limitations and user control?	Comprehension tests, usability studies, experiments
Pik Pulse	Are recommendations relevant, diverse and controllable?	Offline evaluation, controlled tests, user feedback
Pik Trust	Can users discover and successfully use safety controls?	Scenario testing, accessibility testing, expert review
Shared Platform	Are account, consent, notification and privacy settings understandable?	Task-based testing, audits, experiments
15.1 Discover research example
Problem: Users cannot find people with compatible declared interests.

Research sequence:
1. Interview users about how they currently discover people.
2. Identify their actual search criteria.
3. Test whether the existing discovery taxonomy represents those criteria.
4. Evaluate search-task success.
5. Compare alternative navigation and filtering.
6. Test recommendations using relevance feedback.
7. Check fairness, diversity and privacy guardrails.
A recommendation system should not be considered successful merely because it increases profile views.
15.2 Connect research example
Problem: Users misunderstand whether a connection request has been accepted.

Research sequence:
1. Conduct comprehension interviews.
2. Test alternative status labels.
3. Measure accurate state recognition.
4. Examine accidental actions.
5. Test the final workflow.
6. Review unwanted-contact and safety indicators.
15.3 Chat research example
Problem: Users do not understand the difference between deleting a message for themselves and deleting it for everyone.

Research sequence:
1. Conduct task-based usability testing.
2. Measure action comprehension.
3. Examine undo and confirmation requirements.
4. Test across device and accessibility conditions.
5. Evaluate whether the interface communicates the actual outcome.
15.4 Social research example
Problem: Users publish content to an unintended audience.

Research sequence:
1. Interview users about their audience expectations.
2. Observe how they select visibility.
3. Measure whether they correctly identify the intended audience.
4. Compare privacy-control presentations.
5. Test accidental-sharing guardrails.
15.5 Explore research example
Problem: Users receive suggestions that do not fit their budget or schedule.

Research sequence:
1. Determine which constraints users consider important.
2. Examine whether users understand which information is used.
3. Test relevance and feasibility.
4. Validate freshness of external information.
5. Compare user-reported usefulness with actual plan completion.
15.6 Grow research example
Problem: Users abandon personal goals.

Research sequence:
1. Interview users about goal-setting barriers.
2. Examine goal clarity and feasibility.
3. Test optional reminders.
4. Track goal adjustment, pausing and completion over time.
5. Assess whether the experience supports autonomy rather than guilt.
15.7 Pik AI research example
Problem: Users mistake generated drafts for messages already sent.

Research sequence:
1. Test comprehension of AI-generated labels.
2. Observe users interacting with the draft interface.
3. Measure whether users know that they must manually send the message.
4. Test cancellation and editing.
5. Verify that the AI cannot send content without the required user action.
15.8 Pik Pulse research example
Problem: Users do not understand why certain content or people are recommended.

Research sequence:
1. Interview users about recommendation expectations.
2. Test explanation comprehension.
3. Examine relevance and diversity.
4. Evaluate recommendation controls.
5. Test whether users can reset or pause personalisation.
6. Audit for sensitive inference and hidden commercial influence.
15.9 Pik Trust research example
Problem: Users cannot locate reporting and blocking options.

Research sequence:
1. Conduct scenario-based usability testing.
2. Measure time and success in locating controls.
3. Test accessibility.
4. Evaluate whether the difference between blocking and reporting is understood.
5. Review reporting safety and privacy.
15.10 Shared Platform research example
Problem: Users cannot understand notification and privacy settings.

Research sequence:
1. Conduct tree testing.
2. Run task-based usability tests.
3. Test permission comprehension.
4. Compare setting labels.
5. Verify that user choices are respected across pillars.
16. Product research metrics and measurement framework
Pik should use a balanced research scorecard.
16.1 User-problem metrics
- Frequency of reported problem.
- Severity of problem.
- Context in which it occurs.
- Current workarounds.
- User effort.
- Accessibility barriers.
- Consequences of failure.
16.2 Usability metrics
- Task completion.
- Task accuracy.
- Time on task.
- Error rate.
- Recovery success.
- Comprehension.
- Perceived effort.
- Accessibility task success.
16.3 Product-value metrics
- User-reported usefulness.
- Relevance.
- Satisfaction with the intended outcome.
- Voluntary continued use.
- Successful completion of meaningful tasks.
- User-reported unmet needs.
16.4 Trust and safety metrics
- Successful use of safety controls.
- Privacy-setting comprehension.
- Accidental-sharing incidents.
- Reporting-workflow completion.
- Moderation process quality.
- Unwanted-contact indicators.
- Appeal outcomes.
- User understanding of data use.
16.5 Autonomy and ethical-design metrics
- Ability to skip optional questions.
- Ability to pause or disable personalisation.
- Ability to undo actions.
- Ability to leave communities or connections.
- Comprehension of consent.
- Notification-control success.
- Successful export and deletion requests.
16.6 Guardrail framework
Product outcome	Guardrail
Higher onboarding completion	No increase in uninformed consent
More connection requests	No increase in accidental or unwanted requests
More messaging activity	No increase in unwanted contact or pressure
Higher content interaction	No decline in user privacy control
More recommendations opened	No reduction in relevance or diversity
More goal completion	No increase in guilt-driven interaction
More AI assistance use	No reduction in understanding of AI limitations
Higher retention	No increase in compulsive or unwanted use
More shared-expense records	No increase in misunderstood financial obligations
16.7 North-star metric caution
The proposed Meaningful Connection Outcomes (MCO) metric from earlier strategy research remains a hypothesis.

Before using it as a north-star metric, Pik needs to define:
- What constitutes a meaningful outcome.
- Whether it is self-reported.
- Whether each participant's perspective is independent.
- How consent and privacy are protected.
- How different connection intentions are treated.
- How the metric avoids rewarding unwanted persistence.
- How users who prefer not to disclose are handled.
A metric must not imply that the platform can objectively determine the emotional quality of a relationship.
17. Proposed research governance and operating model
Research needs ownership, approval and documented decision-making.
17.1 Proposed roles
Role	Responsibility
Product owner	Defines the product decision to be informed
Research lead	Selects research methods and manages quality
UX researcher	Conducts interviews and usability research
Data analyst	Designs measurement and statistical analysis
Statistician or methodologist	Reviews complex experimental and quantitative designs
Psychometric specialist	Reviews psychological measurement
Privacy/legal reviewer	Reviews data use and applicable obligations
Trust and safety specialist	Reviews sensitive and safety-related studies
Accessibility specialist	Reviews inclusive research and assistive-technology needs
Independent reviewer	Challenges unsupported interpretations and conflicts of interest
One person may hold multiple roles in a small team, but specialist review should be independent where the study's risk or complexity warrants it.
17.2 Research approval gates
Proposed Pik research approval process
1. Research brief — Define the product decision and question.
2. Method review — Check whether the chosen method can answer it.
3. Ethics and privacy review — Review consent, sensitivity, data and participant risk.
4. Protocol approval — Confirm sampling, instruments, outcomes and analysis.
5. Study execution — Recruit and conduct research as approved.
6. Quality assurance — Validate data, instrumentation and deviations.
7. Analysis and interpretation — Report results and limitations.
8. Decision review — Determine what the evidence supports.
9. Research archive — Preserve the protocol, evidence and decision record.
17.3 Research repository
The proposed research repository should store:
- Research briefs.
- Participant recruitment criteria.
- Consent materials.
- Interview guides.
- Survey instruments.
- Experiment protocols.
- Analysis plans.
- De-identified findings where appropriate.
- Research limitations.
- Product decisions.
- Follow-up questions.
- Version history.
Access to recordings and identifiable information should be more restricted than access to general research summaries.
17.4 Research quality review
Every major study should be reviewed for:
- Research-question clarity.
- Method suitability.
- Sampling adequacy.
- Instrument quality.
- Participant protection.
- Data quality.
- Analysis integrity.
- Interpretation limits.
- Conflicts of interest.
- Decision relevance.
18. Proposed research roadmap for Pik
The following is a proposed order of work, not a commitment to a calendar schedule.
Phase	Research activity	Main deliverable
R1	Product-problem discovery	Evidence-backed user problems
R2	Target-segment research	Validated user segments and unmet needs
R3	Concept evaluation	Evidence on product proposition
R4	Information-architecture testing	Navigation and taxonomy findings
R5	Feature workflow validation	Tested user journeys
R6	Questionnaire validation	Validated instruments and response designs
R7	Safety and privacy validation	Tested Trust and consent workflows
R8	Prototype evaluation	Usability and accessibility findings
R9	Controlled feature experiments	Estimated intervention effects
R10	Longitudinal evaluation	Sustained-use and user-reported outcomes
R11	Commercial validation	Evidence for pricing and business assumptions
R12	Independent review	Consolidated readiness assessment
18.1 Research priorities before development
The following questions should be resolved before committing significant engineering resources:
1. Do users recognise the problem Pik is designed to solve?
2. Do they want one integrated platform for different connection intentions?
3. Can users understand the ten-pillar structure?
4. Which workflows are genuinely necessary?
5. Which features are better served by existing products?
6. What information are users willing to disclose?
7. Can the product create value without invasive personal-data collection?
8. Can safety and privacy workflows be understood and trusted?
9. Can Pik demonstrate useful outcomes beyond engagement?
10. Is there sufficient demand to justify the operational and technical complexity?
18.2 Evidence required for major decisions
Decision	Minimum proposed evidence
Product positioning	Qualitative discovery and concept evaluation
Target segment selection	Segment research and quantitative validation
Onboarding architecture	Task-based usability and controlled comparison
Adaptive questionnaire	Cognitive testing and psychometric evidence where applicable
Recommendation strategy	Relevance testing, fairness review and user-control testing
AI assistant scope	Comprehension, safety and usability research
Shared financial features	Workflow comprehension and legal review
Safety workflows	Specialist review and scenario-based usability testing
MVP selection	User-need evidence, feasibility and risk assessment
Commercial model	Willingness-to-pay research and behavioural validation
18.3 MVP evidence gate
No feature should enter an approved MVP merely because:
- It sounds innovative.
- Competitors offer it.
- It is easy to build.
- It increases engagement.
- It has received positive feedback from a few people.
A feature should have a documented user problem, intended outcome, evidence rationale, safety/privacy assessment and feasibility assessment.
19. Decisions requiring product-owner approval
Decision ID	Proposed decision	Status
P31-D01	Establish a formal research methodology for Pik	Pending
P31-D02	Use qualitative, quantitative and mixed-method research according to the question	Pending
P31-D03	Require a research brief before major studies	Pending
P31-D04	Distinguish assumptions, hypotheses, findings and validated conclusions	Pending
P31-D05	Require documented sampling strategies	Pending
P31-D06	Require sample-size justification for quantitative studies	Pending
P31-D07	Use interviews and observation for early problem discovery	Pending
P31-D08	Use surveys only when the research question justifies them	Pending
P31-D09	Use controlled experiments for suitable causal questions	Pending
P31-D10	Require predefined primary and guardrail metrics	Pending
P31-D11	Require experiment protocols and analysis plans for major controlled studies	Pending
P31-D12	Distinguish exploratory from confirmatory analysis	Pending
P31-D13	Require investigation of confounding and selection bias	Pending
P31-D14	Account for network interference in social and messaging experiments	Pending
P31-D15	Require longitudinal evidence for claims about sustained outcomes	Pending
P31-D16	Establish a privacy-preserving product analytics framework	Pending
P31-D17	Prohibit treating engagement metrics as evidence of relationship quality	Pending
P31-D18	Establish research-participant consent and withdrawal procedures	Pending
P31-D19	Require additional review for emotionally sensitive research	Pending
P31-D20	Establish independent specialist review for high-risk research	Pending
P31-D21	Maintain a central research repository	Pending
P31-D22	Establish an internal evidence-quality grading system	Pending
P31-D23	Require transparent reporting of limitations and deviations	Pending
P31-D24	Require ethical review before experiments affecting safety or privacy	Pending
P31-D25	Require evidence-backed product decisions before MVP approval	Pending
P31-D26	Establish an ongoing research and post-release monitoring programme	Pending
20. Research gaps
Gap ID	Research question
P31-G01	Which user problems are sufficiently important to justify Pik's proposed scope?
P31-G02	Which user segments have the strongest unmet needs?
P31-G03	Do users actually want the ten-pillar ecosystem?
P31-G04	Which features provide unique value rather than duplicating existing products?
P31-G05	Which research recruitment channels will reach representative users?
P31-G06	What sample sizes are needed for Pik's major quantitative studies?
P31-G07	Which connection outcomes can be measured without inferring emotional states?
P31-G08	How should Pik evaluate the effect of features on connected participants?
P31-G09	Which experimental designs are suitable for social-network interference?
P31-G10	How should long-term usefulness be distinguished from compulsive engagement?
P31-G11	Which user-reported outcomes are reliable and meaningful?
P31-G12	What are acceptable research incentives for different participant groups?
P31-G13	Which studies require independent ethics review?
P31-G14	How should research data be separated from operational product data?
P31-G15	Which metrics can evaluate meaningful connection outcomes without overclaiming?
P31-G16	How should Pik validate recommendation relevance and fairness?
P31-G17	What research is necessary before AI-assisted personalisation is introduced?
P31-G18	What evidence is necessary before commercial assumptions are accepted?
P31-G19	Which findings require independent replication?
P31-G20	What are the minimum research-readiness requirements before MVP approval?
21. Research risk register
Risk ID	Risk	Mitigation
P31-R01	Confirmation bias	Predefine hypotheses and decision criteria
P31-R02	Convenience-sample bias	Diversify recruitment and disclose limitations
P31-R03	Leading interview questions	Use neutral research protocols
P31-R04	Social-desirability bias	Use appropriate privacy and questioning methods
P31-R05	Underpowered experiments	Perform sample-size calculations
P31-R06	False-positive findings	Control multiple testing
P31-R07	Confounding	Randomise or use suitable causal methods
P31-R08	Selection bias	Examine recruitment and participant attrition
P31-R09	Network interference	Use appropriate experimental units
P31-R10	Novelty effects	Evaluate outcomes over sufficient time
P31-R11	Misleading engagement metrics	Use user-value and safety guardrails
P31-R12	Incorrect analytics instrumentation	Validate event definitions and collection
P31-R13	Privacy violations	Minimise and protect research data
P31-R14	Invalid consent	Use clear, voluntary and purpose-specific consent
P31-R15	Emotional distress	Sensitive research protocols and specialist review
P31-R16	Third-party privacy exposure	Avoid unnecessary private-message and relationship data
P31-R17	Selective reporting	Maintain study protocols and research records
P31-R18	Overgeneralisation	Limit conclusions to supported populations
P31-R19	Research findings treated as universal truth	Independent review and replication
P31-R20	Commercial pressure distorts research	Separate research conclusions from commercial targets
P31-R21	AI-generated analysis introduces errors	Human verification and reproducible analysis
P31-R22	Research incentives create coercion	Review proportionality and participant vulnerability
22. Final recommendations
Pik should adopt the following research principles:
1. Research the problem before validating the solution. Establish what people actually struggle with before deciding which feature to build.
2. Use the correct method for each question. Interviews, surveys, experiments and longitudinal studies answer different questions.
3. Recruit beyond enthusiastic early adopters. Include people who avoid, abandon or distrust existing platforms.
4. Predefine major experiments. Establish hypotheses, sample sizes, outcomes and stopping rules before examining results.
5. Distinguish association from causation. Do not attribute product outcomes to a feature without an appropriate design.
6. Account for social-network interference. One person's experience can affect another person's experimental outcome.
7. Measure sustained usefulness. Initial novelty and activity are not evidence of lasting value.
8. Protect participants. Use voluntary informed consent, privacy safeguards and additional protections for sensitive research.
9. Keep research data separate from product profiling. Participation in research does not authorise unrelated profiling or AI training.
10. Use balanced metrics. Measure usability, relevance, safety, autonomy and user-reported outcomes alongside product activity.
11. Preserve uncertainty. Report effect sizes, limitations, missing data and alternative explanations.
12. Create an evidence repository. Maintain protocols, instruments, results and decisions.
13. Validate high-risk features independently. AI, recommendation, safety and psychological measurement need specialist scrutiny.
14. Require evidence before MVP approval. Product scope must be justified by user needs, not simply by feature ambition.
15. Keep research continuous. Product validation does not end when a feature launches.
Core conclusion: Pik should operate as an evidence-led product organisation. Its features, recommendations, questionnaires and business assumptions should remain hypotheses until the appropriate research supports them.
23. Scientific and methodological evidence register
Source	Contribution	Evidence classification
GOV.UK User Research Service Manual	Research planning, participant recruitment, methods and analysis	Government service-design guidance
AAPOR Best Practices for Survey Research	Sampling, survey design and quality monitoring	Professional research guidance
CONSORT 2025	Transparent reporting of randomised trials	International reporting guideline
SPIRIT 2025	Research protocol and analysis-plan principles	International reporting guideline
World Medical Association Declaration of Helsinki (2024)	Ethical principles for medical research involving humans	International ethical declaration
ICMR National Ethical Guidelines (2017)	Human-participant research ethics in covered biomedical and health research	Indian research ethics guidance
Statistical Challenges in Online Controlled Experiments (2023)	Interference, novelty and online experimentation	Peer-reviewed methodological review
Principal references
1. GOV.UK — User Research.
2. GOV.UK — Planning User Research.
3. AAPOR — Best Practices for Survey Research.
4. CONSORT 2025 — Updated Reporting Guideline.
5. CONSORT 2025 — Explanation and Elaboration.
6. SPIRIT/CONSORT — Trial Protocol and Statistical Analysis Plan Access.
7. WMA — Declaration of Helsinki, 2024.
8. ICMR — National Ethical Guidelines, including Social and Behavioural Research.
9. Statistical Challenges in Online Controlled Experiments.
10. GOV.UK — In-depth Interviews.
11. Defra — User Research Methods.
24. Prompt 31 completion status
PROMPT 31 — COMPLETED
Research Methodology, Experimental Design, Data Collection and Evidence-Based Product Validation
Deliverable	Status
Research methodology	Defined
Qualitative research	Reviewed
Quantitative research	Reviewed
Mixed-method research	Reviewed
Hypothesis formation	Defined
Sampling and recruitment	Reviewed
Sample-size considerations	Defined
Interviews and focus groups	Reviewed
Surveys and observation	Reviewed
Experimental design	Reviewed
Randomisation and controls	Reviewed
Quasi-experimental design	Reviewed
A/B testing	Reviewed
Causal inference and confounding	Reviewed
Statistical inference	Reviewed
Longitudinal research	Reviewed
Product analytics	Proposed
Reproducibility and evidence quality	Defined
Human-participant ethics	Reviewed
Ten-pillar research mapping	Completed
Research governance	Proposed
Experiments and research roadmap	Defined
Decisions and research gaps	Documented
Risk register	Defined
Scientific approval: Pending

Product-owner approval: Pending

Pik-specific user research: Not conducted

Representative Indian user validation: Not conducted

Controlled product experiments: Not conducted

Longitudinal outcome validation: Not conducted

Ethics and privacy review: Required before applicable studies

MVP approval: Not granted

Application development: Not authorised
Final conclusion: Pik's product vision now has a proposed research methodology for testing its assumptions. The next requirement is to establish what is actually known about the people Pik intends to serve, which problems are sufficiently important, and which proposed capabilities deserve further investment.
Next — Stage 3, Prompt 32
Data Science, Statistics, Machine Learning and AI Research Foundations for Pik

Expected coverage:
- Data science research methodology.
- Statistical modelling and inference.
- Predictive versus explanatory modelling.
- Supervised, unsupervised and self-supervised learning.
- Classification, regression and clustering.
- Recommendation-system foundations.
- Ranking and retrieval.
- Feature engineering and feature leakage.
- Training, validation and test datasets.
- Model evaluation and calibration.
- Bias, fairness and robustness.
- Cold-start problems.
- Online versus offline evaluation.
- Causal machine learning.
- Personalisation and privacy.
- Generative AI evaluation.
- Model monitoring, drift and governance.
- Application across Pik AI, Pik Pulse and the other pillars.
No application code or interim master document will be created.

Next

Next
Worked for 1m 50s
STAGE 4 — USER EXPERIENCE AND INTERACTION DESIGN
