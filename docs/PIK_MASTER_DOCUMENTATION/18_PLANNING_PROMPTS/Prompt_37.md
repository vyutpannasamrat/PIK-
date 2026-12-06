PROMPT 37 — COMPLETE SCREEN INVENTORY AND DESIGN SPECIFICATIONS
Objective: Produce a comprehensive screen inventory for every pillar. For each screen define purpose, user type, entry conditions, layout regions, components, content hierarchy, actions, navigation, states, responsive rules and related feature IDs. Identify modal screens, bottom sheets, drawers, overlays, contextual menus and reusable components.

Product: Pik — Pik Prema Ishq Kadal
Platform priority: Android-first
Deliverable: Master screen inventory and screen-level design specification framework.
Status: Design specification; no application code.
1. Purpose and scope
Prompt 37 converts Pik's product architecture and UX journeys into a screen-level design blueprint.

Prompts 31–36 establish navigation and the major user journeys. This prompt consolidates those journeys into a single inventory that can be used by:
- Product designers.
- UX researchers.
- UI designers.
- Product managers.
- Android developers.
- Backend architects.
- QA engineers.
- Accessibility specialists.
- Privacy and security reviewers.
The objective is to eliminate ambiguity about what screens Pik needs, what each screen does, how users reach them, and how they behave in different states.

A screen is not necessarily a separate full-page destination. Pik will also contain:
- Full-screen pages.
- Tabs.
- Bottom sheets.
- Dialogs.
- Drawers.
- Contextual menus.
- Full-screen overlays.
- Inline panels.
- Embedded screen sections.
- System permission handoffs.
- External application handoffs.
These must be inventoried because they represent real user interactions and require design, implementation and testing.
1.1 Inventory coverage
The inventory covers all ten Pik pillars.
Pillar	Screen namespace	Primary responsibility
Discover	DSC	People and profile discovery
Connect	CON	Connection requests and development
Chat	CHT	Private and group communication
Social	SOC	Feed, publishing and communities
Explore	EXP	Places, activities and experiences
Grow	GRO	Goals, routines, promises and memories
Pik AI	PAI	User-directed AI assistance
Pik Pulse	PLS	Recommendations and discovery ranking
Pik Trust	TRU	Safety, privacy and security
Shared Platform	SHP	Account, settings and universal functionality
Important: Screen IDs in this report are proposed UX identifiers. They do not replace the previously established feature IDs. Exact feature-ID traceability must be completed against the approved master feature catalogue before design sign-off.
2. Master screen specification standard
Every screen must follow the same specification structure.
2.1 Mandatory specification fields
Field	Required information
Screen ID	Unique stable identifier
Screen name	Recognisable screen title
Pillar	Owning product pillar
Purpose	User problem the screen solves
Primary user	Intended user type
Entry conditions	What must happen before opening
Entry points	Navigation, deep link, notification or contextual action
Layout regions	Header, body, footer, overlays
Components	Cards, lists, inputs, media, controls
Content hierarchy	Primary, secondary and supporting information
Primary action	Main intended action
Secondary actions	Other available actions
Navigation	Where actions and back navigation lead
States	Loading, empty, error, offline, pending, restricted, etc.
Permissions	Data or device permissions required
Privacy	Visibility, sharing and retention implications
Accessibility	Screen-reader, scaling, contrast and interaction requirements
Responsive rules	Behaviour across screen sizes and orientations
Related feature IDs	Traceability to the master feature catalogue
Analytics events	Permitted UX measurement events
Acceptance criteria	Observable conditions for completion
2.2 Screen specification principles
1. One screen should have one clearly identifiable primary purpose.
2. Primary actions must be visually distinguishable from secondary actions.
3. Destructive actions must require appropriate confirmation.
4. Permission requests must be contextual.
5. Empty states must explain what users can do next.
6. Error states must offer a recovery path wherever possible.
7. Important actions must not depend solely on gestures.
8. Screen-reader users must receive equivalent information and functionality.
9. Privacy-sensitive information must not be exposed in notification previews by default.
10. Navigation must remain predictable across pillars.
2.3 Standard layout anatomy
System status and app bar

Back · Title · Contextual actions
PRIMARY CONTENT REGION
Main content

Information, media, cards, lists or forms
Supporting content

Explanations, metadata and secondary controls
Primary action region

Main CTA · Secondary action
Global navigation

Pik's primary navigation destinations
Not every screen needs every region. Full-screen media, chat and immersive experiences may use different layouts, but must preserve accessibility and navigation consistency.
3. Master screen inventory
The following inventory is the proposed design baseline. Screens with similar purposes may later be combined during prototyping, but they must not be removed without checking their distinct requirements.
3.1 Discover — people and profile discovery
12
ID	Screen	Purpose	Primary actions
DSC-001	Discover Home	Main people-discovery entry	Browse, search, filter
DSC-002	People Search	Search people	Search, clear, open profile
DSC-003	Discovery Filters	Refine eligible discovery results	Apply, reset
DSC-004	Discovery Results	Display matching profiles	View, dismiss, save
DSC-005	Profile Preview	Show a compact profile	Open full profile
DSC-006	Full Profile	Display profile information	Follow, connect, report
DSC-007	Profile Interests	Explore selected interests	Open related content
DSC-008	Profile Questions	Display voluntary profile answers	View permitted answers
DSC-009	Profile Verification Details	Explain verification status	Review verification
DSC-010	Profile Privacy Preview	Show what others can see	Review visibility
DSC-011	Connection Intent Selector	Select intended connection type	Choose intent
DSC-012	Connection Request Composer	Prepare a request	Write, submit
DSC-013	Request Sent	Confirm request submission	View status, cancel
DSC-014	Discovery Saved List	Review saved profiles	Open, remove
DSC-015	Discovery Preferences	Configure discovery	Save preferences
DSC-016	Discovery Empty State	Explain unavailable results	Adjust filters
DSC-017	Discovery Restricted State	Explain eligibility or access restriction	Review guidance
Primary user: Registered users who meet the relevant eligibility requirements.

Entry conditions: Account setup completed, discovery available and required permissions or preferences established.

Layout and content hierarchy:
1. Screen title and search.
2. Discovery categories or intent controls.
3. Profile cards or result list.
4. Relevant profile information.
5. Contextual actions.
6. Discovery feedback controls.
Primary navigation: Discover Home → Results → Profile Preview → Full Profile → Follow or Connect.

Important boundaries:
- Follow and Connect must be distinct actions.
- A profile view must not automatically create a connection.
- Dating eligibility must be enforced independently of general social discovery.
- Filters must not expose or infer prohibited sensitive traits.
- Compatibility information must not imply guaranteed outcomes.
Responsive rules: Profile cards should adapt between single-column mobile layouts and wider tablet layouts. Profile media must preserve its aspect ratio without hiding relevant profile information.

Related feature domains: Profile management, search, filters, interests, discovery, follow graph, connection requests, verification, privacy and Trust.
3.2 Connect — connection lifecycle and relationship management
15
ID	Screen	Purpose	Primary actions
CON-001	Connections Home	Manage connections	Open, search
CON-002	Incoming Requests	Review received requests	Accept, decline
CON-003	Outgoing Requests	Review sent requests	View, cancel
CON-004	Request Detail	Inspect a request	Accept, decline, report
CON-005	Connection Confirmation	Confirm mutual connection	Continue
CON-006	Connection Detail	View connection information	Chat, manage
CON-007	Connection Portal	Shared connection workspace	Open modules
CON-008	Connection Intent	Review mutually stated intentions	Update, confirm
CON-009	Relationship Progression	Manage voluntary progression	Confirm, leave unchanged
CON-010	Shared Goals	Manage agreed goals	Create, update
CON-011	Shared Promises	Review shared commitments	Accept, edit, complete
CON-012	Shared Expenses	Track agreed shared costs	Add, review
CON-013	Expense Detail	Inspect an expense	Edit, acknowledge
CON-014	Gift Record	Track a voluntary gift	Add, view
CON-015	Shared Memories	Review shared memories	Add, remove
CON-016	Connection Calendar	Review shared events	Add, edit
CON-017	Connection Settings	Manage connection permissions	Update
CON-018	Connection Privacy	Control shared information	Change access
CON-019	Connection Pause	Temporarily adjust interaction	Confirm
CON-020	Connection End	End a connection	Confirm, block, report
CON-021	Connection History	Review available history	View
CON-022	Connection Removed	Explain unavailable connection	Return, manage
Primary user: Two users with an established mutual connection, or users managing pending requests.

Entry conditions: The account is eligible to use Connect. Shared modules require a valid connection and, where appropriate, mutual participation.

Layout and content hierarchy:
- Connection identity and current status.
- Mutually available modules.
- Shared information and activity.
- Individual and mutual controls.
- Privacy and safety actions.
Critical interaction rules:
1. Connection progression must never be automatic.
2. Both users must explicitly confirm any mutual status change.
3. A unilateral promise must not be displayed as mutually accepted.
4. Gifts must not be treated as debts.
5. Expenses must distinguish proposed, acknowledged and settled states.
6. Ending a connection must not automatically delete another user's private records.
7. Shared memories must respect contributor and visibility permissions.
Responsive rules: Connection Portal should use a vertically structured mobile dashboard. Financial summaries and shared records must remain readable without horizontal scrolling.

Related feature domains: Connection graph, requests, mutual status, Portal, shared goals, promises, expenses, gifts, memories, calendar, privacy and connection lifecycle.
3.3 Chat — private and group communication
13
ID	Screen	Purpose	Primary actions
CHT-001	Chat Home	List conversations	Open, search
CHT-002	Conversation	Display messages	Send, reply
CHT-003	Message Search	Find messages	Search, open result
CHT-004	Message Details	Show message information	Review status
CHT-005	Message Composer	Enter message	Send, attach
CHT-006	Attachment Picker	Select media or files	Attach
CHT-007	Media Preview	Review selected media	Send, cancel
CHT-008	Image Viewer	Display shared images	Save where allowed
CHT-009	Video Viewer	Play shared videos	Play, pause
CHT-010	Voice Recording	Record voice note	Preview, send
CHT-011	Voice Playback	Play received audio	Play, pause
CHT-012	Call Preparation	Prepare audio/video call	Start, cancel
CHT-013	Audio Call	Manage audio call	Mute, end
CHT-014	Video Call	Manage video call	Camera, mute, end
CHT-015	Call History	Review call records	Open
CHT-016	Conversation Info	Manage chat details	Settings
CHT-017	Group Chat	Display group conversation	Send, manage
CHT-018	Create Group	Create group	Select members
CHT-019	Group Details	Manage group information	Edit
CHT-020	Group Members	Review membership	Manage
CHT-021	Group Invitations	Manage invitations	Accept, decline
CHT-022	Pinned Messages	Review pinned messages	Open, unpin
CHT-023	Archived Chats	Review archived conversations	Restore
CHT-024	Muted Conversations	Manage muted chats	Unmute
CHT-025	Chat Themes	Configure appearance	Apply
CHT-026	Chat Translation	Translate selected text	Translate, original
CHT-027	Chat Transcription	Transcribe selected audio	Review
CHT-028	AI Draft Assistance	Generate a draft	Edit, copy
CHT-029	Chat Topic Suggestions	Show permitted conversation prompts	Select, dismiss
CHT-030	Chat Games	Open available games	Start, leave
CHT-031	Chat Safety Menu	Access safety controls	Block, report
CHT-032	Chat Privacy Settings	Configure chat privacy	Update
CHT-033	Blocked Conversation	Explain restricted interaction	Review settings
Primary user: Individual users and eligible group participants.

Entry conditions: Authenticated account; valid conversation access; call and media features subject to permissions.

Layout and content hierarchy:
1. Conversation identity.
2. Message history.
3. Delivery and message state indicators.
4. Composer.
5. Attachment and action controls.
6. Conversation settings.
Important interaction requirements:
- Sent, delivered, read, failed and pending states must be distinguishable.
- Editing and deletion must communicate their actual scope.
- Message search must respect access permissions.
- Voice and video controls must remain accessible.
- AI-generated text must remain an editable draft.
- Topic suggestions must not rely on covert analysis of private conversations.
- Block and report must be available without requiring users to navigate away from the conversation.
Responsive rules: The conversation layout must prioritise message readability, keyboard behaviour, composer visibility and safe-area handling. On larger screens, a conversation list and active conversation may appear side by side.

Related feature domains: Messaging, media, delivery states, voice, calls, groups, search, translation, transcription, AI assistance, games, notifications, privacy and safety.
3.4 Social — feed, publishing and communities
13
ID	Screen	Purpose	Primary actions
SOC-001	Social Home	Main feed	Browse
SOC-002	Feed Detail	Open a post	React, comment
SOC-003	Post Composer	Create a post	Write, publish
SOC-004	Media Selection	Select post media	Add, remove
SOC-005	Post Preview	Review content	Edit, publish
SOC-006	Post Audience	Select visibility	Set audience
SOC-007	Post Published	Confirm publication	View post
SOC-008	Post Detail	Display full post	Interact
SOC-009	Comments	View discussion	Comment, react
SOC-010	Comment Composer	Write a comment	Submit
SOC-011	Comment Thread	Display replies	Reply
SOC-012	Share Sheet	Share eligible content	Share
SOC-013	Saved Posts	Review saved content	Open, remove
SOC-014	Liked Content	Review liked content	Open
SOC-015	Stories Home	View Stories	Open
SOC-016	Story Viewer	Display Story	React, reply
SOC-017	Story Composer	Create Story	Add media
SOC-018	Story Preview	Review Story	Publish
SOC-019	Story Audience	Configure Story visibility	Save
SOC-020	Short Video Feed	View short videos	Browse
SOC-021	Video Detail	View video information	Interact
SOC-022	Video Composer	Create short video	Edit
SOC-023	Social Search	Search social content	Search
SOC-024	Hashtag Detail	Browse hashtag content	Follow
SOC-025	Social Notifications	Review activity	Open
SOC-026	Followers	Review followers	Manage
SOC-027	Following	Review followed accounts	Manage
SOC-028	Community Discovery	Find communities	Browse
SOC-029	Community Detail	View community	Join
SOC-030	Community Feed	View community content	Participate
SOC-031	Create Community	Establish community	Configure
SOC-032	Community Members	Manage members	Invite, remove where authorised
SOC-033	Community Rules	Read rules	Acknowledge
SOC-034	Community Settings	Manage community	Update
SOC-035	Community Moderation	Manage moderation	Review
SOC-036	Poll Detail	Participate in poll	Vote
SOC-037	Social Privacy	Manage publishing visibility	Update
SOC-038	Social Reporting	Report content	Submit
Primary user: Registered users, followers, creators and community members.

Entry conditions: Account eligibility and content permissions satisfied.

Content hierarchy:
- Feed content or media.
- Creator identity.
- Caption and supporting information.
- Reactions and discussion.
- Sharing and saving actions.
- Visibility and reporting controls.
Important boundaries:
- Content visibility must follow the selected audience.
- Sharing must respect original content permissions.
- Paid placements must be labelled.
- Feed ranking must not equate engagement with content quality.
- Community membership and moderation permissions must be clear.
- Stories and short videos must provide accessible alternatives where possible.
Responsive rules: Media should adapt to available width without cropping essential content. Text scaling must not make reaction or reporting controls inaccessible.

Related feature domains: Feed, publishing, media, Stories, video, reactions, comments, sharing, followers, communities, search, privacy, Pulse and Trust.
3.5 Explore — places, activities, dates, festivals and travel
15
ID	Screen	Purpose	Primary actions
EXP-001	Explore Home	Main experience-discovery entry	Browse
EXP-002	Explore Categories	Browse discovery categories	Select
EXP-003	Place Search	Search destinations and venues	Search
EXP-004	Place Results	Display matching places	Open
EXP-005	Place Detail	Show venue information	Save, plan
EXP-006	Place Map	Display geographic results	Select location
EXP-007	Place Filters	Refine place results	Apply
EXP-008	Activity Discovery	Discover activities	Browse
EXP-009	Activity Detail	Explain an activity	Save, plan
EXP-010	Date Inspiration	Discover date ideas	Explore
EXP-011	Date Plan Builder	Create a shared plan	Add activities
EXP-012	Date Plan Detail	Review plan	Edit, share
EXP-013	Shared Plan Invitation	Invite another participant	Accept, decline
EXP-014	Plan Participants	Review participants	Manage
EXP-015	Plan Budget	Set estimated budget	Edit
EXP-016	Expense Estimate	Review cost estimates	Adjust
EXP-017	Availability Selection	Select suitable time	Confirm
EXP-018	Calendar Handoff	Create an external calendar event	Continue
EXP-019	Festival Discovery	Browse festivals	Explore
EXP-020	Festival Detail	Explain festival and activities	Save
EXP-021	Festival Preferences	Configure festival interests	Update
EXP-022	Festival Reminder	Configure reminder	Save
EXP-023	Outfit Discovery	Browse outfit inspiration	Save
EXP-024	Outfit Detail	Review an outfit idea	Save, share
EXP-025	Outfit Coordination	Coordinate voluntarily	Share
EXP-026	Travel Discovery	Browse travel ideas	Explore
EXP-027	Destination Detail	Review destination information	Save
EXP-028	Travel Itinerary Builder	Organise a trip	Add stops
EXP-029	Itinerary Detail	Review itinerary	Edit, share
EXP-030	Travel Preferences	Configure travel preferences	Save
EXP-031	Saved Experiences	Review saved places and activities	Open, remove
EXP-032	Explore Recommendations	Review suggested experiences	Feedback
EXP-033	External Booking Handoff	Continue to an external provider	Open provider
EXP-034	Explore Location Permission	Explain location access	Allow, decline
EXP-035	Explore Empty and Restricted States	Explain unavailable results	Adjust, retry
Primary user: Individual users and users planning shared activities.

Entry conditions: Explore access; location access is optional and must be requested only when relevant.

Layout and content hierarchy:
1. Category and search controls.
2. Recommended or searched experiences.
3. Location and relevant filters.
4. Venue or activity information.
5. Save and planning actions.
6. Shared planning and budget information where applicable.
Important interaction requirements:
- Manual location search must remain available.
- Approximate and precise location must be explained separately.
- Location discovery must not imply live location sharing.
- Shared plans must distinguish draft, proposed, accepted and confirmed states.
- Cost estimates must be labelled as estimates.
- External booking must be identified as an external handoff.
- Festival interest must not be treated as evidence of religious belief.
- Travel information must not be presented as an emergency or safety guarantee.
Responsive rules: Maps may use full-screen mode on phones and split layouts on larger screens. List alternatives must remain available for users who cannot use maps.

Related feature domains: Place discovery, maps, activities, date planning, budgets, availability, calendar, festivals, outfits, travel, saved items, location permissions and recommendations.
3.6 Grow — personal development and shared experiences
14
ID	Screen	Purpose	Primary actions
GRO-001	Grow Home	Personal growth dashboard	Browse
GRO-002	Goal Discovery	Explore goal ideas	Select
GRO-003	Goal Creation	Create a goal	Save
GRO-004	Goal Detail	Review a goal	Update
GRO-005	Goal Progress	Record progress	Check in
GRO-006	Shared Goal	Manage a mutual goal	Update
GRO-007	Routine Home	View routines	Open
GRO-008	Routine Creation	Create routine	Save
GRO-009	Routine Detail	Review routine	Edit
GRO-010	Routine Check-in	Record completion	Complete, skip
GRO-011	Routine History	Review past activity	Browse
GRO-012	Promise Home	View promises	Open
GRO-013	Promise Creation	Propose a promise	Submit
GRO-014	Promise Detail	Review promise terms	Accept, decline
GRO-015	Promise Update	Modify a promise	Propose change
GRO-016	Promise Completion	Record completion	Confirm
GRO-017	Memory Home	Review memories	Browse
GRO-018	Memory Creation	Add a memory	Save
GRO-019	Memory Detail	View a memory	Edit, share
GRO-020	Memory Privacy	Manage memory visibility	Update
GRO-021	Bucket List	Manage future experiences	Add, complete
GRO-022	Bucket List Detail	Review an item	Update
GRO-023	Games Home	Browse available games	Start
GRO-024	Game Detail	Explain game rules	Play
GRO-025	Game Session	Participate in a game	Respond
GRO-026	Reflection Home	Access private reflection	Open
GRO-027	Reflection Entry	Create a private entry	Save
GRO-028	Reflection History	Review entries	Browse
GRO-029	Growth Reminders	Configure reminders	Save
GRO-030	Growth Settings	Configure growth preferences	Update
GRO-031	Personal Progress	Review personal progress	Explore
GRO-032	Shared Progress	Review mutual progress	View
Primary user: Individual users and voluntarily participating connections.

Entry conditions: Grow access; shared functionality requires relevant mutual permissions.

Layout and content hierarchy:
- Goal or activity title.
- User-defined purpose.
- Progress or status.
- Optional reminders.
- Relevant history.
- Privacy and sharing controls.
Important interaction requirements:
- Goal completion is controlled by the user.
- Routines must support skipped and paused states.
- Streaks must be optional and non-punitive.
- Private reflections must remain private by default.
- A shared promise requires explicit acceptance before being displayed as mutual.
- Changes to accepted commitments must be visible to affected participants.
- Games and challenges must not create social pressure.
Responsive rules: Progress charts and timelines must remain understandable on small screens. Text and numbers must not rely solely on colour to communicate status.

Related feature domains: Goals, routines, promises, reminders, memories, bucket lists, games, reflection, progress, privacy and shared activities.
3.7 Pik AI — assistance and user-controlled generation
11
ID	Screen	Purpose	Primary actions
PAI-001	AI Home	Introduce AI capabilities	Select task
PAI-002	AI Assistant	Main interaction	Enter request
PAI-003	AI Task Selector	Choose assistance type	Select
PAI-004	AI Context Selector	Choose permitted context	Select, remove
PAI-005	AI Permission Explanation	Explain context processing	Continue, cancel
PAI-006	AI Generation	Show generation state	Cancel where supported
PAI-007	AI Output	Display generated result	Review
PAI-008	AI Draft Editor	Edit generated text	Save, copy
PAI-009	AI Revision	Request changes	Regenerate
PAI-010	AI Translation	Translate selected text	Review
PAI-011	AI Summary	Display a summary	Edit, copy
PAI-012	AI Explanation	Explain output and limitations	Review
PAI-013	AI History	Review available AI interactions	Open
PAI-014	AI History Detail	Review a prior interaction	Reuse, delete where supported
PAI-015	AI Settings	Configure AI use	Update
PAI-016	AI Feedback	Submit feedback	Send
PAI-017	AI Restriction	Explain unsupported request	Return
PAI-018	AI Error	Explain generation failure	Retry
PAI-019	AI Data Controls	Manage applicable AI data permissions	Review
PAI-020	AI First-use Education	Explain responsible use	Continue
Primary user: Registered users who choose to use AI assistance.

Entry conditions: AI feature availability and required context permissions.

Layout and content hierarchy:
1. Task or conversation context.
2. User input.
3. Context permissions.
4. Generated output.
5. Revision and correction controls.
6. Relevant limitation and privacy explanations.
Important interaction requirements:
- No automatic message sending.
- No automatic publishing.
- No silent use of unrelated private context.
- No claims that AI knows another person's feelings or intentions.
- No impersonation.
- No unsupported diagnosis.
- Generated content must be identifiable as generated.
- AI outputs must be reviewable and discardable.
Responsive rules: The assistant should support small-screen keyboard layouts, large text, voice accessibility alternatives and tablet layouts with optional context panels.

Related feature domains: AI assistance, generation, context permissions, history, translation, transcription, drafting, feedback, AI governance and privacy.
3.8 Pik Pulse — recommendations and personalisation
11
ID	Screen	Purpose	Primary actions
PLS-001	Pulse Home	Main recommendation experience	Browse
PLS-002	Recommendation Detail	Inspect recommendation	Open
PLS-003	Why This Recommendation	Explain contributing factors	Review
PLS-004	Recommendation Feedback	Provide feedback	Select reason
PLS-005	Interest Preferences	Manage selected interests	Update
PLS-006	Recommendation Categories	Manage categories	Select
PLS-007	Personalisation Settings	Configure ranking preferences	Save
PLS-008	Personalisation Pause	Pause eligible personalisation	Confirm
PLS-009	Recommendation Reset	Reset eligible preferences	Confirm
PLS-010	Content Diversity	Configure discovery diversity	Update
PLS-011	Repeated Content Controls	Reduce repetition	Update
PLS-012	Sensitive Content Controls	Manage eligible content restrictions	Update
PLS-013	Sponsored Content Explanation	Explain paid placement	Review
PLS-014	Personalisation Data View	Review available preference data	Inspect
PLS-015	Recommendation History	Review eligible prior recommendations	Browse
PLS-016	Recommendation Error	Explain unavailable recommendation service	Retry
Primary user: Users who browse eligible Pik recommendations.

Entry conditions: Recommendation functionality enabled; applicable eligibility and privacy controls satisfied.

Layout and content hierarchy:
1. Recommendation content.
2. Explanation control.
3. Feedback actions.
4. Personalisation controls.
5. Sponsored-content labels where applicable.
Important interaction requirements:
- Recommendations must not imply guaranteed compatibility.
- Feedback must have clear consequences.
- Not interested must remain distinct from block.
- Recommendation explanations must reflect actual factors.
- Sponsored content must be labelled.
- Users must have meaningful personalisation controls.
- Private messages must not be silently analysed for recommendation purposes.
Responsive rules: Recommendation cards must support accessible media sizing, text scaling and predictable feed navigation. Content must not move unexpectedly while a user is interacting with it.

Related feature domains: Recommendation retrieval, ranking, feedback, preference management, diversity, transparency, commercial ranking and data governance.
3.9 Pik Trust — safety, moderation, privacy and security
14
ID	Screen	Purpose	Primary actions
TRU-001	Trust Centre	Central safety destination	Select section
TRU-002	Verification Overview	Explain verification	Start
TRU-003	Verification Method	Select method	Continue
TRU-004	Verification Consent	Explain data use	Consent, cancel
TRU-005	Verification Submission	Submit required material	Submit
TRU-006	Verification Status	Display result	Review
TRU-007	Verification Help	Explain issues	Request help
TRU-008	Safety Guidance	Provide safety information	Browse
TRU-009	Safety Warning	Display contextual warning	Review actions
TRU-010	Report Target	Select item to report	Continue
TRU-011	Report Category	Select reason	Continue
TRU-012	Report Details	Explain incident	Submit details
TRU-013	Report Evidence	Select supporting evidence	Attach
TRU-014	Report Review	Review report payload	Submit
TRU-015	Report Confirmation	Confirm submission	View status
TRU-016	Report History	Review submitted reports	Open
TRU-017	Report Detail	Review report status	View
TRU-018	Moderation Notice	Explain account or content action	Review
TRU-019	Moderation Detail	Display relevant decision information	Appeal where eligible
TRU-020	Appeal Composer	Submit appeal	Send
TRU-021	Appeal Status	Review appeal	Open
TRU-022	Blocked Accounts	Manage blocks	Unblock
TRU-023	Block Confirmation	Explain block consequences	Confirm
TRU-024	Privacy Dashboard	Central privacy settings	Open category
TRU-025	Profile Visibility	Manage profile access	Save
TRU-026	Discovery Privacy	Manage discoverability	Save
TRU-027	Location Privacy	Manage location permissions	Save
TRU-028	AI Data Permissions	Review AI context access	Update
TRU-029	Recommendation Data	Review recommendation settings	Update
TRU-030	Social Privacy	Manage audience settings	Save
TRU-031	Consent History	Review relevant consent records	Inspect
TRU-032	Data Export	Request data export	Submit
TRU-033	Data Deletion	Request eligible deletion	Confirm
TRU-034	Security Dashboard	Review account protection	Open
TRU-035	Active Sessions	Review active sessions	Sign out
TRU-036	Session Detail	Inspect a session	End session
TRU-037	Login Activity	Review recent login events	Inspect
TRU-038	Authentication Settings	Manage account authentication	Update
TRU-039	Recovery Methods	Manage recovery options	Update
TRU-040	Security Alert	Explain a security event	Review
TRU-041	Account Recovery	Recover access	Continue
TRU-042	Trust Help	Access support guidance	Browse
Primary user: All account holders, with additional moderation interfaces for authorised personnel.

Entry conditions: Trust features are accessible from relevant surfaces. Certain actions require authentication or additional verification.

Layout and content hierarchy:
- Clear safety or security context.
- Relevant status or policy information.
- Immediate available actions.
- Explanation of consequences.
- Help or appeal path.
Important interaction requirements:
- Reporting must not require blocking.
- Blocking must not require reporting.
- Verification must identify the method used.
- Moderation notices must distinguish automated and human review.
- Appeals must have clear eligibility and status.
- Reporter identity must be protected where appropriate.
- Privacy settings must describe actual system behaviour.
- Account recovery must avoid exposing sensitive account details.
Responsive rules: Trust actions must remain accessible in compact layouts and under large text settings. Critical actions must not be hidden behind swipe-only interactions.

Related feature domains: Verification, safety, reporting, evidence, moderation, appeals, blocking, privacy, consent, data export, deletion, sessions, authentication and account recovery.
3.10 Shared Platform — account, navigation and universal services
4
ID	Screen	Purpose	Primary actions
SHP-001	Splash	Launch application	Continue
SHP-002	Welcome	Introduce Pik	Sign up, log in
SHP-003	Registration	Create account	Submit
SHP-004	Login	Authenticate	Continue
SHP-005	Authentication Verification	Verify authentication step	Confirm
SHP-006	Age Eligibility	Apply eligibility rules	Confirm
SHP-007	Account Recovery Entry	Start recovery	Continue
SHP-008	Account Recovery Verification	Verify recovery request	Continue
SHP-009	Global Home	Main navigation shell	Open pillar
SHP-010	Global Search	Search across eligible content	Search
SHP-011	Search Results	Display results	Open
SHP-012	Notification Centre	Review notifications	Open
SHP-013	Notification Preferences	Configure notifications	Save
SHP-014	Profile Home	Manage own profile	Edit
SHP-015	Edit Profile	Update profile	Save
SHP-016	Account Settings	Manage account	Open
SHP-017	App Settings	Configure application	Update
SHP-018	Appearance Settings	Configure visual preferences	Save
SHP-019	Language Settings	Configure language	Save
SHP-020	Accessibility Settings	Configure accessibility	Save
SHP-021	Data Usage Settings	Manage media and data preferences	Save
SHP-022	Storage Management	Review app storage controls	Manage
SHP-023	Subscription Overview	Review available plans	View
SHP-024	Subscription Detail	Review plan information	Continue
SHP-025	Payment Handoff	Continue to supported payment flow	Confirm
SHP-026	Payment Status	Display payment result	Continue
SHP-027	Help Centre	Access help	Search
SHP-028	Help Article	Read support content	Browse
SHP-029	Contact Support	Submit support request	Send
SHP-030	About Pik	View product information	Open links
SHP-031	Terms and Policies	Review legal information	Read
SHP-032	Account Deactivation	Request deactivation	Confirm
SHP-033	Account Deletion Review	Review deletion implications	Continue
SHP-034	Account Deletion Confirmation	Confirm eligible deletion request	Confirm
SHP-035	Maintenance Screen	Explain service maintenance	Retry
SHP-036	Offline Screen	Explain connectivity problem	Retry
SHP-037	Force Update Screen	Explain required update	Update
SHP-038	Unsupported Version Screen	Explain compatibility restriction	Update
Primary user: All users.

Entry conditions: Vary by screen. Authentication is required for account-specific settings.

Layout and content hierarchy:
- Global app identity.
- Navigation context.
- Primary content.
- Relevant actions.
- Account and accessibility controls.
Important interaction requirements:
- Account deletion must be distinct from deactivation.
- Subscription cancellation must clearly explain the actual provider and billing path.
- Notifications must respect user preferences.
- Permission-denied states must explain alternatives.
- Search results must respect content access rules.
- Legal terms and policy versions must be identifiable.
Responsive rules: Shared screens must use consistent spacing, controls and navigation patterns. Settings should use a single-column structure on phones and may use a master-detail layout on larger devices.

Related feature domains: Authentication, onboarding, navigation, profile, notifications, settings, localisation, accessibility, subscriptions, support, policies and account lifecycle.
4. Modal, bottom-sheet, drawer and overlay inventory
Full-page screen inventories alone are insufficient. Many important interactions occur through temporary surfaces.
4.1 Modal inventory
ID	Modal	Trigger	Required behaviour
MOD-001	Confirm Action	Important user action	Confirm or cancel
MOD-002	Delete Confirmation	Delete request	Explain scope
MOD-003	Block Confirmation	Block action	Explain consequences
MOD-004	Report Confirmation	Report submission	Confirm submission
MOD-005	Permission Explanation	Permission-dependent action	Explain before request
MOD-006	Exit Confirmation	Unsaved changes	Save, discard or stay
MOD-007	Session Expiry	Authentication expiry	Reauthenticate
MOD-008	Error Explanation	Recoverable error	Retry or dismiss
MOD-009	Privacy Change Confirmation	Sensitive setting change	Confirm new setting
MOD-010	Subscription Confirmation	Purchase-related action	Explain price and terms
4.2 Bottom-sheet inventory
ID	Bottom sheet	Trigger
BS-001	Discovery Filters	Filter control
BS-002	Profile Actions	Profile menu
BS-003	Message Attachments	Chat attachment button
BS-004	Message Actions	Message long-press or menu
BS-005	Post Actions	Post menu
BS-006	Share Options	Share action
BS-007	Story Actions	Story menu
BS-008	Recommendation Feedback	Feedback control
BS-009	Place Filters	Explore filter
BS-010	Plan Participants	Shared plan
BS-011	Calendar Options	Calendar handoff
BS-012	Goal Actions	Goal menu
BS-013	Memory Visibility	Memory privacy
BS-014	AI Context Selection	AI request
BS-015	AI Revision Options	AI output
BS-016	Safety Actions	Safety menu
BS-017	Report Options	Report entry
BS-018	Notification Actions	Notification menu
BS-019	Navigation Switcher	Global navigation
BS-020	Language Selector	Language setting
Bottom sheets must support accessible close actions, predictable focus, scrolling and safe-area spacing.
4.3 Drawer inventory
ID	Drawer	Purpose
DRW-001	Global Navigation Drawer	Secondary navigation where used
DRW-002	Profile Detail Drawer	Supporting profile information
DRW-003	Filter Drawer	Advanced discovery filters
DRW-004	Context Information Drawer	Explain selected data context
DRW-005	Help Drawer	Contextual help
DRW-006	Tablet Detail Drawer	Master-detail navigation on larger screens
Drawers should not become a dumping ground for low-priority functionality.
4.4 Overlay inventory
ID	Overlay	Purpose
OVL-001	Image Viewer	Full-screen media
OVL-002	Video Viewer	Full-screen video
OVL-003	Story Viewer	Immersive Story experience
OVL-004	Call Interface	Audio/video communication
OVL-005	Recording Interface	Voice recording
OVL-006	Camera Interface	Media capture
OVL-007	Permission Overlay	Explain a permission requirement
OVL-008	Connection Status	Display transient connection state
OVL-009	Loading Overlay	Block duplicate submission where required
OVL-010	Security Warning	Display urgent contextual information
OVL-011	Media Processing	Show upload or processing state
OVL-012	Navigation Transition	Preserve context during transition
4.5 Contextual menu inventory
- Profile menu.
- Message menu.
- Conversation menu.
- Group menu.
- Post menu.
- Comment menu.
- Story menu.
- Video menu.
- Recommendation menu.
- Place menu.
- Shared plan menu.
- Goal menu.
- Routine menu.
- Promise menu.
- Memory menu.
- Notification menu.
- Trust action menu.
- Search-result menu.
Each menu must define:
- Available actions.
- Action ordering.
- Destructive-action separation.
- Disabled conditions.
- Permission checks.
- Dismissal behaviour.
- Accessibility labels.
5. Reusable component inventory
A reusable component library is necessary to prevent every pillar from developing its own inconsistent interface.
5.1 Navigation components
Component ID	Component	Reuse
CMP-NAV-001	Global navigation bar	All primary screens
CMP-NAV-002	App bar	Standard screens
CMP-NAV-003	Back navigation control	Nested screens
CMP-NAV-004	Tab bar	Pillar sections
CMP-NAV-005	Breadcrumb or hierarchy indicator	Deep navigation
CMP-NAV-006	Search bar	Discover, Explore, Social, Chat
CMP-NAV-007	Navigation drawer	Secondary navigation
CMP-NAV-008	Contextual navigation menu	Context-dependent actions
CMP-NAV-009	Deep-link destination handler	Notifications and external links
5.2 Content components
Component ID	Component	Reuse
CMP-CNT-001	Profile card	Discover, Connect
CMP-CNT-002	Profile identity header	Profile screens
CMP-CNT-003	Interest chip	Profiles and filters
CMP-CNT-004	Recommendation card	Pulse and discovery
CMP-CNT-005	Post card	Social
CMP-CNT-006	Story preview	Social
CMP-CNT-007	Media card	Social, Chat, Memories
CMP-CNT-008	Place card	Explore
CMP-CNT-009	Activity card	Explore, Grow
CMP-CNT-010	Festival card	Explore
CMP-CNT-011	Goal card	Grow
CMP-CNT-012	Routine card	Grow
CMP-CNT-013	Promise card	Grow, Connect
CMP-CNT-014	Memory card	Grow, Connect
CMP-CNT-015	Notification card	Shared Platform
CMP-CNT-016	Verification badge	Profiles and Trust
CMP-CNT-017	Status indicator	All pillars
CMP-CNT-018	Timeline item	Connections, Memories, History
5.3 Interaction components
Component ID	Component	Reuse
CMP-INT-001	Primary button	All pillars
CMP-INT-002	Secondary button	All pillars
CMP-INT-003	Destructive button	Safety and account actions
CMP-INT-004	Text input	Forms
CMP-INT-005	Multiline text input	Composers and descriptions
CMP-INT-006	Search input	Search
CMP-INT-007	Selection chip	Filters and preferences
CMP-INT-008	Checkbox	Multi-selection
CMP-INT-009	Radio selection	Single-choice decisions
CMP-INT-010	Toggle	Boolean settings
CMP-INT-011	Slider	Supported continuous preferences
CMP-INT-012	Date and time selector	Plans and reminders
CMP-INT-013	File and media picker	Chat and Social
CMP-INT-014	Reaction control	Chat and Social
CMP-INT-015	Contextual action menu	All pillars
CMP-INT-016	Confirmation dialog	Consequential actions
5.4 System and feedback components
Component ID	Component	Reuse
CMP-SYS-001	Loading indicator	All pillars
CMP-SYS-002	Skeleton placeholder	Content loading
CMP-SYS-003	Empty state	All pillars
CMP-SYS-004	Error state	All pillars
CMP-SYS-005	Offline banner	All pillars
CMP-SYS-006	Retry control	Recoverable failures
CMP-SYS-007	Success notification	Successful actions
CMP-SYS-008	Warning banner	Safety and system warnings
CMP-SYS-009	Permission explanation	Permission-dependent actions
CMP-SYS-010	Progress indicator	Uploads and workflows
CMP-SYS-011	Undo notification	Reversible actions
CMP-SYS-012	Access restricted state	Eligibility and permissions
CMP-SYS-013	Expired state	Expired content or requests
CMP-SYS-014	Pending state	Requests and processing
5.5 Accessibility components
- Screen-reader announcements.
- Accessible form labels.
- Focus indicators.
- Text scaling support.
- Contrast-safe status indicators.
- Reduced-motion behaviour.
- Captions and transcripts.
- Touch-target standards.
- Keyboard navigation support.
- Accessible error summaries.
- Accessible confirmation prompts.
6. Master interaction-state specification
Every screen must be evaluated against a common state model. Not every state applies to every screen, but applicability must be documented rather than assumed.
6.1 State catalogue
State ID	State	Expected behaviour
ST-001	Initial	Display the initial usable interface
ST-002	Loading	Indicate that content is being retrieved
ST-003	Skeleton	Preserve layout while content loads
ST-004	Success	Confirm the completed action
ST-005	Empty	Explain why no content is displayed
ST-006	Offline	Explain connectivity limitations
ST-007	Error	Explain failure and available recovery
ST-008	Permission denied	Explain missing permission and alternatives
ST-009	Permission revoked	Re-evaluate access after revocation
ST-010	Pending	Explain that an action is awaiting completion
ST-011	Retrying	Indicate a retry operation
ST-012	Deleted	Explain that requested content is unavailable
ST-013	Expired	Explain expiry and available alternatives
ST-014	Restricted	Explain eligibility or access restriction
ST-015	Disabled	Explain why a control cannot be used
ST-016	Partial	Display available information with limitations
ST-017	Rate limited	Explain temporary request limitation
ST-018	Session expired	Request reauthentication
ST-019	Conflict	Explain conflicting updates
ST-020	Processing	Indicate upload, verification or other processing
6.2 Pillar-specific state requirements
Pillar	Important additional states
Discover	No eligible profiles, filters too restrictive, profile unavailable
Connect	Request pending, request declined, connection ended, mutual confirmation needed
Chat	Sending, delivered, read where enabled, failed, edited, deleted, media processing
Social	Publishing, upload failed, audience restricted, content removed
Explore	Location unavailable, venue information outdated, external handoff failed
Grow	Paused, skipped, privately stored, awaiting mutual acceptance
AI	Generating, cancelled, restricted, incomplete, uncertain output
Pulse	Personalisation paused, recommendation unavailable, feedback applied
Trust	Report under review, appeal pending, verification unsuccessful, session revoked
Shared Platform	Authentication required, update required, account restricted
6.3 Error recovery requirements
Every error specification must identify:
1. What failed.
2. Whether the user's data was saved.
3. Whether repeating the action is safe.
4. Whether the user needs to change anything.
5. Whether the failure is temporary.
6. What recovery action is available.
7. Whether the failure affects another screen or pillar.
Avoid generic messages such as "Something went wrong" where a more useful explanation can be provided.

For actions involving payments, shared expenses, messages or irreversible changes, the interface must avoid duplicate submissions and must communicate the actual transaction or action status.
7. Navigation and transition specifications
7.1 Standard navigation model
The proposed global navigation should expose the main areas of Pik without giving every feature equal prominence.

The primary destinations should be:
- Home or central discovery.
- Discover.
- Chat.
- Social.
- Explore.
- Grow.
Pik AI, Pik Pulse and Pik Trust should have contextual entry points and accessible dedicated destinations where appropriate. Their exact placement must be finalised through Prompt 40 validation rather than assuming that every pillar requires a permanent bottom-navigation item.
7.2 Transition rules
Current screen	Action	Destination
Discover Home	Open profile	Full Profile
Full Profile	Connect	Connection Request Composer
Connection Request Composer	Submit	Request Sent
Incoming Requests	Accept	Connection Confirmation
Connection Detail	Open Portal	Connection Portal
Chat Home	Open conversation	Conversation
Conversation	Select attachment	Attachment Picker
Attachment Picker	Select media	Media Preview
Social Home	Create post	Post Composer
Post Composer	Preview	Post Preview
Explore Home	Select place	Place Detail
Place Detail	Plan activity	Date Plan Builder
Grow Home	Create goal	Goal Creation
Goal Detail	Record progress	Goal Progress
AI Home	Select task	AI Task Selector
AI Task Selector	Select context	AI Context Selector
Pulse Recommendation	Explanation	Why This Recommendation
Trust Centre	Submit report	Report Category
Report Review	Submit	Report Confirmation
Security Dashboard	Open session	Session Detail
7.3 Back-navigation rules
- Back should return to the logical previous context.
- A deep link must establish a sensible navigation history.
- Unsaved content must trigger an appropriate save/discard decision.
- Opening a notification must not trap the user in a screen with no route back.
- Closing a modal should return to its parent screen.
- External application handoffs must have a documented return path.
- Authentication expiry must preserve safe, recoverable user input where possible.
7.4 Deep-link rules
Every deep link must define:
- Target screen.
- Required authentication.
- Eligibility requirements.
- Required permissions.
- Expiry behaviour.
- Invalid-link behaviour.
- Deleted-content behaviour.
- Privacy-safe fallback.
A deep link must not bypass access controls or make private content visible to an unauthorised user.
8. Responsive design specification
Pik is Android-first, but the information architecture should not prevent future tablet and web experiences.
8.1 Proposed layout classes
Layout class	Design behaviour
Compact phone	Single-column, prioritised actions
Standard phone	Full mobile layout
Expanded phone	Wider cards and optional secondary panels
Tablet	Master-detail and multi-column layouts
Large display	Multi-panel layout where useful
These are logical design classes. Final width breakpoints must be defined during the visual design-system stage.
8.2 Screen-specific responsive behaviour
Screen category	Compact	Expanded
Profile	Stacked content	Profile and supporting details side by side
Discover	Single profile/card column	Optional multi-column results
Chat	Conversation only	Conversation list and active chat
Social	Single feed	Feed with optional secondary panels
Explore	List or full-screen map	Split map and results
Grow	Stacked dashboard cards	Multi-column dashboard
AI	Conversation interface	Conversation plus context panel
Pulse	Feed recommendations	Feed and preference panel
Trust	Stacked settings	Master-detail security/privacy layout
Shared settings	Single-column list	Navigation and detail panel
8.3 Orientation and keyboard behaviour
- Portrait is the primary mobile orientation.
- Landscape should be supported where it materially benefits video, calls, maps or media.
- Forms must remain usable when the keyboard is open.
- The primary action must not be permanently hidden by the keyboard.
- Focus must move predictably when dialogs and sheets open.
- Screen content must respect Android system bars and safe areas.
9. Feature traceability framework
The screen inventory must be connected to the existing feature catalogue. A screen is not a feature, and one feature may appear on multiple screens.
9.1 Traceability relationship
Product requirement

What the user needs
Feature specification

What Pik must provide
Screen specification

Where and how the capability appears
Interaction and component specification

How the user operates it
Acceptance criteria and tests

How completion is verified
9.2 Traceability requirements
Every screen must have:
- At least one parent product requirement.
- At least one related feature or subfeature, unless it is a purely system-generated state.
- An owning pillar.
- A navigation entry point.
- Defined actions and states.
- Associated acceptance criteria.
- Relevant privacy and security requirements.
Every P0 feature must be mapped to one or more screens or documented as a background service.

Every screen must be traceable to an approved product need. Unjustified screens should not enter the implementation backlog.
9.3 Proposed traceability register
Screen family	Related feature domains
DSC	Profiles, interests, search, discovery, filters, follow
CON	Requests, mutual connections, Portal, shared activities
CHT	Messaging, media, calls, groups, privacy
SOC	Feed, publishing, Stories, video, comments, communities
EXP	Places, activities, plans, maps, festivals, travel
GRO	Goals, routines, promises, memories, reflection
PAI	AI assistance, generation, context, governance
PLS	Recommendations, ranking, feedback, transparency
TRU	Verification, safety, reporting, moderation, privacy
SHP	Authentication, navigation, notifications, settings
Traceability status: Proposed mapping established at the domain level. Exact feature IDs and individual requirement references remain to be attached from the master feature catalogue.
10. Design governance and specification ownership
10.1 Screen ownership
Area	Primary owner	Review responsibility
Global navigation	Product design	Product management
Discover and Connect	Product design	Trust and privacy
Chat	Product design	Security and privacy
Social	Product design	Moderation and Trust
Explore	Product design	Location and data privacy
Grow	Product design	Well-being and privacy
AI	AI product design	AI governance and privacy
Pulse	Recommendation UX	Algorithmic governance
Trust	Trust product design	Safety, security and policy
Shared Platform	Platform UX	Security, accessibility and product management
10.2 Change-control requirements
A change to an approved screen must record:
- Change request ID.
- Reason for change.
- Affected screens.
- Affected feature IDs.
- Affected components.
- Navigation impact.
- Data and permission impact.
- Privacy and security impact.
- Accessibility impact.
- Test impact.
- Approval status.
A small visual change may affect several screens if it modifies a shared component. Conversely, a screen change may affect underlying permissions or workflow behaviour even if the visual change appears minor.
11. Screen inventory quality-control checklist
The following checklist should be applied before a screen is considered design-ready.
Screen readiness checklist
0/15
[ ] Screen has a unique ID and name
[ ] Purpose and primary user are defined
[ ] Entry conditions and entry points are documented
[ ] Layout regions and content hierarchy are defined
[ ] Primary and secondary actions are specified
[ ] Navigation and back behaviour are defined
[ ] All applicable states are documented
[ ] Permission requirements are identified
[ ] Privacy and visibility implications are reviewed
[ ] Accessibility requirements are documented
[ ] Compact and expanded layouts are specified
[ ] Related feature IDs are attached
[ ] Acceptance criteria are linked
[ ] Analytics events are privacy-reviewed
[ ] Design owner and review status are recorded
Reset checklist
This checklist is a review aid. Checking it does not itself constitute formal product approval.
12. Proposed decisions register
ID	Decision	Recommendation
P37-D01	Screen identification	Use stable pillar-prefixed IDs
P37-D02	Screen specification	Adopt the standard specification template
P37-D03	Screen inventory	Maintain one master inventory
P37-D04	Modal inventory	Treat temporary surfaces as first-class design items
P37-D05	Bottom sheets	Use for contextual, short-duration actions
P37-D06	Drawers	Restrict to navigation and supporting information
P37-D07	Overlays	Reserve for immersive or blocking experiences
P37-D08	Contextual menus	Use consistent action ordering
P37-D09	Reusable components	Maintain a central component library
P37-D10	State model	Apply the shared state catalogue
P37-D11	Error recovery	Specify recovery for every meaningful error
P37-D12	Navigation	Maintain consistent back-navigation
P37-D13	Deep links	Enforce authentication and access controls
P37-D14	Responsive design	Define compact, expanded and tablet layouts
P37-D15	Accessibility	Include accessibility in every screen specification
P37-D16	Privacy	Document visibility and data permissions per screen
P37-D17	Traceability	Map screens to features and requirements
P37-D18	Screen ownership	Assign one accountable design owner
P37-D19	Change control	Track cross-screen impact
P37-D20	Design approval	Require review before implementation
13. Research gaps
ID	Research gap	Investigation
P37-G01	Global navigation density	Test whether users can locate all ten pillars
P37-G02	Discover information hierarchy	Compare profile-card layouts
P37-G03	Connect terminology	Test understanding of connection states
P37-G04	Connection Portal	Validate module organisation
P37-G05	Chat interaction density	Evaluate discoverability of secondary controls
P37-G06	Social feed structure	Compare content hierarchy and navigation
P37-G07	Explore map/list choice	Test accessibility and usability of both
P37-G08	Date plan creation	Evaluate task completion and collaboration
P37-G09	Grow dashboard	Test goal and routine discoverability
P37-G10	Promise states	Test understanding of unilateral and mutual status
P37-G11	AI context selection	Validate user comprehension
P37-G12	AI output controls	Test editing, revision and discard actions
P37-G13	Pulse explanation	Evaluate explanation clarity
P37-G14	Recommendation controls	Test personalisation terminology
P37-G15	Trust Centre navigation	Test access to urgent actions
P37-G16	Verification badges	Test interpretation of different verification methods
P37-G17	Report workflow	Evaluate report completion and confidence
P37-G18	Appeal discoverability	Test whether eligible users can find appeal controls
P37-G19	Privacy dashboard	Test control discovery
P37-G20	Security dashboard	Test recognition of suspicious sessions
P37-G21	Bottom-sheet behaviour	Evaluate mobile interaction and dismissal
P37-G22	Tablet navigation	Test master-detail layouts
P37-G23	Multilingual layouts	Test Indian-language text expansion
P37-G24	Assistive technology	Test major journeys with screen readers
P37-G25	Screen density	Identify excessive cognitive load
P37-G26	Cross-pillar consistency	Detect inconsistent terms and actions
P37-G27	Deep-link recovery	Test invalid, expired and restricted links
P37-G28	Empty states	Validate whether recovery instructions are understandable
14. UX and design risk register
ID	Risk	Mitigation
P37-R01	Screen inventory becomes incomplete	Maintain one master register
P37-R02	Duplicate screens emerge across pillars	Central component and screen review
P37-R03	Screen IDs change frequently	Stable identifier governance
P37-R04	Features have no screen mapping	Feature-to-screen traceability
P37-R05	Screens have no parent requirement	Requirement traceability
P37-R06	Too many navigation destinations	Validate navigation hierarchy
P37-R07	Temporary surfaces are overlooked	Inventory modals and overlays
P37-R08	Inconsistent interaction behaviour	Shared component library
P37-R09	Error recovery is neglected	Mandatory state specifications
P37-R10	Permissions are requested unnecessarily	Contextual permission design
P37-R11	Privacy controls are hard to locate	Centralised privacy architecture
P37-R12	Users misunderstand connection states	Clear terminology and status design
P37-R13	AI actions appear autonomous	Explicit user review and confirmation
P37-R14	Recommendation controls are misleading	Behaviourally accurate explanations
P37-R15	Safety actions are buried	Contextual Trust entry points
P37-R16	Accessibility is added too late	Accessibility acceptance criteria
P37-R17	Responsive behaviour is inconsistent	Defined layout classes
P37-R18	Deep links bypass access checks	Central access validation
P37-R19	Cross-pillar changes cause regressions	Change-impact analysis
P37-R20	Design specifications are mistaken for approved implementation requirements	Formal review and approval gates
15. Recommended design-production roadmap
Phase	Work	Deliverable
1	Consolidate all screen families	Master screen inventory
2	Confirm screen IDs	Stable screen registry
3	Map screens to features	Traceability matrix
4	Define navigation and transitions	Navigation specification
5	Define common components	Component inventory
6	Define screen states	Interaction-state catalogue
7	Define modal and overlay behaviour	Temporary-surface specifications
8	Define responsive rules	Layout behaviour specifications
9	Review accessibility and privacy	Design review records
10	Create low-fidelity wireframes	Structural wireframe set
11	Conduct user research	Usability findings
12	Refine high-priority screens	High-fidelity design set
13	Conduct design review	Approved design specifications
14	Establish implementation handoff	Developer-ready screen package
15.1 Recommended wireframe order
The first wireframes should focus on the core product journey:
1. Welcome and onboarding.
2. Global navigation.
3. Discover Home.
4. Full Profile.
5. Connection Request.
6. Connections Home.
7. Chat Home and Conversation.
8. Social Home.
9. Explore Home.
10. Date Plan Builder.
11. Grow Home.
12. Connection Portal.
13. AI Assistant.
14. Pulse Recommendation.
15. Trust Centre.
16. Privacy Dashboard.
17. Settings.
This sequence establishes the major information architecture before investing in secondary screens.
16. Final recommendations
The screen inventory should become Pik's single source of truth for interface planning.

The following decisions are particularly important:

First, separate screens from features. A feature can appear across multiple screens, and a screen can support multiple features. The two must remain separately traceable.

Second, treat temporary surfaces as real design work. Bottom sheets, dialogs, overlays and contextual menus often contain consequential actions and need full interaction specifications.

Third, define states before visual polish. A screen that only works when everything succeeds is not a complete screen specification.

Fourth, make privacy and safety part of the screen itself. These should not be treated as separate settings pages that users must discover after a problem occurs.

Fifth, maintain a common component library. Pik has ten pillars, so inconsistent buttons, cards, status labels and navigation patterns would create unnecessary cognitive load.

Sixth, validate the navigation architecture with users. The proposed inventory is comprehensive, but the actual hierarchy and permanent navigation destinations still require usability testing.
17. Prompt 37 completion and approval status
Report completed
Area	Status
Ten-pillar screen inventory	Proposed
Discover and Connect screens	Catalogued
Chat and Social screens	Catalogued
Explore and Grow screens	Catalogued
Pik AI screens	Catalogued
Pik Pulse screens	Catalogued
Pik Trust screens	Catalogued
Shared Platform screens	Catalogued
Modal inventory	Proposed
Bottom-sheet inventory	Proposed
Drawer inventory	Proposed
Overlay inventory	Proposed
Contextual menus	Catalogued
Reusable components	Proposed
Interaction states	Defined
Navigation transitions	Proposed
Responsive rules	Proposed
Feature traceability	Domain-level mapping only
Exact feature-ID mapping	Pending
Wireframes	Not produced
High-fidelity designs	Not produced
User validation	Not conducted
Product-owner approval	Pending
Accessibility review	Required
Privacy and security review	Required
Overall status: PROMPT 37 — COMPLETE SCREEN INVENTORY AND DESIGN SPECIFICATIONS ESTABLISHED — REQUIRES FEATURE TRACEABILITY, WIREFRAMES, VALIDATION AND OWNER APPROVAL

Development status: No application code or implementation authorisation is granted by this report.

next
Prompt 36 — Pik AI, Pik Pulse and Pik Trust UX
Stage 4 — User Experience and Interaction Design

Objective: Specify how AI assistance, recommendation explanations, user feedback, ranking controls, safety warnings, verification, moderation, privacy dashboards and security notifications appear to users. Define transparency, consent prompts, explainability, correction mechanisms, override controls and appeal journeys.
1. Purpose and design mandate
This prompt defines the user-facing experience for Pik's three intelligence and trust pillars:
- Pik AI: assists users with tasks they explicitly request, such as drafting, translation, summarisation and contextual guidance.
- Pik Pulse: recommends people, posts, activities, places and other relevant content, while exposing meaningful controls over recommendations.
- Pik Trust: helps users understand and manage safety, verification, privacy, moderation, account security and reports.
These pillars must be visibly distinct. A user should understand whether a screen is showing an AI-generated suggestion, an algorithmic recommendation, a safety intervention or an account-security event.

The central design requirement is user agency: users must be able to understand, correct, dismiss, restrict, override or appeal system behaviour where applicable. Transparency must be available at the moment it matters, not buried exclusively in settings or policy documents.

This report defines a UX specification and validation framework. It does not authorise implementation or establish that the proposed interface has been usability-tested.
2. Experience architecture
2.1 Entry points
Pillar	Primary entry points	Contextual entry points
Pik AI	AI home, chat assistant, AI tools	Profile editor, chat composer, translation, planning
Pik Pulse	Home feed, Discover, Explore	Recommendation cards, suggested accounts, suggested activities
Pik Trust	Trust Centre, Privacy & Security settings	Report flow, verification prompt, safety warning, login alert
The three pillars may exchange information only through documented, permission-controlled interfaces.

For example, Pik Pulse may use a user's selected interests to improve recommendations. Pik AI may use information the user explicitly provides in an active AI task. Pik Trust may process reports and security events under its separately defined safety and security purposes.

A user-facing interface must not imply that all three systems have unrestricted access to every part of the account.
2.2 Global navigation placement
Recommended information architecture:
- AI: accessible from the main navigation or a clearly labelled assistant entry point.
- Pulse: integrated into recommendation surfaces rather than presented as an opaque independent application.
- Trust: accessible through Settings and a persistent, clearly identifiable Trust Centre entry.
- Contextual controls: available directly on the recommendation, AI output, warning or moderation decision they affect.
Do not require users to navigate through several settings screens to dismiss a recommendation or report harmful content.
3. Pik AI user experience
3.1 AI home screen
Screen family: PAI-UX

Purpose: Provide a clear starting point for user-initiated AI assistance.

Recommended layout:
1. Header: “Pik AI”.
2. Short explanation of the assistant's role.
3. Input field: “What would you like help with?”
4. Suggested task shortcuts:
   - Improve a profile description.
   - Draft a message.
   - Translate text.
   - Summarise information.
   - Plan an activity.
   - Organise shared ideas.
5. Recent AI sessions, if enabled.
6. AI privacy and data-use shortcut.
7. Clear indication that AI outputs may be inaccurate.
The home screen should not imply that Pik AI independently monitors a user's relationships or private conversations.

Primary actions: Start a request, select a suggested task, open AI settings.

Secondary actions: View previous sessions, manage data controls, report an AI response.
3.2 AI request and context selection
Before processing a task that needs personal or shared context, the interface must identify what information will be used.

Example:
Use context for this request?

Pik AI can use the information you select to make this response more relevant.
Your selected interests
Selected
Music, travel and gaming
Current activity plan
Not selected
No plan information will be included
Continue only with selected context
This is an illustrative interface, not a final visual design.

Requirements:
- State the purpose of context access.
- Identify the categories of information involved.
- Provide a meaningful option to proceed without optional context.
- Do not bundle unrelated permissions into one acceptance.
- Do not treat permission to use information for one request as blanket permission for future requests.
- Where consent is required, make it specific, informed and revocable.
3.3 AI response screen
Each AI response should have a consistent structure:
Interface element	Behaviour
Response body	Displays generated content
AI identification	Clearly identifies the output as AI-generated
Context indicator	Shows whether selected personal context was used
Regenerate	Produces another version
Edit	Allows the user to modify output
Copy	Copies output
Feedback	Allows useful / not useful feedback
Report	Allows unsafe or inappropriate output to be reported
Data controls	Opens relevant privacy settings
For message drafting, the primary action must be Insert into composer, not Send.

The user must review and manually send the draft. AI must not impersonate the user or autonomously communicate with another person.
3.4 AI-generated message drafting
Recommended workflow:
1. User opens a conversation.
2. User explicitly opens Pik AI.
3. User selects a drafting task.
4. User provides the intended meaning, tone or relevant context.
5. AI generates a draft.
6. User reviews and edits it.
7. User inserts it into the normal composer.
8. User manually sends it.
The interface must not silently transmit drafts or present AI-generated text as if the other person authored it.
3.5 AI translation and transcription
The user should be able to:
- Request translation of selected content.
- View original and translated text.
- Switch between the two.
- Correct a translation.
- Report inaccurate or harmful output.
- Disable automatic translation if that feature is introduced.
For transcription:
- Indicate that the displayed text is machine-generated.
- Preserve access to the original media where available.
- Distinguish uncertain or unintelligible portions rather than inventing missing words.
- Avoid representing a transcription as a verified record.
3.6 AI correction and feedback journey
Every significant AI experience should have a correction mechanism.

Example journey:

AI output → Feedback → Select issue → Optional explanation → Submit → Confirmation

Issue categories:
- Factually incorrect.
- Misunderstood my request.
- Inappropriate or offensive.
- Privacy concern.
- Unsafe suggestion.
- Translation or transcription error.
- Other.
The user should be able to correct the current output without being forced to submit product feedback.
3.7 AI history and deletion
Proposed controls:
- View AI sessions.
- Delete an individual session.
- Clear available AI history.
- Disable optional history retention.
- Review context permissions.
- Review the applicable data-use explanation.
The interface must accurately describe the scope and timing of deletion. It must not claim that deleting a visible session necessarily deletes every associated security, abuse-prevention or legally retained record.
3.8 AI prohibited UX patterns
Pik AI must not:
- Claim to know whether someone loves, likes, trusts or is loyal to the user.
- Diagnose mental-health conditions or personality disorders.
- Predict cheating or dishonesty.
- Infer sexual interest or consent.
- Declare that a relationship is healthy, unhealthy or failing based on private digital signals.
- Monitor private chats without an explicit, legitimate and separately governed user action.
- Generate deceptive impersonation.
- Send messages or publish content without manual user confirmation.
- Make financial or relationship decisions on behalf of users.
4. Pik Pulse user experience
4.1 Recommendation card design
Every recommendation should communicate three things:
1. What is being recommended?
2. Why is it being recommended?
3. What control does the user have?
Recommended card structure:
Suggested for you
Recommendation
Weekend photography activity
An example activity recommendation
Why am I seeing this?

You selected photography and outdoor activities as interests.
Selected interests
Activity preference
Recommendation controls
Not interested · See fewer · Manage preferences · Report
The explanation must describe actual ranking inputs. It must not invent a reason merely to make the recommendation appear personalised.
4.2 Recommendation explanation
The “Why am I seeing this?” action should open a compact explanation containing:
- The relevant user-selected interests or preferences.
- The recommendation category.
- Whether location or approximate location was used.
- Whether a social connection or followed account contributed, where applicable.
- Whether the item is sponsored or commercially promoted.
- A link to the relevant preference control.
Avoid statements such as:
- “You are emotionally compatible.”
- “This person is likely to love you.”
- “You two are meant for each other.”
- “Your activity proves that you are interested.”
A recommendation explanation must describe the system's actual use of data, not speculate about the user's psychology.
4.3 Recommendation feedback
The user should have a consistent set of controls:
Control	Expected result
Not interested	Removes or deprioritises the current item as appropriate
See fewer like this	Adjusts category exposure
See more like this	Increases exposure where supported
Hide this source	Reduces recommendations from that source
Manage preferences	Opens relevant interest and category controls
Report	Opens Trust's reporting journey
Undo	Reverses an immediately reversible action where possible
The interface must distinguish a one-time dismissal from a persistent preference change.
4.4 Ranking and personalisation controls
A dedicated Pulse settings page should include:

A. Interest controls
- View selected interests.
- Add or remove interests.
- Adjust preference strength if supported.
- Reset interest-based recommendations.
B. Recommendation categories
- People.
- Posts.
- Communities.
- Places.
- Activities.
- Events and festivals.
- Other Explore categories.
C. Personalisation controls
- Manage use of selected profile information.
- Manage location-based recommendations.
- Manage social-graph-based recommendations.
- Manage activity-based personalisation.
- Review available non-personalised alternatives.
D. Feed controls
- Select available feed modes.
- Adjust category visibility.
- Hide content categories.
- Reset recommendation preferences.
Do not promise a chronological or non-personalised mode unless the product actually implements and maintains it.
4.5 People recommendation controls
People recommendations require additional care because they can affect real-world interactions.

Each people recommendation must distinguish:
- Suggested profile.
- Followed profile.
- Connection request.
- Accepted connection.
- Mutual connection, if the system can reliably establish it.
The user must not interpret a recommendation as evidence that the other person has expressed romantic interest.

Recommended controls:
- Hide this profile.
- See fewer similar recommendations.
- Adjust discovery preferences.
- Manage visibility.
- Block.
- Report.
Blocking and reporting must remain accessible without requiring the user to first interact with the recommended person.
4.6 Commercial and sponsored recommendations
If Pik introduces paid promotion:
- Label sponsored recommendations clearly.
- Separate paid placement from organic ranking explanations.
- Do not disguise advertisements as personal recommendations.
- Provide reporting controls.
- Disclose material commercial relationships where relevant.
- Do not sell access to private relationship data.
A paid ranking position must never be described as a better compatibility result or a higher-trust profile.
5. Pik Trust user experience
5.1 Trust Centre home
The Trust Centre should be a central place where users can understand and manage their safety and account protection.

Recommended sections:
1. Account security.
2. Identity and profile verification.
3. Privacy controls.
4. Blocking and restricted accounts.
5. Reports and case status.
6. Content and interaction safety.
7. Location-sharing controls.
8. Account access and active sessions.
9. Appeals and decisions.
10. Help and safety information.
The home screen should communicate account status without creating false reassurance.

For example, “No unresolved security alerts” is preferable to “Your account is completely safe.”
5.2 Verification experience
Verification must explain exactly what has and has not been verified.

Potential verification types:
Verification type	What it can establish	What it cannot establish
Email verification	Access to an email address	Real-world identity
Phone verification	Access to a phone number	Honesty or identity
Photo verification	Completion of a defined photo check	Character or intentions
Identity verification	A match against a specified identity process	Trustworthiness or compatibility
Institution or professional verification	A specified affiliation, if supported	Overall credibility
The verification interface must include:
- What is being checked.
- Why the check is requested.
- What information is collected.
- Who processes it.
- How long it is retained.
- Whether the process is optional or required for a particular feature.
- How to correct errors or appeal rejection.
- Whether verification expires or needs renewal.
Do not use a generic “Verified and trustworthy” label. Verification is evidence of a specific check, not a general guarantee.
5.3 Verification journey
Open verification → Read explanation → Review data use → Give required consent → Complete check → Processing state → Result → Appeal or retry if necessary

Possible result states:
- Not started.
- In progress.
- Verified for a specified purpose.
- Unsuccessful.
- More information required.
- Expired.
- Under review.
- Appeal pending.
An unsuccessful verification must not automatically imply fraud or deception.
5.4 Safety warning experience
Warnings should be contextual, proportionate and actionable.

Examples:
- A warning before sharing precise location.
- A warning before sending sensitive personal information.
- A notice that a user has been blocked.
- A warning that a link may be unsafe.
- A reminder to review privacy before publishing.
- A safety prompt when a user voluntarily enables a date check-in feature.
A warning should explain:
1. What is happening.
2. Why the warning is displayed.
3. What risk the user should consider.
4. What actions are available.
5. Whether the action is reversible.
Avoid fear-based wording and unsupported claims about another person's intentions.
5.5 Reporting journey
Recommended flow:

Content or profile menu → Report → Select category → Describe issue → Add optional evidence → Review → Submit → Confirmation → Case status

Proposed report categories:
- Harassment or bullying.
- Threats or intimidation.
- Sexual harassment.
- Unwanted contact.
- Impersonation.
- Fake or misleading profile.
- Spam or scam.
- Harmful or prohibited content.
- Privacy violation.
- Minor-safety concern.
- Other.
Requirements:
- Do not require the reporter to confront the reported person.
- Explain whether the report is confidential and what limits apply.
- Avoid promising a specific outcome or response time unless operationally guaranteed.
- Provide an option to block or restrict the reported account.
- Allow the reporter to view permitted status updates.
- Protect evidence and restrict access to authorised personnel.
- Provide a clear route for urgent safety concerns, while not presenting Pik as an emergency-dispatch service.
5.6 Moderation decision screen
When content or an account is restricted, the affected user should receive a clear notice where disclosure is safe and appropriate.

The notice should include:
- What action was taken.
- The content or behaviour involved, to the extent that disclosure is appropriate.
- The relevant policy category.
- Whether the action is temporary or permanent.
- Whether the user can appeal.
- How to submit an appeal.
- What happens while the appeal is pending.
Do not expose reporter identity or sensitive evidence that could create retaliation risk.
5.7 Appeals journey
Recommended flow:

Decision notice → View decision details → Appeal → Select reason → Add explanation → Submit → Pending review → Outcome

Possible appeal reasons:
- I believe this was a mistake.
- The content was misunderstood.
- The account was compromised.
- The action does not match the policy.
- I have additional context.
- Other.
Appeals should be reviewed through a defined process, with appropriate human review for consequential decisions. An automated system should not be the sole and unchallengeable authority for serious account restrictions.
5.8 Privacy dashboard
The privacy dashboard should present understandable controls rather than a dense list of technical permissions.

Recommended categories:

Profile and discovery
- Who can see the profile.
- Who can send connection requests.
- Who can follow.
- Who can see selected profile details.
Social content
- Post audience.
- Story audience.
- Comment permissions.
- Mention and tagging controls.
- Resharing controls.
Communication
- Message permissions.
- Call permissions.
- Group invitation permissions.
- Read receipts and presence visibility.
Location
- Location permission status.
- Approximate versus precise location.
- Location sharing with another person.
- Active sharing sessions.
- Stop-sharing control.
AI and personalisation
- AI context permissions.
- AI history settings.
- Recommendation personalisation.
- Available data-use controls.
Account data
- Download or export.
- Retention information.
- Deletion request.
- Connected services and access.
Each setting must describe its effect in plain language. A toggle should not imply that a feature is disabled if some legally required or security-related processing continues.
5.9 Security notifications
Security notifications should cover:
- New login or unfamiliar device.
- Password or authentication changes.
- Recovery information changes.
- Suspicious access events.
- Active-session management.
- Account recovery.
- Important privacy-setting changes.
A security alert should contain:
- Event type.
- Event time.
- Device or session information where appropriate.
- Whether the event is recognised or unfamiliar.
- Recommended actions.
- A secure route to review sessions or protect the account.
Avoid including sensitive authentication data in push notifications or lock-screen previews.
6. Cross-pillar interaction rules
The most important UX risk is that users may confuse recommendation, AI assistance and safety enforcement. Pik must make the source and authority of each action clear.
Scenario	Responsible pillar	UX responsibility	Boundary
AI drafts a message	Pik AI	Generate, label and allow editing	User sends manually
A person is recommended	Pik Pulse	Explain relevant recommendation factors	Does not imply mutual interest
A user reports a profile	Pik Trust	Receive report and communicate case status	Does not expose reporter identity
A profile receives verification	Pik Trust	Explain the exact verification scope	Does not certify trustworthiness
A user dismisses a recommendation	Pik Pulse	Record the selected feedback	Does not infer emotional state
A user requests an AI summary	Pik AI	Summarise explicitly selected content	No unrelated private-data access
A security event occurs	Pik Trust	Notify and offer account-protection actions	Does not expose credentials
6.1 Shared interface principles
1. Every AI-generated response must be recognisable as AI-generated.
2. Every recommendation must have an accessible explanation or relevant control.
3. Every consequential moderation action must have an understandable notice where safe and appropriate.
4. Every optional data permission must have a clear purpose.
5. Every user-facing system action must have a defined state and recovery path.
6. A user must be able to distinguish a recommendation from a request, an accepted connection and a verified identity.
7. The same setting must not be represented by conflicting controls in multiple pillars.
8. Safety-critical actions must remain accessible even when AI or recommendation services are unavailable.
6.2 Consent and control matrix
Data or capability	Proposed UX control	Required design behaviour
AI use of selected profile context	Context selector	Identify information used for the current task
AI history	History settings	Explain retention and available deletion
AI use of private messages	No default access	Only specifically selected content in an explicit user-initiated task, subject to approved policy
Recommendation personalisation	Pulse settings	Explain available inputs and allow preference changes
Location-based recommendations	Location controls	Explain approximate/precise use and offer manual alternatives
Location sharing	Separate sharing control	Identify recipient, duration and active status
Verification	Verification consent flow	Explain check, purpose, processor and retention
Moderation evidence	Restricted Trust workflow	Limit access and explain relevant processing
Security monitoring	Security settings and notices	Explain relevant security purposes and limitations
Important distinction: permission to access device location is not permission to share that location with another person. Permission to use profile information for recommendations is not blanket permission to use private messages for AI training or analysis.

Google Play's policy guidance requires prominent in-app disclosure when access, collection, use or sharing of personal and sensitive information is outside reasonable user expectations. It also requires affirmative consent where applicable and graceful handling when permission is declined. Pik's consent screens must therefore be part of the actual user journey, not merely a privacy-policy link. Play Console Help+1

6.3 Explanation quality
An explanation should be:
- Accurate: reflect the actual system inputs and decision process.
- Relevant: answer the user's immediate question.
- Understandable: avoid technical jargon where possible.
- Actionable: connect the explanation to a usable control.
- Proportionate: provide more detail for more consequential outcomes.
- Honest about uncertainty: avoid presenting probabilistic outputs as facts.
The OECD's AI guidance emphasises transparency, explainability, traceability and meaningful information about AI interactions and outputs. Microsoft's human-AI interaction guidance also highlights correction, explanation, global controls and feedback as important interaction capabilities. OECD+2

7. Detailed screen inventory for Prompt 36
The following is the proposed UX inventory for these three pillars. These IDs are specific to Prompt 36's experience specification; they do not replace the broader screen inventory from Prompt 37.
7.1 Pik AI screens
ID	Screen	Primary purpose
PAI-UX-001	AI Home	Start an AI task
PAI-UX-002	AI Task Selection	Select a supported capability
PAI-UX-003	AI Context Selection	Review context used for a task
PAI-UX-004	AI Conversation	Interact with the assistant
PAI-UX-005	AI Response Detail	Review generated output
PAI-UX-006	AI Draft Editor	Edit generated text
PAI-UX-007	AI Translation	Compare original and translated content
PAI-UX-008	AI Transcription	Review machine-generated transcription
PAI-UX-009	AI Summary	Review a requested summary
PAI-UX-010	AI Feedback	Submit response feedback
PAI-UX-011	AI Error Report	Report unsafe or inaccurate output
PAI-UX-012	AI History	View previous sessions
PAI-UX-013	AI Session Detail	Reopen an available session
PAI-UX-014	AI Data Controls	Manage AI-related data settings
PAI-UX-015	AI Permission Detail	Review context permission
PAI-UX-016	AI Capability Disclosure	Understand AI limitations
PAI-UX-017	AI Unavailable State	Recover when AI cannot respond
PAI-UX-018	AI Safety Notice	Display a contextual safety limitation
PAI-UX-019	AI Deletion Confirmation	Confirm a deletion action
PAI-UX-020	AI Deletion Status	Show deletion request status
7.2 Pik Pulse screens
ID	Screen	Primary purpose
PLS-UX-001	Pulse Home	Access recommendation surfaces
PLS-UX-002	Recommendation Detail	Inspect a recommended item
PLS-UX-003	Why This Recommendation	Explain recommendation factors
PLS-UX-004	Recommendation Feedback	Capture relevance feedback
PLS-UX-005	Recommendation Preferences	Manage personalisation
PLS-UX-006	Interest Manager	Edit selected interests
PLS-UX-007	Category Controls	Manage recommendation categories
PLS-UX-008	People Recommendation Controls	Manage people discovery
PLS-UX-009	Feed Mode Selector	Select supported feed modes
PLS-UX-010	Location Personalisation	Manage location-based recommendations
PLS-UX-011	Social Personalisation	Manage supported social inputs
PLS-UX-012	Recommendation Reset	Reset relevant preferences
PLS-UX-013	Hidden Items	Review dismissed or hidden items
PLS-UX-014	Sponsored Recommendation Disclosure	Identify commercial placement
PLS-UX-015	Recommendation Unavailable	Handle missing recommendation service
PLS-UX-016	Pulse Privacy Explanation	Understand recommendation data use
7.3 Pik Trust screens
ID	Screen	Primary purpose
TRU-UX-001	Trust Centre Home	Central safety and security dashboard
TRU-UX-002	Account Security	Review account-protection settings
TRU-UX-003	Active Sessions	Review signed-in devices and sessions
TRU-UX-004	Security Event Detail	Review a security notification
TRU-UX-005	Account Recovery	Recover account access
TRU-UX-006	Verification Home	Select a supported verification process
TRU-UX-007	Verification Explanation	Explain the verification requirement
TRU-UX-008	Verification Consent	Obtain required consent
TRU-UX-009	Verification Progress	Show processing state
TRU-UX-010	Verification Result	Show the exact result
TRU-UX-011	Verification Appeal	Challenge an unsuccessful result
TRU-UX-012	Privacy Dashboard	Centralise privacy controls
TRU-UX-013	Profile Privacy	Manage profile visibility
TRU-UX-014	Social Privacy	Manage content and audience controls
TRU-UX-015	Communication Privacy	Manage communication permissions
TRU-UX-016	Location Privacy	Manage location access and sharing
TRU-UX-017	Data Access and Export	Request available account data
TRU-UX-018	Data Deletion	Request account or data deletion
TRU-UX-019	Blocked Accounts	Review blocked users
TRU-UX-020	Restricted Accounts	Review available restrictions
TRU-UX-021	Report Entry	Start a report
TRU-UX-022	Report Category	Select report reason
TRU-UX-023	Report Details	Describe the incident
TRU-UX-024	Evidence Review	Review optional submitted evidence
TRU-UX-025	Report Confirmation	Confirm submission
TRU-UX-026	Report Status	View permitted case updates
TRU-UX-027	Moderation Notice	Communicate an applicable decision
TRU-UX-028	Moderation Detail	Explain a restriction
TRU-UX-029	Appeal Entry	Start an appeal
TRU-UX-030	Appeal Explanation	Submit reasons and context
TRU-UX-031	Appeal Status	Show review status
TRU-UX-032	Appeal Outcome	Communicate final outcome
TRU-UX-033	Safety Warning	Present a contextual warning
TRU-UX-034	Safety Resources	Present appropriate guidance
TRU-UX-035	Location Sharing Review	Review an active sharing session
TRU-UX-036	Stop Location Sharing	Stop a sharing session
TRU-UX-037	Trust Notification Preferences	Configure Trust notifications
TRU-UX-038	Trust History	Review available security and Trust events
TRU-UX-039	Privacy Policy Access	Open applicable privacy information
TRU-UX-040	Data Use Explanation	Explain a particular processing purpose
TRU-UX-041	Safety Support	Access support and help
TRU-UX-042	Trust Service Unavailable	Explain service unavailability and alternatives
These screens are logical UX destinations. They do not require 78 separate Android activities or separate application modules. Several can be implemented as states, tabs, nested destinations, dialogs or sheets within a smaller number of navigation destinations after the technical architecture is defined.
8. Interaction states and microinteractions
8.1 Universal state model
All three pillars should support a consistent state vocabulary.
State	User-facing behaviour
Initial	Explain what the screen or feature does
Loading	Show progress without suggesting failure
Success	Confirm the completed action
Empty	Explain why no content is available and offer a next step
Pending	Explain that an action is awaiting processing
Offline	Explain what cannot currently be completed
Error	Explain the problem and available recovery
Permission denied	Explain the effect and available alternatives
Restricted	Explain the applicable restriction
Expired	Explain that the prior state is no longer valid
Deleted	Confirm deletion only when the relevant operation is complete
Retry	Allow a safe retry without duplicating an action
8.2 AI-specific microinteractions
- Typing indicator with a clear distinction between generating and waiting.
- Copy confirmation.
- Draft insertion confirmation.
- Regenerate feedback.
- Context selection and deselection feedback.
- Warning before leaving an unsaved draft.
- Clear indication when AI cannot confidently complete a request.
- Error recovery that preserves the user's prompt where safe.
- Visible transition from generated text to user-editable text.
Do not use artificial typing delays to make the assistant seem human. Do not animate AI output in a way that conceals its generated nature.
8.3 Pulse-specific microinteractions
- Immediate dismissal feedback.
- Undo for reversible preference changes.
- Visible confirmation when a category is hidden.
- Clear indication that a preference change affects future recommendations.
- Explanation loading state.
- Reset confirmation.
- Distinct sponsored-content disclosure.
- No infinite loading loops or fabricated recommendation placeholders.
8.4 Trust-specific microinteractions
- Clear confirmation before blocking, unblocking or submitting an appeal.
- Progress indication during verification.
- Safe preservation of an unfinished report.
- Confirmation when location sharing is stopped.
- Clear security-session termination feedback.
- Non-alarming presentation of routine security events.
- Stronger confirmation for irreversible account deletion.
- No celebratory animation for serious moderation or safety events.
8.5 Accessibility requirements
All controls must support:
- Screen-reader labels and meaningful reading order.
- Keyboard and switch navigation where applicable.
- Text scaling and reflow.
- Sufficient contrast.
- Accessible touch targets.
- Reduced-motion preferences.
- Clear focus states.
- Error announcements.
- Status changes that are not communicated through colour alone.
- Plain-language alternatives to technical terms.
8.6 Error recovery rules
1. Preserve user-entered text where safe.
2. Avoid duplicate report submissions.
3. Use idempotent handling for retryable actions.
4. Clearly distinguish an action that was submitted from one that failed.
5. Do not display success until the service confirms success.
6. Provide alternative paths when a permission is declined.
7. Keep blocking and account-safety controls accessible during service degradation.
8. Never make the user repeat an entire verification process solely because a temporary network failure occurred, where safe resumption is possible.
9. Notification design
Notifications from Pik AI, Pulse and Trust must have different purposes and presentation.
Notification type	Example	Priority
AI task completion	“Your translation is ready.”	Normal
AI limitation	“Pik AI couldn't complete this request.”	Normal
Recommendation	“New activity recommendations are available.”	Optional
Recommendation preference	“Your recommendation preferences were updated.”	Normal
Verification update	“Your verification review has an update.”	Normal
Report update	“There is an update to your report.”	Normal
Moderation decision	“A decision has been made about your content.”	Important
Security alert	“A new device signed in to your account.”	High
Account recovery	“Your account recovery request has an update.”	High
Requirements:
- Users should be able to manage non-essential notification categories.
- Security-critical notifications must not be silently suppressed where they are necessary for account protection.
- Lock-screen previews must not expose sensitive report details, private conversations or authentication information.
- Notification text should avoid disclosing the identity of a reporter.
- Notifications must deep-link to the correct authenticated screen.
- If the underlying event has changed or expired, the destination must explain the current status.
10. UX research and external standards
The following research provides design guidance. It does not establish that Pik is compliant with every applicable law or platform policy.
10.1 AI interaction and explainability
Microsoft Research's human-AI interaction guidelines recommend supporting correction, explaining system behaviour, providing global controls and allowing users to give granular feedback. These recommendations directly support Pik's AI correction, Pulse personalisation and context-control experiences. Microsoft Research


The OECD's AI principles emphasise transparency and explainability, including making people aware when they interact with AI and providing meaningful information about relevant inputs and factors behind outputs. OECD+1


Pik design implication: explanations must be contextual and actionable. A generic “AI-powered” label is not enough to explain why a particular output or recommendation appeared.
10.2 Android data disclosure and consent
Google Play's user-data policy guidance is particularly relevant because Pik is Android-first. Its guidance covers prominent disclosure, clear explanations of data use, affirmative consent where required and the ability to decline or revoke permissions. Play Console Help+2


Pik design implication: optional permissions should be requested when the relevant feature is being used, not collected indiscriminately during onboarding.
10.3 Content moderation and appeals
The EU Digital Services Act provides a useful reference for moderation UX. Article 20 addresses internal complaint-handling systems for covered online platforms, including accessible complaint submission, timely and diligent handling, reasoned decisions and appropriately qualified human supervision rather than decisions based solely on automated means. Applicability to Pik will depend on its service, users and legal operating footprint. EUR-Lex+1


Pik design implication: moderation cannot be treated as a simple “content removed” notification. The affected user needs an understandable decision, a way to challenge eligible decisions and an appropriate review process.
10.4 AI risk governance
The NIST AI Risk Management Framework offers a useful voluntary framework for identifying, assessing and managing AI risks across system design and use. It is not a substitute for product-specific safety assessment or applicable law. NIST


Pik design implication: the interface must be connected to governance. A control is meaningful only if the underlying system actually respects it.
11. UX validation framework
The screens and journeys must be validated with users before they are treated as approved designs.
11.1 Pik AI usability tasks
Test ID	Task	What to measure
AI-T01	Ask Pik AI to draft a message	Task completion and clarity
AI-T02	Edit and insert a generated draft	User control and correction
AI-T03	Review which context is being used	Context comprehension
AI-T04	Request a translation	Output understanding
AI-T05	Report an inaccurate AI response	Feedback discoverability
AI-T06	Find and manage AI history	Data-control usability
AI-T07	Decline optional context access	Graceful degradation
11.2 Pik Pulse usability tasks
Test ID	Task	What to measure
PLS-T01	Understand a recommendation	Recommendation comprehension
PLS-T02	Find why an item appeared	Explanation discoverability
PLS-T03	Dismiss an irrelevant recommendation	Feedback usability
PLS-T04	Change interest preferences	Control discoverability
PLS-T05	Reduce a recommendation category	Preference effectiveness
PLS-T06	Identify sponsored content	Commercial transparency
PLS-T07	Change location personalisation	Permission comprehension
11.3 Pik Trust usability tasks
Test ID	Task	What to measure
TRU-T01	Find the Trust Centre	Navigation discoverability
TRU-T02	Understand verification	Scope comprehension
TRU-T03	Review an unfamiliar security event	Security-action comprehension
TRU-T04	Block an account	Action completion
TRU-T05	Submit a report	Reporting usability
TRU-T06	Find a moderation decision	Notice comprehension
TRU-T07	Appeal a decision	Appeal discoverability
TRU-T08	Stop location sharing	Control effectiveness
TRU-T09	Change privacy settings	Setting comprehension
TRU-T10	Request data export or deletion	Data-rights usability
11.4 Proposed UX metrics
These are proposed metrics, not measured results or approved targets.
Metric	Definition
Task completion rate	Percentage of participants completing a defined task
Time on task	Time required to complete a task
Error rate	Frequency of incorrect or failed interactions
Recovery rate	Percentage of recoverable errors successfully resolved
Explanation discoverability	Percentage finding the relevant explanation
Explanation comprehension	Percentage correctly understanding the explanation
Consent comprehension	Percentage correctly identifying what they are agreeing to
Control effectiveness	Percentage successfully changing a relevant setting
Appeal completion rate	Percentage able to submit an appeal when eligible
Accessibility issue rate	Number and severity of accessibility failures
False-success rate	Percentage of cases where UI indicates success without confirmed completion
Critical distinction: recommendation engagement, AI usage frequency and notification interaction must not be used as proxies for relationship quality, emotional wellbeing or meaningful connection.
11.5 Proposed validation thresholds
The following are initial design targets to be reviewed after baseline testing:
- At least 90% task completion for critical Trust tasks in moderated usability testing.
- At least 85% correct comprehension of AI context disclosures.
- At least 85% correct identification of sponsored recommendations.
- At least 90% successful completion of the location-sharing stop task.
- Zero unresolved critical accessibility defects before release approval.
- Zero known paths that permit AI to send messages without explicit user action.
- Zero known paths that make a consequential moderation decision impossible to challenge where an appeal is required or provided by policy.
These targets are proposed acceptance gates. They are not claims that the interface already achieves them.
12. Design acceptance criteria
12.1 Pik AI acceptance criteria
- [ ] AI interaction is clearly identifiable.
- [ ] The user can understand the task before starting it.
- [ ] Context access is visible and appropriately controlled.
- [ ] AI-generated content is editable.
- [ ] Generated messages require manual user sending.
- [ ] Translation and transcription are identifiable as machine-generated.
- [ ] Inaccurate outputs can be reported.
- [ ] Users can access available AI history and data controls.
- [ ] Uncertainty and limitations are communicated appropriately.
- [ ] AI does not make prohibited relationship or sensitive-trait inferences.
12.2 Pik Pulse acceptance criteria
- [ ] Recommendation cards identify their category.
- [ ] Explanations reflect actual recommendation inputs.
- [ ] Users can dismiss recommendations.
- [ ] Users can manage interests and categories.
- [ ] People recommendations do not imply mutual attraction.
- [ ] Location use is transparent.
- [ ] Sponsored content is distinguishable.
- [ ] Preference changes have understandable effects.
- [ ] Users can access available personalisation controls.
- [ ] Recommendation failures do not disable core safety controls.
12.3 Pik Trust acceptance criteria
- [ ] Trust Centre is discoverable.
- [ ] Verification explains its exact scope.
- [ ] Verification outcomes do not imply general trustworthiness.
- [ ] Reports can be submitted without confronting the reported person.
- [ ] Reporting confirmation is accurate.
- [ ] Moderation notices explain applicable actions.
- [ ] Eligible moderation decisions can be appealed.
- [ ] Consequential appeal processes include appropriate human oversight.
- [ ] Privacy controls are understandable.
- [ ] Location-sharing status and stop controls are clear.
- [ ] Security notifications provide safe next steps.
- [ ] Sensitive report information is not unnecessarily exposed.
13. Proposed product decisions
These are proposed decisions for owner review, not approved commitments.
Decision ID	Proposed decision
P36-D01	Pik AI must be clearly identifiable as an AI assistant.
P36-D02	AI outputs must be editable before external use.
P36-D03	AI-generated messages must never be sent autonomously.
P36-D04	Context selection must be visible for context-sensitive AI tasks.
P36-D05	AI history and available data controls must be discoverable.
P36-D06	Pik AI must not infer love, attraction, loyalty, cheating or consent.
P36-D07	Pik Pulse must provide contextual recommendation explanations.
P36-D08	Recommendation feedback must be available directly on recommendation surfaces.
P36-D09	Users must have category and interest controls.
P36-D10	Sponsored recommendations must be clearly labelled.
P36-D11	People recommendations must not imply mutual interest.
P36-D12	Trust Centre must be the central location for safety and account-security controls.
P36-D13	Verification labels must specify what was verified.
P36-D14	Verification must never be represented as a guarantee of trustworthiness.
P36-D15	Reporting must be accessible from relevant content and profile surfaces.
P36-D16	Moderation decisions must provide an appropriate explanation.
P36-D17	Eligible consequential moderation decisions must have an appeal mechanism.
P36-D18	Privacy controls must be organised by understandable data categories.
P36-D19	Location sharing must be separate from location-based recommendation permissions.
P36-D20	Security alerts must not expose sensitive credentials or private report details.
P36-D21	Trust-critical actions must remain accessible during AI or Pulse outages.
P36-D22	The three pillars must have separate responsibilities and documented data boundaries.
P36-D23	All three pillars must support accessible error recovery.
P36-D24	AI, Pulse and Trust UX must undergo separate usability and safety validation.
14. Research gaps
Gap ID	Unresolved question
P36-G01	Which AI capabilities should be available in the initial release?
P36-G02	Which AI tasks need optional personal context?
P36-G03	What AI history-retention model is appropriate?
P36-G04	Which model or provider disclosures will be necessary?
P36-G05	What is the appropriate explanation depth for each Pulse category?
P36-G06	Which recommendation controls are understandable to first-time users?
P36-G07	How should recommendation feedback affect future ranking?
P36-G08	Which non-personalised feed modes are technically and operationally viable?
P36-G09	How should people recommendations be explained without implying romantic interest?
P36-G10	What verification providers and verification methods are appropriate?
P36-G11	What evidence-retention rules should apply to reports?
P36-G12	What moderation cases require mandatory human review?
P36-G13	What appeal service levels can Pik operationally guarantee?
P36-G14	Which security events require immediate notifications?
P36-G15	How should sensitive notifications behave on shared devices?
P36-G16	What privacy-dashboard terminology is best understood by Indian users?
P36-G17	How should multilingual Trust experiences handle Telugu, Hindi and English?
P36-G18	What accessibility testing coverage is needed for assistive technologies?
P36-G19	How should sponsored content be integrated without undermining recommendation transparency?
P36-G20	Which regional legal obligations apply to each Trust workflow?
P36-G21	What is the correct deletion experience across AI history, logs and retained security evidence?
P36-G22	How should users be notified when recommendation or AI capabilities materially change?
P36-G23	Which Trust Centre functions should be accessible before account registration?
P36-G24	How should Trust controls behave when a user loses access to their account?
P36-G25	What abuse-prevention measures are needed to prevent misuse of reporting and appeals?
15. Risk register
Risk ID	Risk	Mitigation
P36-R01	Users mistake AI output for verified information	Clear AI identification and limitations
P36-R02	AI creates deceptive messages	Manual review and sending
P36-R03	AI receives excessive personal context	Task-specific context controls
P36-R04	Recommendation explanations are misleading	Trace explanations to actual system inputs
P36-R05	People recommendations imply romantic interest	Neutral recommendation language
P36-R06	Users cannot control personalisation	Accessible preference management
P36-R07	Sponsored content appears organic	Persistent commercial labelling
P36-R08	Verification creates false trust	Precise verification scope
P36-R09	Reporting exposes reporters to retaliation	Restricted access and identity protection
P36-R10	Moderation decisions are difficult to challenge	Clear notices and appeals
P36-R11	Automated moderation creates unfair outcomes	Human oversight and review
P36-R12	Privacy controls are too complex	Plain-language grouping and usability tests
P36-R13	Location permission is confused with sharing	Separate permissions and sharing controls
P36-R14	Security alerts expose sensitive information	Privacy-preserving notification content
P36-R15	AI or Pulse outages affect safety workflows	Separate service boundaries and fallback UX
P36-R16	Users misunderstand deletion completion	Accurate deletion status and scope
P36-R17	Users cannot use Trust features accessibly	Assistive-technology validation
P36-R18	Multilingual warnings are misunderstood	Localised research and translation review
P36-R19	Feedback controls create unintended ranking effects	Controlled and documented feedback use
P36-R20	Trust UX promises services Pik cannot deliver	Operational capability and policy alignment
16. Final deliverables and completion status
Prompt 36
UX specification produced
Pik AI, Pik Pulse and Pik Trust UX

The report establishes:
- Three-pillar UX architecture.
- AI assistance and context-consent journeys.
- Recommendation explanations and ranking controls.
- Trust Centre, verification, privacy and security journeys.
- Reporting, moderation and appeals.
- 78 proposed pillar-specific screen destinations.
- Interaction states and recovery behaviour.
- Notification and accessibility requirements.
- Validation tasks, metrics and acceptance criteria.
- 24 proposed decisions, 25 research gaps and 20 risks.
  
  Status: UX SPECIFICATION PRODUCED — REQUIRES PROTOTYPE VALIDATION AND OWNER APPROVAL
Remaining work before design approval
1. Map the Prompt 36 screen IDs to the master screen inventory from Prompt 37.
2. Map every screen to its actual feature and microfeature IDs.
3. Produce low-fidelity wireframes for the critical journeys.
4. Validate AI disclosures and context permissions with users.
5. Validate Pulse explanations and personalisation controls.
6. Conduct safety testing of reporting, verification and appeals.
7. Test accessibility and multilingual comprehension.
8. Obtain product-owner approval and relevant privacy, legal and Trust reviews.
Development remains unauthorised. No implementation should begin until the full eight-stage planning process has been completed and the required decisions have been approved.

Sequence note: Prompt 36 was missing from the earlier visible sequence; Prompt 37 had already been produced. This report completes the missing Prompt 36 using its exact title and objective from the planning document. The next prompt in the source sequence is Prompt 38 — Interaction states, microinteractions and error recovery.
Sequence note: Prompt 36 was missing from the earlier visible sequence; Prompt 37 had already been produced. This report completes the missing Prompt 36 using its exact title and objective from the planning document. The next prompt in the source sequence is Prompt 38 — Interaction states, microinteractions and error recovery. complete this from another chat
Prompt 36 — Pik AI, Pik Pulse and Pik Trust UX
Research report initiated Stage 4 — UX design

Project: Pik Prema Ishq Kadal
Stage: 4 — UX Design
Prompt: 36 of the 80-prompt planning programme
Status: Research and product-design specification

1. Research objective
Define how Pik communicates its intelligence, recommendation, trust, safety and security systems to users through a transparent, understandable and controllable interface.

The central design principle is:

Pik must never make users feel that an invisible algorithm is making decisions about their relationships, controlling their social experiences or secretly evaluating their behaviour.

Users should understand:

Why Pik AI provides a particular suggestion.

Why Pik Pulse recommends a particular person or piece of content.

What information influenced a recommendation.

How to correct inaccurate information.

How to change recommendation preferences.

When a safety warning is generated and what it means.

How verification and moderation work.

What personal information Pik collects and uses.

How to challenge an automated decision.

How to control, disable or withdraw optional AI assistance.

This prompt establishes the UX requirements for three interconnected systems:

System

Primary responsibility

Pik AI

Assistance, explanations, insights and conversational intelligence

Pik Pulse

Discovery, ranking, recommendations and content relevance

Pik Trust

Verification, safety, moderation, privacy and security

These systems must have distinct responsibilities while sharing consistent interaction patterns.

2. Research foundations and design principles
The UX design should be informed by established human-computer interaction, explainable AI, privacy engineering, safety engineering and accessibility research.

2.1 Human-centred explainable AI
A 2024 systematic review published in IEEE Transactions on Pattern Analysis and Machine Intelligence examined 97 papers involving human evaluations of explainable AI.

The review identifies four important evaluation dimensions:

User trust.

User understanding.

Usability.

Human–AI collaboration performance.

Its important implication for Pik is that providing an explanation does not automatically make an AI system understandable or trustworthy. Explanations must be evaluated with actual users. 

PubMed

Pik implementation:

Give explanations at the point where users need them.

Explain relevant factors rather than displaying technical model terminology.

Distinguish known information from inferred information.

Display uncertainty where appropriate.

Allow users to correct inaccurate assumptions.

Allow users to reject AI suggestions without penalties.

Evaluate whether users actually understand the explanations.

2.2 Human control and oversight
The EU AI Act provides an important reference for human oversight. Article 14 addresses the ability to understand system limitations, recognise automation bias and disregard, override or reverse system outputs in applicable high-risk contexts. 

AI Act Service Desk

Pik should adopt human-control principles across its AI-assisted experiences, without incorrectly treating every Pik feature as legally classified as high-risk AI.

Design requirements:

AI suggestions must not become compulsory decisions.

Users must retain control over relationship choices.

AI-generated safety assessments must not automatically establish guilt.

Users must have ways to challenge consequential decisions.

Human review must be available for appropriate moderation appeals.

AI assistance must be distinguishable from human communication.

2.3 Privacy transparency and consent
India's Digital Personal Data Protection Rules, 2025 were notified on 14 November 2025. Rule 3 addresses understandable notices, itemised personal-data descriptions, specific purposes and accessible methods for withdrawing consent and exercising rights. The Rules have phased commencement provisions, so Pik must maintain a compliance implementation calendar rather than assuming every provision became operative immediately. 

India Code
+1

This has direct implications for Pik's interface.

A user should not need to navigate several unrelated screens to understand why their personal information is being processed.

2.4 Accessibility and predictable interaction
WCAG 2.2 provides a suitable baseline for accessibility evaluation. Particularly relevant requirements include error identification, input assistance, predictable navigation, accessible authentication, target sizes and programmatically available status messages. 

W3C
+1

Pik should apply these principles to all three systems, including warnings, recommendation explanations, moderation decisions and privacy controls.

3. Pik AI UX specification
AI Assistant Chat UI – Landing & Conversation Screens by Tedi Kurniadi on Dribbble
Your AI interface is making decisions your users don’t know about | by Lena C | Bootcamp | Mar, 2026 | Medium
Grammarly for iPhone | Grammarly
3.1 Purpose
Pik AI is the user's optional intelligent assistant.

It should help users understand their own preferences, navigate Pik, communicate more effectively and discover relevant experiences.

It must not behave like an authority over someone's personality, emotions, intentions or relationships.

3.2 Core AI interaction categories
Category

User-facing functionality

Conversational assistance

Ask questions and receive contextual help

Communication assistance

Optional message-writing and conversation suggestions

Profile assistance

Improve profile completeness and clarity

Self-reflection

Help users explore their stated preferences

Recommendation explanations

Explain why suggestions appear

Social assistance

Recommend relevant activities and experiences

Relationship guidance

Offer general communication and boundary guidance

Product assistance

Explain settings, features and account functionality

3.3 AI disclosure
Every direct AI interaction must be identifiable as AI-generated.

Recommended interface:

Pik AI

AI assistant
Hey! I can help you explore your interests, improve your profile or understand your recommendations.

AI-generated assistance. Check important information before acting on it.

Improve my profile
Explain a recommendation
Explore activities
Requirements:

AI identity must remain visible throughout the conversation.

Generated content must not imitate a human moderator or another user.

AI-generated messages must not be presented as verified facts.

Users must be able to distinguish AI-generated suggestions from their own text.

Where AI-generated media or manipulated content is presented, appropriate disclosure must be provided.

The EU AI Act's Article 50 transparency provisions are particularly relevant to Pik's European deployment, including direct interaction with AI systems. The European Commission's guidance identifies 2 August 2026 as the application date for the relevant Article 50 obligations. 

Shaping Europe’s digital future
+1

3.4 AI explanation interface
Pik AI should explain its recommendations through a consistent explanation component.

Why am I seeing this suggestion?

Based on your stated preferences

You indicated an interest in outdoor activities.

You selected a preference for meaningful conversations.

You expressed interest in discovering new experiences.

These are preference-based signals, not a prediction of another person's feelings or intentions.

Was this explanation helpful?

Helpful
Not helpful
Incorrect
View the information used · Correct my preferences · Manage AI settings

Explanation requirements:

State the reason in ordinary language.

Identify the relevant information categories.

Indicate whether the explanation reflects user-provided information, system rules or model inference.

Avoid exposing another user's private information.

Include an explanation date or relevant freshness indicator where appropriate.

Provide correction and preference-management controls.

3.5 AI correction and override mechanisms
Pik AI must support corrections at three levels.

Level

Example

Expected behaviour

Immediate

That is not what I meant

Correct the current response

Preference

I am no longer interested in this

Update the relevant preference if authorised

Data

This information is incorrect

Provide a way to inspect and correct the underlying data

Important distinction: correcting one AI response must not silently rewrite a user's permanent profile.

The user must understand whether a correction affects:

Only the current conversation.

A temporary recommendation preference.

Their saved profile.

A longer-term personalisation setting.

3.6 AI consent and control centre
Pik should provide an AI settings section with separate controls for different purposes.

Setting

Default UX requirement

AI conversational assistance

Explicit activation or clear availability controls

AI profile suggestions

User-controlled

AI message suggestions

User-controlled

AI recommendation explanations

Available when recommendations appear

AI personalisation

Separate, understandable consent and controls where required

AI-generated content

Clearly labelled

Personalisation history

View and manage where applicable

AI data access

Explain applicable data categories and purposes

Disabling optional personalisation should not automatically disable essential account-security and safety functions. Those functions must have separately explained purposes and lawful processing grounds.

4. Pik Pulse UX specification
Ai Dating App designs, themes, templates and downloadable graphic elements on Dribbble
Social Media Mobile App UI Redesign by Imran Jakir on Dribbble
AI Personalization Solutions with User Control
4.1 Purpose
Pik Pulse is the recommendation and discovery intelligence layer.

Its UX responsibility is not simply to show users what an algorithm considers most relevant.

It must help users understand, influence and control their discovery experience.

4.2 Recommendation transparency
Every significant recommendation surface should have an accessible explanation.

Examples:

Why this person?

Why this post?

Why this activity?

Why am I seeing this video?

Why is this account appearing again?

Why has this recommendation changed?

The explanation should identify the most relevant factors without disclosing another person's private preferences or exposing exploitable ranking details.

4.3 Recommendation explanation card
Why this recommendation?

Shared interests

You both selected an interest in travel and outdoor activities.

Interaction preferences

Your stated preferences overlap in the types of conversations you enjoy.

Your discovery settings

This recommendation fits your current discovery preferences.

This is a recommendation, not a compatibility guarantee or a statement about someone's feelings.

More like this
Show me less
Not relevant
Manage discovery preferences

4.4 Ranking transparency
Pik Pulse should avoid presenting a single unexplained compatibility percentage as an objective measurement of relationship success.

Recommendations should be separated by context:

Friends.

Dating.

Casual connections.

Groups and communities.

Activities and experiences.

Social content.

The interface should explain the factors relevant to each recommendation type.

It should not present one ranking as proof that someone is more valuable, attractive, trustworthy or emotionally suitable than another person.

4.5 User ranking controls
The following controls should be available:

Control

Function

More like this

Increase similar recommendations

Show less

Reduce similar recommendations

Not relevant

Provide negative relevance feedback

Hide

Remove a recommendation from the current surface

Reset preferences

Clear eligible customisation settings

Pause personalisation

Temporarily limit optional personalisation

Manage interests

Edit declared interests

Manage discovery

Change discovery criteria

Feedback must be meaningful. A user who repeatedly selects Not Relevant should not continue receiving essentially identical recommendations without a reasonable explanation.

4.6 Fairness and diversity
Pik Pulse should avoid feedback loops that repeatedly expose users to a narrow category of people or content.

The UX should support:

Discovery diversity.

User-controlled exploration.

Relevant recommendations across different interests.

Clear separation between eligibility filters and ranking preferences.

Protection against discriminatory filtering.

Appropriate explanations when recommendations are unavailable.

The system must not imply that a lower ranking means a person's worth or social value is lower.

4.7 Recommendation controls and boundaries
A critical product distinction:

Eligibility determines whether a recommendation is permissible; ranking determines which eligible recommendation is displayed first.

Users should not be allowed to override another person's privacy, consent or safety restrictions through ranking preferences.

5. Pik Trust UX specification
Muzz: Where Single Muslims Meet for Love & Marriage
Rumors Dating — AI-Assisted Dating & Social Discovery
Drime Security: your files encrypted, in Europe
5.1 Purpose
Pik Trust is the user-facing trust, safety, verification, privacy and security experience.

Its purpose is to make users feel informed and protected without creating a false impression that Pik can guarantee another person's identity, intentions or behaviour.

Pik Trust must communicate four different concepts separately:

Identity assurance.

Behaviour and content moderation.

User-controlled safety.

Account and data security.

These must never be collapsed into one universal trust score.

5.2 Verification UX
Pik should distinguish different verification types.

Verification type

What it establishes

What it does not establish

Phone verification

Access to a phone number at verification time

Real-world identity

Email verification

Access to an email address

Identity or trustworthiness

Photo verification

Completion of an approved photo-check process

Legal identity

Government ID verification

Verification outcome against an identity document through an approved process

Good intentions or safe behaviour

Liveness verification

Completion of a liveness assessment

Complete protection against impersonation

Verification badges must communicate exactly what has been checked.

Proposed interface:

Verification centre

2 completed
Phone verified

Phone access verification completed

Verified
Photo verified

Photo verification process completed

Verified
Identity verification

Optional verification process

Not completed
Verification confirms only the specific check described. It does not guarantee someone's intentions or conduct.

Additional requirements:

Explain the verification process before requesting sensitive documents.

Show what data is collected and why.

Explain whether an external verification provider is involved.

Show verification status and any expiry or re-verification requirement.

Avoid publicly exposing identity documents.

Provide an appeal mechanism for failed or incorrectly rejected verification.

Explain what happens to verification data after completion.

5.3 Moderation transparency
Users should receive meaningful explanations when Pik takes moderation action.

The interface must distinguish:

Content removal.

Content visibility restriction.

Warning.

Temporary feature restriction.

Temporary account suspension.

Permanent account termination.

Safety-related emergency restrictions.

A moderation decision should not be communicated through an unexplained generic error.

Proposed moderation notification:

Content restriction notice

Action taken
Your recent content has been restricted following a review under Pik's community guidelines.

What happened?

The content was identified as potentially violating the applicable content policy.

What can you do?

Review the relevant guideline.

Request a review if you believe the decision is incorrect.

Check your appeal status.

Decision reference: MOD-EXAMPLE · Illustrative interface only

View policy
Request review
Pik should disclose the relevant policy and sufficient reasoning without revealing private reporter information or operational details that could facilitate abuse.

5.4 Moderation appeal journey
Decision notification

Explain the restriction, affected feature, relevant policy and decision status.

Appeal submission

Allow the user to explain why the decision should be reconsidered and supply relevant context.

Review

Route the case to an appropriate reviewer. Automated assistance may support prioritisation but should not be represented as independent human review.

Appeal outcome

Explain whether the original decision was upheld, modified or reversed.

Further recourse

Provide applicable external complaint or dispute-resolution information where required.

The EU Digital Services Act provides an important reference for this design. Article 20 establishes internal complaint-handling requirements for covered online platforms, including accessibility, timely and diligent handling, reasoned decisions and appropriately qualified staff supervision. Applicability to Pik must be assessed based on its actual service classification and market presence. 

EUR-Lex
+1

5.5 Safety controls
Safety controls should be available directly from profiles, chats, social content and interaction menus.

Control

User experience

Block

Prevent further contact according to defined platform rules

Mute

Stop selected notifications or visibility

Restrict

Limit interactions without necessarily notifying the other user

Report

Submit a safety or policy concern

Hide content

Remove content from the user's experience

Unmatch

End a connection

Location privacy

Manage location-sharing permissions

Message controls

Manage who can initiate contact

Media controls

Manage unwanted or sensitive media

Emergency help

Access appropriate local support information

These actions should be easy to locate and should not require navigating through multiple settings pages.

5.6 Reporting UX
Reports should be structured enough to support appropriate investigation without forcing users to disclose unnecessary sensitive information.

Proposed reporting categories:

Harassment or bullying.

Impersonation.

Scam or financial exploitation.

Unwanted sexual content.

Threats or intimidation.

Stalking or unwanted contact.

Fake or misleading profiles.

Spam.

Hate or discriminatory content.

Other safety concern.

Reporting flow:

Report a concern

What would you like to report?

Harassment or bullying

Impersonation

Scam or financial exploitation

Unwanted content

Other safety concern

You can report without confronting the other user. Reporting does not automatically establish that a violation occurred.

The user should receive:

Report reference.

Submission confirmation.

Expected next-step information where possible.

Status updates where appropriate.

Final outcome information to the extent permitted by privacy and safety constraints.

5.7 Privacy dashboard
The privacy dashboard should be a central part of Pik Trust, not an isolated settings page.

5 công cụ tốt nhất để quản lý quyền ứng dụng trên Android - QuanTriMang.com
Proposed structure:

Section

Information and controls

Personal information

Profile information and saved details

Data usage

Categories of information processed and purposes

AI personalisation

AI-related information use and controls

Discovery privacy

Visibility and recommendation preferences

Location privacy

Location permissions and sharing settings

Contacts and integrations

Connected sources and permissions

Communication privacy

Message and social privacy controls

Data access

Available access and export functions

Data correction

Correct inaccurate personal information

Data deletion

Delete eligible information and account

Consent management

Review and withdraw applicable consent

Third-party sharing

Explain relevant external processors and recipients

The dashboard should show three separate things:

What Pik knows or stores.

What Pik uses that information for.

What the user can change, withdraw, correct or delete.

A privacy dashboard must not falsely suggest that every processing operation is consent-based. Different lawful processing grounds and mandatory security operations need appropriate explanations.

5.8 Security notifications
Pik should provide an account security notification system covering important events.

Event

Notification

Available action

New device login

New sign-in detected

Review device

Unusual sign-in

Sign-in requires attention

Secure account

Password change

Password updated

Report if unauthorised

MFA change

Authentication settings changed

Review settings

New session

New active session

Manage sessions

Account recovery

Recovery process initiated

Verify activity

Email or phone change

Account contact information changed

Confirm or report

Suspicious activity

Potential account risk detected

Review security

Example:

New sign-in detected

A sign-in to your Pik account was detected from a new device.

Example notification — not an actual login record.

Device: New Android device

Location: Approximate location, where available

Time: Displayed in your local time zone

That was me
Secure my account
Security notifications must avoid exposing sensitive details on lock screens by default. Users should be able to configure notification previews.

5.9 Security centre
The security centre should include:

Active sessions.

Connected devices.

Login history.

Authentication methods.

Passkey and MFA management.

Account recovery options.

Security notifications.

Suspicious activity reporting.

Session termination.

Security guidance.

Users should be able to terminate an unfamiliar session without contacting customer support.

6. Unified UX architecture across the three systems
Although Pik AI, Pik Pulse and Pik Trust are separate systems, their interfaces must follow a shared design language.

6.1 Shared component catalogue
Component

Primary use

AI disclosure label

Identifies AI-generated interactions

Explanation card

Explains a recommendation or AI suggestion

Confidence/uncertainty indicator

Communicates limitations where meaningful

Feedback control

Collects user feedback

Preference editor

Changes recommendation preferences

Consent sheet

Explains and obtains applicable consent

Safety warning

Communicates a potential risk

Verification badge

Shows a specific completed verification

Moderation notice

Communicates a policy action

Appeal form

Challenges an eligible decision

Privacy summary card

Summarises data usage

Security alert

Communicates an account-security event

Activity history

Shows relevant account and security events

Action confirmation

Confirms consequential operations

6.2 Information hierarchy
Every major system should follow this hierarchy:

What happened? Clear identification of the event or recommendation.

Why did it happen? Relevant explanation.

What information was involved? Appropriate transparency.

What does it mean? Consequences and limitations.

What can the user do? Available actions.

What happens next? Confirmation, recovery or follow-up.

6.3 Interaction principles
Pik should consistently apply these principles:

No hidden consequential actions.

No misleading verification claims.

No unexplained automated penalties.

No confusing consent controls.

No forced acceptance of AI suggestions.

No unnecessary repetition of permission requests.

No irreversible action without appropriate confirmation.

No automatic assumption that feedback equals consent.

No false certainty in AI-generated explanations.

No confusing security warnings with ordinary product notifications.

The FTC's dark-patterns report provides a useful design warning: privacy choices should not be buried, ambiguous, misleading or structured to steer users into accepting data collection they do not understand. 

Federal Trade Commission
+1

7. End-to-end user journeys
The following journeys translate the design principles into practical product behaviour.

Journey A — Understanding an AI recommendation
Recommendation appears in Pik Pulse.
User opens Why am I seeing this?
Pik explains the relevant preference signals.
User identifies an incorrect preference.
User corrects the preference.
Pik confirms whether the correction affects the profile, personalisation or only the current recommendation.
Success condition: The user understands and can correct the recommendation inputs without losing control over their profile.

Journey B — Challenging a moderation decision
User receives a moderation notification.
User opens the explanation and applicable policy.
User chooses to appeal.
User submits an explanation and relevant evidence.
Pik provides a reference number and review status.
User receives a reasoned outcome.
Success condition: The user can understand and challenge the action through an accessible process.

Journey C — Managing privacy
User opens Pik Trust → Privacy Dashboard.
User reviews the categories of information used.
User inspects purposes and applicable permissions.
User changes an optional personalisation preference.
User receives confirmation of the change.
The relevant backend processing and future collection behaviour follow the updated setting.
Success condition: The interface accurately reflects the underlying data-processing state.

Journey D — Responding to a suspicious login
User receives a security notification.
User opens the security centre.
User inspects the unfamiliar session.
User terminates the session.
Pik guides the user through appropriate account protection.
User receives confirmation and can review remaining active sessions.
Success condition: The user can secure the account without depending on manual support intervention.

8. Data and information architecture requirements
The UX must be supported by reliable underlying records. A notification or explanation cannot be accurate if the system does not know what actually happened.

The following is a proposed logical information catalogue, not a final database schema. Prompt 44 will establish the authoritative physical data model.

8.1 Core information entities
Entity

Purpose

Important information

AIInteraction

Record AI interactions

Interaction ID, user ID, timestamp, AI feature

AIExplanation

Store explanation metadata

Explanation type, reason categories, version

AIConsent

Record relevant user choices

Purpose, status, timestamp, policy version

AIFeedback

Capture feedback

Feedback type, target, correction

PulseRecommendation

Record recommendations

Recommendation type, ranking context, status

PulseFeedback

Capture ranking feedback

Relevant, irrelevant, hide, preference change

VerificationRecord

Track verification outcomes

Type, provider, status, date

ModerationCase

Manage moderation events

Case ID, category, action, status

ModerationAppeal

Track appeals

Appeal ID, submission, review, outcome

SafetyReport

Manage reports

Report category, status, priority

PrivacyRequest

Manage privacy operations

Access, correction, deletion, withdrawal

SecurityEvent

Record account-security events

Event type, device reference, timestamp

UserSession

Track active sessions

Session ID, device, creation, expiry

TrustNotification

Manage trust-related notifications

Notification type, delivery, status

8.2 Data separation requirements
Pik must distinguish between:

User-provided information.

Inferred preferences.

AI-generated content.

Recommendation signals.

Verification evidence.

Moderation evidence.

Security telemetry.

User feedback.

Legal and operational audit records.

These categories must not be treated as interchangeable.

For example, an AI-generated interpretation of someone's communication style must not automatically become a verified profile attribute.

8.3 Data provenance
Every important explanation should have enough provenance to identify:

Which system generated it.

Which feature produced it.

Which information categories were considered.

When the information was current.

Which model or ruleset version was involved, where relevant.

Whether the explanation is generated, rule-based or human-authored.

The NIST AI Risk Management Framework identifies accountability, transparency, explainability, interpretability, privacy enhancement and fairness as interconnected characteristics of trustworthy AI. It also stresses that transparency should support meaningful understanding and redress. 

NIST Publications
+2

9. Accessibility and inclusive UX requirements
Pik's trust-related interfaces can contain sensitive information and emotionally difficult situations. Accessibility is therefore a foundational requirement.

9.1 Accessibility standards
Use WCAG 2.2 Level AA as the proposed accessibility baseline, subject to applicable local legal requirements and platform-specific guidance.

Area

Requirement

Colour contrast

Text and controls meet applicable contrast thresholds

Text scaling

Interfaces support enlarged text

Screen readers

Controls have meaningful accessible labels

Focus management

Dialogues and sheets manage focus correctly

Error messages

Errors identify the problem and provide correction guidance

Touch targets

Meet WCAG 2.2 minimum target-size requirements or applicable exceptions

Authentication

Provide accessible authentication alternatives

Motion

Respect reduced-motion preferences

Status updates

Important status changes are announced accessibly

Language

Use clear, understandable language

Reference: W3C — WCAG 2.2.

9.2 Language localisation
Pik's interface should support:

English.

Telugu.

Hindi.

Other Indian languages selected for launch markets.

International languages as market expansion occurs.

Particular attention is required for Telugu-English and Hindi-English code-switching.

Examples:

Technical wording

Suggested user-facing wording

Recommendation ranking

Why this is being shown

Automated moderation

Content review

Personalisation

Recommendations based on your preferences

Data processing

How your information is used

Session termination

Sign out this device

Consent withdrawal

Stop allowing this optional use

Appeal

Ask us to review this decision

Translations must preserve legal and operational meaning. Critical safety instructions should undergo native-language review rather than relying solely on automatic translation.

9.3 Emotional accessibility
Pik should also consider how interfaces affect people during sensitive interactions.

Examples:

A user reporting harassment should not be forced to interact with the reported account.

A user receiving an account restriction should receive neutral explanations rather than accusatory language.

A user changing relationship preferences should not be pressured to explain their decision.

A user rejecting an AI suggestion should not receive guilt-inducing messages.

A user requesting account deletion should not encounter manipulative retention screens.

10. UX requirements and acceptance criteria
These are proposed product acceptance requirements for Prompt 36. They are not claims that the features have already been implemented.

ID

Requirement

Acceptance condition

UX36-01

AI disclosure

AI interactions are distinguishable from human communication

UX36-02

AI explanations

Relevant explanations are available for supported AI suggestions

UX36-03

AI uncertainty

Unsupported certainty and deterministic relationship claims are avoided

UX36-04

AI correction

Users can correct inaccurate information

UX36-05

AI override

Users can reject optional AI suggestions

UX36-06

Pulse transparency

Supported recommendations have understandable explanations

UX36-07

Ranking controls

Users can manage eligible recommendation preferences

UX36-08

Recommendation feedback

Feedback is acknowledged and processed appropriately

UX36-09

Verification clarity

Each verification badge identifies what was checked

UX36-10

Moderation transparency

Consequential moderation actions have understandable explanations

UX36-11

Appeals

Eligible decisions have accessible appeal journeys

UX36-12

Safety controls

Core safety controls are accessible from relevant surfaces

UX36-13

Privacy dashboard

Users can review applicable data categories and purposes

UX36-14

Consent management

Applicable optional consent can be managed and withdrawn

UX36-15

Security notifications

Important security events generate appropriate notifications

UX36-16

Session management

Users can inspect and terminate active sessions

UX36-17

Accessibility

Relevant screens pass defined accessibility testing

UX36-18

Localisation

Critical UX and safety content supports approved languages

UX36-19

Auditability

Important trust-related events have appropriate audit records

UX36-20

Cross-system consistency

AI, Pulse and Trust use consistent interaction and disclosure patterns

10.1 Suggested validation metrics
These metrics should be tested during Prompt 40 and Prompt 66.

Metric

What it measures

Explanation comprehension

Whether users correctly understand explanations

Explanation usefulness

Whether explanations help users make informed choices

Correction completion rate

Whether users can correct inaccurate information

Recommendation control success

Whether users can successfully change preferences

Appeal completion rate

Whether users can complete an appeal

Appeal accessibility

Whether users can find and use the appeal process

Privacy task completion

Whether users can find and change relevant settings

Security response time

Time required to respond to account-security events

False-warning rate

Frequency of incorrect safety warnings

Accessibility defect rate

Frequency and severity of accessibility issues

Trust-related support rate

Frequency of support requests caused by unclear trust UX

Important measurement rule: a high recommendation acceptance rate does not necessarily indicate good recommendations, and a low appeal rate does not necessarily indicate fair moderation.

Metrics must be interpreted alongside qualitative user research and safety outcomes.

11. Failure scenarios and required UX responses
Scenario

Required interface response

AI cannot explain an output reliably

Explain the limitation rather than inventing a reason

AI produces incorrect information

Allow correction and appropriate feedback

Recommendation data becomes outdated

Display updated information or refresh the recommendation

User changes discovery preferences

Confirm the change and its expected effect

Verification provider is unavailable

Show pending status and recovery information

Verification fails

Explain the failure category and available next steps

Moderation decision is reversed

Communicate reversal and restore eligible access

Appeal is delayed

Display the pending status and available support

Privacy preference update fails

Clearly communicate that the change was not completed

Security notification delivery fails

Use an appropriate alternative channel where available

User loses network connectivity

Preserve safe, retryable actions and explain unavailable functionality

User requests account deletion

Explain the process, consequences, status and applicable retention exceptions

11.1 Critical design rule: distinguish action status
Pik must distinguish:

Requested.

Processing.

Completed.

Failed.

Rejected.

Under review.

Reversed.

Expired.

For example, a user clicking Delete Account must not immediately see Account Deleted if the backend has only accepted the request.

This is particularly important for privacy, verification, moderation and security operations.

12. Research and implementation risks
Risk

Potential consequence

Required mitigation

False AI confidence

Users over-trust generated interpretations

Uncertainty communication and evaluation

Explanation oversimplification

Users misunderstand recommendation logic

User-tested explanation patterns

Sensitive inference

Inappropriate profiling

Prohibited inference policies and privacy review

Verification overclaiming

Users assume a badge guarantees safety

Verification-specific labels

Automated moderation errors

Unfair restrictions

Appeals and human review where appropriate

Recommendation manipulation

Reduced user autonomy

User controls and independent fairness evaluation

Privacy dark patterns

Users make uninformed decisions

Neutral, accessible consent design

Security alert fatigue

Important alerts are ignored

Severity-based notification design

Inconsistent translations

Safety or consent misunderstanding

Native-language quality assurance

Excessive data exposure

Privacy and security incidents

Data minimisation and access controls

Feedback misuse

Users are incorrectly profiled

Separate transient feedback from persistent profile data

12.1 Important architectural boundary
The three systems must not silently share unrestricted information.

For example:

Pik Pulse should not automatically interpret a moderation report as proof that someone is dangerous.

Pik AI should not have unrestricted access to private verification documents.

Pik Trust should not treat recommendation popularity as evidence of identity or safety.

A user blocking someone must not automatically expose their private reasons to that person.

AI-generated relationship interpretations must not become moderation evidence without a separately defined, justified and reviewed process.

These boundaries must be reflected in the permissions and service architecture developed in Stage 5.

13. Proposed product decisions
The following decisions are recommended for inclusion in the Pik Product Knowledge Base.

Decision ID

Proposed decision

Status

P36-D01

Pik AI must clearly identify AI-generated interactions

Proposed

P36-D02

AI explanations must use understandable language

Proposed

P36-D03

Users must be able to correct inaccurate AI assumptions

Proposed

P36-D04

AI recommendations must remain optional

Proposed

P36-D05

Pik Pulse must provide recommendation transparency

Proposed

P36-D06

Recommendation feedback must influence eligible future recommendations

Proposed

P36-D07

Friends, Dating and Casual discovery must remain contextually separate

Proposed

P36-D08

Verification badges must describe the actual verification performed

Proposed

P36-D09

Moderation decisions must have appropriate explanations and appeals

Proposed

P36-D10

Pik Trust must provide a central privacy dashboard

Proposed

P36-D11

Important account-security events must be communicated

Proposed

P36-D12

Sensitive actions must have appropriate confirmation and recovery

Proposed

P36-D13

No universal trust score should be displayed

Proposed

P36-D14

Accessibility and localisation must apply across all three systems

Proposed

P36-D15

Trust-related systems must have explicit information-access boundaries

Proposed

These are design recommendations, not approved product decisions. They require formal review under the project's change-control process.

14. Research limitations and remaining gaps
This report establishes the UX framework. It does not establish that every regulatory, scientific or operational question has been conclusively resolved.

Research gap

Why it matters

Next research action

Explainable recommendation research

Different explanation techniques may produce different user outcomes

Compare explanation formats through controlled usability studies

Trust badge effectiveness

Users may interpret verification differently

Test comprehension across user groups

AI transparency

Disclosure requirements vary by jurisdiction and feature

Complete jurisdiction-specific legal review

Privacy dashboard effectiveness

Users may misunderstand complex data-processing information

Conduct usability and comprehension testing

Moderation appeals

Review requirements differ by market and service classification

Complete legal and operational review

Safety warning accuracy

False positives and false negatives both create harm

Establish independent safety evaluation

Multilingual safety UX

Translation errors can change the meaning of warnings

Conduct native-language validation

Recommendation fairness

Different user groups may experience unequal exposure

Define measurable fairness and diversity tests

Security notifications

Different attack scenarios require different responses

Conduct threat modelling and incident simulations

Research status
INITIAL_COVERAGE
The major UX domains have been mapped and initial authoritative sources identified. This is not equivalent to exhaustive research, specialist legal approval or completed user testing.

15. Research source register
The following sources form the initial evidence base for this prompt.

Source

Application to Pik

Human-Centered Explainable AI — IEEE TPAMI, 2024

Human understanding and explanation evaluation

NIST AI Risk Management Framework 1.0

AI trustworthiness and governance

EU AI Act — Article 14

Human oversight and override

European Commission — AI transparency guidelines

AI interaction disclosure

India DPDP Rules, 2025

Consent notices and privacy UX

EU Digital Services Act — Article 20

Moderation complaint and appeal UX

W3C WCAG 2.2

Accessibility

FTC — Bringing Dark Patterns to Light

Ethical consent and privacy interface design

Google Play User Data Policy

Android data disclosure and consent

Google Play — Prominent Disclosure and Consent Best Practices

Permission request UX

Evidence qualification: These references support the design principles, but do not independently validate every proposed Pik feature. Legal applicability must be assessed against actual functionality, market, service classification and commencement dates.

16. Prompt 36 completion assessment
Prompt 36
Pik AI, Pik Pulse and Pik Trust UX

Report produced
Research foundations

Covered
Pik AI interface requirements

Covered
Pik Pulse transparency and controls

Covered
Pik Trust and verification UX

Covered
Privacy dashboard and security alerts

Covered
Moderation and appeals

Covered
Accessibility and localisation

Covered
Acceptance criteria and research gaps

Covered
Outstanding: User validation, deeper evidence review, specialist legal review and formal approval of proposed decisions.

Important documentation boundary: Prompt 36 defines the UX principles and requirements. Prompt 37 owns the comprehensive screen inventory and individual screen specifications. Prompt 38 owns the detailed interaction states, transitions, microinteractions and error-recovery specifications. These responsibilities should remain separate to avoid duplicated or contradictory documentation.

17. Next prompt in the source sequence
Next — Prompt 38
Interaction states, microinteractions and error recovery
Stage 4 — UX Design

Define loading, success, empty, offline, error, permission-denied, disabled, pending, retrying, deleted, expired and restricted states.

Specify animations, transitions, haptics, gestures, feedback, confirmations, undo and recovery.

Ensure interactions remain predictable and accessible rather than merely decorative.

Execution rule: Preserve Prompt 37 as already completed. Do not repeat it or renumber the sequence.

The next work should build directly on Prompts 36 and 37, converting their UX requirements and screen inventory into a comprehensive interaction-state specification.

No application code should be written during this planning stage.

next
