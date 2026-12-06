# PIK — Exhaustive Research-to-Product Extraction & Implementation Programme

> **Programme Rule (Section 10):** Never claim 100% completion while any discovered source remains unprocessed, and never mark an implementation `VERIFIED` without executed test evidence.

---

## Live Programme Dashboard (Section 10 — Reconciled Counts)

> **Counting Rule:** Primary research records (`82`) = `74` bibliographic source entries (`SRC-0001`–`0074`) + `5` external market/social surveys (`SUR-0001`–`0005`) + `3` planned internal experiments (`EXP-0001`–`0003`). External dataset repositories (`7`: `REPO-01`–`REPO-07`) are tracked separately (`NOT_AUDITED` for commercial licenses).
> **Extraction Depth Honesty:** All `74` `SRC-*` entries are currently at **`CATALOGUE_SUMMARY_ONLY`** (`BIBLIOGRAPHIC_SUMMARY_EXTRACTED`) — direct DOI resolution, abstract/full-text verification, and independent effect-size extraction remain pending (`GAP-007`).

| Metric | Count | Evidence / Location |
| :--- | :---: | :--- |
| **Primary research items discovered** | **82** | `74` `SRC-0001`–`0074` + `5` `SUR-0001`–`0005` + `3` `EXP-0001`–`0003` *(plus `7` external `REPO-01`–`07`)* |
| **Research items at summary/bibliographic level** | **82** | [research_source_catalogue.json](research_source_catalogue.json) (`74` `CATALOGUE_SUMMARY_ONLY`) + [RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md](RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md) (`8`) |
| **Full-text independently verified sources** | **0** | Pending `GAP-007` direct DOI resolution & full-text audit |
| **Applications identified (`APP-0001`–`0024`)** | **24** | `14` approved for spec + `5` needing evidence + `5` rejected |
| **Applications approved for specification** | **14** | `APP-0001`–`APP-0014` (`12` foundational/scaffolded, `2` `SPECIFIED_ONLY`) |
| **Applications requiring more evidence** | **5** | `APP-0015`–`APP-0019` (IRT/CAT, CFA/DIF, Bayesian/APIM, DSEM/Survival, ABM) |
| **Applications rejected with reasons** | **5** | `APP-0020`–`APP-0024` |
| **Foundational / scaffolded implementations (`IMPLEMENTED_UNVERIFIED`)** | **12** | `APP-0001`–`0011`, `APP-0013` *(Note: `AdaptiveQuestionnaireEngine` & `PikPulseRanker` are foundational heuristics, not full research models)* |
| **Backend contract implementations verified (`node --test`)** | **5** | `APP-0003`, `APP-0004`, `APP-0005`, `APP-0008`, `APP-0011` (`0` Android implementations verified locally until CI passes) |

---

## 1. Deliverables 1 & 2 — Complete Research Inventory & Individual Extraction Catalogue
- **Repo-Wide Discovery**: Inspected `186` tracked code/SQL/config files (`*.kt`, `*.kts`, `*.mjs`, `*.sql`, `*.json`, `*.yml`), `17` canonical docs in `docs/`, and git-archived `SRC-0001`–`SRC-0074`.
- **Individual Extraction**: Every one of the **74** `SRC-0001`–`SRC-0074` studies is individually extracted with title, authors/year, study design, population/sample, findings, limitations, evidence tier, licensing status, and PIK relevance in [research_source_catalogue.json](research_source_catalogue.json).

---

## 2. Deliverables 3, 4, 6 & 14 — Research-to-Application Matrix & Status

| App ID | Research Basis | 27-Category Domain | PIK Feature & Experience | Status | Verification |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `APP-0001` | `SRC-0012`, `0018`, `0038`, `0040`, `0046`, `0049` | Adaptive Questionnaires | `F-06` `AdaptiveQuestionnaireEngine` ($Q_i$ chunking, skip controls) | `IMPLEMENTED_UNVERIFIED` | Kotlin unit test |
| `APP-0002` | `SRC-0025`, `0026` | Profile & Identity | `F-05`/`F-06` 4 independent profile metrics & temporal preference evolution | `IMPLEMENTED_UNVERIFIED` | Kotlin unit test |
| `APP-0003` | `SRC-0005`, `0006`, `0009`, `0017`, `0058`, `0059` | Compatibility & Discovery | `F-07` 3-Mode Discovery (`Friends`/`Dating`/`Casual` + profession diversity) | `VERIFIED` (Node) | `api.test.mjs` |
| `APP-0004` | `SRC-0022`, `0041`, `0055` | Financial & Gifting | `F-12` `DUO WALLET` (`BigDecimal`) & `Gift Memory` ($\neq$ debt) | `VERIFIED` (Node) | `api.test.mjs` |
| `APP-0005` | `SRC-0028`, `0035`, `0047`, `0048` | Commitments & Habits | `F-15` `Promise Garden` & `Solo Mode` (non-punitive) | `VERIFIED` (Node) | `api.test.mjs` |
| `APP-0006` | `SRC-0003`, `0004`, `0043`, `0044`, `0067` | Communication & Reflection | `F-14` Private Message Balance (`buildPrivateMessageBalanceHint`) | `IMPLEMENTED_UNVERIFIED` | Kotlin unit test |
| `APP-0007` | `SRC-0008`, `0016`, `0030`, `0050`, `0060` | Friendship & Community | `F-09` `Social Circle` privacy guard & reconnection cues | `IMPLEMENTED_UNVERIFIED` | Kotlin unit test |
| `APP-0008` | `SRC-0016`, `0046`, `0049`, `0051` | Activities & Celebrations | `F-18`/`F-19` 10 Experiences + 6 Celebrations (`MOD-0008` Jaccard) | `VERIFIED` (Node) | `eligibility_experiences.test.mjs` |
| `APP-0009` | `SRC-0007`, `0027`, `0074` | Couples & Repair | `F-11` Connection Portal (18 ranks, mutual confirm, breakup archive) | `IMPLEMENTED_UNVERIFIED` | `connection.mjs` + Kotlin test |
| `APP-0010` | `SRC-0042`, `0058`–`0062` | Ranking & Recommendations | `F-21` `PikPulseRanker` (10 surfaces, UCB diversity, pre-rank safety gate) | `IMPLEMENTED_UNVERIFIED` | Kotlin unit test |
| `APP-0011` | `SRC-0020`, `0072`, `0073`, `ADR-039`, `ADR-040` | Support, Consent & Eligibility | `F-28` Human Support & `F-29` 5-Dimension Eligibility | `VERIFIED` (Node) | `support.test.mjs`, `eligibility_experiences.test.mjs` |
| `APP-0012` | `SRC-0069`, `0071` | Accessibility & Language UX | Multilingual/script-preserving chat & TalkBack `48dp` targets | `SPECIFIED_ONLY` | UI audit pending |
| `APP-0013` | `SRC-0066`, `0068`, `0072` | Privacy & Media Safety | EXIF stripping + AES-GCM + E2EE `@Transient decryptedBody` | `IMPLEMENTED_UNVERIFIED` | Kotlin unit test |
| `APP-0014` | `SRC-0053`, `0054`, `0056` | Collaborative Goals & Voting | Shared Bucket List & private voting UX | `SPECIFIED_ONLY` | Staged in `0008` SQL |

---

## 3. Deliverables 5, 7 & 8 — Models, Measurement Validation & Experiment Registry
- **Production-Ready Math (`MOD-0001`–`MOD-0005`, `MOD-0008`–`MOD-0010`)**: Specified in [RELATIONSHIP_ANALYTICS_AND_MODELS.md](RELATIONSHIP_ANALYTICS_AND_MODELS.md).
- **Research/Offline-Only Models (`APP-0015`–`APP-0019`, Requiring More Evidence)**:
  - `APP-0015` (`EXP-0001`): IRT & CAT item difficulty calibration on Indian young adults.
  - `APP-0016` (`EXP-0002`): Multi-group CFA & DIF across regional Indian languages (`GAP-003`).
  - `APP-0017`: Bayesian Hierarchical & APIM dyadic models (`MOD-0006`, `MOD-0007`) on consenting dyads.
  - `APP-0018`: DSEM & Survival Analysis for longitudinal retention/stability.
  - `APP-0019`: Agent-Based Modelling (ABM) for `Pik Pulse` ecosystem fairness simulation.

---

## 4. Deliverables 9, 10, 11, 12 & 13 — Gaps, Rejected Applications & Testing Criteria
- **Rejected Applications (`APP-0020`–`APP-0024` — Permanently Excluded)**:
  - `APP-0020`: Private-chat Hinglish emotion/sentiment classifier — *Rejected (`SRC-0021` / `GAP-004` high error rate + E2EE boundary)*.
  - `APP-0021`: Automated lie/deception detector — *Rejected (`SRC-0011` / non-diagnostic rule)*.
  - `APP-0022`: Clinical mental-health/attachment diagnosis — *Rejected (`SRC-0002` / ethical & legal guardrail)*.
  - `APP-0023`: Public attractiveness/popularity leaderboards — *Rejected (`SRC-0044` $g=-0.24$ harm)*.
  - `APP-0024`: Single deterministic "relationship success %" score — *Rejected (`SRC-0009` Joel 2020)*.
- **Evidence & Licensing Gaps**: `GAP-001` (HEXACO-PI-R commercial fee → use Public Domain IPIP), `GAP-002` (DPDP Rule 10 verifiable 18+ age vendor), `GAP-003` (regional Indian language invariance), `GAP-004` (Hinglish NLP), `GAP-005` (`REPO-01`–`07` license audit), `GAP-006` (Tier-2/3 India sample skew).
- **Internal Testing & Acceptance Criteria**: Staging `internal_test_overrides` (`0008` SQL + `eligibility.mjs`), missing-data invariance tests, consent withdrawal tests, TalkBack `48dp` checks, and `node --test` (`19/19` passing).
