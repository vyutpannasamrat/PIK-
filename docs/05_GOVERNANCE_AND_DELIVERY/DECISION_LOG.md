# Pik Prema Ishq Kadal — Architectural Decision Log

## ADR-001: Modular Monolith / Managed Backend Before Microservices
- **Decision**: Start with a modular backend (evaluating Supabase + PostgreSQL + modular services) and extract independently deployable services only when measured traffic, team ownership, or deployment requirements justify it.
- **Rationale**: Avoids premature 20-microservice operational overhead while preserving strict module boundaries and domain-event communication.

## ADR-002: Separate Discovery Policies for Friends, Dating & Casual
- **Decision**: Implement Friends, Dating, and Casual as three distinct recommendation policies and experiences within one integrated Android app, with incompatible intentions acting as hard filters.
- **Rationale**: Prevents mismatched user expectations and keeps safety/consent boundaries explicit.

## ADR-003: Exact Decimal Money & Gifts Excluded from Debt
- **Decision**: Use exact decimal types (`NUMERIC`/`DECIMAL`) in a double-entry-inspired immutable ledger, and track gifts separately so they are never automatically counted as money owed.
- **Rationale**: Prevents floating-point rounding errors and ensures ending a connection never automatically creates a payment obligation.

## ADR-004: Temporal Preference Model (Not Lie Detection)
- **Decision**: Model contradicting answers as preference evolution over time, preserving historical records rather than flagging dishonesty.
- **Rationale**: Human preferences change; the system must never claim to detect lies or diagnose psychological conditions.

## ADR-005: E2EE vs. Server-Side AI Trade-Off
- **Decision**: Do not promise both unrestricted server-side message AI analysis and true end-to-end encryption on the same conversation.
- **Rationale**: True E2EE restricts server-side content inspection; AI features must operate only on explicitly permitted, non-E2EE or client-consented context.

## ADR-006: Non-Linear Mutual-Consent Connection State Machine
- **Decision**: Implement connection ranks as a server-authoritative state machine requiring mutual consent, explicit confirmation, and supporting reversal/rejection/termination.
- **Rationale**: Prevents message-spam rank inflation and respects non-romantic friendship paths.

## ADR-007: Six-System Psychology & Relationship Intelligence Architecture
- **Decision**: Decompose psychology and relationship intelligence into six interconnected systems (Profile Intelligence, Adaptive Question Engine, Compatibility Engine, Connection Intelligence, Behaviour Dynamics, Relationship Growth) rather than one giant psychology score.
- **Rationale**: Separates established psychometric foundations from research-stage models (EMA, DSEM, Idiographic VAR, RI-CLPM, RL, Agent-Based Modelling), enforces explicit consent, and prevents clinical diagnosis, lie detection, or single-percentage determinism. See `PIK_PSYCHOLOGY_AND_RELATIONSHIP_INTELLIGENCE.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-008: Evidence-Tiered Psychology Research Engine (250-Concept Catalogue)
- **Decision**: Classify every psychological/computational model under one of four evidence tiers (`Established`, `Context-dependent`, `Emerging`, `Exploratory`), require structured `PIK-PSY-XXXX` research records before product integration, and enforce non-deterministic user messaging.
- **Rationale**: Prevents conflating established psychometric constructs (Big Five, HEXACO, IRT) with exploratory/research-stage models (digital phenotyping, causal discovery, RL). See `PIK_PSYCHOLOGY_ENGINE_CATALOG.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-009: Scientific Evidence & Data Engine (External Validation Before Product Claims)
- **Decision**: Build a 6-component Scientific Evidence & Data Engine (Acquisition -> Evidence Registry -> Dataset Repository -> Model Lab -> Offline Validation -> Product Integration) using vetted open/licensed repositories (OSF, ICPSR, Harvard Dataverse, APA, Atlas of Longitudinal Datasets, PsychArchives, JOPD).
- **Rationale**: Avoids premature human-subject experiments while enforcing licence compliance, measurement invariance, population-transferability checks, and research-to-algorithm traceability. See `PIK_SCIENTIFIC_EVIDENCE_AND_DATA_ENGINE.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-010: Pik Celebrations & Experiences (Belief vs. Celebration Separation)
- **Decision**: Add Module Y (`Pik Celebrations & Experiences`) as a cross-cutting shared-experience layer integrating Festival Universe, Belief-Separated Vibe Profile, Festive Style Studio, Festival Travel (*Cinema to Reality*), Creative Date & Activity Studio, and Shared Bucket Lists.
- **Rationale**: Allows anyone (regardless of religious belief) to discover and celebrate cultural festivals, coordinate outfits, plan trips, and build shared memories while respecting UNESCO public-vs-restricted ritual boundaries and never inferring religion from participation. See `PIK_CELEBRATIONS_AND_EXPERIENCES.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-011: Pik Experience Ecosystem (10 Connected Discovery-to-Memory Features)
- **Decision**: Integrate the 10 interactive/experiential features (`Parallel Universe`, `Mystery Missions`, `Time Capsule`, `Date Roulette`, `Human Bingo`, `Dream Board`, `Personality Arcade`, `City Secrets`, `Alternate Reality Calendar`, `The Human Museum`) as one connected loop rather than isolated mini-apps.
- **Rationale**: Turns passive profile browsing into shared stories, real-world activities, and long-term memories while keeping games/storytelling strictly non-diagnostic and location/capsule features opt-in and mutually consented. See `PIK_EXPERIENCE_ECOSYSTEM.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-012: Six Separated Profile/Trust Measurements & User-Controlled History Carry-Over
- **Decision**: Maintain 6 separate measurements (`Profile completeness`, `Evidence confidence`, `Verification level`, `Interest confidence`, `Connection progression`, `Platform trust`) and never automatically carry over a relationship-derived "mental score" to a user's next partner without explicit user control.
- **Rationale**: Prevents conflating verification, conduct safety, and relationship history, and protects user autonomy after breakups. See `PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-013: Pik Pulse Unified Preference Platform & Ten Specialised Rankers
- **Decision**: Build **Pik Pulse** as one shared event/feature platform serving 10 specialised ranking surfaces (`Discover`, `Feed`, `Reels`, `Stories`, `Trends`, `Match`, `Chat IQ`, `Explore`, `Connection`, `Grow`) with hard safety/intent filters before ranking and UCB contextual-bandit exploration.
- **Rationale**: Eliminates duplicate/conflicting user preference profiles across modules while letting each product surface optimize its own calibrated objectives. See `PIK_PULSE_RECOMMENDATION_ENGINE.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-014: Pik Chat 11/10 Zero-Anxiety & Consent-Gated Architecture
- **Decision**: Position Pik Chat as the habit-forming centre of Pik using a 6-layer (`A`–`F`) architecture, 5 signature experiences (`Pik Moments`, `Pik Play Together`, `Pik Conversation Canvas`, `Pik Voice World`, `Pik Chat Themes`), 6 smart notification modes, and 4 visual themes—explicitly excluding punitive streaks, public read-receipt shaming, forced contact-list scraping, and silent background AI chat scanning.
- **Rationale**: Grounded in SDT and IM notification studies, genuine retention (`WMCE`) comes from enjoyment, expressiveness, reliability, and autonomy rather than anxiety mechanics, while preserving `AGENTS.md` E2EE/AI privacy boundaries. See `PIK_CHAT_SPECIFICATION.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-015: Complete 20+5 Ecosystem Architecture & Pre-Code Gap Audit Gate
- **Decision**: Lock the complete 20-system Pik Product Universe (`01`–`20`), register 5 future independent systems (`F-23` Pik Events, `F-24` Pik Creator, `F-25` Pik Personal AI, `F-26` Pik Safety Centre Expansion, `F-27` Pik Business), and complete the 7 critical pre-code gaps (`Monetisation`, `Global Search`, `Group Chat`, `E2EE Launch Scope`, `Cold-Start City`, `DSAR Shared-Record Rules`, `6-Tab Screen Contracts`) before starting full application coding.
- **Rationale**: Prevents mid-build architectural rework and ensures V1/V2/V3 boundaries, DPDP Act 2023 compliance, and cross-module isolation remain intact. See `PIK_ECOSYSTEM_AND_GAP_AUDIT.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-016: Defer F-23–F-27 to Future Post-Final Development
- **Decision**: Explicitly defer `F-23` (`Pik Events`), `F-24` (`Pik Creator`), `F-25` (`Pik Personal AI`), `F-26` (`Pik Safety Centre Expansion`), and `F-27` (`Pik Business`) to **Future / Post-Final Development**. They will not be designed in detail or implemented until the core/final Pik build (`F-01`–`F-22`) is completed.
- **Rationale**: User directive to keep current build scope focused and avoid premature expansion while preserving the 5 systems in the registry for post-final planning. Core 18+ safety, block/report, `Consent Centre`, and `F-16` moderation remain in V1/P1–P3.

## ADR-017: 8-Layer OWASP MASVS v2 / MASTG / NIST SSDF Mandatory Security Foundation
- **Decision**: Establish **Pik Security Architecture** as a mandatory 8-layer cross-cutting foundation (`Secure Storage`, `Cryptography`, `Authentication`, `Network Security`, `Platform Security`, `Code Security`, `Attack Resistance`, `Privacy`) aligned with **OWASP MASVS v2** (targeting **MASVS L2** for sensitive assets), **OWASP MASTG**, **NIST SP 800-163**, **NIST SP 800-218 (SSDF)**, and **India DPDP Act 2023 / GDPR**, enforced via a 9-item Production Release Acceptance Gate.
- **Rationale**: Protects Pik's high-value personal data (chats, voice notes, compatibility, questionnaires, location/date plans, memories, financial records) across all 6 pillars from day one without relying on security-by-obscurity. See `SECURITY_AND_PRIVACY.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-018: Maximum Security & Privacy Architecture (E2EE by Default + Zero-Trust + 10-Rule Policy)
- **Decision**: Resolve `GAP-PROD-004` by adopting **End-to-End Encryption (E2EE) by default** for 1:1 chats, group chats, voice notes, photos, videos, and files (with forward secrecy, post-compromise security, and no plaintext server access). Server-side AI cannot silently analyse E2EE chats; AI assistance requires explicit user-authorised sharing or on-device processing. Pair with a zero-trust backend, 12-surface leak prevention, `OWASP ASVS` / `ISO 27001` / `ISO 27701` / `NIST CSF` targets, and the 10 Permanent Engineering Security Policy Rules.
- **Rationale**: Makes privacy the non-paywalled default and ensures compromise of a server or DB does not expose private conversations. See `SECURITY_AND_PRIVACY.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-019: Pre-Code Architectural Locks (`GAP-PROD-001`–`007` Resolved)
- **Decision**: Lock the remaining 6 pre-code gaps: ethical `Pik Plus` monetisation (zero safety/privacy paywalls), dual on-device/server Global Search, E2EE group chat governance (64-member cap), single-metro cold-start rollout (`Asia/Kolkata`), DSAR tombstone/pseudonymised-ledger rules, and the 6-tab Navigation 3 screen contracts (`Home`, `Discover`, `Create`, `Inbox`, `Explore`, `You`).
- **Rationale**: Eliminates architectural ambiguity prior to starting **P0 (`F-01`–`F-04`)** scaffolding. See `PRE_CODE_ARCHITECTURE_LOCKS.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.

## ADR-020: Unified Micro-Feature Registry & 6-State UI Mandate
- **Decision**: Consolidate all 26 micro-feature domains into a single structured registry (`MICRO_FEATURE_REGISTRY.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*) mapped to the 6 Pik pillars with `P0`/`P1`/`P2`/`FUTURE` priorities, user controls, and privacy impact; enforce the **6-State UI Rule** (`Loading`, `Success`, `Empty`, `Error`, `Offline`, `Disabled`) on every interactive surface; and integrate with Android's existing keyboards (e.g., Gboard) via an enhanced in-app composer rather than building a custom OS keyboard.
- **Rationale**: Prevents tiny UX/reliability details from being forgotten while avoiding scope bloat and custom-IME security surface.

## ADR-021: 4-Level Hierarchical Feature Architecture & New-Feature Freeze
- **Decision**: Adopt the consolidated 4-level hierarchy (`Main` [6 Pillars + Shared Systems] -> `Medium` -> `Small` -> `Micro`), Universal Micro-Feature Library (15 UI states), 54 Core Data Entities, and 24-Point Feature Specification Template in `PIK_HIERARCHICAL_FEATURE_ARCHITECTURE.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*, and halt inventing new top-level features so engineering can focus on deduplicating, specifying, and building `F-01`–`F-22`.
- **Rationale**: Preserves every discussed capability without deleting prior specs while establishing a disciplined pre-build baseline.

## ADR-022: Document 00 — Pik Product Constitution (`v0.1` Draft)
- **Decision**: Establish `PRODUCT_CONSTITUTION.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))* as Document 00 defining Pik as a **human-connection platform** grounded in WHO (2025) *Structure/Function/Quality*, Deci & Ryan's Self-Determination Theory (*Autonomy/Competence/Relatedness*), strict scientific caution (no loneliness/well-being overclaims), category isolation (Dating vs. Friendship vs. Social vs. Communication), and 6 testable market/product hypotheses.
- **Rationale**: Provides the unifying product filter for admitting, shaping, and validating features across all 6 pillars.

## ADR-023: PIK-DOC-01 Global Market, User Needs & Problem Taxonomy (`PM-01`–`PM-12`)
- **Decision**: Record `GLOBAL_MARKET_AND_PROBLEM_DISCOVERY.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))* (`PIK-DOC-01` `v1.0`) classifying findings into `Documented`, `Emerging`, and `Opportunity hypothesis`, anchored in WHO (2025), OECD (2025), DataReportal (2026), ITU (2025), GSMA (2025/2026), Pew (2023/2024), Statistics Canada (2025), Japan Cabinet Office (2024), EC JRC (2022), *Dil, Dosti, Data 2* (2026), Juleo–YouGov (2024), TransUnion (2025), and Norton *Artificial Intimacy* (2026).
- **Rationale**: Grounds Pik's India-first + global roadmap in empirical problem categories (`PM-01`–`PM-12`) without conflating loneliness prevalence with product demand.

## ADR-024: PIK-DOC-02 Target Users, Intent-Based Segmentation & Model A (18+) Boundary
- **Decision**: Adopt `TARGET_USERS_AND_SEGMENTATION.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))* (`PIK-DOC-02`) separating **who a person is** from **what they currently want** (`SEG-01`–`SEG-12`, `P-01`–`P-12`, `JTBD-01`–`JTBD-15`, `EX-01`–`EX-15`, `OPP-01`–`OPP-15`, `PR-01`–`PR-12`, `GAP-016`–`GAP-030`), and adopt **Model A (Entire Pik service 18+)** as the initial safeguarding boundary.
- **Rationale**: Prevents demographic stereotyping, keeps relationship status separate from connection intent, and avoids minor/adult cross-exposure risks identified in Ofcom (2026).

## ADR-025: 8-Stage Pre-Development Governance, 26-Doc KB Map & Prompt Archive Integration
- **Decision**: Adopt the 8-stage pre-development governance blueprint, 19-layer feature specification standard, 7-step feature approval lifecycle, and 26-document Knowledge Base (`00`–`25`) mapped in `PRE_DEVELOPMENT_GOVERNANCE_AND_KB_INDEX.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*, integrating the 75 extracted planning prompt specifications (`Prompt_05.md`–`Prompt_80.md`) under `docs/PIK_MASTER_DOCUMENTATION/18_PLANNING_PROMPTS/`.
- **Rationale**: Ensures every feature, schema, API, and security/legal gate is systematically traced from Stage 1 to Stage 8 GO/NO-GO readiness before coding.

## ADR-026: Stage 8 Readiness Gate — `NO-GO` (`Prompt_80.md` Assessment)
- **Decision**: Record the formal Stage 8 assessment from `Prompt_80.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*: **`NO-GO` (`NO_GO — DEVELOPMENT_AUTHORISATION_WITHHELD_PENDING_EVIDENCE_AND_EXPLICIT_APPROVAL`)**.
- **Rationale**: While all 80 planning prompts have been researched, 17 mandatory blockers remain (26-doc audit, bidirectional traceability, formal product/tech baseline approvals, threat model, jurisdiction legal review, infra/op-cost model, actionable engineering backlog, QA plan, staffing plan, and explicit product-owner GO sign-off). Permitted work: closing these 17 blockers and preparing baselines/backlogs.

## ADR-027: 27-Area Product Feature Master List & Requirement Tiering
- **Decision**: Persist `PIK_FEATURE_MASTER_LIST_27.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))* consolidating all 27 product areas (`ISHQ Match`, `ISHQ CONNECT`, `Connection Portal`, `Date Discovery`, `ISHQ CALENDAR`, `DUO WALLET`, `Together`, `PIK AI Companion`) and explicitly separating **Established Requirements** from **Previously Discussed Extensions** and **Proposed Extensions Requiring Validation**.
- **Rationale**: Prevents exploratory ideas from silently becoming unvalidated mandatory scope while preserving every discussed capability.

## ADR-028: Master Build Plan — 6 Sequential Stages & 51 Code Modules
- **Decision**: Lock the exact build topology in `MASTER_BUILD_PLAN.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*: **34 Android Gradle modules** (`1` app, `1` build-logic, `9` core, `2` domain/data, `21` feature) + **17 Backend modular-monolith domains** (`51` total), executed across **6 sequential stages** (`Stage 0` GO Gate -> `P0` Foundation -> `P1` V1 Core -> `P2` V2 Social/Portal/Rich Chat -> `P3` V3 Intelligence/Pulse -> `P4` Scale/MASTG/Launch), with `F-23`–`F-27` held in Post-Final (`FUTURE`).
- **Rationale**: Ensures dependency-ordered execution, strict module isolation, and zero premature coding before Stage 0 blockers close.

## ADR-029: Stage 0 Step 0.1 — 26-Document Audit & Bidirectional Traceability Matrix
- **Decision**: Complete Pass 1 (Completeness) & Pass 2 (Consistency) across the 26-document Knowledge Base (`00`–`25`) and establish the bidirectional traceability matrix (`Need -> Requirement -> Feature ID -> Android/Backend Modules -> Stage -> Test Gate`) in `AUDIT_AND_TRACEABILITY_MATRIX.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.
- **Rationale**: Closes `Prompt_80.md` Blockers #1 and #2 and pinpoints the remaining Stage 0 deliverables (`Step 0.2` Threat Model & DPDP Checklist, `Step 0.3` Infra Cost & QA Plan, `Step 0.4` P0–P4 Backlog & GO Review).

## ADR-030: Stage 0 Step 0.2 — `OWASP MASVS v2 L2` Threat Model & India DPDP Checklist
- **Decision**: Establish the 10-threat STRIDE threat model (`TM-01`–`TM-10`) and 7-control India DPDP Act 2023 / `18+` technical compliance checklist (`DPDP-01`–`DPDP-07`) in `THREAT_MODEL_AND_DPDP_CHECKLIST.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.
- **Rationale**: Closes `Prompt_80.md` technical Blocker #8 (Threat Model) and prepares Blocker #9 (Jurisdiction Legal Review) for qualified Indian legal counsel sign-off prior to production launch.

## ADR-031: Stage 0 Step 0.3 — Quantified Infra/Cost Baseline & Executable QA Plan
- **Decision**: Lock the Supabase-first modular monolith infrastructure/cost tiers (~₹4.5k–₹18k/mo V1 beta; ~₹45k–₹1.8L/mo V2–V3 scale) and the 7-layer executable QA/MASTG verification plan in `INFRA_COST_AND_QA_PLAN.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*.
- **Rationale**: Closes `Prompt_80.md` Blockers #10 (Quantified Infra/Cost Model) and #14 (Executable QA & Acceptance Test Plan).

## ADR-032: Stage 0 Step 0.4 — P0–P4 Backlog & Conditional P0 Readiness
- **Decision**: Publish the actionable P0–P4 ticket backlog (`PIK-P0-01`..`PIK-P4-01`) and 17-blocker closure register in `ENGINEERING_BACKLOG_AND_STAGE0_GATE.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*. Engineering documentation blockers are closed; legal counsel sign-off, real-user validation, and production vendor keys remain gated prior to public launch.
- **Rationale**: Prepares an explicit Founder/Product-Owner **`GO`** decision to begin **Stage 1 (`P0`: `F-01`–`F-04`)** scaffolding without losing pre-launch compliance gates.

## ADR-033: Signal/PQXDH + Double Ratchet E2EE & Hybrid Data Architecture Baseline
- **Decision**: Adopt `PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))* (`v1.0` · 6 December 2026) as Pik's E2EE and hybrid data storage specification: use an independently reviewed Signal Protocol implementation (`X3DH/PQXDH`, `Double Ratchet`), never invent home-grown crypto, keep private keys/ratchet state device-only wrapped by Android Keystore, separate E2EE content from cloud-managed profile/discovery/payment domains, and never store UPI PINs, OTPs, CVVs, or raw PANs.
- **Rationale**: Operationalises `ADR-018` (E2EE by default) with concrete key-directory, prekey-depletion, attachment-wrapping, and multi-device engineering rules.

## ADR-034: Android System Photo Picker & Multi-Image Security Baseline
- **Decision**: Adopt `PIK_ANDROID_PHOTO_PICKER_SECURITY.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))* (`v1.0` · 6 December 2026) using `PickVisualMedia` / `PickMultipleVisualMedia(5)` without broad `READ_MEDIA_*` permissions, enforcing per-attachment MIME/size/dimension validation, EXIF/GPS stripping, temporary URI lifecycle rules, and independent stateful upload jobs (`MultiImageAttachmentPipeline`).
- **Rationale**: Minimises permissions for Google Play Data Safety compliance and prevents decompression bombs, metadata leaks, and cascading batch upload failures.

## ADR-035: URI Persistence, `SavedStateHandle` & `Room` + `WorkManager` Upload Lifecycle
- **Decision**: Adopt `PIK_ANDROID_URI_PERSISTENCE_AND_WORKMANAGER.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))* separating `ViewModel` UI state, `SavedStateHandle` (lightweight IDs only—never raw bytes/keys/tokens), persistable read-only URI grants (idempotently released after completion), and `Room` (`AttachmentRecordEntity`) + `WorkManager` for durable encrypted background uploads.
- **Rationale**: Prevents duplicate uploads, stale URI crashes, and `TransactionTooLargeException` on Android process recreation.

## ADR-036: Direct URI Streaming, Thumbnails, Option A Send Policy & Play Data Safety (`PIK-ANDROID-MEDIA-05`)
- **Decision**: Adopt `PIK_ANDROID_MEDIA_05_THUMBNAILS_DIRECT_UPLOAD.md` *(archived pre-consolidation doc — see [CLEANUP_AND_REMOVAL_LOG.md](CLEANUP_AND_REMOVAL_LOG.md))*: render `content://` thumbnails directly with bounded Coil sampling, stream/copy with `64 KB` bounded buffers (never `readBytes()`), enforce **Option A** send policy (`ChatAttachmentViewModel.canSendWithAttachments`), and disclose encrypted media collection/processing accurately in Play Data Safety.
- **Rationale**: Eliminates OOM risks on multi-photo uploads and keeps Play Console disclosures truthful.

## ADR-037: 5-Layer Android Security Separation (Keystore, SQLCipher, AES-GCM AAD, Signal, BiometricPrompt)
- **Decision**: Enforce strict separation across `KeystoreCryptoManager` (with `StrongBoxUnavailableException` -> TEE fallback), `EncryptedDatabaseFactory` (Room + SQLCipher with Keystore-wrapped passphrase), `AttachmentAesGcmCipher` (unique 256-bit key, 96-bit nonce, AAD binding `attachmentId | conversationId`), Signal Protocol (`E2eeCipherProvider`), and `BiometricPrompt` local gates.
- **Rationale**: Prevents single-layer assumptions (e.g., treating biometrics as encryption or assuming Room encrypts SQLite by default).

## ADR-038: Gap-Validation Remediation (`NG-01`–`NG-06`) & Pre-Scale Architecture Locks
- **Decision**: Adopt the 6 newly identified security/reliability specifications: (`NG-01`) server-side CSAM hash-matching pipeline (`PIK_TRUST_AND_SAFETY_CSAM_AND_MODERATION_PIPELINE.md`), (`NG-02`) first-message anti-spam rate/age limits, (`NG-03`) rename `ChatMessage.plaintextBody -> decryptedBody` (`@Ignore`), (`NG-04`) India FCM OEM battery exemption guide (`PIK_ANDROID_FCM_OEM_INDIA_GUIDE.md`), (`NG-05`) explicit `SecureRandom` 12-byte GCM IV + `GCMParameterSpec` for attachments, and (`NG-06`) `AppUpdateManager` (`IMMEDIATE` for security-critical patches). Also record recommended paths for the 3 open implementation choices: Supabase Edge Functions (+ Upstash Redis rate limiting), `Tink + HKDF` vs. `libsignal` AGPLv3 review, and DigiLocker DigiAge / Yoti for `18+` verification.
- **Rationale**: Closes all 6 new gaps (`REM-019`, `REM-051`, `REM-052`, `REM-060`, `REM-061`, `REM-062`) from the 70-item remediation audit.

### ADR-039: Complete Exclusion of AI Chatbots/LLMs & Introduction of Human-Operated Customer Support (`F-28`)
- **Date**: 2026-12-06
- **Decision**: All AI chatbot, AI assistant, AI companion, and LLM/external AI provider integrations (OpenAI, ChatGPT, Gemini, Claude, etc.) are permanently excluded from PIK (`F-25` & `AI-INT-001` removed; `ConsentScope.AI_CONVERSATION_ASSIST` and `AiModule.CONVERSATION_ASSISTANT` removed). The deterministic **Analysis / Relationship Analytics** subsystem (`F-14`, `RelationshipAnalyticsEngine`, `PikPulseRanker`) is preserved as a non-AI component. Customer-facing support is replaced by a dedicated **human-operated PIK Customer Support System (`F-28`)** (`You/Profile → Settings → Help & Support`) with 15 categories, an audited ticket lifecycle, RBAC internal staff console, and strict E2EE/secret isolation.
- **Rationale**: Product Owner scope correction ensuring authentic human support, zero LLM dependency, and zero E2EE leakage risk.

### ADR-040: Complete-Product Internal Testing Build, 5-Dimension Feature Eligibility & Research-to-Engineering Framework
- **Date**: 2026-12-06
- **Decision**: Authorize the **Controlled Internal Testing Build** covering the complete approved PIK product (`F-01`–`F-22`, `F-28`, `F-29`, 16 Signature Features, 10 Experience Ecosystem concepts, 6 Celebrations sections, and preserved post-final `F-23`/`F-24`/`F-26`/`F-27` specs) so the Product Owner can evaluate the full ecosystem before commercial/release pruning. Introduce a server-enforced 5-dimension `FeatureEligibilityService` (`Age & Safety`, `Connection Mode & Couple Status`, `User Level`, `Subscription Tier`, `Consent & Geography`) where payment and staging-only `internal_test_override` flags can **never** bypass age, safety, or consent gates. Production launch remains `NO-GO` until `Prompt_80.md` blockers are closed.
- **Rationale**: Prevents premature MVP reduction while keeping authorization, DPDP consent, and research-to-code traceability strictly governed.
