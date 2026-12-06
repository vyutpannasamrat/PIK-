Prompt 17: Pik AI, Pik Pulse and Pik Trust Decomposition
Product: Pik (Pik Prema Ishq Kadal) · Report 17 of the pre-development planning sequence · Status: Proposed specification
1. Purpose and scope
This report decomposes the three intelligence and governance pillars of Pik:
1. Pik AI — user-facing artificial intelligence and assistance.
2. Pik Pulse — recommendation, personalisation, ranking and trend intelligence.
3. Pik Trust — privacy, security, safety, fraud prevention and moderation.
Together, these pillars provide intelligence and safeguards across the other seven pillars: Discover, Connect, Chat, Social, Explore, Grow and Shared Platform.

Their responsibilities must remain distinct:
- Pik AI helps users complete tasks and understand information.
- Pik Pulse helps users discover relevant people, content and experiences.
- Pik Trust protects users, their information and the integrity of the platform.
They must not become a single unrestricted system that can observe every interaction, infer every personal characteristic and make autonomous decisions about users.
1.1 Core architectural principle
Use deterministic rules wherever they can reliably perform the task. Use machine learning where statistical pattern recognition provides a demonstrable advantage. Use generative AI where natural-language understanding or generation is genuinely useful. Keep consequential personal decisions under explicit human control.

This is a proposed architecture, not a claim that every capability needs AI.
1.2 Scope boundaries
Included	Excluded or separately gated
AI writing and planning assistance	Autonomous impersonation
Conversational assistance	Unreviewed AI messages sent as the user
Profile completeness assistance	Lie detection
Questionnaire adaptation	Psychological diagnosis
Recommendation and ranking	Guaranteed compatibility predictions
Trend identification	Sensitive-trait inference
Spam and fraud-risk detection	Claims of definitive fraud detection
Content moderation assistance	Unreviewable automated punishment
Privacy and security controls	Covert surveillance
Explainability and user controls	Hidden personality or relationship scoring
1.3 Pillar boundaries
Capability	Pik AI	Pik Pulse	Pik Trust
Generate a profile description	Primary	May personalise discovery context	Enforces safety rules
Adapt a questionnaire	Primary	May use permitted preference data	Protects sensitive responses
Suggest conversation topics	Primary	May supply eligible recommendations	Enforces privacy boundaries
Rank people	No	Primary	Applies safety eligibility restrictions
Rank content	No	Primary	Applies content restrictions
Detect trends	May explain trends	Primary	Reviews harmful or manipulated trends
Detect suspicious behaviour	No independent enforcement	May provide limited signals	Primary
Detect fraud patterns	No independent enforcement	No enforcement authority	Primary
Moderate content	May assist reviewers	May reduce distribution through approved signals	Owns moderation policy and enforcement
Manage privacy settings	Explain and guide	Respects controls	Owns policy and enforcement
Security monitoring	No	No	Primary
Explain an AI response	Primary	Explains recommendation basis	Explains safety actions and appeal paths
Part A — Pik AI complete decomposition
2. Pik AI architecture
Pik AI is an optional assistance layer available across Pik. It is not a replacement for the product's ordinary workflows or user decision-making.
2.1 Main modules
Module ID	Module	Responsibility
PIK-AI-MOD-001	AI Assistant Interface	User-facing AI entry point
PIK-AI-MOD-002	Conversational Assistance	Natural-language interaction
PIK-AI-MOD-003	Writing Assistance	Drafting and rewriting
PIK-AI-MOD-004	Profile Intelligence	Profile improvement assistance
PIK-AI-MOD-005	Questionnaire Intelligence	Adaptive questionnaire support
PIK-AI-MOD-006	Discovery Assistance	Explain discovery choices and filters
PIK-AI-MOD-007	Conversation Assistance	Topic suggestions and reply drafts
PIK-AI-MOD-008	Connection Guidance	Neutral information about connection features
PIK-AI-MOD-009	Explore Assistance	Places, activities and planning support
PIK-AI-MOD-010	Grow Assistance	Goal and learning organisation
PIK-AI-MOD-011	Shared Experience Assistance	Shared-plan drafting and coordination
PIK-AI-MOD-012	AI Context and Permission Management	Control accessible context
PIK-AI-MOD-013	AI Safety and Output Validation	Prevent unsafe or disallowed outputs
PIK-AI-MOD-014	AI Transparency	Explain AI use and limitations
PIK-AI-MOD-015	AI Feedback and Quality	User feedback and quality monitoring
PIK-AI-MOD-016	AI Model and Provider Management	Model routing and provider configuration
PIK-AI-MOD-017	AI Personalisation Controls	Optional preference-based assistance
PIK-AI-MOD-018	AI Memory and Context Continuity	User-controlled retained context, if approved
3. AI Assistant Interface
Feature ID: PIK-AI-INT-001

Purpose: provide a consistent interface for users to request assistance without requiring them to navigate multiple specialised AI tools.
3.1 Feature hierarchy
Feature ID	Subfeature	Microfeatures
PIK-AI-INT-001-SF-001	AI entry point	Entry icon, navigation, contextual entry
PIK-AI-INT-001-SF-002	Assistant conversation	Start, continue, end conversation
PIK-AI-INT-001-SF-003	Request composer	Text input, attachment eligibility, send
PIK-AI-INT-001-SF-004	Response presentation	Text, structured response, references
PIK-AI-INT-001-SF-005	Response interaction	Copy, retry, regenerate, provide feedback
PIK-AI-INT-001-SF-006	Conversation management	History, delete, clear, archive if approved
PIK-AI-INT-001-SF-007	Context selection	Select, review, remove permitted context
PIK-AI-INT-001-SF-008	Safety notices	Limitations, warnings, refusal explanation
PIK-AI-INT-001-SF-009	Accessibility	Screen-reader support, text scaling, keyboard access
3.2 Core microfeatures
- Open assistant.
- Start a new conversation.
- Submit a text request.
- Cancel a request.
- Stop generation.
- Display response loading.
- Display partial response.
- Display completed response.
- Display error state.
- Retry a failed request.
- Regenerate an answer.
- Copy a response.
- Provide positive or negative feedback.
- Report harmful or inaccurate output.
- View relevant limitations.
- Delete an AI conversation.
- Manage retained context.
- Select a supported language.
- Change response preferences where offered.
3.3 AI interaction states
#chatgpt-mermaid-_r_a9b_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9b_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9b_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9b_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9b_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9b_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9b_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9b_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9b_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9b_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9b_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9b_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9b_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9b_ p{margin:0;}#chatgpt-mermaid-_r_a9b_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9b_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9b_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9b_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9b_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_a9b_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_a9b_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_a9b_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_a9b_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9b_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9b_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_a9b_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_a9b_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9b_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9b_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9b_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_a9b_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9b_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9b_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_a9b_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_a9b_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9b_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9b_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9b_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9b_ .cluster-label,#chatgpt-mermaid-_r_a9b_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9b_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9b_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9b_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_a9b_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9b_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_a9b_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9b_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9b_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_a9b_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_a9b_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_a9b_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_a9b_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_a9b_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_a9b_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_a9b_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9b_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9b_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9b_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9b_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9b_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9b_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9b_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9b_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9b_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9b_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}IdleRequestSubmittedPermissionCheckProcessingPermissionDeniedStreamingCompletedFailedCancelledRetryAvailableFeedbackAllowedNot allowed
3.4 Required behaviour
- The user initiates the request.
- Context access is limited to what is necessary for that request.
- The assistant must not silently access private content from unrelated pillars.
- The user can cancel generation.
- A failed response must not be presented as completed.
- AI output must be distinguishable from user-authored content.
- The user remains responsible for deciding whether to use the output.
- The system must not send messages, publish posts or change profile settings without an explicit user action and appropriate confirmation.
4. Conversational assistance
Feature ID: PIK-AI-CON-001

Purpose: allow users to communicate with Pik AI in ordinary language to ask questions, request explanations and organise tasks.
4.1 Subfeature decomposition
Subfeature ID	Subfeature	Microfeatures
PIK-AI-CON-001-SF-001	Natural-language input	Text, punctuation, multilingual input
PIK-AI-CON-001-SF-002	Intent understanding	Identify request type and ambiguity
PIK-AI-CON-001-SF-003	Context clarification	Ask for missing details
PIK-AI-CON-001-SF-004	Response generation	Answer, explain, summarise
PIK-AI-CON-001-SF-005	Multi-turn continuity	Maintain relevant conversation context
PIK-AI-CON-001-SF-006	Context boundaries	Separate unrelated conversations
PIK-AI-CON-001-SF-007	Language support	Supported-language selection and response
PIK-AI-CON-001-SF-008	Uncertainty handling	Express uncertainty and limitations
PIK-AI-CON-001-SF-009	Conversation feedback	Correct, retry and rate response
4.2 Conversational use cases
- Explain a Pik feature.
- Explain profile settings.
- Help write a profile description.
- Suggest conversation topics.
- Explain a shared plan.
- Help organise a trip itinerary.
- Generate a learning schedule.
- Explain how a recommendation was selected.
- Help understand privacy settings.
- Summarise user-selected information.
- Help navigate a workflow.
- Explain why a particular action is unavailable.
4.3 Required safeguards
- Do not pretend to know information unavailable to the system.
- Ask for clarification when necessary.
- Do not invent external availability, prices, ratings or facts.
- Distinguish facts from suggestions.
- Do not diagnose mental or physical health conditions.
- Do not claim to know another user's intentions.
- Do not claim that a connection is successful, romantic or exclusive based on behavioural signals.
- Do not reveal another user's private information.
- Do not use a conversational tone to disguise a consequential automated decision.
5. AI writing and communication assistance
Feature ID: PIK-AI-WRI-001

Purpose: help users express their own thoughts more clearly while preserving their authorship and intent.
5.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-AI-WRI-001-SF-001	Profile writing	Bio, interests, introductions
PIK-AI-WRI-001-SF-002	Message drafting	Greeting, invitation, clarification
PIK-AI-WRI-001-SF-003	Message rewriting	Clarity, grammar, tone
PIK-AI-WRI-001-SF-004	Tone adjustment	Friendly, formal, concise, warm
PIK-AI-WRI-001-SF-005	Translation	Translate user-selected text
PIK-AI-WRI-001-SF-006	Summarisation	Summarise selected user-provided text
PIK-AI-WRI-001-SF-007	Writing explanation	Explain proposed changes
PIK-AI-WRI-001-SF-008	User approval	Edit, accept, reject, copy
5.2 Workflow
1. User opens writing assistance.
2. User supplies text or explicitly selects permitted content.
3. User selects a writing objective.
4. AI generates a draft.
5. User reviews the draft.
6. User edits, copies or discards it.
7. If the user wishes to send or publish it, the ordinary Chat or Social workflow handles that action.
5.3 Prohibited behaviour
- Automatically sending an AI-written message.
- Pretending the AI response was independently written by the user.
- Impersonating another user.
- Manipulating another person into a response.
- Generating deceptive emotional claims.
- Encouraging harassment, coercion or unwanted contact.
- Generating personalised pressure tactics.
- Using private messages as training material without separately approved, explicit permission and appropriate safeguards.
6. Profile intelligence
Feature ID: PIK-AI-PRO-001

Purpose: help users create clearer and more informative profiles using information they intentionally provide.
6.1 Subfeature decomposition
Subfeature ID	Subfeature	Microfeatures
PIK-AI-PRO-001-SF-001	Profile completeness review	Missing-field identification
PIK-AI-PRO-001-SF-002	Profile writing assistance	Draft and rewrite
PIK-AI-PRO-001-SF-003	Interest organisation	Group declared interests
PIK-AI-PRO-001-SF-004	Profile clarity review	Identify vague or unclear descriptions
PIK-AI-PRO-001-SF-005	Profile consistency check	Identify user-provided contradictions
PIK-AI-PRO-001-SF-006	Profile level explanation	Explain completeness and evidence requirements
PIK-AI-PRO-001-SF-007	Profile improvement suggestions	Optional suggestions
PIK-AI-PRO-001-SF-008	User approval	Accept or reject each change
6.2 Profile intelligence inputs
Permitted inputs:
- User-entered profile information.
- User-declared interests.
- Explicitly selected profile fields.
- User-selected photographs, where relevant to an approved image-quality function.
- User-selected profile preferences.
Excluded default inputs:
- Private messages.
- Unrelated social activity.
- Hidden location history.
- Other people's private content.
- Inferred religion, caste, ethnicity, sexual orientation or health.
- Facial personality analysis.
- Assumed honesty, loyalty or romantic intent.
6.3 Profile completeness versus verification
These must remain separate concepts.
Concept	Meaning
Profile completeness	How much of the requested profile information is provided
Profile richness	Breadth and detail of voluntarily supplied information
Identity verification	Whether an approved verification process was completed
Photo verification	Whether the required photo-check procedure was completed
Profile consistency	Whether selected profile fields contain detectable contradictions
Honesty	A personal characteristic that Pik cannot reliably establish from profile completeness
A complete profile is not necessarily truthful. A verified identity does not establish honesty, compatibility or good intentions.
6.4 Profile-level rules
If Pik uses profile levels:
- The level should represent profile completeness or approved verification progress.
- The level must not represent a person's worth.
- A higher level must not be described as proof of honesty.
- Users should understand what contributes to the level.
- Users should be able to control optional profile information.
- A user who chooses privacy should not be unfairly characterised as suspicious.
7. Questionnaire intelligence
Feature ID: PIK-AI-QUE-001

Purpose: make questionnaires clearer, more adaptive and less repetitive while preserving valid measurement and user choice.
7.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-AI-QUE-001-SF-001	Question selection	Select approved question
PIK-AI-QUE-001-SF-002	Adaptive sequencing	Select eligible next question
PIK-AI-QUE-001-SF-003	Contextual follow-up	Offer relevant follow-up
PIK-AI-QUE-001-SF-004	Answer clarification	Allow user to explain
PIK-AI-QUE-001-SF-005	Skip and defer	Skip, defer or exit
PIK-AI-QUE-001-SF-006	Question explanation	Explain why a question appears
PIK-AI-QUE-001-SF-007	Response editing	Correct an earlier response
PIK-AI-QUE-001-SF-008	Preference evolution	Allow voluntary updates
PIK-AI-QUE-001-SF-009	Measurement validation	Check approved questionnaire logic
7.2 Adaptive questionnaire workflow
#chatgpt-mermaid-_r_a9c_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9c_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9c_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9c_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9c_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9c_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9c_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9c_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9c_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9c_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9c_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9c_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9c_ p{margin:0;}#chatgpt-mermaid-_r_a9c_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_a9c_ .label text,#chatgpt-mermaid-_r_a9c_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ .node rect,#chatgpt-mermaid-_r_a9c_ .node circle,#chatgpt-mermaid-_r_a9c_ .node ellipse,#chatgpt-mermaid-_r_a9c_ .node polygon,#chatgpt-mermaid-_r_a9c_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ .rough-node .label text,#chatgpt-mermaid-_r_a9c_ .node .label text,#chatgpt-mermaid-_r_a9c_ .image-shape .label,#chatgpt-mermaid-_r_a9c_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_a9c_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ .rough-node .label,#chatgpt-mermaid-_r_a9c_ .node .label,#chatgpt-mermaid-_r_a9c_ .image-shape .label,#chatgpt-mermaid-_r_a9c_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_a9c_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_a9c_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9c_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9c_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_a9c_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9c_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9c_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9c_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_a9c_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_a9c_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9c_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_a9c_ .icon-shape,#chatgpt-mermaid-_r_a9c_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9c_ .icon-shape p,#chatgpt-mermaid-_r_a9c_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_a9c_ .icon-shape .label rect,#chatgpt-mermaid-_r_a9c_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9c_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_a9c_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_a9c_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9c_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9c_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9c_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9c_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9c_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9c_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9c_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9c_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9c_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9c_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9c_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_a9c_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_a9c_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ .node rect,#chatgpt-mermaid-_r_a9c_ .node circle,#chatgpt-mermaid-_r_a9c_ .node ellipse,#chatgpt-mermaid-_r_a9c_ .node polygon,#chatgpt-mermaid-_r_a9c_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9c_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_a9c_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_a9c_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_a9c_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9c_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Start QuestionnaireLoad Approved QuestionsPresent QuestionUser RespondsResponse Valid?Explain or Request ClarificationApply Approved BranchingRulesMore Questions?Select Next Eligible QuestionSummarise User ResponsesUser ReviewsSave With PermissionNoYesYesNo
7.3 AI versus deterministic responsibility
Deterministic rules
- Required-field validation.
- Skip logic.
- Question eligibility.
- Response-format validation.
- Approved questionnaire scoring.
- Consent checks.
- Branching based on explicit answers.
Potential AI assistance
- Explain a question in simpler language.
- Identify ambiguity in a free-text answer.
- Suggest a clarifying follow-up.
- Translate a question.
- Summarise the user's own responses.
Explicit user control
- Whether to answer.
- Whether to provide optional sensitive information.
- Whether to revise an answer.
- Whether to display a response on a profile.
- Whether to use the response for a specified purpose.
AI must not invent questionnaire scores or transform unvalidated free-text responses into scientifically meaningful psychological measurements.
8. Discovery and connection assistance
Feature ID: PIK-AI-DIS-001

Purpose: help users understand discovery controls and make better use of available filters without replacing Pik Pulse's ranking responsibility.
8.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-AI-DIS-001-SF-001	Filter explanation	Explain available filters
PIK-AI-DIS-001-SF-002	Preference clarification	Help articulate preferences
PIK-AI-DIS-001-SF-003	Discovery guidance	Explain discovery options
PIK-AI-DIS-001-SF-004	Result explanation	Explain permitted recommendation factors
PIK-AI-DIS-001-SF-005	Preference editing	Suggest optional filter changes
PIK-AI-DIS-001-SF-006	Compatibility explanation	Explain limitations of compatibility indicators
8.2 Boundary with Pik Pulse
Pik AI may explain how to adjust discovery preferences. It does not own the people-ranking engine.

It must not:
- Claim that two people are destined for each other.
- Guarantee compatibility.
- Predict attraction or love.
- Infer sexual interest.
- infer loyalty or honesty.
- Claim to know another user's intentions.
- Recommend someone based on private information the user is not permitted to access.
9. Conversation assistance
Feature ID: PIK-AI-CHA-001

Purpose: support users during communication while maintaining their authorship and control.
9.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-AI-CHA-001-SF-001	Topic suggestions	Suggested conversation subjects
PIK-AI-CHA-001-SF-002	Mutual-interest prompts	Shared declared-interest prompts
PIK-AI-CHA-001-SF-003	Public-trend prompts	Eligible public trend suggestions
PIK-AI-CHA-001-SF-004	Reply drafting	Optional response draft
PIK-AI-CHA-001-SF-005	Tone assistance	Rewrite and clarity suggestions
PIK-AI-CHA-001-SF-006	Translation assistance	User-selected text translation
PIK-AI-CHA-001-SF-007	Conversation summary	Summarise explicitly selected content, if permitted
PIK-AI-CHA-001-SF-008	Context permission	Select or withhold conversation context
PIK-AI-CHA-001-SF-009	User review	Edit, copy or discard
9.2 Topic recommendation rules
Default eligible sources:
- Mutual declared interests.
- Shared activities.
- User-selected topics.
- Public trends.
- Explicitly provided context.
- Previously saved conversation prompts, where the user has enabled this feature.
Private messages must not be covertly inspected to generate topic recommendations.
9.3 Communication analytics boundary
Pik AI may explain descriptive information if users explicitly request an approved summary.

Permitted examples:
- A user-selected summary of message counts.
- A description of their own communication activity.
- A user-selected date range.
- A count of unanswered messages, clearly presented as a count.
Prohibited interpretations:
- "This person loves you."
- "They are losing interest."
- "They are cheating."
- "They are ignoring you deliberately."
- "They are emotionally unavailable."
- "Your relationship is failing."
Message counts, read receipts, reply delays, online presence and communication frequency do not establish internal emotional states.
10. Connection guidance
Feature ID: PIK-AI-CON-001

Purpose: explain Pik's connection workflows and help users navigate voluntary relationship progression.

Potential assistance:
- Explain friendship and dating options.
- Explain connection requests.
- Explain mutual confirmation.
- Explain connection milestones.
- Help users write a respectful invitation.
- Explain how to pause or end a connection.
- Explain privacy controls.
- Explain the distinction between following and connecting.
Pik AI must not assign a relationship label, infer exclusivity or determine whether two users are in love.
11. Explore and Grow assistance
Feature IDs: PIK-AI-EXP-001, PIK-AI-GRO-001
11.1 Explore assistance
- Suggest a draft itinerary.
- Organise a user-selected destination list.
- Compare user-selected activity options.
- Draft a shared activity invitation.
- Help organise a budget estimate.
- Suggest alternatives based on explicit preferences.
- Explain sourced venue information.
- Identify missing information in a proposed plan.
11.2 Grow assistance
- Help define a personal goal.
- Convert a user-defined goal into smaller tasks.
- Draft a learning schedule.
- Organise a user-selected routine.
- Summarise user-entered progress.
- Suggest non-clinical learning resources.
- Help revise an unrealistic schedule.
- Explain available reminder controls.
11.3 Restrictions
- No medical diagnosis.
- No psychological diagnosis.
- No treatment recommendation.
- No body-shaming.
- No guaranteed fitness results.
- No inference of personal worth from goal completion.
- No coercive reminders.
- No unapproved access to private journals or sensitive records.
12. AI context, memory and permission management
Feature ID: PIK-AI-CTX-001

This module is central because Pik AI may operate across multiple pillars.
12.1 Context categories
Context ID	Context type	Default treatment
PIK-AI-CTX-001	Current user request	Available for the current request
PIK-AI-CTX-002	User-selected profile fields	Only when relevant and authorised
PIK-AI-CTX-003	User-declared interests	Only for approved purposes
PIK-AI-CTX-004	User-selected conversation	Only after explicit selection and permission
PIK-AI-CTX-005	Shared plan details	Only for an authorised planning request
PIK-AI-CTX-006	Personal Grow records	Explicit, purpose-specific access
PIK-AI-CTX-007	Private journal	Excluded by default
PIK-AI-CTX-008	Other users' private data	Excluded unless a valid, narrowly scoped shared permission exists
PIK-AI-CTX-009	Public trend information	Subject to source and safety rules
PIK-AI-CTX-010	Retained AI context	Requires a separately defined and user-controlled policy
12.2 Permission features
- Display the information selected for an AI request.
- Explain why context is requested.
- Allow context removal.
- Allow the user to continue without optional context.
- Restrict context to the current task.
- Display whether a response uses external information.
- Provide retained-context controls if persistent AI memory is approved.
- Support deletion and retention policies.
- Prevent context leakage across users or accounts.
12.3 Context state model
#chatgpt-mermaid-_r_a9d_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9d_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9d_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9d_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9d_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9d_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9d_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9d_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9d_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9d_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9d_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9d_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9d_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9d_ p{margin:0;}#chatgpt-mermaid-_r_a9d_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9d_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9d_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9d_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9d_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_a9d_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_a9d_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_a9d_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_a9d_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9d_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9d_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_a9d_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_a9d_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9d_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9d_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9d_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_a9d_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9d_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9d_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_a9d_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_a9d_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9d_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9d_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9d_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9d_ .cluster-label,#chatgpt-mermaid-_r_a9d_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9d_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9d_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9d_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_a9d_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9d_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_a9d_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9d_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9d_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_a9d_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_a9d_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_a9d_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_a9d_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_a9d_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_a9d_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_a9d_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9d_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9d_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9d_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9d_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9d_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9d_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9d_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9d_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9d_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9d_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}NotSelectedRequestedUserReviewApprovedDeclinedInUseCompletedExpiredRevokedUser grants accessUser declines
The system must not treat prior permission for one purpose as blanket permission for future requests.
13. AI safety, output validation and transparency
Feature IDs: PIK-AI-SAF-001, PIK-AI-GOV-001
13.1 Output validation pipeline
Every generated response should pass through an appropriate validation pipeline.
1. Validate the user's request.
2. Check the permitted context.
3. Apply the relevant product policy.
4. Generate a candidate response.
5. Check for prohibited or unsafe output.
6. Validate structured outputs and references where applicable.
7. Apply domain-specific restrictions.
8. Present the response with relevant limitations.
9. Record only approved operational information.
10. Provide a feedback and reporting route.
13.2 AI safety subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-AI-SAF-001-SF-001	Request classification	Identify request category
PIK-AI-SAF-001-SF-002	Permission validation	Check context access
PIK-AI-SAF-001-SF-003	Sensitive content handling	Restrict prohibited processing
PIK-AI-SAF-001-SF-004	Output validation	Detect disallowed outputs
PIK-AI-SAF-001-SF-005	Hallucination handling	Express uncertainty
PIK-AI-SAF-001-SF-006	Domain restriction	Enforce product boundaries
PIK-AI-SAF-001-SF-007	Refusal handling	Explain limitations
PIK-AI-SAF-001-SF-008	Human escalation	Route suitable issues to support
PIK-AI-SAF-001-SF-009	Safety feedback	Receive user reports
13.3 AI transparency
Users should be able to understand:
- When content was generated by AI.
- What information was used, at an appropriate level.
- Whether an answer uses external sources.
- Whether a recommendation is generated, ranked or manually selected.
- What the system cannot determine.
- Whether the AI action is reversible.
- How to correct an inaccurate result.
- How to disable optional AI assistance.
13.4 AI-specific failure states
Failure ID	Scenario	Required response
PIK-AI-FAIL-001	Model unavailable	Show service unavailable
PIK-AI-FAIL-002	Request timeout	Offer retry
PIK-AI-FAIL-003	Context permission denied	Continue without context or stop
PIK-AI-FAIL-004	Unsupported language	Explain supported alternatives
PIK-AI-FAIL-005	Ambiguous request	Ask a clarifying question
PIK-AI-FAIL-006	Unverified factual claim	Express uncertainty or omit claim
PIK-AI-FAIL-007	Unsafe output detected	Block or safely transform response
PIK-AI-FAIL-008	External provider failure	Distinguish unavailable data from model output
PIK-AI-FAIL-009	Invalid structured response	Reject or safely recover
PIK-AI-FAIL-010	Context leakage detected	Stop processing and initiate security review
PIK-AI-FAIL-011	Duplicate request	Prevent duplicate unintended action
PIK-AI-FAIL-012	User cancels	Stop generation where technically possible
Part B — Pik Pulse complete decomposition
14. Pik Pulse architecture
Pik Pulse is the platform's recommendation and discovery intelligence pillar.

It helps determine which eligible content, people, activities and experiences should be surfaced to a user.

It does not own the underlying product permissions, identity verification or moderation policies.
14.1 Main modules
Module ID	Module	Responsibility
PIK-PUL-MOD-001	Recommendation Infrastructure	Shared recommendation services
PIK-PUL-MOD-002	People Recommendations	Eligible people discovery
PIK-PUL-MOD-003	Content Recommendations	Social content discovery
PIK-PUL-MOD-004	Interest Intelligence	User-declared interest matching
PIK-PUL-MOD-005	Compatibility Signals	Limited, explainable preference overlap
PIK-PUL-MOD-006	Activity Recommendations	Explore suggestions
PIK-PUL-MOD-007	Community Recommendations	Group and community discovery
PIK-PUL-MOD-008	Trend Detection	Public trend identification
PIK-PUL-MOD-009	Feed Ranking	Eligible content ordering
PIK-PUL-MOD-010	Discovery Ranking	Eligible people ordering
PIK-PUL-MOD-011	Feedback and Preference Learning	User-controlled relevance improvement
PIK-PUL-MOD-012	Ranking Controls	User ranking preferences
PIK-PUL-MOD-013	Diversity and Relevance	Recommendation quality balancing
PIK-PUL-MOD-014	Sponsored Recommendation Management	Clearly labelled paid placements
PIK-PUL-MOD-015	Recommendation Explainability	Explanation of ranking factors
PIK-PUL-MOD-016	Recommendation Quality Monitoring	Performance and fairness monitoring
15. Recommendation infrastructure
Feature ID: PIK-PUL-REC-001

Purpose: provide reusable recommendation services to the other pillars.
15.1 Recommendation pipeline
#chatgpt-mermaid-_r_a9e_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9e_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9e_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9e_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9e_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9e_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9e_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9e_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9e_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9e_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9e_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9e_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9e_ p{margin:0;}#chatgpt-mermaid-_r_a9e_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_a9e_ .label text,#chatgpt-mermaid-_r_a9e_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ .node rect,#chatgpt-mermaid-_r_a9e_ .node circle,#chatgpt-mermaid-_r_a9e_ .node ellipse,#chatgpt-mermaid-_r_a9e_ .node polygon,#chatgpt-mermaid-_r_a9e_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ .rough-node .label text,#chatgpt-mermaid-_r_a9e_ .node .label text,#chatgpt-mermaid-_r_a9e_ .image-shape .label,#chatgpt-mermaid-_r_a9e_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_a9e_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ .rough-node .label,#chatgpt-mermaid-_r_a9e_ .node .label,#chatgpt-mermaid-_r_a9e_ .image-shape .label,#chatgpt-mermaid-_r_a9e_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_a9e_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_a9e_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9e_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9e_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_a9e_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9e_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9e_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9e_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_a9e_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_a9e_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9e_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_a9e_ .icon-shape,#chatgpt-mermaid-_r_a9e_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9e_ .icon-shape p,#chatgpt-mermaid-_r_a9e_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_a9e_ .icon-shape .label rect,#chatgpt-mermaid-_r_a9e_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9e_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_a9e_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_a9e_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9e_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9e_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9e_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9e_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9e_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9e_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9e_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9e_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9e_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9e_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9e_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_a9e_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_a9e_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ .node rect,#chatgpt-mermaid-_r_a9e_ .node circle,#chatgpt-mermaid-_r_a9e_ .node ellipse,#chatgpt-mermaid-_r_a9e_ .node polygon,#chatgpt-mermaid-_r_a9e_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9e_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_a9e_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_a9e_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_a9e_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9e_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User Opens a DiscoverySurfaceIdentify RecommendationContextRetrieve Permitted InputsApply Eligibility RulesGenerate Candidate SetApply User FiltersApply Safety RestrictionsRank Eligible CandidatesApply Diversity and QualityControlsPresent RecommendationsExplain and Provide ControlsReceive Explicit FeedbackUpdate Permitted Preferences
15.2 Pipeline stages
Stage	Responsibility	Primary method
Context identification	Identify the surface and user intent	Deterministic
Input retrieval	Retrieve permitted preferences	Deterministic
Eligibility	Apply age, privacy, block and availability rules	Deterministic
Candidate generation	Find potential candidates	Rules, search or ML
User filtering	Apply selected constraints	Deterministic
Safety restrictions	Remove ineligible results	Deterministic and approved Trust signals
Ranking	Estimate relevance	Rules and/or ML
Diversity	Avoid overly repetitive results	Rules and/or ML
Presentation	Display results	Deterministic
Explanation	Describe permitted ranking factors	Rules and controlled generation
Feedback	Record explicit user response	Deterministic
Personalisation update	Update approved preferences	Rules and/or ML
Important: a recommendation system should not use an AI model merely because one is available. Deterministic eligibility and safety checks must remain authoritative.
16. People recommendations
Feature ID: PIK-PUL-PPL-001

Purpose: surface potentially relevant people in Discover based on user-selected connection intentions and permitted preference information.
16.1 Subfeature decomposition
Subfeature ID	Subfeature	Microfeatures
PIK-PUL-PPL-001-SF-001	Candidate retrieval	Retrieve eligible profiles
PIK-PUL-PPL-001-SF-002	Age eligibility	Apply approved age restrictions
PIK-PUL-PPL-001-SF-003	Intent matching	Apply selected friendship or dating intent
PIK-PUL-PPL-001-SF-004	Interest overlap	Compare declared interests
PIK-PUL-PPL-001-SF-005	Preference matching	Apply explicit filters
PIK-PUL-PPL-001-SF-006	Distance filtering	Apply user-selected distance
PIK-PUL-PPL-001-SF-007	Profile completeness signals	Use only as clearly defined information availability
PIK-PUL-PPL-001-SF-008	Ranking	Order eligible profiles
PIK-PUL-PPL-001-SF-009	Diversity	Avoid repetitive candidate sets
PIK-PUL-PPL-001-SF-010	Result explanation	Explain selected ranking factors
PIK-PUL-PPL-001-SF-011	User feedback	Not interested, hide, refine
PIK-PUL-PPL-001-SF-012	Candidate exclusion	Block, dismiss, eligibility removal
16.2 Permitted people-ranking inputs
- User-declared interests.
- Explicit connection intentions.
- User-selected age range, subject to policy.
- User-selected location and distance.
- Explicitly selected language preferences.
- User-selected activity interests.
- Approved availability preferences, if users choose to provide them.
- Profile information intentionally made visible.
- Explicit feedback on recommendations.
- Eligibility and safety restrictions.
16.3 Restricted or prohibited ranking inputs
- Inferred religion or caste.
- Inferred ethnicity.
- Inferred sexual orientation.
- Inferred health status.
- Facial attractiveness scoring.
- Personality inferred from photographs.
- Private chat contents.
- Hidden location histories.
- Inferred income or social status.
- Assumed sexual interest.
- Inferred loneliness or emotional vulnerability.
- Inferred likelihood of being romantically interested in another user.
- Relationship status not explicitly declared and permitted for that purpose.
- Communication frequency as proof of attraction.
- A person's vulnerability as a commercial or engagement opportunity.
16.4 Compatibility indicators
If Pik uses compatibility indicators, they must represent limited, explainable overlap between selected preferences.

For example:
- Shared declared interests.
- Similar activity preferences.
- Compatible selected distance constraints.
- Overlapping stated language preferences.
- Similar selected plans or intentions.
They must not be presented as:
- A probability of love.
- A guarantee of friendship.
- A prediction of relationship success.
- A measure of emotional compatibility.
- A measure of loyalty.
- A measure of long-term commitment.
A numerical compatibility score should not be introduced without separate scientific validation, clear construct definition and specialist review.
17. Content recommendations
Feature ID: PIK-PUL-CNT-001

Purpose: help users discover eligible Social content relevant to their declared interests and chosen feed preferences.
17.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-PUL-CNT-001-SF-001	Candidate retrieval	Retrieve eligible content
PIK-PUL-CNT-001-SF-002	Followed-account content	Retrieve permitted followed content
PIK-PUL-CNT-001-SF-003	Interest-based content	Match declared interests
PIK-PUL-CNT-001-SF-004	Topic-based discovery	Apply selected topics
PIK-PUL-CNT-001-SF-005	Ranking	Order eligible posts
PIK-PUL-CNT-001-SF-006	Content diversity	Balance repeated topics and sources
PIK-PUL-CNT-001-SF-007	Freshness handling	Apply content recency rules
PIK-PUL-CNT-001-SF-008	User controls	Hide, dismiss, mute topics
PIK-PUL-CNT-001-SF-009	Ranking explanation	Explain eligible factors
PIK-PUL-CNT-001-SF-010	Feedback	Capture explicit relevance feedback
17.2 Content ranking principles
- Safety eligibility precedes relevance ranking.
- Private content is never surfaced to an unauthorised viewer.
- Blocked accounts must not reappear through recommendations.
- A user's chosen feed mode must be respected.
- Paid placements must be labelled.
- Repeated engagement must not be the only ranking objective.
- The system must not use emotional vulnerability to maximise screen time.
- Users should be able to reset or adjust personalisation.
- Content ranking must not imply that a person endorses a topic merely because it appears in their feed.
17.3 Feed modes
Candidate modes:
1. Following feed.
2. Interest-based discovery feed.
3. Community feed.
4. Recent content feed.
5. Personalised feed.
6. Chronological feed, if approved.
Each mode requires a clear explanation and appropriate user controls.
18. Activity and community recommendations
Feature IDs: PIK-PUL-ACT-001, PIK-PUL-COM-001
18.1 Activity recommendations
Potential inputs:
- Selected activity categories.
- Budget.
- Selected location.
- Date and time.
- Accessibility requirements.
- Selected participant count.
- Explicit activity feedback.
The Explore pillar owns the activity data and planning workflow. Pulse provides candidate ranking.
18.2 Community recommendations
Potential inputs:
- Declared interests.
- User-selected topics.
- Community language.
- Public community description.
- Community access rules.
- User-selected discovery filters.
- Explicit feedback.
The system must not infer sensitive personal attributes from group membership or use inferred identity to determine which communities a user is allowed to discover.
18.3 Community ranking restrictions
- Community access restrictions are applied before ranking.
- Private groups must not leak through search suggestions.
- Blocked users and banned users must be handled according to Trust policy.
- Paid promotion must be labelled.
- Membership count must not be presented as evidence of quality.
- A recommendation does not imply endorsement by Pik.
19. Trend detection
Feature ID: PIK-PUL-TRD-001

Purpose: identify emerging topics and popular public content where trend discovery adds user value.
19.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-PUL-TRD-001-SF-001	Public signal collection	Collect eligible public signals
PIK-PUL-TRD-001-SF-002	Topic grouping	Group similar public topics
PIK-PUL-TRD-001-SF-003	Trend detection	Identify changes over time
PIK-PUL-TRD-001-SF-004	Trend validation	Check signal quality
PIK-PUL-TRD-001-SF-005	Trend presentation	Display topics and context
PIK-PUL-TRD-001-SF-006	Regional relevance	Apply eligible region settings
PIK-PUL-TRD-001-SF-007	Trend dismissal	Allow user dismissal
PIK-PUL-TRD-001-SF-008	Abuse detection handoff	Refer suspicious manipulation signals to Trust
19.2 Trend-detection methods
Potential approaches:
- Deterministic frequency thresholds.
- Time-series anomaly detection.
- Topic clustering.
- Natural-language classification.
- Duplicate-content detection.
- Human editorial review for high-impact trends.
19.3 Trend safeguards
- Do not expose private group activity.
- Do not identify individuals from aggregated trend signals.
- Do not label a topic as popular without adequate evidence.
- Distinguish organic trends from sponsored trends.
- Avoid presenting manipulated activity as genuine public interest.
- Provide an appropriate date or freshness context.
- Apply moderation and safety restrictions.
- Do not infer an individual's beliefs from their interaction with a trend.
20. Recommendation feedback and preference learning
Feature ID: PIK-PUL-FBK-001

Purpose: improve relevance through explicit feedback and permitted user behaviour.
20.1 Feedback options
- Relevant.
- Not relevant.
- Show less like this.
- Show more like this.
- Hide this source.
- Mute this topic.
- Incorrect information.
- Report unsafe content.
- Reset recommendations.
- Change preference.
- Disable optional personalisation.
20.2 Feedback processing
Feedback	Proposed processing
Explicitly selected interest	Update permitted preference
"Show less"	Reduce eligible similar candidates
"Not interested"	Dismiss or suppress candidate
Block	Apply Trust restriction
Report	Route to Trust review
Incorrect information	Flag source or content
Reset recommendations	Reset applicable personalisation state
Disable personalisation	Apply supported non-personalised mode
20.3 Restrictions
- A single click must not be treated as a permanent psychological preference.
- A dismissal must not be interpreted as a sensitive personal characteristic.
- Feedback from one context must not automatically change all other contexts.
- A user's interaction history must not become an unrestricted cross-pillar surveillance record.
21. Ranking controls and explainability
Feature IDs: PIK-PUL-CTL-001, PIK-PUL-EXP-001
21.1 User controls
- Choose feed mode.
- Select topics.
- Mute topics.
- Dismiss content.
- Hide sources.
- Adjust discovery filters.
- Reset eligible recommendation history.
- Disable optional personalisation where supported.
- View why a recommendation appeared.
- Identify sponsored recommendations.
21.2 Ranking explanations
Appropriate explanations:
- "Suggested because you selected hiking."
- "This community discusses topics you follow."
- "These profiles share interests you selected."
- "This event matches your chosen location and date."
- "This content is from an account you follow."
Inappropriate explanations:
- "We know you are lonely."
- "You are likely to fall in love with this person."
- "This person is emotionally available."
- "You seem vulnerable today."
- "Your behaviour indicates that you are attracted to this person."
21.3 Recommendation quality metrics
- Eligible candidate rate.
- Explicit relevance feedback.
- User-selected result rate.
- Dismissal rate.
- Repeated-content rate.
- Recommendation diversity.
- Incorrect-result reports.
- Safety removal rate.
- Sponsored versus organic distribution.
- User preference-control usage.
- Recommendation reset and opt-out rates.
Engagement time, likes and clicks are not sufficient measures of recommendation quality.
Part C — Pik Trust complete decomposition
22. Pik Trust architecture
Pik Trust is the platform-wide safety, privacy, security and integrity pillar.

Its responsibility extends beyond content moderation. It must protect:
- Users and their personal information.
- Accounts and identity credentials.
- Conversations and shared content.
- Discovery and connection workflows.
- Communities and public spaces.
- External integrations.
- Recommendation integrity.
- AI interactions.
- Platform operations and administration.
22.1 Main modules
Module ID	Module	Responsibility
PIK-TRU-MOD-001	Trust Policy Management	Safety policy and enforcement rules
PIK-TRU-MOD-002	Identity and Verification	Approved verification workflows
PIK-TRU-MOD-003	Account Safety	Account protection
PIK-TRU-MOD-004	Fraud Intelligence	Suspicious activity and fraud-risk signals
PIK-TRU-MOD-005	Spam and Abuse Detection	Spam and coordinated abuse
PIK-TRU-MOD-006	Content Moderation	Content policy enforcement
PIK-TRU-MOD-007	User Reporting	Report intake and tracking
PIK-TRU-MOD-008	Blocking and Restriction	User-controlled safety restrictions
PIK-TRU-MOD-009	Privacy Management	User data controls
PIK-TRU-MOD-010	Consent Management	Consent capture and withdrawal
PIK-TRU-MOD-011	Security Monitoring	Platform security monitoring
PIK-TRU-MOD-012	Risk and Abuse Signals	Risk identification
PIK-TRU-MOD-013	Moderation Operations	Human review tools
PIK-TRU-MOD-014	Appeals and Disputes	Review and appeal processes
PIK-TRU-MOD-015	Safety Notifications	User-facing safety communication
PIK-TRU-MOD-016	Safety Centre	Safety information and controls
PIK-TRU-MOD-017	Transparency and Audit	Action records and explanations
PIK-TRU-MOD-018	Trust Analytics	Safety performance monitoring
PIK-TRU-MOD-019	Emergency and Escalation Guidance	Appropriate safety guidance and external escalation information
PIK-TRU-MOD-020	Platform Integrity	Detect abuse of Pik systems and policies
23. Trust policy management
Feature ID: PIK-TRU-POL-001

Purpose: maintain the policies that govern acceptable behaviour, platform restrictions, content moderation and safety enforcement.
23.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-TRU-POL-001-SF-001	Policy catalogue	Policy listing and categorisation
PIK-TRU-POL-001-SF-002	Policy definitions	Rule and scope definition
PIK-TRU-POL-001-SF-003	Policy versioning	Version history
PIK-TRU-POL-001-SF-004	Policy applicability	User, content and feature applicability
PIK-TRU-POL-001-SF-005	Enforcement mapping	Map violations to actions
PIK-TRU-POL-001-SF-006	Policy communication	User-facing explanations
PIK-TRU-POL-001-SF-007	Policy review	Scheduled and incident-driven review
PIK-TRU-POL-001-SF-008	Policy audit	Record changes and approvals
23.2 Policy categories
- Account authenticity.
- Impersonation.
- Harassment and bullying.
- Threats and intimidation.
- Unwanted contact.
- Sexual harassment.
- Exploitation and coercion.
- Scam and fraud activity.
- Spam and manipulation.
- Content safety.
- Privacy violations.
- Non-consensual sharing.
- Child safety and age eligibility.
- Community conduct.
- Intellectual property and media rights.
- Platform manipulation.
- AI misuse.
- Security abuse.
23.3 Policy enforcement principles
- Policies must be documented.
- Enforcement must be proportionate.
- Severe actions require appropriate review.
- Users must receive meaningful explanations where safe and legally permissible.
- Appeals must be available for eligible actions.
- Moderation records must be protected.
- Policies must be reviewed for regional and legal differences.
- Commercial interests must not override user safety.
24. Identity and verification intelligence
Feature ID: PIK-TRU-IDV-001

Purpose: support approved identity and authenticity checks without overstating what verification proves.
24.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-TRU-IDV-001-SF-001	Verification entry	Explain available verification
PIK-TRU-IDV-001-SF-002	Verification consent	Obtain explicit consent
PIK-TRU-IDV-001-SF-003	Verification submission	Submit eligible information
PIK-TRU-IDV-001-SF-004	Verification provider handoff	Send to approved provider
PIK-TRU-IDV-001-SF-005	Verification result	Pending, successful, failed
PIK-TRU-IDV-001-SF-006	Verification status	Display status
PIK-TRU-IDV-001-SF-007	Verification expiry	Reverification where required
PIK-TRU-IDV-001-SF-008	Verification appeal	Review eligible failures
PIK-TRU-IDV-001-SF-009	Verification data deletion	Apply retention rules
24.2 Verification status model
#chatgpt-mermaid-_r_a9f_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9f_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9f_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9f_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9f_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9f_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9f_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9f_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9f_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9f_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9f_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9f_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9f_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9f_ p{margin:0;}#chatgpt-mermaid-_r_a9f_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9f_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9f_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9f_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9f_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_a9f_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_a9f_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_a9f_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_a9f_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9f_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_a9f_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_a9f_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_a9f_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9f_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9f_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9f_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_a9f_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9f_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9f_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_a9f_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_a9f_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9f_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9f_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9f_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9f_ .cluster-label,#chatgpt-mermaid-_r_a9f_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9f_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9f_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9f_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_a9f_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9f_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_a9f_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_a9f_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9f_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_a9f_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_a9f_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_a9f_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_a9f_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_a9f_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_a9f_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_a9f_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9f_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9f_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9f_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9f_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9f_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9f_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9f_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9f_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9f_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9f_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}NotStartedConsentRequestedSubmittedPendingVerifiedFailedNeedsReviewAppealRequestedExpiredUser agreesUser declines
24.3 Verification limitations
Verification may support confidence in a narrowly defined claim, such as completion of an approved identity-check process.

It does not prove:
- Honesty.
- Good intentions.
- Financial reliability.
- Romantic suitability.
- Emotional availability.
- Safety in every interaction.
- Absence of criminal history.
- Truthfulness of all profile content.
Verification badges must explain what was checked and avoid implying more than the evidence supports.
25. Fraud intelligence and suspicious activity detection
Feature ID: PIK-TRU-FRD-001

Purpose: identify and investigate potentially fraudulent or abusive activity.
25.1 Fraud categories
- Impersonation.
- Fake account networks.
- Romance and relationship scams.
- Financial solicitation scams.
- Malicious links.
- Phishing attempts.
- Account takeover.
- Repeated deceptive contact.
- Spam campaigns.
- Coordinated manipulation.
- Misuse of verification.
- Suspicious payment or external-provider references, if payments are later approved.
25.2 Subfeature decomposition
Subfeature ID	Subfeature	Microfeatures
PIK-TRU-FRD-001-SF-001	Signal intake	Receive approved risk signals
PIK-TRU-FRD-001-SF-002	Pattern detection	Identify suspicious patterns
PIK-TRU-FRD-001-SF-003	Duplicate-account signals	Detect potential account duplication
PIK-TRU-FRD-001-SF-004	Impersonation signals	Detect possible identity misuse
PIK-TRU-FRD-001-SF-005	Scam report correlation	Link related reports where permitted
PIK-TRU-FRD-001-SF-006	Link and content risk	Identify potentially malicious content
PIK-TRU-FRD-001-SF-007	Risk classification	Classify signals for review
PIK-TRU-FRD-001-SF-008	Human investigation	Support reviewer investigation
PIK-TRU-FRD-001-SF-009	Restriction recommendation	Recommend proportionate safeguards
PIK-TRU-FRD-001-SF-010	False-positive correction	Allow correction and appeal
25.3 Fraud-detection methods
Method	Possible use	Limitation
Deterministic rules	Rate limits, known malicious links, repeated identical submissions	Can miss new patterns
Statistical anomaly detection	Unusual account activity	Unusual behaviour is not necessarily malicious
Machine-learning classification	Suspicious-content and account-pattern classification	Requires validated training and monitoring
Graph analysis	Potential coordinated account patterns	Shared connections do not prove wrongdoing
Human investigation	Contextual review	Requires training and consistency
User reports	Directly reported concerns	Reports can be incomplete or malicious
25.4 Risk treatment
Risk levels should be used as operational review categories, not as labels of a person's character.

Possible responses:
- Allow.
- Warn.
- Apply temporary friction.
- Require additional verification.
- Limit a specific feature.
- Send for human review.
- Apply a temporary restriction.
- Apply a severe action after appropriate review.
- Escalate an account-security incident.
A risk score must not automatically become a permanent public label.
25.5 Important distinction
Suspicious behaviour is a signal for investigation, not proof of fraud.

The system must support correction, contextual review and appeal.
26. Spam and platform abuse detection
Feature ID: PIK-TRU-SPM-001
26.1 Subfeatures
- Repeated content detection.
- Excessive request detection.
- Unwanted contact pattern detection.
- Automated account activity signals.
- Bulk invitation abuse.
- Fake engagement signals.
- Coordinated content manipulation signals.
- Malicious link detection.
- Community spam detection.
- Report abuse detection.
- Rate-limit enforcement.
- Human review escalation.
26.2 Deterministic controls
Examples:
- Request frequency limits.
- Message submission limits.
- Repeated duplicate-content thresholds.
- Invitation rate limits.
- Account creation restrictions.
- Known malicious domain lists.
- Verification requirement rules.
- Feature-specific cooldowns.
26.3 Machine-learning opportunities
Potential uses:
- Classification of suspicious text.
- Duplicate and near-duplicate content identification.
- Coordinated spam-pattern detection.
- Anomaly identification across eligible platform events.
26.4 Prohibited interpretation
High activity, many friends, frequent posts or rapid replies do not independently prove that an account is a bot or malicious.

Automated systems should consider context, allow legitimate high-volume use cases and provide correction mechanisms.
27. Content moderation
Feature ID: PIK-TRU-MOD-001

Purpose: apply Pik's content and conduct policies across profiles, posts, stories, videos, comments, messages where legally and technically permitted, and communities.
27.1 Moderation subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-TRU-MOD-001-SF-001	Content submission checks	Validate content before publication
PIK-TRU-MOD-001-SF-002	User reporting	Report content or conduct
PIK-TRU-MOD-001-SF-003	Automated content classification	Identify potential policy violations
PIK-TRU-MOD-001-SF-004	Media moderation	Review eligible image and video content
PIK-TRU-MOD-001-SF-005	Text moderation	Review eligible text content
PIK-TRU-MOD-001-SF-006	Human review	Moderator assessment
PIK-TRU-MOD-001-SF-007	Enforcement action	Apply approved action
PIK-TRU-MOD-001-SF-008	User notification	Explain applicable action
PIK-TRU-MOD-001-SF-009	Appeals	Accept and review appeals
PIK-TRU-MOD-001-SF-010	Reinstatement	Restore content or access
PIK-TRU-MOD-001-SF-011	Repeat-violation review	Assess repeated incidents
PIK-TRU-MOD-001-SF-012	Moderation audit	Maintain appropriate action history
27.2 Moderation workflow
#chatgpt-mermaid-_r_a9g_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9g_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9g_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9g_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9g_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9g_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9g_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9g_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9g_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9g_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9g_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9g_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9g_ p{margin:0;}#chatgpt-mermaid-_r_a9g_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_a9g_ .label text,#chatgpt-mermaid-_r_a9g_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ .node rect,#chatgpt-mermaid-_r_a9g_ .node circle,#chatgpt-mermaid-_r_a9g_ .node ellipse,#chatgpt-mermaid-_r_a9g_ .node polygon,#chatgpt-mermaid-_r_a9g_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ .rough-node .label text,#chatgpt-mermaid-_r_a9g_ .node .label text,#chatgpt-mermaid-_r_a9g_ .image-shape .label,#chatgpt-mermaid-_r_a9g_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_a9g_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ .rough-node .label,#chatgpt-mermaid-_r_a9g_ .node .label,#chatgpt-mermaid-_r_a9g_ .image-shape .label,#chatgpt-mermaid-_r_a9g_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_a9g_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_a9g_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9g_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9g_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_a9g_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9g_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9g_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9g_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_a9g_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_a9g_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9g_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_a9g_ .icon-shape,#chatgpt-mermaid-_r_a9g_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9g_ .icon-shape p,#chatgpt-mermaid-_r_a9g_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_a9g_ .icon-shape .label rect,#chatgpt-mermaid-_r_a9g_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9g_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_a9g_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_a9g_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9g_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9g_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9g_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9g_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9g_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9g_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9g_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9g_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9g_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9g_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9g_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_a9g_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_a9g_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ .node rect,#chatgpt-mermaid-_r_a9g_ .node circle,#chatgpt-mermaid-_r_a9g_ .node ellipse,#chatgpt-mermaid-_r_a9g_ .node polygon,#chatgpt-mermaid-_r_a9g_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9g_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_a9g_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_a9g_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_a9g_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9g_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Content or Conduct SignalApply Immediate Safety RulesRequires Review?Allow or Apply DeterministicRestrictionCreate Moderation CaseAutomated TriageHuman Review WhereRequiredPolicy FindingClose or RestoreSelect Proportionate ActionNotify User Where AppropriateAppeal Eligible?Independent Appeal ReviewClose CaseConfirm, Modify or ReverseAudit RecordNoYesNo ViolationViolationYesNo
27.3 Moderation action categories
- No action.
- Content warning.
- Reduce distribution under a documented policy.
- Remove content.
- Disable a specific capability.
- Temporary account restriction.
- Temporary suspension.
- Permanent suspension, subject to required review.
- Refer to specialist or legally required escalation.
27.4 Moderation principles
- A machine-generated classification is not automatically a final finding.
- Enforcement must be proportionate.
- High-impact actions require suitable review.
- Users need understandable notices.
- Appeals should not be reviewed solely by the same automated decision that triggered the action.
- Reviewers need policy guidance and appropriate evidence.
- Moderation records must be access-controlled.
- Legal reporting and preservation obligations require jurisdiction-specific review.
27.5 Private communication boundary
Pik must make a clear distinction between:
1. User-reported messages.
2. Messages that are part of an explicitly submitted safety report.
3. Public content.
4. Private messages not reported by a participant.
Private conversations must not be subject to unrestricted covert analysis simply because Pik operates an AI or Trust system.

Any automated scanning of private communication requires a separately defined privacy, legal, security and product decision. It must not be assumed by this decomposition.
28. User reporting
Feature ID: PIK-TRU-RPT-001
28.1 Report categories
- Fake or impersonation account.
- Harassment.
- Threats.
- Unwanted contact.
- Scam or fraud.
- Spam.
- Inappropriate content.
- Non-consensual media sharing.
- Privacy violation.
- Community misconduct.
- Underage or age-eligibility concern.
- Copyright or content-rights concern.
- Other safety concern.
28.2 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-TRU-RPT-001-SF-001	Report entry	Report action from supported surfaces
PIK-TRU-RPT-001-SF-002	Category selection	Select report reason
PIK-TRU-RPT-001-SF-003	Description	Optional explanation
PIK-TRU-RPT-001-SF-004	Evidence selection	Select relevant content
PIK-TRU-RPT-001-SF-005	Submission	Submit report
PIK-TRU-RPT-001-SF-006	Confirmation	Confirm receipt
PIK-TRU-RPT-001-SF-007	Case tracking	Display permitted status
PIK-TRU-RPT-001-SF-008	Additional information	Request necessary details
PIK-TRU-RPT-001-SF-009	Closure notice	Explain outcome where appropriate
PIK-TRU-RPT-001-SF-010	Report feedback	User feedback on process
28.3 Report lifecycle
Draft → Submitted → Received → Triage → Under Review → Actioned / No Action → Closed

Additional states:
- Needs more information.
- Escalated.
- Duplicate.
- Withdrawn, where policy permits.
- Appeal requested.
28.4 Report privacy
- A reported person should not automatically receive the reporter's identity.
- Report evidence must be access-controlled.
- Report data must be retained only according to an approved policy.
- Report submission must not create a public accusation.
- False reports must be handled carefully without discouraging legitimate reporting.
29. Blocking, muting and restrictions
Feature ID: PIK-TRU-BLK-001

These controls must remain distinct.
Control	Purpose	Typical effect
Block	Stop unwanted interaction	Restrict interaction and visibility according to policy
Mute	Reduce exposure	Hide or suppress selected content or notifications
Restrict	Limit a defined interaction	Apply a specified safety limitation
Unfollow	End content subscription	Stop followed-content delivery
Disconnect	End a mutual connection	Change connection state
Report	Submit a safety concern	Initiate review
Hide	Remove a specific item from personal view	Personal presentation change
29.1 Blocking subfeatures
- Block account.
- Confirm action.
- Apply communication restrictions.
- Apply discovery exclusions.
- Apply visibility restrictions.
- Prevent unwanted reconnection where policy supports it.
- Manage block list.
- Unblock account.
- Explain what changes after blocking.
29.2 Blocking requirements
- Blocking should not require the other user to agree.
- Blocking should not automatically submit a report.
- Blocking should not publicly disclose the reason.
- Blocking should take precedence over recommendations.
- Unblocking should not automatically restore previous connection states.
- Safety restrictions must be enforced across relevant pillars, not only in Chat.
30. Privacy controls and data governance
Feature ID: PIK-TRU-PRI-001

Purpose: give users control over how their information is collected, used, shared, retained and deleted.
30.1 Subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-TRU-PRI-001-SF-001	Privacy centre	Central privacy dashboard
PIK-TRU-PRI-001-SF-002	Profile visibility	Public, limited or private controls
PIK-TRU-PRI-001-SF-003	Content audience	Select content audience
PIK-TRU-PRI-001-SF-004	Location permission	Enable, deny and revoke
PIK-TRU-PRI-001-SF-005	Data-use transparency	Explain data purposes
PIK-TRU-PRI-001-SF-006	Consent management	Capture and withdraw consent
PIK-TRU-PRI-001-SF-007	Data export	Export eligible data
PIK-TRU-PRI-001-SF-008	Data correction	Correct eligible information
PIK-TRU-PRI-001-SF-009	Data deletion	Delete eligible information
PIK-TRU-PRI-001-SF-010	Retention management	Apply retention rules
PIK-TRU-PRI-001-SF-011	Personalisation controls	Manage optional data use
PIK-TRU-PRI-001-SF-012	Third-party permissions	Manage integration permissions
PIK-TRU-PRI-001-SF-013	AI context controls	Manage AI context access
PIK-TRU-PRI-001-SF-014	Privacy notices	Display relevant notices
30.2 Privacy control categories
Identity
- Profile visibility.
- Verification visibility.
- Search discoverability.
- Profile information sharing.
Communication
- Message permissions.
- Read receipts.
- Presence.
- Last-seen visibility.
- Call permissions.
- Group invitation permissions.
Social
- Post audience.
- Story audience.
- Comment permissions.
- Tagging permissions.
- Mention permissions.
- Resharing controls.
Explore
- Location access.
- Saved-place privacy.
- Trip visibility.
- Shared-plan permissions.
- Memory visibility.
Grow
- Goal visibility.
- Routine privacy.
- Fitness and learning record privacy.
- Promise sharing.
- Journal privacy.
AI
- Context selection.
- Optional personalisation.
- Retained context controls.
- AI interaction history.
- Deletion and export.
30.3 Data lifecycle
#chatgpt-mermaid-_r_a9h_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9h_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9h_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9h_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9h_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9h_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9h_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9h_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9h_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9h_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9h_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9h_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9h_ p{margin:0;}#chatgpt-mermaid-_r_a9h_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_a9h_ .label text,#chatgpt-mermaid-_r_a9h_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ .node rect,#chatgpt-mermaid-_r_a9h_ .node circle,#chatgpt-mermaid-_r_a9h_ .node ellipse,#chatgpt-mermaid-_r_a9h_ .node polygon,#chatgpt-mermaid-_r_a9h_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ .rough-node .label text,#chatgpt-mermaid-_r_a9h_ .node .label text,#chatgpt-mermaid-_r_a9h_ .image-shape .label,#chatgpt-mermaid-_r_a9h_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_a9h_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ .rough-node .label,#chatgpt-mermaid-_r_a9h_ .node .label,#chatgpt-mermaid-_r_a9h_ .image-shape .label,#chatgpt-mermaid-_r_a9h_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_a9h_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_a9h_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9h_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9h_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_a9h_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9h_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9h_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9h_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_a9h_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_a9h_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9h_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_a9h_ .icon-shape,#chatgpt-mermaid-_r_a9h_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9h_ .icon-shape p,#chatgpt-mermaid-_r_a9h_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_a9h_ .icon-shape .label rect,#chatgpt-mermaid-_r_a9h_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9h_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_a9h_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_a9h_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9h_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9h_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9h_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9h_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9h_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9h_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9h_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9h_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9h_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9h_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9h_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_a9h_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_a9h_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ .node rect,#chatgpt-mermaid-_r_a9h_ .node circle,#chatgpt-mermaid-_r_a9h_ .node ellipse,#chatgpt-mermaid-_r_a9h_ .node polygon,#chatgpt-mermaid-_r_a9h_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9h_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_a9h_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_a9h_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_a9h_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9h_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Data Collection or CreationPurpose and PermissionValidationStorage and Access ControlPermitted UseCorrection or PreferenceChangeRetention ReviewRetention Basis Exists?Retain Under Approved PolicyDelete or AnonymiseDeletion VerificationYesNo
30.4 Privacy requirements
- Collect only necessary data.
- Identify the purpose of collection.
- Separate essential processing from optional personalisation.
- Provide meaningful consent controls where consent is the appropriate legal basis.
- Avoid bundled consent.
- Make withdrawal understandable.
- Apply role-based access.
- Encrypt sensitive information in transit and at rest, subject to approved architecture.
- Maintain data-access audit records.
- Support applicable data rights.
- Define deletion and backup retention.
- Review third-party data transfers.
- Prohibit unrelated use of private relationship data.
- Do not sell sensitive relationship or communication data.
31. Consent management
Feature ID: PIK-TRU-CON-001

Consent is not a single global switch.
31.1 Consent categories
Consent ID	Consent purpose	Example
PIK-TRU-CON-001	Identity verification	Submit information to verification provider
PIK-TRU-CON-002	Location access	Use location for nearby discovery
PIK-TRU-CON-003	AI context access	Use selected profile context for a request
PIK-TRU-CON-004	Optional personalisation	Use eligible preferences for recommendations
PIK-TRU-CON-005	External integration	Connect a supported external service
PIK-TRU-CON-006	Shared information	Share a personal record with another user
PIK-TRU-CON-007	Activity data import	Import explicitly selected activity data
PIK-TRU-CON-008	Media use	Apply permitted processing to user-selected media
31.2 Consent lifecycle
Not Requested → Requested → Granted / Declined → Active → Withdrawn / Expired
31.3 Consent requirements
- Consent must be specific.
- Purpose must be clear.
- Users must be able to decline optional processing.
- Withdrawal must stop future processing where required.
- Existing data must be handled under the applicable retention and legal policy.
- Consent records must be auditable.
- One consent cannot silently authorise unrelated features.
32. Security monitoring
Feature ID: PIK-TRU-SEC-001

Purpose: protect Pik's accounts, services, infrastructure and user information.
32.1 Security subfeatures
Subfeature ID	Subfeature	Microfeatures
PIK-TRU-SEC-001-SF-001	Authentication monitoring	Detect unusual authentication events
PIK-TRU-SEC-001-SF-002	Session management	View and revoke sessions
PIK-TRU-SEC-001-SF-003	Account recovery	Secure recovery workflows
PIK-TRU-SEC-001-SF-004	Device and session alerts	Notify relevant security events
PIK-TRU-SEC-001-SF-005	Access monitoring	Monitor authorised access
PIK-TRU-SEC-001-SF-006	Privilege monitoring	Detect unusual privilege changes
PIK-TRU-SEC-001-SF-007	API security monitoring	Monitor service access
PIK-TRU-SEC-001-SF-008	Data access monitoring	Monitor sensitive access
PIK-TRU-SEC-001-SF-009	Security incident management	Create and manage incidents
PIK-TRU-SEC-001-SF-010	Security notification	Inform affected users appropriately
PIK-TRU-SEC-001-SF-011	Security audit	Preserve required records
32.2 User-facing security controls
- View active sessions.
- Revoke a session.
- Change password where applicable.
- Configure supported authentication protections.
- Review security notifications.
- Recover an account.
- Report suspected account compromise.
- Manage connected services.
- Review verification status.
32.3 Security event categories
- Suspicious login.
- Failed authentication patterns.
- Session anomaly.
- Credential compromise signal.
- Unusual account recovery.
- Unauthorised access attempt.
- Privilege escalation signal.
- Suspicious API activity.
- Data access anomaly.
- Third-party integration compromise.
32.4 Security response
Security monitoring may trigger:
- Additional authentication.
- Session revocation.
- Temporary access restrictions.
- Account recovery.
- Incident escalation.
- User notification.
It must not expose detailed internal detection methods to attackers.
33. Moderation operations and human review
Feature ID: PIK-TRU-OPS-001
33.1 Moderator capabilities
- View assigned cases.
- Review eligible evidence.
- View policy references.
- Record findings.
- Select approved actions.
- Request specialist review.
- Escalate high-risk cases.
- Record action rationale.
- Manage appeal cases.
- Review relevant case history.
- Follow access restrictions.
- Record conflicts of interest.
33.2 Administrative controls
- Role-based access.
- Least-privilege permissions.
- Reviewer authentication.
- Case assignment.
- Separation of duties for high-impact actions.
- Audit logs.
- Restricted export.
- Confidentiality controls.
- Moderator training status.
- Review-quality monitoring.
33.3 Human oversight requirements
Not every low-risk enforcement action requires manual review. However:
- High-impact actions need appropriate safeguards.
- Complex context-dependent cases need human judgement.
- Automated classification should not be treated as definitive proof.
- Appeals should provide meaningful independent review.
- Moderators should not be able to access unrelated private information.
- Reviewer actions must be auditable.
34. Appeals and disputes
Feature ID: PIK-TRU-APL-001
34.1 Subfeatures
- Display eligible action notice.
- Explain policy basis.
- Display appeal eligibility.
- Submit appeal.
- Add permitted context.
- Track appeal status.
- Assign independent reviewer.
- Reassess original action.
- Confirm, modify or reverse.
- Notify user.
- Record appeal outcome.
34.2 Appeal states
Not Eligible → Eligible → Submitted → Under Review → Upheld / Modified / Reversed → Closed
34.3 Appeals requirements
- Appeals must be understandable.
- Users should know what action is being appealed.
- The appeal process must not promise a specific outcome.
- Relevant evidence must be available to reviewers.
- Repeated appeals must be handled consistently.
- Appeals must not expose another user's protected information.
35. Safety Centre
Feature ID: PIK-TRU-SAF-001

A central place for safety information and controls.
35.1 Proposed sections
1. Account safety.
2. Identity and verification.
3. Scam awareness.
4. Safe communication.
5. Meeting people safely.
6. Location-sharing controls.
7. Blocking and reporting.
8. Community safety.
9. Privacy controls.
10. AI transparency.
11. Data rights.
12. Emergency guidance.
13. Help and support.
35.2 Safety features
- Explain verification limitations.
- Explain how to identify suspicious requests.
- Explain how to block and report.
- Provide optional meeting check-in functionality.
- Support user-controlled location sharing.
- Provide a way to share an agreed safety contact, if separately approved.
- Explain how to stop unwanted contact.
- Provide access to relevant local emergency information where appropriate.
Scope boundary: Pik is not an emergency response provider. Safety information must not imply that Pik can dispatch help or guarantee a user's physical safety.
Part D — Intelligence methods and decision authority
36. Deterministic rules versus machine learning versus generative AI
This is one of the most important decisions in Prompt 17.

Pik should not treat all intelligence as AI. Each capability must have a defined method based on the problem, evidence, risk and required reliability.
36.1 Method classification
Function	Recommended method	Reason
Account authentication	Deterministic security controls	Requires explicit validation
Age eligibility	Deterministic rules and approved verification	Must enforce policy
Consent validation	Deterministic rules	Cannot be delegated to generative AI
Profile completeness	Deterministic rules	Field availability is measurable
Profile description drafting	Generative AI	Natural-language generation
Questionnaire branching	Deterministic rules	Must follow approved logic
Questionnaire wording clarification	Generative AI	Language assistance
Validated questionnaire scoring	Approved deterministic scoring	Preserve measurement rules
Free-text response summarisation	Generative AI	Text summarisation, with permission
Interest matching	Deterministic or conventional ML	Structured preference matching
People ranking	Rules plus validated ML, if justified	Relevance ranking
Content ranking	Rules plus validated ML, if justified	Content relevance
User-selected filters	Deterministic rules	Exact user constraints
Recommendation eligibility	Deterministic rules	Safety and permission
Trend detection	Statistical methods and ML	Pattern detection
Spam rate limits	Deterministic rules	Explicit thresholds
Spam classification	ML where validated	Pattern classification
Fraud-risk signals	Rules, statistics and ML	Multiple evidence types
Final complex fraud enforcement	Human review where appropriate	Context and consequences
Content policy classification	Rules and ML	Scalable triage
Final high-impact moderation	Human review and approved policy	Fairness and accountability
Blocking	Deterministic user action	User authority
Privacy permissions	Deterministic access control	Security requirement
Data deletion	Deterministic lifecycle process	Verifiable execution
Security alerts	Rules and anomaly detection	Monitoring
Security incident response	Human-led process supported by automation	High impact
AI response drafting	Generative AI	Language generation
AI refusal enforcement	Deterministic policy plus validated classifiers	Safety boundary
AI response explanation	Structured metadata and controlled language generation	Transparency
Recommendation explanation	Structured ranking metadata	Traceability
User feedback	Deterministic capture	Preserve user intent
36.2 Three intelligence classes
Class A — Deterministic intelligence
Default for enforceable rules
Examples:
- Age eligibility.
- Consent.
- Access permissions.
- Block lists.
- Rate limits.
- Required fields.
- Explicit user preferences.
- Account state.
- Moderation action eligibility.
- Data retention and deletion.
The same valid inputs and rule version should produce a predictable result.
Class B — Predictive or statistical intelligence
Use when measurable value is established
Examples:
- Recommendation ranking.
- Trend detection.
- Spam classification.
- Duplicate-content detection.
- Fraud-risk signals.
- Anomaly detection.
Outputs are estimates or signals. They are not definitive statements about a person's identity, intent or character.
Class C — Generative intelligence
Use for language and content assistance
Examples:
- Writing assistance.
- Explanations.
- Summaries.
- Conversational support.
- Drafting.
- Itinerary organisation.
- Learning-plan drafting.
Generated output must be reviewed where it could create a meaningful user action or consequential claim.
37. Explicit user-control register
The following decisions must remain with users rather than being silently made by AI or recommendation models.
Control ID	Decision	Authority
PIK-CTL-001	What personal information to disclose	User
PIK-CTL-002	Which questionnaire questions to answer	User
PIK-CTL-003	Whether optional sensitive questions are answered	User
PIK-CTL-004	Which people to contact	User
PIK-CTL-005	Whether to accept a connection	Each participant
PIK-CTL-006	Whether to establish a relationship label	Relevant participants mutually
PIK-CTL-007	Whether to send an AI-generated message	User
PIK-CTL-008	Whether to publish AI-assisted content	User
PIK-CTL-009	Whether to share private content	Content owner and applicable participants
PIK-CTL-010	Whether to join a group or community	User
PIK-CTL-011	Whether to share a location	User
PIK-CTL-012	Whether to create a shared plan	User
PIK-CTL-013	Whether to participate in an activity	Each participant
PIK-CTL-014	Whether to accept a shared promise	Each participant
PIK-CTL-015	Whether to share personal goals	User
PIK-CTL-016	Whether to use optional AI assistance	User
PIK-CTL-017	Whether to enable personalisation	User, subject to essential platform processing
PIK-CTL-018	Whether to receive optional notifications	User
PIK-CTL-019	Whether to block or mute someone	User
PIK-CTL-020	Whether to report content or conduct	User
PIK-CTL-021	Whether to appeal an eligible enforcement action	Affected user
PIK-CTL-022	Whether to share private journal context with AI	User, through explicit permission
PIK-CTL-023	Whether to enable optional location-based discovery	User
PIK-CTL-024	Whether to connect an external service	User
A user's decision does not override another person's consent, platform safety restrictions or applicable law.
38. Human oversight matrix
Decision	Automation permitted?	Human oversight
Search filtering	Yes	Not normally required
Profile completeness	Yes	User reviews profile
Questionnaire sequencing	Yes, within approved rules	Research and product governance
People ranking	Yes, within eligibility controls	Monitoring and audit
Content ranking	Yes, within eligibility controls	Monitoring and audit
Trend detection	Yes	Review for high-impact or manipulated trends
Spam rate limiting	Yes, within approved limits	Appeal and correction route
Fraud-risk flag	Yes	Investigation for consequential actions
Identity verification	Provider-supported	Appeal and review
Low-risk content triage	Yes	Sample review and monitoring
High-impact moderation	Limited automation	Appropriate human review
Account suspension	Limited automation	Review based on severity
Permanent account removal	Restricted	High-impact review and appeal
Consent grant	No	User
Consent withdrawal	User action	Deterministic enforcement
Private data sharing	No automatic expansion	User
AI-generated draft	Yes	User approval before use
AI message sending	No autonomous sending	User
Relationship progression	No unilateral assignment	Mutual confirmation
Sensitive inference	Prohibited	Not applicable
Data deletion	Automated execution	Auditable process
Part E — Cross-pillar intelligence integration
39. Cross-pillar architecture
Pik AI, Pulse and Trust serve the whole platform, but each feature-owning pillar remains responsible for its own domain rules.
#chatgpt-mermaid-_r_a9j_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_a9j_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9j_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_a9j_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_a9j_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_a9j_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_a9j_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_a9j_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_a9j_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_a9j_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9j_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9j_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_a9j_ p{margin:0;}#chatgpt-mermaid-_r_a9j_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_a9j_ .label text,#chatgpt-mermaid-_r_a9j_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ .node rect,#chatgpt-mermaid-_r_a9j_ .node circle,#chatgpt-mermaid-_r_a9j_ .node ellipse,#chatgpt-mermaid-_r_a9j_ .node polygon,#chatgpt-mermaid-_r_a9j_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ .rough-node .label text,#chatgpt-mermaid-_r_a9j_ .node .label text,#chatgpt-mermaid-_r_a9j_ .image-shape .label,#chatgpt-mermaid-_r_a9j_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_a9j_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ .rough-node .label,#chatgpt-mermaid-_r_a9j_ .node .label,#chatgpt-mermaid-_r_a9j_ .image-shape .label,#chatgpt-mermaid-_r_a9j_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_a9j_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_a9j_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9j_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9j_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_a9j_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9j_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9j_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9j_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_a9j_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_a9j_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_a9j_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_a9j_ .icon-shape,#chatgpt-mermaid-_r_a9j_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_a9j_ .icon-shape p,#chatgpt-mermaid-_r_a9j_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_a9j_ .icon-shape .label rect,#chatgpt-mermaid-_r_a9j_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_a9j_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_a9j_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_a9j_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_a9j_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_a9j_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_a9j_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_a9j_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_a9j_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_a9j_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9j_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_a9j_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_a9j_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9j_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_a9j_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_a9j_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_a9j_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ .node rect,#chatgpt-mermaid-_r_a9j_ .node circle,#chatgpt-mermaid-_r_a9j_ .node ellipse,#chatgpt-mermaid-_r_a9j_ .node polygon,#chatgpt-mermaid-_r_a9j_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_a9j_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_a9j_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_a9j_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_a9j_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_a9j_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Shared PlatformTrust LayerIntelligence LayerProduct PillarsIdentity and AccountsNotificationsData and StorageAudit and GovernancePik TrustPrivacy and ConsentSecurityModerationPik AIPik PulseDiscoverConnectChatSocialExploreGrow
40. Cross-pillar ownership matrix
Pillar	AI responsibility	Pulse responsibility	Trust responsibility
Discover	Profile and questionnaire assistance	People discovery ranking	Identity, eligibility and abuse protection
Connect	Explain connection workflows	Limited eligible discovery signals	Consent and interaction restrictions
Chat	Writing and topic assistance	Optional approved discovery prompts	Reporting, abuse controls and privacy
Social	Writing and content assistance	Content ranking and trends	Moderation, reporting and copyright processes
Explore	Planning assistance	Place and activity recommendations	Location privacy and safety
Grow	Goal and learning assistance	Learning and activity recommendations	Sensitive-data privacy
Shared Platform	Assistant access	Shared recommendation infrastructure	Identity, security and governance
40.1 Conflict-resolution hierarchy
When two pillars have conflicting objectives, the following order should apply:
1. Applicable law and legal obligations.
2. User safety and platform security.
3. Consent and privacy restrictions.
4. Eligibility and access permissions.
5. Feature-owner rules.
6. User-selected filters and preferences.
7. Recommendation relevance.
8. Commercial objectives.
A ranking or AI objective must never override a higher-level restriction.
41. Cross-pillar dependency catalogue
Dependency ID	Upstream	Downstream	Dependency
PIK-XDEP-001	Shared Platform identity	Pik Trust	Account identity and authentication
PIK-XDEP-002	Pik Trust verification	Discover	Verification status
PIK-XDEP-003	Discover profile	Pik AI	User-selected profile context
PIK-XDEP-004	Questionnaire	Pik Pulse	Permitted declared preferences
PIK-XDEP-005	Connect	Pik Pulse	Eligible connection state
PIK-XDEP-006	Chat	Pik AI	Explicitly selected communication context
PIK-XDEP-007	Social	Pik Pulse	Eligible public or audience-authorised content
PIK-XDEP-008	Social	Pik Trust	Content moderation and reporting
PIK-XDEP-009	Explore	Pik Pulse	Place and activity candidates
PIK-XDEP-010	Grow	Pik AI	Explicitly selected goals and records
PIK-XDEP-011	Pik Trust	Pik Pulse	Eligibility and safety restrictions
PIK-XDEP-012	Pik Trust	Pik AI	AI safety and privacy restrictions
PIK-XDEP-013	Pik Pulse	Social	Ranked content presentation
PIK-XDEP-014	Pik Pulse	Discover	Ranked eligible people
PIK-XDEP-015	Pik Pulse	Explore	Ranked activities and places
PIK-XDEP-016	Pik Pulse	Grow	Ranked learning and development resources
PIK-XDEP-017	Shared Platform	All pillars	Notifications and preferences
PIK-XDEP-018	Shared Platform	Pik Trust	Audit and account records
PIK-XDEP-019	Pik Trust	Chat	Blocking and reporting restrictions
PIK-XDEP-020	Pik Trust	Connect	Connection eligibility and restriction handling
42. Cross-pillar conflict register
Conflict ID	Potential conflict	Required resolution
PIK-CONF-001	AI wants to use private data; user has not granted context permission	Deny context access
PIK-CONF-002	Pulse ranks a user who has blocked the viewer	Exclude candidate
PIK-CONF-003	Pulse ranks content removed by moderation	Exclude restricted content
PIK-CONF-004	AI drafts a message to a blocked user	Explain interaction restriction
PIK-CONF-005	AI suggests a connection despite age ineligibility	Block suggestion
PIK-CONF-006	Recommendation conflicts with user-selected distance	Apply user filter
PIK-CONF-007	Paid placement conflicts with user filters	Exclude or clearly label; never override hard filters
PIK-CONF-008	AI summarises a private journal without permission	Deny access
PIK-CONF-009	Fraud model flags legitimate high-volume use	Review and allow correction
PIK-CONF-010	Automated moderation conflicts with appeal finding	Apply final appeal decision
PIK-CONF-011	Account is suspended but notifications remain active	Apply account-state restrictions
PIK-CONF-012	Consent is withdrawn while processing is ongoing	Stop future permitted processing and apply policy
PIK-CONF-013	User deletes profile while recommendations remain cached	Apply deletion and cache invalidation
PIK-CONF-014	User changes audience after content has been shared	Re-evaluate current visibility
PIK-CONF-015	AI suggests a false external event detail	Validate source or disclose uncertainty
PIK-CONF-016	Trend system detects coordinated manipulation	Trust review before promotion
PIK-CONF-017	User blocks a group member but remains in a shared group	Apply defined group interaction restrictions
PIK-CONF-018	Trust restriction conflicts with an existing shared plan	Protect the affected user while handling plan visibility and notifications safely
PIK-CONF-019	Profile level appears to indicate honesty	Correct the definition and display
PIK-CONF-020	AI-generated compatibility language implies certainty	Restrict to factual, qualified preference overlap
43. Data and entity catalogue
This is a conceptual data model for the three pillars. Physical schemas, retention periods and database choices remain Stage 5 decisions.
43.1 Pik AI entities
Entity ID	Entity	Purpose
PIK-DAT-AI-001	AIRequest	Request record
PIK-DAT-AI-002	AIResponse	Generated response reference
PIK-DAT-AI-003	AIConversation	AI conversation metadata
PIK-DAT-AI-004	AIContextSelection	User-selected context
PIK-DAT-AI-005	AIContextPermission	Permission record
PIK-DAT-AI-006	AIContextReference	Reference to authorised information
PIK-DAT-AI-007	AIDraft	Generated writing draft
PIK-DAT-AI-008	AIFeedback	User feedback
PIK-DAT-AI-009	AIModelReference	Model and version reference
PIK-DAT-AI-010	AIProviderReference	Provider metadata
PIK-DAT-AI-011	AIUsageRecord	Operational usage metadata
PIK-DAT-AI-012	AIOutputValidation	Output validation result
PIK-DAT-AI-013	AIPolicyVersion	Applicable policy version
PIK-DAT-AI-014	AIMemoryPreference	User-controlled retained-context preference
PIK-DAT-AI-015	AIMemoryReference	Approved retained-context reference
PIK-DAT-AI-016	AIConversationDeletion	Deletion request record
PIK-DAT-AI-017	AIExplanation	Explanation metadata
PIK-DAT-AI-018	AIRefusalRecord	Refusal reason category
PIK-DAT-AI-019	AIIncidentReference	Safety incident reference
PIK-DAT-AI-020	AIQualityEvaluation	Approved quality assessment
43.2 Pik Pulse entities
Entity ID	Entity	Purpose
PIK-DAT-PUL-001	RecommendationRequest	Recommendation request
PIK-DAT-PUL-002	RecommendationCandidate	Candidate item
PIK-DAT-PUL-003	RecommendationResult	Result reference
PIK-DAT-PUL-004	RecommendationContext	Discovery context
PIK-DAT-PUL-005	RecommendationPreference	User-selected preferences
PIK-DAT-PUL-006	RecommendationFeedback	Explicit feedback
PIK-DAT-PUL-007	RankingModelReference	Ranking model metadata
PIK-DAT-PUL-008	RankingRuleVersion	Deterministic ranking rules
PIK-DAT-PUL-009	RankingExplanation	Explanation metadata
PIK-DAT-PUL-010	CandidateEligibility	Eligibility result
PIK-DAT-PUL-011	RecommendationImpression	Display record
PIK-DAT-PUL-012	RecommendationDismissal	Dismissal record
PIK-DAT-PUL-013	UserTopicPreference	Topic preference
PIK-DAT-PUL-014	TrendTopic	Trend topic
PIK-DAT-PUL-015	TrendSignal	Eligible trend signal
PIK-DAT-PUL-016	TrendValidation	Trend validation result
PIK-DAT-PUL-017	SponsoredPlacement	Sponsored item reference
PIK-DAT-PUL-018	PersonalisationControl	Personalisation settings
PIK-DAT-PUL-019	RecommendationExperiment	Approved experiment metadata
PIK-DAT-PUL-020	RankingQualityMetric	Quality measurement
43.3 Pik Trust entities
Entity ID	Entity	Purpose
PIK-DAT-TRU-001	TrustPolicy	Policy definition
PIK-DAT-TRU-002	TrustPolicyVersion	Policy version
PIK-DAT-TRU-003	VerificationRequest	Verification request
PIK-DAT-TRU-004	VerificationResult	Verification outcome
PIK-DAT-TRU-005	RiskSignal	Risk signal
PIK-DAT-TRU-006	RiskAssessment	Assessment record
PIK-DAT-TRU-007	FraudCase	Fraud investigation reference
PIK-DAT-TRU-008	SpamSignal	Spam signal
PIK-DAT-TRU-009	ModerationCase	Moderation case
PIK-DAT-TRU-010	ModerationEvidenceReference	Evidence reference
PIK-DAT-TRU-011	ModerationDecision	Decision record
PIK-DAT-TRU-012	UserReport	Report record
PIK-DAT-TRU-013	ReportEvidenceReference	Report evidence reference
PIK-DAT-TRU-014	BlockRecord	Block relationship
PIK-DAT-TRU-015	MuteRecord	Mute preference
PIK-DAT-TRU-016	RestrictionRecord	Restriction
PIK-DAT-TRU-017	AppealCase	Appeal
PIK-DAT-TRU-018	AppealDecision	Appeal outcome
PIK-DAT-TRU-019	ConsentRecord	Consent record
PIK-DAT-TRU-020	PrivacyPreference	Privacy settings
PIK-DAT-TRU-021	DataRequest	Data rights request
PIK-DAT-TRU-022	DeletionRequest	Deletion request
PIK-DAT-TRU-023	SecurityEvent	Security event
PIK-DAT-TRU-024	SecurityIncident	Incident record
PIK-DAT-TRU-025	ActiveSession	Session reference
PIK-DAT-TRU-026	AccessAudit	Access audit
PIK-DAT-TRU-027	ModeratorAction	Moderator action
PIK-DAT-TRU-028	ModeratorRole	Moderator permissions
PIK-DAT-TRU-029	TrustNotification	User-facing safety notice
PIK-DAT-TRU-030	TrustMetric	Safety performance metric
43.4 Data separation requirements
- AI content must not be mixed with original user-authored content without clear provenance.
- Trust evidence must have restricted access.
- Recommendation records must not expose private candidate information.
- Verification provider data must have separately defined retention.
- Consent records must be auditable.
- Security logs must not become general-purpose behavioural profiles.
- Moderation evidence must not be visible to ordinary recommendation systems.
- AI memory must not become an unrestricted store of private conversations.
- User deletion must propagate to eligible derived and cached records under the approved data policy.
44. System functions and event catalogue
44.1 Pik AI system functions
Function ID	Function	Responsibility
PIK-AI-SYS-001	AI Request Validation	Validate request
PIK-AI-SYS-002	Context Permission Check	Check access
PIK-AI-SYS-003	Context Assembly	Assemble authorised context
PIK-AI-SYS-004	Model Selection	Select eligible model
PIK-AI-SYS-005	Prompt Construction	Construct controlled model input
PIK-AI-SYS-006	Response Generation	Generate response
PIK-AI-SYS-007	Output Validation	Validate output
PIK-AI-SYS-008	Response Formatting	Format output
PIK-AI-SYS-009	Response Delivery	Deliver response
PIK-AI-SYS-010	Request Cancellation	Cancel request
PIK-AI-SYS-011	Feedback Capture	Record feedback
PIK-AI-SYS-012	Context Revocation	Revoke context permission
PIK-AI-SYS-013	AI Conversation Deletion	Delete eligible conversation data
PIK-AI-SYS-014	AI Explanation Generation	Explain approved AI operation
PIK-AI-SYS-015	AI Safety Escalation	Escalate an incident
44.2 Pik Pulse system functions
Function ID	Function	Responsibility
PIK-PUL-SYS-001	Recommendation Context Resolution	Identify request context
PIK-PUL-SYS-002	Permitted Input Retrieval	Retrieve authorised signals
PIK-PUL-SYS-003	Candidate Retrieval	Find eligible candidates
PIK-PUL-SYS-004	Candidate Deduplication	Remove duplicates
PIK-PUL-SYS-005	Eligibility Evaluation	Apply restrictions
PIK-PUL-SYS-006	User Filter Evaluation	Apply selected filters
PIK-PUL-SYS-007	Ranking	Order candidates
PIK-PUL-SYS-008	Diversity Adjustment	Reduce repetition
PIK-PUL-SYS-009	Sponsored Placement Labelling	Label paid results
PIK-PUL-SYS-010	Result Presentation	Deliver ranked results
PIK-PUL-SYS-011	Explanation Assembly	Prepare ranking explanation
PIK-PUL-SYS-012	Feedback Capture	Record user feedback
PIK-PUL-SYS-013	Preference Update	Update permitted preferences
PIK-PUL-SYS-014	Personalisation Reset	Reset applicable state
PIK-PUL-SYS-015	Trend Detection	Identify trends
PIK-PUL-SYS-016	Trend Validation	Validate trend quality
PIK-PUL-SYS-017	Ranking Quality Evaluation	Monitor ranking performance
44.3 Pik Trust system functions
Function ID	Function	Responsibility
PIK-TRU-SYS-001	Policy Evaluation	Evaluate policy
PIK-TRU-SYS-002	Verification Request Management	Manage verification
PIK-TRU-SYS-003	Verification Result Validation	Validate result
PIK-TRU-SYS-004	Risk Signal Intake	Receive approved signals
PIK-TRU-SYS-005	Risk Assessment	Evaluate risk
PIK-TRU-SYS-006	Fraud Case Creation	Create investigation
PIK-TRU-SYS-007	Spam Detection	Detect spam
PIK-TRU-SYS-008	Content Classification	Classify eligible content
PIK-TRU-SYS-009	Moderation Case Management	Manage cases
PIK-TRU-SYS-010	Moderation Decision Management	Apply approved action
PIK-TRU-SYS-011	Report Intake	Receive reports
PIK-TRU-SYS-012	Block Enforcement	Enforce blocks
PIK-TRU-SYS-013	Restriction Propagation	Propagate restrictions
PIK-TRU-SYS-014	Consent Management	Manage consent
PIK-TRU-SYS-015	Privacy Enforcement	Apply privacy rules
PIK-TRU-SYS-016	Data Request Processing	Process data requests
PIK-TRU-SYS-017	Deletion Processing	Process deletion
PIK-TRU-SYS-018	Session Monitoring	Monitor sessions
PIK-TRU-SYS-019	Security Incident Management	Manage incidents
PIK-TRU-SYS-020	Appeal Management	Manage appeals
PIK-TRU-SYS-021	Audit Record Creation	Record actions
PIK-TRU-SYS-022	Safety Notification	Send relevant notices
44.4 Candidate events
Pik AI
- PIK-AI-EVT-001 — AIRequestSubmitted
- PIK-AI-EVT-002 — AIRequestValidated
- PIK-AI-EVT-003 — AIContextPermissionGranted
- PIK-AI-EVT-004 — AIContextPermissionDenied
- PIK-AI-EVT-005 — AIResponseGenerated
- PIK-AI-EVT-006 — AIResponseRejected
- PIK-AI-EVT-007 — AIRequestCancelled
- PIK-AI-EVT-008 — AIResponseFeedbackSubmitted
- PIK-AI-EVT-009 — AIConversationDeleted
- PIK-AI-EVT-010 — AIIncidentRaised
Pik Pulse
- PIK-PUL-EVT-001 — RecommendationRequested
- PIK-PUL-EVT-002 — CandidatesRetrieved
- PIK-PUL-EVT-003 — CandidatesFiltered
- PIK-PUL-EVT-004 — CandidatesRanked
- PIK-PUL-EVT-005 — RecommendationDisplayed
- PIK-PUL-EVT-006 — RecommendationDismissed
- PIK-PUL-EVT-007 — RecommendationFeedbackSubmitted
- PIK-PUL-EVT-008 — PersonalisationReset
- PIK-PUL-EVT-009 — TrendDetected
- PIK-PUL-EVT-010 — TrendValidated
Pik Trust
- PIK-TRU-EVT-001 — VerificationRequested
- PIK-TRU-EVT-002 — VerificationCompleted
- PIK-TRU-EVT-003 — RiskSignalReceived
- PIK-TRU-EVT-004 — FraudCaseCreated
- PIK-TRU-EVT-005 — ReportSubmitted
- PIK-TRU-EVT-006 — ModerationCaseCreated
- PIK-TRU-EVT-007 — ModerationActionApplied
- PIK-TRU-EVT-008 — AppealSubmitted
- PIK-TRU-EVT-009 — AppealResolved
- PIK-TRU-EVT-010 — UserBlocked
- PIK-TRU-EVT-011 — UserUnblocked
- PIK-TRU-EVT-012 — ConsentGranted
- PIK-TRU-EVT-013 — ConsentWithdrawn
- PIK-TRU-EVT-014 — DataExportRequested
- PIK-TRU-EVT-015 — DataDeletionRequested
- PIK-TRU-EVT-016 — SecurityIncidentDetected
- PIK-TRU-EVT-017 — SecurityIncidentResolved
- PIK-TRU-EVT-018 — RestrictionApplied
- PIK-TRU-EVT-019 — PrivacyPreferenceChanged
- PIK-TRU-EVT-020 — TrustPolicyUpdated
Part F — Workflows, edge cases and quality requirements
45. Workflow catalogue
Workflow ID	Workflow	Main stages
PIK-AI-WF-001	Start AI conversation	Open → request → validate → respond
PIK-AI-WF-002	Generate writing draft	Select task → provide text → draft → review
PIK-AI-WF-003	Improve profile	Select profile → analyse permitted fields → suggest → approve
PIK-AI-WF-004	Complete adaptive questionnaire	Present → answer → branch → review → save
PIK-AI-WF-005	Generate conversation topic	Select context → validate permission → suggest
PIK-AI-WF-006	Generate reply draft	Select text → request draft → review → copy
PIK-AI-WF-007	Generate itinerary	Select destination → preferences → draft → review
PIK-AI-WF-008	Organise personal goal	Select goal → define steps → review → save
PIK-AI-WF-009	Manage AI context	Request → review → approve or decline → revoke
PIK-AI-WF-010	Delete AI conversation	Select → confirm → process → verify
PIK-PUL-WF-001	Generate people recommendations	Context → eligibility → candidates → rank → display
PIK-PUL-WF-002	Generate content feed	Context → eligibility → candidates → rank → display
PIK-PUL-WF-003	Recommend an activity	Preferences → candidates → filter → rank
PIK-PUL-WF-004	Recommend a community	Interests → access rules → candidates → rank
PIK-PUL-WF-005	Detect a trend	Signals → group → validate → publish
PIK-PUL-WF-006	Submit recommendation feedback	Select result → feedback → process
PIK-PUL-WF-007	Reset personalisation	Open controls → select reset → confirm
PIK-PUL-WF-008	View ranking explanation	Select result → request explanation → display
PIK-TRU-WF-001	Verify identity	Consent → submission → provider check → result
PIK-TRU-WF-002	Investigate suspicious activity	Signal → triage → investigation → decision
PIK-TRU-WF-003	Submit report	Select target → category → evidence → submit
PIK-TRU-WF-004	Review moderation case	Assign → inspect → assess → decide
PIK-TRU-WF-005	Appeal moderation action	Notice → appeal → independent review → outcome
PIK-TRU-WF-006	Block user	Select account → confirm → apply restrictions
PIK-TRU-WF-007	Manage privacy settings	Open centre → select setting → update
PIK-TRU-WF-008	Withdraw consent	Select permission → revoke → enforce
PIK-TRU-WF-009	Export user data	Request → verify → prepare → deliver
PIK-TRU-WF-010	Delete user data	Request → verify → evaluate retention → delete
PIK-TRU-WF-011	Respond to security incident	Detect → contain → investigate → recover
PIK-TRU-WF-012	Manage active sessions	View → select → revoke
PIK-TRU-WF-013	Review verification failure	Result → appeal → review → outcome
PIK-TRU-WF-014	Manage safety case	Intake → triage → action → closure
46. Edge-case catalogue
46.1 Pik AI edge cases
ID	Scenario	Required behaviour
PIK-AI-EDGE-001	User asks AI to send a message automatically	Provide a draft only
PIK-AI-EDGE-002	User requests access to another person's private data	Deny unauthorised access
PIK-AI-EDGE-003	AI lacks enough information	Ask for clarification
PIK-AI-EDGE-004	AI produces an inaccurate factual statement	Allow reporting and correction
PIK-AI-EDGE-005	User declines optional context	Continue without it where possible
PIK-AI-EDGE-006	User revokes context permission	Stop future permitted use
PIK-AI-EDGE-007	User deletes AI history	Apply deletion policy
PIK-AI-EDGE-008	Model provider becomes unavailable	Show service unavailable
PIK-AI-EDGE-009	AI responds in an unsupported language	Explain limitation
PIK-AI-EDGE-010	AI generates a prohibited relationship prediction	Block or correct output
PIK-AI-EDGE-011	AI misrepresents a profile level as honesty	Correct the description
PIK-AI-EDGE-012	User asks for a psychological diagnosis	Explain that Pik AI cannot diagnose
PIK-AI-EDGE-013	User requests a coercive message	Refuse assistance with coercion
PIK-AI-EDGE-014	AI attempts to use journal content without permission	Deny context access
PIK-AI-EDGE-015	AI generates a draft containing fabricated facts	Flag uncertainty and require review
PIK-AI-EDGE-016	User asks AI to impersonate another person	Refuse
PIK-AI-EDGE-017	AI response is duplicated after retry	Prevent unintended duplicate actions
PIK-AI-EDGE-018	User changes language during a conversation	Handle language transition safely
PIK-AI-EDGE-019	AI context contains conflicting user-entered details	Ask for clarification
PIK-AI-EDGE-020	User requests a summary of unselected private messages	Require permitted selection or decline
46.2 Pik Pulse edge cases
ID	Scenario	Required behaviour
PIK-PUL-EDGE-001	No eligible people are available	Display an honest empty state
PIK-PUL-EDGE-002	No candidates match selected filters	Offer user-controlled filter changes
PIK-PUL-EDGE-003	Candidate has blocked the user	Apply eligibility restrictions
PIK-PUL-EDGE-004	User blocks a candidate	Remove candidate from relevant surfaces
PIK-PUL-EDGE-005	Candidate account becomes suspended	Remove ineligible candidate
PIK-PUL-EDGE-006	Candidate profile becomes private	Respect visibility restrictions
PIK-PUL-EDGE-007	Ranking model is unavailable	Use an approved fallback or non-personalised order
PIK-PUL-EDGE-008	Candidate information is stale	Refresh or disclose uncertainty
PIK-PUL-EDGE-009	Recommendation is sponsored	Label clearly
PIK-PUL-EDGE-010	Trend is manipulated	Suppress pending review
PIK-PUL-EDGE-011	User resets personalisation	Apply the defined reset scope
PIK-PUL-EDGE-012	User disables optional personalisation	Apply supported alternative mode
PIK-PUL-EDGE-013	Feedback conflicts with explicit filters	Preserve hard filters and ask if needed
PIK-PUL-EDGE-014	Duplicate content dominates feed	Apply diversity controls
PIK-PUL-EDGE-015	Ranking disadvantages a protected group	Investigate and mitigate
PIK-PUL-EDGE-016	User receives repeated dismissed content	Respect suppression rules
PIK-PUL-EDGE-017	A public trend contains unsafe material	Apply Trust policy
PIK-PUL-EDGE-018	A recommendation contains misleading information	Allow reporting and source review
PIK-PUL-EDGE-019	Recommendation event is delivered twice	Prevent duplicate presentation where applicable
PIK-PUL-EDGE-020	A user's preferences change	Recalculate eligible results
46.3 Pik Trust edge cases
ID	Scenario	Required behaviour
PIK-TRU-EDGE-001	Verification provider is unavailable	Show pending or unavailable
PIK-TRU-EDGE-002	Verification fails incorrectly	Provide eligible appeal route
PIK-TRU-EDGE-003	Fraud signal is a false positive	Allow correction and review
PIK-TRU-EDGE-004	Multiple reports target one account	Evaluate evidence independently
PIK-TRU-EDGE-005	Report is malicious or retaliatory	Apply evidence-based review
PIK-TRU-EDGE-006	Moderator accesses unrelated private information	Deny and audit access
PIK-TRU-EDGE-007	Automated moderation is incorrect	Provide appeal and correction
PIK-TRU-EDGE-008	Blocked user creates a new account	Apply approved repeat-abuse controls
PIK-TRU-EDGE-009	User withdraws consent	Stop future processing as applicable
PIK-TRU-EDGE-010	Deletion request conflicts with legal retention	Explain applicable limitations
PIK-TRU-EDGE-011	Account is compromised	Initiate account-security process
PIK-TRU-EDGE-012	Security monitoring produces an anomaly false positive	Avoid disproportionate enforcement
PIK-TRU-EDGE-013	Appeal reviewer is conflicted	Reassign case
PIK-TRU-EDGE-014	Moderator makes an unauthorised decision	Audit and investigate
PIK-TRU-EDGE-015	User reports immediate danger	Display appropriate guidance and support routes
PIK-TRU-EDGE-016	Safety restrictions fail to propagate	Trigger high-priority incident handling
PIK-TRU-EDGE-017	Private content is exposed through recommendations	Remove exposure and investigate
PIK-TRU-EDGE-018	Data export contains another user's information	Stop export and investigate
PIK-TRU-EDGE-019	Deleted data remains in a cache	Apply approved invalidation process
PIK-TRU-EDGE-020	Policy changes during an open moderation case	Apply documented policy-version rules
47. Non-functional requirements
47.1 Pik AI
ID	Requirement	Expected outcome
PIK-AI-NFR-001	Response reliability	Requests have controlled success and failure states
PIK-AI-NFR-002	Context isolation	Unrelated users and conversations remain separated
PIK-AI-NFR-003	Permission enforcement	Context cannot be accessed without required authority
PIK-AI-NFR-004	Output safety	Disallowed output is blocked or appropriately handled
PIK-AI-NFR-005	Transparency	AI-generated content is identifiable
PIK-AI-NFR-006	Cancellation	Users can cancel eligible requests
PIK-AI-NFR-007	Data minimisation	Only necessary context is processed
PIK-AI-NFR-008	Model portability	Provider changes do not compromise core workflows
PIK-AI-NFR-009	Language support	Supported languages are clearly documented
PIK-AI-NFR-010	Accessibility	Assistant controls are accessible
PIK-AI-NFR-011	Auditability	Relevant AI operations are traceable
PIK-AI-NFR-012	Deletion	Eligible AI data can be deleted
PIK-AI-NFR-013	Resilience	Provider failure has safe fallbacks
PIK-AI-NFR-014	Cost control	Usage and model expenditure can be monitored
PIK-AI-NFR-015	Quality monitoring	Accuracy and harmful output are evaluated
47.2 Pik Pulse
ID	Requirement	Expected outcome
PIK-PUL-NFR-001	Ranking reliability	Eligible candidates are ranked consistently under defined rules
PIK-PUL-NFR-002	Eligibility enforcement	Ineligible candidates are excluded
PIK-PUL-NFR-003	Freshness	Stale records are identified
PIK-PUL-NFR-004	Diversity	Recommendations avoid excessive repetition
PIK-PUL-NFR-005	Explainability	Relevant ranking factors are traceable
PIK-PUL-NFR-006	User control	Preferences can be adjusted
PIK-PUL-NFR-007	Privacy	Private information is excluded from unauthorised ranking
PIK-PUL-NFR-008	Fairness	Ranking disparities are monitored
PIK-PUL-NFR-009	Sponsored transparency	Paid placements are labelled
PIK-PUL-NFR-010	Resilience	Approved fallback ranking is available
PIK-PUL-NFR-011	Feedback integrity	Explicit feedback is accurately recorded
PIK-PUL-NFR-012	Personalisation reset	Reset requests are respected
PIK-PUL-NFR-013	Scalability	Candidate retrieval and ranking support expected growth
PIK-PUL-NFR-014	Auditability	Model and rule versions are traceable
PIK-PUL-NFR-015	Experiment governance	Experiments have approval and rollback procedures
47.3 Pik Trust
ID	Requirement	Expected outcome
PIK-TRU-NFR-001	Security	Sensitive platform functions are protected
PIK-TRU-NFR-002	Privacy	Personal data access is restricted
PIK-TRU-NFR-003	Availability	Critical safety controls remain accessible
PIK-TRU-NFR-004	Auditability	Enforcement and access actions are traceable
PIK-TRU-NFR-005	Moderation consistency	Similar cases follow documented policy
PIK-TRU-NFR-006	Appeal availability	Eligible decisions can be challenged
PIK-TRU-NFR-007	False-positive handling	Users have correction routes
PIK-TRU-NFR-008	Policy versioning	Decisions can be linked to policy versions
PIK-TRU-NFR-009	Data lifecycle	Retention and deletion are enforceable
PIK-TRU-NFR-010	Access control	Staff and services follow least privilege
PIK-TRU-NFR-011	Incident response	Security incidents can be contained and investigated
PIK-TRU-NFR-012	Regional compliance	Relevant jurisdictional obligations can be applied
PIK-TRU-NFR-013	Evidence protection	Moderation and fraud evidence are protected
PIK-TRU-NFR-014	Restriction propagation	Safety decisions reach relevant pillars
PIK-TRU-NFR-015	Transparency	Users receive appropriate explanations
47.4 Universal operational requirements
All three pillars require:
- Loading, empty, success and failure states.
- Retry and cancellation where appropriate.
- Idempotent handling of repeated requests.
- Accessible controls.
- Localisation.
- Secure data transmission.
- Monitoring and alerting.
- Operational logging with data minimisation.
- Versioned rules and policies.
- Documented fallback behaviour.
- Controlled service degradation.
- Backup and recovery procedures.
- Appropriate testing and incident response.
No numerical service-level objectives, model accuracy thresholds or retention periods are approved by this report. Those require architecture, security, legal and operational decisions.
48. Acceptance criteria
48.1 Pik AI acceptance criteria
Capability	Minimum acceptance condition
AI assistant	User can submit, cancel and receive a response
Writing assistance	Draft is presented for user review
Profile intelligence	Suggestions use permitted profile information
Questionnaire intelligence	Approved branching and measurement rules are preserved
Conversational assistance	Uncertainty and missing context are handled appropriately
Conversation assistance	Topic suggestions use permitted inputs
Context management	User can review and decline optional context access
AI transparency	AI-generated output is identifiable
Safety	Prohibited outputs are handled
Deletion	Eligible AI history can be deleted
Feedback	User can report inaccurate or unsafe output
48.2 Pik Pulse acceptance criteria
Capability	Minimum acceptance condition
People ranking	Only eligible candidates are displayed
Content ranking	Only audience-authorised content is displayed
Activity ranking	Explicit filters are respected
Community ranking	Access restrictions are respected
Trend detection	Trends have adequate validation
Feedback	User feedback changes applicable recommendations
Ranking explanation	Explanation is grounded in recorded ranking factors
Sponsorship	Paid placements are clearly labelled
Personalisation	User controls are available
Diversity	Repetition and quality are monitored
Safety	Trust restrictions override ranking
48.3 Pik Trust acceptance criteria
Capability	Minimum acceptance condition
Verification	Status accurately represents the defined check
Fraud intelligence	Risk signals are distinguishable from confirmed findings
Spam detection	Legitimate use can be corrected when incorrectly flagged
Reporting	Users can submit and track eligible reports
Moderation	Actions are linked to documented policy
Blocking	Restrictions are applied across relevant pillars
Privacy	Access permissions are enforced
Consent	Consent is purpose-specific and revocable where applicable
Security	Relevant incidents can be recorded and investigated
Appeals	Eligible decisions can be reviewed
Data deletion	Deletion requests follow documented lifecycle rules
Transparency	Appropriate user-facing explanations are available
48.4 Detailed acceptance example: AI-generated message
1. User opens an eligible Chat conversation.
2. User explicitly requests AI writing assistance.
3. User provides text or selects permitted context.
4. Pik checks the applicable permission.
5. AI generates a draft.
6. The draft is clearly identified as AI-assisted.
7. The user can edit, copy or discard it.
8. The message is not sent automatically.
9. If the user chooses to send it, the ordinary Chat send action is performed.
10. The user can report an unsafe or inaccurate draft.
48.5 Detailed acceptance example: people recommendation
1. User opens Discover.
2. Pik Pulse identifies the discovery context.
3. Permitted preferences are retrieved.
4. Age, visibility, block and other eligibility rules are applied.
5. Candidate profiles are retrieved.
6. Explicit filters are applied.
7. Eligible candidates are ranked.
8. Ranking restrictions and diversity controls are applied.
9. Results are displayed with appropriate explanations.
10. User can dismiss, hide, refine or report.
11. A safety restriction overrides the recommendation.
12. The recommendation does not imply that either person is interested in the other.
48.6 Detailed acceptance example: fraud report
1. A user submits a report.
2. The report is assigned a case identifier.
3. The case enters the appropriate triage queue.
4. Relevant permitted evidence is reviewed.
5. Automated risk signals are presented as signals, not proof.
6. A reviewer evaluates cases requiring human judgement.
7. Any action follows the approved policy.
8. The affected user receives an appropriate notice.
9. Eligible appeal options are provided.
10. The case outcome is audited.
Part G — Priorities, governance and final assessment
49. Provisional priority classification
All priorities below are proposals. They do not constitute an approved MVP or release plan.
Priority	Pik AI	Pik Pulse	Pik Trust
P0 — Foundational candidate	Basic assistant, writing drafts, context permissions, output safety, transparency	Basic eligible people/content ranking, explicit filters, block exclusions	Consent, privacy, blocking, reporting, basic moderation, account security
P1 — High-value expansion	Profile assistance, questionnaire assistance, conversation topics, Explore and Grow assistance	Interest-based ranking, activity recommendations, feedback, ranking explanations	Verification, fraud signals, moderator operations, appeals, data export/deletion
P2 — Advanced experience	Context continuity, multilingual assistance, advanced personalisation	Trend detection, advanced diversity, community recommendations, quality monitoring	Advanced fraud intelligence, coordinated-abuse detection, security analytics
P3 — Research-dependent	Advanced AI memory, specialised assistance, additional model integrations	Advanced ranking models, expanded trend intelligence, experimentation	Advanced anomaly detection, additional verification methods, specialised moderation
PX — Prohibited	Autonomous impersonation, covert private-message analysis, relationship prediction	Sensitive-trait ranking, vulnerability exploitation, hidden commercial ranking	Unreviewable consequential enforcement, covert surveillance, discriminatory profiling
49.1 Recommended initial implementation order
Pik Trust foundations should precede advanced intelligence.

Recommended dependency order:
1. Shared identity, account and permission infrastructure.
2. Consent and privacy enforcement.
3. Blocking and reporting.
4. Basic moderation workflows.
5. Security monitoring and incident handling.
6. AI context permissions and output safety.
7. Basic AI assistant and writing assistance.
8. Basic deterministic recommendation eligibility.
9. Initial people and content ranking.
10. Explicit recommendation feedback and controls.
11. Verification and fraud-risk intelligence.
12. Advanced ranking and trend detection.
13. Advanced generative AI and retained context, if approved.
This ordering reduces the risk of building powerful intelligence features before the platform can properly control their inputs, outputs and consequences.
50. Proposed decisions for Prompt 17
Decision ID	Proposed decision	Reason	Status
P17-D01	Pik AI, Pulse and Trust remain separate architectural pillars	Clear ownership	Pending
P17-D02	Deterministic rules are the default for permissions and eligibility	Reliability	Pending
P17-D03	Generative AI is optional and user-initiated	User autonomy	Pending
P17-D04	AI-generated messages must never be sent autonomously	Authorship and consent	Pending
P17-D05	AI context access must be purpose-specific	Privacy	Pending
P17-D06	AI must not covertly analyse private conversations	Privacy and trust	Pending
P17-D07	AI profile assistance uses user-provided information	Data minimisation	Pending
P17-D08	Profile completeness must remain separate from verification	Conceptual clarity	Pending
P17-D09	Profile levels must not indicate honesty or character	Avoid misleading claims	Pending
P17-D10	Questionnaire branching uses approved deterministic rules	Measurement integrity	Pending
P17-D11	AI may clarify questionnaire wording but cannot invent validated scores	Scientific validity	Pending
P17-D12	Pik AI cannot diagnose mental or physical health conditions	Safety boundary	Pending
P17-D13	Connection guidance must not predict love or relationship success	Scientific and ethical limits	Pending
P17-D14	AI-generated drafts require user review	User control	Pending
P17-D15	AI context retention requires a separately approved policy	Privacy	Pending
P17-D16	Pik Pulse owns common ranking infrastructure	Architectural consistency	Pending
P17-D17	Domain pillars own candidate eligibility definitions	Domain separation	Pending
P17-D18	Trust restrictions override recommendation ranking	Safety	Pending
P17-D19	People ranking must use permitted user preferences	Privacy	Pending
P17-D20	Sensitive-trait inference is prohibited	Non-discrimination	Pending
P17-D21	Compatibility indicators must represent limited preference overlap	Accuracy	Pending
P17-D22	Compatibility scores require separate scientific validation	Avoid false precision	Pending
P17-D23	Content ranking must support user controls	Autonomy	Pending
P17-D24	Engagement time must not be the sole ranking objective	Responsible design	Pending
P17-D25	Sponsored recommendations must be clearly labelled	Transparency	Pending
P17-D26	Trend detection should use eligible public signals	Privacy	Pending
P17-D27	Trend detection must include manipulation safeguards	Integrity	Pending
P17-D28	Recommendation feedback must be context-specific	Data minimisation	Pending
P17-D29	Personalisation must provide appropriate reset and opt-out controls	User autonomy	Pending
P17-D30	Fraud signals must not be treated as proof	Fairness	Pending
P17-D31	High-impact fraud enforcement requires suitable review	Due process	Pending
P17-D32	Moderation policy and enforcement belong to Pik Trust	Clear ownership	Pending
P17-D33	High-impact moderation decisions require human oversight or equivalent safeguards	Fairness	Pending
P17-D34	Appeals must be supported for eligible enforcement actions	Accountability	Pending
P17-D35	Blocking must be distinct from reporting and muting	User control	Pending
P17-D36	Privacy settings must be centrally accessible	Usability	Pending
P17-D37	Consent must be granular and purpose-specific	Privacy	Pending
P17-D38	Data export and deletion must be supported	Data rights	Pending
P17-D39	Security monitoring must follow least-privilege access	Security	Pending
P17-D40	Moderation evidence must have restricted access	Confidentiality	Pending
P17-D41	Private communication scanning is not assumed to be part of the architecture	Privacy and legal review	Pending
P17-D42	Safety controls must propagate across all relevant pillars	Consistency	Pending
P17-D43	AI, Pulse and Trust must maintain auditable versions of relevant models and rules	Governance	Pending
P17-D44	All three pillars must provide documented failure and fallback behaviour	Reliability	Pending
51. Research gaps and specialist review
Gap ID	Research question	Why it matters
P17-G01	Which generative AI tasks create demonstrable user value?	Avoid unnecessary AI complexity
P17-G02	Which model providers meet Pik's privacy and security requirements?	Vendor selection
P17-G03	What is the appropriate model-routing strategy?	Cost and reliability
P17-G04	What context can safely be supplied to AI?	Privacy
P17-G05	Should Pik support persistent AI memory?	Data governance
P17-G06	What retention period should apply to AI conversations?	Privacy and compliance
P17-G07	Which languages should be supported initially?	Product scope
P17-G08	How should multilingual output quality be measured?	Quality
P17-G09	How can AI profile assistance preserve user identity and voice?	Authenticity
P17-G10	Which questionnaire instruments can legally and scientifically be adapted?	Psychometric validity
P17-G11	Which adaptive questionnaire methods preserve measurement validity?	Scientific reliability
P17-G12	What AI-generated content requires explicit labelling?	Transparency
P17-G13	What model evaluations are appropriate for relationship-related prompts?	Safety
P17-G14	How should harmful AI output be independently assessed?	Governance
P17-G15	What data can support useful people recommendations without sensitive inference?	Responsible ranking
P17-G16	Which recommendation metrics best reflect user-perceived relevance?	Product value
P17-G17	What fairness metrics are suitable for people discovery?	Non-discrimination
P17-G18	How should ranking explanations be tested for accuracy?	Explainability
P17-G19	How should users reset personalisation comprehensively?	User control
P17-G20	What ranking fallback should operate when ML services fail?	Reliability
P17-G21	What public data can legitimately support trend detection?	Data rights
P17-G22	How should coordinated trend manipulation be identified?	Platform integrity
P17-G23	What trend freshness threshold is appropriate?	Accuracy
P17-G24	What constitutes an appropriate diversity objective for recommendations?	Quality
P17-G25	Which fraud patterns are relevant to the Indian launch market?	Local relevance
P17-G26	Which verification providers offer appropriate Indian coverage?	Identity verification
P17-G27	What verification information should Pik retain?	Data minimisation
P17-G28	How should suspected impersonation cases be investigated?	Fairness
P17-G29	What fraud-risk signals are sufficiently reliable to justify friction?	False positives
P17-G30	What moderation taxonomy should Pik adopt?	Policy quality
P17-G31	Which content categories need automated triage?	Operational efficiency
P17-G32	What moderation cases require human review?	Governance
P17-G33	What appeal timelines and service levels are reasonable?	User protection
P17-G34	How should moderator access be monitored?	Insider-risk protection
P17-G35	What evidence retention is legally necessary?	Compliance
P17-G36	What privacy and security obligations apply to private communications?	Legal review
P17-G37	What data retention and deletion architecture is appropriate?	Privacy
P17-G38	What incident response procedures are necessary for a social platform?	Security
P17-G39	What age assurance and age-eligibility approach is appropriate?	Child safety
P17-G40	Which regional legal requirements must be supported before international expansion?	Global readiness
P17-G41	What operational staffing is required for moderation and appeals?	Cost and feasibility
P17-G42	What independent audits should be conducted on AI and ranking systems?	Accountability
P17-G43	What security testing and penetration-testing standards should Pik adopt?	Security
P17-G44	What accessibility requirements apply to AI and Trust workflows?	Inclusion
52. Risk register
Risk ID	Risk	Potential impact	Required mitigation
P17-R01	AI hallucinations	Misleading advice	Output validation and uncertainty
P17-R02	Private context leakage	Severe privacy breach	Context isolation and access control
P17-R03	AI impersonation	Loss of authenticity	Draft-only communication
P17-R04	Invalid psychological interpretation	User harm	Scientific and policy boundaries
P17-R05	Model-provider dependency	Service disruption	Provider abstraction and fallback
P17-R06	Excessive AI costs	Unsustainable operating costs	Usage monitoring and model routing
P17-R07	Poor multilingual performance	Unequal user experience	Language-specific testing
P17-R08	Unvalidated adaptive questionnaires	Invalid results	Approved measurement logic
P17-R09	Recommendation discrimination	Unfair exposure	Fairness testing
P17-R10	Ranking manipulation	Platform integrity loss	Anti-abuse controls
P17-R11	Engagement optimisation	Compulsive use and reduced trust	Balanced recommendation objectives
P17-R12	Hidden sponsored ranking	Loss of transparency	Explicit labels
P17-R13	Trend misinformation	Harmful amplification	Source validation and moderation
P17-R14	Fraud false positives	Legitimate users restricted	Review and appeal
P17-R15	Fraud false negatives	Users exposed to scams	Layered detection and reporting
P17-R16	Automated moderation errors	Unfair restrictions	Human oversight and appeal
P17-R17	Moderator misuse	Privacy breach	Least privilege and audit
P17-R18	Weak consent implementation	Unauthorised processing	Purpose-specific consent enforcement
P17-R19	Incomplete deletion propagation	Data remains exposed	Lifecycle verification
P17-R20	Security incident	Account or data compromise	Incident response and monitoring
P17-R21	Unclear verification claims	False trust	Explicit scope of verification
P17-R22	Excessive private-message inspection	Loss of user trust	Strict privacy boundary
P17-R23	AI and ranking vendor changes	Behavioural inconsistency	Versioning and evaluation
P17-R24	Inadequate moderation staffing	Delayed safety response	Capacity planning
P17-R25	Regional legal differences	Regulatory exposure	Jurisdiction-specific review
53. Governance and operational ownership
53.1 Proposed ownership
Responsibility	Proposed owner
AI product requirements	Pik AI product owner
AI model selection	AI/ML engineering
AI evaluation	AI quality and safety
AI context permissions	Privacy and platform security
Recommendation product goals	Pik Pulse product owner
Ranking models	Recommendation engineering
Ranking fairness	Responsible AI and governance
Trust policies	Trust and Safety leadership
Moderation decisions	Authorised moderation operations
Security architecture	Security engineering
Data rights	Privacy/legal function
Incident response	Security and Trust operations
Appeals	Independent authorised review function
Audit	Internal governance and independent review where appropriate
53.2 Governance gates
No advanced AI, ranking or safety feature should proceed directly from prototype to production without the applicable gates.
1. Product-purpose approval.
2. Data-source and permissions review.
3. Privacy assessment.
4. Security review.
5. Scientific or statistical validity assessment, where relevant.
6. Model or rule evaluation.
7. Fairness and abuse testing.
8. User-experience testing.
9. Human-oversight definition.
10. Incident and rollback plan.
11. Monitoring plan.
12. Release approval.
53.3 Model and rule governance
For every deployed model or important rule set, record:
- Owner.
- Purpose.
- Supported use cases.
- Prohibited use cases.
- Input categories.
- Output categories.
- Version.
- Evaluation results.
- Known limitations.
- Applicable policies.
- Deployment date.
- Monitoring owner.
- Rollback procedure.
- Review date.
Model changes must not silently change the meaning of a profile level, recommendation explanation, risk category or moderation decision.
54. Prompt 17 completeness audit
Required subject from planning document	Coverage
AI assistance	Covered
Conversational assistance	Covered
Profile intelligence	Covered
Questionnaire intelligence	Covered
Recommendations	Covered
Content ranking	Covered
People ranking	Covered
Trend detection	Covered
Safety intelligence	Covered
Fraud prevention	Covered
Privacy controls	Covered
Security monitoring	Covered
Moderation	Covered
Explainability	Covered
AI versus deterministic rules	Covered
Explicit user control	Covered
55. Final architectural assessment
Prompt 17 complete
Report: Pik AI, Pik Pulse and Pik Trust Decomposition

Pik AI
- Assistant interface and conversations.
- Writing and communication assistance.
- Profile and questionnaire intelligence.
- Discovery and connection guidance.
- Explore and Grow assistance.
- Context and permission management.
- Output safety and transparency.
Pik Pulse
- Recommendation infrastructure.
- People and content ranking.
- Interest and compatibility signals.
- Activity and community recommendations.
- Trend detection.
- Feedback and preference learning.
- Ranking controls and explainability.
Pik Trust
- Trust policy management.
- Verification.
- Fraud and spam intelligence.
- Content moderation.
- Reporting and blocking.
- Privacy and consent.
- Security monitoring.
- Appeals and moderation operations.
- Safety Centre.
Shared deliverables
- Intelligence method classification.
- User-control register.
- Human-oversight matrix.
- Cross-pillar dependency map.
- Conflict register.
- Conceptual data entities.
- System functions and event catalogue.
- Workflows and state models.
- Edge cases.
- Non-functional requirements.
- Acceptance criteria.
- Priority proposals.
- Decisions and research gaps.
Decomposition: COMPLETED

Owner approval: PENDING

Scientific, privacy and security review: REQUIRED

Technical feasibility: REQUIRES STAGE 5

Architecture: NOT STARTED

Application development: NOT AUTHORISED
56. Final design conclusion
The three pillars should operate as a controlled intelligence system rather than an unrestricted AI layer.
- Pik AI helps users think, write, understand and organise.
- Pik Pulse helps users discover relevant people, content and experiences.
- Pik Trust protects users, their data and the integrity of those interactions.
The most important architectural decision is that intelligence does not create authority.

AI does not acquire the right to act on behalf of a user. Recommendations do not acquire the right to override user preferences. Risk detection does not acquire the right to declare a person guilty. Verification does not acquire the right to declare a person trustworthy.

Pik should use automation to improve usefulness and operational consistency while preserving user autonomy, explainability, privacy and meaningful human oversight.
Next — Prompt 18: Shared Platform and Universal Microfeatures
This report will decompose the shared infrastructure supporting all ten pillars:
- Onboarding and authentication.
- Account management.
- Notifications and settings.
- Accessibility and localisation.
- Subscriptions and payments.
- Support and administration.
- Moderation tools.
- Analytics.
- Media storage.
- Search infrastructure.
- Shared platform services.
- Universal microfeatures, including keyboard interactions, gestures, haptics, loading states, empty states, error recovery, confirmations, undo, retries and offline behaviour.
Stage 2 progress: 7 of 10 prompts complete.

Application development remains unauthorised. No interim Markdown file or combined master file has been created.

next
Worked for 5m 35s
Stage 2 — Complete Feature Decomposition
