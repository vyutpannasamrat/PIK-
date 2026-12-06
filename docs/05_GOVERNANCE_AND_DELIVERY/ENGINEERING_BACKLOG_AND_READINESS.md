# Pik Engineering Backlog, QA, Cost & Development Readiness Gate

## 1. Build Priority Stages (`P0`–`P4`)
- **Stage 1 (`P0`)**: Modular Repo, Auth & Sessions, Core PostgreSQL/Room Schema, Design System (`F-01`–`F-04`) — *Scaffolded (`IMPLEMENTED_UNVERIFIED`)*.
- **Stage 2 (`P1`)**: Profile/18+ Verification, Adaptive Questionnaire, 3-Mode Discovery, E2EE Chat, Human Customer Support (`F-28`), Feature Eligibility (`F-29`) — *Backend Node verified (`18/18`); Android/live providers pending*.
- **Stage 3 (`P2`)**: Social, Stories, WebRTC Calls, Connection Portal, `DUO WALLET` & Gifts, Celebrations (`Module Y`), Experiences (`F-19`) — *Scaffolded*.
- **Stage 4 (`P3`)**: Multi-Engine Recommendations, Non-AI Relationship Analytics (`F-14`), Promises/FCM, Admin Moderation, `Pik Pulse` (`F-21`) — *Scaffolded*.
- **Stage 5 (`P4`)**: Scale, Load Testing, OWASP MASTG Rooted Audit, Pen-Test, Backup/DR Drills, Single-Metro India Launch (`F-17`).
- **Post-Final (`FUTURE` per `ADR-016` / `ADR-040`)**: `F-23` Events, `F-24` Creator, `F-26` Safety Expansion, `F-27` Business. *(Internal testing build exposes full approved ecosystem on `staging` for PO evaluation.)*

## 2. QA, Testing & OWASP MASTG Runbook
- **7-Layer QA**: Unit tests (Kotlin + Node `node --test`), HTTP contract tests, Room `MigrationTestHelper`, Compose UI & TalkBack accessibility (`200%` font scale, `48dp` targets), Macrobenchmark startup (`<2s`), Load testing (10k concurrent WS), OWASP MASTG L2 rooted-device dynamic inspection.
- **CI/CD**: `.github/workflows/android-ci.yml` (`GIT_DEFAULT_HASH=sha256`, Node 24 backend tests, Gradle 8.11.1 `testDebugUnitTest`, `assembleDebug`, `bundleRelease`) + `.github/dependabot.yml`.

## 3. Readiness Gate (`GO` / `NO-GO`)
- **Production Launch**: **`NO-GO`** until the **17 Mandatory Blockers** are closed:
  1. Complete documentation consistency *(Done via `00_DOCUMENTATION` consolidation)*.
  2. Full research-to-code traceability *(Done in `RESEARCH_SOURCE_SURVEY_AND_TRACEABILITY.md`)*.
  3–4. Formal PO baseline sign-off on requirements & architecture.
  5–7. Independent scientific review, usability validation, and technical benchmarks.
  8–9. Formal security pen-test & India DPDP legal counsel sign-off (`GAP-002`).
  10. Quantified production infra & operating-cost model.
  11–14. Executable Android Gradle CI pass, live Supabase/Firebase/OTP/Age/STUN-TURN/PhotoDNA/Malware vendor provisioning.
  15–17. Production ops ownership, human moderation & Customer Support (`F-28`) staffing plan, final PO launch authorization.
- **Controlled Internal Testing Build (`staging`)**: **`CONDITIONAL GO` (`ADR-040`)**.
