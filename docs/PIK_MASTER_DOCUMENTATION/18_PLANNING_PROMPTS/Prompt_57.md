Prompt 57 — Age assurance and protection of minors
Research objective: Establish Pik's age boundaries, age assurance, safeguarding, restrictions and escalation procedures.
1. India: important legal baseline
The Digital Personal Data Protection Act, 2023 defines a child as an individual who has not completed 18 years of age. The Act contains requirements concerning children's personal data, including verifiable parental consent and restrictions on tracking, behavioural monitoring and targeted advertising to children, subject to the Act's provisions and exemptions. indiacode.nic.in+1


The DPDP Rules, 2025 were notified on 14 November 2025. The commencement schedule is phased, so the fact that the Rules have been notified does not mean every substantive obligation was already operative on 5 December 2026. Pik must prepare for the applicable commencement dates rather than treating the whole framework as either already fully operative or irrelevant. pib.gov.in+1


The Protection of Children from Sexual Offences Act, 2012 (POCSO) includes reporting provisions. Pik's child-safety procedures must be designed with qualified Indian legal and safeguarding advice. iso.org+1

2. Age assurance methods
Method	Strength	Risk or limitation
Self-declared date of birth	Low-friction	Easy to falsify
Document-based verification	Can provide stronger evidence	Sensitive identity data and exclusion risk
Third-party digital identity	Can reduce direct document handling	Provider dependency and coverage
Facial age estimation	May estimate an age range	Error, bias and biometric privacy concerns
Payment-card check	May support some adult checks	Not a universal or sufficient age solution
Repeated behavioural inference	Not suitable as the primary age gate	Intrusive and unreliable
Ofcom's age-assurance guidance illustrates that methods must be assessed for effectiveness and privacy. It distinguishes methods capable of being highly effective in specified contexts from methods such as self-declaration that are not sufficient for those contexts. Its legal scope is jurisdiction- and service-specific; it should not be treated as a universal rule for every social app. ofcom.org.uk


UNICEF's 2026 child-safety principles emphasise privacy-respecting age assurance, safety by design and recommender systems that prioritise children's well-being rather than engagement. unicef.org+1

3. Proposed age policy for Pik
Recommendation for product-owner review: make Pik an 18+ platform at launch.

This is a proposed product policy, not a statement that every Indian social platform is legally required to adopt an 18+ rule.

Reasons:
- Pik combines dating, casual connections and private communications.
- Mixed-age discovery creates substantial safeguarding complexity.
- Adult-only access creates a clearer boundary for intimate and dating-related features.
- It reduces the risk of adults contacting minors through ostensibly non-dating areas.
- It allows a consistent age policy across the ten pillars.
If the product owner wants minors to use friendship, community or other features, that would require a separately designed child-safe product experience, not simply an age toggle on adult discovery.
4. Age assurance workflow
1. Collect a minimum age declaration.
2. Apply an appropriate age-assurance method before access to restricted experiences.
3. Store the minimum result required for eligibility rather than retaining unnecessary identity documents.
4. Use additional verification when credible evidence conflicts with the declared age.
5. Provide an appeal route for users incorrectly classified.
6. Restrict account features while eligibility is unresolved.
7. Establish a safeguarding escalation process for suspected minor accounts.
8. Periodically review the assurance provider and its error rates.
5. Proposed Pik decisions
- Proposed platform minimum age: 18.
- No adult dating or casual-discovery access for minors.
- Age assurance must be privacy-preserving and proportionate.
- Age assurance must be distinct from identity verification.
- Suspected minor accounts require a defined safety process.
- No unnecessary retention of identity documents.
Research gaps
- Indian legal counsel must confirm applicable commencement dates and detailed obligations.
- International age requirements must be assessed country by country.
- The age-assurance provider and false-rejection appeal process remain unselected.
- Safeguarding escalation and reporting procedures need specialist approval.
Research status: EXPANDED_COVERAGE — REQUIRES_SPECIALIST_REVIEW
Stage 6 — Privacy, Security and Legal (continued)
