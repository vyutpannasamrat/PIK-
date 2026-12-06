# PIK — Security, Privacy, E2EE & Hybrid Data Architecture

**Consolidated research and engineering specification**  
**Version:** 1.0  
**Research date:** 6 December 2026  
**Status:** Architecture baseline — decisions requiring implementation validation are explicitly marked.  
**Source Integrated**: `PIK_Security_Privacy_E2EE_Architecture_Research.md` (`ADR-033`)

---

## 1. Purpose and Scope

Consolidates Pik's E2EE, offline-delivery, hybrid local/cloud storage, and mobile/backend security requirements into one engineering reference:
- Secure Android application architecture (`AndroidKeyStore`, `StrongBox`, `BiometricPrompt`, avoiding deprecated `EncryptedFile`/`EncryptedSharedPreferences`/`MasterKey`).
- One-to-one E2EE messaging (`PQXDH`/`X3DH`, `Double Ratchet`, `Sesame` multi-device session management).
- Prekey publication, atomic one-time prekey (`OPK`) reservation, depletion fallback, and offline message delivery.
- Group messaging (`Signal group` vs. `IETF MLS RFC 9420`) and membership epoch rotation.
- Encrypted image and file sharing (EXIF/GPS stripping, per-attachment AEAD key wrapped inside E2EE envelope).
- Hybrid local/cloud 9-class data classification, metadata minimization, Play Integrity, certificate pinning, India DPDP Act 2023 / DPDP Rules 2025, RBI 2026 Card-based Transaction Directions, OWASP MASVS/MASTG verification, and 6 release gates.

---

## 2. Executive Architecture Decisions & Core Security Principles

1. **Encrypt private conversations on the sender's device.** Backend receives and relays ciphertext only; never plaintext or message-decryption keys.
2. **Decrypt only on authorized recipient devices.** Each enrolled device has its own cryptographic identity/session state.
3. **Do not invent cryptographic protocols.** Adopt a maintained, reviewed implementation of a recognized protocol (never hand-coded X3DH/Double Ratchet or ad-hoc AES/RSA).
4. **Keep private keys and session secrets on devices.** Publish only public identity/prekey material to the key directory.
5. **Separate E2EE content from ordinary customer records.** Profile, discovery, payment, moderation, and messaging data have distinct access and retention domains.
6. **Treat the client as untrusted.** Backend authorization, validation, rate limiting, and fraud controls are mandatory.
7. **Minimize collection.** Explicit consent and retention limits.
8. **Make security verifiable.** Map controls to OWASP MASVS/MASTG and pass independent penetration testing.

> **Critical Boundary**: Server-side encryption at rest protects cloud-managed data against some storage compromises, but it does **not** make profile/discovery data end-to-end encrypted. E2EE applies strictly where only endpoints hold decryption keys.

---

## 3. Data Classification & Storage Policy (9 Classes)

| Data Class | Examples | Storage Location | Protection Requirement |
| :--- | :--- | :--- | :--- |
| **E2EE content** | Text, voice notes, private chat media | Device + ciphertext relay/object storage | Encrypt before upload; server has no content key |
| **E2EE session state** | Ratchet state, private identity/prekey keys | Device only | Keystore-protected wrapping key; never send to backend |
| **Public cryptographic material** | Identity public keys, signed prekeys, OPKs | Key directory | Integrity, authorization, versioning, anti-abuse |
| **Account identity** | Email/phone/login identifiers | Backend identity service | Minimize, encrypt at rest, strict access |
| **Profile & preferences** | Bio, interests, questionnaire responses | Backend + limited local cache | Field-level classification, least privilege, deletion |
| **Location** | Coarse/precise coordinates, shared location | Only when feature is used | Explicit permission, purpose limitation, short retention |
| **Financial metadata** | Merchant, amount, date, category, provider ref | Restricted financial service | **Never** store UPI PIN, OTP, bank password, CVV, or raw PAN |
| **Operational metadata** | Delivery state, timestamps, device IDs | Backend | Minimize; retention and access controls |
| **Admin/audit records** | Admin actions, exports, access events | Restricted audit store | Append-only / immutable controls |

- **Metadata Is Not Ciphertext**: Avoid plaintext previews, subject lines, filenames, GPS/EXIF, and unnecessary identifiers in logs or push payloads. Do not make blanket "zero-knowledge" claims if Pik reads profile/account/transaction summaries.

---

## 4. E2EE Messaging Architecture

### 4.1 Protocol Selection & Adapter Boundary
- **1:1 Async Messaging**: Maintained Signal Protocol-compatible implementation (`PQXDH` preferred where supported; `X3DH` foundational reference; `Double Ratchet`; `Sesame` multi-device design).
- **`libsignal` Caveat**: `libsignal` explicitly warns that external use is unsupported and APIs may change without notice—wrap it behind Pik's own `E2eeCipherProvider` adapter (`feature/chat`) and complete license, maintenance, and API-stability review before production adoption.
- **Key Separation**: Never reuse the same key across identity, file encryption, database encryption, and token signing.

### 4.2 Public Prekey Directory & X3DH / Double Ratchet Lifecycle
- Device publishes `account_id`, `device_id`, `identity_public_key`, `signed_prekey_id`, `signed_prekey_public_key`, `signed_prekey_signature`, `one_time_prekey_ids[]`, `one_time_prekey_public_keys[]`, `protocol_version`, `created_at`, `expires_at`.
- **Offline & OPK Depletion**: Server must atomically reserve/consume OPKs (never issuing the same OPK twice), rate-limit bundle fetches against OPK-draining attacks, and support last-resort signed-prekey fallback (`DH1 || DH2 || DH3` without `DH4`) while clients replenish OPKs when online.
- **Double Ratchet**: Persist ratchet state atomically, bound skipped-message keys, enforce replay/duplicate detection, and never log plaintext, keys, or serialized ratchet state.
- **Key Changes & Verification**: Provide QR safety-number/fingerprint comparison, clear key-change warnings (never silently accept unexpected identity-key changes for established contacts), and future key-transparency auditing.
- **Multi-Device**: Each device is an independent cryptographic endpoint; link via QR-authenticated trusted-device ceremony; new devices must not silently expose historical messages; revoked devices stop receiving future messages immediately.

---

## 5. Group Messaging
- Evaluate Signal group implementation vs. **IETF MLS (RFC 9420)**; **never** invent a custom "one shared AES key" group scheme.
- Encrypt membership/control events, rotate group cryptographic state on every membership change, block removed members from future messages, and prevent newly added members from automatically reading prior history.

---

## 6. Encrypted Image & File Sharing
1. Validate type/size in app-private storage; strip EXIF/GPS metadata by default.
2. Generate fresh random per-attachment AEAD key (`AES-GCM` or `XChaCha20-Poly1305`); encrypt locally (authenticated chunking for large files). **Generate the 12-byte GCM IV explicitly via `SecureRandom().nextBytes(ByteArray(12))` and pass it via `GCMParameterSpec(128, iv)`—never rely on implicit JCA provider IV generation.**
3. Upload **only** ciphertext blob to private object storage with random non-semantic object names and short-lived scoped URLs.
4. Carry attachment ID, locator, algorithm/version, nonce/IV, and wrapped key **only inside the E2EE message envelope**.

---

## 7. Android Device Security, Backend Controls & Resilience
- **Keystore & Storage**: Wrap local private/session state with hardware-backed `AndroidKeyStore` / `StrongBox` (`KeystoreCryptoManager`). **Avoid deprecated `EncryptedFile`, `EncryptedSharedPreferences`, and `MasterKey`**; use Tink / SQLCipher / Keystore-backed DataStore.
- **Biometrics**: Use `BiometricPrompt` for high-risk confirmations/key unlock (not every ordinary message; never as the sole recovery mechanism).
- **Play Integrity & Pinning**: Use Play Integrity as one server-side risk signal (never as auth or proof of honesty). If SPKI pinning is used, always ship backup pins and tested rotation/recovery.
- **Location & Payments**: Coarse location first; zero silent tracking; integrate payments via official gateway APIs only; verify compliance with **RBI 2026 Digital Payments — Card-based Transaction Directions** and **India DPDP Act 2023 / DPDP Rules 2025** via qualified Indian counsel before launch.

---

## 8. Acceptance Criteria & Six Release Gates

### Mandatory Release Gates
1. **Architecture Gate**: Approved threat model, data-flow diagram, protocol/library decision, data classification.
2. **Implementation Gate**: Code review, dependency/license/SBOM review, secure storage & API authz tests.
3. **Integration Gate**: Multi-device, offline delivery, OPK depletion, group membership epochs, attachment key-wrapping tests.
4. **Security Gate**: `OWASP MASVS/MASTG` assessment + independent penetration test + remediation evidence.
5. **Privacy / Legal Gate**: Privacy notice, consent, retention/deletion, vendor contracts, India DPDP & RBI legal review.
6. **Production Gate**: Incident response, key rotation, monitoring, encrypted backup restore drill, JIT admin access controls.

> **Final Engineering Position**: Pik's servers relay ciphertext and distribute public prekeys without holding conversation decryption keys—a promise only claimed publicly after protocol integration, key verification, attachment encryption, and independent penetration testing pass all 6 gates.
