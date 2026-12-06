# Volume II — Personality, Emotion, Motivation, Trust, Cognition & Social Connection

> **Central Principle**: Model preferences and experiences; never claim to know a person's inner state. Keep **psychological constructs** (research concepts), **questionnaire scores** (measurements), and **platform events** (observations) strictly distinguishable.

---

## 1. Personality Psychology & Individual Differences

### 1.1 Five-Factor Model (Big Five) & BFI-2 Facets
- Five broad domains: **Openness to Experience**, **Conscientiousness**, **Extraversion**, **Agreeableness**, **Negative Emotionality / Neuroticism**.
- **Soto & John (2017, BFI-2)**: Hierarchical 15-facet model (3 facets per domain: e.g., Openness -> Intellectual Curiosity, Aesthetic Sensitivity, Creative Imagination; Conscientiousness -> Organization, Productiveness, Responsibility; Extraversion -> Sociability, Assertiveness, Energy Level; Agreeableness -> Compassion, Respectfulness, Trust; Negative Emotionality -> Anxiety, Depression, Emotional Volatility).
- **Context-Specific Preferences**: Facets are more specific but more vulnerable to measurement error and context effects; Pik must support context-specific preferences rather than assuming one score applies uniformly.

### 1.2 HEXACO & Stability/Change
- **Zettler et al. (2020)**: Meta-analysis of 426 meta-analyses, 436 samples, 3,893 effect sizes; Honesty–Humility uniquely relates to exploitation/fairness. **Rule**: Never combine Big Five and HEXACO items into an invented hybrid score.
- **Bleidorn et al. (2022)**: 189 rank-order studies ($N = 178{,}503$) & 276 mean-level studies ($N = 242{,}542$) — rank-order stability plateaus in young adulthood (little increase after age 25), while mean-level trait changes occur across the lifespan.
- **Rule**: Raw change $\Delta X_{ik} = X_{ik,t_2} - X_{ik,t_1}$ is not automatically genuine personality change; store assessment versions/dates, preserve history, show uncertainty, and allow user correction.

### 1.3 Cross-Cultural & Indian-Language Validation
- **2025 Scoping Review**: Found Kannada BFI-2 unsuitable for use in an Indian sample; earlier Chinese/Greek/US studies showed configural invariance but failed metric and scalar invariance.
- **10-Step Mandatory Validation Procedure**: (1) Select instrument -> (2) Verify licence/scoring -> (3) Translate & independent review -> (4) Cognitive interviews -> (5) Pilot -> (6) Factor structure -> (7) Reliability -> (8) Convergent/discriminant validity -> (9) Measurement invariance -> (10) Document population/language limits.
- **IPIP (2026 Guide)**: 3,000+ items, 250+ scales — it is an item pool, not one single test; always specify exact scale, scoring, and citation.

---

## 2. Emotion Science & Regulation
- **Gross Process Model**: Situation selection, situation modification, attentional deployment, cognitive change (reappraisal), response modulation (suppression).
- **Suppression vs. Expression**: 4 ESM/longitudinal studies + meta-analyses ($|r| = .12$ to $.33$) showed suppression and expression are distinct; higher suppression predicted lower relationship satisfaction in those samples (context-bound, not deterministic).
- **Dyadic Emotion Regulation (Arican-Dinc & Gable, 2025/2026)**: Annual Review of Psychology framework integrating affect-improving and affect-worsening interpersonal processes (comforting, joint reframing, validation vs. escalating distress/avoidance).

---

## 3. Motivation & Self-Determination Theory (SDT)
- **Three Basic Needs**: **Autonomy** (choice/volition), **Competence** (effectiveness), **Relatedness** (genuine connection).
- **2024 Meta-Analysis**: 4,561 effect sizes, 881 samples, $N = 443{,}556$ — interpersonal need support strongly linked to need satisfaction and subjective well-being across cultures.
- **SDT Product Anti-Patterns (Prohibited in Pik)**: Shaming streaks for missed days, forced daily check-ins, artificial reply urgency, pressure to self-disclose, public relationship rankings, rewards for unwanted messaging, or automatic escalation from friendship to dating.

---

## 4. Loneliness, Social Isolation & Belonging
- **Loneliness** (subjective perceived gap) $\neq$ **Social Isolation** (objective limited network).
- **Wang et al. (2023)**: 90 prospective cohorts ($N = 2{,}205{,}199$) — pooled mortality estimates 1.32 (social isolation) and 1.14 (loneliness), observational only. **Holt-Lunstad et al. (2010)**: 148 studies ($N = 308{,}849$).
- **Pik Rule**: Never equate connection count with well-being or tell a user they are lonely based on platform metrics.

---

## 5. Trust Psychology
- **Bayliss (2025, COSMIN Systematic Review)**: 35 records, 25 general trust measures, 8 meeting all COSMIN reliability/validity criteria.
- **Mayer, Davis & Schoorman (1995)**: Organizational trust model (Ability, Benevolence, Integrity + Propensity to Trust + Risk) — conceptual reference only, not a validated romantic score.
- **Pik Rule**: Fast replies, frequent messages, password/location sharing, expensive gifts, and similarity scores are **NOT** proof of trustworthiness. Build Trust Intelligence on user reports, confirmed agreements, explicit boundaries, verified events, and dispute/appeal workflows.

---

## 6. Empathy, Perspective-Taking & Social Cognition
- Distinguish Cognitive Empathy, Affective Empathy, **Empathic Concern**, **Personal Distress**, Empathic Accuracy, Perspective-Taking, and Compassion.
- **Sened et al. (2017)**: 21 studies ($N = 2{,}739$) — empathic accuracy & satisfaction $r = 0.134$ (stronger for negative emotions).
- **Cahill et al. (2020)**: 20 samples, 18 studies ($N = 4{,}678$) — trait perspective-taking & romantic satisfaction $r = 0.21$.
- **Pik Rule**: Help users distinguish observed facts (*"no reply yet"*) from interpretations (*"may be busy"* vs. unsupported *"no longer cares"*).

---

## 7. Goal-Setting, Implementation Intentions & Math Foundations
- **Gollwitzer & Sheeran (2006)**: 94 independent tests — implementation intentions (*"If situation Y, then action X"*) showed medium-to-large effect $d = 0.65$ on goal attainment.
- **Harkin et al. (2016)**: 138 RCTs ($N = 19{,}951$) on goal-progress monitoring.
- **Goal Data Model**: $G_i \rightarrow \{A_{it}, M_{it}, B_{it}, R_{it}\}$ (never turn goal progress ratios into a "50% healthy relationship" score).
- **Core Formulas**: Pearson $r$, sample variance $s^2$ & SD $s$, Cohen's $d$, latent factor model $\mathbf{x} = \Lambda\mathbf{f} + \boldsymbol{\epsilon}$, Bayesian updating $P(H \mid E) = \frac{P(E \mid H)P(H)}{P(E)}$, Classical Test Theory $X = T + E$ & reliability $\rho_{XX'} = \frac{\operatorname{Var}(T)}{\operatorname{Var}(X)}$.

---

## 8. Implementation Architecture (Construct Registry & Conceptual DDL)
- **Three Distinct Information Classes**: (1) Observed platform fact, (2) User-reported experience, (3) Model inference — never merged into one "relationship truth".
- **Conceptual PostgreSQL Tables**:
  - `psychological_constructs (construct_id UUID PK, construct_key UNIQUE, definition, sensitivity_level, measurement_status, created_at TIMESTAMPTZ)`
  - `instruments (instrument_id UUID PK, instrument_key, version, language_code, licence_reference, scoring_reference, validation_population, validation_status, UNIQUE(instrument_key, version, language_code))`
  - `assessments (assessment_id UUID PK, user_id UUID, instrument_id UUID FK, completed_at TIMESTAMPTZ, consent_record_id UUID, visibility_scope, status)`
  - `assessment_scores (score_id UUID PK, assessment_id UUID FK, construct_id UUID FK, score_value NUMERIC, uncertainty_value NUMERIC, scoring_version, created_at TIMESTAMPTZ)`

---

## 9. Next Volume Queue (Cognition, Learning & Decision Science)
20 topics queued: Attention, Working/Long-Term Memory, Cognitive Load, Cognitive Development, Executive Functions, Decision-Making Under Uncertainty, Prospect Theory, Heuristics/Biases, Social Comparison, Self-Concept/Identity, Self-Esteem/Self-Efficacy, Attribution/Causal Reasoning, Cognitive Dissonance, Mental Models, Habit Formation, Reinforcement/Human Learning, Curiosity/Information-Seeking, Persuasion/Attitude Change, Risk Perception, Moral Judgement & Social Decision-Making.
