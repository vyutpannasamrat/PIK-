# Volume II (Batch 4) — Cognitive Psychology, Memory, Attention, Learning & Decision Science

> **Engineering Objective**: Do NOT manipulate user decisions. Make Pik easier to understand, reduce unnecessary cognitive burden, support informed choices, and help users retain control.

---

## 1. Cognitive Architecture & Working Memory
- **Baddeley's Multicomponent Model (2012 review)**: Central executive, phonological loop, visuospatial sketchpad, episodic buffer.
- **Working-Memory Training Caution (2026 review)**: Transfer of brain-training tasks to broader cognitive abilities remains contested; Pik must never claim games/exercises increase general intelligence or working-memory capacity.
- **Onboarding & Cognitive Burden**: Long questionnaires, privacy settings, photos, and verification compete for working memory. Divide into coherent sections, save progress, explain unfamiliar terms, keep privacy explanations inline, and avoid redundant questions.

---

## 2. Attention, Notification Design & Signal Detection Theory
- **Attention Types**: Selective, sustained, divided, alternating, endogenous, exogenous, inhibitory control, attentional switching.
- **Notification Hierarchy**: Separate Critical Security, Direct Communication (user-controlled), Safety, Shared Commitment (agreed schedule), Social Update (adjustable frequency), Recommendation (low-pressure/optional), and Promotional (strict frequency cap). Support quiet hours and never imply obligation to reply immediately.
- **Signal Detection Theory (SDT)** for moderation & alerts:
  $$d' = Z(\text{Hit Rate}) - Z(\text{False Alarm Rate})$$
  Choose thresholds based on harm profile and human-review capacity, balancing missed harm (Miss) against false accusations (False Alarm).

---

## 3. Cognitive Load Theory & Adaptive Questionnaire UX
- **Paas, van Gog & Sweller (2010)** & **Chen, Paas & Sweller (2023)**: Task complexity depends on **element interactivity** given existing user knowledge.
- **Intrinsic Load** (complexity of the question/scale) vs. **Extraneous Load** (confusing navigation, repeated instructions, unclear labels, too many controls).
- **Adaptive Questionnaire Flow**: Explain purpose -> Ask one coherent question -> Clear options -> Record response & version -> Check sufficiency -> Relevant follow-up -> Summarise & allow review -> Save with consent.

---

## 4. Long-Term Memory & Memory Lane Architecture
- **Reconstructive Memory**: Human memory changes over time; a digital record (photo, timestamp, caption) is NOT equivalent to a person's memory or interpretation.
- **Memory Lane Record**: Separate `event_date` from upload date, `description`, `media_references`, `visibility`, `shared_confirmation` (boolean), and `user_reflection`.
- **Requirements**: Private or shared; each participant controls/can withdraw their own content; distinguish agreed vs. unconfirmed anniversaries; support export/deletion.

---

## 5. Learning Science & Habit vs. Skill
- **Retrieval Practice** & **Spaced Practice**: Effective for self-development/learning features, but no single universal spacing schedule fits all tasks.
- **Forgetting Models**: Exponential $R(t) = e^{-\lambda t}$ and power-law $R(t) = a(t+b)^{-c}$ are simplified approximations; adapt intervals from observed performance and feedback.
- **Habit $\neq$ Skill**: Opening an app daily (habit/streak) does not guarantee skill proficiency or personal growth.

---

## 6. Decision-Making Under Uncertainty
- **Expected Utility**: $EU = \sum_{i=1}^n p_i U(x_i)$ (normative baseline).
- **Prospect Theory (Kahneman & Tversky, 1979)**: Reference dependence, loss aversion, diminishing sensitivity, certainty/isolation effects, probability weighting $\pi(p_i)$:
  $$v(x) = \begin{cases} x^\alpha, & x \ge 0 \\ -\lambda(-x)^\beta, & x < 0 \end{cases}, \qquad V = \sum_i \pi(p_i) v(x_i)$$
  *Ethical Rule*: Use only to make financial splits, cancellation policies, and uncertain recommendations clearer — NEVER to manipulate spending, induce guilt, or trap users in relationships.
- **Bounded Rationality (Herbert Simon)**: Do not dump hundreds of candidates at once; explain trade-offs, support user filters and rejections, and never claim an "objectively perfect match."
- **Multi-Attribute Utility (Restaurants/Dates)**: $U(a) = \sum_{k=1}^m w_k u_k(a)$ with user-selected weights $w_k$, keeping hard constraints (dietary/budget/safety) strictly separate from preferences.

---

## 7. Heuristics & Cognitive Biases
- **Key Biases**: Availability, Representativeness, Anchoring, Confirmation bias, Negativity bias, Halo effect, Horn effect, Fundamental attribution error, Sunk-cost effect, Status quo bias, Framing effect, Mere-exposure effect.
- **Pik Rule**: Context-dependent research constructs, not user diagnoses. Never exploit framing, popularity counts, or sunk-cost pressure.

---

## 8. Social Comparison Theory & Self-Esteem
- **Gerber, Wheeler & Suls (2018)**: 60-year meta-analysis of social comparison.
- **Upward Social-Media Comparison Meta-Analysis**: 48 articles, $N = 7{,}679$, 118 effect sizes -> negative average effect on self-evaluation/affect ($g = -0.24$) across body image, well-being, mental health, and self-esteem.
- **Self-Esteem Longitudinal Meta-Analysis (2023)**: 43 samples, $N = 24{,}668$ -> reciprocal bottom-up and top-down effects across domains (including romantic relationships & social acceptance).
- **Pik Prohibitions**: No public popularity rankings, attractiveness rankings, competitive relationship scores, public rejection counts, artificial scarcity, or public gift/spending leaderboards.

---

## 9. Curiosity & Information-Seeking
- **Epistemic Curiosity (2025 reviews)**: Inverted-U relationship between knowledge and curiosity; unresolvable high-stakes gaps trigger anxiety/avoidance.
- **Curiosity Interventions (2023 meta-analysis)**: 41 RCTs, $N = 4{,}496$ -> $g = 0.57$.
- **State Curiosity & Recall (2026 meta-analysis)**: 47 studies -> $g = 0.44$ (task-specific recall), $g = 0.13$ (incidental recall).
- **Adaptive Question UX**: Explain relevance, allow skipping, avoid artificial mystery/pressure, stop when expected information gain is too small.

---

## 10. Habit Formation & Automaticity
- **Lally et al. (2010)**: 96 volunteers, 12 weeks (82 analysed), nonlinear automaticity modelling.
- **2024 Systematic Review & Meta-Analysis**: 20 studies, $N = 2{,}601$ -> medians 59–66 days, means 106–154 days, individual range **4 to 335 days** (debunks the "21 days" myth; high risk-of-bias noted).
- **Asymptotic Growth Model**: $H(t) = H_\infty(1 - e^{-kt})$ (illustrative only).
- **Pik Rules**: Cue selection, flexible scheduling, pause/restart; **no shaming, no artificial streak loss, no forced daily engagement**.

---

## 11. Mathematical Methods (Information Gain, Multi-Criteria & Survival)
- **Information Entropy & Gain**: $H(X) = -\sum_{i=1}^n p_i \log_2 p_i$, $IG(X;Y) = H(X) - H(X \mid Y)$.
- **Responsible Question Objective**:
  $$Q(q) = \alpha IG(q) - \beta B(q) - \gamma S(q) - \delta R(q)$$
  (balancing information gain $IG$ against user burden $B$, sensitivity cost $S$, and redundancy $R$).
- **Multi-Criteria Optimisation**: $\max_{\mathbf{x}} [f_1(\mathbf{x}), \dots, f_m(\mathbf{x})]$; hard constraints (blocks, age 18+, explicit boundaries) must NEVER be traded off against ranking scores.
- **Survival Analysis**: $S(t) = P(T > t)$, hazard $h(t) = \lim_{\Delta t \to 0} \frac{P(t \le T < t+\Delta t \mid T \ge t)}{\Delta t}$ with censoring; never use to declare a relationship is "likely to end."

---

## 12. Pik-Specific Cognitive & Decision Design
- **2PL IRT Model**: $P(X_{ij}=1 \mid \theta_i) = \frac{1}{1+\exp[-a_j(\theta_i - b_j)]}$ (polytomous/graded-response models required for ordered categorical items; never fit IRT to arbitrary uncalibrated items).
- **Recommendation Explanation**: State observable reasons (shared interests, distance, mode) and provide filter/hide controls — never *"psychologically destined to be compatible."*
- **5-Category Personalisation Data Separation**: Explicit preference (`"I enjoy trekking"`), Observed selection, Inferred preference (with uncertainty + provenance), Rejected inference (suppressed/corrected), Temporary context (scoped retention).

---

## 13. Proposed Experiment Programme (Not Yet Conducted)
8 proposed studies (`Questionnaire length`, `Cognitive load`, `Notification timing`, `Memory Lane`, `Learning reminders`, `Recommendation explanation`, `Social comparison`, `Habit tracking`) requiring pre-registration, sample-size calculation, missing-data plans, safety monitoring, and **independent consent from both members of any pair**.

---

## 14. Next Volume Queue (Social Psychology, Group Behaviour & Social Networks)
30 topics queued: Social identity, Self-categorisation, Group belonging/cohesion, Social norms, Conformity, Obedience, Social influence, Persuasion, Reciprocity, Social exchange, Equity, Cooperation, Competition, Altruism, Prosocial behaviour, Social capital, Homophily, Network formation/centrality, Community detection, Social contagion, Group polarisation, Intergroup conflict, Prejudice, Inclusion/exclusion, Social support networks, Online communities, Parasocial relationships, Digital social identity.
