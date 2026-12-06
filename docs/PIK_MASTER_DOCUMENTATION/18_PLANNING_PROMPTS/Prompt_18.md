Prompt 18: Shared Platform and Universal Microfeatures
Objective: Catalogue onboarding, authentication, account management, notifications, settings, accessibility, localisation, subscriptions, payments, support, administration, moderation tools, analytics, media storage, search infrastructure and shared platform services. Also catalogue universal microfeatures such as keyboard interactions, gestures, haptics, loading states, empty states, error recovery, confirmations, undo, retries and offline behaviour.
1. Purpose and architectural role
The Shared Platform is the foundation supporting all ten Pik pillars. It provides common capabilities that individual pillars should not independently rebuild.

Its responsibility is to make the product consistent, secure, accessible, observable and operationally manageable.

It is not simply a miscellaneous collection of features. It is a defined platform layer with reusable services, common interaction standards, shared data contracts and operational controls.

The ten pillars remain:
1. Discover
2. Connect
3. Chat
4. Social
5. Explore
6. Grow
7. Pik AI
8. Pik Pulse
9. Pik Trust
10. Shared Platform
1.1 Shared Platform's core responsibilities
Domain	Responsibility
Onboarding	Guide new users through account setup and initial configuration
Authentication	Establish and protect account access
Account management	Manage identity, account state and account lifecycle
Notifications	Deliver relevant system and product notifications
Settings	Provide centralised user controls
Accessibility	Make core experiences usable by people with different abilities
Localisation	Support languages, regional formats and cultural adaptation
Subscriptions	Manage optional paid access and entitlements
Payments	Coordinate approved payment transactions
Support	Provide user assistance and issue resolution
Administration	Support authorised internal platform operations
Moderation tools	Provide authorised operational interfaces for Trust teams
Analytics	Measure product performance and operational quality
Media storage	Store, retrieve, transform and deliver media
Search infrastructure	Provide shared search capabilities
Shared services	Provide reusable infrastructure and platform-wide functions
Universal microfeatures	Standardise interactions and system states across the application
1.2 Architectural ownership principle
A shared service owns the common capability. The consuming pillar owns the feature-specific experience and business rules.

For example:
- Shared Platform owns notification delivery.
- Chat owns message-notification meaning and conversation-specific preferences.
- Social owns post and comment notification meaning.
- Trust owns safety-notification policy.
- Pik AI owns AI-request notification requirements.
This avoids duplicated infrastructure without transferring feature ownership to the wrong pillar.
Part A — Shared Platform feature catalogue
2. Master module inventory
The following modules form the proposed Shared Platform catalogue.
Module ID	Module	Primary responsibility
PIK-SHP-ONB-001	Onboarding	First-use experience
PIK-SHP-AUT-001	Authentication	Login and identity access
PIK-SHP-ACC-001	Account Management	Account lifecycle
PIK-SHP-NTF-001	Notification Platform	Notification delivery
PIK-SHP-SET-001	Settings Centre	Global user preferences
PIK-SHP-ACC-002	Accessibility Services	Accessibility infrastructure
PIK-SHP-LOC-001	Localisation	Language and regional support
PIK-SHP-SUB-001	Subscription Management	Paid entitlement management
PIK-SHP-PAY-001	Payment Infrastructure	Payment processing integration
PIK-SHP-SUP-001	User Support	Help and issue resolution
PIK-SHP-ADM-001	Administration Platform	Internal operations
PIK-SHP-MOD-001	Moderation Operations Tools	Staff moderation interfaces
PIK-SHP-ANA-001	Analytics Infrastructure	Product and operational analytics
PIK-SHP-MED-001	Media Storage and Delivery	Media lifecycle
PIK-SHP-SRC-001	Search Infrastructure	Shared search services
PIK-SHP-IDN-001	Identity and Profile Infrastructure	Shared account identity
PIK-SHP-DAT-001	Data Platform	Common data services
PIK-SHP-API-001	API and Integration Platform	Service interfaces
PIK-SHP-SEC-001	Platform Security Infrastructure	Common security controls
PIK-SHP-OBS-001	Observability Platform	Logs, metrics and tracing
PIK-SHP-CFG-001	Configuration Management	Feature and environment configuration
PIK-SHP-EXP-001	Experimentation Infrastructure	Controlled product experiments
PIK-SHP-SYN-001	Synchronisation Services	State synchronisation
PIK-SHP-CAC-001	Caching Infrastructure	Controlled data caching
PIK-SHP-BKP-001	Backup and Recovery	Data and service recovery
PIK-SHP-JOB-001	Background Job Infrastructure	Scheduled and asynchronous work
PIK-SHP-INT-001	Integration Management	External provider integrations
PIK-SHP-DEV-001	Device and Session Infrastructure	Device and session records
PIK-SHP-STA-001	Application State Management	Shared state conventions
PIK-SHP-ERR-001	Error Management	Standardised error handling
The identifiers are proposed stable identifiers. They should not be reassigned when a module is renamed or moved.
3. Onboarding — PIK-SHP-ONB-001
3.1 Purpose
Onboarding introduces users to Pik, establishes the minimum required account information and guides them through initial preferences without forcing unnecessary disclosure.

Onboarding must not attempt to collect every possible profile detail before users understand the product.
3.2 Main feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-ONB-001-F01	Welcome experience	Welcome screen, product explanation, value proposition
PIK-SHP-ONB-001-F02	Account entry	Sign-up, existing-account login, supported identity methods
PIK-SHP-ONB-001-F03	Eligibility	Age eligibility, regional eligibility, terms acknowledgement
PIK-SHP-ONB-001-F04	Initial permissions	Notification permission, optional location permission, media permission
PIK-SHP-ONB-001-F05	Intent selection	Friendship, adult dating, casual social, community, other available intentions
PIK-SHP-ONB-001-F06	Initial profile	Display name, profile image, basic introduction
PIK-SHP-ONB-001-F07	Interest setup	Interest selection, topic selection, preference controls
PIK-SHP-ONB-001-F08	Privacy introduction	Visibility, discovery controls, profile privacy
PIK-SHP-ONB-001-F09	Product orientation	Pillar introduction, feature discovery, help
PIK-SHP-ONB-001-F10	Onboarding completion	Review, completion, continuation
PIK-SHP-ONB-001-F11	Resume onboarding	Save progress, resume, skip eligible optional steps
PIK-SHP-ONB-001-F12	Progressive onboarding	Introduce advanced features when relevant
3.3 Onboarding workflow
#chatgpt-mermaid-_r_ad8_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_ad8_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ad8_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ad8_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_ad8_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_ad8_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_ad8_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_ad8_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_ad8_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_ad8_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad8_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad8_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_ad8_ p{margin:0;}#chatgpt-mermaid-_r_ad8_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_ad8_ .label text,#chatgpt-mermaid-_r_ad8_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ .node rect,#chatgpt-mermaid-_r_ad8_ .node circle,#chatgpt-mermaid-_r_ad8_ .node ellipse,#chatgpt-mermaid-_r_ad8_ .node polygon,#chatgpt-mermaid-_r_ad8_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ .rough-node .label text,#chatgpt-mermaid-_r_ad8_ .node .label text,#chatgpt-mermaid-_r_ad8_ .image-shape .label,#chatgpt-mermaid-_r_ad8_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_ad8_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ .rough-node .label,#chatgpt-mermaid-_r_ad8_ .node .label,#chatgpt-mermaid-_r_ad8_ .image-shape .label,#chatgpt-mermaid-_r_ad8_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_ad8_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_ad8_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad8_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad8_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_ad8_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_ad8_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ad8_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ad8_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_ad8_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_ad8_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad8_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_ad8_ .icon-shape,#chatgpt-mermaid-_r_ad8_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_ad8_ .icon-shape p,#chatgpt-mermaid-_r_ad8_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_ad8_ .icon-shape .label rect,#chatgpt-mermaid-_r_ad8_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ad8_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_ad8_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_ad8_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_ad8_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_ad8_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_ad8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_ad8_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_ad8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_ad8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad8_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_ad8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad8_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_ad8_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_ad8_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_ad8_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_ad8_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ .node rect,#chatgpt-mermaid-_r_ad8_ .node circle,#chatgpt-mermaid-_r_ad8_ .node ellipse,#chatgpt-mermaid-_r_ad8_ .node polygon,#chatgpt-mermaid-_r_ad8_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_ad8_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_ad8_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_ad8_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_ad8_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad8_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Install and open PikWelcome and productexplanationCreate account or log inEligibility and requiredacknowledgementsBasic account setupChoose connection intentionsCreate initial profileChoose interests andpreferencesReview privacy controlsOptional permissionsOnboarding completionEnter PikProgressive guidance
3.4 Onboarding microfeatures
- Welcome-screen animation and skip control.
- Progress indicator.
- Step title and explanation.
- Required versus optional field labels.
- Inline validation.
- Field-level error messages.
- Password-manager compatibility.
- Autofill support.
- Keyboard-aware layout.
- Save-and-resume behaviour.
- Back navigation.
- Confirmation before abandoning unsaved work.
- Optional-step skip.
- Permission explanation before operating-system permission prompts.
- Accessibility labels.
- Language selection.
- Screen-reader support.
- Loading and retry states.
- Completion confirmation.
3.5 Important rules
1. Do not require a user to complete every optional profile field during registration.
2. Do not request location permission without explaining the intended feature.
3. Do not treat skipped questions as negative preferences.
4. Do not assume dating intent from gender, age, location or profile information.
5. Adult dating eligibility must be enforced independently of the user's selected intent.
6. Users must be able to revisit eligible onboarding decisions.
7. Permission denial must not silently disable unrelated product functionality.
8. Onboarding should explain essential privacy and safety controls before encouraging discovery.
4. Authentication — PIK-SHP-AUT-001
4.1 Purpose
Authentication establishes whether a person or authorised service can access a Pik account.

Authentication must be separate from public profile identity, social verification and claims about a person's character.
4.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-AUT-001-F01	Registration	Supported registration methods, identifier validation
PIK-SHP-AUT-001-F02	Login	Email or phone login, supported identity-provider login
PIK-SHP-AUT-001-F03	Credential management	Password creation, password update, recovery
PIK-SHP-AUT-001-F04	Verification challenges	Email verification, phone verification, challenge expiry
PIK-SHP-AUT-001-F05	Multi-factor authentication	Supported additional authentication factors
PIK-SHP-AUT-001-F06	Session management	Session creation, refresh, expiry, termination
PIK-SHP-AUT-001-F07	Device recognition	Device registration and session association
PIK-SHP-AUT-001-F08	Login protection	Suspicious-login detection, challenge escalation
PIK-SHP-AUT-001-F09	Account recovery	Recovery request, identity checks, recovery completion
PIK-SHP-AUT-001-F10	Logout	Current-session logout, all-session logout
PIK-SHP-AUT-001-F11	Authentication notifications	New login, credential change, security alert
PIK-SHP-AUT-001-F12	External identity integration	Approved identity-provider integrations
4.3 Authentication states
State	Meaning
Unregistered	No account exists
Registration Pending	Registration has started
Verification Pending	Required verification is incomplete
Active	Account can authenticate
Challenge Required	Additional authentication is required
Recovery Pending	Account recovery is in progress
Temporarily Restricted	Access is limited
Suspended	Access restricted by an authorised enforcement decision
Deactivated	Account has been deactivated
Deletion Pending	Account deletion is being processed
Deleted	Account has reached the approved deletion state
4.4 Authentication safeguards
- Secure credential handling.
- Secure session token lifecycle.
- Session revocation.
- Rate limiting.
- Login challenge protection.
- Account enumeration protection.
- Recovery abuse protection.
- Password reset notification.
- Device/session visibility.
- Security-event auditing.
- Least-privilege access.
- Protection against replay and session fixation.
- Secure external identity-provider integration.
Important distinction: Successful login proves control of an authentication method under the applicable process. It does not prove the user's real-world identity, honesty or trustworthiness.
5. Account Management — PIK-SHP-ACC-001
5.1 Purpose
Account Management governs the user's relationship with Pik as a platform account, including account information, account status, connected devices and lifecycle actions.

It does not replace Discover's public-facing profile management.
5.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-ACC-001-F01	Account overview	Account status, creation information, basic account summary
PIK-SHP-ACC-001-F02	Account identifiers	Email, phone, supported login identifiers
PIK-SHP-ACC-001-F03	Account information	Editable account information
PIK-SHP-ACC-001-F04	Connected accounts	External identity connections
PIK-SHP-ACC-001-F05	Device management	Active devices, device removal
PIK-SHP-ACC-001-F06	Session management interface	Active sessions, revoke session
PIK-SHP-ACC-001-F07	Account status	Active, restricted, deactivated, deletion pending
PIK-SHP-ACC-001-F08	Account deactivation	Temporary deactivation, reactivation rules
PIK-SHP-ACC-001-F09	Account deletion	Request, confirmation, processing, completion
PIK-SHP-ACC-001-F10	Data export	Export request, status, download access
PIK-SHP-ACC-001-F11	Account recovery	Recovery access and support
PIK-SHP-ACC-001-F12	Account transfer restrictions	Prevent unauthorised account transfer
PIK-SHP-ACC-001-F13	Account notifications	Important account-state changes
5.3 Account lifecycle
#chatgpt-mermaid-_r_ad9_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_ad9_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ad9_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ad9_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_ad9_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_ad9_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_ad9_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_ad9_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_ad9_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_ad9_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_ad9_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad9_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad9_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_ad9_ p{margin:0;}#chatgpt-mermaid-_r_ad9_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad9_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_ad9_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_ad9_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_ad9_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_ad9_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_ad9_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_ad9_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_ad9_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_ad9_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_ad9_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_ad9_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_ad9_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_ad9_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ad9_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ad9_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_ad9_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad9_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad9_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_ad9_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_ad9_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_ad9_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_ad9_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ad9_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_ad9_ .cluster-label,#chatgpt-mermaid-_r_ad9_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_ad9_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_ad9_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_ad9_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_ad9_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_ad9_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_ad9_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_ad9_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_ad9_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_ad9_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_ad9_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_ad9_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_ad9_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_ad9_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_ad9_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_ad9_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad9_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_ad9_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_ad9_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_ad9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_ad9_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_ad9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_ad9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad9_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_ad9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ad9_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}RegistrationPendingActiveRestrictedDeactivatedDeletionPendingDeletedRequirements satisfiedAuthorised restrictionRestriction liftedUser actionEligible reactivationDeletion requestedDeletion completedEligible request
5.4 Account versus profile distinction
Account	Public or social profile
Authentication identifiers	Display name
Account state	Profile description
Device and session records	Profile image
Security settings	Interests
Subscription entitlement	Public profile visibility
Data export and deletion	Profile completeness
Account recovery	Profile presentation
One account may have multiple feature-specific representations, but those representations must not create conflicting identities or permissions.
6. Notification Platform — PIK-SHP-NTF-001
6.1 Purpose
The Notification Platform delivers timely, relevant and appropriately prioritised information across Pik.

It provides shared delivery infrastructure, while each pillar determines the meaning, eligibility and context of its notifications.
6.2 Notification categories
Category	Example
Account	Login or security alert
Authentication	Verification code
Connect	Connection request
Chat	New message
Social	Comment or reaction
Explore	Shared activity update
Grow	User-created reminder
Pik AI	AI task completion
Pik Pulse	New recommendation, if enabled
Pik Trust	Report or moderation update
Subscription	Renewal or entitlement update
Payment	Payment result
System	Maintenance or service notice
Support	Support-ticket update
6.3 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-NTF-001-F01	Notification generation	Event intake, notification creation
PIK-SHP-NTF-001-F02	Eligibility evaluation	Account state, permission, recipient eligibility
PIK-SHP-NTF-001-F03	Notification preferences	Category preferences, channel preferences
PIK-SHP-NTF-001-F04	Priority management	Priority classification, urgency policy
PIK-SHP-NTF-001-F05	In-app notifications	Notification centre, unread status
PIK-SHP-NTF-001-F06	Push notifications	Device delivery, push payload
PIK-SHP-NTF-001-F07	Email notifications	Approved email delivery
PIK-SHP-NTF-001-F08	Notification grouping	Bundling, duplicate suppression
PIK-SHP-NTF-001-F09	Notification history	Read, unread, archived states
PIK-SHP-NTF-001-F10	Notification actions	Open, dismiss, mark read
PIK-SHP-NTF-001-F11	Quiet hours	User-selected quiet periods
PIK-SHP-NTF-001-F12	Delivery management	Retry, failure, expiry
PIK-SHP-NTF-001-F13	Notification templates	Localised templates and variables
PIK-SHP-NTF-001-F14	Notification safety	Sensitive-content suppression
PIK-SHP-NTF-001-F15	Notification analytics	Delivery and interaction measurement
6.4 Notification lifecycle
#chatgpt-mermaid-_r_ada_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_ada_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ada_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ada_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_ada_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_ada_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_ada_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_ada_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_ada_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_ada_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_ada_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ada_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ada_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_ada_ p{margin:0;}#chatgpt-mermaid-_r_ada_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_ada_ .label text,#chatgpt-mermaid-_r_ada_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ .node rect,#chatgpt-mermaid-_r_ada_ .node circle,#chatgpt-mermaid-_r_ada_ .node ellipse,#chatgpt-mermaid-_r_ada_ .node polygon,#chatgpt-mermaid-_r_ada_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_ada_ .rough-node .label text,#chatgpt-mermaid-_r_ada_ .node .label text,#chatgpt-mermaid-_r_ada_ .image-shape .label,#chatgpt-mermaid-_r_ada_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_ada_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_ada_ .rough-node .label,#chatgpt-mermaid-_r_ada_ .node .label,#chatgpt-mermaid-_r_ada_ .image-shape .label,#chatgpt-mermaid-_r_ada_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_ada_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_ada_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ada_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ada_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_ada_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_ada_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_ada_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ada_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ada_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_ada_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_ada_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_ada_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ada_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_ada_ .icon-shape,#chatgpt-mermaid-_r_ada_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_ada_ .icon-shape p,#chatgpt-mermaid-_r_ada_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_ada_ .icon-shape .label rect,#chatgpt-mermaid-_r_ada_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ada_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_ada_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_ada_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_ada_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_ada_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_ada_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_ada_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ada_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_ada_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_ada_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_ada_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ada_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_ada_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_ada_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ada_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_ada_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_ada_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ada_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_ada_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ada_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_ada_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_ada_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_ada_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_ada_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_ada_ .node rect,#chatgpt-mermaid-_r_ada_ .node circle,#chatgpt-mermaid-_r_ada_ .node ellipse,#chatgpt-mermaid-_r_ada_ .node polygon,#chatgpt-mermaid-_r_ada_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_ada_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_ada_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_ada_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_ada_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ada_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Domain event occursNotification requestValidate event and recipientCheck account and safety stateCheck preferences andpermissionsSelect eligible channelsCreate notificationDeliverRecord delivery outcomeUser opens or dismissesUpdate notification state
6.5 Notification rules
- Notifications must not disclose private message content on a lock screen by default.
- Users must be able to configure non-essential notification categories.
- Essential security and account notifications must follow a separately documented policy.
- Notifications must respect block, mute, privacy and account restrictions.
- Notification delivery must not imply another person's emotional state.
- Read receipts and online status must not be turned into unsolicited relationship notifications.
- Duplicate events should not create uncontrolled duplicate notifications.
- Notification frequency must not be manipulated to create artificial urgency.
- Push delivery failure must not erase the in-app notification record where the product requires one.
6.6 Notification priority model
Priority	Example	Treatment
Critical	Security incident affecting account access	Immediate eligible delivery
High	Important account or Trust update	Prompt delivery
Normal	New message or connection activity	Standard delivery
Low	Optional recommendation	Preference-dependent
Scheduled	User-created reminder	User-selected schedule
7. Settings Centre — PIK-SHP-SET-001
7.1 Purpose
The Settings Centre is the central interface for controlling how Pik behaves for an individual user.

It should not become a disconnected collection of settings distributed across unrelated screens.
7.2 Settings taxonomy
Settings group	Controls
Account	Account information and lifecycle
Security	Password, sessions, authentication
Privacy	Visibility, data and sharing
Discovery	Discoverability and eligible filters
Connections	Connection request preferences
Chat	Messaging preferences and read receipts
Social	Content audience and interaction settings
Explore	Location and activity preferences
Grow	Goal and reminder privacy
Pik AI	AI use, context and memory controls
Pik Pulse	Personalisation and recommendation controls
Pik Trust	Blocking, reports and safety settings
Notifications	Channels, categories and quiet hours
Accessibility	Text, motion and assistive settings
Language	Application language
Appearance	Theme, layout and display
Subscriptions	Plan and entitlement information
Payments	Approved payment-method management
Support	Help, complaints and support requests
7.3 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-SET-001-F01	Settings navigation	Categories, search, navigation
PIK-SHP-SET-001-F02	Preference management	Toggle, select, update
PIK-SHP-SET-001-F03	Privacy settings	Visibility, sharing, permissions
PIK-SHP-SET-001-F04	Security settings	Password, sessions, authentication
PIK-SHP-SET-001-F05	Communication settings	Messaging and interaction controls
PIK-SHP-SET-001-F06	Discovery settings	Discoverability and recommendation preferences
PIK-SHP-SET-001-F07	AI settings	AI controls and context permissions
PIK-SHP-SET-001-F08	Pulse settings	Ranking and personalisation controls
PIK-SHP-SET-001-F09	Trust settings	Blocking, safety and reporting access
PIK-SHP-SET-001-F10	Notification settings	Channel and category controls
PIK-SHP-SET-001-F11	Accessibility settings	Text, motion and input preferences
PIK-SHP-SET-001-F12	Appearance settings	Theme and display
PIK-SHP-SET-001-F13	Language settings	Language and regional format
PIK-SHP-SET-001-F14	Data controls	Export and deletion
PIK-SHP-SET-001-F15	Settings search	Search and setting discovery
PIK-SHP-SET-001-F16	Settings explanation	Contextual descriptions and consequences
7.4 Settings requirements
Each setting must specify:
- Setting identifier.
- Owner pillar.
- Description.
- Default value.
- Available values.
- Whether it is optional or mandatory.
- Whether a permission is required.
- Whether changing it takes immediate effect.
- Whether it affects other users.
- Whether it can be reversed.
- Whether the change needs confirmation.
- Whether it is synchronised across devices.
- Whether the setting has legal or safety implications.
A setting must not be displayed as enabled if the underlying capability is unavailable or permission has been revoked.
Part B — User experience and platform-wide services
8. Accessibility Services — PIK-SHP-ACC-002
8.1 Purpose
Accessibility must be a platform-wide design requirement, not a feature added after the interface has been completed.

The goal is to make Pik's core journeys usable by people with different visual, auditory, motor, cognitive and language-related needs.
8.2 Accessibility feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-ACC-002-F01	Screen-reader support	Semantic labels, reading order, announcements
PIK-SHP-ACC-002-F02	Text accessibility	Scaling, spacing, legibility
PIK-SHP-ACC-002-F03	Visual accessibility	Contrast, colour independence, focus indicators
PIK-SHP-ACC-002-F04	Motor accessibility	Touch target size, alternative input
PIK-SHP-ACC-002-F05	Motion accessibility	Reduced motion, animation control
PIK-SHP-ACC-002-F06	Audio accessibility	Captions, transcripts, visual alerts
PIK-SHP-ACC-002-F07	Cognitive accessibility	Clear instructions, consistent layouts
PIK-SHP-ACC-002-F08	Form accessibility	Labels, validation, field navigation
PIK-SHP-ACC-002-F09	Navigation accessibility	Predictable focus and navigation
PIK-SHP-ACC-002-F10	Media accessibility	Alt text, captions, accessible controls
PIK-SHP-ACC-002-F11	Accessibility preferences	Saved user preferences
PIK-SHP-ACC-002-F12	Accessibility testing	Automated and manual checks
8.3 Universal accessibility requirements
- Every interactive control must have an accessible name.
- Colour must not be the only way to communicate meaning.
- Text must support appropriate scaling.
- Touch targets must meet the chosen accessibility standard.
- Focus order must be predictable.
- Screen-reader announcements must communicate important state changes.
- Forms must identify errors clearly.
- Media must support appropriate alternative descriptions or captions.
- Animations must respect reduced-motion preferences.
- Time-sensitive interactions must provide reasonable alternatives where possible.
- Essential functions must not rely exclusively on gestures.
- Accessibility settings should persist across sessions.
8.4 Accessibility across Pik pillars
Pillar	Accessibility requirement
Discover	Accessible profiles, filters and profile media
Connect	Accessible request and confirmation controls
Chat	Screen-reader-compatible messages, accessible composer and calls
Social	Accessible media descriptions, captions and interaction controls
Explore	Accessible maps, location results and activity information
Grow	Accessible progress indicators and reminders
Pik AI	Readable responses and accessible controls
Pik Pulse	Accessible ranking explanations and preference controls
Pik Trust	Accessible reporting, blocking and appeals
Shared Platform	Common accessibility infrastructure
Accessibility must be tested in real workflows, not just isolated components.
9. Localisation — PIK-SHP-LOC-001
9.1 Purpose
Localisation allows Pik to operate across languages, regions and cultural environments without assuming that users in the same country share identical preferences or beliefs.

It includes translation, regional formatting, language-specific input and cultural adaptation.
9.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-LOC-001-F01	Language selection	Initial and subsequent selection
PIK-SHP-LOC-001-F02	Interface translation	Navigation, labels, buttons
PIK-SHP-LOC-001-F03	Content localisation	Help, onboarding, policy explanations
PIK-SHP-LOC-001-F04	Date and time formatting	Local formats and time zones
PIK-SHP-LOC-001-F05	Number and currency formatting	Locale-aware representation
PIK-SHP-LOC-001-F06	Text direction	Right-to-left support where required
PIK-SHP-LOC-001-F07	Multilingual input	Unicode and script support
PIK-SHP-LOC-001-F08	Search localisation	Language-aware search
PIK-SHP-LOC-001-F09	Translation support	Eligible user-requested translations
PIK-SHP-LOC-001-F10	Regional content configuration	Region-specific feature availability
PIK-SHP-LOC-001-F11	Cultural adaptation	Locally reviewed language and presentation
PIK-SHP-LOC-001-F12	Translation quality	Review, correction and versioning
9.3 Localisation requirements
- Do not assume that the device language represents the user's preferred language.
- Support language changes without requiring account recreation.
- Preserve original user-authored text where translation is shown.
- Clearly distinguish translated content from the original.
- Do not translate names or identifiers as ordinary prose.
- Support code-switching and multilingual text input where feasible.
- Avoid culturally insensitive default examples.
- Do not infer religion or belief from language, location, name or festival participation.
- Keep regional feature availability separate from language selection.
- Use a clear fallback when a translation is unavailable.
9.4 Proposed initial localisation strategy
An India-first launch could investigate English and selected Indian languages based on actual target-user research.

Language priorities should be decided using:
- Target-segment demand.
- User research.
- Translation quality.
- Moderation coverage.
- Customer-support capacity.
- Accessibility.
- Operational feasibility.
A language should not be launched with poorly translated safety policies or moderation interfaces merely to increase the number of supported languages.
10. Subscription Management — PIK-SHP-SUB-001
10.1 Purpose
Subscription Management controls optional paid access, subscription states, entitlements, renewals and cancellations.

It must not make essential safety, privacy or basic account controls dependent on payment.

The subscription module manages entitlements; it does not own the commercial strategy or decide which features should be monetised.
10.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-SUB-001-F01	Plan catalogue	Available plans, benefits, eligibility
PIK-SHP-SUB-001-F02	Plan comparison	Feature differences, pricing presentation
PIK-SHP-SUB-001-F03	Subscription purchase	Plan selection, checkout handoff
PIK-SHP-SUB-001-F04	Subscription activation	Payment confirmation, entitlement activation
PIK-SHP-SUB-001-F05	Entitlement management	Feature access, limits, expiry
PIK-SHP-SUB-001-F06	Renewal management	Renewal date, renewal state
PIK-SHP-SUB-001-F07	Cancellation	Cancellation request and confirmation
PIK-SHP-SUB-001-F08	Upgrade and downgrade	Plan transitions
PIK-SHP-SUB-001-F09	Refund coordination	Refund request and provider status
PIK-SHP-SUB-001-F10	Billing history	Transaction references and receipts
PIK-SHP-SUB-001-F11	Subscription restoration	Restore eligible purchases
PIK-SHP-SUB-001-F12	Subscription notifications	Renewal and expiry notices
PIK-SHP-SUB-001-F13	Entitlement reconciliation	Resolve inconsistent states
PIK-SHP-SUB-001-F14	Subscription support	Billing issue assistance
10.3 Subscription state model
State	Meaning
Not Subscribed	No active paid entitlement
Purchase Pending	Purchase initiated
Active	Paid entitlement is active
Renewal Pending	Renewal is being processed
Payment Failed	Renewal or purchase failed
Grace Period	Provider-supported grace state, if applicable
Cancelled	Renewal cancelled
Expired	Entitlement expired
Refund Pending	Refund under processing
Refunded	Refund confirmed
Suspended	Entitlement temporarily restricted
Reconciliation Required	Platform and provider states conflict
10.4 Monetisation boundaries
The following must not be placed behind a paywall:
- Blocking.
- Reporting.
- Basic privacy controls.
- Essential account security.
- Data export and deletion access.
- Consent withdrawal.
- Essential Trust notifications.
- Core accessibility controls.
- Access to safety information.
- Ability to appeal eligible high-impact enforcement decisions.
Potential paid features require separate commercial validation and approval. Examples might include enhanced personalisation or additional convenience, but they are not approved by this report.
10.5 Subscription safeguards
- Pricing must be clearly presented.
- Renewal terms must be visible before purchase.
- Cancellation must be discoverable.
- Users must not be misled by false scarcity or artificial urgency.
- Failed payments must not create false active entitlements.
- Entitlements must be reconciled against the payment provider.
- Subscription cancellation must not automatically delete an account.
- Subscription status must not affect a user's perceived social value or ranking.
11. Payment Infrastructure — PIK-SHP-PAY-001
11.1 Scope boundary
Pik's payment infrastructure is a shared integration capability, not a general-purpose financial-services platform.

Its initial purpose is to support approved Pik commercial transactions, such as optional subscriptions.

Shared expenses, reimbursements, gifts and date-cost tracking already discussed under Connect are separate product concepts. They must not automatically become payment-processing functionality.
11.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-PAY-001-F01	Payment-provider integration	Approved provider configuration
PIK-SHP-PAY-001-F02	Checkout initiation	Order and payment request
PIK-SHP-PAY-001-F03	Payment authentication	Provider-supported authentication
PIK-SHP-PAY-001-F04	Payment status	Pending, successful, failed
PIK-SHP-PAY-001-F05	Payment confirmation	Provider confirmation and reconciliation
PIK-SHP-PAY-001-F06	Refund coordination	Refund request and status
PIK-SHP-PAY-001-F07	Transaction history	Payment references and receipts
PIK-SHP-PAY-001-F08	Payment failure handling	Retry and failure explanation
PIK-SHP-PAY-001-F09	Webhook processing	Verified provider events
PIK-SHP-PAY-001-F10	Payment reconciliation	Match internal and provider records
PIK-SHP-PAY-001-F11	Payment notifications	Confirmation and failure alerts
PIK-SHP-PAY-001-F12	Payment support	Dispute and support routing
PIK-SHP-PAY-001-F13	Payment security	Tokenisation and access controls
PIK-SHP-PAY-001-F14	Fraud controls	Transaction-risk checks
11.3 Payment lifecycle
#chatgpt-mermaid-_r_adb_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_adb_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_adb_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_adb_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_adb_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_adb_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_adb_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_adb_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_adb_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_adb_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_adb_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adb_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adb_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_adb_ p{margin:0;}#chatgpt-mermaid-_r_adb_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_adb_ .label text,#chatgpt-mermaid-_r_adb_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ .node rect,#chatgpt-mermaid-_r_adb_ .node circle,#chatgpt-mermaid-_r_adb_ .node ellipse,#chatgpt-mermaid-_r_adb_ .node polygon,#chatgpt-mermaid-_r_adb_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_adb_ .rough-node .label text,#chatgpt-mermaid-_r_adb_ .node .label text,#chatgpt-mermaid-_r_adb_ .image-shape .label,#chatgpt-mermaid-_r_adb_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_adb_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_adb_ .rough-node .label,#chatgpt-mermaid-_r_adb_ .node .label,#chatgpt-mermaid-_r_adb_ .image-shape .label,#chatgpt-mermaid-_r_adb_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_adb_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_adb_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adb_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adb_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_adb_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_adb_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_adb_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_adb_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_adb_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_adb_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_adb_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_adb_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adb_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_adb_ .icon-shape,#chatgpt-mermaid-_r_adb_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_adb_ .icon-shape p,#chatgpt-mermaid-_r_adb_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_adb_ .icon-shape .label rect,#chatgpt-mermaid-_r_adb_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_adb_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_adb_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_adb_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_adb_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_adb_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_adb_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_adb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adb_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_adb_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_adb_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_adb_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adb_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_adb_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_adb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adb_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_adb_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_adb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adb_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_adb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adb_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_adb_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_adb_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_adb_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_adb_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_adb_ .node rect,#chatgpt-mermaid-_r_adb_ .node circle,#chatgpt-mermaid-_r_adb_ .node ellipse,#chatgpt-mermaid-_r_adb_ .node polygon,#chatgpt-mermaid-_r_adb_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_adb_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_adb_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_adb_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_adb_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adb_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User selects paid productCreate orderInitiate provider checkoutUser completes provider flowReceive provider confirmationVerify eventPayment confirmed?Record successful paymentActivate eligible entitlementRecord failure or pending stateShow status and recoveryoptionsIssue receipt or confirmationYesNo
11.4 Payment safety requirements
- Use approved payment providers.
- Avoid storing raw payment credentials.
- Protect provider callbacks and webhook verification.
- Use idempotency to prevent duplicate charges.
- Separate payment status from entitlement status.
- Reconcile delayed or duplicated provider events.
- Provide transaction references for support.
- Protect billing records with access controls.
- Make refund and cancellation terms understandable.
- Do not expose payment information to other users.
- Do not let a user create a financial obligation for another person through a social interaction.
11.5 Explicit exclusions
Unless separately approved, Pik should not become:
- A bank or wallet.
- A peer-to-peer money-transfer provider.
- A lending platform.
- A credit-scoring service.
- An investment platform.
- An escrow service.
- A financial-debt collection service.
12. User Support — PIK-SHP-SUP-001
12.1 Purpose
Support gives users a formal way to obtain assistance, resolve technical problems and understand platform decisions.

It must be distinct from the reporting system, although both may exchange case references where necessary.
12.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-SUP-001-F01	Help centre	Searchable help articles
PIK-SHP-SUP-001-F02	FAQ	Common questions
PIK-SHP-SUP-001-F03	Support request	Ticket creation
PIK-SHP-SUP-001-F04	Issue categorisation	Account, billing, technical, feature
PIK-SHP-SUP-001-F05	Ticket tracking	Status and history
PIK-SHP-SUP-001-F06	Support communication	User-agent correspondence
PIK-SHP-SUP-001-F07	Attachment submission	Eligible screenshots and files
PIK-SHP-SUP-001-F08	Support escalation	Specialist queue
PIK-SHP-SUP-001-F09	Resolution confirmation	Outcome and closure
PIK-SHP-SUP-001-F10	Support feedback	User satisfaction and issue quality
PIK-SHP-SUP-001-F11	Self-service recovery	Approved troubleshooting
PIK-SHP-SUP-001-F12	Support accessibility	Accessible support channels
12.3 Support ticket states
- Draft.
- Submitted.
- Acknowledged.
- Assigned.
- In Progress.
- Waiting for User.
- Waiting for Provider.
- Escalated.
- Resolved.
- Closed.
- Reopened.
12.4 Support boundaries
- Support staff must only access information necessary to resolve the issue.
- A support request must not automatically expose private messages.
- Trust reports must use appropriate restricted case workflows.
- Users must be able to understand when an issue has been escalated.
- Support must not promise an outcome before investigation.
- Security and safety issues need a distinct priority and escalation route.
- User attachments must have controlled access and retention.
13. Administration Platform — PIK-SHP-ADM-001
13.1 Purpose
Administration provides authorised internal staff with the interfaces and controls needed to operate Pik.

It must be designed around least privilege, segregation of duties, traceability and controlled access.
13.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-ADM-001-F01	Staff authentication	Staff identity and secure login
PIK-SHP-ADM-001-F02	Role management	Roles and permissions
PIK-SHP-ADM-001-F03	User account lookup	Restricted account search
PIK-SHP-ADM-001-F04	Operational dashboards	Platform health and queues
PIK-SHP-ADM-001-F05	Configuration control	Approved platform settings
PIK-SHP-ADM-001-F06	Feature availability control	Feature enablement and disablement
PIK-SHP-ADM-001-F07	Support operations	Ticket assignment and resolution
PIK-SHP-ADM-001-F08	Subscription operations	Billing and entitlement support
PIK-SHP-ADM-001-F09	Trust operations access	Restricted handoff to Trust tools
PIK-SHP-ADM-001-F10	Incident operations	Incident status and coordination
PIK-SHP-ADM-001-F11	Audit viewer	Authorised audit-log access
PIK-SHP-ADM-001-F12	Operational reporting	Approved aggregate reports
PIK-SHP-ADM-001-F13	Staff access review	Access review and revocation
PIK-SHP-ADM-001-F14	Administrative approvals	Dual-control actions where required
13.3 Administrative role separation
Role	Permitted scope
Platform Administrator	Approved platform configuration
Customer Support Agent	Limited support case information
Billing Support Agent	Billing and entitlement support
Trust Moderator	Assigned moderation cases
Trust Investigator	Approved restricted investigations
Security Engineer	Security operations and incident response
Data Analyst	Approved analytics datasets
Product Operator	Feature configuration and operational monitoring
Auditor	Read-only access to authorised audit records
Super Administrator	Highly restricted emergency administrative access
One employee should not automatically receive access to every category of user information.
13.4 Administrative safety controls
- Multi-factor authentication.
- Short-lived administrative sessions.
- Role-based and attribute-based access controls.
- Sensitive-data masking.
- Just-in-time elevated permissions.
- Approval for high-impact operations.
- Immutable or tamper-resistant audit records.
- Emergency access procedures.
- Periodic access reviews.
- Immediate staff-access revocation when roles change.
- Monitoring for unusual administrative access.
- Separation between development, testing and production environments.
14. Moderation Operations Tools — PIK-SHP-MOD-001
14.1 Ownership clarification
Pik Trust owns:
- Trust policies.
- Moderation standards.
- Report eligibility.
- Enforcement authority.
- Appeal policy.
- Safety outcomes.
Shared Platform owns the reusable administrative tooling that allows authorised personnel to execute those workflows.

The moderation tools do not independently decide what is allowed.
14.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-MOD-001-F01	Case queue	Queue view, priority, assignment
PIK-SHP-MOD-001-F02	Case detail	Case summary and history
PIK-SHP-MOD-001-F03	Evidence viewer	Restricted evidence presentation
PIK-SHP-MOD-001-F04	Policy reference	Applicable policy and version
PIK-SHP-MOD-001-F05	Decision interface	Permitted enforcement actions
PIK-SHP-MOD-001-F06	Escalation	Specialist and urgent escalation
PIK-SHP-MOD-001-F07	Appeal interface	Appeal review and outcome
PIK-SHP-MOD-001-F08	Case communication	User-facing decision notices
PIK-SHP-MOD-001-F09	Moderator notes	Restricted internal notes
PIK-SHP-MOD-001-F10	Evidence access control	Permission and audit
PIK-SHP-MOD-001-F11	Quality review	Sample audits and consistency checks
PIK-SHP-MOD-001-F12	Workload management	Queue capacity and allocation
PIK-SHP-MOD-001-F13	Policy updates	Versioned policy integration
PIK-SHP-MOD-001-F14	Case closure	Closure, retention and follow-up
14.3 Moderation case workflow
#chatgpt-mermaid-_r_adc_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_adc_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_adc_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_adc_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_adc_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_adc_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_adc_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_adc_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_adc_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_adc_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_adc_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adc_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adc_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_adc_ p{margin:0;}#chatgpt-mermaid-_r_adc_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_adc_ .label text,#chatgpt-mermaid-_r_adc_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ .node rect,#chatgpt-mermaid-_r_adc_ .node circle,#chatgpt-mermaid-_r_adc_ .node ellipse,#chatgpt-mermaid-_r_adc_ .node polygon,#chatgpt-mermaid-_r_adc_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_adc_ .rough-node .label text,#chatgpt-mermaid-_r_adc_ .node .label text,#chatgpt-mermaid-_r_adc_ .image-shape .label,#chatgpt-mermaid-_r_adc_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_adc_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_adc_ .rough-node .label,#chatgpt-mermaid-_r_adc_ .node .label,#chatgpt-mermaid-_r_adc_ .image-shape .label,#chatgpt-mermaid-_r_adc_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_adc_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_adc_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adc_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adc_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_adc_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_adc_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_adc_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_adc_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_adc_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_adc_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_adc_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_adc_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_adc_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_adc_ .icon-shape,#chatgpt-mermaid-_r_adc_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_adc_ .icon-shape p,#chatgpt-mermaid-_r_adc_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_adc_ .icon-shape .label rect,#chatgpt-mermaid-_r_adc_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_adc_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_adc_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_adc_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_adc_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_adc_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_adc_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_adc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adc_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_adc_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_adc_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_adc_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adc_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_adc_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_adc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adc_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_adc_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_adc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adc_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_adc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_adc_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_adc_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_adc_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_adc_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_adc_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_adc_ .node rect,#chatgpt-mermaid-_r_adc_ .node circle,#chatgpt-mermaid-_r_adc_ .node ellipse,#chatgpt-mermaid-_r_adc_ .node polygon,#chatgpt-mermaid-_r_adc_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_adc_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_adc_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_adc_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_adc_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_adc_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Report or system signalTrust case createdShared moderation queueAuthorised reviewer assignedEvidence and policy reviewFurther review required?Escalate or request reviewRecord decisionApply authorised actionNotify relevant userAppeal submitted?Independent appeal workflowClose or monitor caseYesNoYesNo
14.4 Moderation tooling safeguards
- Reviewers must only access assigned cases or approved queues.
- Evidence access must be logged.
- Private communication evidence must not be exposed by default.
- Automated classification must be distinguishable from confirmed findings.
- Policy versions must be visible to reviewers.
- High-impact decisions must support appropriate review.
- Appeals must not be handled solely by the original decision-maker where independence is required.
- Staff must not be able to alter case history without traceability.
15. Analytics Infrastructure — PIK-SHP-ANA-001
15.1 Purpose
Analytics Infrastructure collects and processes approved product and operational measurements to help Pik understand whether its systems are functioning and whether features deliver intended value.

Analytics must not become unrestricted surveillance of users.
15.2 Analytics domains
Domain	Example measurements
Acquisition	Installations, registrations
Onboarding	Completion, abandonment
Discover	Search use, eligible profile views
Connect	Request outcomes and connection milestones
Chat	Delivery reliability, feature usage
Social	Content publishing and interaction
Explore	Saved activities, completed plans
Grow	Goal and routine interactions
Pik AI	Request success, quality feedback, cost
Pik Pulse	Recommendation relevance and diversity
Pik Trust	Report handling, moderation quality, safety incidents
Shared Platform	Availability, latency, errors
Subscription	Conversion, renewal, cancellation
Support	Resolution time and issue categories
15.3 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-ANA-001-F01	Event collection	Approved event intake
PIK-SHP-ANA-001-F02	Event validation	Schema and quality validation
PIK-SHP-ANA-001-F03	Event processing	Normalisation and transformation
PIK-SHP-ANA-001-F04	Aggregation	Aggregate metrics
PIK-SHP-ANA-001-F05	Dashboard infrastructure	Role-based dashboards
PIK-SHP-ANA-001-F06	Funnel analysis	Defined journey analysis
PIK-SHP-ANA-001-F07	Cohort analysis	Approved cohort measurements
PIK-SHP-ANA-001-F08	Retention analysis	Product usage and return patterns
PIK-SHP-ANA-001-F09	Operational analytics	System performance
PIK-SHP-ANA-001-F10	Trust analytics	Safety and moderation quality
PIK-SHP-ANA-001-F11	Experiment measurement	Approved experiment outcomes
PIK-SHP-ANA-001-F12	Data quality monitoring	Missing, delayed and invalid events
PIK-SHP-ANA-001-F13	Access management	Analytics permissions
PIK-SHP-ANA-001-F14	Data retention	Analytics lifecycle
PIK-SHP-ANA-001-F15	Metric definitions	Central metric catalogue
PIK-SHP-ANA-001-F16	Export controls	Approved reporting exports
15.4 Analytics governance
Pik should distinguish:
1. Product analytics.
2. Operational analytics.
3. Security telemetry.
4. Trust and moderation analytics.
5. Financial and subscription analytics.
6. AI and recommendation quality analytics.
These datasets must not be merged indiscriminately.
15.5 Prohibited analytics interpretations
Analytics must not claim that:
- More messages mean more affection.
- Faster replies mean greater attraction.
- A high number of reactions means a stronger relationship.
- Time spent in Pik means improved wellbeing.
- A user's activity level proves honesty.
- A recommendation click proves romantic interest.
- A user who stops using a feature is emotionally disengaged.
Analytics can describe measured activity, not manufacture psychological conclusions.
15.6 Event naming convention
Proposed event format:

PIK.<PILLAR>.<DOMAIN>.<ACTION>

Examples:
- PIK.SHP.ONB.STEP_COMPLETED
- PIK.SHP.AUT.LOGIN_SUCCEEDED
- PIK.SHP.NTF.DELIVERY_FAILED
- PIK.SHP.SET.PREFERENCE_UPDATED
- PIK.SHP.SUB.ENTITLEMENT_ACTIVATED
- PIK.SHP.PAY.TRANSACTION_CONFIRMED
- PIK.SHP.SUP.TICKET_CREATED
- PIK.SHP.MED.UPLOAD_COMPLETED
Event names should be stable, versioned and documented.
16. Media Storage and Delivery — PIK-SHP-MED-001
16.1 Purpose
Media infrastructure provides reusable storage, processing, delivery and lifecycle services for images, videos, audio and other approved files.

The media service must enforce the permissions established by the feature owner and Pik Trust.
16.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-MED-001-F01	Media upload	File selection, upload initiation
PIK-SHP-MED-001-F02	Upload validation	Type, size and integrity checks
PIK-SHP-MED-001-F03	Media processing	Transformation and optimisation
PIK-SHP-MED-001-F04	Image processing	Resizing, compression, thumbnails
PIK-SHP-MED-001-F05	Video processing	Transcoding, previews, thumbnails
PIK-SHP-MED-001-F06	Audio processing	Encoding and playback compatibility
PIK-SHP-MED-001-F07	Media storage	Object storage and metadata
PIK-SHP-MED-001-F08	Media retrieval	Authorised retrieval
PIK-SHP-MED-001-F09	Media delivery	Content delivery and caching
PIK-SHP-MED-001-F10	Access control	Audience and permission enforcement
PIK-SHP-MED-001-F11	Media lifecycle	Retention, deletion and archival
PIK-SHP-MED-001-F12	Media moderation integration	Safety review and restriction
PIK-SHP-MED-001-F13	Media reporting	Report and review reference
PIK-SHP-MED-001-F14	Media metadata	Format, dimensions, duration
PIK-SHP-MED-001-F15	Upload recovery	Interrupted upload recovery
PIK-SHP-MED-001-F16	Media deduplication	Approved duplicate detection
PIK-SHP-MED-001-F17	Media integrity	Checksums and integrity verification
PIK-SHP-MED-001-F18	Media accessibility	Alt-text and caption metadata
16.3 Media ownership by pillar
Pillar	Media examples
Discover	Profile images and introductory media
Connect	Shared connection memories
Chat	Attachments, images, videos and voice messages
Social	Posts, stories, reels and community content
Explore	Activity and place images
Grow	User-selected progress media, where enabled
Pik AI	Generated text or approved generated media references
Pik Pulse	Recommendation thumbnails and eligible previews
Pik Trust	Restricted moderation evidence
Shared Platform	Common media storage and delivery
16.4 Media lifecycle
#chatgpt-mermaid-_r_add_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_add_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_add_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_add_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_add_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_add_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_add_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_add_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_add_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_add_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_add_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_add_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_add_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_add_ p{margin:0;}#chatgpt-mermaid-_r_add_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_add_ .label text,#chatgpt-mermaid-_r_add_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ .node rect,#chatgpt-mermaid-_r_add_ .node circle,#chatgpt-mermaid-_r_add_ .node ellipse,#chatgpt-mermaid-_r_add_ .node polygon,#chatgpt-mermaid-_r_add_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_add_ .rough-node .label text,#chatgpt-mermaid-_r_add_ .node .label text,#chatgpt-mermaid-_r_add_ .image-shape .label,#chatgpt-mermaid-_r_add_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_add_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_add_ .rough-node .label,#chatgpt-mermaid-_r_add_ .node .label,#chatgpt-mermaid-_r_add_ .image-shape .label,#chatgpt-mermaid-_r_add_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_add_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_add_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_add_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_add_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_add_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_add_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_add_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_add_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_add_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_add_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_add_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_add_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_add_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_add_ .icon-shape,#chatgpt-mermaid-_r_add_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_add_ .icon-shape p,#chatgpt-mermaid-_r_add_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_add_ .icon-shape .label rect,#chatgpt-mermaid-_r_add_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_add_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_add_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_add_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_add_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_add_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_add_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_add_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_add_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_add_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_add_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_add_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_add_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_add_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_add_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_add_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_add_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_add_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_add_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_add_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_add_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_add_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_add_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_add_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_add_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_add_ .node rect,#chatgpt-mermaid-_r_add_ .node circle,#chatgpt-mermaid-_r_add_ .node ellipse,#chatgpt-mermaid-_r_add_ .node polygon,#chatgpt-mermaid-_r_add_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_add_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_add_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_add_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_add_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_add_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User selects mediaCheck permission and fileconstraintsUploadValidate integrityProcess mediaApply metadata and accesspolicyStore mediaAuthorised retrievalDisplay or playbackRetention or deletion lifecycle
16.5 Media safeguards
- Enforce file-type and size limits.
- Validate content before processing.
- Protect private media from public access.
- Use secure retrieval permissions.
- Avoid exposing raw storage paths.
- Separate media metadata from sensitive content where possible.
- Apply audience restrictions consistently.
- Support removal and deletion.
- Prevent unauthorised reuse or resharing of private media.
- Apply moderation restrictions where required.
- Preserve appropriate original-versus-processed media relationships.
- Provide secure handling for sensitive Trust evidence.
17. Search Infrastructure — PIK-SHP-SRC-001
17.1 Purpose
Search Infrastructure provides common search services while each product pillar defines what users can search and which records are visible.
17.2 Search domains
- People.
- Profiles.
- Interests.
- Social posts.
- Communities.
- Groups.
- Conversations.
- Messages.
- Places.
- Restaurants and cafés.
- Activities.
- Events.
- Help articles.
- Settings.
- Support records, for authorised staff.
- Administrative records, for authorised staff.
17.3 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-SRC-001-F01	Search request	Query input and submission
PIK-SHP-SRC-001-F02	Query processing	Normalisation and tokenisation
PIK-SHP-SRC-001-F03	Index management	Index creation and updates
PIK-SHP-SRC-001-F04	Search retrieval	Candidate retrieval
PIK-SHP-SRC-001-F05	Ranking integration	Relevance ordering
PIK-SHP-SRC-001-F06	Filtering	Domain-specific filters
PIK-SHP-SRC-001-F07	Autocomplete	Suggestions and recent searches
PIK-SHP-SRC-001-F08	Search history	User-controlled history
PIK-SHP-SRC-001-F09	Search permissions	Visibility and access filtering
PIK-SHP-SRC-001-F10	Multilingual search	Language-aware matching
PIK-SHP-SRC-001-F11	Typo tolerance	Spelling and query correction
PIK-SHP-SRC-001-F12	Empty and error states	No results, unavailable
PIK-SHP-SRC-001-F13	Search feedback	Report or dismiss result
PIK-SHP-SRC-001-F14	Search analytics	Aggregate quality measurement
PIK-SHP-SRC-001-F15	Index refresh	Data freshness
PIK-SHP-SRC-001-F16	Search deletion propagation	Remove ineligible records
17.4 Search ownership
Search domain	Feature owner	Shared responsibility
People	Discover	Search retrieval and indexing
Connections	Connect	Search infrastructure
Messages	Chat	Search infrastructure and access restrictions
Posts	Social	Search infrastructure and visibility
Places	Explore	Search infrastructure and external source integration
Goals	Grow	Search infrastructure and user privacy
Help	Shared Platform	Search infrastructure
Trust cases	Pik Trust	Restricted search infrastructure
Administrative records	Shared Platform	Staff-only search
17.5 Search privacy rules
- Search must respect the underlying record's access policy.
- Private conversations must not become globally searchable.
- Search results must not reveal private profiles.
- Search autocomplete must not disclose restricted entities.
- Search history must be controlled and appropriately deletable.
- Search indexing must respond to privacy and deletion changes.
- Search query data must not be reused for unrelated profiling without an approved purpose.
18. Identity and Profile Infrastructure — PIK-SHP-IDN-001
18.1 Purpose
This module provides the shared technical representation of an account identity across Pik.

It must preserve the distinction between:
- Account identity.
- Public display identity.
- Profile information.
- Verification state.
- Authentication state.
- Trust status.
- Connection state.
18.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-IDN-001-F01	Internal user identifier	Stable internal ID
PIK-SHP-IDN-001-F02	Account identity mapping	Identifier associations
PIK-SHP-IDN-001-F03	Display identity reference	Public profile reference
PIK-SHP-IDN-001-F04	Profile ownership	Ownership validation
PIK-SHP-IDN-001-F05	Identity status	Account and identity state
PIK-SHP-IDN-001-F06	Verification reference	Verification status reference
PIK-SHP-IDN-001-F07	Identity changes	Controlled identity updates
PIK-SHP-IDN-001-F08	Identity access	Service-level identity validation
PIK-SHP-IDN-001-F09	Identity merge prevention	Duplicate and takeover safeguards
PIK-SHP-IDN-001-F10	Identity deletion handling	Lifecycle and reference cleanup
18.3 Identity rules
- Internal identifiers should be stable and non-semantic.
- Public usernames and display names should not be treated as secure identifiers.
- Verification state must be separately represented.
- A profile-level score must not become a trust score.
- Account identity must not reveal private contact details.
- Identity changes must be auditable where necessary.
- Duplicate account resolution must have a documented process.
- Cross-pillar identity references must respect account restrictions and deletion state.
19. Data Platform — PIK-SHP-DAT-001
19.1 Purpose
The Data Platform provides common data infrastructure, data contracts, lifecycle controls and access policies.

It must not become an unrestricted central pool from which every service can retrieve all user data.
19.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-DAT-001-F01	Data catalogue	Entity and dataset registry
PIK-SHP-DAT-001-F02	Data contracts	Schema definitions
PIK-SHP-DAT-001-F03	Data validation	Quality and consistency
PIK-SHP-DAT-001-F04	Data access control	Service and role permissions
PIK-SHP-DAT-001-F05	Data classification	Public, private, restricted
PIK-SHP-DAT-001-F06	Data retention	Retention policy enforcement
PIK-SHP-DAT-001-F07	Data deletion	Deletion propagation
PIK-SHP-DAT-001-F08	Data export	User data export support
PIK-SHP-DAT-001-F09	Data lineage	Source and transformation tracking
PIK-SHP-DAT-001-F10	Data versioning	Schema and migration management
PIK-SHP-DAT-001-F11	Data synchronisation	Cross-service consistency
PIK-SHP-DAT-001-F12	Data archival	Approved archival lifecycle
PIK-SHP-DAT-001-F13	Data quality monitoring	Completeness and accuracy
PIK-SHP-DAT-001-F14	Data governance	Ownership and policy enforcement
19.3 Proposed data classification
Classification	Description	Example
Public	Intended for public display	Public post
User-Private	Accessible to the user and authorised services	Private goal
Connection-Restricted	Shared with specifically authorised participants	Shared plan
Confidential	Restricted operational or account information	Billing record
Highly Restricted	Sensitive Trust, security or private evidence	Moderation evidence
The classification of a record must not be inferred solely from the screen where it appears. It must be defined in the data contract and enforced at the service boundary.
20. API and Integration Platform — PIK-SHP-API-001
20.1 Purpose
The API and Integration Platform provides consistent interfaces between Pik services, approved external providers and client applications.
20.2 Feature decomposition
Feature ID	Feature	Subfeatures
PIK-SHP-API-001-F01	API gateway	Routing and entry control
PIK-SHP-API-001-F02	Authentication integration	Service and client authentication
PIK-SHP-API-001-F03	Authorisation	Permission checks
PIK-SHP-API-001-F04	Request validation	Schema and payload validation
PIK-SHP-API-001-F05	Rate limiting	Request limits
PIK-SHP-API-001-F06	API versioning	Backward-compatible evolution
PIK-SHP-API-001-F07	Service discovery	Service location
PIK-SHP-API-001-F08	External integration	Provider connectors
PIK-SHP-API-001-F09	Webhook handling	Verified external events
PIK-SHP-API-001-F10	Error standardisation	Common error responses
PIK-SHP-API-001-F11	Request tracing	Correlation identifiers
PIK-SHP-API-001-F12	API documentation	Contract documentation
PIK-SHP-API-001-F13	Integration monitoring	Failure and latency metrics
PIK-SHP-API-001-F14	Integration revocation	Disable and revoke access
20.3 Integration principles
- External services must receive only the information necessary for their purpose.
- Provider access must be revocable.
- Integration failures must not silently corrupt Pik records.
- API changes must be versioned.
- Sensitive provider responses must not be exposed to unrelated services.
- Third-party data must be labelled according to its source and freshness.
- Provider terms and data-processing obligations require separate review.
21. Additional shared platform infrastructure
The following modules complete the Shared Platform catalogue.
Module ID	Module	Required responsibilities
PIK-SHP-SEC-001	Security Infrastructure	Shared security controls, secrets and service identity
PIK-SHP-OBS-001	Observability	Logs, metrics, traces, alerts
PIK-SHP-CFG-001	Configuration Management	Environment configuration, feature flags
PIK-SHP-EXP-001	Experimentation	Approved experiments, assignment and rollback
PIK-SHP-SYN-001	Synchronisation	State reconciliation across devices
PIK-SHP-CAC-001	Caching	Cache lifecycle and invalidation
PIK-SHP-BKP-001	Backup and Recovery	Backup validation and recovery
PIK-SHP-JOB-001	Background Jobs	Scheduled and asynchronous tasks
PIK-SHP-INT-001	Integration Management	Provider registry, credentials and health
PIK-SHP-DEV-001	Device and Session Infrastructure	Device metadata and session state
PIK-SHP-STA-001	Application State Management	Consistent client and service states
PIK-SHP-ERR-001	Error Management	Error taxonomy, presentation and recovery
21.1 Security Infrastructure
Security Infrastructure should include:
- Secret management.
- Encryption key management.
- Service identity.
- Access-control enforcement.
- Secure configuration.
- Security policy distribution.
- Vulnerability management integration.
- Security-event collection.
- Secure development controls.
- Security incident integration.
21.2 Observability
Observability should provide:
- Structured logs.
- Metrics.
- Distributed tracing.
- Error monitoring.
- Service health checks.
- Dependency monitoring.
- Alerting.
- Operational dashboards.
- Incident correlation.
- Performance analysis.
Logs must avoid unnecessary personal content, credentials, authentication secrets and private messages.
21.3 Configuration Management
Configuration management should support:
- Environment-specific configuration.
- Feature flags.
- Controlled rollout.
- Configuration validation.
- Versioning.
- Change history.
- Approval for sensitive changes.
- Emergency rollback.
Feature flags must not be used to bypass consent, age eligibility or safety restrictions.
21.4 Experimentation Infrastructure
Experimentation should support:
- Experiment registration.
- Hypothesis documentation.
- Eligible population definition.
- Assignment rules.
- Consent and privacy checks.
- Experiment exposure tracking.
- Metric selection.
- Guardrail metrics.
- Results analysis.
- Rollback.
- Experiment closure.
Experiments must not manipulate users into unwanted relationship actions or reduce safety protections for comparison purposes.
21.5 Synchronisation and caching
Synchronisation and caching must define:
- Source of truth.
- Conflict resolution.
- Version tracking.
- Cache expiry.
- Invalidation triggers.
- Offline update handling.
- Duplicate event handling.
- Deletion propagation.
- Permission-change propagation.
- Cross-device consistency.
Safety restrictions, blocks and privacy changes must propagate reliably to relevant cached and downstream services.
21.6 Backup and recovery
The platform must establish:
- Backup scope.
- Backup frequency.
- Encryption.
- Access restrictions.
- Restoration testing.
- Recovery objectives.
- Disaster-recovery procedures.
- Data deletion implications.
- Backup expiry and lifecycle.
A backup must not become a mechanism for indefinitely retaining information that has been deleted from the active platform. Backup deletion and expiry rules require an explicit data-governance policy.
21.7 Background Job Infrastructure
Background jobs may support:
- Notification delivery.
- Media processing.
- Search indexing.
- Subscription reconciliation.
- Data exports.
- Data deletion.
- Reminder scheduling.
- Analytics aggregation.
- AI processing.
- Moderation queue updates.
- Periodic integrity checks.
Each job must define retries, idempotency, failure handling, priority, timeout and audit requirements.
Part C — Universal microfeatures and interaction standards
22. Universal microfeature framework
Universal microfeatures are small interactions or system behaviours that appear across many Pik features.

They are not independent product pillars. They are reusable experience and engineering standards.

Examples:
- A button's loading state.
- A keyboard opening without covering an input.
- A gesture being recognised correctly.
- A failed upload being retryable.
- A successful save showing confirmation.
- A deleted item disappearing consistently.
- A screen reader announcing a new message.
- An offline action being handled without data loss.
Pik should define these once and apply them consistently.
22.1 Universal microfeature taxonomy
Category ID	Category	Coverage
PIK-UX-MIC-001	Input and keyboard	Typing, validation, focus
PIK-UX-MIC-002	Buttons and controls	Tap, press, disabled states
PIK-UX-MIC-003	Gestures	Swipe, drag, pinch
PIK-UX-MIC-004	Navigation	Back, forward, deep links
PIK-UX-MIC-005	Haptics	Touch feedback
PIK-UX-MIC-006	Loading states	Progress and waiting
PIK-UX-MIC-007	Empty states	No data or no results
PIK-UX-MIC-008	Error states	Failure communication
PIK-UX-MIC-009	Error recovery	Retry and recovery
PIK-UX-MIC-010	Confirmations	Successful action feedback
PIK-UX-MIC-011	Undo	Reversible actions
PIK-UX-MIC-012	Offline behaviour	Network interruption
PIK-UX-MIC-013	Synchronisation	Cross-device state
PIK-UX-MIC-014	Form interactions	Inputs and validation
PIK-UX-MIC-015	Dialogs and sheets	Modal interactions
PIK-UX-MIC-016	Toasts and banners	Temporary status communication
PIK-UX-MIC-017	Media interactions	Preview and playback
PIK-UX-MIC-018	Accessibility interactions	Assistive controls
PIK-UX-MIC-019	Animation and transitions	Motion behaviour
PIK-UX-MIC-020	Time and scheduling	Dates, reminders and time zones
PIK-UX-MIC-021	Privacy interactions	Permission and visibility
PIK-UX-MIC-022	Destructive actions	Delete and irreversible operations
PIK-UX-MIC-023	Long-running operations	Background processing
PIK-UX-MIC-024	Cross-device interactions	State continuity
PIK-UX-MIC-025	Universal error prevention	Duplicate and accidental actions
23. Input and keyboard microfeatures — PIK-UX-MIC-001
23.1 Catalogue
Microfeature ID	Microfeature	Behaviour
PIK-UX-MIC-001-001	Text input	Accept valid text
PIK-UX-MIC-001-002	Numeric input	Restrict to appropriate numeric format
PIK-UX-MIC-001-003	Email input	Appropriate keyboard and validation
PIK-UX-MIC-001-004	Password input	Secure entry and visibility toggle
PIK-UX-MIC-001-005	Search input	Query entry and clear action
PIK-UX-MIC-001-006	Multiline input	Expandable text area
PIK-UX-MIC-001-007	Character counter	Display permitted length
PIK-UX-MIC-001-008	Focus state	Indicate active field
PIK-UX-MIC-001-009	Error state	Explain invalid input
PIK-UX-MIC-001-010	Input clear	Clear entered content
PIK-UX-MIC-001-011	Cursor positioning	Maintain expected cursor location
PIK-UX-MIC-001-012	Text selection	Select and edit text
PIK-UX-MIC-001-013	Copy and paste	Support system clipboard
PIK-UX-MIC-001-014	Undo and redo typing	Restore text edits where supported
PIK-UX-MIC-001-015	Keyboard avoidance	Keep input visible
PIK-UX-MIC-001-016	Keyboard dismissal	Dismiss without unintended submission
PIK-UX-MIC-001-017	Predictive text	Respect operating-system input behaviour
PIK-UX-MIC-001-018	Autocorrect	Allow expected correction
PIK-UX-MIC-001-019	Emoji input	Support emoji
PIK-UX-MIC-001-020	Multilingual typing	Support multiple scripts
PIK-UX-MIC-001-021	Voice input	Respect operating-system voice input
PIK-UX-MIC-001-022	Autofill	Support approved autofill
PIK-UX-MIC-001-023	Secure-field handling	Protect sensitive inputs
PIK-UX-MIC-001-024	Input restoration	Preserve eligible drafts
PIK-UX-MIC-001-025	Input validation timing	Avoid disruptive premature validation
23.2 Context-specific keyboard behaviour
Context	Expected behaviour
Login	Appropriate email, phone or password keyboard
Profile editing	Multiline input and character guidance
Chat	Persistent composer, attachment access, send behaviour
Social post	Multiline writing and media insertion
Search	Search action and clear control
Comments	Compact multiline input
AI prompts	Multiline text and explicit submit action
Support	Structured issue input and attachment controls
Payments	Provider-controlled secure entry where applicable
23.3 Keyboard acceptance criteria
- The active field remains visible when the keyboard opens.
- Focus does not unexpectedly move.
- Input is not lost when switching eligible screens.
- Pressing the keyboard action performs the expected action.
- Password and sensitive fields use appropriate system handling.
- Screen readers identify fields and validation messages.
- Multilingual input does not corrupt text.
- The keyboard does not cause accidental message submission.
24. Buttons and controls — PIK-UX-MIC-002
24.1 Control states
Every reusable button should define:
1. Default.
2. Pressed.
3. Focused.
4. Disabled.
5. Loading.
6. Success, where appropriate.
7. Error, where appropriate.
24.2 Button types
Button type	Typical usage
Primary	Main screen action
Secondary	Supporting action
Tertiary	Low-emphasis action
Destructive	Delete or irreversible action
Icon button	Compact contextual control
Toggle	Enable or disable a setting
Split action	Primary action with secondary choices
Floating action	Contextual primary action
Loading button	Action currently processing
24.3 Universal control requirements
- Clearly communicate what will happen.
- Provide visible press feedback.
- Prevent unintended duplicate submission.
- Distinguish disabled from loading.
- Support keyboard and assistive navigation.
- Use appropriate destructive-action confirmation.
- Avoid ambiguous labels such as “OK” when a specific action label is possible.
- Maintain consistent control behaviour across pillars.
25. Gestures — PIK-UX-MIC-003
25.1 Gesture catalogue
Microfeature ID	Gesture	Potential use
PIK-UX-MIC-003-001	Tap	Select or activate
PIK-UX-MIC-003-002	Double tap	Context-specific action
PIK-UX-MIC-003-003	Long press	Context menu
PIK-UX-MIC-003-004	Swipe left	Dismiss or reveal actions
PIK-UX-MIC-003-005	Swipe right	Navigate or reveal action
PIK-UX-MIC-003-006	Swipe up	Expand or continue
PIK-UX-MIC-003-007	Swipe down	Collapse or refresh
PIK-UX-MIC-003-008	Drag	Reorder or move
PIK-UX-MIC-003-009	Pinch in	Zoom out
PIK-UX-MIC-003-010	Pinch out	Zoom in
PIK-UX-MIC-003-011	Pull to refresh	Refresh eligible content
PIK-UX-MIC-003-012	Edge swipe	System or application navigation
25.2 Gesture rules
- A gesture must have a discoverable purpose.
- Critical functions must have a non-gesture alternative.
- Destructive gestures must avoid accidental activation.
- Swipe directions should remain consistent within similar components.
- Gestures must not conflict with Android system navigation.
- Gesture recognition must provide appropriate feedback.
- Gesture sensitivity should accommodate different motor abilities.
- Long-press actions should not hide essential controls.
26. Navigation — PIK-UX-MIC-004
26.1 Navigation microfeatures
- Bottom navigation.
- Top navigation.
- Back navigation.
- Breadcrumbs where useful.
- Nested navigation.
- Modal navigation.
- Deep links.
- Tab switching.
- Screen restoration.
- Navigation history.
- Navigation guards for unsaved changes.
- Search-to-detail navigation.
- Notification-to-destination navigation.
- External-link handoff.
- Invalid-route handling.
26.2 Navigation principles
1. Users should understand where they are.
2. Back should behave predictably.
3. A deep link must respect access restrictions.
4. A notification must not bypass privacy or eligibility checks.
5. Returning to a previous screen should preserve appropriate state.
6. Authentication expiry should not lose recoverable user input.
7. External handoffs should communicate when the user is leaving Pik.
27. Haptics — PIK-UX-MIC-005
27.1 Haptic catalogue
Microfeature ID	Interaction	Haptic intent
PIK-UX-MIC-005-001	Button press	Light acknowledgement
PIK-UX-MIC-005-002	Toggle	State-change feedback
PIK-UX-MIC-005-003	Successful action	Completion feedback
PIK-UX-MIC-005-004	Error	Distinct but restrained feedback
PIK-UX-MIC-005-005	Selection	Selection acknowledgement
PIK-UX-MIC-005-006	Drag target	Target recognition
PIK-UX-MIC-005-007	Notification	Optional notification feedback
PIK-UX-MIC-005-008	Recording	Recording state feedback
PIK-UX-MIC-005-009	Call controls	Call-state acknowledgement
PIK-UX-MIC-005-010	Accessibility preference	Haptic configuration
27.2 Haptic rules
- Haptics should reinforce an interaction, not substitute for visual or audio communication.
- Users should be able to disable or reduce optional haptics.
- Avoid repeated or excessive vibration.
- Respect operating-system and accessibility settings.
- Avoid implying an action succeeded when it has only started.
28. Loading states — PIK-UX-MIC-006
28.1 Loading-state taxonomy
State	Use
Initial loading	First retrieval
Inline loading	Small component operation
Full-screen loading	Screen-level blocking operation
Skeleton loading	Content layout is known
Determinate progress	Progress can be measured
Indeterminate progress	Duration is unknown
Background processing	User can continue elsewhere
Upload progress	File transfer
Download progress	File retrieval
Waiting for provider	External dependency
Delayed operation	Processing is taking longer than expected
28.2 Loading requirements
- Show loading feedback for operations that take noticeable time.
- Do not display misleading progress percentages.
- Avoid indefinite blocking when a background operation is possible.
- Allow cancellation where safe.
- Explain long-running operations.
- Prevent duplicate actions during processing.
- Preserve state after temporary navigation where appropriate.
- Provide a failure path if the operation times out.
29. Empty states — PIK-UX-MIC-007
29.1 Empty-state categories
Category	Example
First-use	No conversations yet
No results	Search returns nothing
No eligible results	No people match selected filters
No content	No posts available
No saved items	No saved places
No notifications	Notification centre is empty
No history	No recent searches
No groups	User has not joined a group
No goals	No goals created
No recommendations	Pulse has no eligible recommendation
Restricted	Content unavailable due to permissions
Offline	Data cannot currently be retrieved
29.2 Empty-state design
An empty state should communicate:
1. What is empty.
2. Why it is empty, if known.
3. What the user can do next.
4. Whether a filter or permission may be responsible.
5. Whether the state is temporary.
Do not fabricate recommendations merely to avoid an empty screen.
30. Error states — PIK-UX-MIC-008
30.1 Error taxonomy
Error category	Example
Validation	Invalid field
Authentication	Login expired
Permission	Access denied
Network	Connection unavailable
Server	Service failure
Provider	External service unavailable
Conflict	Data changed elsewhere
Rate limit	Too many requests
Resource	Content no longer available
Eligibility	Action not permitted
Payment	Payment unsuccessful
Upload	Media upload failed
Synchronisation	State conflict
Security	Session revoked
Unknown	Unexpected error
30.2 Error message standard
Every user-facing error should aim to include:
- What happened.
- What the user can do.
- Whether the action was completed.
- Whether retry is safe.
- Whether the information is still saved.
- Whether support is available.
Avoid exposing internal stack traces, database details, provider credentials or security-sensitive information.
31. Error recovery and retries — PIK-UX-MIC-009
31.1 Recovery microfeatures
- Retry.
- Resume.
- Cancel.
- Reconnect.
- Refresh.
- Restore draft.
- Reauthenticate.
- Revalidate.
- Re-upload.
- Reconcile.
- Contact support.
- Recover from partial completion.
31.2 Retry rules
Not every failed action should be retried automatically.
Action	Retry treatment
Load public content	Safe retry where appropriate
Search	Retry query
Media upload	Resume or retry with integrity checks
Send message	Check message state before retry
Create connection request	Prevent duplicate request
Purchase subscription	Reconcile payment state before retry
Delete account	Check existing request state
Submit report	Prevent duplicate submission
Change privacy setting	Reconcile saved state
Send AI request	Prevent unintended duplicate generation or charge
Retries must be idempotent where appropriate. A failed network response does not always mean the original action failed.
32. Confirmations — PIK-UX-MIC-010
32.1 Confirmation types
- Action started.
- Action completed.
- Data saved.
- Request submitted.
- Permission updated.
- Connection accepted.
- Media uploaded.
- Subscription activated.
- Payment confirmed.
- Report received.
- Export ready.
- Deletion initiated.
32.2 Confirmation rules
- Confirmation must reflect the actual operation outcome.
- Pending operations must not be presented as completed.
- Success feedback must not appear before authoritative confirmation for consequential operations.
- Important actions should include a useful next step.
- Avoid excessive confirmations for ordinary reversible actions.
33. Undo — PIK-UX-MIC-011
33.1 Potential undo actions
Action	Undo treatment
Archive conversation	Undo where supported
Dismiss recommendation	Undo within defined period, if supported
Remove saved item	Undo where appropriate
Edit text	Undo recent edit
Reorder items	Undo change
Remove draft content	Restore where possible
Hide post	Undo where policy permits
Change non-critical preference	Revert through settings
33.2 Actions that should not be assumed reversible
- Sending a message already delivered.
- Exposing information to another user.
- A completed payment.
- A completed account deletion.
- A Trust enforcement action already applied.
These require specific correction, cancellation, appeal or recovery procedures rather than a misleading universal undo button.
34. Offline behaviour — PIK-UX-MIC-012
34.1 Purpose
Offline behaviour defines how Pik responds when network access is unavailable, unstable or intermittent.
34.2 Offline capability matrix
Capability	Offline behaviour
View cached profile information	Where authorised and available
View cached conversations	Where locally stored and permitted
Read old messages	Subject to local availability and privacy controls
Compose message	Save draft
Send message	Queue or clearly mark unsent
Edit profile	Save pending change where safe
Browse cached social content	Show cached content with freshness indication
Search	Limited local search where supported
Discover new people	Usually unavailable without current data
Submit report	Save safely for submission or explain unavailability
AI assistance	Unavailable unless a specifically approved offline capability exists
Payment	Do not represent as successful without provider confirmation
Account deletion	Show request status and require server-side completion
Media upload	Preserve upload state where safe
34.3 Offline state labels
- Online.
- Connecting.
- Offline.
- Syncing.
- Pending.
- Failed.
- Conflict detected.
- Reauthentication required.
34.4 Offline safeguards
- Do not silently lose drafts.
- Clearly distinguish queued from sent messages.
- Never display an unconfirmed payment as successful.
- Prevent duplicated queued operations.
- Apply server-side permissions when connectivity returns.
- Recheck block and privacy restrictions before replaying queued interactions.
- Avoid replaying stale actions that are no longer valid.
- Clearly communicate which data may be stale.
35. Synchronisation — PIK-UX-MIC-013
35.1 Synchronisation scenarios
- User changes profile on one device.
- User marks notification as read on another device.
- User updates notification preferences.
- User changes privacy settings.
- User archives a conversation.
- User saves or removes a place.
- User changes a Grow goal.
- User revokes AI context access.
- User blocks another account.
- User deletes content.
- User signs out of all devices.
35.2 Synchronisation rules
- Define an authoritative source for each data entity.
- Distinguish local optimistic updates from server-confirmed changes.
- Define conflict resolution.
- Ensure deletion and privacy restrictions propagate.
- Avoid stale caches exposing restricted information.
- Display meaningful conflict states.
- Preserve user input during recoverable conflicts.
- Avoid overwriting newer user changes with stale state.
36. Forms — PIK-UX-MIC-014
36.1 Form microfeatures
- Field labels.
- Placeholder text.
- Required and optional markers.
- Inline help.
- Character counters.
- Input constraints.
- Validation.
- Error messages.
- Save.
- Cancel.
- Reset.
- Draft preservation.
- Multi-step forms.
- Review screen.
- Submission state.
- Success confirmation.
- Accessibility announcements.
36.2 Form rules
- Validate at an appropriate time.
- Preserve valid entries when one field fails.
- Explain why information is requested.
- Avoid collecting redundant information.
- Identify optional fields.
- Prevent duplicate submissions.
- Use suitable keyboard types.
- Allow users to review consequential submissions.
37. Dialogs and bottom sheets — PIK-UX-MIC-015
37.1 Components
- Alert dialog.
- Confirmation dialog.
- Destructive-action dialog.
- Bottom sheet.
- Full-screen sheet.
- Context menu.
- Permission explanation.
- Information popover.
- Date/time picker.
- Selection picker.
- Media viewer.
- Share sheet.
37.2 Behaviour requirements
- Clear title and purpose.
- Understandable action labels.
- Predictable dismissal.
- Appropriate focus handling.
- Accessibility support.
- Correct back-button behaviour.
- No accidental destructive confirmation.
- Preserve underlying state when dismissed.
38. Toasts and banners — PIK-UX-MIC-016
38.1 Toast use cases
- Saved.
- Copied.
- Archived.
- Updated.
- Added to list.
- Removed.
- Action failed.
- Connection restored.
38.2 Banner use cases
- Account restriction.
- Security notice.
- Service disruption.
- Pending upload.
- Offline status.
- Payment status.
- Policy or consent update.
- Important subscription notice.
Toasts are for brief, low-complexity feedback. Important or actionable notices should remain visible in an appropriate persistent location.
39. Media interactions — PIK-UX-MIC-017
Universal media interactions include:
- Preview.
- Play.
- Pause.
- Stop.
- Seek.
- Volume.
- Mute.
- Full-screen.
- Expand.
- Collapse.
- Zoom.
- Rotate where appropriate.
- Download where authorised.
- Upload.
- Retry.
- Cancel.
- Caption display.
- Transcript access.
- Alternative text.
- Media failure state.
- Playback recovery.
- Content warning presentation where required.
Media controls must respect the original owner's permissions and the audience policy.
40. Accessibility interactions — PIK-UX-MIC-018
This category covers accessibility behaviour at component level.
Microfeature	Requirement
Accessible name	Every interactive element has a useful label
Role	Controls expose correct semantic role
State announcement	Changes are communicated to assistive technology
Focus management	Focus moves predictably
Focus restoration	Focus returns appropriately after overlays
Reading order	Content order is logical
Alternative text	Images have appropriate descriptions
Captions	Supported video and audio have captions
Transcript	Eligible audio has transcript access
Reduced motion	Optional motion can be reduced
Text scaling	Layout remains usable
Contrast	Text and controls remain distinguishable
Error announcement	Validation failures are announced
Gesture alternative	Essential actions have alternatives
41. Animation and transitions — PIK-UX-MIC-019
41.1 Animation categories
- Screen transitions.
- Modal transitions.
- Button feedback.
- Loading animations.
- Skeleton transitions.
- Success animations.
- Profile image transitions.
- Media transitions.
- Feed loading transitions.
- Progress indicators.
- Empty-state illustrations.
- Celebration effects.
41.2 Animation rules
- Motion should communicate state or hierarchy.
- Avoid motion that blocks interaction.
- Avoid excessive animation.
- Respect reduced-motion settings.
- Keep animation consistent across similar components.
- Ensure state changes are communicated without relying exclusively on animation.
- Avoid artificial urgency and manipulative reward loops.
42. Time and scheduling — PIK-UX-MIC-020
42.1 Time-related microfeatures
- Date selection.
- Time selection.
- Time-zone selection.
- Relative-time display.
- Absolute-time display.
- Calendar integration, if approved.
- Reminder scheduling.
- Recurrence.
- Expiry.
- Countdown.
- Time-zone conversion.
- Daylight-saving handling.
- Schedule modification.
- Schedule cancellation.
42.2 Requirements
- Store timestamps with unambiguous time-zone semantics.
- Display time in the appropriate user or event time zone.
- Avoid confusing local time with server time.
- Recalculate reminders when a user changes time zone where appropriate.
- Clearly communicate event time zones.
- Do not imply an event is available or confirmed without authoritative information.
43. Privacy interactions — PIK-UX-MIC-021
43.1 Microfeatures
- Permission explanation.
- Consent prompt.
- Consent confirmation.
- Consent withdrawal.
- Visibility selection.
- Audience selection.
- Location-sharing control.
- Private-content indicator.
- AI-context selection.
- Data-export request.
- Deletion request.
- Session revocation.
- Block control.
- Restriction explanation.
- Data-use explanation.
43.2 Requirements
- Explain the purpose before asking for permission.
- Do not bundle unrelated permissions.
- Distinguish optional from essential processing.
- Allow revocation where applicable.
- Reflect changes in downstream services.
- Avoid misleading visual indicators.
- Preserve a record of relevant consent changes.
- Do not use an unrelated feature's permission as blanket permission for another feature.
44. Destructive actions — PIK-UX-MIC-022
44.1 Destructive-action catalogue
- Delete message.
- Delete post.
- Delete media.
- Remove connection.
- Leave group.
- Delete goal.
- Clear history.
- Revoke integration.
- Cancel subscription.
- Remove payment method.
- Deactivate account.
- Delete account.
- Remove saved data.
44.2 Requirements
- Identify what will be affected.
- Explain whether the action is reversible.
- Clarify whether other users may still retain lawful copies or previously delivered information.
- Require confirmation where impact is significant.
- Prevent accidental repeated activation.
- Provide a safe recovery or appeal route where appropriate.
- Do not imply that deleting a local copy deletes every recipient's copy.
45. Long-running operations — PIK-UX-MIC-023
45.1 Operations
- Media processing.
- AI generation.
- Large data export.
- Account deletion.
- Search reindexing.
- Subscription reconciliation.
- Video processing.
- Backup restoration.
- Large uploads.
- Moderation review.
45.2 Required behaviour
- Assign an operation identifier.
- Provide a clear status.
- Allow cancellation where safe.
- Provide completion notification where appropriate.
- Support retry without duplication.
- Preserve operation history where needed.
- Explain failures.
- Avoid requiring the user to keep the screen open unnecessarily.
46. Cross-device interactions — PIK-UX-MIC-024
Universal cross-device behaviour includes:
- Account session continuity.
- Settings synchronisation.
- Notification-state synchronisation.
- Draft synchronisation where approved.
- Profile-state synchronisation.
- Device revocation.
- Session expiry.
- Conflict resolution.
- Device-specific permission management.
- Security alerts for new sessions.
A setting changed on one device should not silently revert because another device is using stale local data.
47. Universal error prevention — PIK-UX-MIC-025
47.1 Catalogue
- Duplicate-action prevention.
- Idempotency.
- Accidental-tap prevention.
- Unsaved-change warnings.
- Form validation.
- Permission pre-check.
- Eligibility pre-check.
- Stale-data detection.
- Conflict detection.
- Confirmation for destructive actions.
- Transaction-state reconciliation.
- Safe retry.
- Duplicate notification suppression.
- Safe deep-link validation.
- Access-control revalidation.
47.2 Universal state model
Every reusable interaction should be assessed against these states:
State	Meaning
Idle	No action in progress
Focused	Input or control has focus
Selected	User has selected an item
Pressed	Interaction is being activated
Loading	Operation is processing
Pending	Waiting for completion or external response
Success	Operation completed
Error	Operation failed
Disabled	Action unavailable
Restricted	Action prohibited by policy or permissions
Offline	Network unavailable
Syncing	Local and server state are reconciling
Cancelled	Operation cancelled
Expired	Action or request is no longer valid
Archived	Item is retained but no longer in the active view
Deleted	Item has been removed under the applicable lifecycle
Not every component needs every state. Each component specification must identify the states that apply.
48. Universal microfeature application matrix
Microfeature	Discover	Connect	Chat	Social	Explore	Grow	AI	Pulse	Trust
Keyboard	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Gestures	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Haptics	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Loading	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Empty states	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Error recovery	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Confirmation	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Undo	Where appropriate	Where appropriate	Where appropriate	Where appropriate	Where appropriate	Where appropriate	Where appropriate	Where appropriate	Restricted
Offline	Limited	Limited	Yes, defined behaviour	Limited	Limited	Limited	Limited	Limited	Restricted
Accessibility	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
Privacy controls	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes	Yes
49. Shared component library
Shared Platform should maintain a reusable component catalogue.
49.1 Core components
Component ID	Component	Purpose
PIK-CMP-001	Primary Button	Main action
PIK-CMP-002	Secondary Button	Supporting action
PIK-CMP-003	Icon Button	Compact action
PIK-CMP-004	Text Input	Text entry
PIK-CMP-005	Search Field	Search entry
PIK-CMP-006	Multiline Composer	Long-form entry
PIK-CMP-007	Toggle	Boolean preference
PIK-CMP-008	Checkbox	Multiple selection
PIK-CMP-009	Radio Selection	Single selection
PIK-CMP-010	Dropdown	Option selection
PIK-CMP-011	Bottom Navigation	Main application navigation
PIK-CMP-012	Top App Bar	Screen-level navigation
PIK-CMP-013	Profile Avatar	Identity image
PIK-CMP-014	Profile Card	Profile presentation
PIK-CMP-015	Content Card	Social content presentation
PIK-CMP-016	List Item	Reusable list row
PIK-CMP-017	Notification Item	Notification display
PIK-CMP-018	Status Badge	State indicator
PIK-CMP-019	Progress Indicator	Operation progress
PIK-CMP-020	Skeleton Loader	Loading placeholder
PIK-CMP-021	Empty State	No-data presentation
PIK-CMP-022	Error State	Failure presentation
PIK-CMP-023	Confirmation Dialog	Confirmation
PIK-CMP-024	Bottom Sheet	Contextual interaction
PIK-CMP-025	Toast	Temporary feedback
PIK-CMP-026	Banner	Persistent notice
PIK-CMP-027	Date Picker	Date selection
PIK-CMP-028	Time Picker	Time selection
PIK-CMP-029	Media Viewer	Image/video viewing
PIK-CMP-030	Audio Player	Audio playback
PIK-CMP-031	Attachment Picker	File selection
PIK-CMP-032	Filter Chip	Filter selection
PIK-CMP-033	Tab Bar	Local navigation
PIK-CMP-034	Pagination Control	Result navigation
PIK-CMP-035	Pull-to-Refresh Container	Refresh interaction
PIK-CMP-036	Offline Indicator	Network state
PIK-CMP-037	Privacy Indicator	Visibility or permission status
PIK-CMP-038	Accessibility Control	Accessible component options
PIK-CMP-039	Subscription Card	Plan presentation
PIK-CMP-040	Support Ticket Item	Support status
49.2 Component specification requirements
Every reusable component must define:
- Unique component ID.
- Component name.
- Description.
- Owning platform team.
- Supported contexts.
- Inputs and outputs.
- Available variants.
- Visual states.
- Interaction states.
- Accessibility behaviour.
- Loading behaviour.
- Error behaviour.
- Responsive behaviour.
- Localisation behaviour.
- Privacy requirements.
- Analytics events, where justified.
- Testing requirements.
- Version and deprecation status.
A component must not be considered reusable merely because it appears on several screens. Its interaction contract must be consistent.
Part D — Shared workflows, data and system architecture
50. Shared Platform workflow catalogue
Workflow ID	Workflow	Main stages
PIK-SHP-WF-001	New user onboarding	Welcome → registration → eligibility → profile → preferences
PIK-SHP-WF-002	Existing user login	Credentials → authentication → session
PIK-SHP-WF-003	Account recovery	Request → verification → recovery
PIK-SHP-WF-004	Session revocation	Select session → confirm → revoke
PIK-SHP-WF-005	Account deactivation	Request → explain consequences → confirm → deactivate
PIK-SHP-WF-006	Account deletion	Request → verify → explain → confirm → process
PIK-SHP-WF-007	Notification delivery	Event → eligibility → preferences → delivery
PIK-SHP-WF-008	Notification preference update	Select category → change → save
PIK-SHP-WF-009	Privacy setting update	Select setting → validate → save → propagate
PIK-SHP-WF-010	Accessibility preference update	Select preference → save → apply
PIK-SHP-WF-011	Language change	Select language → validate → reload localised interface
PIK-SHP-WF-012	Subscription purchase	Select plan → checkout → confirm → entitlement
PIK-SHP-WF-013	Subscription cancellation	Open plan → cancel → confirm → provider update
PIK-SHP-WF-014	Payment reconciliation	Provider event → verify → reconcile → update
PIK-SHP-WF-015	Support ticket creation	Select issue → describe → attach → submit
PIK-SHP-WF-016	Support ticket resolution	Assign → investigate → respond → close
PIK-SHP-WF-017	Moderation case review	Assign → inspect → decide → notify
PIK-SHP-WF-018	Analytics event processing	Collect → validate → transform → aggregate
PIK-SHP-WF-019	Media upload	Select → validate → upload → process → store
PIK-SHP-WF-020	Media deletion	Request → verify permissions → delete → invalidate
PIK-SHP-WF-021	Search request	Query → validate access → retrieve → rank → display
PIK-SHP-WF-022	Data export	Request → verify → prepare → deliver
PIK-SHP-WF-023	Data deletion propagation	Request → identify records → delete → reconcile
PIK-SHP-WF-024	Feature configuration change	Propose → validate → approve → deploy
PIK-SHP-WF-025	Experiment launch	Register → review → approve → assign → monitor
PIK-SHP-WF-026	Security incident response	Detect → triage → contain → investigate → recover
PIK-SHP-WF-027	Backup restoration	Validate request → restore → verify → resume
PIK-SHP-WF-028	Offline synchronisation	Reconnect → compare states → validate → reconcile
51. Critical state-transition requirements
51.1 Account deletion
Account deletion is a cross-pillar workflow, not a single database operation.

It must account for:
- Account and authentication state.
- Public profiles.
- Connection records.
- Chat records.
- Social posts and media.
- Shared plans and memories.
- Personal goals and journals.
- AI conversations and eligible retained context.
- Recommendation records.
- Search indexes.
- Notifications.
- Subscription and payment records.
- Trust and security records.
- Backups and caches.
The final treatment of each record depends on ownership, user rights, legal retention obligations and the rights of other participants.

A deletion workflow must distinguish:
1. Data deleted from active user-facing systems.
2. Data removed from search indexes and caches.
3. Data retained under an approved legal or security exception.
4. Data retained by other participants where independently authorised.
5. Data awaiting backup expiry under a documented policy.
51.2 Account restriction
A restriction must propagate to all relevant pillars.

Examples:
- Chat may prevent new interactions.
- Discover may remove the account from eligible discovery.
- Social may restrict publishing or visibility.
- Connect may prevent new requests.
- Explore may restrict invitations.
- Pik Pulse must exclude ineligible recommendations.
- Pik AI must not facilitate prohibited interactions.
- Shared Platform must enforce authentication and notification restrictions.
The restriction's scope and duration must be explicit. A restriction in one feature must not automatically become an unrelated global punishment.
51.3 Notification preference changes
When a user changes a notification preference:
1. Save the new preference.
2. Validate that the preference is permitted.
3. Apply it to future eligible notifications.
4. Reconcile queued notifications where applicable.
5. Preserve separately required security notices.
6. Synchronise the preference across devices.
7. Record the setting change.
51.4 Media deletion
When media is deleted:
1. Validate ownership or authorised deletion rights.
2. Apply the relevant content state change.
3. Stop new unauthorised retrieval.
4. Invalidate caches.
5. Update search indexes.
6. Notify relevant downstream services.
7. Process stored derivatives and thumbnails.
8. Apply backup and retention rules.
9. Record completion or any permitted exception.
52. Cross-pillar dependency catalogue
Dependency ID	Upstream	Downstream	Dependency
PIK-SHP-XDEP-001	Authentication	All pillars	Authenticated account state
PIK-SHP-XDEP-002	Account Management	All pillars	Account status
PIK-SHP-XDEP-003	Identity Infrastructure	Discover	Internal identity reference
PIK-SHP-XDEP-004	Settings Centre	All pillars	User preferences
PIK-SHP-XDEP-005	Notification Platform	All pillars	Notification delivery
PIK-SHP-XDEP-006	Accessibility Services	All pillars	Accessible interaction standards
PIK-SHP-XDEP-007	Localisation	All pillars	Language and regional formats
PIK-SHP-XDEP-008	Media Infrastructure	Chat	Attachments and media
PIK-SHP-XDEP-009	Media Infrastructure	Social	Posts and story media
PIK-SHP-XDEP-010	Media Infrastructure	Discover	Profile media
PIK-SHP-XDEP-011	Media Infrastructure	Explore	Activity and place images
PIK-SHP-XDEP-012	Search Infrastructure	Discover	People search
PIK-SHP-XDEP-013	Search Infrastructure	Social	Content search
PIK-SHP-XDEP-014	Search Infrastructure	Chat	Conversation search
PIK-SHP-XDEP-015	Search Infrastructure	Explore	Place and activity search
PIK-SHP-XDEP-016	Data Platform	All pillars	Data contracts and lifecycle
PIK-SHP-XDEP-017	API Platform	All pillars	Shared service interfaces
PIK-SHP-XDEP-018	Analytics Infrastructure	All pillars	Approved measurement
PIK-SHP-XDEP-019	Trust	Shared Platform	Policy and restrictions
PIK-SHP-XDEP-020	Pik Pulse	Shared Platform	Recommendation result delivery
PIK-SHP-XDEP-021	Pik AI	Shared Platform	AI request infrastructure
PIK-SHP-XDEP-022	Subscription Management	Account Management	Entitlements
PIK-SHP-XDEP-023	Payment Infrastructure	Subscription Management	Payment confirmation
PIK-SHP-XDEP-024	Support	Account Management	Account issue resolution
PIK-SHP-XDEP-025	Moderation Tools	Pik Trust	Case operations
PIK-SHP-XDEP-026	Observability	All services	Logs, metrics and traces
PIK-SHP-XDEP-027	Configuration Management	All services	Controlled configuration
PIK-SHP-XDEP-028	Synchronisation	All pillars	Cross-device state
PIK-SHP-XDEP-029	Background Jobs	All pillars	Asynchronous processing
PIK-SHP-XDEP-030	Security Infrastructure	All services	Shared security controls
PIK-SHP-XDEP-031	Localisation	Support	Translated help and communication
PIK-SHP-XDEP-032	Accessibility	Moderation Tools	Accessible internal operations
PIK-SHP-XDEP-033	Data Deletion	Search and Media	Downstream deletion propagation
PIK-SHP-XDEP-034	Notification Platform	Trust	Safety notices
PIK-SHP-XDEP-035	Configuration Management	Experimentation	Controlled feature rollout
53. Dependency architecture
#chatgpt-mermaid-_r_ade_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_ade_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ade_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_ade_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_ade_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_ade_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_ade_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_ade_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_ade_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_ade_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_ade_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ade_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ade_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_ade_ p{margin:0;}#chatgpt-mermaid-_r_ade_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_ade_ .label text,#chatgpt-mermaid-_r_ade_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ .node rect,#chatgpt-mermaid-_r_ade_ .node circle,#chatgpt-mermaid-_r_ade_ .node ellipse,#chatgpt-mermaid-_r_ade_ .node polygon,#chatgpt-mermaid-_r_ade_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_ade_ .rough-node .label text,#chatgpt-mermaid-_r_ade_ .node .label text,#chatgpt-mermaid-_r_ade_ .image-shape .label,#chatgpt-mermaid-_r_ade_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_ade_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_ade_ .rough-node .label,#chatgpt-mermaid-_r_ade_ .node .label,#chatgpt-mermaid-_r_ade_ .image-shape .label,#chatgpt-mermaid-_r_ade_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_ade_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_ade_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ade_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ade_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_ade_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_ade_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_ade_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ade_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ade_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_ade_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_ade_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_ade_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_ade_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_ade_ .icon-shape,#chatgpt-mermaid-_r_ade_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_ade_ .icon-shape p,#chatgpt-mermaid-_r_ade_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_ade_ .icon-shape .label rect,#chatgpt-mermaid-_r_ade_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_ade_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_ade_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_ade_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_ade_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_ade_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_ade_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_ade_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ade_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_ade_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_ade_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_ade_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ade_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_ade_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_ade_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ade_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_ade_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_ade_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ade_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_ade_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_ade_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_ade_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_ade_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_ade_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_ade_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_ade_ .node rect,#chatgpt-mermaid-_r_ade_ .node circle,#chatgpt-mermaid-_r_ade_ .node ellipse,#chatgpt-mermaid-_r_ade_ .node polygon,#chatgpt-mermaid-_r_ade_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_ade_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_ade_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_ade_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_ade_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_ade_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}OperationsShared ServicesProduct PillarsUser ExperienceAdministrationModeration ToolsObservabilitySecurityBackground JobsIdentityMediaSearchData PlatformAPI PlatformAnalyticsSubscriptionsPaymentsDiscoverConnectChatSocialExploreGrowPik AIPik PulsePik TrustOnboardingAccount ManagementSettingsNotificationsAccessibilityLocalisation
This is a conceptual dependency diagram, not a final deployment topology. Actual service boundaries, communication protocols and infrastructure choices belong to Stage 5.
54. Conflict and overlap register
Conflict ID	Potential conflict	Required resolution
P18-CONF-001	Shared Platform owns notification delivery while Chat owns message notifications	Separate transport ownership from domain meaning
P18-CONF-002	Shared Platform account identity conflicts with Discover profile identity	Maintain separate identity and presentation records
P18-CONF-003	Settings duplicated across pillar screens	Central settings registry with contextual entry points
P18-CONF-004	Account deletion conflicts with retained Trust evidence	Apply approved legal and safety retention rules
P18-CONF-005	Subscription entitlement differs from payment status	Reconcile provider and internal states
P18-CONF-006	Payment succeeds but subscription activation fails	Reconciliation workflow
P18-CONF-007	User disables notifications but a critical security notice is required	Apply documented essential-notification policy
P18-CONF-008	Search results contain blocked or private content	Enforce domain-level eligibility
P18-CONF-009	Cached profile remains visible after privacy change	Invalidate and revalidate cache
P18-CONF-010	Media is deleted but thumbnail remains available	Propagate deletion to derivatives
P18-CONF-011	Localisation changes the meaning of a safety message	Specialist language review
P18-CONF-012	Accessibility component differs between pillars	Enforce shared component standards
P18-CONF-013	Offline queued message is no longer permitted when connectivity returns	Revalidate restrictions before sending
P18-CONF-014	Support staff access private user content unnecessarily	Least-privilege access
P18-CONF-015	Moderation tools duplicate Trust policy authority	Shared Platform provides tools; Trust owns policy
P18-CONF-016	Analytics collects private message content	Exclude content by default
P18-CONF-017	Background retry duplicates a payment	Idempotency and reconciliation
P18-CONF-018	Experiment changes safety behaviour	Prohibit experiments that weaken required safeguards
P18-CONF-019	Multiple services update the same user preference	Single authoritative setting contract
P18-CONF-020	Deletion request conflicts with active subscription	Separate account deletion from financial reconciliation
P18-CONF-021	Search indexing and user deletion operate asynchronously	Track and verify downstream completion
P18-CONF-022	Notification content reveals private information on a lock screen	Sensitive-content suppression
P18-CONF-023	Device revocation does not invalidate cached sessions	Enforce session and token revocation
P18-CONF-024	Platform administrator can access moderation evidence	Segregate administrative and Trust permissions
P18-CONF-025	External provider outage causes inaccurate Pik state	Explicit pending states and reconciliation
P18-CONF-026	Settings UI says disabled but backend still processes data	Verify effective enforcement, not just presentation
P18-CONF-027	Account restriction is applied to only one service	Cross-pillar restriction propagation
P18-CONF-028	Backup restoration reintroduces deleted data	Apply deletion and retention reconciliation after restoration
P18-CONF-029	A shared component update breaks multiple pillars	Versioning, regression tests and controlled rollout
P18-CONF-030	A feature flag bypasses age or consent restrictions	Enforce mandatory rules independently of feature flags
55. Conceptual data entity catalogue
The following entities define the proposed shared data domains. They are not a physical database schema.
55.1 Onboarding and account entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-001	OnboardingSession	Onboarding progress
PIK-DAT-SHP-002	OnboardingStep	Step definition
PIK-DAT-SHP-003	OnboardingResponse	User response
PIK-DAT-SHP-004	OnboardingPreference	Initial preferences
PIK-DAT-SHP-005	Account	Core account record
PIK-DAT-SHP-006	AccountIdentifier	Login identifier
PIK-DAT-SHP-007	AccountStatus	Account state
PIK-DAT-SHP-008	AccountLifecycleRequest	Deactivation or deletion request
PIK-DAT-SHP-009	Device	Registered device reference
PIK-DAT-SHP-010	Session	Active or historical session
PIK-DAT-SHP-011	AuthenticationChallenge	Authentication challenge
PIK-DAT-SHP-012	RecoveryRequest	Recovery request
PIK-DAT-SHP-013	LoginEvent	Login event
PIK-DAT-SHP-014	IdentityProviderLink	External identity association
PIK-DAT-SHP-015	AccountSecurityPreference	Security settings
55.2 Notification and settings entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-016	Notification	Notification record
PIK-DAT-SHP-017	NotificationTemplate	Message template
PIK-DAT-SHP-018	NotificationDelivery	Delivery attempt
PIK-DAT-SHP-019	NotificationPreference	Category preference
PIK-DAT-SHP-020	NotificationChannel	Delivery channel
PIK-DAT-SHP-021	NotificationReadState	Read or unread state
PIK-DAT-SHP-022	NotificationSchedule	Scheduled notification
PIK-DAT-SHP-023	UserSetting	Setting record
PIK-DAT-SHP-024	SettingDefinition	Setting schema
PIK-DAT-SHP-025	SettingChange	Setting history
PIK-DAT-SHP-026	UserPreference	General preference
PIK-DAT-SHP-027	QuietHoursPreference	Quiet-hour settings
55.3 Accessibility and localisation entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-028	AccessibilityPreference	User accessibility settings
PIK-DAT-SHP-029	AccessibilityComponentRule	Component requirement
PIK-DAT-SHP-030	LocalePreference	User locale
PIK-DAT-SHP-031	LanguagePreference	Preferred language
PIK-DAT-SHP-032	TranslationResource	Localised string reference
PIK-DAT-SHP-033	TranslationVersion	Translation version
PIK-DAT-SHP-034	RegionalConfiguration	Regional feature settings
PIK-DAT-SHP-035	TimeZonePreference	Preferred time zone
55.4 Subscription and payment entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-036	SubscriptionPlan	Plan definition
PIK-DAT-SHP-037	Subscription	User subscription
PIK-DAT-SHP-038	SubscriptionEntitlement	Feature access entitlement
PIK-DAT-SHP-039	SubscriptionEvent	Subscription state event
PIK-DAT-SHP-040	SubscriptionCancellation	Cancellation request
PIK-DAT-SHP-041	PaymentOrder	Payment order
PIK-DAT-SHP-042	PaymentTransaction	Transaction reference
PIK-DAT-SHP-043	PaymentProvider	Provider reference
PIK-DAT-SHP-044	PaymentEvent	Provider event
PIK-DAT-SHP-045	RefundRequest	Refund request
PIK-DAT-SHP-046	BillingRecord	Billing history
PIK-DAT-SHP-047	ReceiptReference	Receipt reference
PIK-DAT-SHP-048	PaymentReconciliation	Reconciliation result
55.5 Support and administration entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-049	SupportTicket	Support case
PIK-DAT-SHP-050	SupportMessage	Support communication
PIK-DAT-SHP-051	SupportAttachmentReference	Attachment reference
PIK-DAT-SHP-052	SupportAssignment	Assigned agent
PIK-DAT-SHP-053	SupportResolution	Resolution record
PIK-DAT-SHP-054	StaffAccount	Internal staff identity
PIK-DAT-SHP-055	StaffRole	Role definition
PIK-DAT-SHP-056	StaffPermission	Permission definition
PIK-DAT-SHP-057	AdministrativeAction	Administrative operation
PIK-DAT-SHP-058	AdministrativeApproval	Approval record
PIK-DAT-SHP-059	StaffAccessAudit	Staff access history
55.6 Analytics and observability entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-060	AnalyticsEvent	Approved product event
PIK-DAT-SHP-061	EventSchema	Event definition
PIK-DAT-SHP-062	MetricDefinition	Metric catalogue
PIK-DAT-SHP-063	MetricResult	Aggregate measurement
PIK-DAT-SHP-064	Experiment	Experiment definition
PIK-DAT-SHP-065	ExperimentAssignment	Experiment assignment
PIK-DAT-SHP-066	ExperimentExposure	Exposure record
PIK-DAT-SHP-067	ExperimentResult	Outcome record
PIK-DAT-SHP-068	ServiceMetric	Service measurement
PIK-DAT-SHP-069	ApplicationLogReference	Log reference
PIK-DAT-SHP-070	TraceReference	Trace identifier
PIK-DAT-SHP-071	AlertDefinition	Alert rule
PIK-DAT-SHP-072	IncidentReference	Incident reference
55.7 Media and search entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-073	MediaAsset	Media record
PIK-DAT-SHP-074	MediaVariant	Processed derivative
PIK-DAT-SHP-075	MediaMetadata	Technical metadata
PIK-DAT-SHP-076	MediaPermission	Access policy
PIK-DAT-SHP-077	MediaProcessingJob	Processing task
PIK-DAT-SHP-078	MediaDeletionRequest	Deletion request
PIK-DAT-SHP-079	SearchIndex	Index definition
PIK-DAT-SHP-080	SearchDocumentReference	Indexed record reference
PIK-DAT-SHP-081	SearchQuery	Search request reference
PIK-DAT-SHP-082	SearchPreference	Search preferences
PIK-DAT-SHP-083	SearchHistory	User search history
PIK-DAT-SHP-084	SearchFeedback	Search feedback
55.8 Shared infrastructure entities
Entity ID	Entity	Purpose
PIK-DAT-SHP-085	DataContract	Service data contract
PIK-DAT-SHP-086	DataClassification	Classification rule
PIK-DAT-SHP-087	RetentionPolicy	Retention definition
PIK-DAT-SHP-088	DeletionJob	Deletion task
PIK-DAT-SHP-089	DataExportRequest	Export request
PIK-DAT-SHP-090	IntegrationProvider	External integration
PIK-DAT-SHP-091	IntegrationCredentialReference	Secure credential reference
PIK-DAT-SHP-092	WebhookEvent	External event
PIK-DAT-SHP-093	FeatureFlag	Feature configuration
PIK-DAT-SHP-094	ConfigurationVersion	Configuration history
PIK-DAT-SHP-095	BackgroundJob	Asynchronous job
PIK-DAT-SHP-096	JobAttempt	Execution attempt
PIK-DAT-SHP-097	CacheEntryReference	Cache reference
PIK-DAT-SHP-098	SynchronisationRecord	Synchronisation state
PIK-DAT-SHP-099	BackupRecord	Backup reference
PIK-DAT-SHP-100	RecoveryOperation	Recovery record
PIK-DAT-SHP-101	ServiceDependency	Dependency reference
PIK-DAT-SHP-102	ServiceHealthRecord	Health status
PIK-DAT-SHP-103	APIClient	API client reference
PIK-DAT-SHP-104	APIRequestReference	Request metadata
PIK-DAT-SHP-105	ErrorRecord	Standardised error reference
55.9 Data-governance rules
The entity catalogue must eventually be mapped to:
- Data owner.
- Data controller or processor role, where applicable.
- Data classification.
- Purpose.
- Source.
- Access permissions.
- Retention period.
- Deletion rule.
- Export rule.
- Encryption requirement.
- Audit requirement.
- Cross-border transfer status.
- Downstream dependencies.
The catalogue does not authorise collecting all listed information. Each entity must have an approved purpose and necessity assessment.
56. System-function catalogue
56.1 Onboarding and authentication
Function ID	System function
PIK-SHP-SYS-001	Initialise Onboarding
PIK-SHP-SYS-002	Validate Onboarding Step
PIK-SHP-SYS-003	Save Onboarding Progress
PIK-SHP-SYS-004	Resume Onboarding
PIK-SHP-SYS-005	Validate Registration
PIK-SHP-SYS-006	Create Account
PIK-SHP-SYS-007	Authenticate User
PIK-SHP-SYS-008	Issue Session
PIK-SHP-SYS-009	Refresh Session
PIK-SHP-SYS-010	Revoke Session
PIK-SHP-SYS-011	Verify Login Challenge
PIK-SHP-SYS-012	Process Account Recovery
PIK-SHP-SYS-013	Update Credentials
PIK-SHP-SYS-014	Evaluate Account Eligibility
PIK-SHP-SYS-015	Evaluate Account State
56.2 Notifications and settings
Function ID	System function
PIK-SHP-SYS-016	Receive Notification Event
PIK-SHP-SYS-017	Validate Notification Recipient
PIK-SHP-SYS-018	Evaluate Notification Eligibility
PIK-SHP-SYS-019	Resolve Notification Preferences
PIK-SHP-SYS-020	Generate Notification
PIK-SHP-SYS-021	Deliver Notification
PIK-SHP-SYS-022	Record Delivery Outcome
PIK-SHP-SYS-023	Update Notification State
PIK-SHP-SYS-024	Apply Quiet Hours
PIK-SHP-SYS-025	Save User Setting
PIK-SHP-SYS-026	Validate Setting Change
PIK-SHP-SYS-027	Propagate Setting Change
PIK-SHP-SYS-028	Synchronise User Preferences
PIK-SHP-SYS-029	Resolve Accessibility Preferences
PIK-SHP-SYS-030	Resolve Locale Configuration
56.3 Subscription and payment
Function ID	System function
PIK-SHP-SYS-031	Retrieve Subscription Plans
PIK-SHP-SYS-032	Initiate Subscription Purchase
PIK-SHP-SYS-033	Validate Payment Event
PIK-SHP-SYS-034	Record Payment Result
PIK-SHP-SYS-035	Activate Entitlement
PIK-SHP-SYS-036	Reconcile Subscription
PIK-SHP-SYS-037	Process Subscription Cancellation
PIK-SHP-SYS-038	Process Refund Request
PIK-SHP-SYS-039	Generate Billing Reference
PIK-SHP-SYS-040	Validate Entitlement Access
56.4 Support and administration
Function ID	System function
PIK-SHP-SYS-041	Create Support Ticket
PIK-SHP-SYS-042	Assign Support Ticket
PIK-SHP-SYS-043	Update Ticket Status
PIK-SHP-SYS-044	Send Support Response
PIK-SHP-SYS-045	Resolve Support Ticket
PIK-SHP-SYS-046	Authenticate Staff
PIK-SHP-SYS-047	Evaluate Staff Permissions
PIK-SHP-SYS-048	Record Administrative Action
PIK-SHP-SYS-049	Validate Administrative Approval
PIK-SHP-SYS-050	Revoke Staff Access
56.5 Analytics, media and search
Function ID	System function
PIK-SHP-SYS-051	Receive Analytics Event
PIK-SHP-SYS-052	Validate Event Schema
PIK-SHP-SYS-053	Process Aggregate Metric
PIK-SHP-SYS-054	Validate Experiment Exposure
PIK-SHP-SYS-055	Generate Operational Metric
PIK-SHP-SYS-056	Validate Media Upload
PIK-SHP-SYS-057	Process Media
PIK-SHP-SYS-058	Store Media Asset
PIK-SHP-SYS-059	Validate Media Access
PIK-SHP-SYS-060	Delete Media Derivative
PIK-SHP-SYS-061	Create Search Query
PIK-SHP-SYS-062	Evaluate Search Access
PIK-SHP-SYS-063	Retrieve Search Results
PIK-SHP-SYS-064	Rank Search Results
PIK-SHP-SYS-065	Update Search Index
PIK-SHP-SYS-066	Remove Ineligible Search Record
56.6 Shared infrastructure
Function ID	System function
PIK-SHP-SYS-067	Validate Data Contract
PIK-SHP-SYS-068	Enforce Data Classification
PIK-SHP-SYS-069	Evaluate Retention Policy
PIK-SHP-SYS-070	Process Data Export
PIK-SHP-SYS-071	Process Data Deletion
PIK-SHP-SYS-072	Invalidate Cache
PIK-SHP-SYS-073	Synchronise State
PIK-SHP-SYS-074	Resolve State Conflict
PIK-SHP-SYS-075	Schedule Background Job
PIK-SHP-SYS-076	Retry Background Job
PIK-SHP-SYS-077	Record Job Outcome
PIK-SHP-SYS-078	Validate External Webhook
PIK-SHP-SYS-079	Apply Feature Configuration
PIK-SHP-SYS-080	Evaluate Feature Flag
PIK-SHP-SYS-081	Record Service Health
PIK-SHP-SYS-082	Generate Operational Alert
PIK-SHP-SYS-083	Correlate Service Trace
PIK-SHP-SYS-084	Restore Approved Backup
PIK-SHP-SYS-085	Verify Recovery
PIK-SHP-SYS-086	Standardise Service Error
PIK-SHP-SYS-087	Enforce API Rate Limit
PIK-SHP-SYS-088	Validate API Request
PIK-SHP-SYS-089	Revoke Integration Access
PIK-SHP-SYS-090	Propagate Account Restriction
57. Shared Platform event catalogue
Events should be owned by the service that produces them and consumed only by authorised services.
57.1 Account and authentication events
- PIK-SHP-EVT-001 — OnboardingStarted
- PIK-SHP-EVT-002 — OnboardingStepCompleted
- PIK-SHP-EVT-003 — OnboardingCompleted
- PIK-SHP-EVT-004 — AccountCreated
- PIK-SHP-EVT-005 — AccountActivated
- PIK-SHP-EVT-006 — AccountRestricted
- PIK-SHP-EVT-007 — AccountDeactivated
- PIK-SHP-EVT-008 — AccountDeletionRequested
- PIK-SHP-EVT-009 — AccountDeleted
- PIK-SHP-EVT-010 — LoginSucceeded
- PIK-SHP-EVT-011 — LoginFailed
- PIK-SHP-EVT-012 — SessionCreated
- PIK-SHP-EVT-013 — SessionRevoked
- PIK-SHP-EVT-014 — CredentialUpdated
- PIK-SHP-EVT-015 — RecoveryCompleted
57.2 Notification and settings events
- PIK-SHP-EVT-016 — NotificationRequested
- PIK-SHP-EVT-017 — NotificationCreated
- PIK-SHP-EVT-018 — NotificationDelivered
- PIK-SHP-EVT-019 — NotificationDeliveryFailed
- PIK-SHP-EVT-020 — NotificationRead
- PIK-SHP-EVT-021 — NotificationDismissed
- PIK-SHP-EVT-022 — NotificationPreferenceUpdated
- PIK-SHP-EVT-023 — UserSettingUpdated
- PIK-SHP-EVT-024 — PrivacyPreferenceUpdated
- PIK-SHP-EVT-025 — AccessibilityPreferenceUpdated
- PIK-SHP-EVT-026 — LanguagePreferenceUpdated
57.3 Subscription and payment events
- PIK-SHP-EVT-027 — SubscriptionPurchaseInitiated
- PIK-SHP-EVT-028 — PaymentPending
- PIK-SHP-EVT-029 — PaymentConfirmed
- PIK-SHP-EVT-030 — PaymentFailed
- PIK-SHP-EVT-031 — EntitlementActivated
- PIK-SHP-EVT-032 — SubscriptionRenewed
- PIK-SHP-EVT-033 — SubscriptionCancelled
- PIK-SHP-EVT-034 — SubscriptionExpired
- PIK-SHP-EVT-035 — RefundRequested
- PIK-SHP-EVT-036 — RefundCompleted
- PIK-SHP-EVT-037 — PaymentReconciliationRequired
57.4 Support and administration events
- PIK-SHP-EVT-038 — SupportTicketCreated
- PIK-SHP-EVT-039 — SupportTicketAssigned
- PIK-SHP-EVT-040 — SupportTicketEscalated
- PIK-SHP-EVT-041 — SupportTicketResolved
- PIK-SHP-EVT-042 — StaffLoginSucceeded
- PIK-SHP-EVT-043 — AdministrativeActionRecorded
- PIK-SHP-EVT-044 — StaffPermissionChanged
- PIK-SHP-EVT-045 — StaffAccessRevoked
57.5 Media and search events
- PIK-SHP-EVT-046 — MediaUploadStarted
- PIK-SHP-EVT-047 — MediaUploadCompleted
- PIK-SHP-EVT-048 — MediaUploadFailed
- PIK-SHP-EVT-049 — MediaProcessingCompleted
- PIK-SHP-EVT-050 — MediaDeleted
- PIK-SHP-EVT-051 — SearchRequested
- PIK-SHP-EVT-052 — SearchCompleted
- PIK-SHP-EVT-053 — SearchIndexUpdated
- PIK-SHP-EVT-054 — SearchRecordRemoved
57.6 Data and infrastructure events
- PIK-SHP-EVT-055 — DataExportRequested
- PIK-SHP-EVT-056 — DataExportCompleted
- PIK-SHP-EVT-057 — DataDeletionStarted
- PIK-SHP-EVT-058 — DataDeletionCompleted
- PIK-SHP-EVT-059 — CacheInvalidated
- PIK-SHP-EVT-060 — SynchronisationStarted
- PIK-SHP-EVT-061 — SynchronisationCompleted
- PIK-SHP-EVT-062 — SynchronisationConflictDetected
- PIK-SHP-EVT-063 — BackgroundJobStarted
- PIK-SHP-EVT-064 — BackgroundJobCompleted
- PIK-SHP-EVT-065 — BackgroundJobFailed
- PIK-SHP-EVT-066 — ConfigurationChanged
- PIK-SHP-EVT-067 — FeatureFlagChanged
- PIK-SHP-EVT-068 — ServiceDegraded
- PIK-SHP-EVT-069 — ServiceRestored
- PIK-SHP-EVT-070 — SecurityIncidentDetected
- PIK-SHP-EVT-071 — BackupCompleted
- PIK-SHP-EVT-072 — RecoveryCompleted
58. Failure propagation analysis
A shared service failure can affect multiple pillars. The platform must identify these relationships before deployment.
Failure	Affected pillars	Required behaviour
Authentication outage	All	Clear service-unavailable state; protect sessions
Identity service failure	Discover, Connect, Chat, Social	Avoid inconsistent identity actions
Notification outage	All	Preserve eligible in-app records and retry
Media storage outage	Discover, Chat, Social, Explore	Preserve metadata and upload state
Search outage	Discover, Chat, Social, Explore	Provide controlled fallback
Settings service outage	All	Preserve last valid state; avoid false confirmation
Localisation failure	All	Use approved fallback language
Analytics outage	All	Do not block core product interactions
Subscription provider outage	Paid features	Do not falsely grant or revoke entitlement
Payment outage	Subscription	Preserve pending state and reconcile
Support outage	All	Communicate alternate support route
Moderation tooling outage	Trust and Social	Escalate operational incident; preserve reports
Data platform outage	All	Apply safe degraded operation
AI provider outage	Pik AI and dependent surfaces	Disable optional AI functionality safely
Pulse ranking outage	Discover, Social, Explore	Use approved fallback
Security service outage	All	Fail safely for critical security checks
Synchronisation outage	All	Show stale/pending state
Background job outage	All	Monitor queues and prevent silent data loss
Important distinction: Optional features should generally fail independently. A Pik AI outage should not prevent a user from opening Chat, and an analytics outage should not prevent a user from sending a message.
Part E — Quality, acceptance and governance
59. Non-functional requirements
59.1 Performance and responsiveness
Requirement ID	Requirement	Expected behaviour
PIK-SHP-NFR-001	Application responsiveness	Common navigation remains responsive
PIK-SHP-NFR-002	Service response consistency	Service latency is measured
PIK-SHP-NFR-003	Media performance	Media is appropriately optimised
PIK-SHP-NFR-004	Search performance	Search results return within approved targets
PIK-SHP-NFR-005	Notification latency	Delivery latency is monitored
PIK-SHP-NFR-006	Background processing	Long-running tasks do not unnecessarily block users
PIK-SHP-NFR-007	Client resource use	Battery, memory and CPU usage are controlled
PIK-SHP-NFR-008	Startup performance	Initial application loading is measured
59.2 Availability and resilience
Requirement ID	Requirement	Expected behaviour
PIK-SHP-NFR-009	Service availability	Critical services have defined availability targets
PIK-SHP-NFR-010	Graceful degradation	Optional services can fail independently
PIK-SHP-NFR-011	Retry reliability	Retried operations do not create duplicates
PIK-SHP-NFR-012	Failure isolation	A failure does not unnecessarily spread
PIK-SHP-NFR-013	Recovery	Failed operations can be recovered where appropriate
PIK-SHP-NFR-014	Backup reliability	Backups are validated
PIK-SHP-NFR-015	Disaster recovery	Recovery procedures are tested
PIK-SHP-NFR-016	Queue durability	Important queued events are not silently lost
59.3 Security and privacy
Requirement ID	Requirement	Expected behaviour
PIK-SHP-NFR-017	Authentication security	Secure authentication and session handling
PIK-SHP-NFR-018	Authorisation	Every sensitive operation validates access
PIK-SHP-NFR-019	Encryption	Appropriate encryption in transit and at rest
PIK-SHP-NFR-020	Least privilege	Services and employees receive minimum necessary access
PIK-SHP-NFR-021	Secret management	Credentials and secrets are protected
PIK-SHP-NFR-022	Auditability	Important actions are traceable
PIK-SHP-NFR-023	Data minimisation	Only necessary information is collected
PIK-SHP-NFR-024	Retention	Data lifecycle is controlled
PIK-SHP-NFR-025	Deletion	Eligible deletion propagates across systems
PIK-SHP-NFR-026	Privacy consistency	Cached and downstream data respect current permissions
59.4 Accessibility and localisation
Requirement ID	Requirement	Expected behaviour
PIK-SHP-NFR-027	Accessibility conformance	Components meet approved accessibility criteria
PIK-SHP-NFR-028	Screen-reader support	Important interactions are announced
PIK-SHP-NFR-029	Text scaling	Layout remains usable
PIK-SHP-NFR-030	Motion control	Reduced-motion settings are respected
PIK-SHP-NFR-031	Localisation	Supported languages are consistently applied
PIK-SHP-NFR-032	Regional formatting	Dates, times and numbers are correctly represented
PIK-SHP-NFR-033	Multilingual input	Text is preserved across supported scripts
PIK-SHP-NFR-034	Translation quality	Important safety and financial text receives review
59.5 Operational quality
Requirement ID	Requirement	Expected behaviour
PIK-SHP-NFR-035	Observability	Services provide appropriate telemetry
PIK-SHP-NFR-036	Error consistency	Standardised error handling
PIK-SHP-NFR-037	Maintainability	Shared components and services are documented
PIK-SHP-NFR-038	Versioning	APIs and data contracts are versioned
PIK-SHP-NFR-039	Testability	Services have testable contracts
PIK-SHP-NFR-040	Scalability	Capacity can grow with demand
PIK-SHP-NFR-041	Cost visibility	Infrastructure and provider costs are measurable
PIK-SHP-NFR-042	Change control	Sensitive configuration changes are controlled
No numerical latency, availability or recovery objectives are approved here. These must be defined using expected scale, risk and business requirements during architecture and operational planning.
60. Acceptance criteria
60.1 Onboarding
- A new user can complete the required registration process.
- Optional profile information can be skipped.
- Users can understand the purpose of requested permissions.
- The application preserves recoverable progress.
- Users can resume onboarding.
- Eligibility restrictions are enforced.
- Onboarding completion is recorded accurately.
- Users can access the product without completing every optional questionnaire.
60.2 Authentication
- Valid credentials produce an authenticated session.
- Invalid credentials produce an appropriate error.
- Authentication challenges expire according to policy.
- Sessions can be revoked.
- Password recovery does not expose account credentials.
- Security notifications are generated for defined events.
- Suspicious activity follows documented controls.
- Expired sessions are handled without unnecessary loss of user input.
60.3 Account Management
- Users can view relevant account information.
- Users can manage supported account identifiers.
- Users can view and revoke eligible sessions.
- Deactivation and deletion are distinct operations.
- Data export requests can be tracked.
- Deletion requests follow the approved lifecycle.
- Account-state changes propagate to relevant pillars.
- The platform does not falsely claim deletion is complete before the required process finishes.
60.4 Notifications
- Notifications are generated from valid domain events.
- Recipient eligibility is checked.
- User preferences are applied.
- Delivery outcomes are recorded.
- Duplicate notifications are controlled.
- Users can manage optional categories.
- Sensitive content is not disclosed unnecessarily.
- Notification states synchronise appropriately.
60.5 Settings
- Settings are discoverable.
- Each setting has a clear explanation.
- Changes are validated.
- Saved changes take effect as specified.
- Cross-device synchronisation works.
- Privacy and consent changes propagate.
- A setting cannot appear successfully disabled while its processing remains active contrary to the displayed state.
60.6 Accessibility and localisation
- Essential controls work with supported assistive technologies.
- Text scaling does not make core workflows unusable.
- Reduced-motion preferences are respected.
- Supported languages are consistently applied.
- Date and time formats follow the selected locale.
- Important safety text has appropriate language review.
- Multilingual input is preserved.
60.7 Subscriptions and payments
- Users can understand the available plan and pricing.
- Payment status is not confused with subscription entitlement.
- Entitlements activate only after the appropriate confirmation.
- Failed payments are represented accurately.
- Cancellation is accessible.
- Renewal information is clear.
- Duplicate payment processing is prevented.
- Payment reconciliation can identify inconsistent states.
60.8 Support and administration
- Users can submit a support request.
- Users can track its status.
- Support staff can only access authorised information.
- Staff permissions are enforced.
- Administrative actions are auditable.
- Sensitive operations require appropriate approval.
- Staff access can be revoked.
60.9 Moderation tools
- Cases can be created and assigned.
- Reviewers can access the applicable policy version.
- Evidence access is restricted.
- Decisions are traceable.
- Appeals can be handled through the appropriate process.
- Moderator actions are audited.
- Tooling does not bypass Trust's policy authority.
60.10 Analytics
- Events follow approved schemas.
- Metrics have documented definitions.
- Analytics access is restricted.
- Sensitive user content is excluded by default.
- Deletion and retention rules are applied.
- Dashboards distinguish aggregate measures from individual records.
- Metrics do not imply unsupported psychological or relationship conclusions.
60.11 Media and search
- Media uploads are validated.
- Authorised media can be retrieved.
- Restricted media cannot be retrieved by unauthorised users.
- Deletion propagates to eligible derivatives and indexes.
- Search results respect permissions.
- Search history follows user controls.
- Offline and interrupted operations have recoverable states.
60.12 Universal microfeatures
- Every interactive component has defined states.
- Loading, empty and error states are implemented.
- Retry behaviour is documented.
- Duplicate operations are controlled.
- Forms preserve valid input after recoverable errors.
- Destructive actions are appropriately confirmed.
- Offline states are distinguishable from successful operations.
- Accessibility behaviour is tested.
- Shared components behave consistently across pillars.
61. Priority classification
The following priority proposal is based on foundational dependency, user impact, safety, operational necessity and implementation complexity.

It is not an approved MVP.
Priority	Shared Platform capabilities
P0 — Foundational candidate	Authentication, account identity, account state, basic onboarding, essential settings, consent and privacy integration, blocking/reporting integration, basic notifications, accessibility foundations, error handling, media access control, service monitoring
P1 — High-value expansion	Full notification preferences, account recovery, session management, localisation, support centre, search infrastructure, media processing, data export and deletion workflows, operational dashboards
P2 — Advanced platform	Subscription management, payment integrations, experimentation, advanced analytics, cross-device synchronisation, sophisticated search, advanced administration and moderation operations
P3 — Research-dependent	Advanced offline capabilities, advanced experimentation, expanded provider integrations, additional localisation markets, sophisticated infrastructure automation
PX — Prohibited or out of scope	Unrestricted staff access, sale of private user data, hidden paid ranking, forced non-essential subscriptions, general-purpose financial services, bypassing consent or safety controls
61.1 Recommended implementation sequence
Foundation first
1. Identity and authentication.
2. Account lifecycle.
3. Security and permissions.
4. Consent and privacy infrastructure.
5. Settings and preferences.
6. Accessibility foundations.
7. Error and state-handling standards.
8. Notification infrastructure.
9. Media and search foundations.
10. Observability and data contracts.
Operational readiness next
11. Support operations.
12. Trust administration and moderation tools.
13. Data export and deletion.
14. Localisation expansion.
15. Synchronisation and background jobs.
Commercial and advanced capabilities later
16. Subscription management.
17. Payment integration.
18. Advanced analytics.
19. Experimentation.
20. Advanced offline and cross-device capabilities.
This sequence does not require every Shared Platform module to be completed before any pillar can be prototyped. It means dependencies must be identified and the necessary controls must exist before a dependent capability is released.
62. Decisions proposed for Prompt 18
Decision ID	Proposed decision	Status
P18-D01	Shared Platform owns common services rather than domain-specific feature logic	Pending
P18-D02	Every shared service must have an explicit service owner	Pending
P18-D03	Every shared component must have a versioned interaction contract	Pending
P18-D04	Account identity must remain separate from public profile identity	Pending
P18-D05	Authentication and real-world identity verification must remain distinct	Pending
P18-D06	Onboarding must support progressive completion	Pending
P18-D07	Optional profile information must not be mandatory for basic access	Pending
P18-D08	Account deletion must be a cross-pillar workflow	Pending
P18-D09	Notification delivery is shared; notification meaning belongs to domain pillars	Pending
P18-D10	Essential security notifications follow a separate documented policy	Pending
P18-D11	Settings must have a central registry and consistent ownership	Pending
P18-D12	Accessibility must be part of shared component acceptance criteria	Pending
P18-D13	Localisation must cover safety and policy content, not only interface labels	Pending
P18-D14	Language selection must not be treated as a proxy for culture or belief	Pending
P18-D15	Subscription entitlements must be distinct from payment status	Pending
P18-D16	Essential Trust and privacy controls must remain free	Pending
P18-D17	Payments should initially support approved Pik transactions only	Pending
P18-D18	Pik should not become a general-purpose financial-services platform	Pending
P18-D19	Support access must follow least privilege	Pending
P18-D20	Administrative actions must be auditable	Pending
P18-D21	Trust owns moderation policy; Shared Platform provides moderation tooling	Pending
P18-D22	Moderation evidence must have restricted access	Pending
P18-D23	Analytics must be purpose-limited and content-minimised	Pending
P18-D24	Product analytics must be separated from security telemetry and restricted Trust records	Pending
P18-D25	Media permissions must follow the source feature's audience and privacy rules	Pending
P18-D26	Media deletion must propagate to derivatives and eligible caches	Pending
P18-D27	Search must enforce domain-level access restrictions	Pending
P18-D28	Search indexing must respond to privacy and deletion changes	Pending
P18-D29	Shared data contracts must have defined ownership and versioning	Pending
P18-D30	Data deletion must include downstream services and caches	Pending
P18-D31	Background jobs must support idempotency and controlled retries	Pending
P18-D32	Critical privacy and safety restrictions must not depend solely on feature flags	Pending
P18-D33	Optional services must fail independently where feasible	Pending
P18-D34	Analytics outages must not block essential user actions	Pending
P18-D35	Offline actions must distinguish queued from completed	Pending
P18-D36	Payments must not be reported as successful without authoritative confirmation	Pending
P18-D37	Shared microfeatures must have reusable state definitions	Pending
P18-D38	Every component must meet accessibility acceptance requirements	Pending
P18-D39	Destructive actions must define reversibility and confirmation requirements	Pending
P18-D40	Synchronisation must define a source of truth for each entity	Pending
P18-D41	Account restrictions must propagate to relevant pillars	Pending
P18-D42	Backup and recovery must respect approved data-lifecycle rules	Pending
P18-D43	Administrative and Trust permissions must be segregated	Pending
P18-D44	Platform service-level objectives will be defined in Stage 5	Pending
P18-D45	Subscription and payment features require separate commercial and legal approval	Pending
63. Research gaps
Gap ID	Research question
P18-G01	What onboarding steps are essential for Pik's first release?
P18-G02	Which authentication methods are most appropriate for the Indian launch market?
P18-G03	What account-recovery methods provide an appropriate security/usability balance?
P18-G04	What age-assurance method is appropriate for adult dating eligibility?
P18-G05	Which account lifecycle records must be retained and for how long?
P18-G06	What notification categories should be configurable?
P18-G07	What constitutes an essential security notification?
P18-G08	What are appropriate quiet-hour defaults?
P18-G09	What settings should be available centrally versus contextually?
P18-G10	Which accessibility standard and conformance target should Pik adopt?
P18-G11	Which assistive technologies need explicit testing?
P18-G12	Which languages should be supported at initial launch?
P18-G13	What translation review process is needed for safety and policy content?
P18-G14	Which subscription features would users genuinely pay for?
P18-G15	What payment providers are suitable for the intended launch regions?
P18-G16	What payment and subscription obligations apply in each target market?
P18-G17	What refund and cancellation workflows are required?
P18-G18	What support response targets are realistic?
P18-G19	What moderation staffing is needed for launch scale?
P18-G20	Which administrative roles need separate permissions?
P18-G21	What data should be available to support agents?
P18-G22	Which product metrics are essential for initial analytics?
P18-G23	What event-level analytics can be collected without unnecessary personal data?
P18-G24	Which media formats, sizes and processing requirements should be supported?
P18-G25	Which media-storage and delivery providers meet Pik's needs?
P18-G26	What media-retention policy is appropriate?
P18-G27	Which search technologies and indexing approaches should be evaluated?
P18-G28	What search relevance measures are appropriate for people discovery?
P18-G29	How should multilingual search be evaluated?
P18-G30	What data contracts are needed between the ten pillars?
P18-G31	What should be the authoritative source for each shared entity?
P18-G32	What are the required service availability targets?
P18-G33	What latency targets are appropriate for key workflows?
P18-G34	What are the required recovery-time and recovery-point objectives?
P18-G35	What offline features are genuinely necessary for the first release?
P18-G36	How should cross-device conflicts be resolved?
P18-G37	What caching rules are required for private content?
P18-G38	What audit-log retention and access controls are necessary?
P18-G39	What external integrations are required at launch?
P18-G40	What operational cost model is appropriate for media, notifications, analytics and search?
P18-G41	What internal tools are essential before launch?
P18-G42	What should the minimum disaster-recovery plan include?
P18-G43	Which shared components should be designed before the first application screens?
P18-G44	How should platform-wide changes be regression-tested across all ten pillars?
P18-G45	Which legal and regulatory obligations apply to account, payment, media and analytics data?
64. Risk register
Risk ID	Risk	Impact	Mitigation
P18-R01	Shared Platform becomes a miscellaneous feature dump	Unclear ownership	Maintain module boundaries
P18-R02	Excessive centralisation	Single point of failure	Service isolation
P18-R03	Duplicated domain logic	Inconsistent behaviour	Explicit ownership
P18-R04	Authentication weakness	Account compromise	Security engineering and testing
P18-R05	Weak account recovery	Account takeover	Recovery safeguards
P18-R06	Incomplete deletion propagation	Privacy breach	End-to-end deletion workflow
P18-R07	Notification overload	Reduced user trust	Preference and frequency controls
P18-R08	Sensitive notification leakage	Privacy breach	Content suppression
P18-R09	Inaccessible components	User exclusion	Accessibility testing
P18-R10	Poor localisation	Miscommunication	Translation review
P18-R11	Subscription confusion	Consumer harm	Transparent entitlement and pricing
P18-R12	Duplicate payment processing	Financial loss	Idempotency and reconciliation
P18-R13	Payment-provider outage	Purchase disruption	Pending state and recovery
P18-R14	Excessive staff permissions	Privacy breach	Least privilege
P18-R15	Moderation-tool misuse	Unfair enforcement	Audit and independent review
P18-R16	Analytics overcollection	Privacy risk	Data minimisation
P18-R17	Media access-control failure	Private-content exposure	Permission enforcement
P18-R18	Media deletion incomplete	Persistent exposure	Derivative and cache deletion
P18-R19	Search reveals private content	Privacy breach	Domain-level access filtering
P18-R20	Stale search index	Incorrect results	Index refresh and invalidation
P18-R21	Offline actions replay after restrictions	Unauthorised interaction	Server-side revalidation
P18-R22	Synchronisation overwrites newer data	Data loss	Conflict resolution
P18-R23	Background jobs silently fail	Incomplete workflows	Monitoring and retries
P18-R24	Backup restoration reintroduces deleted data	Privacy risk	Lifecycle reconciliation
P18-R25	Feature flags bypass mandatory restrictions	Safety failure	Independent policy enforcement
P18-R26	Analytics outage disrupts user operations	Service degradation	Asynchronous decoupling
P18-R27	Shared component change breaks multiple pillars	Platform-wide regression	Versioning and testing
P18-R28	Poor observability delays incident response	Extended outage	Structured monitoring
P18-R29	External provider dependency becomes excessive	Operational risk	Provider abstraction and contingency planning
P18-R30	Platform costs grow faster than usage value	Financial sustainability risk	Cost monitoring and capacity planning
65. Specification-quality checklist for Shared Platform features
Before any Shared Platform feature can be marked specification-complete, its record must contain:
- [ ] Unique feature ID.
- [ ] Module and pillar ownership.
- [ ] Purpose and user problem.
- [ ] Functional requirements.
- [ ] User workflow.
- [ ] Component hierarchy.
- [ ] Microfeature breakdown.
- [ ] Interaction states.
- [ ] Inputs and outputs.
- [ ] Permissions and eligibility.
- [ ] Privacy classification.
- [ ] Data entities.
- [ ] API or service dependencies.
- [ ] Event dependencies.
- [ ] Accessibility requirements.
- [ ] Localisation requirements.
- [ ] Security requirements.
- [ ] Error and recovery behaviour.
- [ ] Offline behaviour, where relevant.
- [ ] Cross-device behaviour, where relevant.
- [ ] Non-functional requirements.
- [ ] Acceptance criteria.
- [ ] Test cases.
- [ ] Monitoring requirements.
- [ ] Ownership and change-control rules.
- [ ] Known limitations.
- [ ] Open decisions.
- [ ] Approval status.
66. Prompt 18 completeness audit
Required subject in planning document	Coverage
Onboarding	Covered
Authentication	Covered
Account management	Covered
Notifications	Covered
Settings	Covered
Accessibility	Covered
Localisation	Covered
Subscriptions	Covered
Payments	Covered
Support	Covered
Administration	Covered
Moderation tools	Covered
Analytics	Covered
Media storage	Covered
Search infrastructure	Covered
Shared platform services	Covered
Keyboard interactions	Covered
Gestures	Covered
Haptics	Covered
Loading states	Covered
Empty states	Covered
Error recovery	Covered
Confirmations	Covered
Undo	Covered
Retries	Covered
Offline behaviour	Covered
67. Final assessment
Prompt 18 complete
Report: Shared Platform and Universal Microfeatures

Shared Platform catalogue
- 30 proposed modules and supporting service domains.
- 16 major user-facing and operational domains.
- 105 conceptual shared data entities.
- 90 system functions.
- 72 proposed platform events.
- 35 cross-pillar dependencies.
- 30 cross-platform conflicts.
Universal microfeatures
- 25 microfeature categories.
- 40 reusable component definitions.
- Input, keyboard and gesture standards.
- Haptics and feedback.
- Loading, empty and error states.
- Retry and recovery.
- Confirmations and undo.
- Offline and synchronisation.
- Accessibility and localisation.
- Privacy and destructive-action controls.
Supporting documentation
- Workflows and state models.
- Cross-pillar ownership.
- Conceptual data catalogue.
- System-function catalogue.
- Event catalogue.
- Failure propagation analysis.
- Non-functional requirements.
- Acceptance criteria.
- Priority proposals.
- Decisions and research gaps.
- Risk register.
Decomposition: COMPLETED

Owner approval: PENDING

Security and privacy review: REQUIRED

Commercial and payment review: REQUIRED

Technical feasibility: REQUIRES STAGE 5

Architecture: NOT STARTED

Application development: NOT AUTHORISED
68. Final architectural conclusion
Shared Platform must behave as the common foundation of Pik, not as a competing product pillar.

Its most important responsibilities are:
1. Establish one consistent account and identity foundation.
2. Provide common interaction and accessibility standards.
3. Give users central control over their settings and data.
4. Deliver notifications consistently and safely.
5. Provide reliable media, search and data infrastructure.
6. Support controlled commercial operations.
7. Give authorised staff the tools to operate Pik without unrestricted access to private user information.
8. Ensure that failures, retries, deletion and synchronisation behave predictably.
9. Make all ten pillars feel like one coherent application.
10. Prevent shared infrastructure from becoming a source of duplicated logic or inconsistent policy.
The central principle is:

Build common capabilities once, define their contracts clearly, and allow each pillar to use them without surrendering its own product ownership.
Next — Prompt 19: Feature Interactions, Dependencies and Conflict Analysis
This report will examine the complete Pik feature ecosystem, including:
- Feature-to-feature interactions.
- Pillar-to-pillar dependencies.
- Upstream and downstream relationships.
- Shared data dependencies.
- Event dependencies.
- Conflicting business rules.
- Duplicated responsibilities.
- Permission conflicts.
- Failure propagation.
- Cross-pillar scenarios.
- Dependency graphs.
- Conflict register.
- Change-impact analysis.
Stage 2 progress: 8 of 10 prompts complete.

Application development remains unauthorised. No interim Markdown file or combined master file has been created.

Next
STAGE 2 — PRODUCT FEATURE DECOMPOSITION
