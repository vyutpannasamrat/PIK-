Prompt 12: Main Feature to Microfeature Decomposition
Pik (Pik Prema Ishq Kadal) · Feature hierarchy and decomposition standard · Version 0.1

Objective: Establish a standard decomposition methodology. Break every main feature into modules, submodules, components, subfeatures, microfeatures, interactions and underlying system functions. Define rules for determining when an item is a feature, component, capability, workflow or shared service. Produce a traceable hierarchy with parent-child relationships and unique identifiers.
1. Executive summary
Prompt 11 established the master feature inventory across Pik's ten pillars. Prompt 12 establishes how each inventory item must be broken down into smaller, precise and traceable units.

A feature such as messaging is too broad to implement or validate as a single requirement. It includes message composition, sending, delivery, receiving, rendering, replies, editing, deletion, reactions, attachments, offline handling, notifications, permissions and error recovery.

Each of these has its own behaviour, states, data requirements, dependencies and acceptance criteria.

Pik therefore needs a standard hierarchy that can be used consistently by:
- Product management.
- UX and interaction design.
- Scientific and research teams.
- Software architects.
- Android engineers.
- Backend engineers.
- AI and recommendation teams.
- Security and privacy teams.
- Quality assurance.
- Documentation and AI development assistants.
Core recommendation: Every feature must be decomposable without losing its relationship to the original user need or approved product requirement.

The hierarchy must also prevent a common product-planning problem: treating every button, screen, API, database table and background job as a separate product feature. They are not equivalent objects.
2. Pik's standard decomposition hierarchy
The Pik feature hierarchy
PRODUCT

Pik — Human-Connection Platform
PILLAR

Discover / Connect / Chat / Social / Explore / Grow / AI / Pulse / Trust / Shared Platform
DOMAIN / MODULE

A coherent area of product responsibility
MAIN FEATURE

A user-visible capability or meaningful outcome
SUBFEATURE

A distinct part of the main feature
MICROFEATURE

A small, independently describable behaviour
INTERACTION / SYSTEM FUNCTION

User action, state transition, validation or internal operation
2.1 Definitions
Level	Name	Definition	Example
L0	Product	Complete product boundary	Pik
L1	Pillar	Major product responsibility	Chat
L2	Module	Coherent functional domain	Messaging
L3	Main feature	Distinct user capability	One-to-one messaging
L4	Subfeature	Distinct functional subdivision	Message composition
L5	Microfeature	Specific user-visible or system behaviour	Draft preservation
L6	Interaction / system function	Atomic action or processing operation	Save draft after a defined event
These levels are logical decomposition levels, not a mandatory software architecture. A microfeature may involve several software components, and one software component may support many microfeatures.
2.2 Important distinction
A feature hierarchy is not the same as:
- A screen hierarchy.
- A database schema.
- An API catalogue.
- A code-module hierarchy.
- A project-management task list.
All five may reference the same feature IDs, but each serves a different purpose.
3. Definitions: feature, capability, module, component, workflow and service
This distinction is essential. Without it, Pik's inventory will accumulate duplicates and implementation details masquerading as product requirements.
3.1 Product capability
A capability is something the product can reliably do.

Examples:
- Send messages.
- Discover people.
- Recommend activities.
- Verify defined identity claims.
- Manage consent.
A capability may be implemented through several features.
3.2 Main feature
A main feature provides a distinct user-facing outcome.

Examples:
- One-to-one messaging.
- People discovery.
- Profile management.
- Shared activity planning.
- Personal goal tracking.
A main feature must have a defined user, purpose, expected outcome and ownership.
3.3 Subfeature
A subfeature is a meaningful part of a main feature that can be separately specified and tested.

Example:

Main feature: One-to-one messaging.

Subfeatures:
- Compose message.
- Send message.
- Receive message.
- Reply to message.
- Edit message.
- Delete message.
- React to message.
- Search messages.
3.4 Microfeature
A microfeature is a specific behaviour with a narrow scope and an observable result.

Examples:
- Display a sending indicator.
- Preserve an unsent draft.
- Show a failed-message state.
- Allow a user to retry sending.
- Display a delivery timestamp.
- Show a message reply reference.
Microfeatures should be small enough to specify precisely, but not so small that every decorative detail becomes a separate product requirement.
3.5 Component
A component is a reusable part of the user interface or system.

Examples:
- Message bubble.
- Profile card.
- Search field.
- Confirmation dialog.
- Media preview.
- Bottom navigation bar.
- Notification preference selector.
A component is not automatically a feature. A message bubble supports messaging but does not independently represent a complete user outcome.
3.6 Workflow
A workflow is an ordered or conditional sequence of actions and system responses.

Examples:
- Register → verify age eligibility → create profile → choose intentions.
- View profile → send request → recipient accepts → connection becomes mutual.
- Compose message → send → server accepts → recipient receives → status updates.
- Report content → moderation review → decision → notification → appeal where applicable.
Workflows can cross multiple features and pillars.
3.7 Shared service
A shared service provides functionality consumed by multiple features or pillars.

Examples:
- Authentication.
- Notification delivery.
- Media storage.
- Search infrastructure.
- Consent management.
- Account deletion.
- Audit logging.
A shared service should have a clear technical and product owner. It must not duplicate the business rules of the pillar consuming it.
3.8 System function
A system function is an internal operation that enables a feature.

Examples:
- Validate message length.
- Persist a message.
- Check conversation membership.
- Enforce a block relationship.
- Publish a notification event.
- Retry a failed network operation.
System functions are not necessarily visible to users.
4. Rules for deciding the correct decomposition level
Use the following decision rules.
Question	Classification
Does it provide a meaningful user outcome?	Feature
Is it a distinct part of a larger feature?	Subfeature
Is it a narrow, observable behaviour?	Microfeature
Is it reusable UI or system structure?	Component
Does it describe multiple actions and transitions?	Workflow
Is it consumed by multiple features?	Shared service
Is it an internal operation?	System function
Is it a quality constraint rather than a user action?	Non-functional requirement
4.1 Feature separation test
A proposed subfeature should normally be separated if at least one of these is true:
1. It has a distinct user outcome.
2. It has an independently testable behaviour.
3. It has a different permission or privacy requirement.
4. It has a distinct lifecycle or state model.
5. It has a different owner or service dependency.
6. It introduces a separate safety or regulatory risk.
7. It can be enabled, disabled or deferred independently.
A proposed item should normally remain a component or detail if it only changes presentation without introducing a separate functional outcome.
4.2 Example: Message reaction
"Message reaction" is a subfeature.

Its microfeatures may include:
- Open reaction selector.
- Choose an available reaction.
- Add reaction.
- Remove own reaction.
- Display reaction count.
- Display permitted reactor information.
- Update reaction state.
- Handle unavailable or deleted messages.
The reaction selector is a UI component. The reaction update is a system function. The entire sequence is a workflow.

This prevents the inventory from treating all three as independent main features.
5. Unique hierarchical identifier system
Prompt 11 established permanent feature IDs. Prompt 12 adds parent-child identifiers.
5.1 Recommended structure
Use the existing main feature ID as the root.

Append a stable hierarchical suffix:

[PARENT-ID]-[LEVEL]-[SEQUENCE]

Example:
- Main feature: PIK-CHA-MSG-001
- Subfeature: PIK-CHA-MSG-001-SF-001
- Microfeature: PIK-CHA-MSG-001-SF-001-MF-001
- Interaction: PIK-CHA-MSG-001-SF-001-MF-001-INT-001
- System function: PIK-CHA-MSG-001-SF-001-MF-001-SYS-001
5.2 Identifier suffixes
Suffix	Meaning
MOD	Module
SF	Subfeature
MF	Microfeature
CMP	UI or logical component
WF	Workflow
INT	Interaction
SYS	System function
NFR	Non-functional requirement
PER	Permission requirement
DAT	Data requirement
API	API contract reference
EVT	Event contract reference
TST	Test reference
A feature can have multiple linked references. For example, one microfeature may have several tests and system functions.
5.3 Identifier rules
1. IDs are permanent.
2. IDs are unique across the entire Pik knowledge base.
3. A name change does not change an ID.
4. A parent change requires an explicit relationship update.
5. A retired ID is never reused.
6. Split features receive new child IDs and preserve a link to the former definition.
7. Merged features preserve historical IDs as aliases or redirects.
8. Screen IDs, API IDs and database entity IDs must use their own namespaces.
9. IDs must not encode priority or release stage, because those can change.
10. Every child must have a valid parent unless explicitly classified as a shared capability.
6. Parent-child relationship rules
A hierarchy must support traceability without forcing every item into a simplistic tree.
6.1 Parent-child rules
- Each module belongs to one primary pillar.
- Each main feature has one primary module owner.
- Each subfeature belongs to one main feature.
- Each microfeature belongs to one subfeature.
- An interaction may reference several microfeatures.
- A shared component may be used by many features.
- A shared service may support many pillars.
- A workflow may cross multiple modules or pillars.
- Dependencies must be explicitly recorded rather than implied by hierarchy.
6.2 Example relationship model
#chatgpt-mermaid-_r_8pe_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pe_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pe_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pe_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pe_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pe_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pe_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pe_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pe_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pe_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pe_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pe_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pe_ p{margin:0;}#chatgpt-mermaid-_r_8pe_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8pe_ .label text,#chatgpt-mermaid-_r_8pe_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ .node rect,#chatgpt-mermaid-_r_8pe_ .node circle,#chatgpt-mermaid-_r_8pe_ .node ellipse,#chatgpt-mermaid-_r_8pe_ .node polygon,#chatgpt-mermaid-_r_8pe_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ .rough-node .label text,#chatgpt-mermaid-_r_8pe_ .node .label text,#chatgpt-mermaid-_r_8pe_ .image-shape .label,#chatgpt-mermaid-_r_8pe_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8pe_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ .rough-node .label,#chatgpt-mermaid-_r_8pe_ .node .label,#chatgpt-mermaid-_r_8pe_ .image-shape .label,#chatgpt-mermaid-_r_8pe_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8pe_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8pe_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pe_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pe_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8pe_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pe_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pe_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pe_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8pe_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8pe_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pe_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8pe_ .icon-shape,#chatgpt-mermaid-_r_8pe_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pe_ .icon-shape p,#chatgpt-mermaid-_r_8pe_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8pe_ .icon-shape .label rect,#chatgpt-mermaid-_r_8pe_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pe_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8pe_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8pe_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pe_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pe_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pe_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pe_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pe_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pe_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pe_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pe_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pe_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pe_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pe_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8pe_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8pe_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ .node rect,#chatgpt-mermaid-_r_8pe_ .node circle,#chatgpt-mermaid-_r_8pe_ .node ellipse,#chatgpt-mermaid-_r_8pe_ .node polygon,#chatgpt-mermaid-_r_8pe_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pe_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8pe_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8pe_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8pe_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pe_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}PikChat pillarMessaging moduleOne-to-one messagingMessage compositionMessage sendingMessage receivingDraft preservationInput validationOffline queueRetry handlingMessage renderingDelivery stateShared network serviceShared notification service
The diagram is a logical relationship map. It does not dictate that each box becomes a separate backend service.
6.3 Shared-component relationships
Suppose a confirmation dialog is used in:
- Account deletion.
- Message deletion.
- Connection ending.
- Post deletion.
- Community exit.
There should be one reusable component definition, but each feature retains its own functional requirement and acceptance criteria.

A shared component cannot silently impose identical behaviour where the underlying user consequences differ.
7. Standard decomposition record
Every decomposed item should have a standard record.
Field	Description
Unique ID	Permanent identifier
Parent ID	Direct parent
Name	Canonical name
Level	Module, feature, subfeature, microfeature, etc.
Pillar	Primary owner
Supporting pillars	Other involved pillars
Purpose	Why it exists
User outcome	What the user achieves
Actor	Who initiates or experiences it
Trigger	What starts it
Preconditions	Conditions required
Inputs	User or system inputs
Processing	Expected behaviour
Outputs	Result
State changes	States entered or updated
Permissions	Required access or consent
Data	Data read, created, updated or deleted
Dependencies	Related records
Failure conditions	What can go wrong
Recovery	How the system responds
Accessibility	Applicable accessibility behaviour
Privacy classification	Data sensitivity and controls
Security classification	Relevant security controls
Priority	P0–P3 candidate
Lifecycle status	Proposed, approved, deferred, etc.
Acceptance criteria	Testable completion conditions
Source traceability	Prompt and requirement source
Approval	Decision and approver
7.1 Additional fields for system functions
System functions also require:
- Execution owner.
- Invocation condition.
- Idempotency requirement, where applicable.
- Timeout and retry behaviour.
- Observability.
- Error handling.
- Data consistency requirements.
- Service dependency.
- Operational impact.
7.2 Additional fields for workflows
Workflows also require:
- Entry point.
- Actors and participants.
- Ordered steps.
- Branch conditions.
- Cancellation behaviour.
- Timeout behaviour.
- Concurrent action handling.
- Completion state.
- Recovery path.
- Notifications and side effects.
8. Decomposition example A — Discover: Profile management
Discover
Parent feature: PIK-DIS-PRO-001 — User profile.

Purpose: Enable a user to create, manage and present a profile that represents the information they choose to share.
8.1 Hierarchy
ID	Level	Name	Description
PIK-DIS-PRO-001	Main feature	User profile	Manage personal profile
...-SF-001	Subfeature	Profile creation	Create an initial profile
...-SF-002	Subfeature	Profile editing	Update profile information
...-SF-003	Subfeature	Profile media	Manage profile photographs and media
...-SF-004	Subfeature	Profile visibility	Control profile exposure
...-SF-005	Subfeature	Profile preview	Preview the profile
...-SF-006	Subfeature	Profile completeness	Show supplied profile information
8.2 Microfeature decomposition
Subfeature: Profile creation
Microfeature	Behaviour
MF-001	Display profile creation entry point
MF-002	Collect required profile fields
MF-003	Collect optional profile fields
MF-004	Validate required information
MF-005	Identify missing required fields
MF-006	Allow permitted optional fields to be skipped
MF-007	Save profile information
MF-008	Confirm successful creation
MF-009	Handle interrupted profile creation
MF-010	Resume incomplete profile setup
Subfeature: Profile editing
Microfeature	Behaviour
MF-001	Open profile editing
MF-002	Load current profile values
MF-003	Edit permitted fields
MF-004	Validate changed fields
MF-005	Preview changes
MF-006	Save changes
MF-007	Handle save failure
MF-008	Restore previously saved values
MF-009	Update profile completeness
MF-010	Apply visibility settings to changed fields
Subfeature: Profile visibility
Microfeature	Behaviour
MF-001	Display visibility settings
MF-002	Select eligible audience
MF-003	Apply field-level visibility
MF-004	Preview the visible profile
MF-005	Save visibility changes
MF-006	Apply changes to discovery
MF-007	Apply changes to permitted profile views
MF-008	Prevent restricted users from accessing hidden information
8.3 Example interaction: Save profile
#chatgpt-mermaid-_r_8pf_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pf_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pf_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pf_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pf_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pf_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pf_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pf_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pf_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pf_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pf_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pf_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pf_ p{margin:0;}#chatgpt-mermaid-_r_8pf_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8pf_ .label text,#chatgpt-mermaid-_r_8pf_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ .node rect,#chatgpt-mermaid-_r_8pf_ .node circle,#chatgpt-mermaid-_r_8pf_ .node ellipse,#chatgpt-mermaid-_r_8pf_ .node polygon,#chatgpt-mermaid-_r_8pf_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ .rough-node .label text,#chatgpt-mermaid-_r_8pf_ .node .label text,#chatgpt-mermaid-_r_8pf_ .image-shape .label,#chatgpt-mermaid-_r_8pf_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8pf_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ .rough-node .label,#chatgpt-mermaid-_r_8pf_ .node .label,#chatgpt-mermaid-_r_8pf_ .image-shape .label,#chatgpt-mermaid-_r_8pf_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8pf_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8pf_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pf_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pf_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8pf_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pf_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pf_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pf_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8pf_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8pf_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pf_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8pf_ .icon-shape,#chatgpt-mermaid-_r_8pf_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pf_ .icon-shape p,#chatgpt-mermaid-_r_8pf_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8pf_ .icon-shape .label rect,#chatgpt-mermaid-_r_8pf_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pf_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8pf_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8pf_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pf_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pf_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pf_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pf_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pf_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pf_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pf_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8pf_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8pf_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ .node rect,#chatgpt-mermaid-_r_8pf_ .node circle,#chatgpt-mermaid-_r_8pf_ .node ellipse,#chatgpt-mermaid-_r_8pf_ .node polygon,#chatgpt-mermaid-_r_8pf_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pf_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8pf_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8pf_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8pf_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pf_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User opens profile editorEdit permitted fieldsSelect saveInput valid?Show field-level errorsSave profile changesSave successful?Show error and retain draftUpdate saved profileRecalculate completenessShow confirmationNoYesNoYes
8.4 Example acceptance criteria
- A user can create a profile using the required fields.
- Optional fields can be skipped where permitted.
- Invalid input is identified before successful saving.
- Failed saves do not silently discard unsaved user changes.
- A user can edit permitted fields.
- Visibility settings are applied to the relevant profile surfaces.
- Profile completeness does not represent honesty, trustworthiness or personal worth.
8.5 Dependencies
- Shared Platform: account identity and persistence.
- Pik Trust: privacy permissions and access enforcement.
- Pik Pulse: may consume eligible profile attributes for recommendations.
- Pik AI: optional writing assistance.
- Social: may display a profile in social contexts.
9. Decomposition example B — Connect: Connection requests and progression
Connect
Parent features:
- PIK-CON-REQ-001 — Connection request.
- PIK-CON-REL-001 — Connection status.
- PIK-CON-REL-002 — Connection Portal.
Purpose: Enable users to initiate and manage voluntary connections, with mutual acceptance and independently chosen progression.
9.1 Connection request hierarchy
ID suffix	Level	Name
REQ-001-SF-001	Subfeature	Initiate request
REQ-001-SF-002	Subfeature	View pending request
REQ-001-SF-003	Subfeature	Accept request
REQ-001-SF-004	Subfeature	Decline request
REQ-001-SF-005	Subfeature	Cancel sent request
REQ-001-SF-006	Subfeature	Manage request notifications
9.2 Microfeatures
Initiate request
- Display an eligible connection action.
- Check whether the target user is eligible.
- Check whether an existing request already exists.
- Check applicable blocking and restriction rules.
- Let the user select an available intention.
- Confirm the request action.
- Record the request.
- Display the resulting pending state.
- Notify the recipient according to their notification preferences.
Accept request
- Display request details according to privacy rules.
- Allow recipient to accept.
- Confirm the action.
- Verify the request is still pending.
- Check both users' eligibility.
- Create the mutual connection state.
- Update relevant connection views.
- Notify both participants according to their settings.
Decline request
- Allow the recipient to decline.
- Update the request state.
- Prevent the same pending request from remaining active.
- Apply the documented re-request policy.
- Do not expose unnecessary private rejection details.
9.3 Connection request state model
#chatgpt-mermaid-_r_8pg_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pg_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pg_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pg_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pg_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pg_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pg_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pg_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pg_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pg_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pg_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pg_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pg_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pg_ p{margin:0;}#chatgpt-mermaid-_r_8pg_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pg_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_8pg_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_8pg_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pg_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_8pg_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_8pg_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_8pg_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_8pg_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pg_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_8pg_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_8pg_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_8pg_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pg_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pg_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pg_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_8pg_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pg_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pg_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_8pg_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_8pg_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pg_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pg_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pg_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pg_ .cluster-label,#chatgpt-mermaid-_r_8pg_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_8pg_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pg_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_8pg_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_8pg_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pg_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_8pg_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_8pg_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pg_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_8pg_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_8pg_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_8pg_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_8pg_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_8pg_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_8pg_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_8pg_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pg_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pg_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pg_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pg_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pg_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pg_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftPendingAcceptedDeclinedCancelledExpiredActivePausedEndedRestrictedSubmit requestRecipient acceptsRecipient declinesSender cancelsExpiry policy appliesMutual connectionestablishedUser pausesUser resumesConnection endsSafety restrictionEnforcement or user action
The state model is a proposed logical model. Exact expiry rules, re-request behaviour, and whether a paused connection remains visible require approval.
9.4 Connection Portal decomposition
Subfeature	Microfeatures
Connection overview	View current state, view shared details, view permitted milestones
Progression options	View available paths, choose friendship or dating context, view optional milestones
Mutual confirmation	Initiate milestone, invite participant confirmation, record each response
Progression history	View confirmed milestones, correct permitted records
Connection controls	Pause, resume, end, manage visibility
9.5 Critical product rule
A milestone cannot be assigned to another participant without their confirmation.

Friendship and romance must not be forced into one universal progression ladder. A connection may:
- Remain a friendship.
- Develop romantically.
- Stay casual.
- Pause.
- Change intention.
- End.
- Follow no formal milestone path.
The application must not interpret the absence of a response as consent.
9.6 Dependencies
- Discover: eligible profiles and selected intentions.
- Pik Trust: blocking, restrictions and eligibility.
- Shared Platform: notification delivery and identity.
- Chat: communication after an eligible interaction.
- Pik Pulse: discovery ranking before a request is initiated.
10. Decomposition example C — Chat: One-to-one messaging
Chat
Parent feature: PIK-CHA-MSG-001 — One-to-one messaging.

Purpose: Enable two eligible users to exchange private messages.
10.1 Main hierarchy
Subfeature ID	Subfeature	Scope
SF-001	Conversation access	Open and display a conversation
SF-002	Message composition	Enter and prepare a message
SF-003	Message validation	Check message eligibility
SF-004	Message sending	Submit a message
SF-005	Message delivery	Deliver a message
SF-006	Message receiving	Receive and synchronise messages
SF-007	Message rendering	Display conversation messages
SF-008	Message replies	Reply to a specific message
SF-009	Message editing	Modify an eligible sent message
SF-010	Message deletion	Delete under defined rules
SF-011	Message reactions	React to a message
SF-012	Message search	Search permitted conversation history
SF-013	Message status	Display sending, delivery and read states
SF-014	Offline handling	Queue and recover messages
10.2 Composer microfeatures
Microfeature	Expected behaviour
MF-001	Display the message input area
MF-002	Accept supported text input
MF-003	Support multilingual typing
MF-004	Preserve a draft
MF-005	Display character or length guidance where required
MF-006	Validate message content and size
MF-007	Enable send when valid
MF-008	Handle keyboard open and close
MF-009	Maintain appropriate scroll position
MF-010	Provide accessible input labels
MF-011	Support device keyboard predictive text
MF-012	Support device keyboard emoji prediction where available
Predictive text and emoji prediction should normally be treated as device/keyboard integration support, not as independent Pik AI intelligence.
10.3 Message sending microfeatures
- Check the user's conversation access.
- Check current block and restriction rules.
- Validate the message.
- Generate a message identifier.
- Submit the message.
- Handle network unavailability.
- Persist accepted messages.
- Publish delivery events.
- Update the sender's UI state.
- Prevent accidental duplicate sends.
- Retry eligible failed operations.
- Handle an expired or unavailable conversation.
10.4 Message status model
#chatgpt-mermaid-_r_8ph_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8ph_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8ph_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8ph_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8ph_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8ph_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8ph_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8ph_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8ph_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8ph_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8ph_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8ph_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8ph_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8ph_ p{margin:0;}#chatgpt-mermaid-_r_8ph_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8ph_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_8ph_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_8ph_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8ph_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_8ph_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_8ph_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_8ph_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_8ph_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8ph_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_8ph_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_8ph_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_8ph_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8ph_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8ph_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8ph_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_8ph_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8ph_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8ph_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_8ph_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_8ph_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8ph_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8ph_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8ph_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8ph_ .cluster-label,#chatgpt-mermaid-_r_8ph_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_8ph_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8ph_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_8ph_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_8ph_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8ph_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_8ph_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_8ph_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8ph_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_8ph_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_8ph_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_8ph_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_8ph_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_8ph_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_8ph_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_8ph_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8ph_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8ph_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8ph_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8ph_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8ph_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8ph_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8ph_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8ph_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8ph_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8ph_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftSendingSentFailedDeliveredReadDeletedUser sendsServer acceptsSend failsRetryRecipient deliveryconfirmedRead receipt permitted andconfirmedPermitted deletionPermitted deletionPermitted deletion
A read receipt must only be shown when the relevant conditions and user settings permit it. An unavailable read receipt must not be interpreted as evidence that someone ignored or deliberately avoided a message.
10.5 Failure and recovery cases
Scenario	Required behaviour
No network	Preserve draft and queue eligible message
Server unavailable	Show failure or pending state
Duplicate submission	Avoid unintended duplicate messages
Recipient blocks sender	Enforce access restrictions
Conversation becomes unavailable	Prevent sending and explain appropriately
Media upload interrupted	Retain recoverable upload state where safe
User changes device	Synchronise eligible conversation state
Message deleted	Apply defined deletion and visibility rules
Read receipt disabled	Do not fabricate a read state
Notification disabled	Deliver no prohibited notification
10.6 Dependencies
- Shared Platform: authentication, networking, notifications, persistence.
- Pik Trust: access control, block and report rules.
- Pik AI: optional assistance.
- Media infrastructure: images, video, audio and file attachments.
- Event infrastructure: delivery and synchronisation events.
11. Decomposition example D — Social: Content publishing
Social
Parent feature: PIK-SOC-PST-001 — Text posts, with related image and video post features.

Purpose: Allow users to publish social content to an audience they choose.
11.1 Main hierarchy
Subfeature	Scope
Content creation	Compose content
Media selection	Select supported media
Content editing	Modify content before or after publishing as permitted
Audience selection	Select eligible audience
Content preview	Review the publication
Content validation	Validate content and attachments
Content publishing	Publish the post
Content management	Edit or delete permitted posts
Content interaction	Support likes, comments and shares
Content moderation	Apply content rules and enforcement
11.2 Microfeature examples
Content creation
- Open the post composer.
- Enter text.
- Add permitted media.
- Remove selected media.
- Preview media.
- Preserve draft content.
- Cancel composition.
- Warn before losing unsaved changes where appropriate.
Audience selection
- Display available audience options.
- Select a permitted audience.
- Explain the audience choice.
- Save the audience setting.
- Apply the audience to the post.
- Prevent unauthorised viewers from accessing content.
Publishing
- Validate content.
- Validate media.
- Check publishing permissions.
- Submit publication.
- Handle upload interruption.
- Confirm successful publication.
- Update the user's content history.
- Make the post eligible for permitted feed surfaces.
11.3 Content lifecycle
#chatgpt-mermaid-_r_8pi_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pi_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pi_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pi_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pi_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pi_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pi_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pi_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pi_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pi_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pi_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pi_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pi_ p{margin:0;}#chatgpt-mermaid-_r_8pi_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8pi_ .label text,#chatgpt-mermaid-_r_8pi_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ .node rect,#chatgpt-mermaid-_r_8pi_ .node circle,#chatgpt-mermaid-_r_8pi_ .node ellipse,#chatgpt-mermaid-_r_8pi_ .node polygon,#chatgpt-mermaid-_r_8pi_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ .rough-node .label text,#chatgpt-mermaid-_r_8pi_ .node .label text,#chatgpt-mermaid-_r_8pi_ .image-shape .label,#chatgpt-mermaid-_r_8pi_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8pi_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ .rough-node .label,#chatgpt-mermaid-_r_8pi_ .node .label,#chatgpt-mermaid-_r_8pi_ .image-shape .label,#chatgpt-mermaid-_r_8pi_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8pi_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8pi_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pi_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pi_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8pi_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pi_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pi_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pi_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8pi_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8pi_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pi_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8pi_ .icon-shape,#chatgpt-mermaid-_r_8pi_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pi_ .icon-shape p,#chatgpt-mermaid-_r_8pi_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8pi_ .icon-shape .label rect,#chatgpt-mermaid-_r_8pi_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pi_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8pi_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8pi_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pi_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pi_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pi_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pi_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pi_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pi_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pi_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pi_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pi_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pi_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pi_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8pi_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8pi_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ .node rect,#chatgpt-mermaid-_r_8pi_ .node circle,#chatgpt-mermaid-_r_8pi_ .node ellipse,#chatgpt-mermaid-_r_8pi_ .node polygon,#chatgpt-mermaid-_r_8pi_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pi_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8pi_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8pi_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8pi_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pi_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Create draftAdd text or mediaSelect audiencePreviewPublish?Keep draft or discardValidate contentValid and permitted?Show validation or policy resultPublishContent available to eligibleaudienceEdit or delete if permittedModeration and reportingNoYesNoYes
11.4 Important separation
Content publishing and feed ranking are different responsibilities:
- Social determines content lifecycle and audience.
- Pik Pulse determines eligible recommendation ranking.
- Pik Trust enforces policy and moderation.
- Shared Platform stores and delivers media.
A published post must not become publicly accessible merely because it is eligible for recommendation.
12. Decomposition example E — Explore: Shared activity planning
Explore
Parent feature: PIK-EXP-PLN-001 — Activity planning.

Purpose: Help users coordinate activities they voluntarily choose to pursue together.
12.1 Hierarchy
Subfeature	Microfeatures
Activity selection	Choose activity, choose category, review details
Place selection	Search places, view available information, choose a location
Participant invitation	Select participants, send invitation, withdraw invitation
Participation confirmation	Accept, decline, withdraw participation
Schedule coordination	Propose time, review time, confirm time
Budget preferences	Set budget, view proposed cost, revise budget
Plan management	Edit plan, cancel plan, view status
Shared discussion	Open related chat, share plan details
Reminder	Select reminder preference, receive permitted reminder
12.2 Example workflow
1. A user selects an activity.
2. They select a place or provide a location preference.
3. They choose a proposed date and time.
4. They set a budget preference if relevant.
5. They invite selected participants.
6. Each participant independently accepts or declines.
7. The organiser can update or cancel the plan.
8. Participants receive changes according to their settings.
12.3 Required safeguards
- An invitation is not confirmation.
- A proposed budget is not a financial obligation.
- A participant's location must not be disclosed without permission.
- Availability must not be fabricated when an external provider has not supplied it.
- Cancellation must be supported.
- An activity plan does not imply romantic interest or relationship progression.
12.4 Dependencies
- Discover: participant profiles.
- Connect: eligible relationship context.
- Chat: discussion and coordination.
- Shared Platform: time zones and notifications.
- Pik Pulse: relevant suggestions.
- External providers: optional place and availability data.
13. Decomposition example F — Grow: Personal goal tracking
Grow
Parent feature: PIK-GRO-GOL-001 — Personal goals.

Purpose: Allow users to set and manage their own development goals.
13.1 Hierarchy
Subfeature	Microfeatures
Goal creation	Create title, describe goal, select category
Goal configuration	Select target, define timeframe, set optional reminders
Goal progress	Record progress, view progress, update progress
Goal milestones	Define milestones, record completion
Goal management	Edit, pause, resume or delete a goal
Goal privacy	Keep private or share selected information
Goal reflection	Record user-entered reflections
13.2 Example workflow
#chatgpt-mermaid-_r_8pj_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pj_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pj_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pj_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pj_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pj_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pj_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pj_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pj_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pj_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pj_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pj_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pj_ p{margin:0;}#chatgpt-mermaid-_r_8pj_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8pj_ .label text,#chatgpt-mermaid-_r_8pj_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ .node rect,#chatgpt-mermaid-_r_8pj_ .node circle,#chatgpt-mermaid-_r_8pj_ .node ellipse,#chatgpt-mermaid-_r_8pj_ .node polygon,#chatgpt-mermaid-_r_8pj_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ .rough-node .label text,#chatgpt-mermaid-_r_8pj_ .node .label text,#chatgpt-mermaid-_r_8pj_ .image-shape .label,#chatgpt-mermaid-_r_8pj_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8pj_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ .rough-node .label,#chatgpt-mermaid-_r_8pj_ .node .label,#chatgpt-mermaid-_r_8pj_ .image-shape .label,#chatgpt-mermaid-_r_8pj_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8pj_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8pj_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pj_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pj_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8pj_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pj_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pj_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pj_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8pj_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8pj_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pj_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8pj_ .icon-shape,#chatgpt-mermaid-_r_8pj_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pj_ .icon-shape p,#chatgpt-mermaid-_r_8pj_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8pj_ .icon-shape .label rect,#chatgpt-mermaid-_r_8pj_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pj_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8pj_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8pj_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pj_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pj_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pj_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pj_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pj_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pj_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pj_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8pj_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8pj_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ .node rect,#chatgpt-mermaid-_r_8pj_ .node circle,#chatgpt-mermaid-_r_8pj_ .node ellipse,#chatgpt-mermaid-_r_8pj_ .node polygon,#chatgpt-mermaid-_r_8pj_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pj_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8pj_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8pj_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8pj_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pj_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Open GrowCreate personal goalEnter goal detailsChoose target and timeframeSet optional remindersSave goalTrack progressGoal complete?Record completionOptional reflectionNoYes
13.3 Boundaries
- Goals are self-directed.
- Reminders must be optional.
- A missed goal must not create shame-oriented messaging.
- Goal completion must not be used as a measure of personal worth.
- Fitness goals must not be represented as medical advice.
- Personal development must not be dependent on forming connections.
14. Decomposition example G — Pik AI: AI-assisted reply drafting
Supporting layer: Pik AI
Parent feature: PIK-AI-CHA-001 — Reply assistance.

Purpose: Help users draft or improve messages while preserving their authorship and control.
14.1 Subfeatures
- Request assistance.
- Provide permitted context.
- Generate draft suggestions.
- Review suggestions.
- Edit generated content.
- Regenerate suggestions.
- Copy or insert a selected draft.
- Dismiss assistance.
- Provide feedback.
14.2 Microfeatures
Microfeature	Expected behaviour
Request assistance	User explicitly initiates AI support
Context selection	User chooses the content/context shared with the AI
Draft generation	Generate a proposed draft
Alternative drafts	Offer alternatives when appropriate
Edit draft	Allow the user to change generated content
Insert draft	Insert only after user action
Cancel	Close without sending
Feedback	Report an unhelpful or unsafe suggestion
14.3 Mandatory boundaries
- AI does not send messages autonomously.
- AI does not impersonate the user.
- AI does not claim to know the recipient's emotional state.
- AI does not use covert conversation analysis.
- AI assistance must be clearly identified.
- The user remains responsible for reviewing and sending the message.
14.4 Dependencies
- Chat: message composer.
- Pik Trust: data permission and privacy.
- Shared Platform: approved AI configuration and account controls.
- AI provider: model service, subject to data governance.
15. Decomposition example H — Pik Pulse: People recommendation
Supporting layer: Pik Pulse
Parent feature: PIK-PUL-REC-001 — Discovery recommendations.

Purpose: Rank eligible discovery candidates according to declared preferences and approved relevance criteria.
15.1 Subfeatures
1. Candidate eligibility.
2. Preference interpretation.
3. Candidate ranking.
4. Diversity management.
5. Recommendation presentation.
6. Feedback collection.
7. Recommendation control.
8. Ranking quality monitoring.
15.2 Microfeatures
- Retrieve eligible candidate profiles.
- Exclude blocked users.
- Apply visibility restrictions.
- Apply age and intent eligibility.
- Apply explicit discovery filters.
- Consider permitted shared interests.
- Rank candidates according to approved criteria.
- Avoid excessive repetition.
- Display recommendations.
- Accept positive or negative relevance feedback.
- Apply user-selected recommendation controls.
- Record permitted ranking diagnostics.
15.3 Recommendation flow
#chatgpt-mermaid-_r_8pk_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pk_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pk_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pk_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pk_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pk_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pk_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pk_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pk_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pk_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pk_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pk_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pk_ p{margin:0;}#chatgpt-mermaid-_r_8pk_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8pk_ .label text,#chatgpt-mermaid-_r_8pk_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ .node rect,#chatgpt-mermaid-_r_8pk_ .node circle,#chatgpt-mermaid-_r_8pk_ .node ellipse,#chatgpt-mermaid-_r_8pk_ .node polygon,#chatgpt-mermaid-_r_8pk_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ .rough-node .label text,#chatgpt-mermaid-_r_8pk_ .node .label text,#chatgpt-mermaid-_r_8pk_ .image-shape .label,#chatgpt-mermaid-_r_8pk_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8pk_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ .rough-node .label,#chatgpt-mermaid-_r_8pk_ .node .label,#chatgpt-mermaid-_r_8pk_ .image-shape .label,#chatgpt-mermaid-_r_8pk_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8pk_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8pk_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pk_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pk_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8pk_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pk_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pk_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pk_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8pk_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8pk_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pk_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8pk_ .icon-shape,#chatgpt-mermaid-_r_8pk_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pk_ .icon-shape p,#chatgpt-mermaid-_r_8pk_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8pk_ .icon-shape .label rect,#chatgpt-mermaid-_r_8pk_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pk_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8pk_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8pk_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pk_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pk_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pk_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pk_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pk_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pk_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pk_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8pk_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8pk_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ .node rect,#chatgpt-mermaid-_r_8pk_ .node circle,#chatgpt-mermaid-_r_8pk_ .node ellipse,#chatgpt-mermaid-_r_8pk_ .node polygon,#chatgpt-mermaid-_r_8pk_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pk_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8pk_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8pk_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8pk_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pk_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Discovery requestRetrieve eligible candidatesApply privacy and safetyexclusionsApply user-selected filtersCalculate permitted relevanceApply ranking and diversityrulesDisplay candidatesCollect optional feedbackUpdate permitted preferencesignals
15.4 Boundaries
Pulse must not:
- Infer sensitive personal attributes.
- Rank users by human worth.
- Guarantee compatibility.
- Override explicit exclusions.
- Treat paid placement as organic ranking.
- Interpret lack of interaction as proof of rejection or emotional state.
16. Decomposition example I — Pik Trust: Block and report
Supporting layer: Pik Trust
Parent features:
- PIK-TRU-SAF-001 — Block user.
- PIK-TRU-SAF-002 — Report user.
- PIK-TRU-SAF-003 — Report content.
Purpose: Give users practical tools to prevent unwanted interactions and request platform review.
16.1 Blocking hierarchy
Subfeature	Microfeatures
Initiate block	Open block action, review consequences, confirm block
Enforce block	Prevent eligible interactions, apply visibility rules
Manage blocks	View blocked users, unblock where permitted
Report alongside block	Offer reporting separately or together
Synchronise block state	Apply across relevant pillars
16.2 Reporting hierarchy
Subfeature	Microfeatures
Start report	Select report entry point
Identify subject	Select user, content or interaction
Choose category	Select applicable report reason
Provide context	Enter optional explanation
Submit report	Validate and submit
Acknowledge report	Confirm receipt
Review	Route to appropriate moderation process
Outcome	Apply appropriate action
Appeal	Provide eligible review mechanism
16.3 Safety workflow
#chatgpt-mermaid-_r_8pl_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pl_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pl_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pl_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pl_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pl_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pl_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pl_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pl_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pl_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pl_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pl_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pl_ p{margin:0;}#chatgpt-mermaid-_r_8pl_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8pl_ .label text,#chatgpt-mermaid-_r_8pl_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ .node rect,#chatgpt-mermaid-_r_8pl_ .node circle,#chatgpt-mermaid-_r_8pl_ .node ellipse,#chatgpt-mermaid-_r_8pl_ .node polygon,#chatgpt-mermaid-_r_8pl_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ .rough-node .label text,#chatgpt-mermaid-_r_8pl_ .node .label text,#chatgpt-mermaid-_r_8pl_ .image-shape .label,#chatgpt-mermaid-_r_8pl_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8pl_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ .rough-node .label,#chatgpt-mermaid-_r_8pl_ .node .label,#chatgpt-mermaid-_r_8pl_ .image-shape .label,#chatgpt-mermaid-_r_8pl_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8pl_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8pl_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pl_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pl_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8pl_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pl_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pl_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pl_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8pl_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8pl_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pl_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8pl_ .icon-shape,#chatgpt-mermaid-_r_8pl_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pl_ .icon-shape p,#chatgpt-mermaid-_r_8pl_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8pl_ .icon-shape .label rect,#chatgpt-mermaid-_r_8pl_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pl_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8pl_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8pl_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pl_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pl_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pl_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pl_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pl_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pl_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pl_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pl_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pl_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pl_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pl_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8pl_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8pl_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ .node rect,#chatgpt-mermaid-_r_8pl_ .node circle,#chatgpt-mermaid-_r_8pl_ .node ellipse,#chatgpt-mermaid-_r_8pl_ .node polygon,#chatgpt-mermaid-_r_8pl_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pl_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8pl_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8pl_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8pl_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pl_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User selects reportSelect report subjectChoose reasonProvide optional contextSubmitRecord reportSafety reviewPolicy violation established?Close or seek further reviewApply proportionate actionNotify where appropriateEligible appeal or furtherreviewNoYes
16.4 Important distinction
Blocking is a user control. Reporting is a request for platform review. One must not depend on the other.

A report is not proof that a violation occurred. A moderation outcome must follow the documented review standard.
17. Decomposition example J — Shared Platform: Notifications
Parent feature: PIK-SHP-NTF-001 — Push notifications.

Purpose: Deliver relevant, permitted updates to users across Pik.
17.1 Subfeatures
Subfeature	Responsibility
Notification generation	Create a notification from an approved event
Notification eligibility	Determine whether delivery is permitted
Notification preferences	Apply user settings
Notification delivery	Deliver through supported channels
Notification presentation	Display the notification
Notification interaction	Open the relevant destination
Notification history	Display eligible past notifications
Notification management	Mute, dismiss or manage notifications
17.2 Microfeatures
- Receive an approved notification event.
- Identify its originating pillar.
- Identify the intended recipient.
- Check account and permission status.
- Check notification preferences.
- Check quiet-time settings where configured.
- Determine permitted delivery channels.
- Generate the notification payload.
- Deliver the notification.
- Handle delivery failure.
- Avoid unintended duplicate delivery.
- Open the correct application destination.
- Handle an expired or unavailable destination.
- Allow dismissal.
- Record delivery diagnostics under appropriate retention rules.
17.3 Important architecture rule
Shared Platform delivers notifications; it does not decide the underlying meaning of every notification.

For example:
- Connect determines that a connection request exists.
- Chat determines that a new message exists.
- Explore determines that an activity reminder is due.
- Grow determines that a personal reminder is due.
- Shared Platform applies delivery preferences and handles notification transport.
18. Universal microfeatures catalogue
The original planning document specifically requires universal microfeatures such as keyboard interactions, gestures, haptics, loading states, empty states, error recovery, confirmations, undo, retries and offline behaviour.

These should be maintained as a reusable cross-pillar catalogue rather than independently reinvented in every module.
18.1 Input and keyboard interactions
ID	Microfeature	Expected behaviour
PIK-UNI-INP-001	Text input	Accept supported text
PIK-UNI-INP-002	Multiline input	Support multiline fields
PIK-UNI-INP-003	Input validation	Validate permitted formats and values
PIK-UNI-INP-004	Character guidance	Display limits where applicable
PIK-UNI-INP-005	Focus management	Move focus predictably
PIK-UNI-INP-006	Keyboard appearance	Open appropriate keyboard
PIK-UNI-INP-007	Keyboard dismissal	Dismiss keyboard predictably
PIK-UNI-INP-008	Keyboard navigation	Support accessible focus movement
PIK-UNI-INP-009	Draft retention	Preserve eligible unfinished input
PIK-UNI-INP-010	Paste support	Support permitted clipboard input
18.2 Gesture and navigation interactions
ID	Microfeature	Expected behaviour
PIK-UNI-GES-001	Tap	Activate a permitted control
PIK-UNI-GES-002	Long press	Show a contextual action where appropriate
PIK-UNI-GES-003	Swipe	Perform an explicitly defined gesture
PIK-UNI-GES-004	Pull to refresh	Request content refresh where supported
PIK-UNI-GES-005	Scroll	Navigate content predictably
PIK-UNI-GES-006	Back navigation	Return to the appropriate prior context
PIK-UNI-GES-007	Deep-link navigation	Open an authorised destination
PIK-UNI-GES-008	Gesture alternatives	Provide non-gesture access to important actions
18.3 Feedback and state interactions
ID	Microfeature	Expected behaviour
PIK-UNI-STA-001	Loading state	Indicate ongoing work
PIK-UNI-STA-002	Empty state	Explain when no content is available
PIK-UNI-STA-003	Error state	Explain a failed operation
PIK-UNI-STA-004	Success state	Confirm a completed action
PIK-UNI-STA-005	Pending state	Indicate an unresolved action
PIK-UNI-STA-006	Disabled state	Explain or represent unavailable actions
PIK-UNI-STA-007	Offline state	Communicate connectivity limitations
PIK-UNI-STA-008	Retry state	Indicate an attempted recovery
PIK-UNI-STA-009	Confirmation	Request confirmation for consequential actions
PIK-UNI-STA-010	Undo	Reverse eligible recent actions
18.4 Accessibility interactions
- Screen-reader labels.
- Logical reading order.
- Accessible focus indicators.
- Text scaling.
- Adequate contrast.
- Reduced-motion alternatives.
- Accessible error messages.
- Non-colour-only status communication.
- Alternative access to gesture-based actions.
- Appropriate touch-target sizing.
- Keyboard and switch-access support where applicable.
18.5 Haptics and motion
Haptics and animation are reusable interaction capabilities, not standalone main features.

They should be:
- Purposeful.
- Consistent.
- Configurable where appropriate.
- Non-essential to understanding an action.
- Compatible with reduced-motion and device settings.
19. Functional requirements versus non-functional requirements
Prompt 12 must separate what a feature does from how well it must perform.
19.1 Functional requirements
Functional requirements define observable behaviour.

Examples:
- A user can send a message.
- A recipient can accept a connection request.
- A user can select an audience for a post.
- A user can block another user.
- A user can export eligible account information.
19.2 Non-functional requirements
Non-functional requirements define quality and operating constraints.
Category	Example Pik requirement
Performance	Screens should respond within defined performance targets
Reliability	Eligible messages should not silently disappear
Availability	Core account and communication services need defined availability targets
Scalability	Services should handle growth without uncontrolled degradation
Security	Unauthorised users must not access restricted information
Privacy	Personal data must be processed for defined purposes
Accessibility	Core journeys must support applicable accessibility requirements
Localisation	Interfaces must support selected languages and regional formats
Maintainability	Modules should have controlled responsibilities
Observability	Important failures should be detectable
Resilience	Temporary failures should have defined recovery paths
Compatibility	Supported Android versions and devices must be specified
Data integrity	Critical state transitions must be consistent
Auditability	High-impact actions must be traceable
Portability	User export and account-exit requirements must be supported
These requirements should eventually receive measurable thresholds in architecture and feature specifications. Prompt 12 defines their classification, not final numerical targets.
20. Dependency and traceability model
Every feature should have explicit relationships to:
1. Parent feature.
2. Related features.
3. Shared services.
4. User journey.
5. Product principles.
6. Privacy and security requirements.
7. Research evidence.
8. UX screens and interactions.
9. API and data contracts.
10. Test cases.
20.1 Example traceability chain
#chatgpt-mermaid-_r_8pm_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8pm_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pm_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8pm_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8pm_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8pm_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8pm_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8pm_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8pm_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8pm_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pm_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pm_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8pm_ p{margin:0;}#chatgpt-mermaid-_r_8pm_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8pm_ .label text,#chatgpt-mermaid-_r_8pm_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ .node rect,#chatgpt-mermaid-_r_8pm_ .node circle,#chatgpt-mermaid-_r_8pm_ .node ellipse,#chatgpt-mermaid-_r_8pm_ .node polygon,#chatgpt-mermaid-_r_8pm_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ .rough-node .label text,#chatgpt-mermaid-_r_8pm_ .node .label text,#chatgpt-mermaid-_r_8pm_ .image-shape .label,#chatgpt-mermaid-_r_8pm_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8pm_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ .rough-node .label,#chatgpt-mermaid-_r_8pm_ .node .label,#chatgpt-mermaid-_r_8pm_ .image-shape .label,#chatgpt-mermaid-_r_8pm_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8pm_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8pm_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pm_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pm_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8pm_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pm_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pm_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pm_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8pm_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8pm_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8pm_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8pm_ .icon-shape,#chatgpt-mermaid-_r_8pm_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8pm_ .icon-shape p,#chatgpt-mermaid-_r_8pm_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8pm_ .icon-shape .label rect,#chatgpt-mermaid-_r_8pm_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8pm_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8pm_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8pm_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8pm_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8pm_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8pm_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8pm_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8pm_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8pm_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pm_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8pm_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8pm_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pm_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8pm_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8pm_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8pm_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ .node rect,#chatgpt-mermaid-_r_8pm_ .node circle,#chatgpt-mermaid-_r_8pm_ .node ellipse,#chatgpt-mermaid-_r_8pm_ .node polygon,#chatgpt-mermaid-_r_8pm_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8pm_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8pm_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8pm_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8pm_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8pm_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User need: communicateprivatelyRequirement: exchangemessagesFeature: one-to-one messagingSubfeature: send messageMicrofeature: retry failedmessageUX: failed message indicatorAPI: message submissionSystem: retry handlingSecurity: conversation accessTest: retry after networkrecovery
20.2 Bidirectional traceability
Traceability must work in both directions.

Forward:

User need → requirement → feature → microfeature → design → technical specification → test.

Backward:

Test → technical implementation → microfeature → feature → approved requirement → user need.

If a microfeature has no defensible parent requirement or user outcome, it should be reviewed for removal, consolidation or justification.

If a requirement has no implementing feature, it is an orphan requirement and must be resolved.
21. Handling cross-pillar decomposition
Pik's ten pillars will share capabilities. A strict single-parent tree alone is insufficient to represent the full system.

The solution is a primary hierarchy plus explicit cross-links.
Example: Shared activity planning
Decomposition item	Owner
Discover eligible people	Discover
Establish connection eligibility	Connect
Select activity	Explore
Select a place	Explore
Invite participants	Explore
Confirm participants	Explore
Discuss details	Chat
Recommend activities	Pik Pulse
Generate optional plan assistance	Pik AI
Enforce blocking and safety	Pik Trust
Deliver notifications	Shared Platform
Each item retains its own owner and ID.
21.1 Cross-pillar conflict rules
When two pillars have competing requirements:
1. Account and privacy controls take precedence over convenience.
2. Trust and safety restrictions take precedence over recommendations.
3. Explicit user choice takes precedence over inferred preference.
4. Mutual confirmation takes precedence over unilateral relationship labels.
5. The owning pillar controls its domain-specific business rules.
6. Shared Platform controls common service behaviour.
7. No supporting layer may silently override the primary pillar's user-facing contract.
A conflict must be documented and resolved through a decision record rather than buried inside implementation.
22. Decomposition quality and completeness checks
A feature is sufficiently decomposed for the next specification stage only when the following questions can be answered.
Quality check	Required outcome
Parent	Is the parent feature identified?
Ownership	Is one primary owner assigned?
Purpose	Is the user outcome clear?
Scope	Are inclusions and exclusions defined?
Actor	Is the initiating or affected user identified?
Trigger	Is the starting condition known?
Behaviour	Is expected behaviour described?
Inputs	Are required inputs defined?
Outputs	Are expected outputs defined?
States	Are relevant states and transitions identified?
Permissions	Are access rules and consent requirements defined?
Data	Are data requirements identified?
Dependencies	Are upstream and downstream dependencies recorded?
Failure	Are foreseeable failure cases documented?
Recovery	Is the recovery path defined?
Accessibility	Are relevant accessibility behaviours considered?
Acceptance	Can completion be objectively tested?
Traceability	Can the item be traced to a requirement?
Approval	Is its approval state clear?
22.1 Decomposition stopping rule
Do not decompose indefinitely.

Stop when an item is:
- Independently understandable.
- Behaviourally precise.
- Testable.
- Owned.
- Linked to its parent.
- Clear about permissions and dependencies.
- Small enough for meaningful design and engineering specification.
A button's colour, corner radius or animation timing generally belongs in design specifications, not the product feature hierarchy, unless it has an important accessibility, safety or functional consequence.
23. Recommended master documentation structure
The following is the proposed organisation for the Pik knowledge base as it grows.

PIK_PRODUCT
│
├── 01_PRODUCT_FOUNDATION
│   ├── Vision_and_Positioning
│   ├── Product_Scope
│   ├── Ten_Pillar_Architecture
│   └── Product_Principles
│
├── 02_MASTER_FEATURE_REGISTRY
│   ├── Feature_Master_Index
│   ├── Feature_Classification
│   ├── Feature_ID_Registry
│   ├── Duplicate_Register
│   └── Feature_Change_Log
│
├── 03_FEATURE_DECOMPOSITION
│   ├── Decomposition_Standard
│   ├── Discover
│   ├── Connect
│   ├── Chat
│   ├── Social
│   ├── Explore
│   ├── Grow
│   ├── Pik_AI
│   ├── Pik_Pulse
│   ├── Pik_Trust
│   └── Shared_Platform
│
├── 04_CROSS_PILLAR
│   ├── Dependency_Graph
│   ├── Shared_Components
│   ├── Shared_Services
│   ├── Cross_Pillar_Workflows
│   └── Conflict_Register
│
├── 05_REQUIREMENTS
│   ├── Functional_Requirements
│   ├── Non_Functional_Requirements
│   ├── Privacy_Requirements
│   ├── Security_Requirements
│   ├── Accessibility_Requirements
│   └── Acceptance_Criteria
│
└── 06_TRACEABILITY
    ├── User_Need_to_Feature
    ├── Feature_to_Microfeature
    ├── Feature_to_UX
    ├── Feature_to_Architecture
    ├── Feature_to_Test
    └── Approval_and_Decisions

This is a proposed knowledge-base organisation, not a decision about the final repository or folder structure.
24. Proposed decisions for Prompt 12
Decision ID	Proposed decision	Rationale	Status
P12-D01	Adopt seven logical hierarchy levels, L0–L6	Consistent decomposition	Pending
P12-D02	Retain Prompt 11 feature IDs as stable parent IDs	Prevent identifier instability	Pending
P12-D03	Use hierarchical child identifiers	Traceable parent-child relationships	Pending
P12-D04	Separate feature, component, workflow and shared service	Avoid duplicate inventory	Pending
P12-D05	Assign one primary owner to every main feature	Clear accountability	Pending
P12-D06	Use cross-links for shared capabilities	Represent multi-pillar dependencies	Pending
P12-D07	Maintain universal microfeatures as a common catalogue	Reuse interaction behaviour	Pending
P12-D08	Separate functional and non-functional requirements	Improve specification quality	Pending
P12-D09	Require explicit permission and data mapping	Privacy by design	Pending
P12-D10	Require acceptance criteria at appropriate levels	Testability	Pending
P12-D11	Require bidirectional traceability	Prevent orphan requirements	Pending
P12-D12	Do not treat hierarchy as a software architecture	Preserve architectural flexibility	Pending
P12-D13	Preserve historical aliases and retired identifiers	Change-control integrity	Pending
P12-D14	Require a documented decomposition stopping rule	Prevent unnecessary fragmentation	Pending
25. Research gaps and unresolved questions
Gap ID	Question	Why it matters	Required next action
P12-G01	What is the final canonical feature inventory after owner approval?	Parent IDs must remain stable	Review Prompt 11
P12-G02	How should the master registry be stored and versioned?	Source-of-truth management	Knowledge-base design
P12-G03	What is the final release and priority policy?	Controls decomposition depth	Product prioritisation
P12-G04	Which shared components require formal design-system ownership?	Avoid UI duplication	UX architecture
P12-G05	Which shared services need technical ownership?	Avoid ambiguous service boundaries	Stage 5
P12-G06	What is the required approval workflow for sensitive features?	Governance	Stage 6
P12-G07	Which microfeatures should have separate analytics events?	Measurement and observability	Analytics design
P12-G08	Which feature states need audit records?	Security and accountability	Threat and privacy assessment
P12-G09	How should cross-pillar requirements be approved?	Resolve conflicting ownership	Governance design
P12-G10	What is the required level of decomposition for MVP versus later features?	Control planning effort	Roadmap design
25.1 Important limitation
This report establishes the methodology and demonstrates it through representative features. It does not yet decompose every Prompt 11 feature into its full microfeature catalogue. That is the work of Prompts 13–18.

The full feature registry must retain the Prompt 11 inventory and expand it progressively. The examples in this report are illustrative specifications, not final approved engineering requirements.
26. Prompt 12 final assessment
Prompt 12 complete
Report: Main Feature to Microfeature Decomposition

Deliverables
- Seven-level decomposition hierarchy.
- Definitions of feature, subfeature, microfeature, component, workflow, shared service and system function.
- Feature separation rules.
- Unique hierarchical identifier convention.
- Parent-child and cross-link relationship rules.
- Standard decomposition record.
- Functional and non-functional requirement distinction.
- Ten representative decomposition examples.
- Universal microfeature catalogue.
- Cross-pillar dependency and conflict rules.
- Traceability and completeness criteria.
- Proposed knowledge-base structure.
- Decision and research-gap registers.
Methodology: DEFINED

Examples: COMPLETED

All-feature decomposition: PENDING PROMPTS 13–18

Owner approval: PENDING

Architecture specification: NOT STARTED

Application development: NOT AUTHORISED
Key conclusion
Pik must maintain a distinction between what users can do, the smaller behaviours that make those capabilities possible, the reusable components that present them and the underlying system functions that support them.

This decomposition standard is the bridge between the product inventory and the detailed feature specifications. It also provides a consistent structure for developers and AI coding assistants to follow later, without allowing them to invent functionality or make undocumented product decisions.
Next — Prompt 13: Discover and Connect Complete Decomposition
The next report will exhaustively decompose:
- User discovery and search.
- Profiles and profile management.
- Adaptive questionnaires.
- Profile evolution and profile levels.
- Identity and photo verification.
- Compatibility and shared-interest discovery.
- Friendship discovery.
- Adult dating discovery.
- Casual connection discovery.
- International discovery.
- Connection Portal.
- Relationship progression.
- Trust Intelligence.
- Communication analytics.
It will include filters, matching rules, user controls, state transitions, failure cases, data requirements and cross-pillar dependencies.

Stage 2 progress: 2 of 10 prompts complete.

next
Worked for 5m 56s
Stage 2 — Complete Feature Decomposition
