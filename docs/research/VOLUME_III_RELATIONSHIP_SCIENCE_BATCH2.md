# Volume III — Relationship Science, Latent Constructs & Dyadic Evidence (Batch 2)

> **Batch Date**: 2026-12-04 · **Status**: `INITIAL_COVERAGE`

---

## 1. Latent Constructs vs. Observable Behaviour
Trust, loneliness, attachment anxiety, intimacy, perceived responsiveness, satisfaction, commitment, emotional security, perceived similarity, and belonging are **latent constructs**, never directly readable from a database:
$$X_{\text{observed}} = f(\theta, C, M, \varepsilon)$$
- $\theta$: underlying psychological construct · $C$: context · $M$: measurement method · $\varepsilon$: measurement error.
- **Engineering Consequence**: Keep measured facts, self-reported experiences, inferred patterns, and psychological interpretations in **strictly separate data categories**.

---

## 2. Core Domains & Empirical Evidence

### 2.1 Attachment Theory
- Two continuous dimensions: **Attachment Anxiety** ($A_i$) and **Attachment Avoidance** ($V_i$).
- Factor model: $\mathbf{x}_i = \Lambda \begin{bmatrix} A_i \\ V_i \end{bmatrix} + \boldsymbol{\varepsilon}_i$ (never treat single items as independent facts).
- **Meta-analyses**:
  - 73-study meta-analysis (118 samples, $N = 21{,}602$): both anxiety and avoidance associated with poorer relationship quality; anxiety linked more strongly to conflict, avoidance more strongly to lower satisfaction, connectedness, and support.
  - 2022 meta-analysis (224 studies, 245 samples, $N = 79{,}722$): moderate associations between adult attachment dimensions and mental-health indicators (population-level, not individual diagnosis).
- **Pik Rules**: Never label users "insecure/avoidant", diagnose disorders, infer attachment from typing/message frequency, or share attachment summaries without explicit permission.

### 2.2 Intimacy & Interpersonal Process Model (PPR)
- Intimacy develops via: (1) self-disclosure, (2) partner disclosure, (3) **perceived partner responsiveness (PPR)**.
- **Evidence**: Laurenceau, Barrett & Pietromonaco (1998) event-contingent diary studies (emotional disclosure > factual disclosure); 42-day daily-diary study of 96 married couples confirming PPR partially mediates disclosure -> daily intimacy.
- **Mediation Equations**:
  $$R_{it} = \alpha_0 + a D_{it} + u_i + \varepsilon_{it}, \qquad I_{it} = \beta_0 + c' D_{it} + b R_{it} + v_i + \eta_{it}, \qquad \text{Indirect} = a \times b$$
- **Pik Rule**: Never score intimacy by counting personal words or emotional vocabulary.

### 2.3 Similarity & Attraction
- **Meta-analysis**: Montoya, Horton & Kirchner (2008) — 460 effect sizes, 313 lab/field studies: attraction correlated with actual similarity ($r = .47$) and perceived similarity ($r = .39$), but actual similarity became non-significant in existing relationships after interaction, while perceived similarity persisted.
- **Scoping Review (2025)**: 339 articles on established romantic couples found mixed results, stronger for perceived than actual similarity.
- **Pik Rule**: Cosine similarity $\operatorname{sim}(\mathbf{x},\mathbf{y}) = \frac{\mathbf{x}\cdot\mathbf{y}}{\|\mathbf{x}\|\|\mathbf{y}\|}$ and weighted similarity $S_{ij}$ measure feature overlap only — not relationship destiny.

### 2.4 Commitment & Investment Model
- **Meta-analysis**: Le & Agnew (2003) — 52 studies, 60 samples, $N = 11{,}582$: Satisfaction ($S_i$), Alternatives ($A_i$), and Investments ($I_i$) accounted for nearly two-thirds of commitment variance ($C_i = \beta_0 + \beta_1 S_i - \beta_2 A_i + \beta_3 I_i + \varepsilon_i$).
- **Pik Rule**: Never infer commitment from money spent, gifts exchanged, or message counts. Keep financial ledgers separate from emotional commitment.

### 2.5 Friendship & Social Well-Being
- **Systematic Review (2023)**: 38 studies (2000–2019) — adult friendship quality and socialising positively associated with well-being (plus autonomy support, capitalization, perceived mattering).
- **Pik Rule**: Friendship is a first-class relationship mode, never a lesser tier of dating.

---

## 3. Critical AI Warning: Relationship Prediction Limits
- **Joel et al. (2020, PNAS)**: Machine learning across **43 longitudinal datasets** from 29 labs ($N = 11{,}196$ couples) found relationship-specific self-reports explained up to 45% of baseline satisfaction variance and up to 18% at study end, while **changes in relationship quality over time were largely unpredictable** from baseline self-reports.
- **Pik Rule**: Separate descriptive preferences, interest overlap, short-term activity patterns, and present self-reports from future relationship predictions. Never output *"They love you"*, *"They are losing interest"*, or *"This relationship will fail"*.

---

## 4. Dyadic Mathematics & Safe Communication Metrics
- **APIM (Cook & Kenny, 2005)**: $Y_A = \beta_{0A} + \beta_{1A} X_A + \beta_{2A} X_B + \varepsilon_A$ and $Y_B = \beta_{0B} + \beta_{1B} X_B + \beta_{2B} X_A + \varepsilon_B$ (predictive associations, not automatic causation).
- **Demand–Withdraw**: 74-study meta-analysis ($N = 14{,}255$) + 2.5-year longitudinal study ($N = 48$ couples). Never classify users as "demander" or "withdrawer" from message logs.
- **Safe Metrics**: Message share $M_A = \frac{N_A}{N_A+N_B}$ (0.70 = 70% of counted messages, NOT 70% more care); median reply latency $\widetilde{T} = \operatorname{median}(T_1,\dots,T_n)$ with window/exclusion transparency.

---

## 5. Cross-Cultural Measurement Invariance & Governance
- **Invariance Ladder**: $\text{Configural invariance} \rightarrow \text{Metric invariance} \rightarrow \text{Scalar invariance}$ required before comparing scores across languages/regions (e.g., Hindi, Telugu, Tamil, English).
- **Data Governance**: $\text{Permitted use} = \text{Collected data} \cap \text{Granted purpose} \cap \text{Valid consent} \cap \text{Retention period}$ (FAIR principles, separate transactional vs. analytical stores).
- **Relationship Progression**: $S_t \xrightarrow{\text{mutual confirmation}} S_{t+1}$; `Partner` != exclusivity without explicit mutual agreement.
