Prompt 11: Master Feature Inventory and Classification

This is where we begin converting Pik's product vision into a traceable feature system.

The report will consolidate the features across all ten pillars, identify duplicates and overlaps, preserve previously proposed capabilities, assign unique identifiers, classify features by type and lifecycle, identify missing modules, and establish the master inventory that subsequent decomposition reports will use.

No application code will be written. The next stage remains product specification and planning.

next
Worked for 2m 56s
Stage 2 — Complete Feature Decomposition
Prompt 11: Master Feature Inventory and Classification
Pik (Pik Prema Ishq Kadal) · Master product inventory · Version 0.1

Objective: Create a complete inventory of every proposed Pik feature across all ten pillars. Consolidate existing feature catalogues, previous discussions and approved requirements. Identify duplicates, overlapping functionality, ambiguous names, missing modules and features with unclear ownership. Assign unique IDs, descriptions, categories, priority candidates and lifecycle status. Do not discard an existing approved feature without documenting the reason and obtaining approval.
1. Executive summary
Pik has a broad proposed feature set covering people discovery, connection development, messaging, social participation, shared experiences, personal development, AI assistance, recommendations, trust and common platform services.

The main inventory challenge is not simply listing features. It is preventing the product from becoming an unnecessarily large collection of disconnected modules.

The inventory therefore follows three rules:
1. Preserve the ten-pillar architecture as the overall product structure.
2. Keep six pillars as the primary user-facing product pillars: Discover, Connect, Chat, Social, Explore and Grow.
3. Treat Pik AI, Pik Pulse, Pik Trust and Shared Platform as supporting capabilities that improve and govern the six primary pillars, rather than four additional destinations that independently accumulate unrelated features.
This reflects the earlier product simplification: avoid introducing new features unless they meaningfully improve one of the six primary pillars. Existing proposed features are retained in the inventory, but their status is distinguished from approved requirements.
1.1 Master inventory structure
Pik product architecture
Six primary product pillars
Discover
Connect
Chat
Social
Explore
Grow
Four supporting platform layers
Pik AI
Pik Pulse
Pik Trust
Shared Platform
Supporting layers provide capabilities to the six primary pillars; they do not justify duplicating their functionality.
1.2 What this report establishes
- A master feature taxonomy.
- Unique feature identifiers.
- Feature ownership across the ten pillars.
- A consolidated feature catalogue.
- Classification by functional type.
- Priority candidates.
- Lifecycle status.
- Duplicate and overlap analysis.
- Missing-module analysis.
- Cross-pillar dependencies.
- A change-control approach for preserving existing requirements.
This is an inventory, not a detailed implementation specification. Microfeature decomposition, interaction states and system functions will be handled in Prompt 12 and the pillar-specific reports.
2. Classification methodology
Each feature receives a unique identifier and a set of classification attributes.
2.1 Feature ID convention
Proposed ID structure:

PIK-[PILLAR]-[CATEGORY]-[NUMBER]

Examples:
- PIK-DIS-PRO-001 — Discover profile management.
- PIK-CON-REL-001 — Connect relationship progression.
- PIK-CHA-MSG-001 — Chat messaging.
- PIK-SOC-FED-001 — Social feed.
- PIK-EXP-ACT-001 — Explore activity discovery.
- PIK-GRO-GOL-001 — Grow personal goals.
- PIK-AI-AST-001 — Pik AI assistance.
- PIK-PUL-REC-001 — Pik Pulse recommendations.
- PIK-TRU-SAF-001 — Pik Trust safety controls.
- PIK-SHP-IDN-001 — Shared Platform identity.
IDs should remain stable even if the feature name changes. A retired feature ID should never be reused for an unrelated capability.
2.2 Classification dimensions
Dimension	Values	Purpose
Pillar	Ten pillars	Assigns product ownership
Functional category	Identity, discovery, communication, content, etc.	Organises features
Feature type	User-facing, supporting, governance, infrastructure	Clarifies responsibility
Priority candidate	P0, P1, P2, P3	Supports later prioritisation
Lifecycle status	Existing proposal, proposed, conditional, deferred, prohibited, retired	Records maturity
Release candidate	MVP, early expansion, later expansion, research-dependent	Supports roadmap planning
Risk	Low, moderate, elevated, high, critical	Indicates review requirements
Dependency	Other feature IDs	Establishes relationships
Approval	Pending, approved, rejected	Prevents suggestions becoming requirements accidentally
2.3 Priority definitions
Priority	Meaning
P0	Foundational capability required for the approved core product journey
P1	Important capability for a coherent early product
P2	Valuable expansion after core validation
P3	Optional, advanced or research-dependent capability
Priority here is a candidate, not an approved delivery commitment.
2.4 Lifecycle status definitions
Status	Meaning
Existing proposal	Previously discussed or listed
Proposed	Included in the current product design
Conditional	Requires research, specialist review or another dependency
Deferred	Retained but not prioritised for early delivery
Restricted	Subject to strict ethical, privacy or safety conditions
Prohibited	Must not be implemented in the described form
Retired	Formally removed following an approved decision
An existing proposal is not automatically an approved requirement.
3. Master inventory — Discover
Primary pillar 01
Purpose: Help users represent themselves, discover people and explore relevant social opportunities based on their chosen intentions and preferences.
ID	Feature	Description	Type	Priority	Status
PIK-DIS-PRO-001	User profile	Central personal profile	Core	P0	Existing proposal
PIK-DIS-PRO-002	Profile information	Name, age eligibility, bio and profile details	Core	P0	Existing proposal
PIK-DIS-PRO-003	Profile photographs	Profile image management	Core	P0	Existing proposal
PIK-DIS-PRO-004	Profile media	Additional profile media where permitted	Core	P1	Existing proposal
PIK-DIS-INT-001	Connection intention	Friendship, adult dating and other permitted intentions	Core	P0	Existing proposal
PIK-DIS-INT-002	Intent management	Change or pause selected intentions	Core	P1	Proposed
PIK-DIS-INT-003	Interest selection	Select personal interests	Core	P0	Existing proposal
PIK-DIS-INT-004	Interest categories	Music, films, sports, food, travel, technology, gaming, art, fitness and professions	Core	P1	Existing proposal
PIK-DIS-QST-001	Profile questionnaire	Questions for profile enrichment	Core	P1	Existing proposal
PIK-DIS-QST-002	Adaptive questionnaires	Contextual follow-up questions	Advanced	P2	Conditional
PIK-DIS-QST-003	Questionnaire management	Edit, skip or update answers	Supporting	P1	Proposed
PIK-DIS-PRF-001	Profile completeness	Indicate how much profile information is supplied	Supporting	P1	Proposed
PIK-DIS-PRF-002	Profile evolution	Update profile information over time	Core	P1	Existing proposal
PIK-DIS-PRF-003	Profile levels	Levels reflecting profile richness or information completeness	Supporting	P2	Conditional
PIK-DIS-VER-001	Identity verification	Verification of identity-related claims	Trust-dependent	P1	Conditional
PIK-DIS-VER-002	Photo verification	Verification of profile-photo authenticity	Trust-dependent	P1	Conditional
PIK-DIS-VER-003	Verification indicators	Display what was actually verified	Supporting	P1	Conditional
PIK-DIS-SRC-001	People discovery	Browse potential connections	Core	P0	Existing proposal
PIK-DIS-SRC-002	Search people	Search permitted profile information	Core	P1	Proposed
PIK-DIS-SRC-003	Discovery filters	Filter by relevant declared preferences	Core	P1	Proposed
PIK-DIS-SRC-004	Interest-based discovery	Find people with shared interests	Core	P0	Existing proposal
PIK-DIS-SRC-005	Friendship discovery	Discover potential friends	Core	P0	Existing proposal
PIK-DIS-SRC-006	Adult dating discovery	Discover adult dating candidates	Core	P0	Existing proposal
PIK-DIS-SRC-007	Casual social discovery	Discover people for casual social interaction	Core	P1	Existing proposal
PIK-DIS-SRC-008	International discovery	Discover people across countries or regions	Advanced	P2	Existing proposal
PIK-DIS-SRC-009	Community discovery entry	Discover interest-based communities	Cross-pillar	P1	Proposed
PIK-DIS-CMP-001	Compatibility information	Display relevant shared interests and declared preferences	Advanced	P2	Conditional
PIK-DIS-CMP-002	Compatibility explanation	Explain the basis of a compatibility suggestion	Supporting	P2	Conditional
PIK-DIS-CTL-001	Discovery visibility	Control whether a profile appears in discovery	Supporting	P0	Proposed
PIK-DIS-CTL-002	Discovery preferences	Manage who or what appears	Supporting	P1	Proposed
PIK-DIS-CTL-003	Discovery pause	Temporarily stop discovery participation	Supporting	P1	Proposed
Ownership notes
- Profile identity and representation belong to Discover.
- Account authentication belongs to Shared Platform.
- Verification evidence and trust indicators are governed by Pik Trust.
- Recommendation ranking belongs to Pik Pulse.
- AI-assisted profile writing belongs to Pik AI.
- Community membership and participation belong to Social.
A profile level must indicate profile completeness or richness, not honesty, personality quality or trustworthiness.
4. Master inventory — Connect
Primary pillar 02
Purpose: Enable users to initiate, accept, manage, develop, pause and end voluntary connections.
ID	Feature	Description	Type	Priority	Status
PIK-CON-REQ-001	Connection request	Send a request to another user	Core	P0	Existing proposal
PIK-CON-REQ-002	Request acceptance	Accept a connection request	Core	P0	Existing proposal
PIK-CON-REQ-003	Request rejection	Decline a request	Core	P0	Proposed
PIK-CON-REQ-004	Request cancellation	Withdraw a pending request	Core	P1	Proposed
PIK-CON-REQ-005	Pending requests	View received and sent requests	Supporting	P1	Proposed
PIK-CON-REL-001	Connection status	Display the current mutual connection state	Core	P0	Proposed
PIK-CON-REL-002	Connection Portal	Organise mutually chosen connection progression	Advanced	P2	Existing proposal
PIK-CON-REL-003	Friendship progression	Support friendship-specific milestones	Advanced	P2	Existing proposal
PIK-CON-REL-004	Adult dating progression	Support mutually confirmed dating milestones	Advanced	P2	Existing proposal
PIK-CON-REL-005	Connection pause	Allow users to pause an interaction or connection	Supporting	P1	Proposed
PIK-CON-REL-006	Connection ending	End or disconnect a connection	Core	P0	Proposed
PIK-CON-REL-007	Mutual milestone confirmation	Require participant confirmation for shared milestones	Governance	P1	Proposed
PIK-CON-REL-008	Connection history	Show user-controlled connection milestones	Advanced	P2	Conditional
PIK-CON-REL-009	Connection preferences	Manage expectations and interaction preferences	Supporting	P1	Proposed
PIK-CON-INT-001	Connection intention management	Manage the purpose of an interaction	Core	P1	Proposed
PIK-CON-INT-002	Friendship connection	Establish friendship-oriented connections	Core	P0	Existing proposal
PIK-CON-INT-003	Adult dating connection	Establish consensual adult dating connections	Core	P0	Existing proposal
PIK-CON-INT-004	Casual social connection	Establish casual social connections	Core	P1	Existing proposal
PIK-CON-SHR-001	Shared memories	Save mutually shared memories	Advanced	P2	Existing proposal
PIK-CON-SHR-002	Shared bucket list	Maintain mutually chosen experiences to pursue	Advanced	P2	Existing proposal
PIK-CON-SHR-003	Shared calendar	Coordinate mutually chosen dates and events	Advanced	P2	Existing proposal
PIK-CON-SHR-004	Shared commitments	Record voluntarily agreed promises or commitments	Advanced	P2	Existing proposal
PIK-CON-SHR-005	Commitment reminders	Remind users about commitments they choose to track	Supporting	P2	Proposed
PIK-CON-FIN-001	Shared expense records	Record expenses participants choose to share	Restricted	P2	Conditional
PIK-CON-FIN-002	Expense contributions	Record voluntarily acknowledged contributions	Restricted	P2	Conditional
PIK-CON-FIN-003	Gift records	Record gifts or gift exchanges	Advanced	P2	Existing proposal
PIK-CON-FIN-004	Gift acknowledgement	Allow the recipient to acknowledge a gift	Supporting	P2	Proposed
PIK-CON-FIN-005	Shared expense settlement records	Record mutually acknowledged settlement	Restricted	P2	Conditional
PIK-CON-MEM-001	Connection memories	Organise selected shared memories	Advanced	P2	Existing proposal
Ownership notes
- Connection Portal is a Connect feature, not a separate pillar.
- Shared memories, bucket lists and calendars are connection-oriented capabilities.
- Chat remains responsible for message storage and communication.
- Explore remains responsible for discovering activities and places.
- Shared Platform provides calendar and notification infrastructure where required.
- Expense tracking is not a financial service; payments, debt collection and automated financial obligations are outside this inventory's approved scope.
Connection progression caution: The earlier proposed labels — Randoms, Strangers, Pik, Hi Hello, Friend, Close Friends, Crush, Best Friends, Date, Partner, Love, True Love, Prema, Ishq, Kadal, Partner for Life and Ready to Settle — are retained as historical naming proposals for the Connection Portal. They are not approved universal relationship states. They must not be treated as a mandatory linear progression or assigned automatically.
5. Master inventory — Chat
Primary pillar 03
Purpose: Provide private and group communication between users with clear access, consent and safety controls.
ID	Feature	Description	Type	Priority	Status
PIK-CHA-MSG-001	One-to-one messaging	Private text conversations	Core	P0	Existing proposal
PIK-CHA-MSG-002	Group messaging	Group conversations	Core	P1	Existing proposal
PIK-CHA-MSG-003	Message delivery status	Show delivery state	Supporting	P1	Existing proposal
PIK-CHA-MSG-004	Read receipts	Show read status where enabled	Supporting	P1	Existing proposal
PIK-CHA-MSG-005	Typing indicator	Show active typing state	Supporting	P2	Existing proposal
PIK-CHA-MSG-006	Message replies	Reply to a specific message	Core	P1	Existing proposal
PIK-CHA-MSG-007	Message reactions	React to messages	Core	P1	Existing proposal
PIK-CHA-MSG-008	Message editing	Edit sent messages	Supporting	P1	Existing proposal
PIK-CHA-MSG-009	Message deletion	Delete messages under defined rules	Supporting	P1	Existing proposal
PIK-CHA-MSG-010	Message forwarding	Forward permitted messages	Supporting	P2	Existing proposal
PIK-CHA-MSG-011	Message search	Search conversation history	Supporting	P1	Existing proposal
PIK-CHA-MSG-012	Message pinning	Pin important messages	Supporting	P2	Existing proposal
PIK-CHA-MSG-013	Conversation archive	Archive conversations	Supporting	P2	Existing proposal
PIK-CHA-MSG-014	Conversation mute	Mute notifications	Supporting	P1	Existing proposal
PIK-CHA-MSG-015	Draft messages	Save unfinished messages	Supporting	P2	Proposed
PIK-CHA-MSG-016	Offline message queue	Queue messages during connectivity loss	System-supported	P0	Proposed
PIK-CHA-MSG-017	Retry failed messages	Retry messages that fail to send	System-supported	P0	Proposed
PIK-CHA-MED-001	Image sharing	Send images	Core	P0	Existing proposal
PIK-CHA-MED-002	Video sharing	Send video	Core	P1	Existing proposal
PIK-CHA-MED-003	File sharing	Send supported files	Supporting	P2	Existing proposal
PIK-CHA-MED-004	Voice messages	Record and send voice notes	Core	P1	Existing proposal
PIK-CHA-CAL-001	Audio calls	One-to-one audio communication	Advanced	P2	Existing proposal
PIK-CHA-CAL-002	Video calls	One-to-one video communication	Advanced	P2	Existing proposal
PIK-CHA-CAL-003	Group calls	Multi-user audio/video calls	Advanced	P3	Proposed
PIK-CHA-UI-001	Chat themes	Personalise conversation appearance	Supporting	P2	Existing proposal
PIK-CHA-UI-002	Stickers and GIFs	Send expressive media	Supporting	P2	Existing proposal
PIK-CHA-UI-003	Emoji reactions	Use emoji in conversations	Supporting	P1	Existing proposal
PIK-CHA-UI-004	Multilingual typing	Support multilingual text entry	Accessibility	P1	Proposed
PIK-CHA-UI-005	Predictive text support	Work with device keyboard suggestions	System-supported	P2	Proposed
PIK-CHA-UI-006	Emoji prediction	Support device or keyboard emoji suggestions	System-supported	P3	Proposed
PIK-CHA-CTL-001	Presence controls	Manage online or active visibility	Privacy	P1	Existing proposal
PIK-CHA-CTL-002	Read receipt controls	Control read receipt visibility	Privacy	P1	Proposed
PIK-CHA-CTL-003	Typing indicator controls	Control typing visibility	Privacy	P2	Proposed
PIK-CHA-CTL-004	Chat notification settings	Manage conversation notifications	Privacy	P1	Existing proposal
PIK-CHA-CTL-005	Block and report entry points	Access safety controls from chat	Trust-dependent	P0	Existing proposal
PIK-CHA-LNG-001	Translation	Translate selected messages	Advanced	P2	Existing proposal
PIK-CHA-LNG-002	Transcription	Convert voice messages to text	Accessibility	P2	Existing proposal
PIK-CHA-AST-001	Conversation topic suggestions	Suggest topics using shared interests or appropriate public trends	AI-assisted	P2	Existing proposal
PIK-CHA-AST-002	Reply assistance	Optional assistance drafting replies	AI-assisted	P2	Proposed
PIK-CHA-AST-003	Conversation memory	User-controlled saved context	AI-assisted	P3	Proposed
PIK-CHA-PLAY-001	Chat games	Optional games within conversations	Entertainment	P3	Existing proposal
PIK-CHA-PLAY-002	Shared conversation canvas	Collaborative space within a conversation	Advanced	P3	Proposed
PIK-CHA-PLAY-003	Shared media memories	Save selected conversation media as memories	Advanced	P3	Proposed
Ownership notes
- Message delivery, offline queues and retries are Chat system functions.
- Translation and transcription may use AI services but remain Chat user capabilities.
- Conversation topic suggestions must not rely on covert private-message analysis.
- Message reactions and connection reactions are separate interaction contexts.
- Shared canvases and conversation memory are proposals, not core messaging requirements.
- The earlier named concepts Pik Conversation Canvas, Pik Voice World, Pik Chat Topics, Pik Reply Assistant and Pik Conversation Memory are retained as proposed names, not separate pillars.
6. Master inventory — Social
Primary pillar 04
Purpose: Enable public, semi-public and community-based social expression and participation.
ID	Feature	Description	Type	Priority	Status
PIK-SOC-FED-001	Social feed	Display relevant social content	Core	P1	Existing proposal
PIK-SOC-FED-002	Feed ranking	Order content according to governed relevance rules	Recommendation-dependent	P2	Conditional
PIK-SOC-FED-003	Feed refresh	Retrieve new content	Supporting	P1	Proposed
PIK-SOC-PST-001	Text posts	Publish text-based content	Core	P1	Existing proposal
PIK-SOC-PST-002	Image posts	Publish images	Core	P1	Existing proposal
PIK-SOC-PST-003	Video posts	Publish videos	Core	P1	Existing proposal
PIK-SOC-PST-004	Multi-media posts	Combine supported media types	Supporting	P2	Proposed
PIK-SOC-PST-005	Post editing	Edit permitted published content	Supporting	P1	Proposed
PIK-SOC-PST-006	Post deletion	Delete published content	Supporting	P1	Proposed
PIK-SOC-STO-001	Stories	Publish temporary social content	Core	P2	Existing proposal
PIK-SOC-STO-002	Story visibility	Control story audience	Privacy	P1	Proposed
PIK-SOC-STO-003	Story reactions	React to stories	Supporting	P2	Proposed
PIK-SOC-STO-004	Story replies	Reply to stories through permitted communication	Cross-pillar	P2	Proposed
PIK-SOC-VID-001	Short-form video	Publish and view short videos	Advanced	P2	Existing proposal
PIK-SOC-VID-002	Video discovery	Discover short-form video content	Recommendation-dependent	P2	Proposed
PIK-SOC-INT-001	Likes	Like posts	Core	P1	Existing proposal
PIK-SOC-INT-002	Comments	Comment on posts	Core	P1	Existing proposal
PIK-SOC-INT-003	Comment replies	Reply to comments	Supporting	P2	Proposed
PIK-SOC-INT-004	Reactions	Use expressive reactions	Supporting	P1	Existing proposal
PIK-SOC-INT-005	Shares	Share permitted content	Supporting	P1	Existing proposal
PIK-SOC-INT-006	Saves	Save content for later	Supporting	P1	Existing proposal
PIK-SOC-INT-007	Content reporting	Report inappropriate content	Trust-dependent	P0	Existing proposal
PIK-SOC-INT-008	Content hiding	Hide unwanted content	Privacy	P1	Proposed
PIK-SOC-PRF-001	Social profile view	View a user's social-facing profile	Core	P1	Proposed
PIK-SOC-PRF-002	Follow	Follow another user	Core	P1	Existing proposal
PIK-SOC-PRF-003	Unfollow	Stop following a user	Core	P1	Proposed
PIK-SOC-PRF-004	Followers list	View permitted followers	Supporting	P2	Proposed
PIK-SOC-PRF-005	Following list	View followed accounts	Supporting	P2	Proposed
PIK-SOC-PRF-006	Follower controls	Manage who can follow or interact	Privacy	P1	Proposed
PIK-SOC-COM-001	Interest communities	Create or join interest-based communities	Core	P1	Existing proposal
PIK-SOC-COM-002	Community discovery	Find relevant communities	Core	P1	Existing proposal
PIK-SOC-COM-003	Community membership	Join or leave a community	Core	P1	Proposed
PIK-SOC-COM-004	Community roles	Assign member and moderator roles	Governance	P2	Proposed
PIK-SOC-COM-005	Community discussions	Publish and respond to discussions	Core	P1	Proposed
PIK-SOC-COM-006	Community guidelines	Define participation rules	Governance	P1	Proposed
PIK-SOC-COM-007	Community moderation	Manage community violations	Trust-dependent	P1	Proposed
PIK-SOC-COM-008	Community reporting	Report members or content	Trust-dependent	P0	Proposed
PIK-SOC-CRE-001	Creator profiles	Support users who regularly publish content	Advanced	P3	Conditional
PIK-SOC-CRE-002	Creator content organisation	Organise published content	Supporting	P3	Conditional
PIK-SOC-MED-001	Media creation	Capture or select content	Supporting	P1	Proposed
PIK-SOC-MED-002	Media editing	Perform basic media adjustments	Supporting	P2	Proposed
PIK-SOC-MED-003	Media publishing	Publish approved content	Supporting	P1	Proposed
PIK-SOC-MOD-001	Content moderation	Detect and address policy violations	Trust-dependent	P0	Required governance capability
PIK-SOC-MOD-002	Audience restrictions	Control who can see content	Privacy	P0	Required governance capability
Ownership notes
- Social owns publishing, feeds, followers, communities and public participation.
- Chat owns private replies and direct conversations.
- Pik Pulse may rank content but must not own the content itself.
- Pik Trust owns moderation policy, enforcement standards and reporting operations.
- Shared Platform provides media storage, delivery and notification services.
Important distinction: Following someone does not establish a mutual connection. Seeing content does not grant permission to send a private message. Joining a community does not establish a friendship or romantic relationship.
7. Master inventory — Explore
Primary pillar 05
Purpose: Help users discover and plan experiences, activities and places that match their interests and chosen social context.
ID	Feature	Description	Type	Priority	Status
PIK-EXP-PLC-001	Place discovery	Discover places relevant to user interests	Core	P2	Existing proposal
PIK-EXP-PLC-002	Restaurant discovery	Find restaurants	Core	P2	Existing proposal
PIK-EXP-PLC-003	Movie discovery	Discover movies and entertainment	Core	P2	Existing proposal
PIK-EXP-PLC-004	Gift discovery	Discover potential gifts	Advanced	P3	Existing proposal
PIK-EXP-ACT-001	Activity discovery	Find activities to do individually or with others	Core	P1	Existing proposal
PIK-EXP-ACT-002	Date ideas	Discover possible adult dating activities	Advanced	P2	Existing proposal
PIK-EXP-ACT-003	Friendship activities	Discover activities suitable for friends	Advanced	P2	Proposed
PIK-EXP-ACT-004	Group activities	Discover activities for groups	Advanced	P2	Proposed
PIK-EXP-EVT-001	Event discovery	Discover events and public activities	Advanced	P2	Proposed
PIK-EXP-TRV-001	Travel inspiration	Discover travel ideas	Advanced	P3	Existing proposal
PIK-EXP-TRV-002	Shared trip planning	Organise a potential shared trip	Advanced	P3	Conditional
PIK-EXP-PLN-001	Activity planning	Organise a selected activity	Core	P1	Proposed
PIK-EXP-PLN-002	Participant invitations	Invite selected participants	Supporting	P1	Proposed
PIK-EXP-PLN-003	Participant confirmation	Record who voluntarily agrees to participate	Supporting	P1	Proposed
PIK-EXP-PLN-004	Time coordination	Coordinate selected dates and times	Supporting	P1	Proposed
PIK-EXP-PLN-005	Budget preferences	Set a proposed activity budget	Supporting	P2	Existing proposal
PIK-EXP-PLN-006	Shared plan details	Record place, time and activity details	Supporting	P1	Proposed
PIK-EXP-REC-001	Personalised suggestions	Suggest activities based on declared preferences	Recommendation-dependent	P2	Proposed
PIK-EXP-REC-002	Mutual preference suggestions	Suggest activities based on voluntarily shared preferences	Recommendation-dependent	P2	Proposed
PIK-EXP-REC-003	Availability-aware suggestions	Use reliable availability information where available	External dependency	P3	Conditional
PIK-EXP-REC-004	Distance-aware suggestions	Consider user-selected location or distance preferences	Privacy-sensitive	P2	Conditional
PIK-EXP-FES-001	Festival and cultural tracker	Display relevant festivals and cultural occasions	Supporting	P2	Existing proposal
PIK-EXP-FES-002	Festival preferences	Let users select whether they celebrate, observe or simply enjoy occasions	Supporting	P2	Proposed
PIK-EXP-FES-003	Festival reminders	Remind users about selected occasions	Supporting	P2	Proposed
PIK-EXP-FES-004	Festival activities	Suggest activities associated with selected occasions	Advanced	P3	Proposed
PIK-EXP-FES-005	Festival outfit inspiration	Provide optional outfit inspiration	Advanced	P3	Existing proposal
Ownership notes
- Explore owns discovery and planning of experiences.
- Connect owns the shared relationship context.
- Chat owns discussion and coordination messages.
- Social owns public event and community content.
- Pik Pulse provides relevance ranking.
- Pik AI may help organise a plan.
External bookings, ticketing, payments, travel reservations and hospitality operations are not automatically included. Any such integration requires separate product, legal, commercial and safety approval.

Festival preferences must be explicitly user-declared. The system must not infer religion, beliefs or cultural identity from a user's name, location or activity.
8. Master inventory — Grow
Primary pillar 06
Purpose: Provide individual tools for self-directed development, interests, skills and personal goals, whether or not a user forms a connection.
ID	Feature	Description	Type	Priority	Status
PIK-GRO-GOL-001	Personal goals	Create user-selected goals	Core	P2	Existing proposal
PIK-GRO-GOL-002	Goal progress	Record progress towards goals	Supporting	P2	Proposed
PIK-GRO-GOL-003	Goal reminders	Schedule optional reminders	Supporting	P2	Proposed
PIK-GRO-GOL-004	Goal milestones	Record selected achievements	Supporting	P2	Proposed
PIK-GRO-LEA-001	Learning interests	Record subjects a user wants to learn	Core	P2	Existing proposal
PIK-GRO-LEA-002	Learning discovery	Discover learning resources or activities	Advanced	P3	Conditional
PIK-GRO-LEA-003	Skill development	Organise self-directed skill goals	Advanced	P2	Proposed
PIK-GRO-PRO-001	Profession discovery	Explore professions and career interests	Advanced	P3	Existing proposal
PIK-GRO-PRO-002	Professional interest profiles	Record professional interests voluntarily	Supporting	P3	Proposed
PIK-GRO-SEL-001	Self-care information	Access general self-care information	Supporting	P2	Existing proposal
PIK-GRO-SEL-002	Grooming information	Access grooming and personal presentation information	Supporting	P2	Existing proposal
PIK-GRO-SEL-003	Hygiene information	Access general hygiene information	Supporting	P2	Existing proposal
PIK-GRO-SEL-004	Fitness goals	Record self-selected fitness goals	Advanced	P2	Existing proposal
PIK-GRO-SEL-005	Activity tracking	Record user-entered activity milestones	Advanced	P3	Conditional
PIK-GRO-INT-001	Interest development	Organise interests and related goals	Supporting	P2	Proposed
PIK-GRO-INT-002	Personal milestones	Record individual milestones	Supporting	P2	Proposed
Ownership notes
- Grow is an individual-development pillar, not a relationship scoring system.
- It should provide value independently.
- Fitness, hygiene and grooming content must not become medical diagnosis or treatment.
- Profession discovery must not imply employment placement or guaranteed career outcomes.
- Learning discovery must not imply formal education accreditation.
9. Supporting layer inventory — Pik AI
Supporting layer 07
Purpose: Provide optional, bounded AI assistance across the six primary pillars.
ID	Feature	Description	Primary beneficiary	Priority	Status
PIK-AI-AST-001	Pik AI assistant	Central AI assistance interface	Shared	P2	Proposed
PIK-AI-PRO-001	Profile writing assistance	Help users draft profile descriptions	Discover	P2	Proposed
PIK-AI-PRO-002	Profile improvement suggestions	Suggest clearer profile presentation	Discover	P2	Proposed
PIK-AI-QUE-001	Questionnaire assistance	Explain questions or help users express preferences	Discover	P2	Conditional
PIK-AI-CHA-001	Reply assistance	Help draft optional replies	Chat	P2	Proposed
PIK-AI-CHA-002	Topic assistance	Suggest conversation topics based on permitted context	Chat	P2	Proposed
PIK-AI-CHA-003	Translation assistance	Assist with language translation	Chat	P2	Proposed
PIK-AI-EXP-001	Activity planning assistance	Help organise an activity	Explore	P2	Proposed
PIK-AI-EXP-002	Travel idea assistance	Help organise travel inspiration	Explore	P3	Conditional
PIK-AI-GRO-001	Goal planning assistance	Help structure self-selected goals	Grow	P2	Proposed
PIK-AI-GRO-002	Learning assistance	Help organise learning interests	Grow	P3	Conditional
PIK-AI-ORG-001	Information organisation	Organise information users choose to provide	Shared	P2	Proposed
PIK-AI-MEM-001	User-controlled context memory	Retain context only with appropriate user control	Shared	P3	Restricted
PIK-AI-EXP-001	AI transparency	Identify when users are interacting with AI-generated assistance	Shared	P0	Required governance capability
PIK-AI-CTL-001	AI opt-in and controls	Enable, disable or manage optional AI features	Shared	P0	Required governance capability
PIK-AI-CTL-002	AI feedback	Allow users to flag inaccurate or harmful assistance	Shared	P1	Required governance capability
Pik AI boundaries

The following are not approved features:
- AI determining whether someone loves another person.
- AI diagnosing a person's attachment style or mental health.
- AI determining whether a person is lying or cheating.
- AI assigning a relationship status.
- AI autonomously contacting another user as the user.
- AI covertly analysing private conversations to infer feelings.
- AI predicting relationship success with deterministic certainty.
AI capabilities should be introduced only when a defined task has demonstrated value and appropriate safeguards.
10. Supporting layer inventory — Pik Pulse
Supporting layer 08
Purpose: Govern relevance, ranking and recommendations across the primary pillars.
ID	Feature	Description	Primary beneficiary	Priority	Status
PIK-PUL-REC-001	Discovery recommendations	Rank relevant people or profiles	Discover	P1	Proposed
PIK-PUL-REC-002	Interest recommendations	Suggest relevant interests	Discover / Social	P2	Proposed
PIK-PUL-REC-003	Community recommendations	Suggest relevant communities	Social	P2	Proposed
PIK-PUL-REC-004	Content recommendations	Suggest relevant social content	Social	P2	Proposed
PIK-PUL-REC-005	Activity recommendations	Suggest relevant experiences	Explore	P2	Proposed
PIK-PUL-REC-006	Shared-interest recommendations	Identify declared shared interests	Discover / Connect	P1	Proposed
PIK-PUL-REC-007	Contextual suggestions	Use appropriate user-selected context	Shared	P2	Conditional
PIK-PUL-RNK-001	Ranking logic	Order eligible recommendations	Shared	P1	Proposed
PIK-PUL-RNK-002	Recommendation diversity	Avoid unnecessarily repetitive recommendations	Shared	P2	Proposed
PIK-PUL-RNK-003	User preference weighting	Respect user-selected preferences	Shared	P1	Proposed
PIK-PUL-RNK-004	Safety eligibility filtering	Exclude blocked or otherwise ineligible results	Shared	P0	Required governance capability
PIK-PUL-CTL-001	Recommendation feedback	Allow users to indicate relevance or irrelevance	Shared	P1	Proposed
PIK-PUL-CTL-002	Recommendation controls	Let users manage recommendation preferences	Shared	P1	Proposed
PIK-PUL-CTL-003	Recommendation explanation	Explain significant recommendation factors	Shared	P2	Proposed
PIK-PUL-CTL-004	Personalisation controls	Manage optional personalisation	Shared	P1	Proposed
PIK-PUL-GOV-001	Ranking fairness review	Evaluate potential exposure disparities	Shared	P1	Required governance capability
PIK-PUL-GOV-002	Sponsored placement disclosure	Identify paid placement clearly	Shared	P1	Conditional
PIK-PUL-GOV-003	Recommendation auditing	Monitor ranking behaviour and regressions	Shared	P1	Required governance capability
Pik Pulse should not be a separate social network or an independent engagement-maximisation product. Its purpose is to make the existing pillars more relevant and useful.

Recommendation ranking must respect user intent, privacy settings, blocks, safety eligibility and explicit controls.
11. Supporting layer inventory — Pik Trust
Supporting layer 09
Purpose: Provide platform-wide privacy, security, verification, moderation, user protection and accountability capabilities.
ID	Feature	Description	Primary beneficiary	Priority	Status
PIK-TRU-IDN-001	Identity verification	Verify defined identity claims	Discover	P1	Conditional
PIK-TRU-IDN-002	Photo verification	Verify photo-related claims	Discover	P1	Conditional
PIK-TRU-IDN-003	Verification disclosure	Explain exactly what a badge represents	Shared	P0	Required governance capability
PIK-TRU-SAF-001	Block user	Prevent unwanted interaction	All pillars	P0	Existing proposal
PIK-TRU-SAF-002	Report user	Report a user for review	All pillars	P0	Existing proposal
PIK-TRU-SAF-003	Report content	Report harmful content	Social / Chat	P0	Existing proposal
PIK-TRU-SAF-004	Mute user	Reduce unwanted interaction or notifications	Chat / Social	P1	Existing proposal
PIK-TRU-SAF-005	Restrict interaction	Limit permitted interactions	All pillars	P1	Proposed
PIK-TRU-SAF-006	Safety guidance	Provide safety information	Shared	P1	Proposed
PIK-TRU-SAF-007	Date safety check-in	Optional user-initiated check-in	Connect / Explore	P2	Conditional
PIK-TRU-SAF-008	Emergency contact configuration	Let users configure an emergency contact for an approved safety workflow	Shared	P2	Conditional
PIK-TRU-PRI-001	Privacy settings	Central privacy controls	All pillars	P0	Existing proposal
PIK-TRU-PRI-002	Profile visibility controls	Manage profile exposure	Discover	P0	Proposed
PIK-TRU-PRI-003	Audience controls	Manage content audiences	Social	P0	Proposed
PIK-TRU-PRI-004	Permission management	Manage optional data permissions	Shared	P0	Required governance capability
PIK-TRU-PRI-005	Consent withdrawal	Withdraw optional consent	Shared	P0	Required governance capability
PIK-TRU-PRI-006	Data export	Export eligible personal information	Shared	P1	Required governance capability
PIK-TRU-PRI-007	Account deletion	Delete account and handle associated data	Shared	P0	Required governance capability
PIK-TRU-PRI-008	Data retention controls	Apply documented retention rules	Shared	P0	Required governance capability
PIK-TRU-SEC-001	Account security	Protect account access	Shared	P0	Required governance capability
PIK-TRU-SEC-002	Suspicious access handling	Detect and respond to suspicious access	Shared	P1	Proposed
PIK-TRU-SEC-003	Session management	View and manage active sessions	Shared	P1	Proposed
PIK-TRU-MOD-001	Content moderation	Review and address policy violations	Social	P0	Required governance capability
PIK-TRU-MOD-002	User moderation	Review reported user behaviour	Shared	P0	Required governance capability
PIK-TRU-MOD-003	Moderation appeals	Allow eligible enforcement decisions to be appealed	Shared	P1	Required governance capability
PIK-TRU-MOD-004	Moderation explanations	Explain restrictions and enforcement decisions	Shared	P1	Required governance capability
PIK-TRU-MOD-005	Repeat abuse handling	Identify and address repeat policy violations	Shared	P1	Required governance capability
PIK-TRU-GOV-001	Safety policy management	Maintain platform safety rules	Shared	P0	Required governance capability
PIK-TRU-GOV-002	Incident management	Manage serious platform incidents	Shared	P0	Required governance capability
PIK-TRU-GOV-003	Trust transparency	Explain safety and verification processes	Shared	P1	Proposed
PIK-TRU-GOV-004	Safety metrics	Monitor safety operations and outcomes	Shared	P1	Required governance capability
Important boundaries
- Verification does not prove honesty, character, intentions or safety.
- Blocking and reporting must be available without payment.
- Location sharing must be explicit, limited and revocable.
- Date check-ins and emergency-contact workflows are proposals requiring specialist safety and legal review.
- Pik Trust is a platform-wide capability, not a claim that all users can be guaranteed safe.
12. Supporting layer inventory — Shared Platform
Supporting layer 10
Purpose: Provide common infrastructure and user-facing services required by the six primary pillars and three other supporting layers.
ID	Feature	Description	Beneficiary	Priority	Status
PIK-SHP-IDN-001	Account registration	Create a Pik account	All	P0	Existing proposal
PIK-SHP-IDN-002	Authentication	Authenticate account access	All	P0	Existing proposal
PIK-SHP-IDN-003	Account recovery	Recover account access	All	P0	Proposed
PIK-SHP-IDN-004	Age eligibility	Establish eligibility for restricted experiences	All	P0	Required governance capability
PIK-SHP-IDN-005	Account settings	Manage account configuration	All	P0	Proposed
PIK-SHP-NTF-001	Push notifications	Deliver permitted notifications	All	P0	Proposed
PIK-SHP-NTF-002	In-app notifications	Display relevant updates	All	P1	Proposed
PIK-SHP-NTF-003	Notification preferences	Manage notification categories	All	P0	Proposed
PIK-SHP-NTF-004	Reminder scheduling	Schedule user-selected reminders	All	P1	Proposed
PIK-SHP-SEA-001	Global search infrastructure	Support cross-platform search	All	P1	Proposed
PIK-SHP-SEA-002	Search permissions	Restrict results according to visibility and access	All	P0	Required governance capability
PIK-SHP-MED-001	Media storage	Store permitted media	Chat / Social	P0	Proposed
PIK-SHP-MED-002	Media delivery	Deliver media efficiently	Chat / Social	P0	Proposed
PIK-SHP-MED-003	Media processing	Process supported media formats	Chat / Social	P1	Proposed
PIK-SHP-LOC-001	Language preferences	Select application language	All	P1	Proposed
PIK-SHP-LOC-002	Localisation	Adapt interface text and formats	All	P1	Proposed
PIK-SHP-LOC-003	Time-zone support	Handle local dates and times	All	P1	Proposed
PIK-SHP-ACC-001	Accessibility settings	Support accessible interactions	All	P0	Required governance capability
PIK-SHP-ACC-002	Screen-reader support	Support assistive technologies	All	P0	Required governance capability
PIK-SHP-ACC-003	Text scaling	Support readable text sizes	All	P0	Required governance capability
PIK-SHP-ACC-004	Reduced-motion support	Respect motion preferences	All	P1	Proposed
PIK-SHP-OPS-001	User feedback	Collect product feedback	All	P1	Proposed
PIK-SHP-OPS-002	Help and support	Provide support access	All	P1	Proposed
PIK-SHP-OPS-003	Service status communication	Communicate service issues	All	P2	Proposed
PIK-SHP-OPS-004	Account activity history	Display selected security/account events	All	P2	Conditional
PIK-SHP-OPS-005	Feature availability controls	Enable or disable approved capabilities by region or eligibility	All	P1	Proposed
Shared Platform should not become a miscellaneous feature bucket. Every shared service must have a defined consumer, owner, data boundary and service responsibility.
13. Consolidated cross-pillar feature ownership
Several features naturally involve multiple pillars. To prevent duplication, each should have one primary owner and clearly defined supporting responsibilities.
Capability	Primary owner	Supporting pillar(s)	Ownership rule
User profile	Discover	Shared Platform, Pik Trust, Pik AI	Discover owns profile experience
Identity and authentication	Shared Platform	Pik Trust	Shared Platform owns account access
Verification	Pik Trust	Discover	Trust owns verification rules; Discover displays results
People discovery	Discover	Pik Pulse	Discover owns the experience; Pulse ranks eligible results
Connection requests	Connect	Pik Trust	Connect owns request states; Trust enforces protections
Connection progression	Connect	Shared Platform	Connect owns mutual progression
Private messaging	Chat	Shared Platform, Pik Trust	Chat owns communication
Translation	Chat	Pik AI	Chat owns user capability; AI supplies assistance
Conversation suggestions	Chat	Pik AI, Pik Pulse	Chat owns interaction; AI/Pulse provide permitted suggestions
Social feed	Social	Pik Pulse	Social owns content and feed experience
Feed ranking	Pik Pulse	Social	Pulse owns ranking logic
Community discovery	Social	Discover, Pik Pulse	Social owns communities
Activity discovery	Explore	Pik Pulse	Explore owns experience discovery
Activity planning	Explore	Chat, Shared Platform	Explore owns plan; Chat communicates
Shared memories	Connect	Chat, Shared Platform	Connect owns mutual connection memories
Personal goals	Grow	Pik AI, Shared Platform	Grow owns goals
AI assistance	Pik AI	Relevant primary pillar	AI must not own the underlying social action
Recommendations	Pik Pulse	Relevant primary pillar	Pulse ranks, primary pillar owns experience
Blocking and reporting	Pik Trust	All pillars	One common safety capability
Notifications	Shared Platform	All pillars	Shared delivery, originating pillar owns event
Account deletion	Shared Platform	Pik Trust	Shared Platform executes; Trust governs data controls
13.1 Ownership rule
Every feature must have:
- One primary product owner.
- Zero or more supporting owners.
- A defined input contract.
- A defined output or user outcome.
- Explicit permissions.
- A clear source of truth.
The same capability must not be independently implemented in multiple pillars unless a documented reason exists.
14. Duplicate and overlap register
The following are not necessarily duplicate user experiences. They are overlapping names or functions that need a single definition.
Overlap ID	Overlapping concepts	Recommended consolidation
PIK-OV-001	Profile information / profile details / profile completeness	One profile system with separate completeness attributes
PIK-OV-002	Profile level / verification badge	Separate completeness from verification
PIK-OV-003	Friendship discovery / people discovery	Friendship as an intent-specific discovery mode
PIK-OV-004	Dating discovery / compatibility	Discovery owns the journey; compatibility is an optional explanation capability
PIK-OV-005	Connection Portal / relationship progression	One Connect capability with multiple optional pathways
PIK-OV-006	Relationship memories / chat memories	Separate mutual connection memories from saved conversation content
PIK-OV-007	Shared calendar / activity planning	Connect owns shared calendar context; Explore owns activity planning
PIK-OV-008	Shared expenses / gift tracking	Separate optional records within connection-related tools
PIK-OV-009	Message reactions / post reactions	Shared interaction design, separate context-specific actions
PIK-OV-010	Stories / short videos / reels	Distinguish temporary stories from persistent short-form video
PIK-OV-011	Follow / connect	Follow is one-way; connection requires mutual acceptance
PIK-OV-012	Community membership / connection	Community participation is not a one-to-one connection
PIK-OV-013	Chat translation / Pik AI translation	One translation capability surfaced through Chat and powered by an approved service
PIK-OV-014	Conversation topics / reply assistant	Separate topic discovery from reply drafting
PIK-OV-015	AI recommendations / Pulse recommendations	AI assists; Pulse governs platform ranking
PIK-OV-016	Discovery filters / recommendation preferences	Filters are explicit search constraints; Pulse preferences govern ranking
PIK-OV-017	Block / mute / restrict	Separate functions with distinct consequences
PIK-OV-018	Report content / report user	One reporting framework with different report subjects
PIK-OV-019	Notifications / reminders	Shared delivery infrastructure; originating pillar owns the reminder
PIK-OV-020	Festival tracker / event discovery	Festival tracker is a specialised Explore discovery context
PIK-OV-021	Personal goals / shared commitments	Grow owns individual goals; Connect owns mutual commitments
PIK-OV-022	Social profile / discovery profile	One underlying profile with context-specific views and visibility
PIK-OV-023	Verification / Trust Intelligence	Verification is one capability within Pik Trust
PIK-OV-024	Communication analytics / relationship insights	Descriptive communication controls must be separated from prohibited emotional interpretation
14.1 Consolidation decisions
The recommended result is not to delete these features. It is to:
- Merge duplicated implementations.
- Retain distinct user outcomes.
- Define primary ownership.
- Document shared services.
- Preserve the original feature names as aliases where useful.
For example, "message reaction" and "post reaction" may share a technical interaction component, but they remain separate product interactions with different visibility and permissions.
15. Ambiguous names and naming governance
Several historical names need formal definitions before they can be used as final product labels.
Name	Ambiguity	Recommended treatment
Pik Moments	Could mean stories, saved memories or short videos	Reserve as a proposed experience name; define its scope
Pik Play Together	Could mean games, activities or calls	Keep as a proposed Chat/Explore experience
Pik Conversation Canvas	Could mean collaborative notes or a shared planning board	Define as an optional Chat capability
Pik Voice World	Could mean voice messages, audio rooms or voice calls	Do not treat as a defined feature until scoped
Pik Chat Topics	Could mean user-selected topics or AI suggestions	Define as optional conversation-topic assistance
Pik Reply Assistant	Could mean rewriting, drafting or automated sending	Limit to user-reviewed draft assistance
Pik Conversation Memory	Could mean saved notes or AI context memory	Separate user-owned saved notes from AI memory
Pik Time Capsule	Could mean scheduled messages or shared future memories	Research and define before prioritisation
Pik Shared World	Could mean shared space, game or profile	Defer naming until a specific user outcome exists
Pik Daily Connection	Could mean a prompt, streak or daily task	Research; avoid engagement pressure
These names are retained as prior concepts, not confirmed requirements.
15.1 Naming rules
- One name should map to one defined capability.
- A feature name should describe a user outcome.
- Pillar names should not be reused as feature names.
- Marketing names should map to stable internal feature IDs.
- Names should not imply capabilities that do not exist.
- Names should not imply psychological or relationship guarantees.
16. Missing modules and inventory coverage gaps
A master inventory should identify not only the features already discussed but also the necessary modules that are currently under-specified.

These are proposed coverage requirements, not permission to expand Pik beyond its product mission.
Gap ID	Missing or under-defined module	Relevant pillar	Why it matters	Priority candidate
PIK-GAP-001	Profile visibility state model	Discover / Trust	Users need predictable profile exposure	P0
PIK-GAP-002	Connection request state model	Connect	Requests need consistent states and recovery	P0
PIK-GAP-003	Connection permission model	Connect / Trust	Connection must not imply unlimited access	P0
PIK-GAP-004	Discovery eligibility rules	Discover / Trust	Prevent blocked or ineligible users appearing	P0
PIK-GAP-005	Age eligibility and dating restrictions	Shared Platform / Trust	Adult dating must be restricted to adults	P0
PIK-GAP-006	Profile and content audience model	Discover / Social	Public and private information need separate controls	P0
PIK-GAP-007	Account recovery and compromised-account handling	Shared Platform / Trust	Users need reliable access recovery	P0
PIK-GAP-008	Message failure and delivery recovery	Chat	Communication must handle unreliable networks	P0
PIK-GAP-009	Community ownership and moderation model	Social / Trust	Communities need clear accountability	P1
PIK-GAP-010	User-generated media safety lifecycle	Social / Trust	Publishing and reporting need defined handling	P1
PIK-GAP-011	Data export and deletion across pillars	Shared Platform / Trust	Account exit must cover the ecosystem	P0
PIK-GAP-012	AI consent and permission boundaries	Pik AI / Trust	AI must use only permitted context	P0
PIK-GAP-013	Recommendation eligibility and exclusion rules	Pik Pulse / Trust	User controls and safety must override ranking	P0
PIK-GAP-014	Recommendation feedback and correction	Pik Pulse	Users need control over relevance	P1
PIK-GAP-015	Activity plan cancellation and changes	Explore	Shared plans need lifecycle handling	P1
PIK-GAP-016	Shared expense disagreement handling	Connect	A record must not become an assumed debt	P2
PIK-GAP-017	Commitment editing and cancellation	Connect	Users need control over voluntary promises	P2
PIK-GAP-018	Community exit and account removal	Social / Shared Platform	Membership and account lifecycle must be distinct	P1
PIK-GAP-019	User feedback and support escalation	Shared Platform	Product problems need an accountable route	P1
PIK-GAP-020	Moderation appeal and restoration workflow	Pik Trust	Enforcement must include review and correction	P1
PIK-GAP-021	Notification priority and quiet controls	Shared Platform	Prevent excessive or coercive notifications	P1
PIK-GAP-022	Accessibility across core journeys	Shared Platform	Accessibility must cover complete workflows	P0
PIK-GAP-023	Account inactivity and reactivation	Shared Platform	Users need predictable return and retention handling	P1
PIK-GAP-024	Feature availability by eligibility and region	Shared Platform / Trust	Different features may have different restrictions	P1
PIK-GAP-025	Feature-level auditability	Shared Platform / Trust	High-impact actions need accountability	P1
16.1 Missing modules that must not become standalone pillars
The following should remain within existing ownership:
- Account recovery → Shared Platform.
- Community moderation → Pik Trust supporting Social.
- Recommendation explanations → Pik Pulse.
- AI permissions → Pik Trust and Shared Platform supporting Pik AI.
- Shared expense records → Connect.
- Festival discovery → Explore.
- Conversation assistance → Chat, supported by Pik AI.
- Personal reminders → originating pillar, delivered by Shared Platform.
This prevents the feature catalogue from expanding into a new pillar every time a new capability is identified.
17. Features requiring restricted treatment or separate approval
Some existing proposals are useful but create additional legal, operational, ethical or financial complexity.
ID	Feature group	Restriction	Approval needed
PIK-RST-001	Compatibility features	No deterministic romantic predictions	Scientific and governance review
PIK-RST-002	Profile levels	Must not imply honesty or personal worth	Product and Trust review
PIK-RST-003	Communication analytics	Descriptive information only; no emotional inference	Privacy and scientific review
PIK-RST-004	Shared expense tracking	No automatic debt creation	Legal and product review
PIK-RST-005	Gifts	No implied financial obligation	Product and legal review
PIK-RST-006	Location-aware recommendations	Explicit permission and minimisation	Privacy and security review
PIK-RST-007	Date safety check-ins	Must be optional and reliable	Specialist safety review
PIK-RST-008	Emergency contacts	Must not claim to replace emergency services	Legal and safety review
PIK-RST-009	AI context memory	User control, purpose limitation and deletion	AI and privacy review
PIK-RST-010	Creator tools	Must not introduce uncontrolled monetisation or unsafe content	Product and Trust review
PIK-RST-011	External booking integrations	Separate provider and legal dependencies	Commercial and legal approval
PIK-RST-012	Advanced AI relationship assistance	Must not diagnose or infer another person's feelings	AI governance review
PIK-RST-013	International discovery	Requires regional controls and abuse prevention	Legal and Trust review
PIK-RST-014	Dating functionality	Adults only	Age assurance and legal review
17.1 Prohibited feature interpretations
The following must not be implemented as features:
- Lie detection.
- Cheating detection.
- Love scores.
- Loyalty scores.
- Automatic relationship-status assignment.
- Emotional-state detection from online status.
- Covert private-message analysis.
- Predicting sexual interest.
- Inferring exclusivity without mutual confirmation.
- Treating gifts as automatically recoverable debt.
- Selling private relationship data.
- Charging users for essential safety controls.
These restrictions preserve the product principles established in Stage 1.
18. Feature lifecycle and release classification
The inventory should be used to control when capabilities can enter the product.
18.1 Proposed release groupings
Release group	Scope	Illustrative capabilities
Foundation / MVP candidate	Minimum coherent core	Account, age eligibility, profile, intent, discovery, connection requests, messaging, blocking, reporting, privacy
Early expansion	Improve core journeys	Better filters, profile evolution, request management, group communication, communities
Ecosystem expansion	Extend participation	Feed, stories, activity planning, shared memories, community tools
Advanced capabilities	Add differentiated utility	Connection Portal, adaptive questionnaires, translation, transcription, optional AI assistance
Research-dependent	Requires further evidence	Advanced compatibility, communication analytics, creator tools, extensive AI memory
Separate approval	New operational or regulatory scope	Payments, booking, ticketing, external travel services
This is not a final MVP scope decision. Prompt 20 and the subsequent validation work should establish the release boundary.
18.2 Feature maturity states
A feature can progress through the following states:
#chatgpt-mermaid-_r_8o5_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8o5_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8o5_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8o5_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8o5_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8o5_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8o5_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8o5_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8o5_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8o5_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8o5_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8o5_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8o5_ p{margin:0;}#chatgpt-mermaid-_r_8o5_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8o5_ .label text,#chatgpt-mermaid-_r_8o5_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ .node rect,#chatgpt-mermaid-_r_8o5_ .node circle,#chatgpt-mermaid-_r_8o5_ .node ellipse,#chatgpt-mermaid-_r_8o5_ .node polygon,#chatgpt-mermaid-_r_8o5_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ .rough-node .label text,#chatgpt-mermaid-_r_8o5_ .node .label text,#chatgpt-mermaid-_r_8o5_ .image-shape .label,#chatgpt-mermaid-_r_8o5_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8o5_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ .rough-node .label,#chatgpt-mermaid-_r_8o5_ .node .label,#chatgpt-mermaid-_r_8o5_ .image-shape .label,#chatgpt-mermaid-_r_8o5_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8o5_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8o5_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8o5_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8o5_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8o5_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8o5_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8o5_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8o5_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8o5_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8o5_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8o5_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8o5_ .icon-shape,#chatgpt-mermaid-_r_8o5_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8o5_ .icon-shape p,#chatgpt-mermaid-_r_8o5_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8o5_ .icon-shape .label rect,#chatgpt-mermaid-_r_8o5_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8o5_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8o5_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8o5_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8o5_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8o5_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8o5_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8o5_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8o5_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8o5_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8o5_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8o5_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8o5_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ .node rect,#chatgpt-mermaid-_r_8o5_ .node circle,#chatgpt-mermaid-_r_8o5_ .node ellipse,#chatgpt-mermaid-_r_8o5_ .node polygon,#chatgpt-mermaid-_r_8o5_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8o5_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8o5_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8o5_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8o5_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8o5_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Captured ideaClassified featureOwnership assignedScope definedResearch and risk reviewApproved?Deferred or rejectedPrioritised backlogDetailed decompositionDesign and specificationDevelopment readinessImplementationValidationReleaseMonitoring and maintenanceStill valuable?Retirement reviewNoYesYesNo
18.3 Mandatory distinction
The following states must never be treated as equivalent:
- Captured idea.
- Proposed feature.
- Owner-approved requirement.
- Prioritised backlog item.
- Development-ready specification.
- Implemented capability.
- Released capability.
- Retired capability.
A feature appearing in this report does not mean it has been approved or built.
19. Master feature inventory governance
The inventory should become the single source of truth for Pik's feature scope.
19.1 Required record fields
Each master feature record should contain:
Field	Description
Feature ID	Permanent unique identifier
Feature name	Canonical name
Historical aliases	Previous names or brand concepts
Short description	User outcome and capability
Pillar	Primary owner
Supporting pillars	Other affected pillars
Functional category	Feature classification
Feature type	Core, supporting, governance, infrastructure
Priority candidate	P0–P3
Lifecycle status	Proposal, conditional, approved, deferred, etc.
Release candidate	Potential maturity stage
User segment	Relevant target user
User journey	Lifecycle position
Dependencies	Related feature IDs
Data classification	Types of data involved
Permission requirements	Required user controls
Risk classification	Governance risk
Acceptance criteria	Conditions for completion
Approval record	Decision and approver
Change history	Changes and reasons
19.2 Change-control rules
1. Never reuse a retired feature ID.
2. Do not delete an existing approved requirement without documented approval.
3. Preserve historical aliases.
4. Merge duplicates through a documented mapping.
5. Record when ownership changes.
6. Record when a feature is split into multiple capabilities.
7. Maintain backward traceability.
8. Distinguish new proposals from existing user requirements.
9. Do not promote an unapproved suggestion to approved status.
10. Link every feature to the relevant product principle and user journey.
19.3 Feature change record
Every material feature change should record:
- Feature ID.
- Previous definition.
- New definition.
- Reason for change.
- Affected pillars.
- Impact on existing dependencies.
- Privacy and safety impact.
- Approval status.
- Date of change.
20. Inventory quality audit
Before the inventory becomes the basis for Prompt 12, the following quality checks are required.
Audit	Result	Follow-up
Ten-pillar coverage	Covered	All ten pillars represented
Six primary pillars	Covered	Six primary user-facing pillars retained
Supporting layers	Covered	Four supporting layers represented
Feature ownership	Mapped	Cross-pillar ownership defined
Duplicate functionality	Review required	Consolidation register created
Ambiguous feature names	Review required	Naming register created
Missing modules	Identified	Coverage gaps recorded
Priority classification	Candidate only	Final priorities pending
Approval status	Pending	Owner decisions required
Implementation specification	Not started	Prompt 12 and later stages
Identifier correction: The AI inventory contains a duplicate proposed identifier for activity-planning assistance and AI transparency. The transparency record must use PIK-AI-GOV-001, not the duplicated PIK-AI-EXP-001. This correction must be carried into the canonical inventory.
20.1 Remaining inventory limitations
This is a consolidated master-level inventory based on the available Pik feature discussions and product architecture. It is not yet a verified exhaustive microfeature catalogue.

The following still require owner review:
- Whether every historical feature proposal remains wanted.
- Which proposed branded concepts should become actual features.
- Whether optional advanced features justify their complexity.
- Which features belong in the initial release.
- Which features should be deferred or rejected.
- Final acceptance criteria and technical dependencies.
No existing proposal has been silently removed.
21. Prompt 11 final assessment
Prompt 11 complete
Report: Master Feature Inventory and Classification

Deliverables
- Ten-pillar feature inventory.
- Six primary pillar catalogues.
- Four supporting-layer catalogues.
- Unique feature-ID convention.
- Priority and lifecycle classification.
- Cross-pillar ownership matrix.
- Duplicate and overlap register.
- Ambiguous naming register.
- Missing-module register.
- Restricted and prohibited feature interpretations.
- Release maturity classification.
- Feature governance and change-control rules.
- Inventory quality audit.
Inventory status: CONSOLIDATED — OWNER REVIEW REQUIRED

Feature approval: PENDING

Priority approval: PENDING

MVP scope: NOT FINALISED

Technical decomposition: NOT STARTED

Application development: NOT AUTHORISED
Key conclusion
Pik's feature catalogue should remain organised around six primary product pillars, with AI, recommendations, trust and shared infrastructure supporting them.

The objective is not to maximise the number of features. It is to make every feature traceable to a genuine user need, an accountable pillar, a defined permission model and a measurable outcome.

The master inventory now provides the foundation for breaking each feature into smaller, independently understandable units.
Next — Prompt 12: Main Feature to Microfeature Decomposition
The next report will establish the formal decomposition methodology:
- Product → pillar → main feature → module → submodule → component → subfeature → microfeature → interaction → system function.
- Rules for distinguishing features, capabilities, components, workflows and shared services.
- Unique hierarchical identifiers and parent-child relationships.
- Functional and non-functional requirements.
- Inputs, outputs, dependencies and permissions.
- User-facing versus backend responsibilities.
- Acceptance criteria and traceability.
- Examples using actual Pik features.
This will turn the master inventory into a structured product specification hierarchy, without writing application code.
Stage 2 — Complete Feature Decomposition
