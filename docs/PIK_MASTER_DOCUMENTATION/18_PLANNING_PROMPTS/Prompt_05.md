Stage 1 — Prompt 05: The ten-pillar master product architecture
The original Prompt 05 is:
Define the complete responsibilities and boundaries of Discover, Connect, Chat, Social, Explore, Grow, Pik AI, Pik Pulse, Pik Trust and Shared Platform. Identify each pillar's major modules, submodules, ownership, outputs, inputs and shared responsibilities. Establish the hierarchy and rules for assigning features to pillars. Produce the master product architecture and pillar relationship map.

Architecture principle to test: Pik's ten pillars should not be treated as ten independent applications or ten equal technical services. They are product responsibility domains. Some own user-facing capabilities; others provide cross-cutting intelligence, safety and shared infrastructure. The architecture must make those distinctions explicit so that features have one accountable owner without preventing controlled collaboration between pillars.

This report will establish the product-level architecture and responsibility model. It will not select the final backend topology, database, APIs or deployment design; those belong to the later system-architecture stage. 
1. Executive architecture recommendation
Pik should use a three-layer product architecture with ten accountable pillars.
Layer 1 · User-facing product domains
The six experience pillars
Discover

Find people and social opportunities
Connect

Establish and manage connections
Chat

Communicate and interact
Social

Publish and participate socially
Explore

Plan and experience activities
Grow

Pursue individual and shared growth
Layer 2 · Intelligence and governance
The three cross-pillar intelligence pillars
Pik AI

AI assistance and intelligence
Pik Pulse

Recommendations and ranking
Pik Trust

Safety, integrity and protection
Layer 3 · Shared foundation
Shared Platform

Identity · Authentication · Permissions · Privacy · Notifications · Media · Search infrastructure · Analytics · Localisation · Support · Operations
This is a proposed product architecture, not a statement that the ten pillars must become ten backend services.
Why this structure?
Pik's Product Bible already describes a journey from discovering people to connecting, communicating, playing, exploring, experiencing, remembering and growing. It also describes Pik AI, Pik Pulse and Pik Trust as cross-product capabilities, rather than ordinary user destinations. Pik_Prema_Ishq_Kadal_Product_Bible.docx


The three-layer structure makes that distinction explicit:
- Experience pillars own the user problems, features and workflows.
- Intelligence and governance pillars provide capabilities that multiple experience pillars consume.
- Shared Platform provides common infrastructure and universal services.
This separation is consistent with Domain-Driven Design: large products benefit from clearly bounded domains, explicit relationships and consistent language within each domain, rather than one oversized model for everything. martinfowler.com+1

2. The ten-pillar master responsibility matrix
Pillar	Primary responsibility	Owns	Must not own
Discover	Finding people and opportunities	Discovery experience and search intent	Mutual connection lifecycle
Connect	Forming and managing connections	Connection state and progression	Message delivery
Chat	Direct and group communication	Conversations and messaging workflows	Trust policy decisions
Social	Social expression and participation	Content and social interactions	Global recommendation ranking
Explore	Shared experiences and activity planning	Places, activities and plans	External booking operations by default
Grow	Individual and shared development	User-selected goals and routines	Medical treatment or diagnosis
Pik AI	AI-powered assistance	AI orchestration and assistant behaviour	Final authority over user decisions
Pik Pulse	Recommendations and ranking	Candidate ranking and personalisation	Safety eligibility decisions
Pik Trust	Safety, integrity and abuse prevention	Trust policies, moderation and safety workflows	Unsupported judgments about character
Shared Platform	Common capabilities and infrastructure	Reusable platform services	Ownership of individual product experiences
Each pillar should have one accountable product owner. Other pillars may contribute functionality, but contribution must not create ambiguous ownership.
3. Detailed pillar architecture
3.1 Discover — people and opportunity discovery
Purpose: Help users find people, communities and social opportunities that align with their chosen intentions, interests and practical preferences.

Major modules
Module	Submodules and capabilities
People Discovery	Friendship discovery, adult dating discovery, casual social discovery, international discovery
Search	People search, interest search, language search, community search
Discovery Filters	Intent, age eligibility, interests, distance bands, language, availability
Profile Discovery	Profile previews, shared interests, declared preferences, profile visibility
Discovery Preferences	Discovery intent, visibility, pause discovery, exclusions
Discovery Feedback	Skip, hide, not interested, save, report
Discovery Entry Points	Recommended profiles, interest-led discovery, local discovery, community discovery
Inputs
- User-selected connection intentions.
- User-controlled profile information.
- Interests and preferences.
- Age eligibility and visibility rules.
- Block and exclusion information.
- Pik Pulse recommendations.
Outputs
- Eligible discovery candidates.
- Search results.
- Profile views.
- User feedback and explicit interest actions.
- Discovery context passed to Connect.
Ownership boundary

Discover owns finding and evaluating opportunities. It does not own the creation of a mutual connection.

For example, when a user finds someone and expresses interest, Discover records the discovery action and passes the relevant intent to Connect. Connect determines whether a valid mutual connection has been formed.

Important design requirements
- Friendship must be a first-class discovery intention.
- Dating access must be restricted to eligible adults.
- Search and discovery must respect blocks and visibility settings.
- Users must be able to pause discovery.
- Profile completeness must not be interpreted as honesty or trustworthiness.
- Recommendation placement must not override eligibility rules.
3.2 Connect — connection formation and development
Purpose: Turn mutually accepted social interest into a manageable connection that users can develop, change or end.

Major modules
Module	Submodules and capabilities
Connection Requests	Send, receive, accept, decline, withdraw
Mutual Connection Engine	Mutual acceptance, connection creation, status management
Connection Management	Active, pending, paused, archived, ended
Connection Portal	Friendship path, romantic path, custom milestones
Relationship Progression	User-declared stages, optional milestone records
Shared Context	Mutual interests, shared activities, agreed preferences
Connection Preferences	Visibility, relationship labels, sharing permissions
Connection History	User-selected milestones and connection events
Inputs
- Discovery actions from Discover.
- Mutual consent and acceptance.
- User-selected intentions.
- Trust eligibility and restrictions.
- Relevant profile and preference information.
Outputs
- Connection state.
- Connection permissions.
- Shared connection context.
- Connection Portal updates.
- Authorised relationship context for Chat, Explore, Social and Grow.
Ownership boundary

Connect owns the relationship between users as represented inside Pik. It does not own the actual messages exchanged, social posts published or plans created.

The Connection Portal must not force a fixed romantic progression. Friendship and romantic exploration are separate possible paths. Any status represented as mutual requires confirmation from both people. Pik_Prema_Ishq_Kadal_Product_Bible.docx


Recommended connection state model
NO_CONNECTION
      |
REQUEST_PENDING
      |
   ACCEPTED
      |
   ACTIVE
    / |  \
PAUSED | ARCHIVED
       |
      ENDED

BLOCKED and REPORTED are independent safety states.
This is a proposed logical model. The final state machine requires detailed transition and edge-case specifications in Stage 2.
3.3 Chat — communication and interaction
Purpose: Provide reliable, expressive and user-controlled communication between individuals and groups.

Major modules
Module	Submodules and capabilities
One-to-One Messaging	Text, replies, editing, deletion, forwarding, reactions
Group Messaging	Group creation, membership, roles, invitations
Message Delivery	Queuing, delivery status, retries, synchronisation
Media Communication	Images, videos, files, links
Voice and Video	Voice notes, audio calls, video calls
Conversation Controls	Pin, archive, mute, search, notification preferences
Presence	Typing indicators, online status, read receipts
Expressive Communication	Stickers, GIFs, themes, reactions
Language Assistance	Translation and optional transcription
Chat Games	Conversation games, prompts and shared activities
Conversation Suggestions	Interest-based conversation starters
Inputs
- Connection and group membership state.
- User permissions.
- Message content and attachments.
- User-selected communication settings.
- Trust restrictions and moderation outcomes.
- Explicitly permitted context for optional AI features.
Outputs
- Messages and conversation history.
- Delivery and read states.
- User-selected reactions.
- Conversation events.
- Explicitly consented context for other features.
Ownership boundary

Chat owns communication. Pik Trust owns safety policies and enforcement decisions that affect communication. Shared Platform supplies notifications, media infrastructure, authentication and other common services.

Critical distinction

Chat suggestions may use shared interests, mutually visible profile information, selected prompts and permitted public trends. Private message content must not be silently analysed to generate recommendations.

Communication analytics, if enabled, must remain descriptive. Message counts and reply-time distributions cannot be treated as proof of love, attraction, loyalty or intent. Pik_Prema_Ishq_Kadal_Product_Bible.docx

3.4 Social — publishing and social participation
Purpose: Let users express themselves, share content and participate in social circles and communities.

Major modules
Module	Submodules and capabilities
Content Publishing	Text, images, videos, carousels
Stories	Temporary content, audience settings, replies
Short Video	Reels, captions, audio and video publishing
Social Interactions	Likes, comments, replies, reactions, shares, saves
Social Graph	Followers, following, mutual connections
Groups and Communities	Group content, community participation, events
Content Management	Drafts, archive, edit, delete, pinned content
Audience Controls	Public, followers, connections, custom audiences
Creator Capabilities	Creator profiles, content tools and publishing controls
Inputs
- User-created content.
- Audience and visibility preferences.
- Social graph relationships.
- Community membership.
- Trust and moderation policies.
- Pik Pulse ranking outputs.
Outputs
- Published content.
- Social interaction events.
- Content visibility information.
- User feedback.
- Content candidates for eligible recommendation surfaces.
Ownership boundary

Social owns content creation, publishing, social interactions and content lifecycle management.

It does not own the central recommendation algorithm. Pik Pulse ranks eligible content for surfaces, while Pik Trust determines policy eligibility and handles moderation.

Important distinction

A user's private connection relationship and public follow relationship are different social graph concepts. They should not be merged into a single relationship type.
3.5 Explore — shared activities and experiences
Purpose: Help users discover, propose, coordinate and remember real-world or online experiences.

Major modules
Module	Submodules and capabilities
Place Discovery	Restaurants, cafés, venues, local places
Food Discovery	Cuisine, dining options, food preferences
Activity Discovery	Games, workshops, sports, entertainment
Date and Friendship Ideas	Shared activities based on connection intent
Events	Local events, festivals and public experiences
Travel and Outdoor Ideas	Trips, treks, weekend plans and itineraries
Shared Planning	Propose, accept, decline, revise and confirm
Budget Planning	Estimated cost and user-selected budgets
Shared Calendar	Plans, dates, milestones and reminders
Experience Memories	Optional photos, memories and activity records
Gifts and Celebrations	Gift inspiration and celebration ideas
Inputs
- User-selected interests.
- Connection and group context.
- Budget preferences.
- Time and availability.
- Location preferences and explicit location permissions.
- Reliable external information about venues, events and availability.
- Pik Pulse recommendations.
Outputs
- Suggested places and activities.
- Proposed shared plans.
- Mutually confirmed plans.
- Calendar entries.
- Experience records and optional memories.
Ownership boundary

Explore owns the product experience for planning activities. It does not automatically become a travel agency, payment processor, ticketing marketplace or restaurant booking operator.

Where external booking is required, the product should clearly distinguish a recommendation from a confirmed booking.

Critical rules
- Do not imply that an unverified event or venue is confirmed.
- Do not display live availability without a reliable source.
- Do not share precise location without permission.
- A proposed activity must not become a confirmed shared plan until the relevant participants accept it.
3.6 Grow — individual and shared development
Purpose: Support users in pursuing personal interests, self-selected goals, routines and positive experiences.

Major modules
Module	Submodules and capabilities
Self-Development	Learning, skills, books, hobbies
Self-Care	Grooming, hygiene, personal routines
Fitness and Activity	User-selected movement and fitness goals
Creative Growth	Art, music, writing and exploration
Personal Goals	User-created goals and milestones
Shared Goals	Mutually accepted shared goals
Promises and Commitments	Personal and shared commitments
Reminders	Custom schedules, reminders, pauses
Challenges	Individual and group challenges
Progress Records	User-entered progress and completion history
Inputs
- User-selected goals.
- User-defined routines.
- Explicitly accepted shared commitments.
- Interests and learning preferences.
- User-controlled reminders.
Outputs
- Goal records.
- Reminder schedules.
- Progress history.
- Shared milestone updates.
- Optional activity suggestions.
Ownership boundary

Grow owns personal and shared development workflows. It must not become a healthcare provider, therapist, medical diagnostic tool or source of clinical treatment advice.

A missed reminder must not be treated as evidence of disrespect, lack of commitment or poor relationship quality. Shared obligations require explicit acceptance. Pik_Prema_Ishq_Kadal_Product_Bible.docx

3.7 Pik AI — AI assistance and intelligence
Purpose: Provide AI-powered assistance across Pik without taking away user agency or making unsupported claims about people.

Major modules
Module	Submodules and capabilities
Pik Assistant	General product assistance and contextual help
Profile Intelligence	Profile completion assistance and information organisation
Adaptive Question Intelligence	Question selection, sequencing and repetition prevention
Conversation Assistance	Optional conversation starters and writing assistance
Discovery Assistance	Natural-language discovery assistance
Explore Assistance	Activity and plan suggestions
Grow Assistance	Goal and routine assistance
Context Management	Consent-aware retrieval of permitted context
AI Governance	Model selection, evaluation, limitations and oversight
AI Transparency	AI disclosure, explanations, corrections and user controls
Inputs
- User prompts.
- User-authorised profile information.
- Explicitly permitted contextual data.
- Approved knowledge sources.
- Product context and eligibility rules.
- Pik Trust policies and Shared Platform permissions.
Outputs
- Suggestions.
- Explanations.
- Summaries.
- Drafts and conversational assistance.
- Structured outputs for authorised product workflows.
- Uncertainty and limitation disclosures.
Ownership boundary

Pik AI owns AI interaction and model orchestration. It does not own the final business rules of Discover, Connect, Chat, Social, Explore or Grow.

For example:
- AI may suggest a connection-related activity.
- Explore owns the activity-planning workflow.
- Pik Pulse decides ranking.
- Pik Trust determines safety eligibility.
- The user makes the final choice.
Functions that should not be delegated to AI
- Determining whether two people are in love.
- Declaring a person honest or dishonest.
- Deciding that a relationship is exclusive.
- Diagnosing psychological or medical conditions.
- Making irreversible relationship decisions.
- Overriding consent or privacy settings.
NIST's AI Risk Management Framework identifies validity, safety, security, accountability, transparency, explainability, privacy and fairness as important characteristics of trustworthy AI. These should become design and evaluation requirements for Pik AI, not marketing claims. NIST+1

3.8 Pik Pulse — recommendation and ranking
Purpose: Coordinate recommendations across Pik's different product surfaces.

Pik Pulse is not another content destination. It is a shared recommendation capability.

Major modules
Module	Submodules and capabilities
Candidate Generation	People, content, places, activities and topics
Eligibility Integration	Intent, age, visibility, consent and safety checks
Preference Processing	Explicit interests, user preferences and context
Ranking Engine	Surface-specific relevance ranking
Diversity Engine	Novelty, exposure diversity and repetition control
Personalisation	User-controlled recommendations
Trend Intelligence	Local and global trends
Feedback Processing	Hide, skip, save, follow, not interested
Explanation Engine	Reasons for recommendations
Evaluation	Relevance, fairness, safety and user outcomes
Recommendation surfaces
- Discover people.
- Connect suggestions.
- Social feed.
- Stories and short videos.
- Local and global trends.
- Chat topic suggestions.
- Explore places and activities.
- Grow recommendations.
Inputs
- Approved user preferences.
- Eligible candidate sets from experience pillars.
- Explicit user feedback.
- Freshness and relevance information.
- Practical constraints where authorised.
- Safety eligibility decisions from Pik Trust.
Outputs
- Ranked candidate lists.
- Recommendation explanations.
- Diversity and frequency controls.
- Recommendation feedback records.
- Quality and fairness evaluation data.
Ownership boundary

Pik Pulse owns recommendation and ranking logic. It does not own the original content, user profiles, connection state, moderation decisions or activity records.

Recommended recommendation lifecycle
Candidate source
      |
      v
Eligibility checks
      |
      v
Candidate generation
      |
      v
Preference and feature processing
      |
      v
Surface-specific ranking
      |
      v
Diversity and frequency controls
      |
      v
Policy and safety enforcement
      |
      v
Explanation and user controls
      |
      v
Recommendation displayed
      |
      v
Feedback and evaluation
This builds on the Product Bible's existing eight-part Pik Pulse architecture. Pik_Prema_Ishq_Kadal_Product_Bible.docx


Important research finding: eSafety's May 2026 recommender-system position statement warns that engagement-based ranking may fail to distinguish positive from negative engagement and that repeated exposure to harmful content can create cumulative harms. It recommends greater user control and transparency. eSafety Commissioner+1


Therefore, Pik Pulse must not optimise only for:
- Watch time.
- Session length.
- Number of messages.
- Number of profile views.
- Number of swipes.
- Raw interaction frequency.
It should evaluate relevance, user satisfaction, diversity, safety, meaningful outcomes and negative feedback.
3.9 Pik Trust — safety, integrity and protection
Purpose: Protect users, enforce platform policies and reduce risks created by social interaction, communication, content and shared experiences.

Major modules
Module	Submodules and capabilities
Identity and Verification	Account, contact and supported verification checks
Age Safety	Dating eligibility and age-related controls
Abuse Prevention	Spam, harassment, impersonation, scams
Content Moderation	Text, image, video and community moderation
Communication Safety	Message requests, block, restrict and report
Community Safety	Group moderation and member enforcement
Trust Intelligence	Carefully bounded, evidence-based safety signals
Consent Management	Consent rules and revocation workflows
Safety Operations	Case management, escalation and appeals
Transparency	Enforcement explanations and user notices
Risk Evaluation	Abuse patterns, safety metrics and policy review
Inputs
- User reports.
- Verified account events.
- Moderation signals.
- User-defined boundaries.
- Platform policy rules.
- Approved abuse indicators.
- Relevant and lawful safety information.
Outputs
- Eligibility decisions.
- Content and account enforcement decisions.
- Restrictions and safety warnings.
- Report and appeal outcomes.
- Safety events.
- Policy and risk metrics.
Ownership boundary

Pik Trust owns safety policies, trust workflows and enforcement decisions. It must not be reduced to a report button or treated as a small moderation feature inside Social.

Trust and safety must operate across every relevant pillar.

The eSafety Commissioner's Safety by Design guidance identifies provider responsibility, user empowerment and autonomy, and transparency and accountability as central principles. It also states that safety responsibilities should not fall entirely on users. eSafety Commissioner+1


Non-negotiable restrictions
- No lie detection.
- No unsupported character labels.
- No covert surveillance.
- No inference of attraction or loyalty from passive activity.
- No automatic relationship-risk judgment based only on message frequency.
- No assumption that a lack of reports means a person is safe.
- High-impact enforcement must have appropriate review and appeal mechanisms.
3.10 Shared Platform — common capabilities
Purpose: Supply the reusable infrastructure and shared services needed by all other pillars.

Major modules
Module	Submodules and capabilities
Identity	Account, authentication, sessions, recovery
Access Management	Authorisation, roles, permissions
User Data	Profile storage, preferences, data access
Consent and Privacy	Consent records, visibility, privacy controls
Notifications	Push, in-app, email and notification preferences
Media Infrastructure	Uploads, storage, processing and delivery
Search Infrastructure	Indexing, retrieval and search services
Localisation	Languages, regional formats and time zones
Accessibility	Reusable accessibility foundations
Payments Foundation	Payment integration infrastructure, where approved
Analytics Infrastructure	Event collection, aggregation and reporting
Administration	Internal tools, staff access and operations
Support	Help, support cases and feedback
Platform Reliability	Monitoring, logging, backups and recovery
Shared UI Components	Reusable design components and interaction patterns
Inputs
- Requests from experience pillars.
- Platform configuration.
- User permissions and account state.
- Approved service events.
- Operational requirements.
Outputs
- Authentication and authorisation services.
- Reusable APIs and shared services.
- Notifications.
- Media delivery.
- Common platform events.
- Operational and analytics infrastructure.
Ownership boundary

Shared Platform owns common capabilities, not the product workflows built on top of them.

For example:
- Shared Platform delivers push notifications.
- Chat decides when a message notification should be generated.
- Pik Trust may suppress or restrict a notification under a safety policy.
- The user controls notification preferences.
This is an important architectural distinction: the shared service should not absorb the business responsibility of every pillar that uses it.
4. Feature ownership and assignment rules
A common failure in multi-pillar products is allowing the same feature to be independently owned by several domains. That produces duplicated logic, conflicting permissions and unclear accountability.

Pik needs a strict ownership model.
4.1 Recommended hierarchy
PIK PRODUCT
   |
   +-- PILLAR
         |
         +-- DOMAIN
               |
               +-- MODULE
                     |
                     +-- CAPABILITY
                           |
                           +-- FEATURE
                                 |
                                 +-- SUBFEATURE
                                       |
                                       +-- MICROFEATURE
                                             |
                                             +-- COMPONENT / SYSTEM FUNCTION
Definitions:
Level	Meaning	Example
Product	Entire Pik ecosystem	Pik
Pillar	Accountable product domain	Chat
Domain	A cohesive area of responsibility	One-to-one messaging
Module	A functional grouping	Message delivery
Capability	A meaningful ability	Retry failed message
Feature	User-recognisable functionality	Send a message
Subfeature	A narrower behaviour	Send image attachment
Microfeature	A precise interaction	Preview attachment before sending
Component/system function	Reusable implementation unit	Attachment preview component
4.2 Feature ownership rules
1. Every feature must have exactly one primary pillar owner.
2. A feature can have multiple contributing pillars.
3. Each pillar must own its own business rules.
4. Shared Platform owns reusable infrastructure and shared services.
5. Pik AI owns AI orchestration, not the underlying product decision.
6. Pik Pulse owns ranking, not the content or candidate source.
7. Pik Trust owns safety policy and enforcement, not every UI surface where safety appears.
8. A user-facing feature can appear in multiple places without duplicating its underlying ownership.
9. Every feature must identify its inputs, outputs and dependencies.
10. Any ownership change must be documented and approved.
4.3 Primary owner versus contributing pillar
Example: a user reports an abusive message.
Responsibility	Owner
Display report action	Chat
Collect report details	Pik Trust workflow
Evaluate the report	Pik Trust
Apply policy enforcement	Pik Trust
Store case data	Shared Platform infrastructure
Notify the reporter of an outcome	Shared Platform notification service, triggered by Pik Trust
Display report status	Chat or Trust UI, depending on the workflow
The UI location does not determine ownership. The business responsibility does.
5. Cross-pillar relationship map
The following map represents product-level relationships, not backend network connections.
#chatgpt-mermaid-_r_5st_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_5st_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_5st_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_5st_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_5st_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_5st_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_5st_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_5st_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_5st_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_5st_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_5st_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_5st_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_5st_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_5st_ p{margin:0;}#chatgpt-mermaid-_r_5st_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_5st_ .label text,#chatgpt-mermaid-_r_5st_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ .node rect,#chatgpt-mermaid-_r_5st_ .node circle,#chatgpt-mermaid-_r_5st_ .node ellipse,#chatgpt-mermaid-_r_5st_ .node polygon,#chatgpt-mermaid-_r_5st_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_5st_ .rough-node .label text,#chatgpt-mermaid-_r_5st_ .node .label text,#chatgpt-mermaid-_r_5st_ .image-shape .label,#chatgpt-mermaid-_r_5st_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_5st_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_5st_ .rough-node .label,#chatgpt-mermaid-_r_5st_ .node .label,#chatgpt-mermaid-_r_5st_ .image-shape .label,#chatgpt-mermaid-_r_5st_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_5st_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_5st_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_5st_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_5st_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_5st_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_5st_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_5st_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_5st_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_5st_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_5st_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_5st_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_5st_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_5st_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_5st_ .icon-shape,#chatgpt-mermaid-_r_5st_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_5st_ .icon-shape p,#chatgpt-mermaid-_r_5st_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_5st_ .icon-shape .label rect,#chatgpt-mermaid-_r_5st_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_5st_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_5st_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_5st_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_5st_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_5st_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_5st_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_5st_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_5st_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_5st_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_5st_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_5st_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_5st_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_5st_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_5st_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_5st_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_5st_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_5st_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_5st_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_5st_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_5st_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_5st_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_5st_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_5st_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_5st_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_5st_ .node rect,#chatgpt-mermaid-_r_5st_ .node circle,#chatgpt-mermaid-_r_5st_ .node ellipse,#chatgpt-mermaid-_r_5st_ .node polygon,#chatgpt-mermaid-_r_5st_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_5st_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_5st_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_5st_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_5st_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_5st_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Cross-pillar intelligence and governanceUser-facing experience pillarsPik AIPik PulsePik TrustDiscoverConnectChatSocialExploreGrowShared PlatformDiscovery candidates and intentConnection state and permissionsConnection contextShared contextUser-authorised interactioncontextEligible content candidatesEligible people candidatesEligible places and activitiesEligible growth suggestionsAssistanceAssistanceAssistanceAssistanceAssistanceAssistanceRanked recommendationsRanked recommendationsRanked recommendationsRanked recommendationsSafety eligibility and policyConnection safetyCommunication safetyContent and community safetyExperience safetyUser protection
5.1 Key dependencies
From	To	Relationship
Discover	Connect	Discovery actions can initiate connection requests
Connect	Chat	Connection state can determine communication eligibility
Connect	Explore	Connection context can support shared planning
Connect	Grow	Mutual commitments can be associated with connections
Chat	Grow	User-authorised conversations may initiate shared goals
Social	Pik Pulse	Social content supplies recommendation candidates
Discover	Pik Pulse	People discovery supplies eligible candidates
Explore	Pik Pulse	Place and activity suggestions supply candidates
Pik Trust	Discover	Safety and eligibility restrictions
Pik Trust	Chat	Communication restrictions and enforcement
Pik Trust	Social	Content and community policy
Pik Trust	Pik Pulse	Recommendation eligibility and safety policy
Pik AI	All experience pillars	Contextual assistance within approved permissions
Shared Platform	All pillars	Common identity, privacy, data, notifications and infrastructure
5.2 Important dependency principle
The product should avoid circular business ownership.

For example:
- Connect may use a person's profile and discovery context.
- Discover may display connection state.
- But Discover should not independently modify connection state.
Similarly:
- Pik Pulse may use content supplied by Social.
- Social should not directly modify the global ranking model.
- Pik Trust may restrict content eligibility.
- Pik Pulse must not override that restriction.
6. Shared responsibility and boundary-conflict register
The following are the most important areas where ownership could become ambiguous.
Conflict	Primary owner	Supporting pillar	Resolution
Profile information	Shared Platform	Discover, Connect	Shared profile data; domain-specific use
Discovery ranking	Pik Pulse	Discover	Discover owns experience; Pulse ranks
Mutual connection	Connect	Discover	Connect owns connection state
Message safety	Pik Trust	Chat	Trust owns policy; Chat owns messaging
Social content ranking	Pik Pulse	Social	Pulse ranks eligible content
Content moderation	Pik Trust	Social	Trust owns moderation policy
Activity suggestions	Pik Pulse	Explore	Pulse ranks; Explore owns plan workflow
AI-generated plans	Pik AI	Explore	AI assists; Explore owns plan state
Shared commitments	Grow	Connect	Grow owns commitment records; Connect supplies connection context
Relationship progression	Connect	Pik AI	Connect owns user-declared state; AI may assist
Trust verification	Pik Trust	Shared Platform	Trust defines verification meaning; platform supplies identity services
Notifications	Shared Platform	All pillars	Shared delivery; triggering pillar owns event meaning
User privacy	Shared Platform	Pik Trust, all pillars	Shared mechanisms; each pillar remains responsible for its data use
6.1 Example: profile ownership
A profile is used by several pillars:
- Discover uses profile fields to display and filter discovery candidates.
- Connect uses declared preferences and intentions to establish mutual connection context.
- Chat may use mutually visible interests to suggest conversation starters.
- Social displays profile identity and published content.
- Pik Pulse uses permitted profile signals for recommendation relevance.
- Pik Trust uses only approved identity and safety information.
Recommendation: Shared Platform should own the canonical profile infrastructure, while each pillar owns its domain-specific interpretation and use.

This prevents each pillar from creating a different version of the user's identity.
6.2 Example: connection analytics
Communication analytics create a special ownership conflict.
- Chat owns raw conversation events and user-visible messaging features.
- Connect owns connection context.
- Pik AI may help explain descriptive summaries.
- Pik Trust defines prohibited uses and privacy restrictions.
- Shared Platform enforces consent, access control and data retention.
No pillar should independently infer emotional states or relationship quality from message activity.
7. Product architecture versus technical architecture
A key distinction must be preserved throughout the planning programme.

The ten pillars are product domains. They are not automatically ten microservices.

A pillar can contain several modules. A module can later become a technical service, remain part of a modular application or share infrastructure with other modules.

The actual technical boundaries must be decided in Stage 5.

Domain-Driven Design supports dividing complex systems into bounded contexts with explicit relationships. OWASP's Secure-by-Design framework also recommends aligning services with domain boundaries, assigning data and business-logic ownership, avoiding circular dependencies and avoiding both excessively small services and poorly structured monoliths. martinfowler.com+1

7.1 Recommended design-time rules
- Define product boundaries before technical service boundaries.
- Assign one owner to each domain's business rules.
- Define authoritative ownership for every important data entity.
- Do not allow arbitrary cross-domain database writes.
- Use documented interfaces and events for cross-domain interactions.
- Avoid circular dependencies.
- Keep shared infrastructure separate from domain-specific business logic.
- Design for an Android-first client without making the product logic Android-only.
- Keep future iOS and web clients possible through stable domain contracts.
7.2 What remains undecided
This prompt does not authorise decisions about:
- Modular monolith versus microservices.
- Backend programming language.
- Database selection.
- Event-bus or message-broker selection.
- API gateway implementation.
- Cloud provider.
- AI model vendors.
- Media storage provider.
- Search engine.
- Deployment architecture.
Those decisions require Prompt 41 onwards and must not be prematurely fixed here.
8. Pillar-level governance and ownership
Pik needs an accountability model that can work when the product becomes larger than one founder or one development team.
Role	Accountability
Product owner	Feature purpose, user value and priority
Pillar owner	Domain scope, feature ownership and dependencies
UX owner	User journeys, interactions and accessibility
Engineering owner	Technical design and implementation
Data owner	Data definitions, quality and lifecycle
AI/ML owner	Models, evaluation and limitations
Trust and Safety owner	Risk, moderation and safety policies
Privacy/Security owner	Data protection, access control and security review
QA owner	Test coverage and acceptance evidence
One person may initially hold several roles, but the responsibilities should remain distinguishable.

Pik Trust must have authority to block a feature release when material safety risks are unresolved. Safety should not depend solely on the product owner or the feature's commercial priority. This recommendation follows the preventive and accountable approach described in eSafety's Safety by Design guidance. eSafety Commissioner+1

9. Architecture quality requirements
These requirements should become architecture acceptance criteria for later prompts.
ID	Requirement	Validation criterion
P05-AR-001	Unique pillar ownership	Every registered feature has one primary owner
P05-AR-002	Explicit boundaries	Each pillar has documented responsibilities and exclusions
P05-AR-003	Domain consistency	Every domain has a defined vocabulary and data ownership
P05-AR-004	No circular ownership	Cross-pillar dependencies have a clear direction
P05-AR-005	Controlled integration	Inter-pillar interactions use documented contracts
P05-AR-006	Shared service governance	Common capabilities have named owners
P05-AR-007	Consent propagation	Relevant data use respects consent and permissions
P05-AR-008	Safety enforcement	Trust rules apply consistently across relevant surfaces
P05-AR-009	Recommendation controls	Ranking is explainable, adjustable and safety-constrained
P05-AR-010	AI limitations	AI cannot silently override user decisions or product rules
P05-AR-011	Platform independence	Product logic is not unnecessarily tied to one client
P05-AR-012	Traceability	Every module and feature can be traced to a pillar
10. Principal architecture risks
Risk ID	Risk	Potential consequence	Proposed mitigation
P05-R01	Ten pillars interpreted as ten separate applications	Duplication and unnecessary complexity	Define product domains separately from technical services
P05-R02	Shared Platform becomes a dumping ground	Unclear business ownership	Restrict it to genuine shared capabilities
P05-R03	Pik AI absorbs business logic	Inconsistent or unaccountable decisions	Domain owners retain final authority
P05-R04	Pik Pulse optimises for engagement alone	Manipulative or harmful recommendations	Multi-objective evaluation and safety guardrails
P05-R05	Pik Trust is isolated from product design	Safety becomes reactive	Embed safety requirements in all pillars
P05-R06	Connect and Discover overlap	Conflicting connection states	Separate discovery from mutual connection lifecycle
P05-R07	Chat and Trust overlap	Unclear enforcement responsibility	Chat owns communication; Trust owns policy
P05-R08	Social and Pulse overlap	Duplicated ranking logic	Social supplies content; Pulse ranks
P05-R09	Explore becomes a marketplace prematurely	Operational, financial and legal complexity	Keep initial scope focused on discovery and planning
P05-R10	Grow expands into healthcare	Unsupported claims and regulatory exposure	Restrict to general personal development
P05-R11	Multiple pillars write shared records	Data inconsistency	Define authoritative data ownership
P05-R12	Cross-pillar events expose sensitive information	Privacy and security incidents	Purpose limitation, permission checks and data minimisation
The recommendation and safety risks are particularly important. eSafety's current guidance stresses that recommendation systems can amplify cumulative harm, while NIST's AI framework emphasises evaluation of trustworthy AI characteristics throughout design, deployment and use. eSafety Commissioner+1

11. Proposed architecture decisions requiring owner approval
These are recommendations, not approved requirements.
Decision ID	Proposed decision	Recommendation
P05-D01	Ten-pillar hierarchy	Adopt the three-layer structure
P05-D02	Experience ownership	Discover, Connect, Chat, Social, Explore and Grow own user-facing domain workflows
P05-D03	Intelligence ownership	Pik AI, Pik Pulse and Pik Trust operate as cross-pillar domains
P05-D04	Shared Platform scope	Limit it to common infrastructure and universal capabilities
P05-D05	Connection lifecycle	Connect is the sole owner of connection state
P05-D06	Recommendation ownership	Pik Pulse owns ranking across recommendation surfaces
P05-D07	Safety ownership	Pik Trust owns safety policies and enforcement
P05-D08	AI authority	AI assists but does not override user consent or domain rules
P05-D09	Profile data	Shared Platform owns canonical profile infrastructure
P05-D10	Social graph	Keep public follows separate from private connection relationships
P05-D11	Shared commitments	Grow owns commitments; mutual acceptance is required
P05-D12	Technical mapping	Defer technical service boundaries to Stage 5
12. Research gaps and follow-up work
Gap ID	Unresolved question	Why it matters	Planned resolution
P05-G01	Should groups and communities be owned by Social or a separate community domain?	Significant overlap with Chat and Explore	Prompts 11, 15 and 19
P05-G02	Should memories be owned by Explore, Grow, Social or a separate shared domain?	Memories span several journeys	Prompts 11–12
P05-G03	Should Connection Portal be a standalone module or a Connect subdomain?	Affects feature decomposition	Prompt 13
P05-G04	How should Trust Intelligence and communication analytics be separated?	Different privacy and safety purposes	Prompts 13, 17 and 21–30
P05-G05	Which AI functions genuinely require generative AI?	Avoid unnecessary model complexity	Prompt 17 and Stage 5
P05-G06	What recommendation objectives should be used for each surface?	Ranking objectives differ across people, content and places	Prompts 17 and 48
P05-G07	What is the canonical ownership of user profile fields?	Prevents conflicting data definitions	Prompts 18 and 44
P05-G08	Which capabilities should be global shared services?	Determines later architecture	Prompts 18 and 41–43
P05-G09	What are the cross-pillar permission and consent contracts?	Required for privacy and safety	Prompts 19 and 51–60
P05-G10	Which features are MVP, later-phase or exploratory?	The full architecture is not the initial release scope	Prompts 11, 19 and 71
13. Required documentation mapping
Prompt 05 should establish the baseline for these knowledge-base documents:
Document	Required update
00 Product Constitution	Ten-pillar structure and responsibility principles
01 Product Requirements	Pillar-level product capabilities
02 Master Feature Registry	Primary pillar ownership
03 Feature Specifications	Feature ownership and dependencies
08 Information Architecture	Pillar navigation and cross-pillar entry points
09 Data Architecture	Preliminary domain ownership
10 Backend Architecture	Product-domain boundaries for later technical design
12 AI Architecture	Pik AI responsibility boundary
13 Pik Pulse	Recommendation ownership and integration
14 Security Architecture	Trust and shared security boundaries
15 Privacy Framework	Consent and cross-pillar data-use boundaries
21 Dependency Register	Pillar relationships and dependencies
22 Risk Register	Architecture risks
23 Decision Register	P05-D01 to P05-D12
14. Final assessment
Product mapping complete
 Owner approval pending


The ten pillars form a coherent product structure when divided into:
1. Six experience domains responsible for user-facing capabilities.
2. Three cross-pillar domains responsible for AI assistance, recommendation and trust.
3. One shared foundation responsible for common platform services.
The most important architectural rule is that the pillar that owns a user-facing workflow must retain ownership of its business logic, even when other pillars provide intelligence, infrastructure or safety enforcement.

This model prevents the most likely conflicts:
- Discover versus Connect.
- Chat versus Pik Trust.
- Social versus Pik Pulse.
- Explore versus external service operations.
- Pik AI versus user decision-making.
- Shared Platform versus domain ownership.
The architecture is sufficiently defined to serve as the foundation for Stage 2 feature decomposition. It is not yet a final technical architecture or a development authorisation.
Prompt 05 status
Field	Status
Original prompt preserved	Yes
Ten pillars mapped	Yes
Responsibilities and boundaries	Defined
Modules and submodules	Initial architecture defined
Inputs and outputs	Defined at product level
Cross-pillar relationships	Mapped
Ownership rules	Proposed
Risks and research gaps	Recorded
Owner decisions	Pending
Specialist review	Required
Development authorised	No
Overall research status: EXPANDED_COVERAGE — PRODUCT_MAPPING_COMPLETE — REQUIRES_SPECIALIST_REVIEW

Approval status: PENDING_OWNER_REVIEW

Development status: NOT_AUTHORISED
Research references
Existing Pik source material
- Pik Pre-Development Planning, Prompt 05. Pik_Pre_Development_Planning(1).md
- Pik Prema Ishq Kadal Product Bible, Version 1.0, 04 December 2026. Pik_Prema_Ishq_Kadal_Product_Bible.docx
External architecture and governance references
1. Martin Fowler — Bounded Context. 
   martinfowler.com
2. Microsoft Learn — Use Domain Analysis to Model Microservices. 
   Microsoft Learn
3. OWASP — Secure by Design Framework. 
   OWASP Foundation+1
4. Australian eSafety Commissioner — Safety by Design. 
   eSafety Commissioner
5. Australian eSafety Commissioner — Recommender Systems and Algorithms, May 2026 position statement. 
   eSafety Commissioner+1
6. NIST — AI Risk Management Framework FAQs. 
   NIST
7. UK Government — Principles of Safer Online Platform Design. 
   GOV.UK
Next in the original programme: Stage 1, Prompt 06 — Competitive landscape and product benchmarking.

next
Worked for 39s
