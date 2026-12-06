Prompt 54 — Encryption and secure communications
Research objective: Define how Pik protects messages, media, calls, backups, synchronisation and cryptographic keys.
1. Encryption must be designed by data category
Data category	Proposed protection
Network traffic	TLS 1.3 or an appropriately configured current secure transport
Database records	Encryption at rest with managed key infrastructure
Object storage	Encryption at rest and restricted access
Private messages	Evaluate end-to-end encryption
Voice/video	Secure real-time transport
Backups	Encrypted, access-controlled and retention-limited
Device synchronisation	Authenticated device enrolment and protected key transfer
Secrets	Dedicated secrets manager and key-management service
Encryption at rest protects stored data from some forms of unauthorised access. It does not automatically protect against a compromised application server with legitimate access to decrypted records.
2. End-to-end encryption (E2EE)
E2EE means message content is encrypted on the sender's device and decrypted on the recipient's device. The service provider should not have routine access to the plaintext.

Two important protocol families deserve evaluation:
- Signal Protocol: The Double Ratchet derives new message keys and is designed to provide forward secrecy and post-compromise security. PQXDH is a key-agreement protocol designed for asynchronous communication and includes post-quantum security properties. 
  signal.org+1
- Messaging Layer Security (MLS): IETF RFC 9420 defines an asynchronous group key-establishment protocol with forward secrecy and post-compromise security for groups ranging from two to thousands of clients. 
  rfc-editor.org
These are protocol references, not a recommendation to implement cryptography independently. Pik should use independently reviewed implementations and obtain specialist cryptographic review.
3. The E2EE product trade-off
E2EE has consequences for several Pik features:
Feature	E2EE implication
One-to-one chat	Strong confidentiality, but key and device lifecycle complexity
Group chat	Membership changes require secure group-key updates
Message search	Server-side plaintext indexing is generally incompatible with strict E2EE
Abuse reporting	Users must be able to submit selected content as report evidence
Moderation	Server-side inspection of all message content is incompatible with strict E2EE
Backups	Backup keys and recovery require careful design
Multi-device support	Each device must be securely enrolled and removed
AI chat assistance	User-selected content must be shared with AI only after clear disclosure and consent
Critical decision: Pik must not advertise all conversations as end-to-end encrypted if some message categories are readable by backend services.
4. Recommended communications architecture
- Evaluate E2EE for private one-to-one conversations first.
- Evaluate MLS or another independently reviewed group protocol for group messaging.
- Use secure transport even when message content is E2EE.
- Keep encryption keys separate from application databases.
- Support device revocation and key rotation.
- Make backup encryption and recovery explicit.
- Minimise message metadata retained by the service.
- Let users report specific messages or media they choose to disclose.
- Make AI access to private messages opt-in and context-specific.
For calls, use a secure real-time communications design with authenticated signalling and encrypted media transport. WebRTC-based architectures commonly use DTLS-SRTP for media protection; the complete implementation still needs review of signalling, identity binding and call metadata.
5. Proposed Pik decisions
1. Encryption is mandatory for data in transit and at rest.
2. E2EE is a separate product and architecture decision, not a marketing assumption.
3. Message reporting must remain possible without silently weakening encryption for every conversation.
4. No AI service may access private conversation content without an explicit user-authorised context.
5. Multi-device support, backups, group membership and account recovery must be designed together.
Research gaps
- No final E2EE protocol has been selected.
- Backup and recovery UX has not been validated.
- The exact treatment of media, disappearing messages and group calls needs specification.
- A cryptographic threat review is still required.
Research status: EXPANDED_COVERAGE — REQUIRES_SPECIALIST_REVIEW
