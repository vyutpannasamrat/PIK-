# STAGE 0 (STEP 0.2) — THREAT MODEL (`OWASP MASVS v2 L2`) & INDIA DPDP COMPLIANCE CHECKLIST

**Status**: Stage 0 · Step 0.2 Complete (`Prompt_51`–`Prompt_60` + `Prompt_80.md` Blockers #8 & #9)  
**Cross-References**: [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md) (`ADR-017`, `ADR-018`) | [PRE_CODE_ARCHITECTURE_LOCKS.md](PRE_CODE_ARCHITECTURE_LOCKS.md) (`ADR-019`)

> **Note**: This document establishes the engineering threat model and technical compliance checklist. Qualified legal counsel review in India is still required prior to public production launch (`AGENTS.md` Section 2 & `Prompt_80.md` Blocker #9).

---

## 1. High-Value Assets, Threat Actors & Attack Surfaces

- **Assets**: (A1) Auth credentials/refresh tokens/passkeys, (A2) E2EE identity & session keys + local Room chat DB, (A3) Private questionnaire answers & relationship/compatibility records, (A4) Location & date plans, (A5) Photos/videos/voice notes/memories, (A6) `DUO WALLET` financial ledger & receipts, (A7) Admin/moderation privileges.
- **Threat Actors**: External API/network attacker, rooted/malware-infected client device, malicious/stalking user, credential-stuffing/scam botnet, curious/compromised insider.

---

## 2. STRIDE Threat Model & Mandatory Mitigations (`OWASP MASVS v2 L2`)

| ID | Threat / Abuse Case | STRIDE | Target Asset | Mandatory Technical Mitigation | Verification Test |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **`TM-01`** | Stolen refresh token or rooted-device DB extraction | Info Disclosure | A1, A2 | Android Keystore / StrongBox hardware-backed keys, Encrypted Room, short-lived JWTs + rotating refresh tokens with reuse detection | MASTG rooted-device DB & SharedPrefs inspection |
| **`TM-02`** | Server compromise or DBA snooping private messages | Info Disclosure / Tampering | A2, A5 | **E2EE by default** (1:1 & group, forward secrecy + post-compromise security); zero plaintext chat bodies on server; zero unrestricted employee DB access | Inspect DB/server payloads for ciphertext-only storage |
| **`TM-03`** | MITM / SSL stripping / rogue proxy | Info Disclosure / Tampering | A1–A6 | `usesCleartextTraffic="false"`, TLS 1.2+ (1.3 preferred), pinned high-risk endpoints with documented backup key rotation | Network proxy interception test (mitmproxy/Burp) |
| **`TM-04`** | Client tampering to bypass `18+` gate, financial splits, or ranks | Elevation of Privilege | A3, A6 | **Zero Client Trust**: Server enforces `18+` eligibility, mutual-consent rank state machine, and exact-decimal `DUO WALLET` calculations | Negative API tamper tests (forged client payloads rejected) |
| **`TM-05`** | Intent/Deep-link hijacking or exported component abuse | Spoofing / EoP | A1, A2 | `android:allowBackup="false"`, sensitive components `exported="false"`, strict URI/Intent allowlist & auth check before routing | MASTG exported-component & deep-link fuzzing |
| **`TM-06`** | Screenshot, recents snapshot, clipboard, or log leakage | Info Disclosure | A2–A6 | `FLAG_SECURE` on sensitive screens, generic lock-screen notification previews default, automated log/crash PII/token redaction | Logcat + crash-payload + recents snapshot audit |
| **`TM-07`** | Stalking via live location or cross-mode profile leakage | Info Disclosure | A4, A3 | Coarse location by default; live location requires explicit revocable timer; strict DB/API isolation between `Dating` and `Friends`/`Circles` | Cross-mode query & revoked-location API tests |
| **`TM-08`** | Account takeover (ATO) & non-enumerating recovery abuse | Spoofing | A1 | Passkeys/TOTP MFA, `Argon2id` server hashing, breached-password check, rate limits, non-enumerating recovery, reauth before sensitive changes | Auth brute-force, enumeration & session-revocation tests |
| **`TM-09`** | Silent AI scraping or prompt injection of private data | Info Disclosure / Repudiation | A2, A3 | Zero server-side AI on E2EE chats without explicit snippet share; per-feature consent token enforced server-side | AI consent-revocation & zero-leakage tests |
| **`TM-10`** | Insider privilege misuse in Admin / Moderation | EoP / Repudiation | A7 | Admin MFA, JIT temporary elevation, separation of duties, immutable audit logs for every admin read/action | Admin RBAC & immutable audit-log verification |

---

## 3. India DPDP Act 2023 & `18+` Technical Compliance Checklist

| Control ID | Legal / Regulatory Requirement | Pik Technical Implementation | Pre-Launch Gate |
| :--- | :--- | :--- | :--- |
| **`DPDP-01`** | **Notice & Free, Specific, Informed Consent** | Granular `Consent Centre` notices in plain English + Indian languages; separate opt-ins for AI, analytics, location, and discovery modes | Legal counsel sign-off |
| **`DPDP-02`** | **Verifiable `18+` Adult Boundary (Model A)** | Hard `18+` gate across the entire app (`ADR-024`); separate Age vs. Identity vs. Photo verification; fail-closed if age confidence insufficient; no raw ID storage unless legally mandated | Age-assurance provider review |
| **`DPDP-03`** | **Data Minimisation & Purpose Limitation** | Private questionnaire answers never auto-public; zero advertising use of private data; zero forced contact-book upload | Schema & SDK audit |
| **`DPDP-04`** | **Right to Access & Data Portability (`PIK-DAT-001`)** | Asynchronous signed JSON + Media ZIP export (`WorkManager` + backend) + on-device E2EE chat export | E2E DSAR export test |
| **`DPDP-05`** | **Right to Erasure & Consent Withdrawal** | Immediate token revocation & private data purge; non-identifying **Tombstones** in shared memories; pseudonymised immutable financial ledger (`GAP-PROD-006`) | E2E deletion & retention test |
| **`DPDP-06`** | **Security Safeguards & Breach Notification** | `OWASP MASVS v2 L2` + `ASVS` + `ISO 27001/27701` alignment; documented 72-hour/statutory incident response & user-notification playbook | DR & incident drill |
| **`DPDP-07`** | **Grievance Redressal & Human Appeals** | In-app Grievance Officer contact, report tracking, and mandatory human review + appeal route for consequential moderation bans | Moderation SLA & counsel check |
