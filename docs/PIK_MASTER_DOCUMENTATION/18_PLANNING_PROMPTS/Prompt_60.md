Prompt 60 — Security threat modelling, incident response and compliance assurance
Research objective: Build a system-wide security model and establish how Pik detects, responds to and learns from incidents.
1. Assets that require protection
Pik's highest-risk assets include:
- Account credentials and recovery channels.
- Identity and age-assurance records.
- Private messages and media.
- Location and movement-related information.
- Relationship and connection graphs.
- User reports and moderation evidence.
- Payment and expense records.
- AI prompts, retrieved context and generated outputs.
- Administrator credentials and internal service secrets.
- Backups and audit records.
2. Threat-modelling framework
Use multiple threat-modelling perspectives:
Framework	Purpose
STRIDE	Spoofing, tampering, repudiation, information disclosure, denial of service and elevation of privilege
LINDDUN	Privacy threats such as linkability, identifiability, non-repudiation, detectability, disclosure, unawareness and non-compliance
Attack trees	Explore how an attacker could achieve a harmful objective
Abuse cases	Model harmful behaviour by legitimate users
Supply-chain analysis	Assess dependencies, SDKs, libraries and external providers
OWASP Threat Dragon supports STRIDE, LINDDUN and other approaches, and can help document system diagrams, threats and mitigations. OWASP Foundation+1

3. Priority threat register
Threat	Potential impact	Required control
Account takeover	Impersonation, private-data exposure	Passkeys, MFA, recovery security and session revocation
API abuse	Unauthorised data access	Object-level authorisation, rate limits and monitoring
Credential theft	Account compromise	Secure storage, phishing-resistant authentication
Insider misuse	Private-data exposure	Least privilege, audit logs and separation of duties
Data leakage	Exposure of messages, media or identity data	Encryption, access controls and data-loss procedures
Location abuse	Stalking or physical safety risk	Precision controls and consent-based sharing
Supply-chain compromise	Malicious dependency or SDK behaviour	Dependency scanning, provenance and controlled releases
Denial of service	Platform unavailability	Rate limiting, capacity protection and recovery planning
AI prompt manipulation	Data leakage or unauthorised tool use	Context isolation, tool permissions and prompt-injection testing
Moderation abuse	Unjustified account restrictions	Decision logs, role separation and appeals
4. Secure development assurance
OWASP ASVS 5.0.0, published in May 2025, provides a current application-security verification framework. Pik should use it to derive testable security requirements for its application and backend. OWASP Application Security Verification Standard


Required controls include:
- Security requirements during design.
- Code review and dependency review.
- Secrets management.
- Static and dynamic security testing.
- API and authorisation testing.
- Mobile application security testing.
- Penetration testing before major releases.
- Vulnerability disclosure and remediation processes.
- Independent review of high-risk components.
- Security sign-off before production deployment.
5. Incident response
NIST SP 800-61 Revision 3, finalised in April 2025, integrates incident response with the NIST Cybersecurity Framework 2.0. It emphasises preparation, detection, response and recovery as part of ongoing cybersecurity risk management. NIST


Pik should define:
1. Incident detection and intake.
2. Severity classification.
3. Incident commander and accountable owners.
4. Containment and service protection.
5. Evidence preservation.
6. Investigation and impact assessment.
7. Required user, regulator and authority notifications.
8. Recovery and integrity verification.
9. Post-incident review and corrective actions.
For India, CERT-In's directions include a six-hour reporting requirement for specified cyber incidents. Pik must have a process for assessing reportability and meeting applicable deadlines; counsel and security specialists must validate the current scope and procedure. www.cert-in.org.in+1

6. Proposed Pik decisions
- Conduct STRIDE and LINDDUN threat modelling before implementation.
- Maintain a security risk register with owners and treatment deadlines.
- Apply ASVS-derived security requirements.
- Conduct independent penetration testing before public launch.
- Maintain a documented incident-response plan and escalation roster.
- Test backup restoration and incident recovery.
- Track vulnerabilities to verified remediation.
Research gaps
- No final threat model has been produced from a complete system diagram.
- No penetration test has been performed.
- No security operations staffing model has been approved.
- Incident notification obligations require jurisdiction-specific legal review.
Research status: EXPANDED_COVERAGE — REQUIRES_SPECIALIST_REVIEW
Stage 7 — Product Validation
