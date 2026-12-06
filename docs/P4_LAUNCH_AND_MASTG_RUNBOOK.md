# STAGE 5 (P4) — LAUNCH, OWASP MASTG & DISASTER RECOVERY RUNBOOK (`F-17`)

**Status**: Pre-Launch Verification & Operations Runbook (`v1.0`)  
**Cross-References**: [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md) | [THREAT_MODEL_AND_DPDP_CHECKLIST.md](THREAT_MODEL_AND_DPDP_CHECKLIST.md) | [INFRA_COST_AND_QA_PLAN.md](INFRA_COST_AND_QA_PLAN.md)

---

## 1. Local & CI Build Verification Commands

*(Requires Android SDK API 35 + Java 21 + Gradle wrapper JAR generated via `gradle wrapper --gradle-version 8.10.2`)*
1. **Unit Tests (All 34 Modules)**: `./gradlew testDebugUnitTest --stacktrace`
2. **Debug APK Build**: `./gradlew :app:assembleDebug`
3. **Release R8 Hardened Build**: `./gradlew :app:assembleRelease` (strips `android.util.Log.v/d/i` via `app/proguard-rules.pro`)
4. **PostgreSQL Migrations + Rollback Drill** (`local`/`staging`):
   - Apply `0001_p0_core_schema.sql` -> `0002_p1_mvp_core.sql` -> `0003_p2_social_portal_finance.sql` -> `0004_p3_intelligence_pulse_admin.sql`
   - Verify rollback scripts `0004_*_rollback.sql` .. `0001_*_rollback.sql` cleanly reverse schema changes.

---

## 2. Production Third-Party Integrations (`BLOCKED` Until Live Credentials)
Per `AGENTS.md` Section 7, no credentials are invented or hardcoded. Supply via secure CI/CD & server secret manager before production:
- Phone OTP / SMS Gateway
- Regulated `18+` Age & Identity Verification Provider
- WebRTC `STUN/TURN/SFU` Relay Credentials
- FCM Server Credentials & Google Play Billing Service Account

---

## 3. Nine-Item Pik Security Acceptance Gate (Production Launch Blocker)
- [ ] Threat model (`TM-01`–`TM-10`) verified against implemented controls.
- [ ] **OWASP MASVS v2 L2** mapped & **OWASP MASTG** dynamic tests passed on rooted test device (storage, logs, network, exported components, deep links, backups, clipboard).
- [ ] Zero unresolved Critical or High vulnerabilities.
- [ ] Backend authorisation, RLS & rate limits verified.
- [ ] Auth, Passkeys/MFA, token rotation & non-enumerating recovery tested.
- [ ] Independent penetration testing completed.
- [ ] DSAR export ZIP & Tombstone deletion (`DsarAccountLifecycleCoordinator`) verified E2E.
- [ ] India DPDP Act 2023 + `18+` Model A counsel sign-off obtained (`DPDP-01`–`DPDP-07`).
- [ ] Backup/restore DR drill (RTO/RPO) & emergency key/token revocation tested.
