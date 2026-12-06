# Pik Prema Ishq Kadal — Security, Verification & Privacy Architecture

## 1. Authentication & Session Controls
- **Methods**: Phone OTP, Email verification, Google Sign-In, Password auth (hashed, never plaintext).
- **Sessions**: Short-lived access tokens, securely managed refresh tokens, revocable sessions, device management, suspicious login alerts, account recovery, MFA for sensitive actions.

## 2. 18+ Age, Identity & Photo Verification
Keep these three concepts strictly separate:
- **Age Verified**: User meets the strict **18+** requirement (via age declaration + age verification provider; restrict access if not verified).
- **Identity Verified**: An approved, regulated verification provider has checked identity (returns verification result; **avoid storing raw identity documents** unless legally and operationally necessary).
- **Photo Verified**: Selfie-based check confirming consistency with profile photos.
- *Guardrail*: A verified identity never proves personality, intentions, or honesty.

## 3. Security Controls (OWASP MASVS & API Security)
Follow **OWASP MASVS** (authentication, storage, cryptography, network, resilience, privacy):
- **Android**: Android Keystore, encrypted local storage, TLS.
- **Authorization**: RBAC and resource-level policies; PostgreSQL RLS and isolation.
- **Storage**: Encryption at rest, signed expiring URLs for media.
- **API**: Input validation, rate limiting, throttling, abuse controls, managed secrets & rotation.
- **Auditing**: Immutable security event history; never log passwords, tokens, private message contents, or sensitive PII.

## 4. Safety & Moderation Infrastructure
- Block users; report users, messages, profile photos, and inappropriate media.
- Spam detection, abusive account behaviour detection, suspicious mass-messaging detection, impersonation protection, connection-request rate limiting.
- Moderator case management, account restrictions, evidence retention per policy.
- **Mandatory**: Human review for consequential moderation decisions and a formal appeal mechanism.

## 5. Privacy & India Compliance
- Private questionnaire answers must NEVER automatically become public profile attributes.
- Exact real-time location must NEVER be exposed to other users.
- Relationship analytics require clear opt-in/opt-out controls.
- Personal expense records remain private unless explicitly shared.
- AI processing uses only explicitly permitted data.
- Full data portability (user export) and account deletion (revokes sessions and cleans up data per retention obligations).
- **Pre-Launch Legal Review**: Review privacy and legal design against applicable **Indian data protection requirements**, consumer protection requirements, platform rules, and age-verification obligations before launch.

---

## 6. Pik Security Architecture — 8-Layer OWASP MASVS v2 Blueprint

**Architectural Mandate**: Pik Security is a **mandatory cross-cutting foundation** protecting all six pillars (`Discover`, `Connect`, `Chat`, `Social`, `Explore`, `Grow`) from day one—not a separate product or add-on feature. Treat the mobile device as an untrusted environment where a determined attacker may root it, tamper with the APK, inspect network traffic, or extract local files.

### Standards Baseline
- **OWASP MASVS v2** (targeting **MASVS L2** controls for sensitive storage, strong TLS, server-side authorization, MFA for high-risk actions, and protected cryptographic keys—treated as a rigorous baseline, never a claim of unhackability).
- **OWASP MASTG** (hands-on verification & penetration test scope).
- **NIST SP 800-163** (mobile app vetting) & **NIST SP 800-218 (SSDF)** (secure SDLC).
- **Android Official Security Guidance** + **India DPDP Act 2023 / GDPR**.

### The 8 Security Layers

| Layer | Pik Implementation & Controls |
| :--- | :--- |
| **1. Secure Storage** | Android Keystore / StrongBox-backed encrypted local storage (Encrypted Room / Tink / DataStore); **never** store passwords, API keys, tokens, or sensitive PII in plaintext, `SharedPreferences`, logs, screenshots, or exported files; `FLAG_SECURE` on sensitive screens to block recents/screenshots; exclude sensitive files from backups; redact PII/tokens/query params/free-text from logs and crash reports |
| **2. Cryptography** | Server-side password hashing via **Argon2id** (or scrypt/bcrypt); hardware-backed Android Keystore keys where supported; authentication-bound cryptographic keys for financial/highly sensitive records; modern AEAD ciphers (AES-256-GCM / ChaCha20-Poly1305) |
| **3. Authentication** | Phishing-resistant MFA for high-risk actions/accounts (TOTP authenticator, Passkeys/FIDO2, or hardware security keys—never SMS OTP as sole factor); Jetpack `BiometricPrompt` as local unlock (never a replacement for server auth); short-lived access tokens, rotating refresh tokens, server-side revocation, inactivity timeout, breach-password checks, rate limiting, and non-enumerating recovery flows |
| **4. Network Security** | HTTPS/TLS everywhere (`usesCleartextTraffic="false"`), TLS 1.2 minimum (TLS 1.3 preferred) with modern cipher suites; certificate pinning only with a documented backup/key-rotation recovery plan; validate every server response; **zero** embedded API keys or secrets in APK; protect deep links, WebViews, downloads, and audit all third-party SDKs |
| **5. Platform Security** | Least-privilege Android permissions; `android:allowBackup="false"` (unless explicitly encrypted & justified); mark sensitive Activities, Services, BroadcastReceivers, and ContentProviders `exported="false"`; explicit Intents for internal communication; strict validation of all incoming Intents, URIs, and deep links |
| **6. Code Security** | R8 / ProGuard shrinking & obfuscation (as defense-in-depth, never primary security); strip debug symbols and disable debug/verbose logs in release builds; automated dependency/SCA scanning and removal of unused SDKs; Play App Signing + protected release keys |
| **7. Attack Resistance** | Selective Play Integrity API checks, tamper/repackaging monitoring, and runtime integrity signals fed to backend risk/fraud detection; emergency key/token revocation playbooks |
| **8. Privacy** | Privacy-by-design data minimisation, retention limits, explicit consent before AI/analytics access, real DSAR export & permanent deletion/anonymisation |

---

## 7. Five Non-Negotiable Security Rules for Pik

1. **No sensitive secrets inside the APK**: Zero backend credentials, private encryption keys, or admin secrets in client code or resources.
2. **No trusting the Android client**: Every sensitive operation (authorization, financial settlement, verification badges, rank transitions) must be independently authorised by the backend.
3. **Encrypt sensitive information**: Protect PII, tokens, chat caches, and financial records both in transit (TLS 1.2/1.3) and at rest (Keystore-backed encryption + server-side encryption).
4. **Protect private conversations**: Evaluate end-to-end encryption (E2EE) for personal messaging with key management & recovery designed **before** implementation—while honoring the `AGENTS.md` rule never to promise both unrestricted server-side AI analysis and full E2EE.
5. **Test continuously**: Threat modeling, SAST, DAST on rooted test devices, and independent penetration testing are mandatory release gates, not one-time activities.

---

## 8. Pik-Specific High-Value Asset Protections

Special threat-modeling and access-control attention is mandatory for:
- **Private chats & voice messages** (explicit consent before any AI access; never silently used as AI training data).
- **Relationship & compatibility information** (neutral, non-diagnostic, server-authoritative).
- **Personal questionnaires & profile histories** (private answers never leaked to public profiles).
- **Location sharing & date plans** (no raw real-time coordinates exposed without explicit revocable consent).
- **Photos, videos & private memories** (signed expiring URLs, `Consent Centre` media-save controls).
- **Shared expenses, gifts & financial records** (reauthentication for sensitive ledger actions, exact decimal backend ledger).
- **Account impersonation & stalking** (rate limits, anomaly detection, human-reviewed moderation).

---

## 9. Pik Security Acceptance Gate (Production Release Blocker)

Before any production release ships:
- [ ] **Threat model** completed for all new/changed sensitive flows.
- [ ] **OWASP MASVS v2** requirements mapped to implemented controls (targeting MASVS L2 for sensitive assets).
- [ ] **OWASP MASTG**-based static + dynamic security testing completed on rooted/test devices (storage, logs, network, exported components, deep links, backups, clipboard).
- [ ] **Zero unresolved Critical or High** severity vulnerabilities.
- [ ] **Backend authorisation & API security** verified (RBAC, resource-level checks, PostgreSQL RLS, rate limits).
- [ ] **Authentication, MFA, token rotation & account recovery** tested end-to-end.
- [ ] **Independent penetration testing** completed before major releases and major architecture changes.
- [ ] **Data deletion, export & consent withdrawal** verified end-to-end.
- [ ] **Incident response, crash/security telemetry & emergency key/token revocation** procedures tested and ready.

---

## 10. Maximum Security & Privacy Architecture (Zero-Trust & E2EE by Default)

**Core Product Promise**: *No unauthorised access. No accidental exposure. No unnecessary collection. No silent surveillance.*

### 10.1 End-to-End Encryption (E2EE) by Default (`GAP-PROD-004` Resolved)
- **Default Scope**: E2EE by default for **1:1 conversations**, **group conversations**, and **voice messages, photos, videos, and files** sent in private chat.
- **Protocol Properties**: Forward secrecy and post-compromise security via an established, independently reviewed cryptographic protocol; secure identity & device key verification; encrypted backups (if backups are offered).
- **Zero Plaintext Server Access**: Pik's ordinary server infrastructure cannot decrypt private message bodies.
- **AI & Moderation Alignment**: Because Pik cannot decrypt E2EE conversations, server-side AI **cannot** secretly analyse private conversations. AI assistance in chat must use **explicit user-authorised sharing** (sending only the user-selected snippet/prompt) or **on-device processing**. Safety reporting relies on user-submitted reports (attaching reported message evidence with user action) and metadata/abuse heuristics.

### 10.2 Zero-Trust Backend Architecture
- Never trust a request simply because it comes from Pik's own Android app.
- Every request is independently authenticated and authorised (RBAC + ABAC + PostgreSQL RLS + strict user-to-user isolation).
- Short-lived access tokens, refresh-token rotation and revocation, DB-level access restrictions, and strict `local` / `staging` / `production` environment separation.
- Privileged admin access requires phishing-resistant MFA; **no unrestricted database access for ordinary employees**; all administrative operations are immutably audited.

### 10.3 Data Category Protection Matrix

| User Information | Required Protection |
| :--- | :--- |
| **Private messages** | End-to-end encryption (forward secrecy + post-compromise security) |
| **Photos and videos** | Encryption in transit & at rest + private signed access controls (E2EE in private chat) |
| **Personal questionnaires** | Strong encryption and strict access control (private answers never auto-public) |
| **Relationship information** | Highly restricted access, mutual-consent gates |
| **Location** | Explicit revocable consent, coarse precision by default, minimal retention |
| **Financial records** | Encryption + additional reauthentication for sensitive ledger actions |
| **Passwords** | `Argon2id` (or equivalent memory-hard KDF) server-side; never stored on-device |
| **Authentication tokens** | Android Keystore-backed encrypted storage, short TTL, rotation & revocation |
| **AI conversation context** | Explicit user permissions, minimal retention, zero silent training on private chats |
| **Backups** | End-to-end encrypted with protected key management (if offered) |

### 10.4 Information Leak Prevention Matrix

| Potential Leak Surface | Mandatory Pik Protection |
| :--- | :--- |
| **Screenshots** | `FLAG_SECURE` / sensitive-screen protection where appropriate |
| **App switcher previews** | Hide sensitive content in Android recents snapshot |
| **Notifications** | Generic previews by default (no message body on lock screen unless opted in) |
| **Clipboard** | Avoid copying/exposing sensitive content unnecessarily; clear/expire where supported |
| **Crash reports** | Automated scrubbing/redaction of PII, tokens, query params, and free-text content |
| **Application logs** | Never log message contents, passwords, tokens, or sensitive PII |
| **Analytics** | Zero private message content collection |
| **Third-party SDKs** | Strict security review, data minimisation, and minimal SDK footprint |
| **Cloud storage** | Private buckets, encryption at rest, short-lived signed URLs, strict ACLs |
| **Backups** | Exclude sensitive local data (`allowBackup="false"`) unless securely encrypted |
| **Deep links** | Validate and authorise every incoming Intent, URI, and deep-link parameter |
| **Employee access** | Least privilege, zero unrestricted PII access, and immutable audit trails |

### 10.5 Advanced Account Protection & Threat Defenses
- **Account Hardening**: Passkeys (FIDO2), optional authenticator TOTP MFA, Android `BiometricPrompt`, new-device verification, login alerts, active session/device management, remote session revocation, suspicious login detection, non-enumerating account recovery, reauthentication before sensitive changes, and an optional **High-Security Account Mode**.
- **External & Internal Threats**: Defend against DB breaches, API attacks, ATO, compromised devices, phishing, impersonation, malicious SDKs, DoS, insider privilege misuse, and accidental exposure via independent security reviews, privileged-access monitoring, immutable audit trails, and separation of duties.

### 10.6 Verifiable Privacy Promises & Extended Standards
- **User Rights**: Clear collection notices, granular visibility controls, full data download (DSAR), account deletion, transparent retention schedules, AI/location opt-in/opt-out controls, clear security-incident disclosures, and **zero sale of private conversations or personal information**.
- **Target Standards**: `OWASP MASVS v2`, `OWASP MASTG`, `OWASP ASVS` (backend/web), `NIST SSDF`, `NIST Cybersecurity Framework`, `ISO/IEC 27001`, `ISO/IEC 27701`, and `India DPDP Act 2023` — backed by independent penetration testing, cryptographic design reviews, and a responsible vulnerability-disclosure programme (VDP).

### 10.7 Honest Security Limitations
No responsible engineering team can promise an app is 100% unhackable or leak-proof:
- A compromised/rooted phone can expose data while displayed on screen.
- Another person can physically photograph a screen.
- Network metadata (IP addresses, connection timestamps, routing metadata) may remain observable even with E2EE.
- Account recovery flows inherently introduce trade-offs between usability and attack surface.
- OS or third-party service vulnerabilities can impact the app.
Pik's commitment is to minimise these risks, bound blast radius, and detect and respond rapidly.

---

## 11. Permanent Pik Engineering Security Policy (10 Mandatory Rules)

1. Security is mandatory for every feature, not optional.
2. Privacy is the default, **not** a premium subscription tier.
3. Private conversations are **end-to-end encrypted by default**.
4. No employee gets unrestricted access to personal information.
5. No private information is used for advertising.
6. No covert AI analysis of private conversations.
7. No sensitive information in logs or analytics.
8. No production release with unresolved Critical or High-severity security vulnerabilities.
9. Every major release undergoes security testing.
10. Every security incident has a documented response and user-notification process.

---

## 12. E2EE Protocol & Hybrid Data Architecture Reference
- **Full Technical Specification**: See [PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md](PIK_E2EE_AND_HYBRID_DATA_ARCHITECTURE.md) (`v1.0` · 6 December 2026) for Signal Protocol foundations (`X3DH/PQXDH`, `Double Ratchet`), prekey lifecycle & offline delivery, multi-device session management, encrypted media/attachment key-wrapping, 9-class data classification, and India payment/privacy boundaries (never storing UPI PIN, OTP, CVV, or raw PAN).

---

## 13. Advanced 5-Layer Android Security Separation (`ADR-037`)
- **Android Keystore** (`KeystoreCryptoManager` with `StrongBoxUnavailableException` -> TEE fallback): Protects device-held wrapping keys.
- **SQLCipher + Room** (`EncryptedDatabaseFactory`): Protects local database contents using a Keystore-wrapped random passphrase zeroed after DB open.
- **AES-256-GCM** (`AttachmentAesGcmCipher`): Protects photo/file attachments with unique 256-bit per-attachment keys, 96-bit nonces, and AAD metadata binding (`attachmentId | conversationId`).
- **Signal Protocol** (`E2eeCipherProvider`): Protects message and session confidentiality (forward secrecy + post-compromise security).
- **BiometricPrompt**: Controls local access to sensitive screens/actions (`BIOMETRIC_STRONG or DEVICE_CREDENTIAL`), never replacing E2EE or server-side authorization.
- **Consolidated Messaging & Photo Security Reference**: Aligned with `PIK_Android_Messaging_Photo_Security_Architecture.md` (TLS 1.3, Signal `Double Ratchet`, AES-256-GCM attachments, Keystore + StrongBox/TEE fallback, Room + SQLCipher, `BiometricAuthPolicy`, MLS group encryption, safety-number verification, private media cache, and device/session revocation).
