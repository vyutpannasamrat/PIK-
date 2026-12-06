Prompt 71 — Final product requirements baseline and scope freeze
Original objective: Consolidate all approved requirements into a version-controlled product baseline. Establish requirement IDs, ownership, priority, dependencies, status, acceptance criteria and traceability. Define scope boundaries, change-control procedures, approval authorities and rules for modifying previously approved requirements.
1. What a requirements baseline means
A requirements baseline is the formally approved reference against which design, implementation, testing and change requests are evaluated.

It is not simply a collection of documents.

It establishes:
- What Pik must do.
- Who the requirement serves.
- Why the requirement exists.
- Which pillar owns it.
- What dependencies exist.
- How success will be tested.
- Who can approve changes.
- Which version is authoritative.
2. Proposed baseline structure
Pik Product Requirements Baseline
01 — Product Constitution

Vision, mission, principles, boundaries and strategic objectives.
02 — Ten-pillar requirements

Discover, Connect, Chat, Social, Explore, Grow, Pik AI, Pik Pulse, Pik Trust and Shared Platform.
03 — Master feature registry

Feature IDs, parent-child hierarchy, owners and lifecycle status.
04 — UX and interaction requirements

Journeys, screens, states, accessibility and acceptance criteria.
05 — Quality and governance requirements

Security, privacy, legal, performance, reliability and operational requirements.
06 — Approval and traceability records

Decision register, version history, change requests and verification mapping.
3. Requirement identifier system
Use stable identifiers that do not depend on the feature's name or position.

Proposed format:

PIK-[DOMAIN]-[TYPE]-[NUMBER]

Examples:
ID	Example purpose
PIK-DISC-FR-0001	Discover functional requirement
PIK-CHAT-FR-0001	Chat functional requirement
PIK-TRUST-SR-0001	Trust safety requirement
PIK-CORE-NFR-0001	Shared non-functional requirement
PIK-PLAT-SEC-0001	Platform security requirement
PIK-AI-GOV-0001	AI governance requirement
These are illustrative identifier formats, not existing approved requirement IDs.
4. Priority classification
Priority	Definition
P0	Mandatory for the approved release; blocking if missing
P1	Important for the release; requires an explicit owner decision if deferred
P2	Valuable but not essential for the initial release
P3	Candidate future capability or exploratory feature
Priority must not be determined only by popularity. Safety, legal, privacy and platform requirements may be P0 even when they are not directly visible to users.
5. Scope-freeze process
A scope freeze should happen only after Prompt 70's blockers have been addressed.

Proposed process:
1. Consolidate all approved requirements.
2. Remove duplicate entries through documented reconciliation.
3. Resolve contradictory requirements.
4. Confirm feature ownership and dependencies.
5. Attach acceptance criteria.
6. Verify privacy, security and legal coverage.
7. Obtain the required specialist approvals.
8. Obtain product-owner approval.
9. Assign a baseline version.
10. Publish the approved baseline.
11. Restrict uncontrolled modifications.
12. Process all future changes through formal change control.
6. Change-control workflow
1. Change request: A person submits a proposed change and its rationale.
2. Impact assessment: Identify affected features, users, UX, architecture, APIs, data, privacy, security, costs and tests.
3. Review: Relevant pillar owners and specialists review the change.
4. Decision: The authorised product owner approves, rejects or defers it.
5. Baseline update: Approved changes receive a new version and traceability references.
6. Communication: Affected teams and documentation owners are informed.
7. Baseline acceptance criteria
The baseline should not be declared complete until:
- Every development-bound feature has a unique ID.
- Every P0 requirement has an owner.
- Every P0 requirement has measurable acceptance criteria.
- Every requirement has a source and rationale.
- Every critical dependency is documented.
- Every high-risk feature has privacy and security requirements.
- Every material decision has an approval record.
- All unresolved issues have explicit owners and dispositions.
- The product owner has approved the baseline version.
Proposed decision: Freeze requirements only after Prompt 70 has passed its required approval gates. A scope freeze must not conceal unresolved risks or convert proposed features into approved requirements.

Research gaps: The complete master feature registry, requirements matrix, 26-document audit and product-owner approvals remain outstanding.

Status: NOT_READY_FOR_BASELINE_APPROVAL — INPUTS_PENDING
