Prompt 13: Discover and Connect Complete Decomposition
Pik (Pik Prema Ishq Kadal) · Product feature specification · Version 0.1

Source prompt: The Pik Pre-Development Planning document, Prompt 13. This report follows its specified scope: user discovery, search, profiles, adaptive questionnaires, profile evolution, verification, compatibility, friendship discovery, dating discovery, casual connection discovery, international discovery, Connection Portal, relationship progression, Trust Intelligence and communication analytics.

Objective: Exhaustively decompose Discover and Connect into modules, subfeatures, microfeatures, interactions, states, permissions, data requirements, failure cases and dependencies.
1. Executive summary
Discover and Connect form the foundation of Pik's human-connection experience.

They are closely related, but they have different responsibilities:
- Discover helps a user represent themselves, express their preferences, find eligible people and explore possible connections.
- Connect manages the voluntary process through which people initiate, accept, develop, maintain, change or end a connection.
The distinction is important. Discover can recommend a person, but it cannot establish a mutual relationship. A profile view does not imply interest. A recommendation does not imply compatibility. A connection request does not create a connection until the required mutual acceptance occurs.

The two pillars must support multiple intentions:
1. Friendship.
2. Adult dating.
3. Casual social connections.
4. Shared-interest connections.
5. International friendships.
6. Community-related discovery.
7. Existing connections and relationship development.
The architecture must allow people to choose different intentions without forcing everyone through a romantic matching journey.
1.1 Pillar responsibilities
Responsibility	Discover	Connect
Create profile	Primary	Uses profile
Edit profile	Primary	Uses permitted information
Adaptive questionnaires	Primary	May use explicitly shared results
Profile completeness	Primary	Displays permitted information
Identity verification	Integrates Trust	Integrates Trust
Search people	Primary	Uses eligible candidates
Discovery filters	Primary	Uses connection intentions
Compatibility information	Presents approved information	Uses only permitted shared context
Connection requests	Entry point	Primary lifecycle owner
Mutual acceptance	Displays outcome	Primary owner
Connection Portal	May provide entry point	Primary owner
Relationship progression	No relationship assignment	Primary owner
Communication analytics	May provide relevant entry points	Primary owner, subject to governance
Block/report	Integrates Trust	Integrates Trust
1.2 Design principles
The decomposition follows these rules:
- User-entered information must remain distinguishable from inferred or calculated information.
- Every questionnaire must have a purpose and an explanation.
- Users must be able to skip optional questions.
- Profile completeness must not be represented as honesty.
- Verification must describe what was actually verified.
- Compatibility must not be represented as certainty.
- Friendship, dating and casual connection pathways must remain distinct.
- A connection must require the applicable mutual confirmation.
- No communication statistic may be presented as proof of affection, loyalty, attraction or relationship quality.
- Users must be able to change their preferences and intentions.
- Sensitive personal information must not be inferred without a lawful, justified and explicitly governed basis.
Part A — Discover
2. Discover pillar architecture
Discover is divided into the following proposed modules.
Module ID	Module	Responsibility
PIK-DIS-MOD-001	Discovery home	Main discovery entry point
PIK-DIS-MOD-002	Profile management	Create and maintain user profiles
PIK-DIS-MOD-003	Adaptive questionnaires	Collect structured user-provided information
PIK-DIS-MOD-004	Profile evolution	Manage profile completeness and changes
PIK-DIS-MOD-005	Verification presentation	Display verification information supplied by Trust
PIK-DIS-MOD-006	People search	Search eligible people
PIK-DIS-MOD-007	Discovery filters	Apply explicit user-selected criteria
PIK-DIS-MOD-008	Friendship discovery	Discover potential friends
PIK-DIS-MOD-009	Adult dating discovery	Discover eligible adult dating candidates
PIK-DIS-MOD-010	Casual connection discovery	Discover people for casual social connections
PIK-DIS-MOD-011	International discovery	Discover people across geographic boundaries
PIK-DIS-MOD-012	Compatibility presentation	Explain permitted similarities and preferences
PIK-DIS-MOD-013	Discovery feedback	Allow users to control and correct recommendations
The modules are logical product groupings. They do not establish separate backend services.
2.1 Discover main navigation
Proposed entry points:
- Discover home.
- People.
- Search.
- Filters.
- Intent selection.
- Interests.
- Recommended profiles.
- International discovery.
- Saved profiles, if approved.
- Profile setup and editing.
Navigation labels and screen structure remain subject to Prompt 31 and Prompt 33.
3. User profile management
Module PIK-DIS-MOD-002
Parent feature: PIK-DIS-PRO-001 — User Profile.

Purpose: Allow users to create, manage and present the personal information they choose to share.
3.1 Profile subfeatures
ID	Subfeature	Scope
PIK-DIS-PRO-001-SF-001	Profile creation	Create an initial profile
PIK-DIS-PRO-001-SF-002	Basic information	Manage basic profile details
PIK-DIS-PRO-001-SF-003	Profile biography	Create and edit profile descriptions
PIK-DIS-PRO-001-SF-004	Profile photographs	Add and manage profile images
PIK-DIS-PRO-001-SF-005	Profile media	Manage supported profile media
PIK-DIS-PRO-001-SF-006	Interests	Select and manage interests
PIK-DIS-PRO-001-SF-007	Personal preferences	Manage declared preferences
PIK-DIS-PRO-001-SF-008	Connection intentions	Declare discovery intentions
PIK-DIS-PRO-001-SF-009	Lifestyle information	Manage optional lifestyle details
PIK-DIS-PRO-001-SF-010	Profile visibility	Control information visibility
PIK-DIS-PRO-001-SF-011	Profile preview	Preview profile presentation
PIK-DIS-PRO-001-SF-012	Profile editing	Update existing information
PIK-DIS-PRO-001-SF-013	Profile deletion	Remove profile information subject to account and retention rules
3.2 Basic profile information
Potential fields:
Field group	Candidate fields	Classification
Identity	Display name	Core candidate
Age eligibility	Age or eligible age representation	Required for applicable restricted experiences
Location	Country, region, city	Optional and privacy-controlled
Language	Languages selected by user	Optional
Biography	User-written introduction	Optional
Interests	User-selected interests	Optional
Profession	Profession or occupation description	Optional
Education	User-selected educational information	Optional
Lifestyle	User-selected lifestyle descriptions	Optional
Media	Profile photographs and supported media	Optional
Intentions	Friendship, adult dating, casual social connection	User-selected
Preferences	Explicit discovery preferences	User-controlled
This is a proposed field catalogue, not a decision that every field must be collected.
3.3 Profile creation microfeatures
Microfeature ID	Behaviour
PIK-DIS-PRO-001-SF-001-MF-001	Open profile creation
PIK-DIS-PRO-001-SF-001-MF-002	Display required fields
PIK-DIS-PRO-001-SF-001-MF-003	Display optional fields
PIK-DIS-PRO-001-SF-001-MF-004	Collect permitted profile information
PIK-DIS-PRO-001-SF-001-MF-005	Validate required values
PIK-DIS-PRO-001-SF-001-MF-006	Display validation errors
PIK-DIS-PRO-001-SF-001-MF-007	Allow optional fields to be skipped
PIK-DIS-PRO-001-SF-001-MF-008	Save profile draft
PIK-DIS-PRO-001-SF-001-MF-009	Resume incomplete setup
PIK-DIS-PRO-001-SF-001-MF-010	Submit profile
PIK-DIS-PRO-001-SF-001-MF-011	Confirm profile creation
PIK-DIS-PRO-001-SF-001-MF-012	Display next onboarding step
3.4 Profile editing microfeatures
- Open profile editor.
- Retrieve current profile values.
- Display editable fields.
- Display read-only or restricted fields.
- Modify permitted values.
- Validate changed information.
- Preview changes.
- Save changes.
- Handle save failure.
- Restore the last successfully saved version.
- Update profile completeness.
- Apply visibility changes.
- Record permitted profile history.
- Display successful update confirmation.
3.5 Profile visibility controls
Users should be able to control visibility at the appropriate level.

Potential visibility categories:
- Visible to eligible Discover users.
- Visible to mutual connections.
- Visible to selected audiences.
- Hidden from discovery.
- Hidden from specific users, subject to blocking and restriction rules.
- Private to the account holder.
These are candidate audience settings. Their exact availability and semantics require UX, privacy and safety review.

Required rules:
1. Hiding a profile must not be confused with deleting the account.
2. Blocking must override ordinary discovery eligibility.
3. A private field must not be exposed through search snippets or recommendation cards.
4. A user must be able to preview the relevant profile view.
5. Changing visibility must update all applicable profile surfaces.
6. Cached or previously displayed information must be considered in the privacy design.
3.6 Profile failure cases
Scenario	Expected behaviour
Required field missing	Identify the missing field
Invalid field value	Explain the validation issue
Media upload fails	Retain recoverable user input where possible
Save request interrupted	Avoid falsely confirming success
Duplicate submission	Avoid unintended duplicate profile creation
Account restricted	Enforce restriction rules
User removes optional information	Remove it from applicable profile surfaces
Visibility update fails	Show the previous confirmed state
Profile becomes unavailable	Explain the unavailable state without exposing restricted details
3.7 Profile dependencies
- Shared Platform: account identity and persistence.
- Pik Trust: privacy and verification.
- Pik Pulse: eligible discovery attributes.
- Pik AI: optional biography assistance.
- Social: profile presentation in social contexts.
- Connect: permitted profile context for mutual connections.
4. Adaptive questionnaires
Module PIK-DIS-MOD-003
Parent feature: PIK-DIS-QST-001 — Adaptive User Questionnaires.

Purpose: Collect structured information about user-declared preferences, interests, intentions and other approved profile dimensions.

Questionnaires should help users express themselves. They must not be presented as psychological diagnoses or instruments that reveal hidden truths about other people.
4.1 Questionnaire categories
Category	Purpose	Example subject
Basic profile	Collect profile information	Personal introduction
Interests	Identify declared interests	Music, sport, films, food
Lifestyle preferences	Collect optional preferences	Daily routines, activities
Friendship intentions	Understand friendship preferences	Shared activities, social interests
Adult dating intentions	Understand declared dating preferences	Relationship intentions
Casual social intentions	Understand desired casual interactions	Meeting people for activities
Communication preferences	Understand user-selected communication preferences	Text, voice, calls
Activity preferences	Improve experience recommendations	Travel, restaurants, events
Cultural preferences	Understand voluntary participation preferences	Festivals and celebrations
Personal development	Support self-directed growth	Learning, hobbies, routines
4.2 Questionnaire hierarchy
ID	Subfeature	Description
PIK-DIS-QST-001-SF-001	Questionnaire catalogue	List available questionnaires
PIK-DIS-QST-001-SF-002	Questionnaire introduction	Explain purpose and data use
PIK-DIS-QST-001-SF-003	Question presentation	Display questions
PIK-DIS-QST-001-SF-004	Answer selection	Collect user responses
PIK-DIS-QST-001-SF-005	Adaptive branching	Select follow-up questions based on answers
PIK-DIS-QST-001-SF-006	Contextual follow-ups	Ask relevant clarification questions
PIK-DIS-QST-001-SF-007	Skip and defer	Let users postpone optional questions
PIK-DIS-QST-001-SF-008	Questionnaire progress	Show completion state
PIK-DIS-QST-001-SF-009	Answer review	Allow users to inspect responses
PIK-DIS-QST-001-SF-010	Answer editing	Change previously supplied answers
PIK-DIS-QST-001-SF-011	Questionnaire completion	Record completion
PIK-DIS-QST-001-SF-012	Questionnaire withdrawal	Withdraw optional participation or applicable consent
4.3 Question types
- Single selection.
- Multiple selection.
- Short text.
- Long text.
- Yes/no.
- Numeric range.
- Preference scale.
- Frequency selection.
- Ranking.
- Date or time preference.
- Location or distance preference.
- Conditional follow-up.
- Optional free-form explanation.
The exact question types should be limited to those that produce a clear product benefit.
4.4 Adaptive questionnaire logic
An adaptive questionnaire should use declared answers to determine relevant follow-up questions.

Example:

Initial question: What kind of connections are you interested in?

Possible answers:
- Friendship.
- Adult dating.
- Casual social connections.
- Shared-interest connections.
- Not sure yet.
If the user chooses friendship, the system may ask:
- Would you prefer meeting people through shared interests?
- Are you interested in local or international friendships?
- Which activities would you enjoy doing with friends?
If the user chooses adult dating, the system may ask age-eligible, optional questions related to declared dating preferences.

The branching should not assume that a user selecting friendship cannot also be interested in dating.
4.5 Adaptive questionnaire workflow
#chatgpt-mermaid-_r_9d2_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9d2_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d2_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d2_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d2_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9d2_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9d2_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9d2_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9d2_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9d2_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d2_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d2_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9d2_ p{margin:0;}#chatgpt-mermaid-_r_9d2_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9d2_ .label text,#chatgpt-mermaid-_r_9d2_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ .node rect,#chatgpt-mermaid-_r_9d2_ .node circle,#chatgpt-mermaid-_r_9d2_ .node ellipse,#chatgpt-mermaid-_r_9d2_ .node polygon,#chatgpt-mermaid-_r_9d2_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ .rough-node .label text,#chatgpt-mermaid-_r_9d2_ .node .label text,#chatgpt-mermaid-_r_9d2_ .image-shape .label,#chatgpt-mermaid-_r_9d2_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9d2_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ .rough-node .label,#chatgpt-mermaid-_r_9d2_ .node .label,#chatgpt-mermaid-_r_9d2_ .image-shape .label,#chatgpt-mermaid-_r_9d2_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9d2_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9d2_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d2_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d2_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9d2_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d2_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d2_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d2_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9d2_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9d2_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d2_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9d2_ .icon-shape,#chatgpt-mermaid-_r_9d2_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d2_ .icon-shape p,#chatgpt-mermaid-_r_9d2_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9d2_ .icon-shape .label rect,#chatgpt-mermaid-_r_9d2_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d2_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9d2_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9d2_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9d2_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9d2_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9d2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9d2_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9d2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9d2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d2_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9d2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d2_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d2_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d2_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9d2_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9d2_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ .node rect,#chatgpt-mermaid-_r_9d2_ .node circle,#chatgpt-mermaid-_r_9d2_ .node ellipse,#chatgpt-mermaid-_r_9d2_ .node polygon,#chatgpt-mermaid-_r_9d2_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d2_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9d2_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9d2_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9d2_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d2_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Select questionnaireExplain purpose and data useUser chooses to beginPresent questionCollect answerAnswer requires follow-up?Select relevant follow-upMore questions?Review answersSave?Edit or exitSave responsesUpdate permitted profileattributesYesNoYesNoNoYes
4.6 Adaptive questioning microfeatures
- Display questionnaire title.
- Explain why the information is requested.
- Display current question.
- Display answer options.
- Collect response.
- Validate response format.
- Determine whether a follow-up is applicable.
- Prevent irrelevant repeated questions.
- Track question completion.
- Allow backward navigation.
- Allow optional skipping.
- Preserve unfinished answers.
- Allow response editing.
- Save responses.
- Display completion.
- Update applicable profile information.
- Apply withdrawal and deletion rules.
4.7 Questionnaire governance
Rule	Requirement
Purpose	Every questionnaire must have a documented purpose
Necessity	Do not collect unnecessary information
Optionality	Optional questions must be skippable
Transparency	Explain why sensitive or personal information is requested
User control	Users can review and change responses
Data use	Define which features may use each answer
Retention	Define retention and deletion rules
Scientific integrity	Do not claim a questionnaire is scientifically validated without evidence
Cultural validity	Assess language and cross-cultural interpretation
Uncertainty	Do not treat one response as a complete representation of a person
4.8 Special restrictions
- No personality diagnosis.
- No mental-health diagnosis.
- No hidden sexual-interest inference.
- No political or religious inference from unrelated answers.
- No inference of honesty or loyalty.
- No claim that questionnaire completion guarantees compatibility.
- No automatic relationship categorisation based on questionnaire responses.
5. Profile evolution and profile levels
Module PIK-DIS-MOD-004
Parent feature: PIK-DIS-PRO-002 — Profile Evolution and Completeness.

Purpose: Help users progressively enrich and update their profiles without pressuring them to disclose unnecessary personal information.
5.1 Profile evolution subfeatures
ID	Subfeature	Description
PIK-DIS-PRO-002-SF-001	Profile completeness	Show which optional and required sections are completed
PIK-DIS-PRO-002-SF-002	Profile progress	Present progress information
PIK-DIS-PRO-002-SF-003	Profile levels	Display approved profile-completeness levels
PIK-DIS-PRO-002-SF-004	Profile suggestions	Suggest optional profile improvements
PIK-DIS-PRO-002-SF-005	Profile history	Display selected changes where useful
PIK-DIS-PRO-002-SF-006	Profile refresh	Encourage users to review outdated information
PIK-DIS-PRO-002-SF-007	Profile correction	Correct inaccurate information
5.2 Profile completeness dimensions
Potential dimensions:
- Basic information.
- Biography.
- Profile media.
- Interests.
- Declared intentions.
- Communication preferences.
- Optional lifestyle details.
- Activity preferences.
A completeness calculation must be transparent enough that users understand what contributes to it.
5.3 Profile-level model
A provisional model could use descriptive levels:
Level	Meaning	Example
Level 1	Basic profile	Required information completed
Level 2	Developed profile	Biography and selected interests supplied
Level 3	Detailed profile	Additional optional preferences supplied
Level 4	Rich profile	Multiple optional sections completed
Level 5	Maintained profile	Profile reviewed and relevant information updated
These names and thresholds are proposed for discussion, not final product decisions.
5.4 Critical distinction
Profile completeness is not verification.

A detailed profile does not prove:
- Honesty.
- Authenticity.
- Trustworthiness.
- Relationship suitability.
- Emotional maturity.
- Compatibility.
- Safety.
A user who chooses to share less information must not be labelled dishonest, low-quality or untrustworthy.
5.5 Profile evolution microfeatures
- Calculate permitted completeness attributes.
- Display profile completion.
- Explain missing optional sections.
- Suggest relevant profile improvements.
- Let users dismiss suggestions.
- Allow optional sections to remain empty.
- Update level when eligible information changes.
- Recalculate when information is removed.
- Preserve user privacy choices.
- Avoid exposing a detailed completeness breakdown to other users unless approved.
- Allow profile review reminders to be disabled.
5.6 Profile evolution dependencies
- Adaptive questionnaires.
- Profile management.
- Privacy controls.
- Verification display.
- Discover recommendation eligibility.
- Shared Platform notifications.
6. Verification presentation
Module PIK-DIS-MOD-005
Parent feature: PIK-DIS-VER-001 — Verification Presentation.

Primary verification owner: Pik Trust.

Purpose: Display accurate, limited and understandable verification information.

Discover must not invent verification results or independently determine what counts as verified.
6.1 Verification categories
Potential categories, subject to legal, technical and privacy approval:
- Account verification.
- Identity-document verification.
- Selfie or liveness verification.
- Profile photograph verification.
- Other specifically defined verification claims.
Not all categories need to exist in the first release.
6.2 Verification subfeatures
ID	Subfeature	Description
PIK-DIS-VER-001-SF-001	Verification status display	Show current status
PIK-DIS-VER-001-SF-002	Verification explanation	Explain what was verified
PIK-DIS-VER-001-SF-003	Verification badge	Display an approved indicator
PIK-DIS-VER-001-SF-004	Verification details	Show permitted information
PIK-DIS-VER-001-SF-005	Verification expiry or review	Display applicable validity information
PIK-DIS-VER-001-SF-006	Verification correction	Handle incorrect status display
6.3 Verification states
#chatgpt-mermaid-_r_9d4_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9d4_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d4_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d4_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d4_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9d4_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9d4_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9d4_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9d4_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9d4_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9d4_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d4_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d4_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9d4_ p{margin:0;}#chatgpt-mermaid-_r_9d4_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d4_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d4_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d4_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d4_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9d4_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9d4_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9d4_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9d4_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d4_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d4_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9d4_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9d4_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d4_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d4_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d4_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9d4_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d4_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d4_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9d4_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9d4_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d4_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d4_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d4_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d4_ .cluster-label,#chatgpt-mermaid-_r_9d4_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d4_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d4_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d4_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9d4_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d4_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9d4_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d4_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d4_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9d4_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9d4_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9d4_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9d4_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9d4_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9d4_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9d4_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d4_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9d4_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9d4_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9d4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9d4_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9d4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9d4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d4_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9d4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d4_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}NotStartedInitiatedSubmittedUnderReviewVerifiedUnsuccessfulMoreInformationRequiredExpiredRevokedUser begins verificationRequired informationsubmittedReview beginsClaim successfully verifiedClaim not verifiedFurther informationrequiredUser respondsEligible retryDefined validity expiresVerification withdrawn orinvalidated
Exact states depend on the verification provider and approved Trust policy.
6.4 Verification display microfeatures
- Retrieve verification status from Pik Trust.
- Identify the verification category.
- Display an approved badge.
- Explain the scope of the claim.
- Display a pending state where appropriate.
- Display unsuccessful or expired status according to policy.
- Avoid displaying confidential verification evidence.
- Update the display when status changes.
- Handle unavailable verification services.
- Prevent stale verification indicators from being shown as current.
6.5 Verification boundaries
A verification badge must not imply:
- That the person is always truthful.
- That all profile information is accurate.
- That the person has good intentions.
- That the person is emotionally safe.
- That the person is financially reliable.
- That the person is compatible with another user.
Dependency: Verification workflows, evidence retention, provider selection and fraud review belong in the Pik Trust and technical architecture specifications.
7. People search
Module PIK-DIS-MOD-006
Parent feature: PIK-DIS-SEA-001 — People Search.

Purpose: Allow users to find eligible profiles using explicit search criteria and approved discovery information.
7.1 Search subfeatures
ID	Subfeature	Description
PIK-DIS-SEA-001-SF-001	Search entry	Open people search
PIK-DIS-SEA-001-SF-002	Text search	Search permitted profile information
PIK-DIS-SEA-001-SF-003	Interest search	Find users by declared interests
PIK-DIS-SEA-001-SF-004	Location search	Find users using permitted location criteria
PIK-DIS-SEA-001-SF-005	Intent search	Filter by declared connection intentions
PIK-DIS-SEA-001-SF-006	Search suggestions	Suggest relevant search terms
PIK-DIS-SEA-001-SF-007	Recent searches	Show or clear recent searches
PIK-DIS-SEA-001-SF-008	Search results	Present eligible results
PIK-DIS-SEA-001-SF-009	Search refinement	Modify current search criteria
PIK-DIS-SEA-001-SF-010	Search empty states	Explain when no results are available
7.2 Search microfeatures
- Open search.
- Accept search query.
- Validate query length and format.
- Search permitted fields.
- Apply visibility restrictions.
- Exclude blocked accounts.
- Exclude ineligible users.
- Apply selected filters.
- Return eligible profiles.
- Display results.
- Sort results according to permitted rules.
- Paginate results.
- Load additional results.
- Clear query.
- Clear selected filters.
- Handle no results.
- Handle search-service failure.
- Handle changed eligibility between query and result display.
- Clear recent search history.
- Respect user search privacy.
7.3 Searchable information
Potential search attributes:
- Display name.
- Public biography.
- Declared interests.
- User-selected location.
- User-declared profession.
- User-declared languages.
- Public community interests.
- Declared connection intentions.
The final searchable-field catalogue must be reviewed for privacy and abuse risks.

Search must not expose:
- Private profile fields.
- Hidden contact details.
- Exact live location without explicit permission.
- Sensitive attributes inferred from unrelated data.
- Private conversation content.
7.4 Search state model
#chatgpt-mermaid-_r_9d5_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9d5_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d5_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d5_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d5_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9d5_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9d5_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9d5_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9d5_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9d5_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9d5_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d5_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d5_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9d5_ p{margin:0;}#chatgpt-mermaid-_r_9d5_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d5_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d5_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d5_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d5_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9d5_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9d5_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9d5_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9d5_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d5_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d5_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9d5_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9d5_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d5_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d5_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d5_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9d5_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d5_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d5_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9d5_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9d5_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d5_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d5_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d5_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d5_ .cluster-label,#chatgpt-mermaid-_r_9d5_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d5_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d5_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d5_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9d5_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d5_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9d5_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d5_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d5_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9d5_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9d5_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9d5_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9d5_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9d5_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9d5_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9d5_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d5_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9d5_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9d5_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9d5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9d5_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9d5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9d5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d5_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9d5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d5_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}IdleEnteringQuerySearchingResultsEmptyErrorRefiningLoadingMoreRetryChange filtersClear searchClear search
7.5 Search failure cases
Scenario	Expected behaviour
Empty query	Show the approved default search experience
No results	Explain and allow refinement
Invalid query	Display input guidance
Search unavailable	Display recoverable error
Network interrupted	Preserve eligible query and filters
Restricted account	Exclude according to policy
Blocked user	Exclude from relevant discovery surfaces
Profile becomes private	Remove or suppress restricted information
Repeated pagination request	Avoid duplicate result insertion
8. Discovery filters and matching rules
Module PIK-DIS-MOD-007
Parent feature: PIK-DIS-FIL-001 — Discovery Filters.

Purpose: Give users explicit control over the people and profiles they wish to explore.
8.1 Filter categories
Category	Candidate filters	Restrictions
Connection intention	Friendship, adult dating, casual social	Must be user-declared
Age range	Eligible age range	Dating age restrictions apply
Geographic range	Country, region, city, distance	Location permission and precision controls
Language	User-declared languages	Must not infer language from ethnicity
Interests	Selected interests	Based on declared information
Activities	Shared activities	Based on declared preferences
Communication	User-selected communication preferences	Optional
Profile attributes	Approved public fields	Must respect profile visibility
Verification	Defined verification category	Must explain verification scope
Availability	User-declared availability, if introduced	Not live presence inference
8.2 Filter subfeatures
- Open filter controls.
- Display available filters.
- Select filter values.
- Select minimum and maximum ranges.
- Combine filters.
- Remove individual filters.
- Reset all filters.
- Save a filter configuration, if approved.
- Display active filter summary.
- Validate filter combinations.
- Apply eligibility restrictions.
- Display result count where appropriate.
- Explain when filters produce no results.
8.3 Filter combination logic
The default model should distinguish:

Mandatory filters: The result must satisfy the selected condition.

Preference signals: The result may be ranked more highly when it satisfies the preference.

Example:

A user selects:
- Friendship.
- Telugu or English.
- Shared interest in gaming.
- A preferred geographic range.
The system should apply hard eligibility and selected mandatory constraints first. Shared-interest relevance may be used for ranking if the user has permitted it.
8.4 Proposed matching pipeline
#chatgpt-mermaid-_r_9d6_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9d6_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d6_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d6_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d6_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9d6_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9d6_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9d6_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9d6_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9d6_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d6_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d6_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9d6_ p{margin:0;}#chatgpt-mermaid-_r_9d6_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9d6_ .label text,#chatgpt-mermaid-_r_9d6_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ .node rect,#chatgpt-mermaid-_r_9d6_ .node circle,#chatgpt-mermaid-_r_9d6_ .node ellipse,#chatgpt-mermaid-_r_9d6_ .node polygon,#chatgpt-mermaid-_r_9d6_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ .rough-node .label text,#chatgpt-mermaid-_r_9d6_ .node .label text,#chatgpt-mermaid-_r_9d6_ .image-shape .label,#chatgpt-mermaid-_r_9d6_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9d6_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ .rough-node .label,#chatgpt-mermaid-_r_9d6_ .node .label,#chatgpt-mermaid-_r_9d6_ .image-shape .label,#chatgpt-mermaid-_r_9d6_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9d6_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9d6_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d6_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d6_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9d6_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d6_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d6_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d6_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9d6_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9d6_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d6_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9d6_ .icon-shape,#chatgpt-mermaid-_r_9d6_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d6_ .icon-shape p,#chatgpt-mermaid-_r_9d6_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9d6_ .icon-shape .label rect,#chatgpt-mermaid-_r_9d6_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d6_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9d6_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9d6_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9d6_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9d6_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9d6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9d6_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9d6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9d6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d6_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9d6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d6_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d6_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d6_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9d6_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9d6_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ .node rect,#chatgpt-mermaid-_r_9d6_ .node circle,#chatgpt-mermaid-_r_9d6_ .node ellipse,#chatgpt-mermaid-_r_9d6_ .node polygon,#chatgpt-mermaid-_r_9d6_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d6_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9d6_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9d6_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9d6_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d6_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Discovery requestIdentify selected intentRetrieve candidate profilesApply age and eligibility rulesApply visibility and privacyrulesApply block and restrictionexclusionsApply mandatory user filtersCalculate permitted relevanceApply ranking and diversityrulesPresent eligible profilesCollect optional feedback
8.5 Matching rules
The matching process should follow a clear precedence order:
1. Legal and age eligibility.
2. Account and profile availability.
3. User privacy and visibility settings.
4. Blocking and safety restrictions.
5. Explicit user-selected exclusions.
6. Declared connection-intent eligibility.
7. Mandatory filters.
8. Permitted relevance ranking.
9. Diversity and repetition controls.
10. Presentation.
Recommendations must never override an explicit exclusion or Trust restriction.
8.6 Matching exclusions
The following must not be used as hidden compatibility or eligibility criteria:
- Inferred religion.
- Inferred caste or ethnicity.
- Inferred political views.
- Inferred sexual interest.
- Inferred emotional state.
- Inferred wealth or financial standing.
- Inferred honesty.
- Inferred relationship quality.
- Private message content without appropriate, explicit permission and a defined purpose.
9. Friendship discovery
Module PIK-DIS-MOD-008
Parent feature: PIK-DIS-FRI-001 — Friendship Discovery.

Purpose: Help users find people with whom they may want to develop voluntary friendships.
9.1 Friendship discovery subfeatures
ID	Subfeature	Scope
PIK-DIS-FRI-001-SF-001	Friendship intent selection	Select friendship discovery
PIK-DIS-FRI-001-SF-002	Friendship preferences	Set preferred friendship characteristics
PIK-DIS-FRI-001-SF-003	Interest-based discovery	Discover shared interests
PIK-DIS-FRI-001-SF-004	Activity-based discovery	Discover people interested in similar activities
PIK-DIS-FRI-001-SF-005	Local friendship discovery	Explore eligible nearby or regional profiles
PIK-DIS-FRI-001-SF-006	International friendship discovery	Explore international profiles
PIK-DIS-FRI-001-SF-007	Friendship recommendations	Present relevant profiles
PIK-DIS-FRI-001-SF-008	Friendship request initiation	Initiate a voluntary request
9.2 Friendship preference dimensions
Possible declared preferences:
- Shared hobbies.
- Sports and fitness interests.
- Gaming.
- Music and entertainment.
- Food and restaurants.
- Travel and outdoor activities.
- Technology.
- Learning.
- Languages.
- Cultural activities.
- Preferred communication style.
- Local or international friendship.
These are optional preferences. They must not become rigid definitions of a person's identity.
9.3 Friendship discovery microfeatures
- Select friendship intent.
- Review friendship-specific preferences.
- Choose relevant interests.
- Select optional activity preferences.
- Select location preferences.
- View eligible friendship candidates.
- View shared declared interests.
- View permitted profile information.
- Hide a recommendation.
- Provide relevance feedback.
- Initiate a friendship request.
- Change friendship discovery preferences.
- Pause friendship discovery.
9.4 Friendship-specific boundaries
- A friendship request does not imply dating interest.
- Friendship must not be treated as an inferior or temporary stage of romance.
- A friendship must not be assigned an exclusivity status automatically.
- The platform must not encourage users to convert friendships into dating relationships without mutual intent.
- Friendship milestones must remain optional.
10. Adult dating discovery
Restricted to eligible adults
Module: PIK-DIS-MOD-009

Parent feature: PIK-DIS-DAT-001 — Adult Dating Discovery.

Purpose: Allow eligible adults to discover other eligible adults who have selected compatible dating intentions and permitted preferences.
10.1 Eligibility requirements
Dating discovery must require:
- Adult eligibility under the applicable product and legal rules.
- Appropriate age assurance.
- An active dating intention.
- A profile that meets applicable visibility rules.
- No relevant blocking or safety restriction.
- Compliance with region-specific requirements.
The exact age-assurance model and regional availability remain subject to specialist review.
10.2 Dating discovery subfeatures
ID	Subfeature	Scope
PIK-DIS-DAT-001-SF-001	Dating intent selection	Enable adult dating discovery
PIK-DIS-DAT-001-SF-002	Dating preferences	Record declared preferences
PIK-DIS-DAT-001-SF-003	Dating profile presentation	Display permitted dating profile
PIK-DIS-DAT-001-SF-004	Dating discovery filters	Apply eligible filters
PIK-DIS-DAT-001-SF-005	Dating recommendations	Present eligible candidates
PIK-DIS-DAT-001-SF-006	Compatibility presentation	Display permitted compatibility information
PIK-DIS-DAT-001-SF-007	Dating interest action	Express interest
PIK-DIS-DAT-001-SF-008	Mutual interest handling	Reflect mutual interest according to approved rules
PIK-DIS-DAT-001-SF-009	Dating discovery controls	Pause or modify dating discovery
10.3 Dating preference categories
Potential user-declared categories:
- Relationship intention.
- Preferred age range.
- Geographic preference.
- Shared interests.
- Preferred activities.
- Communication preferences.
- Lifestyle preferences.
- Dating pace or expectations, if research and UX justify collecting them.
Sensitive questions must be justified individually. A broad dating experience does not justify collecting every potentially relevant personal detail.
10.4 Dating discovery microfeatures
- Confirm adult eligibility.
- Select dating intention.
- Review dating profile settings.
- Enter optional preferences.
- Validate eligible preference ranges.
- Apply explicit filters.
- Retrieve eligible adult candidates.
- Exclude blocked or restricted accounts.
- Display verification information accurately.
- Display shared interests.
- Display permitted compatibility information.
- Allow user to express interest.
- Prevent duplicate active requests.
- Reflect mutual interest only when the required actions have occurred.
- Allow dating discovery to be paused.
- Allow intention changes.
- Handle loss of eligibility or regional availability.
10.5 Dating discovery workflow
#chatgpt-mermaid-_r_9d7_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9d7_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d7_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d7_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d7_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9d7_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9d7_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9d7_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9d7_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9d7_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d7_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d7_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9d7_ p{margin:0;}#chatgpt-mermaid-_r_9d7_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9d7_ .label text,#chatgpt-mermaid-_r_9d7_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ .node rect,#chatgpt-mermaid-_r_9d7_ .node circle,#chatgpt-mermaid-_r_9d7_ .node ellipse,#chatgpt-mermaid-_r_9d7_ .node polygon,#chatgpt-mermaid-_r_9d7_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ .rough-node .label text,#chatgpt-mermaid-_r_9d7_ .node .label text,#chatgpt-mermaid-_r_9d7_ .image-shape .label,#chatgpt-mermaid-_r_9d7_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9d7_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ .rough-node .label,#chatgpt-mermaid-_r_9d7_ .node .label,#chatgpt-mermaid-_r_9d7_ .image-shape .label,#chatgpt-mermaid-_r_9d7_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9d7_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9d7_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d7_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d7_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9d7_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d7_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d7_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d7_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9d7_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9d7_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d7_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9d7_ .icon-shape,#chatgpt-mermaid-_r_9d7_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d7_ .icon-shape p,#chatgpt-mermaid-_r_9d7_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9d7_ .icon-shape .label rect,#chatgpt-mermaid-_r_9d7_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d7_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9d7_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9d7_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9d7_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9d7_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9d7_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9d7_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9d7_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9d7_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d7_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9d7_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d7_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d7_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d7_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9d7_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9d7_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ .node rect,#chatgpt-mermaid-_r_9d7_ .node circle,#chatgpt-mermaid-_r_9d7_ .node ellipse,#chatgpt-mermaid-_r_9d7_ .node polygon,#chatgpt-mermaid-_r_9d7_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d7_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9d7_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9d7_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9d7_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d7_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Open dating discoveryAdult eligibility confirmed?Do not expose datingfunctionalitySelect dating intentionSet optional preferencesRetrieve eligible candidatesApply safety and privacy rulesPresent profilesUser expresses interest?Continue discoveryRecord interest or requestOther user reciprocates?Remain non-mutualApply approved mutualconnection processNoYesNoYesNoYes
10.6 Dating-specific safeguards
- Dating must remain adult-only.
- No dating access for minors.
- No inferred sexual interest.
- No guarantee of romantic compatibility.
- No automatic relationship assignment.
- No pressure to disclose intimate information.
- No deceptive or hidden paid ranking.
- No automatic conversion from friendship to dating.
- Users must be able to withdraw interest or change intentions within defined rules.
- Blocking and reporting must remain free.
11. Casual connection discovery
Module PIK-DIS-MOD-010
Parent feature: PIK-DIS-CAS-001 — Casual Social Connection Discovery.

Purpose: Enable people to discover others for voluntary, low-pressure social interaction and shared activities without requiring a friendship or dating commitment.
11.1 Important terminology
For Pik, "casual connection" should be explicitly defined as a social-intent category.

It must not automatically mean:
- Sexual interest.
- Hookups.
- Romantic interest.
- A lack of respect or boundaries.
- Permission for unsolicited intimate communication.
If the product later considers sexual or other adult-oriented use cases, those require separate scope, safety, age and legal decisions. They must not be smuggled into this feature through ambiguous wording.
11.2 Subfeatures
ID	Subfeature	Scope
PIK-DIS-CAS-001-SF-001	Casual intent selection	Select casual social discovery
PIK-DIS-CAS-001-SF-002	Activity preferences	Select activities
PIK-DIS-CAS-001-SF-003	Social preference settings	Declare interaction preferences
PIK-DIS-CAS-001-SF-004	Casual recommendations	Present relevant profiles
PIK-DIS-CAS-001-SF-005	Casual connection request	Initiate interaction
PIK-DIS-CAS-001-SF-006	Intent management	Change or pause casual discovery
11.3 Microfeatures
- Select casual social intent.
- Choose activity preferences.
- Choose optional location preferences.
- View eligible candidates.
- View declared shared interests.
- Express interest.
- Initiate a request.
- Accept or decline incoming requests through Connect.
- Update declared intent.
- Pause discovery.
- Apply privacy and safety restrictions.
11.4 Key rule
The platform must present the declared connection intention clearly enough to reduce ambiguity, without assuming that everyone interprets "casual" in the same way.
12. International discovery
Module PIK-DIS-MOD-011
Parent feature: PIK-DIS-INT-001 — International People Discovery.

Purpose: Allow users to discover eligible people across countries and regions, especially for international friendship and shared-interest connections.
12.1 Subfeatures
ID	Subfeature	Scope
PIK-DIS-INT-001-SF-001	Country discovery	Select eligible countries
PIK-DIS-INT-001-SF-002	Region discovery	Select geographic regions
PIK-DIS-INT-001-SF-003	Language preferences	Select declared languages
PIK-DIS-INT-001-SF-004	Time-zone awareness	Display relevant time differences
PIK-DIS-INT-001-SF-005	International interests	Discover shared interests across borders
PIK-DIS-INT-001-SF-006	International profile presentation	Display relevant profile context
PIK-DIS-INT-001-SF-007	International connection request	Initiate eligible connections
PIK-DIS-INT-001-SF-008	Regional availability	Apply local legal and product restrictions
12.2 Microfeatures
- Select international discovery.
- Select country or region.
- Select preferred languages.
- Apply language filters.
- Display declared language information.
- Display time-zone difference where useful.
- Display relevant interests.
- Display eligible international profiles.
- Initiate a connection request.
- Manage international discovery preferences.
- Apply region-specific eligibility.
- Handle unavailable features by region.
12.3 Cultural and language safeguards
Pik must not infer:
- Religion from country.
- Ethnicity from language.
- Caste from name.
- Political views from nationality.
- Cultural values from photographs.
- Festival participation from location.
A user may choose to celebrate a festival without following the associated religion or belief system. Cultural participation must be based on user-declared preferences.
12.4 International discovery dependencies
- Shared Platform: localisation, language and time zones.
- Pik Trust: regional eligibility and restrictions.
- Pik AI: optional translation support.
- Pik Pulse: eligible recommendation ranking.
- Connect: request and mutual connection lifecycle.
- Chat: international communication.
Part B — Compatibility and connection formation
13. Compatibility presentation
Module PIK-DIS-MOD-012
Parent feature: PIK-DIS-CMP-001 — Compatibility Information.

Purpose: Help users understand selected areas of similarity or difference between themselves and another person.

Compatibility must be presented as informative context, not a scientific guarantee of relationship success.
13.1 Compatibility dimensions
Potential dimensions:
Dimension	Information source	Example
Shared interests	User-selected interests	Both enjoy gaming
Shared activities	User-declared activity preferences	Both enjoy trekking
Language overlap	User-declared languages	Both speak English
Communication preferences	User-selected preferences	Both prefer text communication
Lifestyle preferences	Optional declared information	Similar activity preferences
Social intentions	User-declared intentions	Both want friendship
Activity preferences	User-selected preferences	Both enjoy travel
Cultural participation	User-selected celebration interests	Both enjoy a particular festival
13.2 Compatibility subfeatures
ID	Subfeature	Scope
PIK-DIS-CMP-001-SF-001	Shared interest identification	Identify declared overlaps
PIK-DIS-CMP-001-SF-002	Preference overlap	Identify matching declared preferences
PIK-DIS-CMP-001-SF-003	Difference presentation	Present relevant differences
PIK-DIS-CMP-001-SF-004	Compatibility explanation	Explain what a displayed comparison means
PIK-DIS-CMP-001-SF-005	Compatibility controls	Let users manage the presentation
PIK-DIS-CMP-001-SF-006	Compatibility correction	Allow correction of incorrect information
13.3 Compatibility microfeatures
- Retrieve eligible, shared profile attributes.
- Identify overlapping declared interests.
- Identify matching preferences.
- Identify meaningful differences where useful.
- Exclude hidden or restricted information.
- Generate a plain-language explanation.
- Identify the source of each displayed attribute.
- Distinguish exact overlap from broad similarity.
- Allow the user to correct profile information.
- Update comparisons when information changes.
- Avoid unsupported numerical precision.
- Avoid deterministic compatibility labels.
13.4 Compatibility presentation examples
Appropriate:
- "You both enjoy outdoor activities."
- "You selected gaming as an interest."
- "You both prefer communicating in English."
- "You have different preferred activity budgets."
- "You both selected friendship as an intention."
Inappropriate:
- "You are 98% perfect for each other."
- "This person is your soulmate."
- "This person will be loyal."
- "You will never have conflicts."
- "You are emotionally compatible."
- "They are likely to fall in love with you."
13.5 Compatibility calculation policy
If a compatibility score is ever proposed, it must first have:
1. A precisely defined construct.
2. Evidence supporting the measurement method.
3. A clear distinction between similarity and relationship outcome prediction.
4. Cross-cultural and language validation.
5. Measurement uncertainty.
6. Explainability.
7. User controls.
8. An independent scientific and governance review.
A weighted overlap of user-selected interests is not automatically a validated psychological compatibility measure.
13.6 Compatibility dependencies
- Profile management.
- Adaptive questionnaires.
- Discovery filters.
- Pik Pulse.
- Pik Trust.
- Scientific evidence and measurement governance from Stage 3.
14. Discovery feedback and user controls
Module: PIK-DIS-MOD-013

Parent feature: PIK-DIS-FBK-001 — Discovery Feedback.

Purpose: Let users correct recommendations and control their discovery experience.
14.1 Subfeatures
- Hide a recommendation.
- Dismiss a profile.
- Indicate that a recommendation is irrelevant.
- Update interests.
- Update intentions.
- Update filters.
- Pause discovery.
- Resume discovery.
- Control recommendation personalisation.
- Manage saved profiles, if approved.
- Review selected discovery preferences.
14.2 Microfeatures
ID	Behaviour
MF-001	Open recommendation controls
MF-002	Hide selected recommendation
MF-003	Record optional feedback
MF-004	Remove hidden profile from eligible surfaces
MF-005	Undo a recent dismissal where supported
MF-006	Open preference settings
MF-007	Update preference
MF-008	Save preference
MF-009	Pause discovery
MF-010	Resume discovery
MF-011	Explain preference effects
MF-012	Reset selected preference signals where permitted
14.3 Feedback governance
- Do not punish a user for providing negative feedback.
- Do not interpret dismissal as proof of a particular emotional state.
- Do not infer attraction from repeated profile views.
- Do not infer rejection from inactivity.
- Do not manipulate recommendations to maximise time spent.
- Do not use hidden sensitive traits to improve ranking.
15. Connect pillar architecture
Connect manages the lifecycle of voluntary human connections.
15.1 Proposed modules
Module ID	Module	Responsibility
PIK-CON-MOD-001	Connection requests	Initiate and manage requests
PIK-CON-MOD-002	Mutual connection establishment	Record mutually accepted connections
PIK-CON-MOD-003	Connection status	Manage active, paused and ended states
PIK-CON-MOD-004	Connection Portal	Present shared connection context
PIK-CON-MOD-005	Relationship progression	Manage optional mutual milestones
PIK-CON-MOD-006	Connection intentions	Manage changing intentions
PIK-CON-MOD-007	Shared memories	Manage selected mutual memories
PIK-CON-MOD-008	Shared commitments	Manage voluntary commitments
PIK-CON-MOD-009	Shared expenses and gifts	Record voluntarily agreed shared financial information
PIK-CON-MOD-010	Connection management	Manage and end connections
PIK-CON-MOD-011	Communication analytics	Display descriptive communication information
PIK-CON-MOD-012	Connection privacy	Manage visibility and permissions
16. Connection requests
Parent feature: PIK-CON-REQ-001 — Connection Requests.

Purpose: Let a user express an intention to establish a connection with another eligible user.
16.1 Subfeatures
ID	Subfeature	Description
PIK-CON-REQ-001-SF-001	Initiate request	Start a connection request
PIK-CON-REQ-001-SF-002	Select intention	Declare the requested connection context
PIK-CON-REQ-001-SF-003	Add optional introduction	Include an optional message
PIK-CON-REQ-001-SF-004	Review request	Preview the request
PIK-CON-REQ-001-SF-005	Submit request	Send request
PIK-CON-REQ-001-SF-006	View incoming requests	Review received requests
PIK-CON-REQ-001-SF-007	Accept request	Accept a request
PIK-CON-REQ-001-SF-008	Decline request	Decline a request
PIK-CON-REQ-001-SF-009	Cancel request	Withdraw a sent request
PIK-CON-REQ-001-SF-010	Manage pending requests	Review outstanding requests
PIK-CON-REQ-001-SF-011	Request notifications	Receive permitted updates
16.2 Request intention options
Potential request contexts:
- Friendship.
- Adult dating.
- Casual social connection.
- Shared-interest connection.
The recipient should be able to understand the request's declared intent.
16.3 Request microfeatures
Initiation
- Open connection action.
- Check target eligibility.
- Check applicable user restrictions.
- Select intention.
- Enter optional introduction.
- Validate request.
- Preview request.
- Confirm submission.
- Record request.
- Display pending status.
Receiving
- Retrieve incoming requests.
- Apply recipient visibility and notification preferences.
- Display permitted requester information.
- Display declared intention.
- Allow acceptance.
- Allow decline.
- Handle expired or unavailable requests.
Cancellation
- Retrieve current request status.
- Verify cancellation eligibility.
- Confirm cancellation where appropriate.
- Change request status.
- Notify the recipient only when required by approved policy.
- Update both request views.
16.4 Request state model
#chatgpt-mermaid-_r_9d8_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9d8_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d8_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d8_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d8_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9d8_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9d8_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9d8_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9d8_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9d8_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9d8_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d8_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d8_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9d8_ p{margin:0;}#chatgpt-mermaid-_r_9d8_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d8_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d8_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d8_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d8_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9d8_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9d8_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9d8_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9d8_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d8_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9d8_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9d8_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9d8_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d8_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d8_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d8_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9d8_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d8_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d8_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9d8_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9d8_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d8_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d8_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d8_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d8_ .cluster-label,#chatgpt-mermaid-_r_9d8_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d8_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d8_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d8_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9d8_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d8_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9d8_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9d8_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d8_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9d8_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9d8_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9d8_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9d8_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9d8_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9d8_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9d8_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d8_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9d8_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9d8_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9d8_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d8_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d8_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftPendingAcceptedDeclinedCancelledExpiredActiveSubmitRecipient acceptsRecipient declinesSender cancelsApproved expiry ruleEstablish mutual connection
16.5 Request rules
- A request is not a connection.
- A profile view is not a request.
- A request is not proof of attraction.
- Silence is not acceptance.
- The recipient can decline without explaining why.
- Duplicate active requests should be prevented.
- Blocking and safety restrictions must take precedence.
- Re-request restrictions must be explicit and consistently enforced.
17. Mutual connection establishment
Parent feature: PIK-CON-REL-001 — Mutual Connection Establishment.

Purpose: Establish a connection only when the required participants have voluntarily accepted the relevant interaction.
17.1 Subfeatures
- Validate acceptance.
- Confirm participant eligibility.
- Create mutual connection record.
- Assign connection identifier.
- Record connection intention.
- Apply initial permissions.
- Update connection views.
- Enable eligible communication.
- Notify participants.
- Handle simultaneous or conflicting actions.
17.2 Microfeatures
- Verify request is pending.
- Verify recipient identity and permissions.
- Check current restrictions.
- Record acceptance.
- Prevent duplicate acceptance.
- Create connection state.
- Store the declared connection intention.
- Associate relevant request history.
- Apply connection visibility defaults.
- Update discovery and connection lists.
- Publish the relevant event.
- Deliver permitted notifications.
- Handle partial failure.
- Reconcile inconsistent state.
17.3 Mutual establishment workflow
#chatgpt-mermaid-_r_9d9_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9d9_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d9_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9d9_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9d9_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9d9_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9d9_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9d9_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9d9_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9d9_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d9_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d9_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9d9_ p{margin:0;}#chatgpt-mermaid-_r_9d9_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9d9_ .label text,#chatgpt-mermaid-_r_9d9_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ .node rect,#chatgpt-mermaid-_r_9d9_ .node circle,#chatgpt-mermaid-_r_9d9_ .node ellipse,#chatgpt-mermaid-_r_9d9_ .node polygon,#chatgpt-mermaid-_r_9d9_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ .rough-node .label text,#chatgpt-mermaid-_r_9d9_ .node .label text,#chatgpt-mermaid-_r_9d9_ .image-shape .label,#chatgpt-mermaid-_r_9d9_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9d9_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ .rough-node .label,#chatgpt-mermaid-_r_9d9_ .node .label,#chatgpt-mermaid-_r_9d9_ .image-shape .label,#chatgpt-mermaid-_r_9d9_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9d9_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9d9_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d9_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d9_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9d9_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d9_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d9_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d9_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9d9_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9d9_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9d9_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9d9_ .icon-shape,#chatgpt-mermaid-_r_9d9_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9d9_ .icon-shape p,#chatgpt-mermaid-_r_9d9_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9d9_ .icon-shape .label rect,#chatgpt-mermaid-_r_9d9_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9d9_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9d9_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9d9_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9d9_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9d9_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9d9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9d9_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9d9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9d9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d9_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9d9_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9d9_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d9_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9d9_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9d9_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9d9_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ .node rect,#chatgpt-mermaid-_r_9d9_ .node circle,#chatgpt-mermaid-_r_9d9_ .node ellipse,#chatgpt-mermaid-_r_9d9_ .node polygon,#chatgpt-mermaid-_r_9d9_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9d9_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9d9_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9d9_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9d9_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9d9_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Connection request pendingRecipient reviews requestRecipient decisionRecord declineCheck eligibility andrestrictionsValid?Do not establish connectionRecord mutual acceptanceCreate connection recordApply permissionsUpdate both usersDeliver permitted notificationsDeclineAcceptNoYes
17.4 Conflict and failure scenarios
Scenario	Required handling
Request already accepted	Avoid duplicate connection
Request cancelled before acceptance	Reject stale acceptance
User blocked before acceptance	Enforce block restrictions
Account becomes restricted	Prevent establishment where policy requires
Network fails during acceptance	Reconcile server-confirmed state
Two actions occur simultaneously	Use an authoritative state transition
Duplicate event delivery	Prevent duplicate side effects
Notification delivery fails	Keep connection state independent of notification success
18. Connection status and management
Parent feature: PIK-CON-REL-002 — Connection Status Management.
18.1 Connection states
Proposed states:
State	Meaning
Pending	Request has not received the required response
Active	Mutual connection established
Paused	Connection interaction temporarily limited by an approved user action
Restricted	Platform or safety restrictions apply
Ended	Connection has been ended
Unavailable	Connection record or user is no longer accessible
These are proposed domain states. Blocking, muting and restricting must not be treated as interchangeable with ending a connection.
18.2 Connection management subfeatures
- View connections.
- View connection context.
- Manage connection intentions.
- Pause a connection, if supported.
- Resume a paused connection.
- Manage connection visibility.
- Manage shared features.
- End a connection.
- Review relevant connection history.
- Manage related shared records.
18.3 Ending a connection
Microfeatures:
- Open connection controls.
- Select end connection.
- Explain the effect of ending.
- Confirm the action.
- Validate the user's authority.
- Update connection state.
- Apply messaging and visibility rules.
- Update shared feature access.
- Apply retention rules to existing records.
- Notify the other participant according to policy.
- Offer reporting and blocking controls where appropriate.
Ending a connection must not automatically delete every shared record. Each data category requires its own access and retention rules.
19. Connection Portal
Core Connect experience candidate
Parent feature: PIK-CON-PRT-001 — Connection Portal.

Purpose: Provide a shared space in which mutually connected participants can view and manage relevant aspects of their connection.

The Connection Portal is a proposed umbrella experience, not an automatic relationship assignment.
19.1 Connection Portal modules
Subfeature ID	Subfeature	Responsibility
PIK-CON-PRT-001-SF-001	Connection overview	Show shared connection context
PIK-CON-PRT-001-SF-002	Connection intention	Display declared intent
PIK-CON-PRT-001-SF-003	Progression	Manage optional milestones
PIK-CON-PRT-001-SF-004	Shared memories	Manage mutual memories
PIK-CON-PRT-001-SF-005	Shared activities	View shared plans
PIK-CON-PRT-001-SF-006	Shared calendar	Manage eligible shared events
PIK-CON-PRT-001-SF-007	Shared commitments	Manage mutual commitments
PIK-CON-PRT-001-SF-008	Shared expenses	View agreed financial records
PIK-CON-PRT-001-SF-009	Gifts	Record voluntarily shared gift information
PIK-CON-PRT-001-SF-010	Connection controls	Manage access and status
PIK-CON-PRT-001-SF-011	Shared preferences	Manage relevant shared settings
19.2 Connection overview microfeatures
- Open the portal for an active connection.
- Validate participant access.
- Display the connection's current state.
- Display mutually confirmed information.
- Display available shared modules.
- Show unavailable modules appropriately.
- Display recent shared activity where permitted.
- Provide shortcuts to Chat and Explore.
- Respect independent privacy settings.
- Handle ended or restricted connections.
19.3 Shared portal permissions
Each shared capability should have its own permission rules.

For example:
- Access to a shared calendar does not imply access to all private calendar information.
- Access to shared memories does not imply access to private photographs.
- A shared expense record does not imply consent to a financial transaction.
- Access to connection milestones does not imply consent to publish relationship status.
- A mutual connection does not imply permission to track live location.
19.4 Connection Portal dependency map
#chatgpt-mermaid-_r_9da_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9da_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9da_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9da_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9da_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9da_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9da_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9da_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9da_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9da_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9da_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9da_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9da_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9da_ p{margin:0;}#chatgpt-mermaid-_r_9da_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9da_ .label text,#chatgpt-mermaid-_r_9da_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ .node rect,#chatgpt-mermaid-_r_9da_ .node circle,#chatgpt-mermaid-_r_9da_ .node ellipse,#chatgpt-mermaid-_r_9da_ .node polygon,#chatgpt-mermaid-_r_9da_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9da_ .rough-node .label text,#chatgpt-mermaid-_r_9da_ .node .label text,#chatgpt-mermaid-_r_9da_ .image-shape .label,#chatgpt-mermaid-_r_9da_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9da_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9da_ .rough-node .label,#chatgpt-mermaid-_r_9da_ .node .label,#chatgpt-mermaid-_r_9da_ .image-shape .label,#chatgpt-mermaid-_r_9da_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9da_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9da_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9da_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9da_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9da_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9da_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9da_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9da_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9da_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9da_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9da_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9da_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9da_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9da_ .icon-shape,#chatgpt-mermaid-_r_9da_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9da_ .icon-shape p,#chatgpt-mermaid-_r_9da_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9da_ .icon-shape .label rect,#chatgpt-mermaid-_r_9da_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9da_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9da_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9da_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9da_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9da_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9da_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9da_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9da_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9da_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9da_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9da_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9da_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9da_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9da_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9da_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9da_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9da_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9da_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9da_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9da_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9da_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9da_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9da_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9da_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9da_ .node rect,#chatgpt-mermaid-_r_9da_ .node circle,#chatgpt-mermaid-_r_9da_ .node ellipse,#chatgpt-mermaid-_r_9da_ .node polygon,#chatgpt-mermaid-_r_9da_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9da_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9da_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9da_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9da_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9da_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Mutual connectionConnection PortalProgressionShared memoriesShared activitiesShared calendarCommitmentsShared expensesGiftsChatPik Trust permissionsShared notifications
20. Relationship progression
Parent feature: PIK-CON-PRG-001 — Relationship Progression.

Purpose: Allow participants to record and mutually confirm selected milestones or changes in their connection.
20.1 Progression pathways
Pik must support separate, non-linear pathways.
Pathway	Description
Friendship	Friendship development and shared milestones
Adult dating	Dating intention and mutually confirmed progression
Casual social	Optional shared activity and interaction milestones
General connection	Flexible connection milestones without relationship categorisation
No formal progression	Continue using Pik without a progression framework
20.2 Progression subfeatures
- View available progression options.
- Select a progression pathway.
- Propose a milestone.
- Invite participant confirmation.
- Accept a milestone.
- Decline a milestone.
- Withdraw a proposal.
- Edit a permitted milestone.
- View mutually confirmed milestones.
- Correct eligible historical records.
- Change pathway.
- Pause progression features.
- End progression participation.
20.3 Milestone lifecycle
#chatgpt-mermaid-_r_9db_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9db_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9db_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9db_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9db_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9db_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9db_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9db_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9db_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9db_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9db_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9db_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9db_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9db_ p{margin:0;}#chatgpt-mermaid-_r_9db_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9db_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9db_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9db_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9db_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9db_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9db_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9db_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9db_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9db_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9db_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9db_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9db_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9db_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9db_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9db_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9db_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9db_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9db_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9db_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9db_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9db_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9db_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9db_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9db_ .cluster-label,#chatgpt-mermaid-_r_9db_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9db_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9db_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9db_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9db_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9db_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9db_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9db_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9db_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9db_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9db_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9db_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9db_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9db_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9db_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9db_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9db_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9db_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9db_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9db_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9db_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9db_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9db_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9db_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9db_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9db_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9db_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9db_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9db_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9db_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9db_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9db_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9db_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9db_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9db_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9db_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}NotProposedProposedAwaitingConfirmationConfirmedDeclinedWithdrawnRevisedArchivedParticipant proposesInvitation deliveredOther participant confirmsOther participant declinesProposer withdrawsEligible correctionRequires renewedconfirmationConnection ends or recordis archived
20.4 Progression rules
- No automatic milestone confirmation.
- No inferred exclusivity.
- No forced progression ladder.
- No automatic conversion from friendship to romance.
- No ranking of relationships by progression level.
- No public relationship status without explicit permission.
- No milestone should imply consent to intimacy or sexual activity.
- Participants must be able to decline without punitive consequences.
20.5 Example milestones
Potential milestones, subject to user research:
- First shared activity.
- First in-person meeting, if voluntarily recorded.
- Friendship milestone.
- Agreed dating milestone.
- Shared project or trip completed.
- Anniversary or personally meaningful date.
The platform should not require users to document intimate events or provide evidence of private relationship milestones.
21. Connection intention management
Parent feature: PIK-CON-INT-001 — Connection Intention Management.

Purpose: Allow participants to manage how they describe and use the connection.
21.1 Subfeatures
- View current declared intention.
- Propose an intention change.
- Review proposed change.
- Confirm or decline.
- Update the mutual state where appropriate.
- Preserve individual preference settings.
- Manage discovery visibility separately from connection intention.
21.2 Microfeatures
- Display current intention.
- Select a proposed new intention.
- Explain the proposed change.
- Submit proposal.
- Notify other participant.
- Record acceptance or decline.
- Update mutually confirmed state.
- Retain individual preferences separately.
- Allow the user to withdraw the proposal.
21.3 Important distinction
There are two different concepts:
1. Individual intention: What one user wants.
2. Mutual connection context: What participants have jointly confirmed.
These must never be merged into one field.

For example, one participant may be interested in dating while the other prefers friendship. Pik must not represent the connection as a mutual dating relationship.
22. Shared memories
Parent feature: PIK-CON-MEM-001 — Shared Connection Memories.

Purpose: Let connected participants preserve selected experiences and memories that they voluntarily choose to share.
22.1 Subfeatures
Subfeature	Responsibility
Memory creation	Create a shared memory
Memory media	Attach permitted media
Memory description	Add a caption or note
Memory date	Record a relevant date
Memory participants	Identify permitted participants
Memory visibility	Control who can view the memory
Memory editing	Edit eligible shared information
Memory deletion	Delete or withdraw eligible records
Memory organisation	Browse and organise shared memories
22.2 Microfeatures
- Open shared memories.
- Create a memory.
- Select eligible media.
- Add an optional caption.
- Add an optional date.
- Identify the associated activity.
- Preview the memory.
- Submit the memory.
- Request mutual confirmation where the memory requires it.
- Display confirmed shared memories.
- Edit permitted fields.
- Delete or withdraw a memory.
- Apply visibility controls.
- Handle inaccessible media.
- Handle an ended connection.
22.3 Shared-memory rules
- A participant's private media must not automatically become shared.
- A memory must not be published publicly without separate consent.
- A participant's presence in a photograph does not automatically grant permission to publish it.
- Deleting a memory must follow documented data-retention rules.
- Memory ownership and access after a connection ends must be specified.
- Memories must not be used to infer relationship quality.
23. Shared commitments and promises
Parent feature: PIK-CON-COM-001 — Shared Commitments.

Purpose: Help participants record voluntary commitments and manage reminders.
23.1 Subfeatures
- Create commitment.
- Invite participant confirmation.
- Record mutually acknowledged commitment.
- Define optional due date.
- Add reminder.
- Update commitment.
- Mark completion.
- Cancel commitment.
- Review commitment history.
23.2 Microfeatures
- Enter commitment description.
- Select participants.
- Propose due date.
- Set optional reminder.
- Review proposed commitment.
- Submit proposal.
- Confirm participation.
- Decline participation.
- Edit permitted information.
- Record completion.
- Cancel commitment.
- Manage reminder preferences.
- View eligible history.
23.3 Commitment states
State	Meaning
Draft	Being prepared
Proposed	Sent for acknowledgement
Awaiting confirmation	Participant response pending
Confirmed	Required participants have acknowledged
Active	Commitment is in progress
Completed	Marked complete
Cancelled	Withdrawn or cancelled
Expired	Relevant timeframe has passed
23.4 Rules
- A proposal is not a mutually agreed commitment.
- A reminder is not evidence of non-compliance.
- Missed commitments must not create shame-based notifications.
- A commitment is not automatically a financial obligation.
- Participants must be able to cancel or revise commitments under defined rules.
24. Shared expenses and financial records
Parent feature: PIK-CON-FIN-001 — Shared Expense Records.

Purpose: Allow participants to record and review expenses they voluntarily choose to share in connection with activities or relationships.

This feature has financial and legal implications. It must not be treated as a payment service by default.
24.1 Subfeatures
ID	Subfeature	Description
PIK-CON-FIN-001-SF-001	Create expense record	Record an expense
PIK-CON-FIN-001-SF-002	Expense category	Categorise expense
PIK-CON-FIN-001-SF-003	Expense amount	Record declared amount
PIK-CON-FIN-001-SF-004	Participant allocation	Record agreed allocation
PIK-CON-FIN-001-SF-005	Expense acknowledgement	Allow participants to acknowledge
PIK-CON-FIN-001-SF-006	Reimbursement record	Record voluntary reimbursement information
PIK-CON-FIN-001-SF-007	Expense history	View eligible records
PIK-CON-FIN-001-SF-008	Expense correction	Correct disputed or inaccurate records
PIK-CON-FIN-001-SF-009	Expense closure	Mark a record resolved or closed
24.2 Expense categories
Potential categories:
- Restaurant bills.
- Café visits.
- Travel expenses.
- Tickets and events.
- Accommodation.
- Shared activities.
- Gifts.
- Other voluntarily recorded expenses.
24.3 Microfeatures
- Create expense record.
- Enter amount and currency.
- Select expense date.
- Select category.
- Identify participants.
- Enter proposed allocation.
- Submit record.
- Invite acknowledgement.
- Display acknowledgement status.
- Record voluntary reimbursement.
- Attach optional supporting information.
- Edit eligible records.
- Mark record resolved.
- Dispute an inaccurate record.
- Display unresolved records without assigning legal debt status.
24.4 Expense states
#chatgpt-mermaid-_r_9dc_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9dc_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9dc_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9dc_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9dc_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9dc_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9dc_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9dc_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9dc_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9dc_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9dc_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dc_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dc_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9dc_ p{margin:0;}#chatgpt-mermaid-_r_9dc_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dc_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9dc_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9dc_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9dc_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9dc_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9dc_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9dc_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9dc_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9dc_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9dc_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9dc_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9dc_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9dc_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9dc_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9dc_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9dc_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dc_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dc_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9dc_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9dc_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9dc_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9dc_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dc_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9dc_ .cluster-label,#chatgpt-mermaid-_r_9dc_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9dc_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9dc_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9dc_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9dc_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9dc_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9dc_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9dc_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9dc_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9dc_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9dc_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9dc_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9dc_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9dc_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9dc_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9dc_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dc_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9dc_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9dc_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9dc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9dc_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9dc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9dc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dc_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9dc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dc_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftProposedAcknowledgedDisputedPartiallyResolvedResolvedWithdrawnCorrectedSubmit recordParticipant acknowledgesParticipant disputesPartial reimbursementrecordedParticipants confirmresolutionResolution confirmedRecord withdrawnRecord correctedResubmit for review
24.5 Mandatory financial safeguards
1. A recorded expense is not automatically a debt.
2. A proposed allocation is not an agreed allocation.
3. A gift is not a debt unless the parties explicitly agree otherwise in a valid, documented context.
4. A breakup must not automatically generate a settlement.
5. A financial record must not be used to threaten or pressure a participant.
6. Pik must not claim to determine legal liability.
7. Disputed records must be visibly distinguished from acknowledged records.
8. Payment processing, lending, collections and financial services remain outside this feature's default scope.
24.6 Breakup and expense handling
If a connection ends:
- Preserve eligible records under the applicable retention policy.
- Distinguish acknowledged records from disputed records.
- Do not automatically generate a payable amount.
- Allow participants to access records according to approved permissions.
- Do not force either participant to settle an unacknowledged record.
- Do not permit one participant to use the platform to harass the other over disputed expenses.
25. Gifts
Parent feature: PIK-CON-GFT-001 — Shared Gift Records.

Purpose: Allow users to voluntarily record gifts and related memories.
25.1 Subfeatures
- Record a gift.
- Describe the gift.
- Record an optional date.
- Record an optional occasion.
- Attach optional media.
- Manage visibility.
- Edit or delete eligible records.
25.2 Microfeatures
- Create gift record.
- Enter gift description.
- Select recipient or participants.
- Add occasion.
- Add date.
- Attach optional photograph.
- Preview record.
- Save.
- Edit permitted information.
- Delete or withdraw record.
- Apply access rules.
25.3 Gift policy
A gift must not be represented as a debt or recoverable obligation merely because a relationship ends.

Any separate repayment agreement would need its own explicit and legally reviewed treatment.

Gift records should support memory and voluntary acknowledgement, not financial leverage.
26. Shared calendar and activity links
Parent feature: PIK-CON-CAL-001 — Shared Connection Calendar.

Purpose: Allow connected participants to manage selected shared dates and activities.
26.1 Subfeatures
- Create shared event.
- Add activity.
- Invite participant.
- Confirm participation.
- Set date and time.
- Edit event.
- Cancel event.
- Configure reminder.
- View shared calendar.
- Link an Explore activity.
26.2 Microfeatures
- Create event.
- Enter title.
- Add description.
- Select date.
- Select time zone.
- Add optional location.
- Select participants.
- Submit invitation.
- Confirm or decline participation.
- Update event details.
- Notify participants about changes.
- Cancel event.
- Remove event from shared view.
- Respect individual calendar privacy.
26.3 Dependencies
- Explore: activity and place details.
- Shared Platform: date, time-zone and notification services.
- Chat: discussion and coordination.
- Pik Trust: location and visibility permissions.
27. Communication analytics
Restricted interpretation
Parent feature: PIK-CON-ANA-001 — Descriptive Communication Analytics.

Purpose: Provide users with limited, transparent information about their own communication activity where the data is necessary and the user has appropriate control.

This feature must not become an automated relationship evaluator.
27.1 Permitted analytical categories
Potential descriptive information:
- Number of messages sent by the account holder.
- Number of messages received.
- Message counts over a selected period.
- Approximate message distribution.
- User-visible response-time summaries, where properly defined.
- Conversation activity trends.
- Message delivery state.
- Read receipt state when enabled.
- User-configured availability.
- Changes in conversation frequency.
These are candidates requiring research and privacy review. Not all should be exposed.
27.2 Subfeatures
ID	Subfeature	Scope
PIK-CON-ANA-001-SF-001	Activity summary	Display permitted communication counts
PIK-CON-ANA-001-SF-002	Message distribution	Display descriptive message distribution
PIK-CON-ANA-001-SF-003	Activity trends	Display changes over time
PIK-CON-ANA-001-SF-004	Delivery information	Display permitted delivery states
PIK-CON-ANA-001-SF-005	Read receipt information	Display read state where enabled
PIK-CON-ANA-001-SF-006	User controls	Manage analytics visibility
PIK-CON-ANA-001-SF-007	Explanation	Explain measurement limitations
PIK-CON-ANA-001-SF-008	Data management	Manage retention and deletion
27.3 Microfeatures
- Select an eligible conversation.
- Select a reporting period.
- Retrieve permitted message counts.
- Calculate descriptive totals.
- Display sent and received counts.
- Display permitted activity trends.
- Display applicable delivery information.
- Display read receipt state only when available and enabled.
- Explain missing or incomplete data.
- Allow analytics to be disabled where appropriate.
- Apply deletion and retention rules.
- Prevent unauthorised access to another participant's private analytics.
27.4 Prohibited interpretations
Pik must not display statements such as:
- "They love you less because they reply slowly."
- "This person is losing interest."
- "You are putting in 80% of the emotional effort."
- "Your partner is cheating."
- "Your relationship is unhealthy."
- "They are ignoring you intentionally."
- "You are more committed than the other person."
A change in communication frequency is not proof of a change in feelings or relationship quality.
27.5 Analytics explanation
An appropriate explanation might say:
This summary describes recorded messaging activity during the selected period. It does not measure affection, interest, loyalty, intention or relationship quality. Communication patterns can change for many reasons.

27.6 Communication analytics dependencies
- Chat: message event data and permitted status information.
- Shared Platform: privacy settings and retention.
- Pik Trust: access control and consent.
- Pik AI: no unrestricted interpretation of private conversation data.
- Research governance: validate any proposed analytical construct.
28. Trust Intelligence
High-risk supporting capability
Parent feature: PIK-TRU-INT-001 — Trust Intelligence.

Primary owner: Pik Trust.

Purpose: Support platform integrity by helping Pik identify and respond to defined safety, authenticity and abuse risks.

The term "Trust Intelligence" must not be interpreted as a system that determines whether a person is trustworthy in general.
28.1 Trust Intelligence capability groups
Capability	Purpose	Treatment
Account integrity	Identify defined account abuse patterns	Conditional
Verification integrity	Validate defined verification claims	Trust-owned
Spam prevention	Detect platform misuse	Candidate
Fraud-risk signals	Identify defined fraud patterns	Specialist review
Abuse pattern detection	Identify policy-relevant abuse behaviour	Specialist review
Content safety	Support moderation	Trust-owned
Security monitoring	Detect suspicious account activity	Shared security responsibility
Report prioritisation	Assist moderation triage	Conditional
User-facing transparency	Explain safety actions	Required where applicable
28.2 Subfeatures
- Account integrity checks.
- Verification status integrity.
- Spam and automated-abuse detection.
- Defined fraud-risk indicators.
- Report triage.
- Moderation prioritisation.
- Suspicious activity alerts.
- Safety action recording.
- User appeal and review.
- Trust transparency.
28.3 Microfeatures
- Receive a defined security or moderation event.
- Check the event against an approved rule.
- Evaluate only permitted data.
- Produce a limited risk signal.
- Route the event to the appropriate review process.
- Record the decision and supporting evidence.
- Apply an approved proportionate action.
- Notify the user where appropriate.
- Support correction or appeal.
- Monitor false-positive rates.
- Review model or rule performance.
- Retain evidence under an approved policy.
28.4 Deterministic rules versus AI
Not every Trust Intelligence function requires AI.
Function	Preferred initial approach
Age eligibility	Deterministic eligibility rules plus approved assurance
Blocking enforcement	Deterministic
Permission checks	Deterministic
Request-state validation	Deterministic
Duplicate request prevention	Deterministic
Rate limiting	Deterministic or statistical
Spam detection	Rules initially; ML only if justified
Fraud-risk prioritisation	Evidence-based and reviewed
Content moderation	Combination of automated assistance and human review
Serious enforcement	Governed human review and documented policy
AI should not become the final authority for high-impact account or relationship decisions without a specific, approved governance model.
28.5 Trust Intelligence prohibited functions
- General honesty scores.
- Loyalty scores.
- Cheating predictions.
- Romantic intention predictions.
- Personality-based safety ratings.
- Covert private-message surveillance.
- Unexplained risk labels on ordinary profiles.
- Automatic accusations based on unverified signals.
- Permanent punitive action based solely on uncertain model output.
28.6 Trust Intelligence failure handling
Failure	Required response
False positive	Provide review and correction mechanisms
Model unavailable	Fall back to approved deterministic controls
Incomplete evidence	Avoid unsupported conclusions
Conflicting signals	Escalate according to policy
Incorrect verification status	Correct display and investigate source
Moderation disagreement	Apply appeal and review process
Data-access violation	Trigger security incident handling
Part C — Cross-pillar states, rules and requirements
29. Combined Discover-to-Connect user journey
The following is the overall relationship between the two pillars.
#chatgpt-mermaid-_r_9dd_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9dd_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9dd_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9dd_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9dd_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9dd_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9dd_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9dd_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9dd_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9dd_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dd_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dd_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9dd_ p{margin:0;}#chatgpt-mermaid-_r_9dd_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9dd_ .label text,#chatgpt-mermaid-_r_9dd_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ .node rect,#chatgpt-mermaid-_r_9dd_ .node circle,#chatgpt-mermaid-_r_9dd_ .node ellipse,#chatgpt-mermaid-_r_9dd_ .node polygon,#chatgpt-mermaid-_r_9dd_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ .rough-node .label text,#chatgpt-mermaid-_r_9dd_ .node .label text,#chatgpt-mermaid-_r_9dd_ .image-shape .label,#chatgpt-mermaid-_r_9dd_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9dd_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ .rough-node .label,#chatgpt-mermaid-_r_9dd_ .node .label,#chatgpt-mermaid-_r_9dd_ .image-shape .label,#chatgpt-mermaid-_r_9dd_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9dd_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9dd_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dd_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dd_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9dd_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9dd_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9dd_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9dd_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9dd_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9dd_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9dd_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9dd_ .icon-shape,#chatgpt-mermaid-_r_9dd_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9dd_ .icon-shape p,#chatgpt-mermaid-_r_9dd_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9dd_ .icon-shape .label rect,#chatgpt-mermaid-_r_9dd_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9dd_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9dd_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9dd_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9dd_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9dd_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9dd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9dd_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9dd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9dd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dd_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9dd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9dd_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9dd_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9dd_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9dd_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9dd_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ .node rect,#chatgpt-mermaid-_r_9dd_ .node circle,#chatgpt-mermaid-_r_9dd_ .node ellipse,#chatgpt-mermaid-_r_9dd_ .node polygon,#chatgpt-mermaid-_r_9dd_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9dd_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9dd_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9dd_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9dd_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9dd_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User creates Pik accountBuild profileSelect connection intentionsComplete optionalquestionnairesConfigure privacy anddiscovery preferencesDiscover peopleSearch and apply filtersReview profilesReview shared interests andpermitted compatibilityInterested in connecting?Send connection requestRecipient reviewsAccept?Declined or pending state endsMutual connection establishedOpen Connection PortalOptional progressionShared experiencesShared memories andcommitmentsManage or end connectionNoYesNoYes
This is a representative journey, not a mandatory linear funnel. A user can use friendship discovery without dating, join communities without creating a one-to-one connection, or leave discovery inactive while maintaining existing connections.
30. Cross-pillar state model
30.1 Individual intention versus mutual connection
Pik needs separate records for:
- The user's current discovery intention.
- The user's discovery preferences.
- The request's declared intention.
- The mutual connection's confirmed context.
- Each participant's individual preference.
- Any mutually confirmed progression milestone.
These are related but not interchangeable.
30.2 Example
Suppose:
- User A selects friendship and dating discovery.
- User B selects friendship only.
- User A sends a friendship request.
- User B accepts.
The connection is a mutually established friendship-context connection.

User A's individual dating preference remains separate. It does not convert the connection into a dating relationship.
30.3 State-change requirements
Every material state change must:
- Identify the initiating actor.
- Validate current state.
- Validate applicable permissions.
- Apply safety restrictions.
- Persist the authoritative state.
- Handle duplicate events.
- Record appropriate audit information.
- Publish eligible dependent events.
- Avoid presenting a success state before confirmation.
31. Data requirements and logical entity catalogue
The following is a conceptual product-data catalogue. It does not define final database tables, columns, keys or storage technology; those belong in Prompt 44.
31.1 Discover data entities
Entity ID	Logical entity	Purpose	Main sensitivity
PIK-DAT-DIS-001	UserProfile	User profile information	Personal
PIK-DAT-DIS-002	ProfileField	Individual profile attributes	Personal
PIK-DAT-DIS-003	ProfileMedia	Profile photographs and media	Personal
PIK-DAT-DIS-004	UserInterest	Declared interests	Personal
PIK-DAT-DIS-005	UserPreference	Declared discovery preferences	Personal
PIK-DAT-DIS-006	ConnectionIntent	Individual declared intentions	Personal
PIK-DAT-DIS-007	Questionnaire	Questionnaire definition	Internal
PIK-DAT-DIS-008	QuestionnaireQuestion	Question and answer options	Internal
PIK-DAT-DIS-009	QuestionnaireResponse	User responses	Potentially sensitive
PIK-DAT-DIS-010	QuestionnaireBranch	Adaptive question rules	Internal
PIK-DAT-DIS-011	ProfileCompleteness	Completeness information	Personal
PIK-DAT-DIS-012	VerificationReference	Limited verification status reference	Sensitive
PIK-DAT-DIS-013	SearchQuery	Search activity, if retained	Personal
PIK-DAT-DIS-014	DiscoveryFilter	User-selected filter configuration	Personal
PIK-DAT-DIS-015	DiscoveryCandidate	Eligible discovery result reference	Personal
PIK-DAT-DIS-016	CompatibilityAttribute	Permitted comparison attributes	Personal
PIK-DAT-DIS-017	DiscoveryFeedback	User recommendation feedback	Personal
PIK-DAT-DIS-018	DiscoveryVisibility	Profile visibility configuration	Personal
31.2 Connect data entities
Entity ID	Logical entity	Purpose	Main sensitivity
PIK-DAT-CON-001	ConnectionRequest	Connection request	Personal
PIK-DAT-CON-002	ConnectionRequestDecision	Acceptance or decline	Personal
PIK-DAT-CON-003	MutualConnection	Established connection	Personal
PIK-DAT-CON-004	ConnectionState	Current connection state	Personal
PIK-DAT-CON-005	ConnectionIntention	Mutual connection context	Personal
PIK-DAT-CON-006	ProgressionProposal	Proposed milestone	Personal
PIK-DAT-CON-007	ProgressionConfirmation	Participant confirmation	Personal
PIK-DAT-CON-008	SharedMemory	Shared memory record	Personal
PIK-DAT-CON-009	SharedCommitment	Commitment record	Personal
PIK-DAT-CON-010	SharedExpense	Expense record	Financially sensitive
PIK-DAT-CON-011	ExpenseAcknowledgement	Participant acknowledgement	Financially sensitive
PIK-DAT-CON-012	ReimbursementRecord	Voluntary reimbursement record	Financially sensitive
PIK-DAT-CON-013	GiftRecord	Gift memory or record	Personal
PIK-DAT-CON-014	SharedCalendarEvent	Shared event	Personal
PIK-DAT-CON-015	ConnectionPermission	Shared capability permissions	Personal
PIK-DAT-CON-016	CommunicationSummary	Approved descriptive analytics	Personal
PIK-DAT-CON-017	ConnectionAuditEvent	Important connection state changes	Personal
31.3 Data minimisation rules
- Do not retain raw questionnaire responses indefinitely by default.
- Store only the verification status and references needed by Discover, not confidential verification evidence.
- Do not retain search history unless a defined product purpose justifies it.
- Avoid duplicating private profile information into discovery records.
- Separate individual intentions from mutual connection records.
- Keep expense records separate from payment processing.
- Limit access to communication analytics.
- Apply data deletion and retention rules consistently across dependent features.
32. Permissions and access-control requirements
Permissions must be specified for both the initiating user and the affected participant.
32.1 Discover permissions
Action	Required permission or condition
Create profile	Authenticated account
Edit profile	Profile ownership
View profile	Applicable visibility permission
Search user	Discovery eligibility
Use location filters	Relevant location permission or user-entered location
Complete questionnaire	User participation
Save questionnaire response	Appropriate data-use permission
Display verification	Approved verification status
Use compatibility attributes	Permitted shared attributes
Receive recommendations	Applicable discovery preferences and settings
32.2 Connect permissions
Action	Required permission or condition
Send request	Eligible sender and recipient
Accept request	Recipient authority
Decline request	Recipient authority
Cancel request	Sender authority
Establish connection	Required mutual acceptance
Propose milestone	Eligible participant
Confirm milestone	Required participant confirmation
View shared memory	Shared access permission
View expense	Eligible participant access
Edit shared expense	Defined record ownership and correction rules
End connection	Participant authority under approved policy
View analytics	Appropriate access and privacy settings
32.3 Permission precedence
1. Legal eligibility and mandatory restrictions.
2. Account security.
3. Blocking and safety restrictions.
4. Data-access permissions.
5. Explicit user privacy settings.
6. Feature-specific consent.
7. Ordinary product preferences.
A recommendation setting cannot override a block. A connection state cannot override a private profile setting. A user interface must not reveal restricted data merely because the underlying account relationship is active.
33. Edge-case and failure catalogue
33.1 Discover edge cases
ID	Scenario	Required response
PIK-EDGE-DIS-001	User has incomplete profile	Allow eligible discovery or explain the minimum requirement
PIK-EDGE-DIS-002	User changes intent	Recalculate eligible discovery
PIK-EDGE-DIS-003	User changes location	Update applicable results
PIK-EDGE-DIS-004	Profile becomes private	Remove restricted profile information
PIK-EDGE-DIS-005	Verification expires	Update status accurately
PIK-EDGE-DIS-006	User withdraws questionnaire consent	Apply the relevant data-use and retention policy
PIK-EDGE-DIS-007	No eligible candidates	Explain and permit filter changes
PIK-EDGE-DIS-008	Candidate becomes blocked	Exclude candidate from relevant surfaces
PIK-EDGE-DIS-009	Candidate deletes account	Handle unavailable profile
PIK-EDGE-DIS-010	Search service fails	Display recoverable failure
PIK-EDGE-DIS-011	Recommendation is repeated	Apply repetition controls
PIK-EDGE-DIS-012	User is not eligible for dating	Do not expose dating functionality
33.2 Connect edge cases
ID	Scenario	Required response
PIK-EDGE-CON-001	Duplicate connection request	Prevent duplicate active request
PIK-EDGE-CON-002	Request accepted after cancellation	Reject stale action
PIK-EDGE-CON-003	User blocked during pending request	Enforce safety restriction
PIK-EDGE-CON-004	Account deleted during connection	Apply account and connection lifecycle policy
PIK-EDGE-CON-005	Conflicting progression responses	Preserve authoritative state and require resolution
PIK-EDGE-CON-006	One participant declines a milestone	Do not confirm milestone
PIK-EDGE-CON-007	One participant ends connection	Apply approved ending rules
PIK-EDGE-CON-008	Expense disputed	Keep disputed state distinct
PIK-EDGE-CON-009	Gift recorded as debt	Prevent unsupported debt interpretation
PIK-EDGE-CON-010	Participant withdraws memory access	Apply permission and retention rules
PIK-EDGE-CON-011	Communication analytics incomplete	Explain limitations
PIK-EDGE-CON-012	Notification delivery fails	Do not roll back an otherwise confirmed connection
PIK-EDGE-CON-013	Participant becomes restricted	Apply Trust restrictions
PIK-EDGE-CON-014	Simultaneous connection actions	Reconcile through authoritative state transitions
34. Acceptance criteria framework
Every feature must have measurable acceptance criteria. The following are baseline criteria for the two pillars.
34.1 Discover acceptance criteria
Feature area	Minimum acceptance criteria
Profile creation	User can create and save a valid profile
Profile editing	User can update permitted fields
Visibility	Private information is not exposed to unauthorised viewers
Questionnaires	Questions, branching and optional skipping work as specified
Profile evolution	Completeness is distinguishable from verification
Verification display	Badge accurately reflects an approved verification status
Search	Only eligible, visible profiles are returned
Filters	Explicit mandatory filters are applied correctly
Friendship discovery	Friendship intent is presented independently
Adult dating	Only eligible adults can access dating functionality
Casual discovery	Casual social intent is not misrepresented as sexual consent
International discovery	Regional eligibility and language preferences work correctly
Compatibility	Only permitted declared attributes are compared
Feedback	User controls change discovery behaviour predictably
34.2 Connect acceptance criteria
Feature area	Minimum acceptance criteria
Requests	Request lifecycle is accurately represented
Mutual connection	Connection is created only after required acceptance
Connection status	Active, paused, restricted and ended states are distinguishable
Connection Portal	Only eligible participants can access shared content
Progression	Milestones require appropriate confirmation
Intent changes	Individual preferences and mutual intent remain separate
Shared memories	Private media is not automatically shared
Commitments	Proposed and mutually acknowledged commitments are distinguishable
Expenses	Unacknowledged records are not represented as debts
Gifts	Gifts are not automatically treated as recoverable obligations
Calendar	Participants can manage invitations and cancellations
Analytics	Descriptive statistics are not presented as emotional conclusions
Trust Intelligence	Restricted actions follow documented rules and review mechanisms
34.3 Example detailed acceptance criteria: Mutual connection
A request may be accepted as complete only when:
1. The request exists and is pending.
2. The accepting user is the intended recipient.
3. The recipient has permission to accept.
4. Current safety restrictions permit the transition.
5. The request state changes authoritatively.
6. A mutual connection record is created exactly once.
7. Both participants receive the correct connection state.
8. Dependent permissions are applied.
9. Duplicate actions do not create duplicate connections.
10. Notification failure does not invalidate the established connection.
35. Cross-pillar dependency matrix
Discover / Connect capability	Dependencies	Primary supporting pillar
Profile management	Account, media, privacy	Shared Platform / Pik Trust
Adaptive questionnaires	Question definitions, consent, storage	Pik AI / Pik Trust
Profile completeness	Profile attributes	Shared Platform
Verification display	Verification results	Pik Trust
People search	Search infrastructure, eligibility	Shared Platform / Pik Trust
Discovery filters	Profile attributes, user preferences	Pik Pulse
Friendship discovery	Profiles, interests, requests	Pik Pulse / Connect
Adult dating discovery	Age eligibility, intentions, safety	Pik Trust
Casual discovery	Intentions, profiles, requests	Connect
International discovery	Localisation, time zones, regional rules	Shared Platform
Compatibility presentation	Shared declared attributes	Pik Pulse
Connection requests	Identity, eligibility, notifications	Shared Platform / Pik Trust
Mutual connection	Request state and permissions	Shared Platform
Connection Portal	Connection state and permissions	Shared Platform / Pik Trust
Relationship progression	Mutual confirmation	Pik Trust
Shared memories	Media and shared access	Shared Platform
Shared commitments	Reminders and permissions	Shared Platform
Shared expenses	Currency, records, permissions	Shared Platform
Communication analytics	Chat event data	Chat / Pik Trust
Trust Intelligence	Security, moderation, verification	Pik Trust
35.1 Critical dependency chains
Profile-to-discovery chain

Account → Profile → Intentions → Preferences → Eligibility → Search / Recommendations → Profile presentation

Discovery-to-connection chain

Eligible candidate → Profile review → Connection request → Recipient decision → Mutual connection

Connection-development chain

Mutual connection → Connection Portal → Optional progression → Shared activities / memories / commitments

Trust chain

Identity and account controls → Eligibility → Permission enforcement → Monitoring → Reporting / review → Appropriate action

These dependency chains should be preserved in the eventual architecture and implementation backlog.
36. Priority candidates and release boundaries
These priorities are provisional. They are not owner-approved release commitments.
Priority	Discover	Connect
P0 — Foundational candidate	Profile, privacy, intentions, basic discovery, search, eligibility	Requests, acceptance, mutual connection, connection management
P1 — High-value expansion	Adaptive questionnaires, profile evolution, interests, verification display, improved filters	Connection Portal, shared context, progression, shared memories
P2 — Later expansion	Advanced compatibility, international discovery enhancements	Shared calendar, commitments, expense records, gift records
P3 — Research-dependent	Advanced questionnaire intelligence, complex ranking explanations	Communication analytics, advanced progression tools
PX — Prohibited interpretation	Honesty and emotional-state scores	Love, loyalty, cheating and relationship-quality scores
A feature's priority must not override its safety or legal prerequisites.
37. Proposed decisions for Prompt 13
Decision ID	Proposed decision	Reason	Status
P13-D01	Keep Discover and Connect as separate primary pillars	Different product responsibilities	Pending
P13-D02	Support multiple connection intentions	Avoid dating-only product design	Pending
P13-D03	Separate individual intent from mutual connection state	Preserve user autonomy	Pending
P13-D04	Use adaptive questionnaires for declared information	Progressive profile development	Pending
P13-D05	Make optional questionnaire responses skippable	Minimise coercive disclosure	Pending
P13-D06	Define profile levels as completeness indicators only	Prevent misleading trust signals	Pending
P13-D07	Keep verification owned by Pik Trust	Single verification authority	Pending
P13-D08	Apply privacy and safety exclusions before ranking	Prevent unsafe recommendations	Pending
P13-D09	Separate friendship, dating and casual discovery	Prevent intention ambiguity	Pending
P13-D10	Restrict dating to eligible adults	Safety and legal requirements	Pending
P13-D11	Present compatibility as explained similarities and preferences	Avoid unsupported prediction	Pending
P13-D12	Require mutual acceptance for connection establishment	Preserve consent	Pending
P13-D13	Make progression pathways non-linear and optional	Avoid forced relationship stages	Pending
P13-D14	Require mutual confirmation for shared milestones	Avoid unilateral relationship labelling	Pending
P13-D15	Keep gifts separate from financial debt	Prevent financial coercion	Pending
P13-D16	Keep shared expenses as records unless separately agreed	Avoid automatic debt creation	Pending
P13-D17	Restrict communication analytics to descriptive information	Prevent emotional inference	Pending
P13-D18	Define Trust Intelligence around specific risks, not general trustworthiness	Scientific and ethical integrity	Pending
P13-D19	Use explicit cross-pillar permission contracts	Avoid inconsistent access	Pending
P13-D20	Preserve connection records under feature-specific lifecycle rules	Avoid accidental data loss	Pending
38. Research gaps and specialist review
Gap ID	Unresolved question	Why it matters	Next action
P13-G01	Which profile fields are genuinely necessary?	Privacy and onboarding complexity	User research
P13-G02	Which questionnaire constructs have validated measures?	Scientific integrity	Psychometric review
P13-G03	How should adaptive questions be sequenced?	Completion and user experience	Usability testing
P13-G04	What profile-completeness formula is understandable?	Avoid misleading levels	Product research
P13-G05	Which verification categories should Pik support?	Cost, privacy and reliability	Provider and legal review
P13-G06	Which search fields are safe and useful?	Privacy and abuse prevention	Search policy review
P13-G07	Which filters create meaningful value?	Reduce unnecessary complexity	User research
P13-G08	How should recommendation diversity be measured?	Discovery quality	Ranking research
P13-G09	Is a compatibility score scientifically defensible?	Avoid unsupported claims	Scientific review
P13-G10	What exactly does casual connection mean to target users?	Prevent intent ambiguity	Qualitative research
P13-G11	Which international markets should be eligible initially?	Regulatory and operational complexity	Market review
P13-G12	What are the correct connection-request expiry rules?	Avoid stale or intrusive requests	Product research
P13-G13	Should connection progression have predefined milestones?	Avoid forced relationship structures	User research
P13-G14	How should shared memories be handled after connection ending?	Privacy and retention	Legal/privacy review
P13-G15	How should disputed shared expenses be represented?	Financial and interpersonal risk	Legal review
P13-G16	Which communication statistics are genuinely useful?	Privacy and emotional safety	Scientific review
P13-G17	What evidence supports Trust Intelligence detection methods?	False positives and fairness	Security research
P13-G18	What should be visible to each participant after blocking or ending a connection?	Safety and data access	Threat modelling
P13-G19	How should regional age-assurance requirements be met?	Restricted-feature eligibility	Legal review
P13-G20	What are the operational requirements for appeals and safety reviews?	Trust-team readiness	Specialist review
38.1 Research status
The decomposition is complete at the product-structure level, but several features need further evidence before their detailed specifications can be approved.

In particular:
- Compatibility scoring.
- Psychological questionnaires.
- Communication analytics.
- Trust Intelligence.
- Age assurance.
- Shared financial records.
- International dating availability.
These are not considered scientifically or legally validated simply because they have been decomposed.
39. Prompt 13 completeness audit
Required subject from source prompt	Coverage
User discovery	Covered
Search	Covered
Profiles	Covered
Adaptive questionnaires	Covered
Profile evolution	Covered
Verification	Covered
Compatibility	Covered
Friendship discovery	Covered
Dating discovery	Covered
Casual connection discovery	Covered
International discovery	Covered
Connection Portal	Covered
Relationship progression	Covered
Trust Intelligence	Covered
Communication analytics	Covered
Filters	Covered
Matching rules	Covered
User controls	Covered
State transitions	Covered
Failure cases	Covered
Dependencies	Covered
40. Prompt 13 final assessment
Prompt 13 complete
Report: Discover and Connect Complete Decomposition

Deliverables
- Discover and Connect module architecture.
- Profile management and visibility.
- Adaptive questionnaires and branching.
- Profile evolution and completeness.
- Verification presentation.
- People search and filters.
- Friendship discovery.
- Adult dating discovery.
- Casual social discovery.
- International discovery.
- Compatibility presentation.
- Discovery feedback and controls.
- Connection requests and mutual establishment.
- Connection states and management.
- Connection Portal.
- Relationship progression.
- Shared memories and commitments.
- Shared expenses and gifts.
- Shared calendar.
- Communication analytics.
- Trust Intelligence.
- Logical data catalogue.
- Permissions and access-control requirements.
- Failure and edge-case catalogue.
- Acceptance criteria.
- Cross-pillar dependencies.
- Proposed decisions and research gaps.
Decomposition: COMPLETED

Scientific validation: REQUIRES STAGE 3

Legal and specialist review: REQUIRED FOR RESTRICTED FEATURES

Owner approval: PENDING

Technical architecture: NOT STARTED

Application development: NOT AUTHORISED
Key conclusion
Discover must help people find relevant connections without making unsupported claims about who they are or how they feel. Connect must let those people decide together whether a connection exists and how it develops.

The distinction between individual intention, recommendation, expressed interest, mutual acceptance and relationship progression is fundamental to Pik. Preserving it throughout the product will prevent a large number of privacy, consent and product-design failures.
Next — Prompt 14: Chat Complete Decomposition
The next report will cover the complete Chat pillar:
1. One-to-one messaging.
2. Group conversations.
3. Message delivery and synchronisation.
4. Read receipts, replies, editing, deletion and forwarding.
5. Reactions, voice messages and audio/video calls.
6. Media and file attachments.
7. Search, themes, presence and notification controls.
8. Drafts, translation and transcription.
9. Conversation suggestions and AI assistance.
10. Chat games, shared canvases and memories.
11. Composer-level interactions, offline queues, retries, keyboard behaviour, multilingual typing, accessibility and error handling.
Stage 2 progress: 3 of 10 prompts complete.

next
Worked for 2m 41s
Stage 2 — Complete Feature Decomposition
