# PIK PULSE — Unified Recommendation & Ranking Architecture

> **Architectural Principle**: Understand user preferences once in a shared data platform, maintain them responsibly with uncertainty/confidence, and serve **ten specialised surfaces** (`Pik Discover`, `Pik Feed`, `Pik Reels`, `Pik Stories`, `Pik Trends`, `Pik Match`, `Pik Chat IQ`, `Pik Explore`, `Pik Connection`, `Pik Grow`) — never build ten disconnected user profiles.

---

## 1. End-to-End Architecture & Real-Time Pipeline
```text
Android App -> Event Collection SDK -> Event Pipeline (PostgreSQL/Kafka) -> Feature Store + Social Graph
  -> Candidate Generation -> Hard Eligibility & Safety Filters -> Multi-Task Prediction -> Surface Ranking
  -> Diversity & Exploration (UCB) -> Recommendation API -> Impression & Feedback Logging
```
**Day-1 Rule**: Start with a modular monolith, PostgreSQL + `pgvector`, Redis, and a simple event pipeline; introduce Kafka, Spark, ClickHouse, OpenSearch, and dedicated Python/LightGBM/PyTorch inference services only as measured scale requires.

---

## 2. Ten Specialised Algorithms

| # | Algorithm / Surface | Technique & Core Formula | Key Guardrail |
| :--- | :--- | :--- | :--- |
| **1** | **User Intelligence** (`Pik Grow` / Shared Profile) | Dynamic feature vector $U$, content $C$, Cosine Similarity $\frac{U \cdot C}{\|U\|\|C\|}$ | Keep **Preference strength** separate from **Evidence confidence**; repeated behaviour $\neq$ "truth". |
| **2** | **People Discovery** (`Pik Discover` / `Pik Match`) | $S(A,B)=0.25I+0.15H+0.15V+0.15C+0.10L+0.10P+0.10D$; **Reciprocal** $R(A,B)=\sqrt{S(A,B)\times S(B,A)}$ + diversity | Two-sided intent compatibility is a hard filter; starting weights are hypotheses to calibrate. |
| **3** | **Feed Ranking** (`Pik Feed`) | $Score_{\text{feed}} = 3P(\text{open})+2P(\text{save})+2P(\text{share})+P(\text{comment})+P(\text{like})-3P(\text{hide})-5P(\text{report})$ | Ads separately labelled & governed by separate ranking policy. |
| **4** | **Short Video Ranking** (`Pik Reels`) | $WatchRate = \frac{WatchDuration}{VideoDuration}$; multi-task $Score_{\text{video}} = \sum w_k P(\text{pos}) - \sum w_m P(\text{neg})$ | Optimise meaningful satisfaction, not endless screen time; high watch rate $\neq$ enjoyment. |
| **5** | **Story Ranking** (`Pik Stories`) | $S_{\text{story}} = 0.35R + 0.25F + 0.20I + 0.10N + 0.10T$ | Always offer chronological view option. |
| **6** | **Trending Engine** (`Pik Trends`) | $TrendingScore = \frac{\text{Interactions}}{\text{Impressions}+\varepsilon}\log(1+\text{Interactions})e^{-\lambda t}$ | Minimum sample thresholds, bot filtering, location privacy, and moderation before surfacing. |
| **7** | **Chat Intelligence** (`Pik Chat IQ`) | Contextual retrieval returning **3 conversation topics** | Never read private messages without explicit consent. |
| **8** | **Connection Intelligence** (`Pik Connection`) | $Balance_A = \frac{Messages_A}{Messages_A+Messages_B}\times 100$, median latency, activity overlap | Descriptive only; never label someone a "bad friend" or "unfaithful". |
| **9** | **Activity Discovery** (`Pik Explore`) | $Score_{\text{activity}} = 0.25P + 0.20B + 0.15I + 0.15D + 0.10T + 0.15A$ | Check live hours/booking; use *both* participants' preferences for 2-person plans. |
| **10** | **Exploration Engine** (Cross-Surface) | Contextual Multi-Armed Bandit (UCB): $UCB_i = \hat{\mu}_i + c\sqrt{\frac{\ln N}{n_i}}$ | Prevents filter bubbles; users can opt out of personalisation. |

---

## 3. Evaluation Beyond Screen Time
Track: `Precision@K`, `Recall@K`, `NDCG@K`, `Coverage`, `Diversity`, `Calibration`, `Mutual acceptance`, `Meaningful interaction rate`, `Hide/report rate`, `Retention`, plus **subgroup fairness** and new-user/creator exposure.

---

## 4. Four-Phase Pik Pulse Roadmap
- **Phase 1 (Foundation)**: Event collection, user preference vectors, profile confidence model, interest taxonomy, rule-based recommendations, people discovery.
- **Phase 2 (Recommendation Engine)**: Feed ranking, story ranking, trending topics, chat suggestions, activity recommendations, feedback logging.
- **Phase 3 (Machine Learning)**: Collaborative filtering, Learning to Rank, embedding-based retrieval, multi-task video ranking, contextual bandits.
- **Phase 4 (Advanced Intelligence)**: Real-time personalisation, temporal behaviour models, two-sided matching optimisation, graph-based recommendations, continuous model evaluation.
