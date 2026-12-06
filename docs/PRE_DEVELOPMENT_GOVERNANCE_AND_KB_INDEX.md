# PIK PREMA ISHQ KADAL — PRE-DEVELOPMENT GOVERNANCE & 26-DOCUMENT KNOWLEDGE BASE INDEX

**Status**: Approved Pre-Development Governance & Knowledge Base Map (`v1.0`)  
**Source**: `1. What we need to complete before.txt` + **80-Prompt Planning Programme** (`Prompt 01`–`03` saved as `PIK-DOC-00/01/02`; `Prompt_05.md`–`Prompt_80.md` [75 files] from `Pik_Separate_Prompt_MD_Files.zip` extracted to [18_PLANNING_PROMPTS/](PIK_MASTER_DOCUMENTATION/18_PLANNING_PROMPTS/), where `18_` is Folder #18 after `17_PIK_FEATURE_SPECIFICATIONS/`)

---

## 1. Eight-Stage Pre-Development Governance Blueprint

1. **Stage 1 — Product Definition** (`Prompt 01`–`10`): Identity, target users, problems, boundaries, 10 pillars.
2. **Stage 2 — Complete Feature Decomposition** (`Prompt 11`–`20`): Main -> Medium/Subfeatures -> Small -> Microfeatures, states, permissions, edge cases, dependencies, acceptance criteria.
3. **Stage 3 — Scientific & Research Validation** (`Prompt 21`–`31`): Psychology, behavioural science, relationship science, communication science, HCI, psychometrics, evidence vs. hypotheses.
4. **Stage 4 — User Experience & Interaction Design** (`Prompt 33`–`40`): User journeys, screens, navigation, interactions, empty/error states, accessibility, responsive behaviour.
5. **Stage 5 — System Architecture** (`Prompt 41`–`50`): Database, backend services, APIs, events, `Pik Pulse`, `Pik AI`, security architecture, integrations.
6. **Stage 6 — Privacy, Security & Legal** (`Prompt 51`–`60`): Consent, permissions, E2EE, retention, deletion, safety, moderation, 18+ age restrictions, India DPDP & international compliance.
7. **Stage 7 — Product Validation** (`Prompt 61`–`70`): Scenario reviews, journey simulations, assumption testing, dependency conflict resolution, architecture reviews.
8. **Stage 8 — Development Readiness** (`Prompt 71`–`80`): Approved implementation tickets, milestones, testing plans, CI/CD, launch readiness, and explicit **GO/NO-GO** authorisation.

---

## 2. Nineteen-Layer Deep Feature Specification Standard & 7-Step Approval Lifecycle

Every major feature must specify: **Purpose**, **User requirements**, **Main features**, **Subfeatures**, **Microfeatures**, **UX**, **Behaviour**, **States** (`Loading/Offline/Failed/Delivered/Deleted/etc.`), **Permissions**, **Privacy**, **Data**, **APIs**, **AI**, **Security**, **Edge cases**, **Dependencies**, **Testing**, and **Acceptance criteria**.

**Strict 7-Step Feature Approval Lifecycle**:
`1. IDEA` -> `2. RESEARCHED` -> `3. DECOMPOSED` -> `4. SPECIFIED` -> `5. ARCHITECTURE REVIEWED` -> `6. VALIDATED` -> `7. APPROVED FOR DEVELOPMENT`  
*(Every post-approval change requires impact analysis across affected docs, APIs, data models, user journeys, and dependent features in [DECISION_LOG.md](DECISION_LOG.md).)*

---

## 3. Mapping the 26-Document Knowledge Base (`00`–`25`) & Extracted Planning Prompts (`05`–`80`)

| KB # | Knowledge Base Document | Primary Workspace Document(s) | Extracted Planning Prompts (`18_PLANNING_PROMPTS/`) |
| :--- | :--- | :--- | :--- |
| **00** | Product Constitution | [PRODUCT_CONSTITUTION.md](PRODUCT_CONSTITUTION.md) (`PIK-DOC-00`) | `Prompt 01` (saved), `Prompt_09.md` |
| **01** | Product Requirements | [PRODUCT_VISION.md](PRODUCT_VISION.md), [PIK_THE_PRODUCT_BIBLE.md](PIK_THE_PRODUCT_BIBLE.md) | `Prompt_05.md`, `Prompt_07.md`, `Prompt_08.md`, `Prompt_10.md`, `Prompt_71.md` |
| **02** | Master Feature Registry | [FEATURE_REGISTRY.md](FEATURE_REGISTRY.md), [MICRO_FEATURE_REGISTRY.md](MICRO_FEATURE_REGISTRY.md) | `Prompt_11.md`, `Prompt_12.md`, `Prompt_61.md` |
| **03** | Feature Specifications | [PIK_HIERARCHICAL_FEATURE_ARCHITECTURE.md](PIK_HIERARCHICAL_FEATURE_ARCHITECTURE.md), [PIK_CHAT_SPECIFICATION.md](PIK_CHAT_SPECIFICATION.md), [PIK_CELEBRATIONS_AND_EXPERIENCES.md](PIK_CELEBRATIONS_AND_EXPERIENCES.md), [PIK_EXPERIENCE_ECOSYSTEM.md](PIK_EXPERIENCE_ECOSYSTEM.md) | `Prompt_13.md`–`Prompt_20.md` |
| **04** | Research Library | [SCIENTIFIC_FRAMEWORKS.md](SCIENTIFIC_FRAMEWORKS.md), [GLOBAL_MARKET_AND_PROBLEM_DISCOVERY.md](GLOBAL_MARKET_AND_PROBLEM_DISCOVERY.md), [RESEARCH_300_TOPICS_AND_R_PLAYBOOK.md](RESEARCH_300_TOPICS_AND_R_PLAYBOOK.md), `PIK_MASTER_DOCUMENTATION/` | `Prompt_06.md`, `Prompt_21.md`–`Prompt_31.md`, `Prompt_65.md` |
| **05** | User Personas | [TARGET_USERS_AND_SEGMENTATION.md](TARGET_USERS_AND_SEGMENTATION.md) (`SEG-01`–`12`, `P-01`–`12`) | `Prompt 03` (saved) |
| **06** | User Journeys | [PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md](PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md) | `Prompt_33.md`–`Prompt_36.md`, `Prompt_62.md` |
| **07** | UX/UI System | [DESIGN_SYSTEM.md](DESIGN_SYSTEM.md) | `Prompt_38.md`–`Prompt_40.md`, `Prompt_66.md` |
| **08** | Information Architecture | [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) (`GAP-PROD-007` 6-Tab Nav) | `Prompt_37.md` |
| **09** | Data Architecture | [DATABASE_SCHEMA.md](DATABASE_SCHEMA.md) | `Prompt_44.md`, `Prompt_49.md` |
| **10** | Backend Architecture | [SYSTEM_ARCHITECTURE.md](SYSTEM_ARCHITECTURE.md) | `Prompt_41.md`–`Prompt_43.md`, `Prompt_46.md`, `Prompt_72.md` |
| **11** | API Catalogue | [API_CONTRACTS.md](API_CONTRACTS.md), [EVENT_CATALOG.md](EVENT_CATALOG.md) | `Prompt_45.md` |
| **12** | AI Architecture | [AI_MODELS.md](AI_MODELS.md), [PIK_PSYCHOLOGY_AND_RELATIONSHIP_INTELLIGENCE.md](PIK_PSYCHOLOGY_AND_RELATIONSHIP_INTELLIGENCE.md) | `Prompt_47.md`, `Prompt_58.md` |
| **13** | Pik Pulse | [PIK_PULSE_RECOMMENDATION_ENGINE.md](PIK_PULSE_RECOMMENDATION_ENGINE.md) | `Prompt_48.md` |
| **14** | Security Architecture | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md) (`ADR-017`, `ADR-018`) | `Prompt_53.md`, `Prompt_54.md`, `Prompt_55.md`, `Prompt_60.md` |
| **15** | Privacy Framework | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md), [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) (`GAP-PROD-006`) | `Prompt_52.md`, `Prompt_56.md` |
| **16** | Testing Strategy | [TESTING_AND_DEVOPS.md](TESTING_AND_DEVOPS.md) | `Prompt_63.md`, `Prompt_64.md`, `Prompt_76.md` |
| **17** | Performance Requirements | [TESTING_AND_DEVOPS.md](TESTING_AND_DEVOPS.md), [PIK_CHAT_SPECIFICATION.md](PIK_CHAT_SPECIFICATION.md) | `Prompt_50.md`, `Prompt_67.md` |
| **18** | Legal & Compliance | [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md) (`India DPDP`, `18+`) | `Prompt_51.md`, `Prompt_57.md`, `Prompt_59.md` |
| **19** | Monetisation | [FINANCIAL_AND_COMMITMENTS.md](FINANCIAL_AND_COMMITMENTS.md), [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) (`GAP-PROD-001`) | `Prompt_59.md`, `Prompt_68.md` |
| **20** | Product Analytics | [PIK_SCIENTIFIC_EVIDENCE_AND_DATA_ENGINE.md](PIK_SCIENTIFIC_EVIDENCE_AND_DATA_ENGINE.md) | `Prompt_49.md`, `Prompt_69.md` |
| **21** | Dependency Register | [PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md) (Section 4.4) | `Prompt_19.md`, `Prompt_64.md`, `Prompt_74.md` |
| **22** | Risk Register | [PIK_THE_PRODUCT_BIBLE.md](PIK_THE_PRODUCT_BIBLE.md) (Ch. 30–32) | `Prompt_60.md`, `Prompt_63.md`, `Prompt_68.md` |
| **23** | Decision Register | [DECISION_LOG.md](DECISION_LOG.md) (`ADR-001`–`ADR-025`) | `Prompt_70.md`, `Prompt_75.md`, `Prompt_80.md` |
| **24** | Change Log | [CURRENT_STATUS.md](CURRENT_STATUS.md), [DECISION_LOG.md](DECISION_LOG.md) | `Prompt_79.md` |
| **25** | Release Strategy | [FEATURE_REGISTRY.md](FEATURE_REGISTRY.md), [PIK_ECOSYSTEM_AND_GAP_AUDIT.md](PIK_ECOSYSTEM_AND_GAP_AUDIT.md) (`V1`–`V3`) | `Prompt_73.md`, `Prompt_74.md`, `Prompt_77.md`, `Prompt_78.md`, `Prompt_80.md` |
