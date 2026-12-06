# STAGE 0 (STEP 0.3) — QUANTIFIED INFRASTRUCTURE, COST BASELINE & EXECUTABLE QA PLAN

**Status**: Stage 0 · Step 0.3 Complete (`Prompt_68.md` + `Prompt_76.md` + `Prompt_80.md` Blockers #10 & #14)  
**Cross-References**: [SYSTEM_ARCHITECTURE.md](SYSTEM_ARCHITECTURE.md) | [TESTING_AND_DEVOPS.md](TESTING_AND_DEVOPS.md) | [THREAT_MODEL_AND_DPDP_CHECKLIST.md](THREAT_MODEL_AND_DPDP_CHECKLIST.md)

---

## 1. Infrastructure Topology & Cost Baseline (Supabase-First Modular Monolith)

Starts as a clean modular monolith across **3 isolated environments** (`local`, `staging`, `production`) — never 20 premature microservices.

| Component | Stage 1–2 (V1 Alpha / Single-Metro Beta: ~1k–10k MAU) | Stage 3–5 (V2–V3 Scale: ~50k–100k MAU) | Notes / Cost Guardrails |
| :--- | :--- | :--- | :--- |
| **Core Backend & DB** | Supabase Pro + Postgres (`PostGIS`, `pgvector`, `RLS`, `Outbox`) | Dedicated Postgres Compute + Read Replica + PgBouncer | Exact-decimal financial ledger; zero media blobs in DB |
| **Object Storage & CDN** | Private Supabase/S3 buckets + signed expiring URLs | Private S3 + CloudFront/Cloudflare CDN + async WebP/H.264 worker | Client compression before upload; Data Saver mode |
| **Realtime & Push** | Supabase Realtime / WS gateway + FCM | Dedicated WS cluster + Redis pub/sub + FCM | Zero plaintext E2EE payloads in push notifications |
| **WebRTC Calls (V2)** | Managed STUN/TURN (metered per-GB) | Managed TURN + SFU for group calls (`F-10`) | Introduced in **P2**, not P0/P1 |
| **Verification & SMS OTP** | Metered OTP + Age/Selfie verification provider (`BLOCKED` until keys provisioned) | Volume-tiered provider contracts | Never invent/hardcode vendor keys (`AGENTS.md`) |
| **Observability & CI/CD** | GitHub Actions + OpenTelemetry + Sentry (PII-redacted) | Full OTel traces/metrics + Grafana alerts | 100% PII/token scrubbing enforced |
| **Estimated Monthly Infra Range** | **~₹4,500 – ₹18,000 / mo** (`~$55–$220`) | **~₹45,000 – ₹1,80,000 / mo** (`~$550–$2,200`) | Driven primarily by media egress, TURN relay & verification checks |

*(Human moderation & support staffing scales with active metro cohort: 1 part-time/on-call moderator for V1 beta -> dedicated 24/7 rotation + Grievance Officer before public scale.)*

---

## 2. Executable QA & Security Verification Plan

| Test Layer | Tooling & Scope | Execution Cadence | Pass Gate |
| :--- | :--- | :--- | :--- |
| **1. Unit & Domain Invariants** | JUnit 5, Turbine (`StateFlow`), Kotlin Coroutines Test | Every PR (CI) | `100%` pass on E2EE state machine, `DUO WALLET` exact-decimal math, gift!=debt, 18+ gate, $Q_i$ selection |
| **2. Database & Migration** | PostgreSQL testcontainers / Supabase local CLI | Every PR touching SQL | Up + Down rollback migrations succeed; RLS blocks cross-user reads |
| **3. UI, 6-State & Accessibility** | Compose UI Test, Roborazzi/screenshot, TalkBack audit | Every PR touching UI | All 6 states (`Loading/Success/Empty/Error/Offline/Disabled`) + 48dp touch targets + WCAG AA contrast |
| **4. Integration & Offline Sync** | Room + MockWebServer / local backend E2E | Nightly / Pre-merge | Offline queue -> reconnect delivers in sequence with 0 duplicates |
| **5. Performance & Macrobenchmark** | Jetpack Macrobenchmark, Baseline Profiles | Weekly / Pre-release | Cold start & chat thread open `<100ms` (cached); 60fps scroll |
| **6. OWASP MASTG Security** | Static (Detekt/Lint/SCA) + Dynamic on rooted device (`TM-01`–`TM-10`) | Every release candidate | Zero secrets in APK, zero PII in logs, `FLAG_SECURE`, TLS 1.2/1.3 enforced |
| **7. Independent Pen-Test & DR Drill** | External pen-test + backup restore verification | Before P4 Production Launch | Zero unresolved Critical/High findings; RTO/RPO verified |
