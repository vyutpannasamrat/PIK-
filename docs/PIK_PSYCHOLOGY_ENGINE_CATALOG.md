# Pik Prema Ishq Kadal — Psychology Research Engine & 250-Concept Catalogue

> **Purpose**: Scientific library of 250 concepts, models, research methods, mathematical approaches, and engineering governance rules for how humans think, feel, decide, behave, communicate, form relationships, develop trust, experience conflict, change over time, and interact in groups.

---

## 1. Evidence Classification & Core Epistemic Rule

> **Foundational Principle**: *Systematically collect, evaluate and synthesise existing scientific evidence, then build models whose limitations are explicitly documented.*

Every concept or model in Pik MUST carry one of four evidence labels:
- **`Established`**: Substantial research tradition, established measurement approaches, or repeated empirical support (still does not mean every application is proven).
- **`Context-dependent`**: Useful findings, but effects vary by population, situation, measurement, and study design.
- **`Emerging`**: Active research, newer methods, or promising approaches needing stronger validation for specific product uses.
- **`Exploratory`**: Proposed model or engineering idea that Pik must test itself before treating as scientifically useful.

### Non-Deterministic Observation Rule
Pik must NEVER claim to know someone's true personality, emotional state, intentions, honesty, attachment style, or feelings from a few answers or messages. Produce evidence-based, uncertain observations that users can correct:
- **Never**: *"This person is losing interest in you."*
- **Always**: *"Your recent interactions have decreased compared with your usual pattern. There may be several explanations. Would you like to review this trend?"*

---

## 2. Structured Research Record Schema (`PIK-PSY-XXXX`)

Every theory or model promoted to active experimentation or production MUST have a structured record:

```yaml
research_id: PIK-PSY-0001
name: Example Psychological Model
domain: interpersonal_psychology
evidence_status:
  category: established # established | context_dependent | emerging | exploratory
  confidence: requires_review
  validation_status: not_validated_for_pik
research:
  primary_question: "What does this model attempt to explain?"
  secondary_questions:
    - "Under what circumstances does it apply?"
    - "What evidence could contradict it?"
  hypotheses: []
  underlying_mechanism: ""
  known_limitations: []
measurement:
  construct: ""
  instruments: []
  data_sources: []
  measurement_frequency: ""
  reliability_requirements: []
  validity_requirements: []
mathematical_model:
  method: ""
  variables: []
  assumptions: []
  estimation_method: ""
pik_application:
  relevant_features: []
  user_benefit: ""
  decision_supported: ""
  should_affect_matching: false
validation:
  research_design: ""
  sample_requirements: ""
  baseline_comparison: ""
  evaluation_metrics: []
  confounders: []
  replication_required: true
safety:
  informed_consent: true
  user_controls_required: true
  sensitive_data: false
  diagnostic_use: false
  limitations_disclosed: true
implementation:
  status: research
  owner: unassigned
  dependencies: []
  next_experiment: ""
```

---

## 3. Recommended Knowledge-Base Structure (`PIK_PSYCHOLOGY_ENGINE/`)

```text
PIK_PSYCHOLOGY_ENGINE/
├── 01_FOUNDATIONS/          # Cognitive, Emotional, Behavioural, Social, Developmental, Biological
├── 02_HUMAN_RELATIONSHIPS/  # Friendship, Love & Attraction, Trust & Intimacy, Communication, Conflict & Repair, Development
├── 03_SCIENTIFIC_MODELS/    # Established, Context_Dependent, Emerging, Exploratory
├── 04_MATHEMATICS_AND_STATISTICS/ # Psychometrics, Bayesian_Models, Causal_Inference, Time_Series, Network_Science, ML
├── 05_QUESTION_ENGINE/      # Question_Bank, Adaptive_Question_Selection, Question_Validation, Response_Bias
├── 06_RESEARCH_AND_EXPERIMENTS/   # Research_Registry, Hypothesis_Registry, Experiment_Protocols, Results, Failed_Hypotheses
└── 07_SAFETY_AND_VALIDATION/      # Scientific_Validity, Privacy_and_Consent, Bias_and_Fairness, Model_Release_Checklist
```

---

## 4. 250 Additional Psychology Concepts, Models & Research Directions

### 4.1 Human Thinking, Cognition & Reasoning (1–25)
1. **Dual-Process Theory** — Fast, intuitive vs. slower, analytical thinking.
2. **Cognitive Load Theory** — How working-memory demands affect comprehension and performance.
3. **Working Memory Model** — Temporary storage and manipulation of information during multitasking.
4. **Baddeley's Episodic Buffer** — Integrating multi-source information into a temporary representation.
5. **Cognitive Schema Theory** — Mental structures shaping first impressions and interpretation.
6. **Predictive Processing** — Perception as incoming information combined with prior expectations (*active theoretical research*).
7. **Bayesian Brain Hypothesis** — Probabilistic belief updating; modelling uncertainty rather than certainty.
8. **Cognitive Miser Theory** — Conserving mental effort via shortcuts.
9. **Bounded Rationality** — Decisions made under limited information, time, and cognitive resources.
10. **Satisficing** — Choosing "good enough" rather than optimal options.
11. **Heuristics and Biases Framework** — Systematic shortcuts and errors in human judgment.
12. **Availability Heuristic** — How easily recalled examples skew judgments.
13. **Representativeness Heuristic** — Judging by perceived similarity to a category.
14. **Anchoring Effect** — How initial information biases later estimates.
15. **Framing Effect** — How presentation changes decisions.
16. **Confirmation Bias** — Selective attention to belief-supporting evidence.
17. **Belief Perseverance** — Beliefs persisting after original evidence is discredited.
18. **Cognitive Dissonance Theory** — Discomfort from inconsistent beliefs, actions, or values.
19. **Self-Perception Theory** — Inferring attitudes by observing one's own behaviour.
20. **Attribution Theory** — Explaining causes of own and others' behaviour.
21. **Fundamental Attribution Error** — Overemphasizing personality, underemphasizing situation.
22. **Actor–Observer Asymmetry** — Explaining own behaviour situationally vs. others' dispositionally.
23. **Naïve Realism** — Assuming one's own perception is objective reality.
24. **Metacognition** — Monitoring and evaluating one's own thinking.
25. **Cognitive Flexibility** — Shifting perspectives, strategies, or mental rules.

### 4.2 Emotion, Mood & Emotional Regulation (26–50)
26. **James–Lange Theory** — Emotional experience related to perception of bodily changes.
27. **Cannon–Bard Theory** — Physiological responses and conscious emotions occurring in parallel.
28. **Schachter–Singer Two-Factor Theory** — Physiological arousal + cognitive interpretation.
29. **Lazarus Cognitive Appraisal Theory** — How event interpretations shape emotional responses.
30. **Gross Process Model of Emotion Regulation** — Situation selection, attention, reappraisal, response modulation.
31. **Emotion Regulation Flexibility** — Selecting strategies dynamically by context.
32. **Emotional Granularity** — Precision in distinguishing emotional states.
33. **Affect-as-Information Theory** — Using feelings as information in judgments.
34. **Core Affect Model** — Basic affect along valence and arousal.
35. **Circumplex Model of Affect** — Mapping emotions across pleasantness and activation.
36. **Broaden-and-Build Theory** — Positive emotions broadening thought and building resources.
37. **Mood Congruent Memory** — Current mood biasing memory accessibility.
38. **Mood-as-Input Hypothesis** — Using mood to decide whether to continue an activity.
39. **Emotional Contagion** — Emotional states spreading between people.
40. **Emotional Differentiation** — Distinguishing similar feelings (disappointment vs. frustration vs. sadness).
41. **Affective Forecasting** — Predicting future emotional reactions.
42. **Impact Bias** — Overestimating intensity or duration of future emotions.
43. **Hedonic Adaptation** — Emotional baselines adapting after positive/negative events.
44. **Emotional Inertia** — Persistence of an emotional state over time.
45. **Affective Variability** — Fluctuations in emotion across time.
46. **Emotional Reactivity** — Magnitude of emotional responses to events.
47. **Emotional Recovery Rate** — Speed of returning toward emotional baseline.
48. **Emotional Suppression** — Hiding or inhibiting outward emotional expression.
49. **Expressive Flexibility** — Adjusting emotional expression to the situation.
50. **Emotional Co-regulation** — How people mutually influence and regulate each other's emotional states.

### 4.3 Motivation, Goals & Human Needs (51–75)
51. **Self-Determination Theory** — Autonomy, competence, and relatedness as core needs.
52. **Expectancy–Value Theory** — Motivation via expected success and outcome value.
53. **Goal-Setting Theory** — Specificity, difficulty, and feedback driving performance.
54. **Regulatory Focus Theory** — Promotion-oriented vs. prevention-oriented motivation.
55. **Achievement Goal Theory** — Mastery goals vs. performance goals.
56. **Achievement Motivation Theory** — Achieving success vs. avoiding failure.
57. **Need for Cognition** — Enjoyment of effortful thinking.
58. **Need for Closure** — Preference for definite answers and low ambiguity.
59. **Need for Affiliation** — Motivation to establish and maintain social relationships.
60. **Need for Achievement** — Accomplishing challenging goals.
61. **Need for Power** — Influencing or controlling outcomes and social environments.
62. **Temporal Motivation Theory** — Motivation as expectancy, value, delay, and impulsiveness.
63. **Hyperbolic Discounting** — Disproportionate preference for immediate over delayed rewards.
64. **Present Bias** — Preference for immediate benefits over larger future benefits.
65. **Goal Gradient Effect** — Effort increasing as a goal nears completion.
66. **Implementation Intentions** — Specific if–then plans translating goals into action.
67. **Mental Contrasting** — Combining desired future imagery with current obstacles.
68. **Self-Efficacy Theory** — Beliefs about capability to perform specific actions.
69. **Learned Helplessness** — Reduced action after repeated uncontrollability.
70. **Psychological Reactance** — Resistance when freedom of choice feels threatened.
71. **Intrinsic and Extrinsic Motivation** — Inherent satisfaction vs. external outcomes.
72. **Motivational Interviewing Principles** — Collaborative exploration of ambivalence for self-directed change.
73. **Behavioural Activation** — Planned meaningful activity countering avoidance/inactivity.
74. **Self-Regulation Theory** — Monitoring, comparing, and adjusting behaviour toward goals.
75. **Goal Conflict Theory** — Competing goals interfering with each other.

### 4.4 Learning, Habits & Behaviour Change (76–100)
76. **Classical Conditioning** — Learned associations between stimuli.
77. **Operant Conditioning** — Consequences shaping future behaviour.
78. **Reinforcement Schedules** — Fixed vs. variable reward schedules.
79. **Social Cognitive Theory** — Reciprocal influence of individual, behaviour, and environment.
80. **Observational Learning** — Learning by watching others.
81. **Vicarious Reinforcement** — Learning from observing others' rewards/punishments.
82. **Latent Learning** — Learning not immediately expressed in behaviour.
83. **Cognitive Map Theory** — Internal spatial or conceptual representations.
84. **Spacing Effect** — Distributed practice improving retention.
85. **Testing Effect** — Retrieval strengthening later recall.
86. **Interleaving** — Mixing practice types.
87. **State-Dependent Learning** — Internal states influencing retrieval.
88. **Context-Dependent Memory** — Environmental context influencing recall.
89. **Habit Loop Model** — Cues, routines, and rewards.
90. **Habit Discontinuity Hypothesis** — Life transitions enabling habit change.
91. **Automaticity** — Behaviour becoming less dependent on conscious control.
92. **Behavioural Momentum** — Persistence under changing conditions.
93. **Extinction and Spontaneous Recovery** — Decline and reappearance of learned responses.
94. **Stimulus Generalisation** — Extending learned responses to similar situations.
95. **Stimulus Discrimination** — Distinguishing situations requiring different responses.
96. **Self-Monitoring** — Personal tracking to understand patterns.
97. **Commitment Devices** — Voluntary arrangements supporting follow-through.
98. **Nudge Theory** — Choice architecture influencing decisions without removing options.
99. **COM-B Model** — Capability, Opportunity, Motivation -> Behaviour.
100. **Behaviour Change Wheel** — Designing interventions around behaviour, functions, and policies.

### 4.5 Social Psychology & Group Behaviour (101–125)
101. **Social Identity Theory** — Group membership shaping identity and behaviour.
102. **Self-Categorisation Theory** — Categorizing self as individual vs. group member.
103. **Social Comparison Theory** — Evaluating self in relation to others.
104. **Reference Group Theory** — Groups shaping attitudes, standards, and decisions.
105. **Normative Social Influence** — Conformity driven by social acceptance.
106. **Informational Social Influence** — Conformity driven by belief others have useful info.
107. **Minority Influence** — Smaller groups changing majority attitudes.
108. **Group Polarisation** — Group discussion strengthening existing group tendencies.
109. **Groupthink** — Poor decisions from consensus pressure.
110. **Social Loafing** — Reduced individual effort in groups.
111. **Bystander Effect** — Presence of others affecting intervention.
112. **Diffusion of Responsibility** — Shared responsibility reducing individual action.
113. **Deindividuation** — Changes in self-awareness and behaviour in groups.
114. **Social Facilitation** — Presence of others affecting performance.
115. **Social Inhibition** — Being observed impairing performance.
116. **In-group and Out-group Bias** — Preferential treatment of perceived in-group members.
117. **Stereotype Content Model** — Social judgments along warmth and competence.
118. **System Justification Theory** — Defending existing social arrangements.
119. **Just-World Hypothesis** — Belief that outcomes are generally deserved/fair.
120. **Moral Foundations Theory** — Proposed dimensions underlying moral judgments.
121. **Pluralistic Ignorance** — Privately disagreeing while assuming others agree.
122. **False Consensus Effect** — Overestimating how widely one's opinions are shared.
123. **Spotlight Effect** — Overestimating how much others notice us.
124. **Impression Management** — Influencing impressions others form.
125. **Social Exchange Theory** — Relationships via perceived rewards, costs, and alternatives.

### 4.6 Friendship, Intimacy, Love & Interpersonal Dynamics (126–150)
126. **Interdependence Theory** — Each person's outcomes depending on the other's actions.
127. **Investment Model of Commitment** — Satisfaction, investments, and alternatives.
128. **Communal Relationship Theory** — Responding to needs vs. direct exchange.
129. **Equity Theory** — Perceived fairness in contributions and outcomes.
130. **Social Penetration Theory** — Closeness via reciprocal self-disclosure.
131. **Uncertainty Reduction Theory** — Seeking info when beginning relationships.
132. **Uncertainty Management Theory** — Responding to uncertainty in ongoing relationships.
133. **Relational Dialectics Theory** — Tensions (openness vs. privacy, independence vs. connection).
134. **Communication Privacy Management Theory** — Regulating access to private information.
135. **Interpersonal Process Model of Intimacy** — Disclosure + perceived responsiveness -> intimacy.
136. **Perceived Partner Responsiveness** — Feeling understood, validated, and cared for.
137. **Self-Expansion Model** — Close relationships expanding identity and experiences.
138. **Inclusion of Other in the Self** — Perceived overlap between self and other.
139. **Relationship Maintenance Theory** — Behaviours preserving relationships.
140. **Relational Maintenance Strategies** — Positivity, openness, assurances, social networks, shared tasks.
141. **Communal Strength** — Motivation to respond to another's needs.
142. **Perceived Responsiveness to Capitalisation** — Responses when someone shares positive news.
143. **Capitalisation Process** — Sharing positive experiences boosting relationship quality.
144. **Demand–Withdraw Pattern** — Recurring pressure and disengagement loops.
145. **Gottman Interaction Research** — Conflict patterns & repair (not deterministic).
146. **Conflict Resolution Styles** — Competing, accommodating, avoiding, compromising, collaborating.
147. **Conflict Repair Attempts** — Actions reducing tension and restoring communication.
148. **Forgiveness Models** — Cognitive, emotional, and behavioural forgiveness processes.
149. **Trust Repair Models** — Rebuilding trust after violations.
150. **Relational Resilience** — Adapting to stress, disagreement, and life changes.

### 4.7 Communication, Language & Non-Verbal Behaviour (151–170)
151. **Communication Accommodation Theory** — Adjusting communication styles in interaction.
152. **Speech Accommodation** — Convergence and divergence in speaking patterns.
153. **Coordinated Management of Meaning** — Jointly constructing meaning.
154. **Speech Act Theory** — Statements, promises, requests, declarations.
155. **Gricean Maxims** — Quantity, quality, relevance, manner.
156. **Pragmatics** — Context changing language meaning.
157. **Conversational Analysis** — Turn-taking, interruptions, pauses, repair.
158. **Discourse Analysis** — Language constructing meaning, identity, and relationships.
159. **Narrative Identity Theory** — Organising life experiences into personal stories.
160. **Linguistic Style Matching** — Function-word similarity between partners.
161. **Communication Apprehension** — Anxiety associated with communication.
162. **Assertiveness Theory** — Direct, respectful expression of needs and boundaries.
163. **Active Listening** — Behaviours communicating attention and understanding.
164. **Reflective Listening** — Paraphrasing and clarification to test understanding.
165. **Nonviolent Communication Framework** — Observations, feelings, needs, requests.
166. **Politeness Theory** — Face needs and social interaction strategies.
167. **Face Negotiation Theory** — Managing identity and conflict across cultures.
168. **Communication Competence** — Effectiveness and appropriateness.
169. **Miscommunication Repair** — Identifying and correcting misunderstandings.
170. **Digital Communication Cues** — Emojis, punctuation, timing, length (**ambiguous; never use as emotion detectors**).

### 4.8 Development, Identity, Values & Personality Beyond Standard Traits (171–190)
171. **Erikson's Psychosocial Development Theory** — Lifespan developmental challenges.
172. **Piaget's Cognitive Development Theory** — Developmental changes in reasoning.
173. **Vygotsky's Sociocultural Theory** — Social interaction and culture shaping learning.
174. **Bronfenbrenner's Ecological Systems Theory** — Family, community, institutions, culture.
175. **Life History Theory** — Environmental conditions and development/resource allocation.
176. **Possible Selves Theory** — Imagined future identities.
177. **Self-Discrepancy Theory** — Actual vs. ideal vs. ought selves.
178. **Identity Process Theory** — Maintaining and changing identity.
179. **Narrative Identity** — Constructing meaning through life stories.
180. **Personal Construct Theory** — Categories used to interpret self and others.
181. **Values Theory (Schwartz)** — Broad human values and motivational relationships.
182. **Moral Identity** — Centrality of moral characteristics to self-concept.
183. **Authenticity Models** — Alignment between behaviour, self-understanding, and values.
184. **Self-Complexity Theory** — Organising different aspects of identity.
185. **Identity Fusion** — Strong personal connection to a group.
186. **Psychological Entitlement** — Beliefs about deserving favourable treatment.
187. **Need for Uniqueness** — Motivation to be distinct from others.
188. **Need to Belong** — Fundamental motivation for stable social connection.
189. **Tolerance of Ambiguity** — Comfort with uncertain/incomplete information.
190. **Psychological Flexibility** — Adapting behaviour while guided by values.

### 4.9 Stress, Coping, Well-Being & Psychological Health (191–210)
191. **Transactional Model of Stress and Coping** — Appraisal and coping shaping stress responses.
192. **Allostatic Load** — Cumulative physiological burden of chronic stress.
193. **General Adaptation Syndrome** — Historical model of physiological stress stages.
194. **Conservation of Resources Theory** — Stress from threatened or lost resources.
195. **Stress-and-Coping Framework** — Problem-focused vs. emotion-focused coping.
196. **Coping Flexibility** — Changing coping strategies across circumstances.
197. **Psychological Resilience Models** — Adaptation following adversity.
198. **Post-Traumatic Growth** — Reported positive changes after adversity (*not universal*).
199. **Psychological Well-Being Model (Ryff)** — Autonomy, purpose, growth, positive relations.
200. **PERMA Model** — Positive emotion, Engagement, Relationships, Meaning, Accomplishment.
201. **Subjective Well-Being** — Life satisfaction + positive/negative affect.
202. **Life Satisfaction Theory** — Global evaluations of life quality.
203. **Self-Compassion Model** — Self-kindness, common humanity, mindful awareness.
204. **Mindfulness Mechanisms** — Attention, awareness, non-reactivity.
205. **Acceptance and Commitment Processes** — Acceptance, defusion, values, committed action.
206. **Rumination Models** — Repetitive negatively focused thinking.
207. **Worry Models** — Repetitive future-oriented threat thinking.
208. **Intolerance of Uncertainty** — Difficulty managing uncertain outcomes.
209. **Psychological Safety** — Feeling safe to speak up, ask questions, admit mistakes.
210. **Loneliness Models** — Perceived social isolation vs. objective network size.

### 4.10 Mathematical, Computational & Advanced Research Models (211–250)
211. **Item Response Theory (IRT)** — Probability of response from latent trait and item parameters.
212. **Rasch Measurement Model** — Person trait levels and item difficulty on a common scale.
213. **Computerised Adaptive Testing (CAT)** — Selecting next item from previous responses.
214. **Multidimensional IRT** — Modelling several latent traits simultaneously.
215. **Differential Item Functioning (DIF)** — Testing item bias across groups.
216. **Measurement Invariance** — Comparable construct measurement across groups or time.
217. **Generalizability Theory** — Separating variance from items, raters, and occasions.
218. **Latent Class Analysis** — Unobserved categorical groups from response patterns.
219. **Latent Profile Analysis** — Groups with different continuous profiles.
220. **Mixture Modelling** — Combining latent groups and continuous variation.
221. **Multitrait–Multimethod Model** — Separating construct variance from method effects.
222. **Confirmatory Factor Analysis** — Testing proposed latent-factor structures.
223. **Exploratory Structural Equation Modelling** — Exploratory factor flexibility + SEM.
224. **Bayesian Measurement Models** — Estimating latent traits with distributions and priors.
225. **Multilevel Structural Equation Modelling** — Individual, group, and time levels.
226. **Hidden Markov Models** — Inferring changing hidden states from observed sequences.
227. **State-Space Models** — Estimating changing psychological states from noisy observations.
228. **Survival Analysis** — Time until an event (inactivity, churn, discontinuation).
229. **Event History Analysis** — Timing and sequence of life/relationship events.
230. **Sequence Analysis** — Patterns in ordered events or behaviours.
231. **Point Process Models** — Timing of events such as messages or interactions.
232. **Temporal Network Analysis** — How social connections change over time.
233. **Relational Event Models** — Who interacts with whom, when, and under what conditions.
234. **Social Network Analysis** — Centrality, clustering, communities, network structure.
235. **Exponential Random Graph Models (ERGMs)** — Probability of observed network structures.
236. **Stochastic Actor-Oriented Models** — Co-evolution of network and behaviour.
237. **Causal Mediation Analysis** — Testing intermediate causal pathways.
238. **Causal Inference with DAGs** — Making causal assumptions explicit.
239. **Propensity Score Methods** — Addressing measured confounding in observational data.
240. **Target Trial Emulation** — Structuring observational studies like randomized trials.
241. **Causal Forests** — Heterogeneous treatment effects across individuals/groups.
242. **Difference-in-Differences** — Comparing changes across treatment and comparison groups.
243. **Regression Discontinuity Design** — Threshold-based causal estimation.
244. **Interrupted Time-Series Analysis** — Trajectory changes after an intervention.
245. **Experience Sampling & EMA** — Repeated reports close to real-life experiences.
246. **Digital Phenotyping** — Behavioural traces (**highly sensitive; strict consent required**).
247. **Federated Learning** — Training across devices without centralizing raw data.
248. **Differential Privacy** — Limiting how much an analysis reveals about any individual.
249. **Explainable AI for Psychological Prediction** — Auditable, challengeable outputs.
250. **Causal Discovery & Agent-Based Modelling** — Assumption-dependent exploration (**not proof of real-world mechanisms**).

---

## 5. Evidence-Tier Classification Summary

- **Established**: Big Five & HEXACO, Classical/Operant Conditioning, Cognitive Biases & Decision Research, Self-Determination Theory, Social Identity & Comparison, Psychometrics/Factor Analysis/IRT, Experimental & Longitudinal Research, Social Network Analysis.
- **Context-dependent**: Attachment dimensions, Relationship satisfaction predictors, Linguistic style matching, Communication reciprocity, Emotional contagion, Personality similarity, Relationship maintenance patterns, Digital interaction signals.
- **Emerging**: Digital phenotyping, Dynamic psychological networks, State-space psychological models, Just-in-time adaptive interventions, Computational phenotyping, Causal discovery, Personalised RL models, Multimodal behavioural modelling.
- **Exploratory (Pik Hypotheses)**: Personalised friendship-development models, Mutual relationship-readiness models, Connection stability indicators, Information-gain adaptive question selection, Mutual commitment progression, Personalised communication-support recommendations, Uncertainty-aware compatibility explanations.

---

## 6. Core Product Research Questions (15 Domains)

1. **Personality**: Does self-description match repeated self-reported behaviour?
2. **Emotional patterns**: Which situations are associated with changes in emotional state?
3. **Friendship**: What predicts the development of a stable friendship?
4. **Attraction**: How do attraction, familiarity, and perceived similarity interact?
5. **Trust**: Which behaviours contribute to trust formation and trust repair?
6. **Communication**: Which communication patterns are associated with feeling understood?
7. **Conflict**: Which conflict-resolution approaches yield better reported outcomes?
8. **Compatibility**: Which combinations of values, boundaries, and lifestyle matter per person?
9. **Loneliness**: Does perceived loneliness differ from objective social-network size?
10. **Motivation**: Which factors help a person follow through on shared commitments?
11. **Change**: How do preferences and personal goals change over months or years?
12. **Social networks**: How do friendship groups, communities, and mutual connections evolve?
13. **Digital behaviour**: Which digital interaction patterns are meaningful vs. misleading?
14. **Well-being**: Which voluntary activities improve self-reported well-being?
15. **Relationship development**: Which milestones are meaningful to both people rather than imposed by an algorithm?
