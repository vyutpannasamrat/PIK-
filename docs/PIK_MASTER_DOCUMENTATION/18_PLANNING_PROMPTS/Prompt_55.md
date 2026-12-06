Prompt 55 — Trust Intelligence, fraud detection and abuse prevention
Research objective: Protect users from fake accounts, scams, impersonation, spam, harassment, stalking, coercion and financial exploitation.
1. Threat model
Pik's trust system must consider several distinct abuse categories.
Threat	Example	Primary protection
Fake identity	Someone creates a deceptive profile	Verification and impersonation reporting
Romance scam	A user builds trust to request money	Scam education, reporting and risk detection
Spam	Repeated unsolicited introductions	Rate limits and recipient controls
Harassment	Repeated unwanted messages	Blocking, restrictions and moderation
Stalking	Repeated attempts to discover someone's location	Location privacy and access controls
Impersonation	Copying another person's photographs	Verification and takedown process
Financial exploitation	Pressuring someone into payments or gifts	Financial safety warnings and dispute support
Coordinated abuse	Multiple accounts target one user	Account and behaviour correlation with human review
2. Trust Intelligence architecture
Use multiple independent evidence sources:
1. Account signals: Account age, login anomalies, recovery activity and verification method.
2. Behavioural signals: High-volume requests, repeated spam patterns and suspicious automation.
3. Content signals: Reported scam language, prohibited content and known abuse patterns.
4. Network signals: Coordinated account behaviour and repeated links between reported accounts.
5. User feedback: Reports, blocks, restrictions and appeal outcomes.
6. Operational evidence: Moderator review and verified incident records.
These signals should feed a risk-assessment process, not an automatic declaration that a person is dangerous or dishonest.
3. Verification is not a trustworthiness score
Pik must distinguish:
- Phone verified.
- Email verified.
- Age assured.
- Identity document checked.
- Selfie or liveness check completed.
- Organisation or group affiliation verified.
A badge should disclose the method and scope of verification. It must not imply that a user is honest, safe, emotionally compatible or free from risk.
4. Moderation and enforcement model
1. Detection: A signal, user report or automated system identifies a potential issue.
2. Triage: Determine severity, urgency, affected users and evidence availability.
3. Immediate protection: Apply temporary friction or protective controls where appropriate.
4. Investigation: Review relevant evidence under access restrictions.
5. Decision: Apply a proportionate policy outcome.
6. Notification: Explain the decision and the affected feature or account.
7. Appeal: Allow a meaningful review by an appropriately authorised person.
8. Learning: Review false positives, repeat incidents and policy gaps.
A risk score should not be the sole basis for a severe account sanction. High-impact enforcement requires human review, clear policy grounds and an appeal route.
5. Specific protection against relationship analytics misuse
Pik's connection and relationship data is especially sensitive.

The platform must not treat:
- A delayed reply as evidence of dishonesty.
- A change in communication frequency as proof of cheating.
- A user's social activity as proof of attraction.
- A compatibility score as a psychological diagnosis.
- A location discrepancy as proof of deception.
These interpretations are unreliable and can intensify conflict, coercion or stalking.
6. Proposed Pik decisions
- Build Trust Intelligence as a safety-support system, not a personality-judgement engine.
- Use proportionate friction before punitive enforcement where risk permits.
- Provide clear reports, blocks, restrictions and appeals.
- Keep verification claims method-specific.
- Prohibit relationship-diagnostic scores and unsupported accusations.
- Monitor false positives and disparate impacts.
Research gaps
- Moderation staffing and response-time targets need operational modelling.
- Fraud datasets and evaluation labels need quality assessment.
- Safety signals require privacy and bias review.
- Escalation policies need legal and safeguarding review.
Research status: EXPANDED_COVERAGE — REQUIRES_SPECIALIST_REVIEW
