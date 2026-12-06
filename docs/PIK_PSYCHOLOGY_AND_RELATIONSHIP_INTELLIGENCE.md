# Pik Prema Ishq Kadal — Psychology & Relationship Intelligence Specification

> **Purpose**: Engineering specification translating psychometric, attachment, dyadic, and computational behavioral research into six modular, consent-first, non-diagnostic systems for Pik. Complements [SCIENTIFIC_FRAMEWORKS.md](SCIENTIFIC_FRAMEWORKS.md), [AI_MODELS.md](AI_MODELS.md), [PIK_PSYCHOLOGY_ENGINE_CATALOG.md](PIK_PSYCHOLOGY_ENGINE_CATALOG.md), and [RESEARCH_300_TOPICS_AND_R_PLAYBOOK.md](RESEARCH_300_TOPICS_AND_R_PLAYBOOK.md).

---

## 1. Six Interconnected Systems (Never One Giant Psychology Score)

| # | System | Evidence Tier | Core Scope |
| :--- | :--- | :--- | :--- |
| **1** | **Pik Profile Intelligence** | Established research foundation | Big Five, HEXACO, attachment dimensions (anxiety/avoidance), values, interests, communication preferences, personality facets |
| **2** | **Pik Adaptive Question Engine** | Research-supported methods | EMA / experience sampling, adaptive questionnaires ($Q_i$), question fatigue management, repeated measurements, contextual follow-ups |
| **3** | **Pik Compatibility Engine** | Established + product validation | Reciprocal preferences, values alignment, trait profiles, interest similarity, relationship goals, mutual eligibility (hard safety/intent gates) |
| **4** | **Pik Connection Intelligence** | Advanced statistical modelling | APIM-inspired dyadic analysis, communication reciprocity, perceived responsiveness, conflict repair, co-regulation, longitudinal trends |
| **5** | **Pik Behaviour Dynamics** | Research-stage applications | Within-person idiographic networks, time-series analysis (DSEM/RI-CLPM), reinforcement-learning models, behavioural signatures, changing emotional states |
| **6** | **Pik Relationship Growth** | Practical relationship-support | Shared goals, emotional skills, reflection, commitments (`Promise Garden`), conflict-repair exercises (`Connection Repair`), friendship development, milestones |

---

## 2. Prioritized Research Methods (Beyond Static Questionnaires)

| Method | Engineering Application in Pik | Evidence Tier |
| :--- | :--- | :--- |
| **EMA / ESM** | Capture how connection, mood (`Vibe Check`), and responsiveness shift across everyday experiences | Research-supported |
| **DSEM** | Dynamic Structural Equation Modeling for time-dependent relationships between emotional states | Advanced statistical |
| **Idiographic Networks** | Model individual behavioural patterns ($\mathbf{x}_t = \mathbf{A}\mathbf{x}_{t-1} + \boldsymbol{\varepsilon}_t$) instead of imposing one universal model | Research-stage |
| **Interpersonal Circumplex** | Map warmth vs. hostility and dominance vs. submission in recurring social moves | Established |
| **Relational Turbulence Theory** | Support users navigating uncertainty during relationship transitions (e.g., `Crush -> Date -> Partner`) | Research-supported |
| **Perceived Partner Responsiveness** | Measure whether users feel heard, understood, validated, and cared for | Established |
| **Co-Regulation** | Reflect on how two people help each other recover from stressful interactions | Advanced statistical |
| **RI-CLPM** | Random-Intercept Cross-Lagged Panel Model to separate stable between-person traits from within-person change | Advanced statistical |
| **Reinforcement Learning** | Research how expectations update after repeated positive/negative experiences ($V_{t+1} = V_t + \alpha(R_t - V_t)$) | Research-stage |
| **Agent-Based Modelling** | Offline simulation of how discovery/recommendation rules affect ecosystem fairness and diversity | Offline simulation |

---

## 3. Non-Negotiable Scientific & Engineering Guardrails

1. **APIM is NOT an individual matchmaking formula**: APIM is a statistical framework for studying interdependent dyads across a dataset. Use it to study relationship dynamics and surface aggregated/consented insights — never to claim a specific couple is destined to succeed.
2. **Do NOT interpret response speed as affection**: Workload, sleep, time zones, and communication preferences are major confounders. Always surface overlapping availability and distribution percentiles (median, p75, p90) neutrally.
3. **Do NOT use facial expressions or language as lie detection**: Neither facial expression analysis nor NLP/LLM text analysis can reliably establish deception. Contradictions are modeled strictly as temporal preference evolution.
4. **Do NOT diagnose users**: Attachment dimensions, behavioral reflections, and caution patterns must NEVER become clinical diagnoses or rigid labels (e.g., never label someone "a narcissist" or "an avoidant").
5. **Do NOT secretly analyse private conversations**: Require explicit, revocable user consent and granular opt-in controls over which interaction data contributes to analytics.
6. **Do NOT turn compatibility into a single percentage**: Always present separate dimensions, missing information, and uncertainty intervals (e.g., `78/100 ± 12`) alongside a binary Safety/Consent gate ($S \in \{0,1\}$).

---

## 4. Architecture: Questionnaires, Event Schemas & Math

### 4.1 Questionnaire Architecture
- **Metadata-Driven Bank**: `question_id`, `category`, `subcategory`, `construct` (e.g., `big5_conscientiousness`, `hexaco_hh`, `attachment_anxiety`, `repair_capacity`), `sensitivity`, `fatigue_cost`, `version`, `psychometric_alpha`.
- **Adaptive Selection**: $Q_i = \alpha I_i + \beta R_i + \gamma U_i - \delta F_i - \lambda S_i$ (5–10 contextual prompts max per session; never interrogate).
- **Multi-Timepoint & Informant Support**: Track answer timestamps, test-retest reliability, and optional consented peer-informant signals separately from self-report.

### 4.2 Event Schemas (Consent-Gated)
- **Daily / Momentary Diary (`vibe_check_events`)**: `event_id`, `user_id`, `dyad_id`, `server_timestamp_utc`, `mood`, `stress`, `sleep_hours`, `felt_understood`, `felt_cared_for`, `consent_scope`.
- **Interaction Events (`interaction_events`)**: `interaction_id`, `dyad_id`, `initiator_id`, `interaction_type`, `perceived_responsiveness`, `conflict_occurred`, `repair_attempt`, `repair_success`, `boundary_respected`.
- **Communication Telemetry (`communication_events`)**: `MESSAGE_SENT`, `MESSAGE_DELIVERED`, `MESSAGE_READ`, `MESSAGE_REPLIED`, `CALL_STARTED`, `CALL_ENDED` (metadata only — no raw message body required for balance/latency metrics).

### 4.3 Mathematical Specifications (Summary)
- **Trait Standardization & Distance**: $z_{ik} = \frac{x_{ik}-\mu_k}{\sigma_k}$; Euclidean $d_{ij}$ for traits, Cosine similarity & Jaccard $J(x,y)$ for interests/values.
- **Two-Layer Compatibility**: Binary Safety Gate $S \in \{0,1\}$ -> Dynamic Compatibility $C_{ij} = \sum w_k s_{ijk}$ with uncertainty interval.
- **Within-Person Centering**: $X_{it}^* = X_{it} - \bar{X}_i$ (separating trait baseline from daily state).
- **Exact `day - 1` Lagging**: Never bridge missing diary days in time-series/APIM/DSEM pipelines.
- **Bayesian Belief Updating**: $P(H \mid E) = \frac{P(E \mid H)P(H)}{P(E)}$ for reliability/trust evidence over time.

---

## 5. Model-Selection Criteria, Validation & Dependencies

### 5.1 Model-Selection Criteria
- Prefer **interpretable models** (logistic regression, survival analysis, Bayesian hierarchical models, linear growth) over black-box predictors.
- Require **out-of-sample validation**, **Cronbach's $\alpha$ + test-retest + construct/predictive validity** for scales, and **counterfactual fairness audits** ($P(\hat{Y}=1 \mid X, G=g_1) = P(\hat{Y}=1 \mid X, G=g_2)$) before promoting any ranking/matching model.
- Research-stage models (Idiographic VAR, RL updates, Computational Phenotyping, Agent-Based Modelling) run **offline or behind explicit research opt-in flags** until validated on consented product data.

### 5.2 Implementation Dependencies
- **Android Modules**: `feature/intelligence`, `feature/onboarding`, `feature/discovery`, `feature/matching`, `feature/connection`, `feature/selfcare`, `feature/safety`, `core/core-analytics`.
- **Backend Modules**: `Questionnaire`, `Intelligence`, `Discovery`, `Matching`, `Connection`, `Safety`, plus Python/FastAPI ML service (`pgvector`, `scikit-learn`, `brms`/Bayesian offline evaluation).
- **Privacy & Consent**: Depends on `consent_records` and `profile_privacy_settings` in PostgreSQL; all analytics pipelines must check active consent before ingesting or scoring.
