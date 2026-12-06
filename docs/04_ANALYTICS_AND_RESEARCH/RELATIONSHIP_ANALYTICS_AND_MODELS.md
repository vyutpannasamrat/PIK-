# Pik Relationship Analytics, Mathematical Models & `Pik Pulse`

> **ADR-039 Compliance:** This document replaces the former `AI_MODELS.md`. All AI chatbots, AI companions, `Conversation Assistant`, and LLM/external AI provider integrations are **permanently excluded**. Deterministic Relationship Analytics (`F-14`, `RelationshipAnalyticsEngine`) and `Pik Pulse` (`F-21`, `PikPulseRanker`) are preserved as non-AI software components.

## 1. Non-AI Relationship Analytics (`F-14` / `RelationshipAnalyticsEngine`)
- **Modules (`AnalyticsModule`)**: `PROFILE_ANALYTICS`, `COMPATIBILITY`, `LOCAL_DISCOVERY`, `GIFT_MEMORY`, `CONNECTION_INSIGHTS`, `PERSONAL_GROWTH`, `SAFETY_RULES`.
- **Private Message Balance (`MOD-0005`)**: $P_A = \frac{M_A}{M_A + M_B} \times 100$ (1:1 text only, excludes reactions/groups). Shown **privately only to the less-active participant** (`buildPrivateMessageBalanceHint`), never as a public score or shaming tool.
- **Four Independent Profile Metrics**: *Profile Completeness*, *Evidence Confidence*, *Preference Stability*, *Profile Freshness*.
- **Temporal Preference Model**: Conflicting answers over time update preference history rather than flagging "dishonesty" (never a lie detector).

## 2. Mathematical Model Catalogue (`MOD-0001`–`MOD-0010`)
| ID | Formula / Method | Application | Guardrails & Edge Cases |
| :--- | :--- | :--- | :--- |
| `MOD-0001` | $Q_i = \alpha I_i + \beta R_i + \gamma U_i - \delta F_i - \lambda S_i$ | `F-06` Adaptive Question Selection | Never repeat answered $Q_i$; fallback on cold start |
| `MOD-0002` | $z_{ik} = (x_{ik}-\mu_k)/\sigma_k$; $d_{ij} = \sqrt{\sum(z_{ik}-z_{jk})^2}$ | `F-07` Standardized Trait Distance | Guard $\sigma_k=0$; requires language invariance (`GAP-003`) |
| `MOD-0003` | $\cos(\theta) = \frac{x_i \cdot x_j}{\|x_i\|\|x_j\|}$ | `F-07` Interest/Value Similarity | Guard $\|x\|=0 \implies 0.0$ |
| `MOD-0004` | $C(A,B) = \sum_{k=1}^n w_k s_k(A,B)$ | `F-07` Multi-Dimensional Compatibility | Safety/consent/intent = Hard Gate; missing data $\neq$ incompatibility |
| `MOD-0005` | $P_A = \frac{M_A}{M_A + M_B} \times 100$ | `F-14` Private Balance Hint | Guard $M_A+M_B=0$; private to less-active user only |
| `MOD-0006` | $Y_i = \beta_0 + \beta_A X_i + \beta_P X_j + \varepsilon_i$ (APIM) | Research / aggregate dyadic validation | Predictive, NOT causal (`SRC-0010`) |
| `MOD-0007` | $P(H\mid E) = \frac{P(E\mid H)P(H)}{P(E)}$ | Bayesian reliability/trust posterior | Clamp $[0.01, 0.99]$; never clinical diagnosis |
| `MOD-0008` | $F(A,B) = \frac{\|P_A \cap P_B\|}{\|P_A \cup P_B\|}$ | `F-18` Celebrations Jaccard Overlap | Guard empty union; never filter by `personal_belief` |
| `MOD-0009` | $S_o, R(d), A_r$ weighted linear rankers | `F-18` Outfits, Travel & Activities | Hard budget/safety filters applied before scoring |
| `MOD-0010` | UCB Bandit: $\text{score} + \alpha\sqrt{\ln(N)/(n_i+1)}$ | `F-21` `PikPulseRanker` (10 surfaces) | Pre-rank safety gate + `ANALYTICS_INSIGHTS` consent |
