# PIK Research-to-Engineering Traceability Matrix (`ADR-040`)

> Connects `SRC-XXXX` (Sources) → `MOD-XXXX` (Math/Models) → `SUR-XXXX` / `EXP-XXXX` (Surveys/Experiments) → `F-XX` (Features) → Implementation & Tests.

| Research / Model ID | Source / Evidence Tier | Feature (`F-XX`) | Code & SQL Implementation | Validation / Guardrail |
| :--- | :--- | :--- | :--- | :--- |
| `SRC-0012`, `SRC-0018`, `MOD-0001` | 2024 ESM Primer; IPIP Public Domain (`Established`) | `F-06` | `AdaptiveQuestionnaireEngine.kt`, `0002_p1_mvp_core.sql` | Non-repeat $Q_i$; `GAP-001` avoids copyrighted HEXACO-PI-R |
| `SRC-0005`, `SRC-0009`, `MOD-0002`–`0004` | Montoya 2008; Joel 2020 PNAS (`Established`) | `F-07` | `DiscoveryPolicyFilter.kt`, `MutualMatchEvaluator.kt`, `discovery.mjs` | Missing data $\neq$ incompatibility; no single "success %" |
| `SRC-0003`, `SRC-0004`, `SRC-0021`, `MOD-0005` | Laurenceau 1998; Hinglish NLP limits (`Strong w/ boundaries`) | `F-14` (Non-AI) | `RelationshipAnalyticsEngine.kt` | Private balance shown ONLY to less-active participant; zero chat classifiers (`GAP-004`) |
| `SRC-0022` | Gift Behavioural Economics (`Established`) | `F-12` | `FinancialLedgerEngine.kt`, `GiftMemoryPolicy.kt`, `finance.mjs`, `0003` SQL | Exact `BigDecimal` / `NUMERIC(12,2)`; gifts $\neq$ debt |
| `SRC-0028` | 2024 SDT Meta-Analysis ($N=443{,}556$, `Established`) | `F-15` | `PromiseRecurrenceCalculator.kt`, `SoloModeHabitTracker.kt`, `promises.mjs` | Autonomy-preserving; zero punitive streak-loss |
| `SRC-0020` | India DPDP Act 2023 & Rule 10 (`Law`) | `F-05`, `F-29` | `AgeGateEvaluator.kt`, `FeatureEligibilityEvaluator.kt`, `eligibility.mjs` | Verifiable 18+ assurance `BLOCKED` on vendor (`GAP-002`) |
| `MOD-0008`, `MOD-0009` | Jaccard & weighted Celebration rankers (`Exploratory`) | `F-18` | `CelebrationCulturalFilter.kt`, `0008_eligibility_levels_experiences_testing.sql` | Personal belief never used for secret filtering |
| `MOD-0010` | UCB Contextual Bandit (`Emerging`) | `F-21` | `PikPulseRanker.kt`, `0004_p3_intelligence_pulse_admin.sql` | Pre-rank safety gate + `ANALYTICS_INSIGHTS` consent |
| `ADR-039` | Human-Operated Support Mandate | `F-28` | `HelpSupportScreen.kt`, `support.mjs`, `0007_customer_support.sql` | `support.test.mjs` (`16/16` Node suite); zero AI replies |
