# PIK Trust & Safety — CSAM Detection, First-Message Anti-Spam & Moderation Pipeline

**Status**: Approved Security & Legal Baseline (`NG-01`, `NG-02`, `REM-051`, `REM-052`, `ADR-038`)  
**Cross-References**: [SECURITY_AND_PRIVACY.md](SECURITY_AND_PRIVACY.md) | [PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md](PIK_TRUST_SAFETY_AND_PLATFORM_SYSTEMS.md)

---

## 1. Server-Side CSAM Detection Pipeline (`NG-01` / `REM-051`)
- **Legal Mandate**: Mandatory compliance with India **IT Act 2000 §67B**, **POCSO Act**, and Google Play Child Safety Standards.
- **Pipeline** *(for all non-E2EE public/profile/feed/story media and any user-reported media)*:
  1. Upload to private quarantined object-storage prefix.
  2. Run server-side perceptual hash-matching (**Microsoft PhotoDNA** via Azure Content Moderator or **Google SafeSearch / CSAM Hash API** — `BLOCKED` until vendor API keys are provisioned) **before** any signed download URL is issued.
  3. On match: immediately block URL issuance, delete/quarantine object, suspend uploader pending mandatory legal reporting, and log an immutable `security_audit_logs` record.
- **E2EE Boundary**: For E2EE chat media, server cannot scan ciphertext; safety relies on user-initiated report forwarding (attaching decrypted reported media with explicit reporter consent) + server-side hash check upon report submission.

---

## 2. First-Message Anti-Spam & New-Account Guardrails (`NG-02` / `REM-052`)
- **Rate Limits (Redis/Upstash-backed)**:
  - Accounts `< 30 days` old: max **10 unique unmatched recipients/day** (max 3 cold intros/hour).
  - Established accounts: max **50 unique unmatched recipients/day**.
- **24-Hour New-Account Hold / Triage**: Accounts `< 7 days` old with suspicious burst velocity are held for moderation/captcha-free risk verification before cold-intro delivery.
- **Scam & Phishing Heuristics**: Server-side metadata/heuristic + user-reported first-message classifier flagging off-platform lures (*"WhatsApp me"*, *"Telegram"*, suspicious shortened URLs, financial solicitation).
