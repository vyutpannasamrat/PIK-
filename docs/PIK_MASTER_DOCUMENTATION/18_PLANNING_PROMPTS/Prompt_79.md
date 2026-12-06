Prompt 79 — Final documentation, knowledge transfer and AI-agent instructions
Original objective: Consolidate the approved Pik Product Knowledge Base into a navigable, version-controlled source of truth. Create instructions for developers, designers, testers, architects and AI coding assistants. Define how agents must retrieve requirements, respect approved decisions, report uncertainty, avoid inventing features and update documentation when changes are approved.
1. Documentation architecture
The knowledge base should be organised around authoritative documents, not scattered notes or duplicate copies.

Proposed structure:

PIK-PRODUCT-KNOWLEDGE-BASE/
│
├── 00_GOVERNANCE/
│   ├── Product_Constitution.md
│   ├── Document_Register.md
│   ├── Decision_Register.md
│   ├── Change_Control.md
│   └── Approval_Register.md
│
├── 01_PRODUCT/
│   ├── Product_Bible.md
│   ├── Product_Scope.md
│   ├── User_Personas.md
│   ├── User_Journeys.md
│   └── Product_Metrics.md
│
├── 02_PILLARS/
│   ├── Discover/
│   ├── Connect/
│   ├── Chat/
│   ├── Social/
│   ├── Explore/
│   ├── Grow/
│   ├── Pik_AI/
│   ├── Pik_Pulse/
│   ├── Pik_Trust/
│   └── Shared_Platform/
│
├── 03_UX/
│   ├── Screen_Inventory.md
│   ├── Navigation.md
│   ├── Design_System.md
│   └── Accessibility.md
│
├── 04_TECHNICAL/
│   ├── Android_Architecture.md
│   ├── Backend_Architecture.md
│   ├── Database_Design.md
│   ├── API_Specification/
│   ├── Event_Contracts/
│   ├── AI_Architecture.md
│   └── Infrastructure.md
│
├── 05_SECURITY_PRIVACY_LEGAL/
│   ├── Threat_Model.md
│   ├── Privacy_Architecture.md
│   ├── Data_Governance.md
│   └── Legal_Review.md
│
├── 06_QUALITY/
│   ├── QA_Strategy.md
│   ├── Test_Traceability.md
│   ├── Acceptance_Criteria.md
│   └── Release_Gates.md
│
├── 07_ENGINEERING/
│   ├── Engineering_Standards.md
│   ├── AI_Agent_Instructions.md
│   ├── Development_Backlog.md
│   └── Roadmap.md
│
└── 08_OPERATIONS/
    ├── CI_CD.md
    ├── Incident_Response.md
    ├── Backup_Recovery.md
    ├── Moderation_Operations.md
    └── Launch_Plan.md

This is a proposed information architecture. Existing documents and user-required content must be preserved and mapped into it; the structure must not become a reason to remove or silently rewrite content.
2. Document authority
Each document should contain:
- Document ID.
- Exact title.
- Version.
- Status.
- Owner.
- Approval authority.
- Last updated date.
- Related documents.
- Source references.
- Change history.
Recommended status labels:
Status	Meaning
Draft	Being prepared
Proposed	Under consideration
Under Review	Awaiting review
Approved	Formally authorised
Superseded	Replaced by a later approved version
Archived	Retained for historical reference
A document marked Draft must not override an Approved requirement.
3. Knowledge retrieval rules for AI agents
An AI coding assistant should follow a defined sequence:
1. Identify the requested feature and pillar.
2. Retrieve its authoritative feature specification.
3. Retrieve linked requirements and acceptance criteria.
4. Retrieve relevant UX and technical documents.
5. Retrieve applicable architecture decisions.
6. Check security, privacy and legal constraints.
7. Check dependencies and existing implementation.
8. Identify conflicts or missing information.
9. Propose a plan.
10. Wait for required approval before high-impact changes.
11. Implement only authorised work.
12. Run required tests.
13. Document the changes and evidence.
4. Mandatory AI-agent instruction set
Pik AI Engineering Constitution — Proposed rules
1. The approved product knowledge base is the source of truth.
2. Do not invent product requirements or features.
3. Do not delete, weaken or silently modify user-mandated requirements.
4. Distinguish approved, proposed, deferred and implemented work.
5. Never assume that a suggested architecture is approved.
6. Do not bypass security, privacy or safety requirements.
7. Do not expose secrets or sensitive user information.
8. Do not modify unrelated features without authorisation.
9. Report missing evidence and contradictory requirements.
10. Do not claim tests passed unless they were actually run.
11. Do not mark a task complete without acceptance evidence.
12. Update documentation only in accordance with the approved change process.
13. Ask for clarification when a material requirement is ambiguous.
14. Never begin application development before the explicit GO decision.
5. Knowledge-base integrity
The documentation system should preserve:
- Original user requirements.
- Exact prompt wording.
- Research sources.
- Approved decisions.
- Rejected alternatives.
- Unresolved questions.
- Change history.
- Implementation status.
- Test evidence.
A useful mechanism is a traceability link from each implemented task back to its requirement and decision record. This helps an AI assistant avoid treating an implementation detail as a new product requirement.
6. Knowledge transfer
Different roles need different entry points.
Role	Required knowledge
Product owner	Product Constitution, scope and decisions
Designer	Personas, journeys, screen inventory and accessibility
Android engineer	Android architecture, APIs and UI standards
Backend engineer	Service boundaries, data models and contracts
AI engineer	AI governance, model evaluation and context permissions
QA engineer	Requirements, acceptance criteria and test strategy
Security reviewer	Threat model, privacy architecture and security requirements
Operations	CI/CD, incident response, monitoring and recovery
AI coding assistant	All relevant authoritative requirements plus agent rules
7. Required deliverables
- Consolidated product knowledge base.
- Document register.
- Version and approval policy.
- Cross-document traceability index.
- AI-agent instruction files.
- Developer onboarding guide.
- Designer handover guide.
- QA handover guide.
- Architecture handover guide.
- Change-control and documentation maintenance procedure.
Outstanding work: The complete 26-document inventory, final approved baselines and actual knowledge-base consolidation remain outstanding. Existing documents must be preserved, not replaced by summaries.

Status: DOCUMENTATION_ARCHITECTURE_DEFINED — FINAL_KNOWLEDGE_BASE_PENDING
