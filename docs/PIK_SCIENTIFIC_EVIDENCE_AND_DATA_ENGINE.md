# Pik Prema Ishq Kadal — Scientific Evidence & Data Engine

> **Foundational Mandate**: *"Systematically collect, evaluate and synthesise existing scientific evidence, then build models whose limitations are explicitly documented."*

---

## 1. Six-Component Architecture

| Stage | Component | Responsibility |
| :--- | :--- | :--- |
| **01 — Research Acquisition** | **Research Intelligence Collector** | Collect published papers, experiments, clinical trials, longitudinal studies, meta-analyses, validated questionnaires, and research datasets |
| **02 — Evidence Evaluation** | **Scientific Evidence Registry** | Record authors, year, DOI, sample size, population, methodology, effect sizes, replication status, limitations, and evidence strength |
| **03 — Data Acquisition** | **Research Dataset Repository** | Catalogue public, licensed, and controlled-access datasets, variables, participant populations, data dictionaries, and permitted uses |
| **04 — Scientific Modelling** | **Psychology & Behaviour Model Laboratory** | Implement and compare validated psychometric, Bayesian, longitudinal, dyadic, and recommendation models offline |
| **05 — Validation** | **Offline Validation & Benchmarking** | Test models against independent datasets; evaluate calibration, measurement validity, uncertainty, bias, and generalisation |
| **06 — Product Integration** | **Pik Intelligence Services** | Integrate appropriately validated models into Profile Intelligence, Compatibility, Connection Intelligence, Adaptive Questions, Trust Intelligence, and Relationship Growth |

---

## 2. Three Major Sources of Scientific Material

| Source | What We Extract | How Pik Uses It |
| :--- | :--- | :--- |
| **Published Experiments & Trials** | Findings, effect sizes, methods, limitations | Scientific evidence behind features and algorithms |
| **Meta-Analyses & Systematic Reviews** | Combined evidence across multiple studies | Determine which theories and effects have stronger support |
| **Existing Research Datasets** | Anonymised or appropriately governed participant-level data | Develop, test, and validate statistical models offline without recruiting participants initially |

---

## 3. Starter Research Source Directory
*(Access conditions, licences, and permitted uses MUST be checked and recorded for every dataset before ingestion.)*

1. **Open Science Framework (OSF)** (`https://osf.io/`) — research projects, experiments, preregistrations, datasets, and analysis materials.
2. **ICPSR** (`https://www.icpsr.umich.edu/`) — extensive social and behavioural science datasets, including longitudinal studies (some require registration/approval).
3. **Harvard Dataverse** (`https://dataverse.harvard.edu/`) — research datasets associated with academic publications.
4. **APA Research Data Resources** (`https://www.apa.org/research-practice/conduct-research/data-links`) — curated links to psychological science datasets.
5. **Atlas of Longitudinal Datasets** (`https://www.kcl.ac.uk/research/atlas-of-longitudinal-datasets-1`) — discovery platform covering 3,000+ longitudinal datasets.
6. **PsychArchives** (`https://psycharchives.org/`) — psychology research materials and datasets.
7. **Journal of Open Psychology Data** (`https://www.journalofopenpsychologydata.org/`) — peer-reviewed descriptions of reusable psychology datasets.

---

## 4. Critical Generalisation & Transferability Rules
We cannot assume a finding from an existing study automatically transfers to Pik's users:
- **Population mismatch**: A study of American married couples does NOT automatically describe Indian university students.
- **Language & cultural invariance**: A questionnaire validated in one language/culture may not measure the same construct equally well in another (**measurement invariance testing required**).
- **Cross-sectional vs. longitudinal**: A model trained on cross-sectional surveys cannot establish how a relationship changes over time.
- **Ecological fallacy**: A published finding about group averages cannot deterministically predict an individual person's behaviour.

---

## 5. Twelve Mandatory Engine Specifications

### 5.1 Systematic Literature-Review & Paper-Extraction Pipeline
Standardized extraction template capturing: `study_id`, `doi`, `authors`, `year`, `study_type` (`experiment` | `trial` | `longitudinal` | `meta_analysis` | `review`), `sample_size`, `population_demographics`, `constructs_measured`, `effect_sizes_with_ci`, `replication_status`, `confounders`, and `stated_limitations`.

### 5.2 Research Experiment & Clinical-Trial Registry
Tracks experimental/observational studies relevant to relationship interventions, communication skills, and self-care, including control conditions, attrition rates, and adverse/null findings.

### 5.3 Meta-Analysis & Systematic-Review Repository
Stores pooled effect sizes, heterogeneity ($I^2$), publication-bias checks, and moderator analyses to weight theoretical support above single small-sample studies.

### 5.4 Validated Questionnaire & Psychometric Instrument Catalogue
Catalogues open-source/licensed scales (e.g., IPIP Big Five, HEXACO-PI-R, ECR-R) with: `license`, `item_count`, `language_versions`, `cronbach_alpha`, `test_retest_reliability`, `measurement_invariance_evidence`, and `permitted_product_use`.

### 5.5 Public & Licensed Dataset Catalogue
Tracks `dataset_id`, `repository` (OSF/ICPSR/Dataverse/etc.), `access_tier` (`public` | `registered` | `controlled`), `license_terms`, `commercial_use_allowed` (boolean), `population`, `timepoints`, `data_dictionary_ref`, and `retention_constraints`.

### 5.6 Scientific Evidence Grading Framework
Maps every claim/model to the 4 evidence tiers (`Established`, `Context-dependent`, `Emerging`, `Exploratory` — see [PIK_PSYCHOLOGY_ENGINE_CATALOG.md](PIK_PSYCHOLOGY_ENGINE_CATALOG.md)) plus sample-size, replication, and cross-cultural generalisability grades.

### 5.7 Research-to-Algorithm Traceability System
Every production or laboratory algorithm/feature MUST link back to:
`Algorithm / Feature ID` -> `PIK-PSY-XXXX Research Record` -> `Source Papers / Meta-Analyses (DOIs)` -> `Validation Datasets` -> `Documented Limitations`.

### 5.8 Offline Model Development & Validation Framework
All models are developed and benchmarked offline before product integration:
- Independent holdout / cross-dataset validation
- Calibration curves & uncertainty interval coverage
- Measurement invariance (DIF / multi-group CFA)
- Counterfactual fairness & subgroup disparity audits
- Baseline comparison against simple, transparent heuristics

### 5.9 Research Licensing, Privacy & Data-Governance Framework
- Never ingest or train on datasets whose licence prohibits commercial/product R&D.
- Never attempt re-identification of anonymised research participants.
- Separate external research datasets completely from Pik user production databases.
- Voluntary, transparent, opt-in product feedback is required before making any Pik-specific behavioural claims.

### 5.10 Model Uncertainty & Limitations Registry
Every deployed model must maintain a living limitations entry documenting: known failure modes, out-of-distribution populations, unmeasured confounders, and required UI uncertainty disclaimers.

### 5.11 Contradiction & Model-Update Mechanism
When new replication studies, meta-analyses, or offline validation benchmarks contradict prior findings:
1. Flag the affected `PIK-PSY-XXXX` record as `under_review`.
2. Re-run offline benchmarks on the updated evidence base.
3. Downgrade evidence tier or disable/adjust dependent product weights via feature flags if validity fails.
4. Record the revision in [DECISION_LOG.md](DECISION_LOG.md).
