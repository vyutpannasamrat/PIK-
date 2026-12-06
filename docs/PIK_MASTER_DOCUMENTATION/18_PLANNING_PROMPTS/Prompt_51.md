Prompt 51 — Global legal and regulatory landscape
Stage 6 — Privacy, Security and Legal
 Research report


Original objective:
Research legal obligations applicable to Pik across India and relevant international markets. Examine privacy, personal data, consumer protection, online safety, intermediary obligations, digital communications, advertising, subscriptions, payments, intellectual property and cross-border data transfers. Identify applicable legislation, regulators, enforcement guidance, jurisdictional triggers and areas requiring qualified legal counsel. Pik_Pre_Development_Planning.md


Research cut-off: 5 December 2026. This is a product-compliance research assessment, not a legal opinion.
1. Legal exposure assessment
Pik is not merely a dating application. It combines:
- Social networking.
- User-generated content.
- Private messaging.
- Dating and friendship discovery.
- User profiles and questionnaires.
- AI-assisted recommendations.
- Location-based exploration.
- User-generated media.
- Potential subscriptions and paid features.
- Optional expense and payment-related experiences.
Its legal obligations will depend on what it actually does, where users are located, how it monetises, whether it handles money, and whether it acts as an intermediary, marketplace, data fiduciary, controller, processor or another regulated entity.

The most important legal design decision is to establish Pik's precise role in every activity.

For example, recommending a restaurant is not necessarily the same legal activity as selling a restaurant booking or collecting payment for it.
2. India — primary regulatory framework
India should be the first jurisdiction in the compliance design because it is Pik's intended initial market.
2.1 Digital Personal Data Protection Act, 2023 and Rules, 2025
High priority
The Digital Personal Data Protection Act, 2023 and Digital Personal Data Protection Rules, 2025 establish India's principal framework for digital personal data processing.

The Government notified the Rules on 14 November 2025. The Act and Rules include requirements around notice, consent, purpose limitation, data minimisation, accuracy, security, storage limitation and accountability. Their commencement and compliance obligations must be mapped against the official enforcement timeline rather than assuming that every provision began applying on the same date. Press Information Bureau+2


Potential implications for Pik:
- Establish a documented purpose for each category of personal data.
- Give users appropriate notice before processing.
- Obtain valid consent where consent is the applicable basis.
- Make consent withdrawal accessible.
- Implement reasonable security safeguards.
- Establish breach-response processes.
- Support applicable user rights.
- Define retention and erasure procedures.
- Manage processor relationships.
- Establish children's-data safeguards.
The Act's definition of personal data is broad enough to make many ordinary Pik records relevant: account identifiers, profile data, messages, location data, device identifiers and information linked to identifiable individuals.
2.2 Children's data and adult-only experiences
Pik's dating experience should have a strict adult-eligibility boundary.

The DPDP framework defines a child as a person under 18 and includes special obligations concerning children's personal data. These include requirements around verifiable parental consent and restrictions relating to detrimental processing and certain forms of behavioural monitoring and targeted advertising, subject to the Act's provisions and applicable exemptions.

For Pik, the proposed product policy should be stricter than merely hiding dating features from minors:
- Do not offer dating or adult casual-connection experiences to minors.
- Establish reliable age-eligibility controls.
- Avoid collecting unnecessary identity documents.
- Prevent underage users from bypassing eligibility through profile edits.
- Define how suspected underage accounts are handled.
- Separate any future age-appropriate product experience into a separately assessed design.
Age assurance itself must be proportionate and privacy-conscious. The product should not retain identity evidence indefinitely simply because it was used for eligibility verification.
2.3 Information Technology Act and Intermediary Rules
High priority
Pik will host user-generated content, profiles, posts, comments and potentially messaging. It must therefore obtain a legal assessment of its status under India's Information Technology Act, 2000 and the Information Technology (Intermediary Guidelines and Digital Media Ethics Code) Rules, 2021.

The official MeitY source contains updated Rules dated 10 February 2026 and related amendments and corrigenda dated 26 February 2026. The updated position must be used rather than relying on an old 2021 or 2023 summary. meity.gov.in+1


Potential compliance areas include:
- Due diligence by intermediaries.
- Publication of user-facing policies.
- Grievance redressal.
- Handling of unlawful content.
- Cooperation with lawful orders.
- Record and information obligations.
- Additional requirements if Pik meets the applicable Significant Social Media Intermediary threshold.
- Requirements concerning synthetically generated information under the 2026 amendments, where applicable.
Important: The precise requirements depend on the nature and scale of the service, the legal classification of each feature, and the current rules. Pik must not assume that every obligation applicable to a significant intermediary automatically applies to a newly launched platform.
2.4 Synthetic and AI-generated content
The 2026 amendments to the IT Rules introduce additional requirements concerning synthetically generated information.

This is directly relevant to Pik if users can publish AI-generated images, audio, video or other synthetic content.

Potential product implications:
- Define whether users may upload AI-generated media.
- Establish labelling and disclosure rules.
- Preserve provenance information where appropriate.
- Provide reporting and removal workflows.
- Define moderation and grievance procedures.
- Prevent deceptive synthetic impersonation.
- Ensure AI-generated content cannot bypass existing safety rules.
The precise scope and obligations require review of the amended Rules and their definitions. meity.gov.in+1

2.5 Consumer Protection Act and e-commerce rules
Pik may become subject to consumer-protection requirements through subscriptions, paid features, bookings, marketplace-like activities or other commercial services.

Relevant Indian instruments include:
- Consumer Protection Act, 2019.
- Consumer Protection (E-Commerce) Rules, 2020 and applicable amendments.
- Guidelines for Prevention and Regulation of Dark Patterns, 2023.
- Guidelines concerning misleading advertisements and endorsements.
The Department of Consumer Affairs publishes these instruments and the Central Consumer Protection Authority's guidance. Government of India+1


Pik should avoid:
- Hidden subscription charges.
- Misleading free-trial language.
- Difficult cancellation.
- Preselected paid add-ons.
- False scarcity or urgency.
- Misleading popularity claims.
- Obstructive account deletion.
- Manipulative notification opt-ins.
- Ambiguous renewal terms.
The dark-pattern guidelines identify practices such as false urgency and basket sneaking. Pik's subscription and paid-feature UX should be reviewed against the applicable categories. consumeraffairs.gov.in

2.6 Payment regulation
If Pik eventually processes subscriptions, in-app purchases, shared expenses or bookings, its legal role must be defined.

The Reserve Bank of India's Payment Aggregator Directions, 2025 are relevant to entities performing regulated payment-aggregation activities. The RBI's published direction includes requirements around authorisation, governance, dispute management, security, fraud prevention and due diligence. rbi.org.in+1


Recommended approach:
- Use an appropriately authorised payment provider.
- Avoid independently receiving, pooling or settling third-party funds unless the business has completed the required regulatory analysis and authorisation.
- Keep expense tracking separate from actual payment settlement unless payment processing is deliberately introduced.
- Reconcile provider-side transaction status.
- Establish refunds, disputes and chargeback procedures.
Recurring subscriptions must also be evaluated against the applicable RBI e-mandate framework. rbi.org.in+1

2.7 Cybersecurity and CERT-In
The CERT-In Directions dated 28 April 2022 require specified cyber incidents to be reported within six hours of noticing them or being informed of them. They also establish log-retention and time-synchronisation requirements for covered entities. cert-in.org.in+1


Pik needs:
- A cyber-incident response plan.
- Defined incident ownership.
- Security-log retention.
- Time synchronisation.
- Incident detection.
- Evidence preservation.
- Escalation and reporting procedures.
- A process for determining which regulator or authority must be notified.
2.8 Other Indian legal areas
Legal area	Relevance
Copyright Act, 1957	User posts, photographs, video, music and takedown requests
Trade Marks Act, 1999	Pik brand protection and impersonation
Contract Act, 1872	User terms and commercial agreements
Information Technology Act, 2000	Electronic records, intermediary framework and cyber obligations
Payment and Settlement Systems Act, 2007	Potential payment-system activity
POCSO Act, 2012	Child sexual abuse and exploitation risks
Applicable criminal law	Threats, harassment, stalking, fraud and unlawful content
Tax and accounting laws	Subscriptions, advertising and commercial transactions
These areas require feature-specific legal review. A list of potentially relevant laws does not establish that every provision applies to Pik.
3. European Union
The EU is a likely future expansion jurisdiction and should influence the product's privacy and safety architecture early.
3.1 GDPR
The General Data Protection Regulation applies where the relevant territorial conditions are met, including certain organisations outside the EU that offer services to or monitor individuals in the EU.

Pik may need to assess:
- Controller and processor roles.
- Lawful bases for processing.
- Transparency and notice.
- Data-subject rights.
- Data protection by design and default.
- Processor agreements.
- Data protection impact assessments.
- International transfers.
- Breach notification.
- Records of processing.
The GDPR's rights and lawful-basis framework should not be copied mechanically into the Indian DPDP consent model; the two regimes have differences. EUR-Lex

3.2 Digital Services Act
The Digital Services Act establishes obligations for covered intermediary services and online platforms, with obligations varying by service category and scale.

Pik should evaluate:
- Hosting-service classification.
- Online-platform classification.
- Notice-and-action procedures.
- Statement of reasons where required.
- Complaint handling.
- Transparency reporting.
- Advertising transparency.
- Recommender-system transparency.
- Additional obligations if designated as a very large online platform.
The DSA should be treated as a feature and service classification exercise, not as one blanket checklist. EUR-Lex

3.3 EU AI Act
The EU AI Act entered into force in 2024 and applies in phases. Its general application date is 2 August 2026, with some provisions and high-risk system requirements subject to separate application dates and transitional rules. The current consolidated text should be checked at the point of EU launch. EUR-Lex+1


Pik should assess:
- Whether it is a provider, deployer or other regulated actor.
- Whether any AI use case falls into a prohibited category.
- Whether a system is classified as high-risk.
- Transparency requirements for relevant AI interactions.
- Documentation and risk-management duties.
- Human oversight.
- AI literacy and governance.
- General-purpose AI provider dependencies.
Do not assume that a dating recommendation model is automatically high-risk under the AI Act. Classification depends on the actual purpose and applicable legal categories.
4. Other international markets
Jurisdiction	Relevant framework	Pik planning implications
United Kingdom	UK GDPR, Data Protection Act 2018, Online Safety Act 2023	Privacy, online safety and age-related requirements
United States	State privacy laws, COPPA where applicable, consumer-protection and communications laws	State-by-state applicability and marketing controls
Brazil	LGPD	Lawful processing, data-subject rights and controller responsibilities
Singapore	Personal Data Protection Act	Consent, notification and data-protection obligations
Australia	Privacy Act and Online Safety framework	Privacy and online safety obligations
Canada	Federal and provincial privacy laws	Jurisdiction-specific privacy compliance
The United States is particularly complex because there is no single comprehensive federal consumer privacy statute covering every Pik activity. Applicability depends on state, business size, data categories and user location.

COPPA is relevant to services directed to children under 13 or where its other applicability criteria are met. Pik's proposed adult-only dating boundary does not by itself remove every possible children's privacy obligation if minors can still access other parts of the platform.
5. Cross-border data transfers
Do not assume that one country's hosting location automatically determines compliance everywhere.

For each market, determine:
- Which entity controls the data.
- Where users are located.
- Where data is collected.
- Where it is stored.
- Where it is accessed.
- Which processors receive it.
- Which transfer mechanism applies.
- Whether localisation requirements exist.
- Whether a foreign authority may access it.
The Indian DPDP framework does not create a blanket assumption that every personal-data record must always be stored only in India. Transfer restrictions and other applicable sectoral requirements must be assessed from the actual legal instruments and current government notifications.
6. Advertising and monetisation
Pik may later introduce:
- Subscription plans.
- Paid profile enhancements.
- Premium discovery controls.
- Advertising.
- Promoted events.
- Affiliate recommendations.
- Booking commissions.
Each revenue model creates different obligations.

The product should have:
- Clear pricing.
- Transparent renewal terms.
- Cancellation and refund processes.
- Ad labelling.
- Sponsorship disclosures.
- Accurate claims.
- No disguised paid recommendations.
- No manipulative purchasing flows.
Do not combine safety, verification or privacy protections with pressure-based monetisation.
7. Intellectual property
Pik needs a formal IP programme covering:
- Brand and logo ownership.
- Trademark searches and registration.
- App name and domain protection.
- Copyright ownership of commissioned assets.
- User content licences.
- Music and media licensing.
- Open-source software licences.
- AI-generated output terms.
- Notice-and-takedown workflows.
- Developer and contractor IP assignment.
User terms should not claim unrestricted ownership of users' content. They should define a proportionate licence required to operate the service, with limits and termination/deletion rules reviewed by counsel.
8. Legal compliance register
Every legal obligation should be tracked in a register:
Field	Purpose
Jurisdiction	Country or region
Instrument	Law, regulation or guidance
Applicability trigger	Why it may apply
Product feature	Affected Pik capability
Responsible owner	Internal accountability
Required control	Product or operational action
Evidence	Records demonstrating compliance
Effective date	When applicable
Review date	Next legal review
Counsel status	Unreviewed, reviewed or approved
9. Priority legal risks for Pik
Risk	Priority	Reason
Underage access to adult dating features	Critical	Direct user safety and legal exposure
Personal-data misuse	Critical	Core platform processing
Intermediary obligations	High	User-generated content and moderation
Private-message privacy	High	Sensitive communication
AI-generated impersonation	High	Synthetic content and abuse
Consumer dark patterns	High	Subscription and monetisation design
Payment handling	High if introduced	Potential regulated activity
Copyright infringement	High	User media and shared content
Cross-border transfers	High at international expansion	Multiple legal regimes
Advertising transparency	Medium/high if introduced	Commercial disclosures
10. Legal approval gates
Before launch, require:
1. Entity and jurisdiction analysis.
2. Feature-by-feature legal applicability review.
3. Terms of Service and Privacy Notice review.
4. Age and eligibility policy approval.
5. Intermediary and grievance workflow approval.
6. Content moderation and appeals policy.
7. Subscription and payment review.
8. AI and synthetic-media review.
9. Processor and vendor agreements.
10. Security and incident response review.
11. Cross-border data-transfer assessment.
12. Formal sign-off by qualified counsel.
Proposed Prompt 51 decisions
- India is the first legal-compliance baseline.
- DPDP Act and Rules are central privacy instruments.
- Current IT Rules amendments must be reviewed.
- Adult-only dating eligibility must be enforced.
- Consumer UX must be reviewed for dark patterns.
- Payment activity should use an appropriately authorised provider unless Pik obtains the necessary authorisation.
- EU GDPR, DSA and AI Act must be assessed before EU expansion.
- A jurisdiction-specific legal register is mandatory.
Outstanding: Formal Indian legal opinion, entity structure, precise intermediary classification, current DPDP commencement mapping, international launch markets, payment role and final policy documents.
