Prompt 75 — Engineering standards and coding governance
Original objective: Define code quality, architecture conventions, naming, package/module structure, documentation, version control, branching, code reviews, secrets management, dependency management, error handling and logging standards. Establish engineering governance and rules for maintaining consistency across developers and AI coding assistants.
1. Engineering governance model
Pik needs one engineering standard applied across human developers and AI coding assistants.

The purpose is to prevent:
- Inconsistent architecture.
- Unreviewed code changes.
- Secret leakage.
- Uncontrolled dependencies.
- Unexplained database changes.
- Duplicate business logic.
- Unauthorised feature additions.
- AI-generated changes that contradict approved requirements.
2. Android engineering standards
The Android codebase should define:
- UI and domain boundaries.
- State ownership and unidirectional data flow.
- Repository responsibilities.
- Dependency injection.
- Navigation conventions.
- Error and loading states.
- Local persistence.
- Offline synchronisation.
- Accessibility semantics.
- Test organisation.
Google's Android architecture guidance recommends clear separation of concerns and a data layer with repositories, alongside testable and maintainable app architecture. developer.android.com+1

3. Backend engineering standards
Define consistent conventions for:
- Domain and service boundaries.
- Request validation.
- Authentication and authorisation.
- Database transactions.
- API error formats.
- Idempotency.
- Event publishing.
- Retry and timeout policies.
- Audit logging.
- Configuration.
- Health checks.
- Background jobs.
Business rules should have one authoritative owner. The Android application must not be treated as a trusted authority for sensitive permissions or transaction outcomes.
4. Repository and Git governance
Recommended repository standards:
- Protected main branch.
- Feature branches or an explicitly approved trunk-based workflow.
- Pull-request reviews.
- Required CI checks.
- Signed release artefacts.
- Versioned tags.
- CODEOWNERS or equivalent ownership.
- Change-linked pull requests.
- No direct production hotfix without recorded review and traceability.
Use conventional commit messages if the team finds them useful, but avoid treating a commit-message convention as a substitute for meaningful review.
5. Secrets and dependency management
Secrets must never be committed to source control.

Use:
- Managed secret storage.
- Environment-specific credentials.
- Least-privilege service identities.
- Secret rotation.
- Build-time and runtime separation.
- Secret scanning.
- Dependency vulnerability scanning.
- Software bill of materials (SBOM).
- Approved dependency versions.
- Documented upgrade and removal processes.
OWASP's CI/CD Security Cheat Sheet covers pipeline threats and controls, including protecting credentials, build environments and deployment processes. 
6. Code quality and review standards
Every pull request should explain:
1. Which requirement or defect it addresses.
2. What changed.
3. Which architectural decisions it relies on.
4. Which tests were added or modified.
5. Whether data migrations are involved.
6. Whether privacy or security is affected.
7. Whether documentation needs updating.
8. How the change can be rolled back.
Reviewers should examine correctness, maintainability, security, performance and consistency with the architecture baseline—not just formatting.
7. AI coding assistant governance
AI assistants must follow a controlled workflow:
- Read the relevant approved requirements before making changes.
- Read the relevant architecture decisions.
- Identify the affected feature and requirement IDs.
- Explain assumptions before making high-impact changes.
- Never invent a product requirement.
- Never remove or silently alter user-mandated functionality.
- Never hardcode credentials.
- Never bypass tests or security checks to force a passing build.
- Never modify protected production configuration without approval.
- Produce a summary of changed files and verification evidence.
- Update documentation when a change is approved.
- Report uncertainty rather than pretending an assumption is confirmed.
Proposed AI rule: The assistant may propose an architecture or implementation change, but it cannot independently approve a change to the product baseline.
8. Required deliverables
- Engineering handbook.
- Android coding conventions.
- Backend coding conventions.
- Git and branching policy.
- Pull-request template.
- Code-review checklist.
- Secrets and dependency policy.
- Logging and error-handling standard.
- AI coding-agent instructions.
- Architecture decision record template.
Status: GOVERNANCE_FRAMEWORK_DEFINED — TEAM_STANDARDS_PENDING_APPROVAL
