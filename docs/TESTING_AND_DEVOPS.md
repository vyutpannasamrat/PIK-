# Pik Prema Ishq Kadal — Testing Strategy, DevOps & Observability

## 1. Quality Engineering & Testing Matrix
Automated testing is required across all layers:
- **Unit**: Individual business functions & state machines.
- **Integration**: Database (migrations, RLS, transactions) and API interactions.
- **UI**: Compose screen and Navigation 3 behaviour.
- **End-to-End**: Complete user journeys.
- **Security**: Authentication, authorization, OWASP MASVS checks.
- **Load / Stress / Soak**: Concurrent users, beyond-capacity behaviour, prolonged stability.
- **Network**: Slow, interrupted, and offline/reconnection behaviour.
- **Compatibility & Accessibility**: Android device matrix, screen readers, contrast.
- **Regression**: Existing features after updates.

### Critical Test Scenarios (Mandatory Expected Outcomes)
1. User blocks another user during an active conversation.
2. User deletes their account while media uploads are pending.
3. Two people update a shared expense simultaneously (optimistic concurrency).
4. A person ends a connection while a settlement is pending.
5. A notification is delivered twice (deduplication/idempotency).
6. User logs in on multiple devices (multi-device sync & session management).
7. Chat message is sent while the network disconnects (Room offline queue -> retry -> sequence order).
8. User changes their discovery intention (Friends / Dating / Casual).
9. Verification request fails (18+ gate enforced).
10. Recommendation service becomes unavailable (graceful degradation).
11. AI service exceeds its timeout (fallback response).
12. Reminder is due while the user is offline.

---

## 2. DevOps & CI/CD
- **Environments**: `local`, `staging`, `production` — completely separate databases, credentials, storage buckets, and external API keys. Development testing must NEVER modify production records.
- **Pipeline (GitHub + GitHub Actions)**: Commit -> Automated checks (lint, unit tests, integration tests, security scans) -> Build Android APK/AAB (Gradle) -> Staging deployment -> Acceptance tests -> Manual/gated release approval -> Production release (Play Console / backend).
- **Tooling**: Gradle, Docker, Terraform or OpenTofu (IaC), Managed cloud initially.

---

## 3. Observability (OpenTelemetry)
Use **OpenTelemetry-compatible** structured logging, metrics, and distributed tracing:
- **Application**: Crashes (Firebase Crashlytics or equivalent), ANRs, cold startup times, UI rendering (Macrobenchmark), battery consumption.
- **Backend**: API latency (p50/p95/p99), request failures, DB latency, connection pools, CPU/memory, queue depth, background job failures, AI latency, infrastructure costs.
- **Business**: Registration conversion, verification completion, match conversion, message delivery success, retention, recommendation engagement, feature adoption. (Never treat message counts or chat time as measures of relationship success.)
- **PII Guardrail**: Never log passwords, auth tokens, private message contents, or sensitive PII.

---

## 4. Backup & Disaster Recovery
- Automated database backups + point-in-time recovery (PITR).
- Object storage versioning; encrypted backup storage.
- Defined **RTO** (Recovery Time Objective) and **RPO** (Recovery Point Objective).
- **Periodic recovery drills**: A backup never restored in a test environment is not a proven recovery system.
