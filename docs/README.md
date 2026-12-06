# Pik Prema Ishq Kadal — Engineering & Product Documentation

> **Repository:** `https://github.com/vyutpannasamrat/PIK-.git`  
> **Product Scope:** Strictly 18+ human-connection platform (Friends / Dating / Casual) with E2EE messaging, non-AI Relationship Analytics (`F-14`), Human-Operated Customer Support (`F-28`), and 5-Dimension Feature Eligibility (`F-29`). **All AI chatbots, AI companions, and external LLM providers are permanently excluded (`ADR-039`).**

---

## Documentation Structure

### `01_PRODUCT/` — Product Vision, Scope & Experiences
- [PRODUCT_CHARTER_AND_VISION.md](01_PRODUCT/PRODUCT_CHARTER_AND_VISION.md) — Constitution, 10 Pillars, 18 Principles, Target Market & India Context
- [FEATURE_MASTER_CATALOG.md](01_PRODUCT/FEATURE_MASTER_CATALOG.md) — Complete Feature Registry (`F-01`–`F-29`), 27 Product Areas, 16 Signature Features & Micro-Features
- [EXPERIENCES_AND_CELEBRATIONS.md](01_PRODUCT/EXPERIENCES_AND_CELEBRATIONS.md) — Pik Chat 11/10, 10 Experience Ecosystem Concepts, 6 Celebrations Sections (`Module Y`), Financial Ledger & Commitments

### `02_ARCHITECTURE/` — System, Android, Backend & Support
- [SYSTEM_AND_ANDROID_ARCHITECTURE.md](02_ARCHITECTURE/SYSTEM_AND_ANDROID_ARCHITECTURE.md) — 35-Module Android Clean Architecture, Design System, Navigation, Media Pipeline & FCM India Guide
- [DATA_AND_API_SPECIFICATION.md](02_ARCHITECTURE/DATA_AND_API_SPECIFICATION.md) — PostgreSQL Schema (`0001`–`0008`), REST `/api/v1/*`, Realtime, Outbox & Event Catalog
- [CUSTOMER_SUPPORT_SYSTEM.md](02_ARCHITECTURE/CUSTOMER_SUPPORT_SYSTEM.md) — `F-28` Human-Operated Customer Support, 15 Categories, Lifecycle & RBAC Console
- [FEATURE_ELIGIBILITY_AND_LEVELS.md](02_ARCHITECTURE/FEATURE_ELIGIBILITY_AND_LEVELS.md) — `F-29` 5-Dimension Eligibility, User Levels, Entitlements & Internal Testing Overrides

### `03_SECURITY_AND_PRIVACY/` — Security, E2EE, DPDP & Trust
- [SECURITY_E2EE_AND_PRIVACY.md](03_SECURITY_AND_PRIVACY/SECURITY_E2EE_AND_PRIVACY.md) — 8-Layer OWASP MASVS v2, Signal E2EE/Attachment Encryption, Threat Model & India DPDP Act 2023
- [TRUST_SAFETY_AND_MODERATION.md](03_SECURITY_AND_PRIVACY/TRUST_SAFETY_AND_MODERATION.md) — Trust Systems, CSAM/PhotoDNA Pipeline, First-Message Anti-Spam & Human Moderation Appeals

### `04_ANALYTICS_AND_RESEARCH/` — Non-AI Analytics, Science & Traceability
- [RELATIONSHIP_ANALYTICS_AND_MODELS.md](04_ANALYTICS_AND_RESEARCH/RELATIONSHIP_ANALYTICS_AND_MODELS.md) — `F-14` Non-AI Relationship Analytics, `MOD-0001`–`0010` Formulas & `Pik Pulse` Ranker
- [PSYCHOLOGY_AND_SCIENTIFIC_FOUNDATION.md](04_ANALYTICS_AND_RESEARCH/PSYCHOLOGY_AND_SCIENTIFIC_FOUNDATION.md) — 100 Frameworks, 250-Concept Engine, 300-Topic Playbook & Evidence Classification Rules
- [RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md](04_ANALYTICS_AND_RESEARCH/RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md) — `SRC-0001`–`0074`, `SUR-0001`–`0005`, `EXP-0001`–`0003`, Dataset Registry & Research-to-Code Traceability
- [PIK_RESEARCH_TO_PRODUCT_TRACEABILITY_MATRIX.md](04_ANALYTICS_AND_RESEARCH/PIK_RESEARCH_TO_PRODUCT_TRACEABILITY_MATRIX.md) — **PIK Research-to-Product Engine** (Bidirectional Research ↔ Feature Map + [research_to_product_registry.json](04_ANALYTICS_AND_RESEARCH/research_to_product_registry.json))
- [PIK_EXHAUSTIVE_RESEARCH_PROGRAMME.md](04_ANALYTICS_AND_RESEARCH/PIK_EXHAUSTIVE_RESEARCH_PROGRAMME.md) — 14-Deliverable Research Extraction Programme (`82` items, `24` applications, live counts + [research_source_catalogue.json](04_ANALYTICS_AND_RESEARCH/research_source_catalogue.json))

### `05_GOVERNANCE_AND_DELIVERY/` — Backlog, ADRs, Status & Cleanup Audit
- [ENGINEERING_BACKLOG_AND_READINESS.md](05_GOVERNANCE_AND_DELIVERY/ENGINEERING_BACKLOG_AND_READINESS.md) — Build Plan (`P0`–`P4`), 17 Readiness Blockers (`GO`/`NO-GO`), Infra Cost Tiers, QA & OWASP MASTG Runbook
- [DECISION_LOG.md](05_GOVERNANCE_AND_DELIVERY/DECISION_LOG.md) — Architectural Decision Records (`ADR-001`–`ADR-040`)
- [CURRENT_STATUS.md](05_GOVERNANCE_AND_DELIVERY/CURRENT_STATUS.md) — Live Implementation & Verification Status
- [CLEANUP_AND_REMOVAL_LOG.md](05_GOVERNANCE_AND_DELIVERY/CLEANUP_AND_REMOVAL_LOG.md) — Complete Audit of Removed Prompt Slop, Merged Files & Resolved Conflicts
