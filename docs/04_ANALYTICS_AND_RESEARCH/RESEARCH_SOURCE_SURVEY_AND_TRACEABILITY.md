# Pik Research Sources, Surveys, Experiments & Traceability

## 1. Research Source Registry (`SRC-0001`–`SRC-0074`)
- **`SRC-0001`–`0002`**: Attachment & relationship quality ($N=21{,}602$) and mental health ($N=79{,}722$) — *Strong with boundary conditions; non-diagnostic*.
- **`SRC-0003`–`0004`**: Intimacy & Perceived Partner Responsiveness diary studies — *Moderate / Strong*.
- **`SRC-0005`–`0006`**: Similarity & attraction meta-analysis (460 ES) & 2025 review — *Established / Mixed*.
- **`SRC-0007`**: Investment Model commitment meta-analysis ($N=11{,}582$) — *Established*.
- **`SRC-0008`, `0016`, `0030`**: Friendship quality, Hall time-investment, Holt-Lunstad ($N=308{,}849$) — *Moderate / Established*.
- **`SRC-0009`**: Joel et al. (2020, PNAS, 43 datasets, $N=11{,}196$) — *Established guardrail: longitudinal change largely unpredictable*.
- **`SRC-0010`–`0012`**: APIM, Demand-Withdraw (74 studies), 2024 ESM Primer — *Established / Context-dependent*.
- **`SRC-0013`–`0015`, `0026`**: Indian HEXACO/ECR-R/BFI validations & Kannada BFI-2 failure — *Context-dependent (`GAP-003`)*.
- **`SRC-0018`–`0019`**: IPIP Big Five (Public Domain) vs. HEXACO-PI-R (Commercial License Blocker `GAP-001`).
- **`SRC-0020`**: India DPDP Act 2023 & Rule 10 verifiable age assurance (`GAP-002`).
- **`SRC-0021`–`0022`**: Hinglish NLP limitations (`GAP-004`) & Gift Behavioural Economics (Gifts $\neq$ Debt).
- **`SRC-0023`–`0033` + `SRC-0034`–`0074`**: BFI-2, Zettler 2020, Bleidorn 2022, SDT ($N=443{,}556$), COSMIN Trust, Sened 2017, plus extended social/HCI/privacy corpus (`NOT_AUDITED` external dataset repos `REPO-01`–`07` per `GAP-005`).

## 2. Human Surveys & Experiments (`SUR-*`, `EXP-*`)
- `SUR-0001`: WHO Commission on Social Connection (2025) — global loneliness ~15.8%; 18–29: 17.4%.
- `SUR-0002`: Gen Digital / Norton (2024, $n=13{,}107$) — 59% India lifetime online dating usage.
- `SUR-0003`: *Dil, Dosti, Data 2* (May 2026, $n=3{,}072$) — 51% non-judgmental sharing; 70% unfollowed for well-being.
- `SUR-0004`: Juleo–YouGov (2024, $n>1{,}000$, 8 Indian metros) — genuineness, safety, fatigue concerns.
- `SUR-0005`: *"It follows you home"* (2025, qualitative, $n=22$) — gendered harassment & withdrawal.
- `EXP-0001`–`0003`: Adaptive Questionnaire Pool (`DESIGNED`), Cross-Language Invariance (`BLOCKED` / `GAP-003`), Internal Usability & Compatibility Experiments (`PLANNED FOR INTERNAL TESTING`).

## 3. Research-to-Engineering Traceability
| Research / Model | Feature | Code & SQL | Verification |
| :--- | :--- | :--- | :--- |
| `SRC-0012`, `0018`, `MOD-0001` | `F-06` | `AdaptiveQuestionnaireEngine.kt`, `0002` SQL | Kotlin unit test (`IMPLEMENTED_UNVERIFIED`) |
| `SRC-0005`, `0009`, `MOD-0002`–`0004` | `F-07` | `DiscoveryPolicyFilter.kt`, `discovery.mjs` | Node `VERIFIED`, Kotlin `IMPLEMENTED_UNVERIFIED` |
| `SRC-0003`, `0021`, `MOD-0005` | `F-14` | `RelationshipAnalyticsEngine.kt` | Kotlin unit test (`IMPLEMENTED_UNVERIFIED`) |
| `SRC-0022` | `F-12` | `FinancialLedgerEngine.kt`, `GiftMemoryPolicy.kt`, `finance.mjs` | Node `VERIFIED`, Kotlin `IMPLEMENTED_UNVERIFIED` |
| `SRC-0028` | `F-15` | `PromiseRecurrenceCalculator.kt`, `promises.mjs` | Node `VERIFIED`, Kotlin `IMPLEMENTED_UNVERIFIED` |
| `SRC-0020` | `F-05`, `F-29` | `AgeGateEvaluator.kt`, `FeatureEligibilityEvaluator.kt`, `eligibility.mjs` | Node `VERIFIED`; vendor `BLOCKED` |
| `MOD-0008`–`0010` | `F-18`, `F-19`, `F-21` | `CelebrationCulturalFilter.kt`, `PikPulseRanker.kt`, `experiences.mjs`, `0008` SQL | Node `VERIFIED`, Kotlin `IMPLEMENTED_UNVERIFIED` |
| `ADR-039` | `F-28` | `HelpSupportScreen.kt`, `support.mjs`, `0007` SQL | Node `VERIFIED`, Kotlin `IMPLEMENTED_UNVERIFIED` |
