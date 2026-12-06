Prompt 53 — Authentication, authorisation and account security
Research objective: Securely establish who is signing in, what they are permitted to do, and how accounts and privileged systems are protected.
1. Research findings
Authentication, identity proofing and authorisation must be separate systems:
- Authentication (AuthN): Is this the account holder?
- Identity proofing: What real-world identity, if any, has been verified?
- Age assurance: Is the person eligible to use the relevant product features?
- Authorisation (AuthZ): Is this authenticated account permitted to perform this action?
A phone number being verified does not establish a person's legal identity. A government ID check does not prove that the account holder is honest or safe. A verification badge must describe exactly what was verified.

NIST's current Digital Identity Guidelines are SP 800-63-4, published in July 2025. They cover identity proofing, authentication, authenticators and federation. OWASP's current guidance provides additional application-level controls. csrc.nist.gov+2

2. Recommended authentication design
Capability	Proposed approach
Primary login	Passkeys using platform-supported public-key authentication
Alternative login	Verified email or phone with secure fallback
Sensitive actions	Step-up authentication
Administrator login	Separate identity provider and phishing-resistant MFA
Biometrics	Use device biometric authentication locally; avoid storing raw biometric templates
Account recovery	Verified recovery channels, risk checks, notifications and recovery delays for high-risk changes
Session management	Server-controlled sessions, rotation, revocation and device/session list
Suspicious login	Risk-based detection and user notification
Passkeys should be a preferred login method because they use public-key cryptography and are designed to resist common phishing attacks. They should not become the only recovery route: users lose devices, change phone numbers and occasionally lose access to their platform accounts.

Passwords, where supported, must never be stored in plaintext. OWASP recommends dedicated password-hashing algorithms such as Argon2id, bcrypt or PBKDF2, with unique salts. Session tokens must be unpredictable, protected and invalidated when no longer authorised. OWASP Cheat Sheet Series+2

3. Pik's permission architecture
Use role-based access control (RBAC) combined with attribute-based checks (ABAC).
- User: Can access and change their own permitted records.
- Connection participant: Can access only the shared information explicitly available to both participants.
- Group member: Can access group resources according to membership and role.
- Moderator: Can access only the moderation records and evidence required for assigned cases.
- Support agent: Can perform limited support operations, not unrestricted account impersonation.
- Administrator: Can manage platform configuration through privileged, audited access.
- Internal service: Receives narrowly scoped service permissions, not broad database access.
A moderator should not automatically be able to read every private conversation. A support employee should not be able to impersonate a user without an exceptional, approved and audited process.
4. Account-security requirements
- Notify users about new-device logins and sensitive account changes.
- Provide a list of active sessions with device, approximate location and last-active information.
- Let users revoke sessions individually or all at once.
- Rotate sessions after login, privilege changes and credential changes.
- Rate-limit login, OTP and recovery attempts.
- Detect unusual account-recovery patterns.
- Protect access and refresh tokens from insecure storage and accidental logging.
- Keep administrator access separate from ordinary user accounts.
- Record privileged actions in tamper-resistant audit logs.
5. Proposed Pik decisions
1. Passkeys are the preferred authentication method.
2. Identity verification and profile verification remain separate.
3. Age assurance is a separate eligibility process.
4. Administrators and moderators use privileged, audited access.
5. Account recovery receives security controls equivalent to login security.
6. No employee receives unrestricted access to private user data by default.
Contradictions and research gaps
- The exact age-verification provider is not selected.
- Account recovery requirements need usability testing.
- Device-trust signals need a privacy assessment.
- The final RBAC/ABAC permission matrix needs to be mapped to every feature.
Research status: EXPANDED_COVERAGE — REQUIRES_SPECIALIST_REVIEW
