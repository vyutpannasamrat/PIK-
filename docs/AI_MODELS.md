# Pik Prema Ishq Kadal — Deterministic Analytics & Compatibility Models *(AI Chatbots/LLMs Superseded by ADR-039)*

> **ADR-039 Notice (2026-12-06):** All AI chatbot, AI assistant, AI companion, `Conversation Assistant`, and LLM/external AI provider sections in this document are **SUPERSEDED AND REMOVED**. Deterministic psychometric, compatibility, and relationship analytics formulas below remain active under `F-14` (`RelationshipAnalyticsEngine`). Customer support is 100% human-operated (`F-28`, [PIK_CUSTOMER_SUPPORT_ARCHITECTURE.md](PIK_CUSTOMER_SUPPORT_ARCHITECTURE.md)).
>
> See also [SCIENTIFIC_FRAMEWORKS.md](SCIENTIFIC_FRAMEWORKS.md) for the Top 100 psychometric/relational frameworks, mathematical core (z-scores, Euclidean vs. cosine similarity, Bayesian belief updating, behavioral network model), 100-question compatibility bank, behavioral pattern library, and decision hierarchy, and [PIK_PULSE_RECOMMENDATION_ENGINE.md](PIK_PULSE_RECOMMENDATION_ENGINE.md) for the unified 10-algorithm **Pik Pulse** ranking & recommendation infrastructure.

## 1. Pik AI Orchestrator
Do NOT build one monolithic chatbot. Route requests through the **Pik AI Orchestrator** to independent, well-defined intelligence modules:
- **Profile Intelligence** (Adaptive questionnaire, confidence, contradiction/evolution)
- **Compatibility Engine** (Multi-dimensional scoring & ranking)
- **Conversation Assistant** (3 topic starters from permitted context)
- **Local Discovery** (Food, movies, local trending topics)
- **Gift Intelligence** (Gift recommendations + Gift Memory)
- **Connection Insights** (Message balance, response-time distributions, connection-health trends)
- **Personal Growth** (Goals, routines, shared activities)
- **Safety Assistance** (Spam detection, image moderation, safety classification)

### Mandatory AI Infrastructure & Ethics Controls
- Every AI feature requires: input validation, explicit data permissions, model versioning, prompt versioning, token budgets, rate limits, caching, fallback responses, error handling, latency monitoring, evaluation datasets, and **human review** for high-impact moderation decisions.
- **Privacy**: Never send all chat histories, private financial records, or private answers to an external AI model by default. Use minimal context and separate explicit user consent.
- **No Surveillance / No Psychological Diagnosis**: Never silently infer cheating, emotional unavailability, dishonesty, or psychological conditions. Keep predictions explainable, revisable, and appropriately uncertain.

---

## 2. Adaptive Questionnaire Engine

### 2.1 Question Metadata Schema
```json
{
  "question_id": "Q_1042",
  "category": "lifestyle",
  "subcategory": "social_energy",
  "question_type": "multiple_choice",
  "difficulty": 2,
  "sensitivity": "low",
  "estimated_duration": 10,
  "tags": ["social", "weekends"],
  "requires_previous_answer": false,
  "version": 1
}
```

### 2.2 Selection Algorithm
$$Q_i = \alpha I_i + \beta R_i + \gamma U_i - \delta F_i - \lambda S_i$$
- $I_i$: Expected information gain
- $R_i$: Relevance to current objective
- $U_i$: Uncertainty in the user's profile
- $F_i$: Question fatigue
- $S_i$: Sensitivity cost (respects relationship stage & user consent)

Moves progressively from broad preferences to detailed interests (e.g., travelling -> mountains vs beaches -> solo vs group -> planned vs spontaneous -> budget -> adventure vs relaxation).

---

## 3. Profile Evolution & Contradiction Engine

### 3.1 Four Independent Measurements (Not One Score)
1. **Profile Completeness**: How much information is available.
2. **Evidence Confidence**: How strong the supporting evidence is.
3. **Preference Stability**: How consistently preferences appear over time.
4. **Profile Freshness**: How recently information was confirmed.

### 3.2 Temporal Preference Model (Contradiction Engine)
When new behavior or answers conflict with older answers (e.g., "I hate travelling" -> later selects adventure trips):
- Do NOT label it dishonesty.
- Check question semantic equivalence, evaluate preference change over time, ask for clarification when useful, update evidence history, and preserve historical records.

### 3.3 Personal Knowledge Graph
Structured graph per user linking `USER_PROFILE` -> categories (`Travel`, `Food`, `Entertainment`) -> specific nodes (`Mountains`, `Trekking`, `Italian`, `Street food`, `Thrillers`, `Gaming`), each carrying `evidence`, `confidence`, `source`, `timestamps`, and cross-interest relationships.

---

## 4. Compatibility, Matching & 3-Mode Discovery

### 4.1 Multi-Dimensional Compatibility
$$C(A,B) = \sum_{i=1}^{n} w_i s_i(A,B)$$
Dimensions: **Shared interests**, **Personality preferences**, **Communication**, **Values**, **Lifestyle**, **Entertainment**, **Food**, **Goals**, **Location**, **Intent**.
- **Hard Filters**: Explicitly incompatible intentions and age/safety rules act as hard filters.
- **Missing Data**: Missing data must NEVER be treated as incompatibility.
- **Privacy**: Do not expose sensitive answers through matching explanations. Never present a score as a prediction of relationship success.

### 4.2 Discovery Pipeline & Separate Policies
**Friends**, **Dating**, and **Casual/Interests** are three distinct recommendation policies:
1. Check requesting user's eligibility & age/intent filters (and pause external discovery if user has an active mutually confirmed exclusive Partner).
2. Apply block and safety filters.
3. Retrieve eligible candidates (cursor-paginated, PostGIS + pgvector/rules), supporting **profession-based discovery** (both same-profession and cross-profession) as well as hobby, lifestyle, and location preferences.
4. Calculate compatibility features & rank candidates (explainable rule-based ranking initially; ML after sufficient consented data).
5. Apply diversity and repetition controls.
6. Return paginated results and record user feedback.

---

## 5. Relationship Intelligence & Communication Analytics
- **Message Balance**: $P_A = \frac{M_A}{M_A + M_B} \times 100$ (exclude group messages, automated messages, and reactions; note that raw counts do not measure interest).
  - **Private Constructive Notification**: Exact counts over meaningful windows (e.g., *"for every 10 messages, you are replying or texting 5 or less"*) are shown **privately only to the less-active participant**, never as a public score or tool for shaming/pressuring.
- **Response-Time & Availability Engine**: Median, 75th/90th percentiles (never averages alone), time-of-day, weekday/weekend patterns, and **mutual overlapping availability hours** when both parties tend to be free and reply quickly.
- **Connection-Health Engine & Unread/Read Flags**: Multi-signal trend classification (`Developing`, `Consistent`, `More active`, `Less active`, `Insufficient data`) — never a single "love score". Tracks prolonged unread messages (hours/days) and **left-on-read** patterns as stronger "connection becoming loose" signals in private insights. Must have user opt-out controls.
- **Post-Relationship Preference Carry-Over**: When a relationship ends, interaction patterns and compatibility evolution refine the user's own profile preferences and future recommendations (with consent and privacy isolation; never as a psychological diagnosis or lie score).
- **Chat Recommendation Engine (Conversation Assistant & Conversation Rescue)**: Returns **3 topic suggestions** based on permitted context, shared interests, and approved local popular topics — never pressure tactics or manipulation.

---

## 6. Specialized Recommendation Engines
1. **Food & Restaurant**: Cuisines, voluntary allergies/dietary restrictions, budget, distance, availability, ratings, feedback, both participants' preferences -> 3 suggestions with estimated spend, cuisine explanation, distance, directions, booking link (Google Maps Platform / places provider).
2. **Movie**: Metadata provider, genres, likes/dislikes, streaming availability, cinema location, release dates, shared compatibility + explanation.
3. **Gift (+ Gift Memory)**: Recipient interests, budget, occasion, preferred/avoided categories, previous gifts (**Gift Memory** prevents repeat recommendations), authorized delivery location.
4. **Local Trending Topics**: Approved public trend APIs, event calendars, public entertainment feeds, local cultural events, public news. Distinguish popularity from personal relevance; never scrape private social accounts or expose user location/chats.

---

## 7. Dyadic Relationship Dynamics Model (Offline / Evaluation Research — Lag-1 APIM)
For consented research and offline evaluation of daily dyadic signals (e.g., **Vibe Check** daily mood/stress vs. daily connection quality), use a **Bayesian Lag-1 Actor-Partner Interdependence Model (APIM)** rather than naive correlations:

$$Y_{A,t} = \alpha_A + \rho_A Y_{A,t-1} + a_A X_{A,t-1} + p_{BA} X_{B,t-1} + \varepsilon_{A,t}$$
$$Y_{B,t} = \alpha_B + \rho_B Y_{B,t-1} + a_B X_{B,t-1} + p_{AB} X_{A,t-1} + \varepsilon_{B,t}$$

### Key Modeling & Data-Hygiene Rules
- **Exact `day - 1` Lagging**: Compute lags within `(couple_id, person)` only when `day - lag(day, 1) == 1`; never bridge missing diary days with older observations.
- **Within-Person Centering**: Prefer $X_{it}^* = X_{it} - \bar{X}_i$ to separate a person's stable baseline from day-to-day fluctuations.
- **Model Variants (`brms`)**:
  - **Baseline Lag-1 APIM**: `connection ~ connection_lag1 + stress_lag1 + partner_stress_lag1 + (1 | couple_id)`
  - **Same-Day + Lag-1**: Add contemporaneous `stress` and `partner_stress` alongside lagged terms.
  - **Random Slopes**: `(1 + partner_stress_lag1 | couple_id)` with `lkj(2)` correlation prior to allow partner-effect strength to vary across couples.
  - **Distinguishable Dyads**: Interact predictors with `person` when roles differ.
  - **Residual AR(1) Alternative**: Use `autocor = ~ ar(time = day, gr = person_within_couple, p = 1)` only when not already including `connection_lag1` in the mean structure.
- **Diagnostics**: Verify $\hat{R} \approx 1.00$, adequate `neff_ratio`, mixing trace plots, no major divergent transitions, and `pp_check` density overlay.
- **Guardrail**: Use strictly for aggregated, consented evaluation and explainable trend insights—never as an automated psychological diagnosis or lie detector.
