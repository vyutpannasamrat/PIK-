Prompt 15: Social Complete Decomposition
Prompt 15 — In progress
 Stage 2 · Prompt 15 of 20

1. Purpose and scope
This report decomposes the Social pillar of Pik into a traceable product hierarchy, covering its features, subfeatures, microfeatures, user interactions, workflows, permissions, content lifecycle, ranking inputs, moderation, data responsibilities, dependencies, failure cases and acceptance criteria.

The Social pillar enables users to express themselves, share experiences, discover content, participate in communities and interact with other people's published content.

It must support Pik's broader human-connection purpose without becoming an unrestricted engagement-maximisation system.
1.1 Social pillar responsibility
Social owns:
- Personal social feeds.
- Content creation and publishing.
- Posts, images and videos.
- Stories and short-form video experiences.
- Comments and content reactions.
- Likes, shares and saves.
- Following and follower relationships.
- Creator-facing capabilities.
- Social groups and communities.
- Content audience and visibility controls.
- Social-content moderation workflows and their integration with Pik Trust.
- Content discovery and presentation.
1.2 Boundaries with other pillars
Pillar	Relationship with Social
Discover	Supplies user and profile discovery; Social displays eligible public or shared profile content
Connect	Owns mutual connection relationships; Social owns following and follower relationships
Chat	Receives user-initiated sharing and conversation handoffs; owns private messages
Explore	Supplies places, events and activities that may appear in social content
Grow	May receive user-approved personal-growth content or achievements
Pik AI	Provides optional creation assistance under user control
Pik Pulse	Provides recommendation and ranking services under approved policies
Pik Trust	Owns safety policy, moderation decisions, enforcement and appeals
Shared Platform	Supplies accounts, notifications, media storage, search, accessibility and infrastructure
Critical distinction: Following a person is not the same as forming a mutual connection. Liking a post is not permission to message its author. Viewing a story is not evidence of romantic or social interest.
1.3 Decomposition conventions
This report follows the hierarchy established in Prompt 12:
- L0: Pik product.
- L1: Social pillar.
- L2: Module or domain.
- L3: Main feature.
- L4: Subfeature.
- L5: Microfeature.
- L6: Interaction or underlying system function.
Identifier conventions:
- PIK-SOC-MOD-### — module.
- PIK-SOC-XXX-### — main feature.
- -SF-### — subfeature.
- -MF-### — microfeature.
- -INT-### — interaction.
- -SYS-### — system function.
- PIK-SOC-WF-### — workflow.
- PIK-DAT-SOC-### — logical data entity.
- PIK-SOC-EVT-### — event.
- PIK-SOC-NFR-### — non-functional requirement.
IDs are proposed stable identifiers. They do not indicate implementation or approval.
Part A — Social architecture and module inventory
2. Social module architecture
The Social pillar is divided into 18 proposed modules.
Module ID	Module	Main responsibility
PIK-SOC-MOD-001	Social Feed	Display and organise social content
PIK-SOC-MOD-002	Post Management	Create, edit, publish and manage posts
PIK-SOC-MOD-003	Image Content	Publish and interact with image-based content
PIK-SOC-MOD-004	Video Content	Publish and interact with video content
PIK-SOC-MOD-005	Stories	Temporary or time-limited social content
PIK-SOC-MOD-006	Reels and Short Video	Short-form video publishing and discovery
PIK-SOC-MOD-007	Comments	Conversation around published content
PIK-SOC-MOD-008	Reactions and Likes	Express lightweight content responses
PIK-SOC-MOD-009	Sharing	Share eligible content within and outside Pik
PIK-SOC-MOD-010	Saved Content	Save and organise content
PIK-SOC-MOD-011	Social Profiles	Present a user's social identity and published content
PIK-SOC-MOD-012	Followers and Following	Manage one-way social relationships
PIK-SOC-MOD-013	Creator Tools	Support creators and their content workflows
PIK-SOC-MOD-014	Groups and Communities	Support interest-based collective participation
PIK-SOC-MOD-015	Content Privacy and Controls	Manage audiences, visibility and interaction settings
PIK-SOC-MOD-016	Content Moderation and Reporting	Integrate safety and moderation
PIK-SOC-MOD-017	Media Creation and Publishing	Provide creation, editing and publishing tools
PIK-SOC-MOD-018	Social Notifications and Activity	Present eligible social activity and updates
2.1 Architectural model
#chatgpt-mermaid-_r_9kb_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9kb_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kb_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kb_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kb_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9kb_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9kb_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9kb_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9kb_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9kb_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kb_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kb_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9kb_ p{margin:0;}#chatgpt-mermaid-_r_9kb_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9kb_ .label text,#chatgpt-mermaid-_r_9kb_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ .node rect,#chatgpt-mermaid-_r_9kb_ .node circle,#chatgpt-mermaid-_r_9kb_ .node ellipse,#chatgpt-mermaid-_r_9kb_ .node polygon,#chatgpt-mermaid-_r_9kb_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ .rough-node .label text,#chatgpt-mermaid-_r_9kb_ .node .label text,#chatgpt-mermaid-_r_9kb_ .image-shape .label,#chatgpt-mermaid-_r_9kb_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9kb_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ .rough-node .label,#chatgpt-mermaid-_r_9kb_ .node .label,#chatgpt-mermaid-_r_9kb_ .image-shape .label,#chatgpt-mermaid-_r_9kb_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9kb_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9kb_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kb_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kb_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9kb_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kb_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kb_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kb_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9kb_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9kb_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kb_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9kb_ .icon-shape,#chatgpt-mermaid-_r_9kb_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kb_ .icon-shape p,#chatgpt-mermaid-_r_9kb_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9kb_ .icon-shape .label rect,#chatgpt-mermaid-_r_9kb_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kb_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9kb_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9kb_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9kb_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9kb_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9kb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9kb_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9kb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9kb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kb_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9kb_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kb_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kb_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kb_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9kb_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9kb_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ .node rect,#chatgpt-mermaid-_r_9kb_ .node circle,#chatgpt-mermaid-_r_9kb_ .node ellipse,#chatgpt-mermaid-_r_9kb_ .node polygon,#chatgpt-mermaid-_r_9kb_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kb_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9kb_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9kb_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9kb_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kb_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Social PillarFeedPostsMedia ContentStories and ReelsInteractionsSocial RelationshipsCreatorsGroups and CommunitiesPrivacy and ControlsModeration IntegrationMedia Creation and PublishingPik Pulse RankingShared NotificationsDiscover and ConnectPik TrustPik AI AssistanceShared Platform Storage
2.2 Ownership principles
1. Social owns content objects and their publishing lifecycle.
2. Social owns likes, comments, saves and social sharing records.
3. Connect owns mutual interpersonal connection states.
4. Social owns follower and following states.
5. Pik Pulse owns recommendation and ranking services, while Social defines the content surfaces that consume them.
6. Pik Trust owns moderation policy and enforcement decisions.
7. Shared Platform owns common media storage and notification infrastructure.
8. Social must not use private Chat messages as an unrestricted content-ranking input.
9. Social must not infer a user's emotional state from their social activity.
10. Social must not treat content engagement as evidence of friendship, romantic interest or relationship quality.
Part B — Feed and content discovery
3. Social Feed
Module PIK-SOC-MOD-001
Main feature: PIK-SOC-FED-001 — Social Feed Management.

Purpose: Present eligible content from followed accounts, communities, selected interests and approved discovery sources.

The feed should support both user-directed browsing and recommendation-assisted discovery.
3.1 Feed subfeatures
ID	Subfeature	Description
PIK-SOC-FED-001-SF-001	Following Feed	Content from followed accounts
PIK-SOC-FED-001-SF-002	Recommended Feed	Eligible recommended content
PIK-SOC-FED-001-SF-003	Community Feed	Content from joined communities
PIK-SOC-FED-001-SF-004	Interest Feed	Content related to selected interests
PIK-SOC-FED-001-SF-005	Feed Navigation	Browse feed content
PIK-SOC-FED-001-SF-006	Feed Refresh	Retrieve updated content
PIK-SOC-FED-001-SF-007	Feed Filtering	Apply user-selected content filters
PIK-SOC-FED-001-SF-008	Feed Preferences	Configure feed behaviour
PIK-SOC-FED-001-SF-009	Content Explanations	Explain eligible recommendation reasons
PIK-SOC-FED-001-SF-010	Feed Feedback	Record permitted user feedback
PIK-SOC-FED-001-SF-011	Content Hiding	Hide individual content items
PIK-SOC-FED-001-SF-012	Feed State Management	Preserve relevant browsing state
3.2 Following Feed microfeatures
- Retrieve followed-account content.
- Validate content visibility.
- Validate account status.
- Exclude content the user cannot access.
- Retrieve eligible posts.
- Retrieve eligible stories or short-form content where supported.
- Apply chronological or configured ordering.
- Display content cards.
- Display author information.
- Display publication time.
- Display permitted interaction counts.
- Navigate to original content.
- Refresh content.
- Handle removed content.
- Handle blocked accounts.
- Handle unfollowed accounts.
- Handle private-account access changes.
3.3 Recommended Feed microfeatures
- Retrieve eligible content candidates.
- Apply account and audience eligibility.
- Apply user-selected interest preferences.
- Retrieve approved ranking inputs from Pik Pulse.
- Apply safety and quality exclusions.
- Apply content diversity constraints.
- Apply repetition controls.
- Apply user feedback.
- Rank eligible candidates.
- Return feed results.
- Explain recommendation reasons where supported.
- Provide feed-control actions.
- Exclude ineligible or removed content.
3.4 Recommended ranking inputs
Social should consume ranking outputs from Pik Pulse through an explicitly defined interface.

Potential permitted inputs:
Input	Example	Governance requirement
Explicit interests	User selects photography	User-controlled preference
Follow relationships	User follows a creator	Valid social relationship
Content category	Travel, gaming, music	Content classification
Recency	Recently published post	Time-sensitive ranking input
Explicit feedback	User selects "show less"	Respect user control
Content quality signals	Reports, spam indicators, review outcomes	Trust-governed
Community membership	User joins a trekking community	Membership permission
Language preference	User selects preferred languages	User-controlled
Content diversity	Avoid repetitive content	Documented ranking policy
Recommendation eligibility	Public or permitted content	Access-control validation
Potentially sensitive or prohibited ranking inputs:
- Inferred sexual orientation.
- Inferred religion or political beliefs.
- Inferred mental-health conditions.
- Inferred emotional vulnerability.
- Private message content without explicit, specific authorisation.
- A person's presumed romantic interest.
- A user's presumed loneliness or desperation.
- A presumed relationship status derived from social behaviour.
- Engagement designed to exploit compulsive behaviour.
3.5 Feed user controls
- Select following-only feed.
- Select recommended feed where available.
- Manage interest preferences.
- Hide individual posts.
- Select "show less like this".
- Select "not interested".
- Mute an account.
- Unfollow an account.
- Block an account.
- Report content.
- Manage autoplay.
- Manage sensitive-content preferences.
- Manage language preferences.
- Manage notification settings.
- Review relevant recommendation explanations.
3.6 Feed states
State	Behaviour
Initial loading	Retrieve eligible feed content
Populated	Display available content
Empty	Explain that no eligible content is available
Refreshing	Indicate refresh in progress
Offline	Display recoverable network state
Error	Explain retrieval failure
Restricted	Explain unavailable content where appropriate
Partial	Display available results while other content loads
End reached	Indicate no more currently available content
Content removed	Remove or replace inaccessible item
3.7 Feed workflow
#chatgpt-mermaid-_r_9kc_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9kc_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kc_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kc_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kc_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9kc_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9kc_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9kc_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9kc_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9kc_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kc_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kc_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9kc_ p{margin:0;}#chatgpt-mermaid-_r_9kc_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9kc_ .label text,#chatgpt-mermaid-_r_9kc_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ .node rect,#chatgpt-mermaid-_r_9kc_ .node circle,#chatgpt-mermaid-_r_9kc_ .node ellipse,#chatgpt-mermaid-_r_9kc_ .node polygon,#chatgpt-mermaid-_r_9kc_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ .rough-node .label text,#chatgpt-mermaid-_r_9kc_ .node .label text,#chatgpt-mermaid-_r_9kc_ .image-shape .label,#chatgpt-mermaid-_r_9kc_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9kc_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ .rough-node .label,#chatgpt-mermaid-_r_9kc_ .node .label,#chatgpt-mermaid-_r_9kc_ .image-shape .label,#chatgpt-mermaid-_r_9kc_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9kc_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9kc_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kc_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kc_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9kc_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kc_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kc_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kc_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9kc_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9kc_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kc_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9kc_ .icon-shape,#chatgpt-mermaid-_r_9kc_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kc_ .icon-shape p,#chatgpt-mermaid-_r_9kc_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9kc_ .icon-shape .label rect,#chatgpt-mermaid-_r_9kc_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kc_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9kc_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9kc_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9kc_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9kc_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9kc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9kc_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9kc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9kc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kc_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9kc_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kc_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kc_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kc_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9kc_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9kc_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ .node rect,#chatgpt-mermaid-_r_9kc_ .node circle,#chatgpt-mermaid-_r_9kc_ .node ellipse,#chatgpt-mermaid-_r_9kc_ .node polygon,#chatgpt-mermaid-_r_9kc_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kc_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9kc_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9kc_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9kc_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kc_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Open Social FeedValidate account and sessionRetrieve user feed settingsRetrieve eligible contentApply visibility and safety rulesObtain approved rankingDisplay feedUser actionOpen content interactionApply hide preferenceSubmit to Pik TrustUpdate feed controlsScrollInteractHideReportRefreshChange preferences
3.8 Feed acceptance criteria
- No content is displayed to a user who lacks permission to view it.
- Blocked and restricted accounts are handled consistently.
- The feed clearly distinguishes followed content from recommended content where needed.
- User-selected feed controls are respected.
- Refreshing does not create duplicate feed items.
- Removed content is not presented as accessible.
- Recommendation explanations do not claim certainty about user interests or emotions.
- A user can hide or report content from the feed surface.
- Feed ranking cannot override Trust restrictions.
- Feed personalisation must remain subject to user controls.
4. Feed ranking, ordering and presentation
Main feature: PIK-SOC-RNK-001 — Social Feed Ranking Integration.

Primary service owner: Pik Pulse.
4.1 Subfeatures
- Candidate retrieval.
- Eligibility filtering.
- Ranking request.
- Ranking response.
- Chronological ordering.
- Relevance ordering.
- Diversity controls.
- Recency controls.
- Repetition controls.
- Sponsored-content labelling, if later approved.
- Ranking explanation.
- Feedback integration.
4.2 Microfeatures
- Request candidate content.
- Validate content permissions.
- Validate creator eligibility.
- Validate account restrictions.
- Obtain ranking scores from Pik Pulse.
- Apply mandatory safety exclusions.
- Apply user feed mode.
- Apply recency constraints.
- Apply diversity constraints.
- Apply repetition limits.
- Insert clearly labelled sponsored items only if approved.
- Return ordered content.
- Record eligible ranking feedback.
- Recompute after relevant preference changes.
4.3 Ranking governance
Ranking must be explainable at the level appropriate to the product and user.

It must not:
- Guarantee that a user will enjoy a post.
- Claim to know a user's emotional needs.
- Promote content because it is likely to cause distress.
- Optimise solely for time spent or repeated checking.
- Hide safety controls behind recommendation logic.
- Treat a user's repeated viewing as consent to more intrusive personalisation.
- Use protected or sensitive characteristics without a lawful, approved and necessary purpose.
4.4 Sponsored content boundary
Sponsored content is a possible future commercial feature, not an approved launch requirement.

If introduced, it requires:
- Clear sponsored labelling.
- Advertiser eligibility controls.
- Content policy checks.
- Audience restrictions.
- Privacy and data-use review.
- User reporting controls.
- Separation of organic and paid ranking.
- Auditability of paid placement.
Part C — Posts and publishing
5. Post Management
Module PIK-SOC-MOD-002
Main feature: PIK-SOC-PST-001 — Post Creation and Management.

Purpose: Enable users to create, publish, edit, manage and delete social posts.

A post may contain text, images, video, supported links, location references or structured content, subject to the applicable permissions and content policies.
5.1 Post subfeatures
ID	Subfeature	Description
PIK-SOC-PST-001-SF-001	Create Post	Start a new post
PIK-SOC-PST-001-SF-002	Text Composition	Enter and format text
PIK-SOC-PST-001-SF-003	Media Attachment	Attach supported media
PIK-SOC-PST-001-SF-004	Link Attachment	Add eligible links
PIK-SOC-PST-001-SF-005	Location Reference	Add an optional place reference
PIK-SOC-PST-001-SF-006	Audience Selection	Choose who can view the post
PIK-SOC-PST-001-SF-007	Tagging	Mention or tag eligible users
PIK-SOC-PST-001-SF-008	Preview	Preview before publishing
PIK-SOC-PST-001-SF-009	Publish	Submit the post
PIK-SOC-PST-001-SF-010	Edit Post	Modify an eligible published post
PIK-SOC-PST-001-SF-011	Delete Post	Remove an eligible post
PIK-SOC-PST-001-SF-012	Draft Management	Save unfinished posts
PIK-SOC-PST-001-SF-013	Post Archive	Manage archived posts
PIK-SOC-PST-001-SF-014	Post Pinning	Pin eligible posts to profile
PIK-SOC-PST-001-SF-015	Post Analytics	Display permitted content-performance information
5.2 Post creation microfeatures
- Open post composer.
- Initialise new post.
- Enter text.
- Edit text.
- Select media.
- Attach media.
- Remove media.
- Reorder media.
- Add supported link.
- Validate link.
- Add optional location reference.
- Search eligible users for tagging.
- Select tagged user.
- Validate tagging permission.
- Select audience.
- Configure interaction permissions.
- Preview post.
- Save draft.
- Validate content.
- Submit post.
- Receive publishing result.
- Display published post.
- Handle publishing failure.
5.3 Post composition rules
- Users must retain control over the content they publish.
- AI-assisted content must be reviewed before publication.
- Tags must not bypass the tagged person's privacy settings.
- Location sharing must be optional.
- A post's audience must be clear before publication.
- The composer must not silently broaden an audience.
- The user must be able to inspect the post before publishing.
- The system must distinguish draft, pending and published states.
5.4 Post lifecycle
#chatgpt-mermaid-_r_9kd_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9kd_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kd_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kd_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kd_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9kd_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9kd_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9kd_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9kd_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9kd_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9kd_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kd_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kd_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9kd_ p{margin:0;}#chatgpt-mermaid-_r_9kd_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kd_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kd_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kd_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kd_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9kd_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9kd_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9kd_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9kd_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kd_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kd_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9kd_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9kd_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kd_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kd_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kd_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9kd_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kd_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kd_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9kd_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9kd_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kd_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kd_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kd_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kd_ .cluster-label,#chatgpt-mermaid-_r_9kd_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kd_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kd_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kd_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9kd_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kd_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9kd_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kd_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kd_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9kd_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9kd_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9kd_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9kd_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9kd_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9kd_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9kd_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kd_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9kd_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9kd_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9kd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9kd_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9kd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9kd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kd_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9kd_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kd_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftEditingValidatingPendingPublishedFailedEditedArchivedDeletedValidation failedAccepted for publishingPublication confirmedPublishing failedRetry or editEdit acceptedArchiveRestoreDeleteDelete
5.5 Post state definitions
State	Meaning
Draft	Not submitted for publication
Editing	User is modifying content
Validating	Content and permissions are being checked
Pending	Publication has been accepted but not confirmed
Published	Accessible to the configured audience
Failed	Publication did not complete
Archived	Removed from ordinary profile presentation but retained according to policy
Restricted	Visibility or interaction is limited by an applicable rule
Removed	No longer available for ordinary viewing
Deleted	Deletion has been requested or applied according to lifecycle policy
The distinction between restricted, removed and deleted must be preserved in the eventual technical specification.
5.6 Post editing rules
- Only authorised users may edit a post.
- Editing must not silently reset the audience.
- Edited content must pass applicable validation again.
- The product must define whether edit history is visible.
- A post that is under active moderation may have editing restrictions.
- Edits must not restore content that has been removed for safety reasons.
- Tagged users must be revalidated after relevant changes.
5.7 Post deletion rules
- The user must understand the deletion action.
- The post must become unavailable according to the approved deletion scope.
- Associated comments and reactions must follow documented lifecycle rules.
- Shared references must not bypass deletion.
- Backups and legally required retention must be handled under approved retention policies.
- Deletion from Pik does not guarantee deletion of copies previously downloaded or externally shared.
5.8 Post acceptance criteria
- The user can create and save a draft.
- The user can attach supported content.
- The user can select an audience before publishing.
- The system validates tagging and visibility permissions.
- The preview reflects the intended published content.
- Failed publication does not silently discard the draft.
- Editing preserves or explicitly updates audience settings.
- Deletion applies the approved content lifecycle.
- Moderation restrictions cannot be bypassed by editing or reposting.
6. Image Content
Module PIK-SOC-MOD-003
Main feature: PIK-SOC-IMG-001 — Image Publishing and Management.

Purpose: Enable users to share photographs and other approved image content.
6.1 Image subfeatures
- Image selection.
- Camera capture.
- Gallery selection.
- Multi-image posts.
- Image ordering.
- Cropping.
- Rotation.
- Basic adjustments.
- Filters.
- Captions.
- Accessibility descriptions.
- Image preview.
- Image upload.
- Image replacement.
- Image removal.
- Image rendering.
- Image privacy controls.
6.2 Image microfeatures
- Request camera or gallery permission.
- Open camera.
- Capture image.
- Open device gallery.
- Select image.
- Validate file type.
- Validate file size.
- Validate image dimensions.
- Generate preview.
- Crop image.
- Rotate image.
- Adjust supported visual properties.
- Apply optional filter.
- Reorder selected images.
- Add caption.
- Add accessibility description.
- Remove selected image.
- Upload image.
- Verify upload completion.
- Display image.
- Handle upload failure.
- Handle unsupported format.
- Handle unavailable source file.
6.3 Image processing rules
- Preserve an appropriate original or recoverable source according to product requirements.
- Do not silently alter a user's image.
- Make filters and edits distinguishable from original media where relevant.
- Do not claim that image processing verifies identity or authenticity.
- Image-based AI features must not infer sensitive traits.
- Any face-related processing must undergo separate privacy and legal review.
- Image descriptions should be user-provided or clearly identified as generated assistance.
- Image accessibility descriptions must not invent details.
6.4 Image content permissions
Action	Permission requirement
Select image	Device access permission
Capture image	Camera permission
Upload image	Account and content permission
View image	Post audience permission
Download image	Applicable download policy
Edit image	Ownership or delegated permission
Delete image	Ownership or authorised moderation action
Reuse image	Explicit applicable permission
6.5 Multi-image publishing
Microfeatures:
- Select multiple images.
- Validate each image.
- Display selected count.
- Reorder images.
- Remove individual image.
- Set optional cover image.
- Preview gallery sequence.
- Upload images individually or as a managed collection.
- Track partial upload.
- Retry failed items.
- Publish only when required media conditions are met.
6.6 Image failure scenarios
- Unsupported format.
- Corrupt image.
- Image exceeds size limit.
- Upload interrupted.
- Image removed from device before upload.
- Image processing fails.
- Permission revoked during selection.
- Partial multi-image upload.
- Image becomes unavailable after publication.
- Audience permission changes after publication.
7. Video Content
Module PIK-SOC-MOD-004
Main feature: PIK-SOC-VID-001 — Video Publishing and Management.

Purpose: Allow users to publish and view supported video content.
7.1 Video subfeatures
- Video selection.
- Camera recording.
- Video preview.
- Trim video.
- Select cover frame.
- Add caption.
- Add audio track where licensed and supported.
- Add accessibility captions.
- Upload video.
- Process video.
- Display video.
- Playback controls.
- Playback preferences.
- Video privacy.
- Video replacement or deletion.
7.2 Video microfeatures
- Request camera permission.
- Request microphone permission where recording audio.
- Record video.
- Stop recording.
- Preview video.
- Select existing video.
- Validate video format.
- Validate duration.
- Validate file size.
- Validate resolution.
- Trim beginning.
- Trim ending.
- Select cover frame.
- Add caption.
- Add subtitle file where supported.
- Preview final video.
- Upload video.
- Process video.
- Validate processing result.
- Publish video.
- Play video.
- Pause video.
- Seek video.
- Adjust volume.
- Enable or disable captions.
- Handle playback failure.
- Retry eligible processing.
7.3 Video playback controls
- Play.
- Pause.
- Seek.
- Mute.
- Unmute.
- Volume control.
- Full-screen viewing where supported.
- Caption selection.
- Playback retry.
- Playback speed where approved.
- Autoplay preference.
- Data-usage preference.
7.4 Video processing requirements
- Processing must preserve the intended content as far as practical.
- The user must receive a clear failure state if processing fails.
- The product must define supported codecs and file limits.
- Upload and processing status must be distinguishable.
- A partially processed video must not appear as a successfully published video.
- The user must be able to remove or replace a failed upload.
7.5 Video privacy requirements
- Do not enable recording without the required device permission.
- Do not automatically publish captured content.
- Do not expose private media to unauthorised audiences.
- Do not assume that the person recording has permission to publish every person shown.
- Provide reporting and moderation pathways for harmful or non-consensual content.
8. Stories
Module PIK-SOC-MOD-005
Main feature: PIK-SOC-STO-001 — Stories Management.

Purpose: Provide a format for users to publish short-lived or time-limited social updates.

Stories may include images, video, text, stickers and other approved interactive elements.
8.1 Story subfeatures
ID	Subfeature	Description
PIK-SOC-STO-001-SF-001	Create Story	Begin story creation
PIK-SOC-STO-001-SF-002	Image Story	Publish image-based story
PIK-SOC-STO-001-SF-003	Video Story	Publish video-based story
PIK-SOC-STO-001-SF-004	Text Story	Publish text-based story
PIK-SOC-STO-001-SF-005	Story Editing	Edit supported content
PIK-SOC-STO-001-SF-006	Story Audience	Select story audience
PIK-SOC-STO-001-SF-007	Story Publishing	Publish story
PIK-SOC-STO-001-SF-008	Story Viewing	View eligible stories
PIK-SOC-STO-001-SF-009	Story Reactions	React to stories
PIK-SOC-STO-001-SF-010	Story Replies	Reply through an eligible communication path
PIK-SOC-STO-001-SF-011	Story Archive	Preserve eligible expired stories privately
PIK-SOC-STO-001-SF-012	Story Deletion	Delete active or archived stories
PIK-SOC-STO-001-SF-013	Story Expiry	Apply configured expiry
PIK-SOC-STO-001-SF-014	Story View Information	Display permitted view information
8.2 Story creation microfeatures
- Open story composer.
- Capture image or video.
- Select media.
- Add text.
- Add supported stickers.
- Add caption.
- Add optional location reference.
- Configure audience.
- Preview story.
- Publish story.
- Confirm publication.
- Handle failed publication.
8.3 Story viewing microfeatures
- Retrieve eligible active stories.
- Validate audience access.
- Display story sequence.
- Play image story.
- Play video story.
- Navigate to next story.
- Navigate to previous story.
- Pause where supported.
- Mute or unmute.
- Display author identity.
- Display permitted controls.
- React.
- Reply where permitted.
- Report story.
- Hide or mute story source.
8.4 Story expiry lifecycle
#chatgpt-mermaid-_r_9ke_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9ke_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9ke_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9ke_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9ke_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9ke_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9ke_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9ke_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9ke_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9ke_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9ke_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ke_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ke_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9ke_ p{margin:0;}#chatgpt-mermaid-_r_9ke_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ke_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9ke_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9ke_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9ke_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9ke_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9ke_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9ke_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9ke_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9ke_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9ke_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9ke_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9ke_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9ke_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9ke_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9ke_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9ke_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ke_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ke_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9ke_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9ke_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9ke_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9ke_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ke_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9ke_ .cluster-label,#chatgpt-mermaid-_r_9ke_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9ke_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9ke_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9ke_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9ke_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9ke_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9ke_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9ke_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9ke_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9ke_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9ke_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9ke_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9ke_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9ke_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9ke_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9ke_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ke_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9ke_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9ke_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9ke_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9ke_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9ke_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9ke_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ke_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9ke_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ke_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftPublishingActiveFailedExpiringExpiredDeletedArchivedArchive enabled
8.5 Story privacy controls
- Public audience, where permitted.
- Followers.
- Mutual connections.
- Selected audience.
- Excluded audience.
- Hide story from selected users.
- Disable replies where supported.
- Disable specific interactions where supported.
- Remove story from active view.
- Delete story.
- Manage archive preferences.
8.6 Story view analytics boundaries
A story view is a recorded product interaction, not evidence of interest, attraction or emotional intent.

Pik must not:
- Label a viewer as romantically interested.
- Treat repeated views as proof of attraction.
- Tell a creator that a viewer is deliberately monitoring them.
- Convert story views into relationship-quality scores.
- Use viewing behaviour to override privacy settings.
8.7 Story failure scenarios
- Story upload fails.
- Story expires while being viewed.
- Audience permissions change.
- User blocks the publisher.
- Story is reported.
- Story is removed during an active viewing session.
- Archive storage fails.
- Story reply is no longer permitted.
- Media processing fails.
- Duplicate story publication occurs.
9. Reels and short-form video
Module PIK-SOC-MOD-006
Main feature: PIK-SOC-REL-001 — Short-Form Video Experience.

Purpose: Support creation, publication, viewing and discovery of short-form video content.

This module is distinct from general video posts because short-form video has its own presentation, navigation, creation and recommendation workflows.
9.1 Reels subfeatures
- Short-video creation.
- Short-video recording.
- Short-video upload.
- Video trimming.
- Clip sequencing.
- Cover selection.
- Captions and subtitles.
- Audio selection.
- Approved effects.
- Text overlays.
- Draft management.
- Publication.
- Reels feed.
- Reels navigation.
- Reels interactions.
- Reels reporting.
- Reels analytics.
9.2 Reels microfeatures
- Open short-video composer.
- Record clip.
- Select video.
- Add clip.
- Remove clip.
- Reorder clips.
- Trim clip.
- Select cover.
- Add text overlay.
- Add caption.
- Add supported audio.
- Adjust audio level.
- Add supported visual effects.
- Preview video.
- Save draft.
- Validate content.
- Publish.
- Retrieve eligible reels.
- Display video.
- Navigate between videos.
- Pause and resume.
- Like or react.
- Comment.
- Share.
- Save.
- Report.
- Hide recommendation.
- Manage autoplay.
9.3 Reels recommendation boundaries
Pik Pulse may rank eligible short-form content, subject to Social's content permissions and Pik Trust restrictions.

Potential ranking inputs:
- Explicit interests.
- Follow relationships.
- Content categories.
- User feedback.
- Language preferences.
- Recency.
- Content diversity.
- Community relevance.
- Approved content-quality signals.
Ranking must not:
- Reward harmful or humiliating content simply because it provokes interaction.
- Exploit sensitive personal vulnerabilities.
- Treat repeated playback as evidence of user preference without considering context and controls.
- Recommend content from blocked accounts.
- Override a user's selected content restrictions.
- Conceal sponsored content.
9.4 Reels navigation
Candidate interactions:
- Swipe to next.
- Swipe to previous where supported.
- Tap to pause or resume.
- Open creator profile.
- Open comments.
- Open share controls.
- Open save controls.
- Open content report.
- Open recommendation controls.
- Return to previous surface.
Every essential action must also have an accessible alternative to gesture-only interaction.
9.5 Reels acceptance criteria
- A creator can prepare and preview a short video before publishing.
- Supported audio and effects are validated.
- A user can report or hide a reel directly.
- Recommendation ranking respects permissions and restrictions.
- Autoplay is governed by user preferences.
- Video playback failure does not prevent access to other feed functions.
- Reels navigation is accessible.
- Content moderation applies to the same underlying content regardless of presentation format.
Part D — Social interactions
10. Comments
Module PIK-SOC-MOD-007
Main feature: PIK-SOC-CMT-001 — Comment Management.

Purpose: Allow users to discuss published posts, images, videos and other eligible social content.

Comments are public or audience-restricted content according to the parent item's visibility and the applicable interaction settings.
10.1 Comment subfeatures
ID	Subfeature	Description
PIK-SOC-CMT-001-SF-001	Create Comment	Submit a comment
PIK-SOC-CMT-001-SF-002	View Comments	Retrieve eligible comments
PIK-SOC-CMT-001-SF-003	Reply to Comment	Respond to a comment
PIK-SOC-CMT-001-SF-004	Edit Comment	Edit an eligible comment
PIK-SOC-CMT-001-SF-005	Delete Comment	Delete an eligible comment
PIK-SOC-CMT-001-SF-006	Comment Reactions	React to comments
PIK-SOC-CMT-001-SF-007	Mention Users	Mention eligible accounts
PIK-SOC-CMT-001-SF-008	Comment Sorting	Organise comment display
PIK-SOC-CMT-001-SF-009	Comment Controls	Restrict or manage comments
PIK-SOC-CMT-001-SF-010	Comment Reporting	Report harmful comments
PIK-SOC-CMT-001-SF-011	Comment Moderation	Apply Trust moderation outcomes
PIK-SOC-CMT-001-SF-012	Comment Pagination	Retrieve additional comments
10.2 Comment creation microfeatures
- Open comment composer.
- Enter text.
- Validate text.
- Check parent content availability.
- Check comment permission.
- Validate mention references.
- Preview comment.
- Submit comment.
- Receive submission result.
- Display published comment.
- Handle failed submission.
- Preserve recoverable draft.
10.3 Comment reply microfeatures
- Select comment.
- Open reply composer.
- Associate reply with parent comment.
- Validate parent comment availability.
- Submit reply.
- Display reply under parent.
- Retrieve reply count.
- Expand or collapse replies.
- Handle deleted parent comment.
- Handle restricted thread.
10.4 Comment sorting options
Candidate options:
- Newest.
- Oldest.
- Relevant.
- Creator-pinned.
- Most reacted to.
The default sorting approach requires product research. Popularity-based ordering must not be presented as an objective measure of comment quality.
10.5 Comment controls
Content owners may receive controls to:
- Disable comments.
- Limit comments to eligible audiences.
- Restrict comments from selected accounts.
- Hide specific comments.
- Pin an eligible comment.
- Remove comments on their own content.
- Report abusive comments.
- Manage comment notifications.
A user deleting their own comment is different from a content owner hiding another person's comment. These actions must have separate permissions and audit semantics.
10.6 Comment state model
#chatgpt-mermaid-_r_9kf_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9kf_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kf_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kf_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kf_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9kf_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9kf_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9kf_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9kf_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9kf_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9kf_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kf_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kf_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9kf_ p{margin:0;}#chatgpt-mermaid-_r_9kf_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kf_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kf_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kf_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kf_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9kf_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9kf_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9kf_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9kf_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kf_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kf_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9kf_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9kf_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kf_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kf_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kf_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9kf_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kf_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kf_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9kf_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9kf_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kf_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kf_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kf_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kf_ .cluster-label,#chatgpt-mermaid-_r_9kf_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kf_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kf_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kf_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9kf_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kf_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9kf_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kf_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kf_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9kf_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9kf_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9kf_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9kf_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9kf_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9kf_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9kf_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kf_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9kf_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9kf_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9kf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9kf_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9kf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9kf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kf_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9kf_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kf_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftSubmittedPublishedFailedEditedHiddenRestrictedDeletedRestore if permittedRestriction lifted
10.7 Comment safety rules
- Users must be able to report abusive comments.
- Repeated unwanted comments must have a clear Trust escalation route.
- Mentioning a user must respect their settings.
- Deleted comments must not remain accessible through stale interface states.
- Moderation must distinguish criticism from harassment and threats.
- Automated moderation must support appropriate review and appeal.
- Comment counts must not expose private or restricted content.
11. Reactions and Likes
Module PIK-SOC-MOD-008
Main feature: PIK-SOC-REA-001 — Content Reactions.

Purpose: Allow users to express lightweight responses to eligible social content.
11.1 Reaction and like subfeatures
- Like content.
- Remove like.
- Select reaction.
- Change reaction.
- Remove reaction.
- View eligible reaction information.
- View permitted counts.
- Manage reaction notifications.
- Manage reaction visibility where supported.
11.2 Reaction microfeatures
- Display reaction control.
- Retrieve current user reaction.
- Submit like.
- Remove like.
- Select reaction type.
- Submit reaction.
- Update local interface.
- Reconcile server response.
- Update permitted count.
- Prevent duplicate submissions.
- Handle deleted content.
- Handle restricted content.
- Handle failed reaction submission.
11.3 Reaction taxonomy
Candidate reactions may include:
- Like.
- Love.
- Laugh.
- Support.
- Celebrate.
- Surprise.
- Sad.
- Angry.
The existing Pik reaction concept of happy, sad, rose and angry was discussed in Chat. That concept should not automatically be assumed to be the final Social reaction catalogue.

Social needs its own approved reaction taxonomy and interaction design.
11.4 Reaction governance
A reaction is a content interaction, not proof of:
- Romantic attraction.
- Friendship.
- Loyalty.
- Approval of every statement in a post.
- Agreement with the creator.
- Emotional attachment.
- Desire to initiate private communication.
Pik must not convert reactions into an emotional or relationship score.
12. Shares
Module PIK-SOC-MOD-009
Main feature: PIK-SOC-SHR-001 — Content Sharing.

Purpose: Allow users to share eligible content with other users, communities or supported external destinations.
12.1 Sharing subfeatures
- Share to Chat.
- Share to a group.
- Share to a community.
- Copy link.
- Share externally.
- Share post reference.
- Share media where permitted.
- Manage sharing restrictions.
- View permitted share information.
12.2 Sharing microfeatures
- Open share menu.
- Retrieve eligible destinations.
- Validate destination access.
- Select recipient or group.
- Preview shared item.
- Select optional message.
- Submit share.
- Generate eligible share reference.
- Copy supported link.
- Open device share sheet.
- Handle external application handoff.
- Handle unavailable content.
- Handle revoked access.
- Record permitted share event.
12.3 Sharing permission rules
- Sharing a private post must not make it public.
- External sharing must respect content-owner settings.
- A link must not bypass audience permissions.
- Sharing a reference is different from copying and redistributing the underlying media.
- Users must be informed when external sharing may expose content beyond Pik.
- Sharing must not reveal hidden audience members.
- Deleted or restricted content must not remain accessible through a shared reference.
12.4 Share lifecycle
1. User selects share.
2. Pik retrieves eligible destinations.
3. Pik validates the original content.
4. User selects a destination.
5. Pik checks destination permissions.
6. User previews the share.
7. User confirms.
8. Pik submits the share or hands off to an external destination.
9. Pik reports the result.
10. Later access continues to depend on the original content's permissions.
13. Saved Content
Module PIK-SOC-MOD-010
Main feature: PIK-SOC-SAV-001 — Social Content Saving.

Purpose: Allow users to privately save eligible posts and media for later reference.
13.1 Saved-content subfeatures
- Save post.
- Unsave post.
- Save reel.
- Save image or video.
- Organise collections.
- Create collection.
- Rename collection.
- Move saved item.
- Search saved content.
- Open original content.
- Manage private collections.
- Delete collection.
13.2 Microfeatures
- Open save action.
- Validate content availability.
- Create saved reference.
- Select collection.
- Create new collection.
- Add item to collection.
- Remove item.
- Reorder collection items where supported.
- Search saved content.
- Display saved item.
- Navigate to original content.
- Display unavailable-content state.
- Delete collection.
- Apply account deletion policy.
13.3 Saved-content privacy
- Saved content is private by default unless an explicitly approved shared collection feature exists.
- Content creators must not automatically receive notification that someone saved a post unless a separate transparent product decision permits it.
- Saving must not override original content access restrictions.
- A saved reference must not become an independent permission to view deleted or restricted content.
- Saved collections must not be used to infer sensitive personal characteristics.
13.4 Collections
Candidate collection types:
- Travel ideas.
- Food and cafés.
- Music.
- Fitness.
- Learning.
- Fashion.
- Photography.
- Gaming.
- Events.
- General saved content.
Users should also be able to create their own collection names.
14. Social profile
Module PIK-SOC-MOD-011
Main feature: PIK-SOC-PRO-001 — Social Profile Presentation.

Purpose: Present a user's public or audience-restricted social identity, content and social activity.

This module is connected to Discover's identity and profile-management features but has a distinct responsibility: presenting the user's social presence.
14.1 Profile subfeatures
ID	Subfeature	Description
PIK-SOC-PRO-001-SF-001	Profile Header	Display profile identity
PIK-SOC-PRO-001-SF-002	Profile Photograph	Display profile image
PIK-SOC-PRO-001-SF-003	Profile Biography	Display approved biography
PIK-SOC-PRO-001-SF-004	Profile Links	Display permitted external links
PIK-SOC-PRO-001-SF-005	Post Grid	Display eligible published posts
PIK-SOC-PRO-001-SF-006	Pinned Posts	Display pinned content
PIK-SOC-PRO-001-SF-007	Follower Count	Display permitted follower information
PIK-SOC-PRO-001-SF-008	Following Count	Display permitted following information
PIK-SOC-PRO-001-SF-009	Profile Highlights	Display selected story collections
PIK-SOC-PRO-001-SF-010	Profile Privacy	Apply audience restrictions
PIK-SOC-PRO-001-SF-011	Profile Actions	Follow, report, mute, block or connect where eligible
PIK-SOC-PRO-001-SF-012	Profile Content Filters	Organise displayed content
14.2 Profile microfeatures
- Retrieve profile information.
- Validate viewer access.
- Display profile image.
- Display display-name information.
- Display biography.
- Display approved links.
- Retrieve eligible posts.
- Retrieve pinned posts.
- Retrieve story highlights where enabled.
- Display follower count where permitted.
- Display following count where permitted.
- Display profile action controls.
- Apply private-profile restrictions.
- Display restricted state.
- Display unavailable profile state.
- Navigate to eligible content.
14.3 Profile editing boundary
Social may display profile information and provide access to profile-editing controls.

The authoritative ownership of core identity, profile data, questionnaires, profile evolution and verification remains with Discover.

Social must not create a separate contradictory identity record.
14.4 Profile content controls
Users may be able to:
- Pin selected posts.
- Remove pinned posts.
- Reorder selected profile content where supported.
- Hide selected posts from profile presentation.
- Manage highlights.
- Change audience settings.
- Preview their profile.
- View their profile as permitted audiences see it.
14.5 Profile acceptance criteria
- Private profiles do not expose restricted posts.
- Blocked users cannot regain access through profile navigation.
- Pinned content remains subject to its original permissions.
- Follower and following information respects privacy settings.
- Profile editing does not duplicate or conflict with Discover's identity data.
- Unavailable profiles display an appropriate state without revealing protected details.
15. Followers and Following
Module PIK-SOC-MOD-012
Main feature: PIK-SOC-FOL-001 — Social Following Management.

Purpose: Allow users to establish, manage and end one-way social following relationships.
15.1 Subfeatures
- Follow account.
- Unfollow account.
- Request to follow private account.
- Accept follow request.
- Decline follow request.
- Cancel follow request.
- Remove follower.
- View follower list.
- View following list.
- Manage follow notifications.
- Mute followed account.
- Block account.
- Report account.
15.2 Follow microfeatures
- Open profile action.
- Determine account visibility.
- Determine whether approval is required.
- Submit follow request or follow action.
- Validate action.
- Create relationship record.
- Update local state.
- Notify recipient where applicable.
- Update follower and following counts.
- Handle duplicate action.
- Handle account restrictions.
- Allow unfollow.
- Apply privacy rules after unfollow.
15.3 Follow state model
#chatgpt-mermaid-_r_9kg_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9kg_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kg_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kg_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kg_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9kg_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9kg_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9kg_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9kg_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9kg_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9kg_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kg_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kg_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9kg_ p{margin:0;}#chatgpt-mermaid-_r_9kg_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kg_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kg_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kg_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kg_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9kg_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9kg_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9kg_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9kg_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kg_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9kg_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9kg_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9kg_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kg_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kg_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kg_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9kg_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kg_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kg_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9kg_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9kg_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kg_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kg_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kg_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kg_ .cluster-label,#chatgpt-mermaid-_r_9kg_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kg_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kg_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kg_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9kg_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kg_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9kg_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9kg_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kg_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9kg_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9kg_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9kg_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9kg_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9kg_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9kg_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9kg_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kg_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9kg_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9kg_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9kg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9kg_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9kg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9kg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kg_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9kg_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kg_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}NotFollowingFollowingRequestedRemovedBlockedFollow public accountRequest private accountRequest acceptedDeclined or cancelledUnfollowAccount removes followerBlocking restrictionBlocking restrictionRestriction lifted
15.4 Following versus connection
Social following	Mutual connection
May be one-way	Requires mutual participation
Primarily supports content visibility	Supports an interpersonal connection
May be public or private	Governed by Connect
Does not imply permission to message	Messaging eligibility is separately governed
Does not imply friendship	May represent a confirmed friendship intent
Can be removed by unfollowing	Must use Connect's connection-ending rules
15.5 Follower privacy
- Users should have controls over who can follow them.
- Private-account requests require an explicit decision.
- Users must be able to remove unwanted followers where supported.
- Blocking must be enforced across relevant Social surfaces.
- Follower lists must not expose information outside the configured audience.
- The system must not treat following patterns as proof of relationship intent.
Part E — Creators, groups and communities
16. Creator tools
Module PIK-SOC-MOD-013
Main feature: PIK-SOC-CRT-001 — Creator Management.

Purpose: Provide additional tools to users who regularly create and publish content.

Creator functionality should be available without requiring users to become professional influencers or participate in a monetisation programme.
16.1 Creator subfeatures
ID	Subfeature	Description
PIK-SOC-CRT-001-SF-001	Creator Profile	Configure creator-facing profile information
PIK-SOC-CRT-001-SF-002	Content Dashboard	Manage published content
PIK-SOC-CRT-001-SF-003	Content Scheduling	Schedule eligible content
PIK-SOC-CRT-001-SF-004	Draft Library	Organise drafts
PIK-SOC-CRT-001-SF-005	Content Performance	View permitted analytics
PIK-SOC-CRT-001-SF-006	Audience Overview	View aggregate audience information
PIK-SOC-CRT-001-SF-007	Content Organisation	Categorise published content
PIK-SOC-CRT-001-SF-008	Creator Notifications	Manage creator-related alerts
PIK-SOC-CRT-001-SF-009	Creator Safety	Access creator-specific safety controls
PIK-SOC-CRT-001-SF-010	Creator Programme Integration	Support separately approved programmes
16.2 Creator dashboard microfeatures
- Open creator dashboard.
- Retrieve creator content.
- Retrieve publication states.
- Filter by content type.
- Filter by publication period.
- Open individual content performance.
- Display eligible aggregate metrics.
- Identify publishing failures.
- Open draft library.
- Manage scheduled content.
- Manage content categories.
- Open creator privacy settings.
- Open creator safety controls.
16.3 Creator analytics
Candidate aggregate metrics:
- Published posts.
- Content views.
- Reach.
- Eligible impressions.
- Likes and reactions.
- Comments.
- Shares.
- Saves where the product has an approved privacy model for reporting them.
- Video completion metrics.
- Follower growth.
- Audience language distribution where appropriately aggregated.
These metrics are descriptive product measurements. They must not be presented as proof of a creator's popularity, personal worth, attractiveness or influence over a specific individual.
16.4 Analytics restrictions
- Do not expose private user information through creator dashboards.
- Do not expose the identities of private viewers without an approved product basis.
- Do not create sensitive audience profiles.
- Do not infer followers' mental health, religion, sexual orientation or political beliefs.
- Do not sell individual audience interaction histories.
- Apply minimum aggregation thresholds where needed to prevent identification.
- Clearly distinguish estimates from confirmed counts.
16.5 Content scheduling
Microfeatures:
- Create scheduled post.
- Select publication date.
- Select publication time.
- Select time zone.
- Validate future schedule.
- Preview scheduled content.
- Save schedule.
- Display scheduled queue.
- Edit scheduled item.
- Reschedule item.
- Cancel scheduled item.
- Publish at scheduled time.
- Report scheduling failure.
- Apply account and content restrictions at publication time.
Important: Scheduled publication must revalidate audience, account eligibility and moderation requirements at the time of publication. A post that was eligible when scheduled may not remain eligible later.
16.6 Creator programmes and monetisation
Possible later capabilities:
- Creator subscriptions.
- Paid exclusive content.
- Sponsored posts.
- Brand partnerships.
- Creator marketplace.
- Revenue sharing.
- Creator payout management.
These are not approved launch features. They require separate commercial, legal, financial, tax, safety and platform-policy review.
17. Groups and Communities
Module PIK-SOC-MOD-014
Main feature: PIK-SOC-GRP-001 — Social Groups and Communities.

Purpose: Enable users to gather around shared interests, activities, hobbies and communities.

Groups and communities provide collective participation and are distinct from one-to-one interpersonal connections.
17.1 Community categories
Candidate categories:
- Gaming.
- Cricket and other sports.
- Music.
- Movies.
- Food.
- Travel.
- Trekking and mountaineering.
- Photography.
- Technology.
- Learning.
- Fitness.
- Art and creativity.
- Local activities.
- Cultural events.
- Professional interests.
- General hobbies.
These categories are an initial taxonomy proposal, not a restriction on user-created communities.
17.2 Group and community subfeatures
ID	Subfeature	Description
PIK-SOC-GRP-001-SF-001	Create Community	Create a new community
PIK-SOC-GRP-001-SF-002	Community Profile	Configure identity and description
PIK-SOC-GRP-001-SF-003	Community Discovery	Find eligible communities
PIK-SOC-GRP-001-SF-004	Join Community	Join an eligible community
PIK-SOC-GRP-001-SF-005	Membership Requests	Request access
PIK-SOC-GRP-001-SF-006	Leave Community	End membership
PIK-SOC-GRP-001-SF-007	Member Management	Manage membership
PIK-SOC-GRP-001-SF-008	Roles and Permissions	Assign community roles
PIK-SOC-GRP-001-SF-009	Community Feed	Display community posts
PIK-SOC-GRP-001-SF-010	Community Discussions	Support discussion threads
PIK-SOC-GRP-001-SF-011	Community Rules	Display and manage rules
PIK-SOC-GRP-001-SF-012	Community Moderation	Manage moderation actions
PIK-SOC-GRP-001-SF-013	Community Events	Link to eligible Explore events
PIK-SOC-GRP-001-SF-014	Community Notifications	Configure community alerts
PIK-SOC-GRP-001-SF-015	Community Search	Search within communities
PIK-SOC-GRP-001-SF-016	Community Reporting	Report community content or conduct
PIK-SOC-GRP-001-SF-017	Community Closure	Archive or close a community
17.3 Community creation microfeatures
- Open community creation.
- Enter community name.
- Enter description.
- Select category.
- Select language.
- Add cover image.
- Configure visibility.
- Configure joining requirements.
- Define community rules.
- Configure member permissions.
- Preview community.
- Submit creation request.
- Validate community name and content.
- Create community.
- Assign initial administrator.
- Display community profile.
17.4 Community visibility types
Candidate visibility models:
Type	Description
Public	Community information and permitted content are publicly discoverable
Private	Membership or approval is required
Restricted discovery	Community can only be found through eligible invitations or direct references
Hidden	Community is not ordinarily discoverable
The exact visibility model and content-access rules require approval.
17.5 Community membership workflow
#chatgpt-mermaid-_r_9kh_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9kh_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kh_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kh_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kh_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9kh_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9kh_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9kh_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9kh_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9kh_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kh_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kh_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9kh_ p{margin:0;}#chatgpt-mermaid-_r_9kh_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9kh_ .label text,#chatgpt-mermaid-_r_9kh_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ .node rect,#chatgpt-mermaid-_r_9kh_ .node circle,#chatgpt-mermaid-_r_9kh_ .node ellipse,#chatgpt-mermaid-_r_9kh_ .node polygon,#chatgpt-mermaid-_r_9kh_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ .rough-node .label text,#chatgpt-mermaid-_r_9kh_ .node .label text,#chatgpt-mermaid-_r_9kh_ .image-shape .label,#chatgpt-mermaid-_r_9kh_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9kh_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ .rough-node .label,#chatgpt-mermaid-_r_9kh_ .node .label,#chatgpt-mermaid-_r_9kh_ .image-shape .label,#chatgpt-mermaid-_r_9kh_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9kh_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9kh_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kh_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kh_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9kh_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kh_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kh_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kh_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9kh_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9kh_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kh_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9kh_ .icon-shape,#chatgpt-mermaid-_r_9kh_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kh_ .icon-shape p,#chatgpt-mermaid-_r_9kh_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9kh_ .icon-shape .label rect,#chatgpt-mermaid-_r_9kh_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kh_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9kh_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9kh_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9kh_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9kh_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9kh_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9kh_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9kh_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9kh_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kh_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9kh_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kh_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kh_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kh_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9kh_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9kh_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ .node rect,#chatgpt-mermaid-_r_9kh_ .node circle,#chatgpt-mermaid-_r_9kh_ .node ellipse,#chatgpt-mermaid-_r_9kh_ .node polygon,#chatgpt-mermaid-_r_9kh_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kh_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9kh_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9kh_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9kh_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kh_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Discover CommunityOpen Community ProfileVisibility and Join RulesJoinRequest MembershipReceive InvitationAdmin DecisionUser DecisionRequest DeclinedInvitation DeclinedMembership ActiveAccess Eligible CommunityContentLeave CommunityOpenApproval RequiredInvite RequiredApprovedDeclinedAcceptDecline
17.6 Community roles
Candidate roles:
- Owner.
- Administrator.
- Moderator.
- Member.
- Restricted member.
- Invited participant.
17.7 Role permission matrix
Capability	Owner	Admin	Moderator	Member
Edit community profile	Yes	Yes, if delegated	No	No
Manage membership	Yes	Yes	Limited	No
Assign moderator	Yes	Delegated	No	No
Publish community posts	Yes	Yes	Yes	Yes, if permitted
Remove community content	Yes	Yes	Yes, within policy	Own content only
Review reports	Yes	Yes	Yes, within scope	Submit only
Change community rules	Yes	Delegated	No	No
Close community	Yes	Delegated only if authorised	No	No
Transfer ownership	Yes	No	No	No
Exact role capabilities must be finalised in Prompt 18 and the Trust specification.
17.8 Community discussion microfeatures
- Create discussion post.
- View discussion.
- Comment.
- Reply.
- React.
- Share.
- Save.
- Pin eligible discussion.
- Lock discussion where authorised.
- Report discussion.
- Moderate discussion.
- Sort discussions.
- Search discussions.
- Display discussion state.
- Handle archived or removed discussions.
17.9 Community moderation
Social owns the moderation interface and community-specific controls.

Pik Trust owns:
- Platform-wide safety policy.
- Moderation enforcement framework.
- Serious abuse handling.
- Platform-level restrictions.
- Appeals and moderation governance.
Community administrators must not be given unlimited authority to access private user information or override platform safety controls.
17.10 Community safety requirements
- Communities must have a reporting pathway.
- Administrators must have bounded permissions.
- Members must be able to leave.
- Private communities must enforce membership checks.
- Removed members must lose applicable access.
- Community rules must be visible before joining where practical.
- Platform safety restrictions must override community preferences.
- Community invitations must not become an unsolicited messaging channel.
- Community membership must not automatically create one-to-one connections.
17.11 Community edge cases
- Community owner deletes their account.
- All administrators become inactive.
- Community is reported.
- Community is removed by platform moderation.
- A member is restricted during an active session.
- A private community changes visibility.
- A member leaves while content is loading.
- An administrator abuses moderation permissions.
- Two administrators change the same setting.
- Community reaches a membership limit.
- Community name conflicts with an existing community.
- Community becomes inactive or abandoned.
18. Social group-to-Chat integration
Social groups may need discussion features, but the product must avoid duplicating Chat's message infrastructure.
18.1 Ownership distinction
Capability	Social ownership	Chat ownership
Community profile	Yes	No
Community membership	Yes	No
Community feed	Yes	No
Community posts	Yes	No
Public discussion comments	Yes	No
Private group messaging	No	Yes
Group message delivery	No	Yes
Group read receipts	No	Yes
Group calls	No	Yes
Community moderation	Community context and interface	Message-level enforcement integration
Group access permissions	Membership and role definition	Conversation access enforcement
18.2 Integration workflow
1. User opens a community.
2. User selects an eligible discussion or group-chat entry point.
3. Social validates community membership.
4. Social requests or opens the relevant Chat conversation.
5. Chat validates its own membership and permission state.
6. Chat manages message delivery.
7. Social may display the discussion entry point and permitted summary.
8. Pik Trust restrictions remain enforceable across both pillars.
Part F — Content controls, privacy and moderation
19. Content privacy and audience controls
Privacy-critical module
Module: PIK-SOC-MOD-015

Main feature: PIK-SOC-PRI-001 — Social Content Privacy Management.

Purpose: Ensure users can control who sees, interacts with and shares their content.
19.1 Privacy subfeatures
- Post audience selection.
- Story audience selection.
- Profile visibility.
- Follower permissions.
- Comment permissions.
- Mention permissions.
- Tag permissions.
- Sharing permissions.
- Download permissions.
- Community visibility.
- Content restriction.
- Muting.
- Blocking integration.
- Audience preview.
- Privacy setting management.
19.2 Audience categories
Proposed audience options, subject to product-wide consistency:
Audience	Meaning
Public	Eligible users can view
Followers	Eligible followers can view
Mutual connections	Eligible mutual connections can view
Selected audience	Only selected users can view
Private	Only the owner or explicitly authorised users can view
Community members	Eligible members of a selected community can view
Not every content type needs to support every audience category. The final supported combinations must be documented.
19.3 Privacy microfeatures
- Open audience selector.
- Retrieve supported audience options.
- Display current audience.
- Select audience.
- Select excluded users where supported.
- Select included users where supported.
- Preview audience.
- Validate audience.
- Save audience.
- Apply audience to content.
- Revalidate on content access.
- Revalidate when account or connection state changes.
- Display restricted-content state.
- Allow user to change eligible settings.
- Record relevant privacy-setting changes.
19.4 Interaction controls
Users may be able to configure:
- Who can comment.
- Who can mention them.
- Who can tag them.
- Who can reply to stories.
- Who can share their content.
- Who can download their media.
- Who can follow them.
- Who can send eligible social interaction requests.
These controls must be consistent with the corresponding Connect, Chat and Trust rules.
19.5 Audience changes
Changing a post's audience must trigger permission reevaluation.

Examples:
- A user changes a public post to followers-only.
- A follower is removed.
- Two users block one another.
- A community membership ends.
- A user's account becomes restricted.
- A post becomes subject to moderation.
- The author deletes their account.
The system must not rely on the permissions that existed at the time the post was first published.
19.6 Privacy acceptance criteria
- Users can identify the audience before publishing.
- Private content cannot be accessed by unauthorised users.
- Audience changes are enforced consistently.
- Block and restriction states are applied across all relevant Social surfaces.
- Shared links do not bypass content permissions.
- Audience preview is accurate to the supported permission model.
- Sensitive privacy controls are not hidden behind engagement prompts.
- Users can understand when content may be copied or shared externally.
20. Content controls and user preferences
Main feature: PIK-SOC-CTL-001 — Social Content Controls.
20.1 Subfeatures
- Hide content.
- Show less of a content type.
- Mute account.
- Unfollow account.
- Block account.
- Report content.
- Manage autoplay.
- Manage sensitive content.
- Manage language preferences.
- Manage recommendation preferences.
- Manage comments.
- Manage notifications.
- Manage tagging and mentions.
20.2 Microfeatures
- Open content menu.
- Display control options.
- Select control.
- Confirm consequential action where required.
- Apply control.
- Update feed state.
- Update account interaction state.
- Record permitted preference.
- Provide undo where appropriate.
- Display action result.
- Provide access to settings.
- Handle failed control updates.
20.3 Muting versus blocking versus unfollowing
Action	Meaning	Main effect
Mute	Reduce or stop selected content or notifications	Does not necessarily end the social relationship
Unfollow	End one-way content subscription	Removes followed-account content from relevant surfaces
Block	Enforce a stronger interaction restriction	Applies defined cross-product restrictions
Hide post	Remove one content item from the user's view	Does not necessarily affect the publisher
Report	Submit a safety concern	Starts a Trust review process
These actions must not be treated as interchangeable.
21. Content moderation and reporting
Trust-critical module
Module: PIK-SOC-MOD-016

Main feature: PIK-SOC-MODR-001 — Social Content Moderation Integration.

Primary owner: Pik Trust.

Social responsibility: Provide reporting surfaces, enforce returned moderation states, display content availability and support creator/community workflows.
21.1 Moderation coverage
- Posts.
- Images.
- Videos.
- Stories.
- Reels.
- Comments.
- Replies.
- Profile biographies.
- Profile images.
- Community descriptions.
- Community rules.
- Community posts.
- Community member conduct.
- Creator content.
- Shared links and external references.
21.2 Reporting categories
Candidate report categories:
- Harassment or bullying.
- Threats or intimidation.
- Hate or targeted abuse.
- Impersonation.
- Spam or deceptive activity.
- Scams or fraudulent promotion.
- Non-consensual intimate content.
- Unwanted sexual content.
- Privacy violations.
- Copyright or intellectual-property concerns.
- Dangerous or harmful content.
- Child-safety concerns.
- Other policy violation.
Final categories and jurisdiction-specific requirements require specialist review.
21.3 Reporting microfeatures
- Open report menu.
- Select report category.
- Identify relevant content.
- Provide optional explanation.
- Add eligible supporting context.
- Display report information.
- Confirm submission.
- Submit report.
- Prevent duplicate accidental reports.
- Route report to Pik Trust.
- Display confirmation.
- Provide status information where appropriate.
- Handle unavailable content.
- Apply evidence-preservation rules.
- Allow eligible appeal or additional information.
21.4 Moderation workflow
#chatgpt-mermaid-_r_9ki_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9ki_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9ki_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9ki_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9ki_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9ki_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9ki_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9ki_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9ki_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9ki_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ki_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ki_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9ki_ p{margin:0;}#chatgpt-mermaid-_r_9ki_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9ki_ .label text,#chatgpt-mermaid-_r_9ki_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ .node rect,#chatgpt-mermaid-_r_9ki_ .node circle,#chatgpt-mermaid-_r_9ki_ .node ellipse,#chatgpt-mermaid-_r_9ki_ .node polygon,#chatgpt-mermaid-_r_9ki_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ .rough-node .label text,#chatgpt-mermaid-_r_9ki_ .node .label text,#chatgpt-mermaid-_r_9ki_ .image-shape .label,#chatgpt-mermaid-_r_9ki_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9ki_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ .rough-node .label,#chatgpt-mermaid-_r_9ki_ .node .label,#chatgpt-mermaid-_r_9ki_ .image-shape .label,#chatgpt-mermaid-_r_9ki_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9ki_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9ki_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ki_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ki_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9ki_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9ki_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9ki_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9ki_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9ki_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9ki_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9ki_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9ki_ .icon-shape,#chatgpt-mermaid-_r_9ki_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9ki_ .icon-shape p,#chatgpt-mermaid-_r_9ki_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9ki_ .icon-shape .label rect,#chatgpt-mermaid-_r_9ki_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9ki_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9ki_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9ki_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9ki_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9ki_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9ki_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9ki_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9ki_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9ki_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ki_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9ki_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9ki_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9ki_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9ki_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9ki_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9ki_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ .node rect,#chatgpt-mermaid-_r_9ki_ .node circle,#chatgpt-mermaid-_r_9ki_ .node ellipse,#chatgpt-mermaid-_r_9ki_ .node polygon,#chatgpt-mermaid-_r_9ki_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9ki_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9ki_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9ki_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9ki_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9ki_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Content PublishedPolicy and Safety EvaluationEvaluation ResultContent AvailableTrust Review QueueApply Temporary RestrictionHuman or Approved ReviewDecisionApply ProportionateEnforcementFurther Review or CloseNotify Affected User WhereAppropriateAppeal if EligibleReview AppealFinal DecisionEligiblePotential ViolationImmediate Restriction RequiredNo ViolationViolationInsufficient Evidence
21.5 Moderation actions
Potential actions, subject to Pik Trust policy:
- No action.
- Content warning.
- Reduce distribution.
- Restrict interactions.
- Temporarily hide content.
- Remove content.
- Restrict account functionality.
- Suspend account.
- Permanently disable account.
- Refer for specialist review.
- Preserve evidence where legally and operationally required.
Automated classification should not be treated as infallible. High-impact decisions need defined review, escalation and appeal arrangements.
21.6 Moderation safeguards
- Apply rules consistently.
- Preserve appropriate context.
- Distinguish harmful conduct from legitimate disagreement.
- Provide reasons where appropriate.
- Protect reporter confidentiality.
- Limit moderator access to necessary information.
- Record important moderation actions.
- Support appeals where applicable.
- Protect users from retaliation.
- Prevent community administrators from bypassing platform-level restrictions.
21.7 Moderation acceptance criteria
- Every supported content type has a reporting path.
- Reports reach the correct Trust workflow.
- Restricted content cannot be accessed through cached or shared routes.
- Moderation decisions are recorded according to policy.
- Users receive accurate action outcomes.
- Appeal mechanisms are available where required.
- Moderation controls are not exposed to unauthorised administrators.
- Content visibility and interaction restrictions are enforced consistently.
Part G — Media creation and publishing
22. Media Creation and Publishing
Module PIK-SOC-MOD-017
Main feature: PIK-SOC-MED-001 — Social Media Creation and Publishing.

Purpose: Provide a reusable media-creation workflow for posts, images, videos, stories and reels.

This is a shared creation module. It should avoid implementing separate, inconsistent media pipelines for each Social content type.
22.1 Creation subfeatures
- Camera access.
- Gallery access.
- Media selection.
- Media capture.
- Text overlays.
- Image editing.
- Video trimming.
- Clip sequencing.
- Captions.
- Subtitles.
- Stickers.
- Filters and effects.
- Cover selection.
- Media preview.
- Draft storage.
- Upload management.
- Publication management.
22.2 Shared media-creation workflow
#chatgpt-mermaid-_r_9kj_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9kj_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kj_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9kj_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9kj_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9kj_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9kj_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9kj_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9kj_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9kj_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kj_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kj_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9kj_ p{margin:0;}#chatgpt-mermaid-_r_9kj_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9kj_ .label text,#chatgpt-mermaid-_r_9kj_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ .node rect,#chatgpt-mermaid-_r_9kj_ .node circle,#chatgpt-mermaid-_r_9kj_ .node ellipse,#chatgpt-mermaid-_r_9kj_ .node polygon,#chatgpt-mermaid-_r_9kj_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ .rough-node .label text,#chatgpt-mermaid-_r_9kj_ .node .label text,#chatgpt-mermaid-_r_9kj_ .image-shape .label,#chatgpt-mermaid-_r_9kj_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9kj_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ .rough-node .label,#chatgpt-mermaid-_r_9kj_ .node .label,#chatgpt-mermaid-_r_9kj_ .image-shape .label,#chatgpt-mermaid-_r_9kj_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9kj_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9kj_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kj_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kj_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9kj_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kj_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kj_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kj_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9kj_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9kj_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9kj_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9kj_ .icon-shape,#chatgpt-mermaid-_r_9kj_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9kj_ .icon-shape p,#chatgpt-mermaid-_r_9kj_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9kj_ .icon-shape .label rect,#chatgpt-mermaid-_r_9kj_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9kj_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9kj_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9kj_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9kj_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9kj_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9kj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9kj_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9kj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9kj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kj_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9kj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9kj_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kj_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9kj_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9kj_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9kj_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ .node rect,#chatgpt-mermaid-_r_9kj_ .node circle,#chatgpt-mermaid-_r_9kj_ .node ellipse,#chatgpt-mermaid-_r_9kj_ .node polygon,#chatgpt-mermaid-_r_9kj_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9kj_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9kj_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9kj_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9kj_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9kj_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Start CreationSelect SourceCapture MediaSelect Existing MediaValidate MediaEdit and ArrangeAdd Text or CaptionsPreviewChoose DestinationPost WorkflowStory WorkflowReel WorkflowAudience and PermissionsValidate and PublishPublication ResultCameraGalleryPostStoryReel
22.3 Media validation
Validation includes:
- Supported format.
- File size.
- Duration.
- Resolution.
- Aspect ratio.
- File integrity.
- Required device permissions.
- Applicable content policy.
- Applicable upload restrictions.
22.4 Media upload states
State	Description
Selected	Media chosen
Validating	Format and policy checks in progress
Ready	Eligible for upload
Uploading	Data being transmitted
Processing	Server-side media processing
Complete	Media processing completed
Failed	Upload or processing unsuccessful
Cancelled	User cancelled
Expired	Temporary upload reference is no longer valid
22.5 Media processing requirements
- Validate file integrity.
- Apply approved processing profiles.
- Generate required display formats.
- Generate thumbnails or previews.
- Preserve required metadata only.
- Remove unnecessary sensitive metadata where appropriate.
- Apply retention and deletion policies.
- Prevent unauthorised media access.
- Record processing failures.
- Support retry where safe.
22.6 AI-assisted creation
Pik AI may provide optional:
- Caption suggestions.
- Writing improvements.
- Accessibility descriptions.
- Content organisation suggestions.
- Approved editing assistance.
Requirements:
- User initiates AI assistance.
- Generated text is presented as a suggestion.
- User can edit or discard.
- No automatic publishing.
- No fabricated personal experiences.
- No unsupported claims about people shown in media.
- No sensitive-trait inference.
- AI-generated media or content must be labelled where required by product policy or law.
22.7 Audio and music
Potential capabilities:
- Select approved audio.
- Add licensed music where available.
- Adjust original audio.
- Adjust added audio.
- Preview final mix.
- Manage audio attribution.
- Handle unavailable or revoked audio.
- Apply geographic or licensing restrictions.
Music rights, platform licensing and territory-specific availability are separate legal and commercial dependencies. The product must not assume that every uploaded song or audio track can be redistributed.
23. Publishing pipeline
Main feature: PIK-SOC-PUB-001 — Social Content Publishing Pipeline.

Purpose: Standardise publication across posts, images, videos, stories and reels.
23.1 Publishing subfeatures
- Content validation.
- Account eligibility.
- Audience validation.
- Media validation.
- Policy checks.
- Upload confirmation.
- Publication scheduling.
- Publication execution.
- Publication confirmation.
- Failure recovery.
- Content indexing.
- Feed eligibility.
- Notification generation.
23.2 Publishing microfeatures
1. Receive publication request.
2. Validate user session.
3. Validate account eligibility.
4. Validate content type.
5. Validate content structure.
6. Validate audience settings.
7. Validate media references.
8. Validate tags and mentions.
9. Apply required policy checks.
10. Validate scheduling settings where applicable.
11. Create publication record.
12. Publish content.
13. Generate permitted content references.
14. Make content available to eligible audiences.
15. Update creator profile surfaces.
16. Notify eligible followers or participants.
17. Send eligible events to Pik Pulse.
18. Record publication outcome.
19. Handle failures and retry conditions.
23.3 Publishing failure handling
- Invalid audience.
- Account restriction.
- Media processing failure.
- Storage failure.
- Duplicate request.
- Network interruption.
- Scheduling failure.
- Policy rejection.
- Deleted account.
- Changed privacy setting.
- Revoked media permission.
23.4 Publication acceptance criteria
- A publication request cannot bypass content validation.
- The system does not report success before confirmation.
- Failed publication preserves recoverable content.
- Duplicate requests do not create duplicate posts.
- Publication respects current account and audience permissions.
- Content becomes visible only through authorised surfaces.
- Notifications are generated only for eligible recipients.
- Feed indexing does not override privacy or moderation restrictions.
24. Content lifecycle and cross-surface behaviour
Social content may appear in multiple surfaces. A single authoritative content record must govern its lifecycle and permissions.
24.1 Content lifecycle stages
Stage	Description
Creation	User begins content creation
Draft	Content remains unpublished
Validation	Content and permissions are checked
Upload	Media is transmitted
Processing	Media is prepared for presentation
Publication	Content becomes available
Distribution	Content appears on eligible surfaces
Interaction	Users react, comment, save or share
Editing	Author changes eligible content
Restriction	Access or interaction is limited
Archiving	Content is removed from ordinary presentation but retained under policy
Expiry	Time-limited content expires
Removal	Content is made unavailable through moderation or another authorised action
Deletion	Content deletion lifecycle is applied
24.2 Cross-surface content consistency
Original content	Possible surfaces	Required rule
Post	Profile, feed, community	Same audience restrictions
Image	Post, profile, shared reference	Same media permissions
Video	Feed, profile, reels where supported	Original access rules remain authoritative
Story	Story tray, viewer, archive	Expiry and audience remain authoritative
Reel	Reels feed, profile, share reference	Same content and moderation state
Comment	Post, notification, reply context	Access follows parent content
Community post	Community feed, notifications	Membership and content permissions apply
24.3 Removal propagation
When content is deleted, restricted or removed:
- Feed entries must update.
- Profile entries must update.
- Community surfaces must update.
- Search results must update.
- Shared references must revalidate access.
- Notifications must not expose deleted content.
- Cached content must follow approved expiry and deletion rules.
- Saved references must show an unavailable state where appropriate.
Part H — Data, permissions and system responsibilities
25. Logical data entity catalogue
This is a conceptual data inventory, not a final database schema.
25.1 Feed entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-001	SocialFeed	Feed configuration and identity
PIK-DAT-SOC-002	FeedItem	Content reference in a feed
PIK-DAT-SOC-003	FeedPreference	User feed settings
PIK-DAT-SOC-004	FeedFeedback	Explicit feed feedback
PIK-DAT-SOC-005	FeedSession	Feed browsing session
PIK-DAT-SOC-006	ContentRecommendationReference	Reference to an approved ranking result
25.2 Content entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-007	SocialPost	Post identity and metadata
PIK-DAT-SOC-008	PostContent	Text and structured post content
PIK-DAT-SOC-009	PostAudience	Post visibility configuration
PIK-DAT-SOC-010	PostTag	Tagged account reference
PIK-DAT-SOC-011	PostLocationReference	Optional place reference
PIK-DAT-SOC-012	PostEditRecord	Permitted edit history
PIK-DAT-SOC-013	PostPublication	Publication state
PIK-DAT-SOC-014	PostArchive	Archive reference
PIK-DAT-SOC-015	PostPin	Profile pin reference
25.3 Media entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-016	SocialMediaAsset	Media identity
PIK-DAT-SOC-017	ImageAssetReference	Image reference
PIK-DAT-SOC-018	VideoAssetReference	Video reference
PIK-DAT-SOC-019	MediaProcessingJob	Processing state
PIK-DAT-SOC-020	MediaUploadRecord	Upload lifecycle
PIK-DAT-SOC-021	MediaCaption	Caption information
PIK-DAT-SOC-022	MediaSubtitle	Subtitle information
PIK-DAT-SOC-023	MediaAccessibilityDescription	Accessibility description
PIK-DAT-SOC-024	MediaAudioReference	Approved audio reference
25.4 Stories and reels
Entity ID	Entity	Purpose
PIK-DAT-SOC-025	SocialStory	Story identity
PIK-DAT-SOC-026	StoryAudience	Story visibility
PIK-DAT-SOC-027	StoryViewEvent	Permitted view record
PIK-DAT-SOC-028	StoryArchiveReference	Archived story reference
PIK-DAT-SOC-029	ShortVideo	Reel or short-video identity
PIK-DAT-SOC-030	VideoClipSequence	Clip ordering
PIK-DAT-SOC-031	VideoCoverReference	Cover selection
25.5 Interaction entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-032	SocialComment	Comment identity
PIK-DAT-SOC-033	CommentReply	Comment relationship
PIK-DAT-SOC-034	ContentReaction	Reaction record
PIK-DAT-SOC-035	ContentLike	Like record
PIK-DAT-SOC-036	ContentShare	Share reference
PIK-DAT-SOC-037	SavedContent	Saved item reference
PIK-DAT-SOC-038	SavedCollection	User collection
PIK-DAT-SOC-039	ContentInteractionSetting	Interaction permissions
25.6 Social relationship entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-040	SocialFollow	Follow relationship
PIK-DAT-SOC-041	FollowRequest	Private-account request
PIK-DAT-SOC-042	SocialMute	Mute relationship
PIK-DAT-SOC-043	SocialBlockReference	Reference to Trust block state
PIK-DAT-SOC-044	ProfileSocialSetting	Social profile preferences
25.7 Creator entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-045	CreatorProfile	Creator-facing configuration
PIK-DAT-SOC-046	CreatorContentSchedule	Scheduled publication
PIK-DAT-SOC-047	CreatorDashboardPreference	Dashboard settings
PIK-DAT-SOC-048	CreatorAnalyticsAggregate	Permitted aggregate analytics
PIK-DAT-SOC-049	CreatorProgrammeReference	Optional programme membership
25.8 Community entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-050	Community	Community identity
PIK-DAT-SOC-051	CommunityProfile	Community description and presentation
PIK-DAT-SOC-052	CommunityMembership	Membership record
PIK-DAT-SOC-053	CommunityRole	Role definition
PIK-DAT-SOC-054	CommunityPermission	Permission assignment
PIK-DAT-SOC-055	CommunityInvitation	Invitation record
PIK-DAT-SOC-056	CommunityRule	Community rules
PIK-DAT-SOC-057	CommunityDiscussion	Discussion record
PIK-DAT-SOC-058	CommunitySetting	Community configuration
25.9 Privacy and moderation entities
Entity ID	Entity	Purpose
PIK-DAT-SOC-059	ContentPrivacySetting	Content-specific privacy
PIK-DAT-SOC-060	ContentRestriction	Restricted-access reference
PIK-DAT-SOC-061	ContentReportReference	Trust report reference
PIK-DAT-SOC-062	ModerationActionReference	Moderation result
PIK-DAT-SOC-063	ContentAppealReference	Appeal reference
PIK-DAT-SOC-064	SocialAuditEvent	Important social events
PIK-DAT-SOC-065	ContentRetentionRecord	Content retention state
25.10 Data sensitivity classification
Data	Proposed classification	Primary concern
Public post	Personal content	Redistribution and context
Private post	Highly sensitive personal content	Audience enforcement
Private story	Highly sensitive personal content	Short-lived visibility
Directly uploaded images	Depends on content	Media access and metadata
Video and audio	Highly sensitive depending on content	Consent and redistribution
Comments	Personal content	Harassment and privacy
Reactions	Personal interaction data	Misinterpretation
Saved collections	Personal data	Sensitive-interest inference
Follower graph	Personal relationship data	Unauthorised exposure
Private community membership	Sensitive contextual information	Membership confidentiality
Creator analytics	Personal or aggregate data	Identification risk
Moderation reports	Highly sensitive	Reporter and evidence confidentiality
Drafts	Private unpublished content	Accidental publication
Location references	Potentially sensitive	Physical safety
Recommendation feedback	Personal preference data	Profiling and misuse
26. Permission and access-control matrix
26.1 Post permissions
Action	Author	Eligible audience	Moderator
Create post	Yes	No	No
Edit own post	Yes	No	Only under approved workflow
Delete own post	Yes	No	Where authorised
View post	Yes	If audience permits	Only where authorised
Comment	If enabled	If permitted	Not by virtue of role
React	If enabled	If permitted	Not by virtue of role
Share	If enabled	If permitted	Not by virtue of role
Report	Yes	Yes	Yes
Restrict content	No, except own settings	No	According to Trust authority
26.2 Community permissions
Action	Owner	Admin	Moderator	Member
View community	Yes	Yes	Yes	Yes
Edit description	Yes	Delegated	No	No
Change visibility	Yes	Delegated	No	No
Manage membership	Yes	Yes	Limited	No
Publish content	Yes	Yes	Yes	If permitted
Remove own content	Yes	Yes	Yes	Yes
Moderate other content	Yes	Yes	Yes, within scope	No
Change roles	Yes	Delegated	No	No
Close community	Yes	Delegated if approved	No	No
Submit report	Yes	Yes	Yes	Yes
26.3 Social access-control rules
- Every content request must evaluate current audience permissions.
- Feed visibility must not be treated as a substitute for authorisation.
- A valid content URL must not imply permission to view.
- Notifications must not disclose content beyond the recipient's permission.
- Search results must respect visibility restrictions.
- Moderators must receive only the access necessary for their assigned responsibilities.
- Social must use the authoritative Connect state for mutual-connection permissions.
- Social must use the authoritative Pik Trust state for block and account restrictions.
- Community roles cannot override platform-level access restrictions.
27. Logical system functions
Function ID	System function	Responsibility
PIK-SOC-SYS-001	Content creation	Initialise eligible content
PIK-SOC-SYS-002	Content validation	Validate content structure
PIK-SOC-SYS-003	Audience evaluation	Validate content audience
PIK-SOC-SYS-004	Publication management	Publish eligible content
PIK-SOC-SYS-005	Content retrieval	Retrieve eligible content
PIK-SOC-SYS-006	Feed assembly	Assemble feed items
PIK-SOC-SYS-007	Ranking integration	Obtain ranking results
PIK-SOC-SYS-008	Content indexing	Index eligible content
PIK-SOC-SYS-009	Media upload	Manage media transfer
PIK-SOC-SYS-010	Media processing	Process supported media
PIK-SOC-SYS-011	Media access control	Enforce media permissions
PIK-SOC-SYS-012	Story expiry	Apply expiry policy
PIK-SOC-SYS-013	Video playback delivery	Deliver video content
PIK-SOC-SYS-014	Comment management	Manage comments
PIK-SOC-SYS-015	Reaction processing	Process reactions
PIK-SOC-SYS-016	Share management	Manage content shares
PIK-SOC-SYS-017	Save management	Manage saved references
PIK-SOC-SYS-018	Follow management	Manage social following
PIK-SOC-SYS-019	Profile presentation	Assemble social profile
PIK-SOC-SYS-020	Creator scheduling	Manage scheduled publication
PIK-SOC-SYS-021	Community membership	Manage community membership
PIK-SOC-SYS-022	Community permissions	Enforce community roles
PIK-SOC-SYS-023	Content moderation handoff	Route reports and apply Trust outcomes
PIK-SOC-SYS-024	Content deletion propagation	Propagate lifecycle changes
PIK-SOC-SYS-025	Notification eligibility	Determine eligible notifications
PIK-SOC-SYS-026	Content analytics aggregation	Generate permitted aggregates
PIK-SOC-SYS-027	Privacy-setting enforcement	Apply current privacy rules
PIK-SOC-SYS-028	Social audit processing	Record approved audit events
28. Candidate event catalogue
Event ID	Event	Trigger
PIK-SOC-EVT-001	PostCreated	Draft created
PIK-SOC-EVT-002	PostPublished	Publication confirmed
PIK-SOC-EVT-003	PostEdited	Post edited
PIK-SOC-EVT-004	PostDeleted	Post deletion applied
PIK-SOC-EVT-005	PostArchived	Post archived
PIK-SOC-EVT-006	MediaSelected	Media selected
PIK-SOC-EVT-007	MediaUploaded	Media upload completed
PIK-SOC-EVT-008	MediaProcessingCompleted	Processing completed
PIK-SOC-EVT-009	StoryPublished	Story published
PIK-SOC-EVT-010	StoryExpired	Story expired
PIK-SOC-EVT-011	StoryDeleted	Story deleted
PIK-SOC-EVT-012	ReelPublished	Reel published
PIK-SOC-EVT-013	CommentCreated	Comment published
PIK-SOC-EVT-014	CommentDeleted	Comment deleted
PIK-SOC-EVT-015	ContentLiked	Like submitted
PIK-SOC-EVT-016	ContentReacted	Reaction submitted
PIK-SOC-EVT-017	ContentShared	Content shared
PIK-SOC-EVT-018	ContentSaved	Content saved
PIK-SOC-EVT-019	ContentUnsaved	Saved reference removed
PIK-SOC-EVT-020	UserFollowed	Follow created
PIK-SOC-EVT-021	UserUnfollowed	Follow ended
PIK-SOC-EVT-022	FollowRequestCreated	Private follow requested
PIK-SOC-EVT-023	CommunityCreated	Community created
PIK-SOC-EVT-024	CommunityJoined	Membership created
PIK-SOC-EVT-025	CommunityLeft	Membership ended
PIK-SOC-EVT-026	CommunityPostCreated	Community post published
PIK-SOC-EVT-027	CommunityRoleChanged	Role changed
PIK-SOC-EVT-028	ContentReported	Report submitted
PIK-SOC-EVT-029	ContentRestricted	Restriction applied
PIK-SOC-EVT-030	ContentRestored	Restriction lifted
PIK-SOC-EVT-031	CreatorScheduleCreated	Publication scheduled
PIK-SOC-EVT-032	CreatorScheduleExecuted	Scheduled publication executed
Events are proposed logical contracts. Their final schemas and delivery guarantees belong to Stage 5 technical architecture.
29. Social workflow catalogue
Workflow ID	Workflow	Main stages
PIK-SOC-WF-001	Open Social Feed	Retrieve preferences → retrieve content → display
PIK-SOC-WF-002	Refresh Feed	Request → validate → update
PIK-SOC-WF-003	Create Post	Compose → preview → validate → publish
PIK-SOC-WF-004	Edit Post	Select → modify → validate → update
PIK-SOC-WF-005	Delete Post	Select → confirm → delete
PIK-SOC-WF-006	Publish Image	Select → edit → upload → publish
PIK-SOC-WF-007	Publish Video	Select → process → preview → publish
PIK-SOC-WF-008	Publish Story	Create → audience → publish → expire
PIK-SOC-WF-009	View Story	Retrieve → validate → display
PIK-SOC-WF-010	Publish Reel	Record/select → edit → process → publish
PIK-SOC-WF-011	Comment	Compose → validate → publish
PIK-SOC-WF-012	Reply to Comment	Select → compose → publish
PIK-SOC-WF-013	React to Content	Select → submit → update
PIK-SOC-WF-014	Share Content	Select → destination → validate → share
PIK-SOC-WF-015	Save Content	Select → collection → save
PIK-SOC-WF-016	View Social Profile	Retrieve → validate → display
PIK-SOC-WF-017	Follow Account	Select → validate → follow/request
PIK-SOC-WF-018	Unfollow Account	Select → confirm where needed → update
PIK-SOC-WF-019	Create Community	Configure → validate → create
PIK-SOC-WF-020	Join Community	Discover → request/join → validate
PIK-SOC-WF-021	Leave Community	Select → confirm → end membership
PIK-SOC-WF-022	Moderate Community	Review → decide → enforce
PIK-SOC-WF-023	Schedule Post	Compose → schedule → revalidate → publish
PIK-SOC-WF-024	Report Content	Select → report → route to Trust
PIK-SOC-WF-025	Change Content Audience	Select → validate → apply
PIK-SOC-WF-026	Delete Account Content	Request → identify content → apply lifecycle
PIK-SOC-WF-027	Manage Creator Dashboard	Retrieve → filter → inspect analytics
PIK-SOC-WF-028	Hide Recommended Content	Select → apply feedback → update feed
Part I — Dependencies, edge cases and acceptance
30. Cross-pillar dependency matrix
Social capability	Primary dependency	Supporting pillar
Social profile	Identity and profile records	Discover
Feed content	Follow graph and content permissions	Connect / Pik Trust
Recommended feed	Ranking and recommendation services	Pik Pulse
Posts	Media and account services	Shared Platform
Images	Media storage and processing	Shared Platform
Videos	Media processing and delivery	Shared Platform
Stories	Notification and expiry services	Shared Platform
Reels	Recommendation and video infrastructure	Pik Pulse / Shared Platform
Comments	Identity, permissions and moderation	Pik Trust
Reactions	Content interaction service	Shared Platform
Shares	Chat and external share mechanisms	Chat
Saved content	User data and content references	Shared Platform
Following	Social relationship records	Shared Platform
Mutual connections	Connection state	Connect
Creator tools	Content analytics and scheduling	Pik Pulse / Shared Platform
Communities	Group identity and membership	Shared Platform
Community chat	Conversation management	Chat
Community events	Activity and event records	Explore
Content moderation	Safety decisions	Pik Trust
AI creation support	User-authorised AI assistance	Pik AI
Social notifications	Notification service	Shared Platform
Accessibility	Common accessibility services	Shared Platform
Media deletion	Storage and retention rules	Shared Platform / Pik Trust
30.1 Important interaction rules
Social and Discover
- Discover owns core user identity and profile information.
- Social displays permitted identity information.
- Social must not create competing verification or identity records.
Social and Connect
- Social following is one-way.
- Connect mutual connections are separate.
- A follow action must not create a friendship or dating relationship.
Social and Chat
- Sharing a post to Chat creates a permitted reference or share action.
- Chat owns the subsequent private message.
- Social content permissions continue to apply to the shared reference.
Social and Explore
- A post may reference a place, event or activity.
- Explore owns place and activity discovery.
- Social does not become a restaurant-booking, ticketing or travel-booking service merely because a post references one.
Social and Pik AI
- AI can help with writing or media organisation.
- The user remains the author and publisher.
- AI must not publish without user approval.
Social and Pik Pulse
- Pik Pulse provides recommendation services.
- Social provides eligible content and presentation surfaces.
- Pik Pulse cannot override access permissions or Trust restrictions.
Social and Pik Trust
- Social provides reporting and enforcement interfaces.
- Pik Trust owns moderation policy and enforcement decisions.
- Social must apply Trust outcomes across all relevant content surfaces.
31. Edge-case and failure catalogue
31.1 Feed and content
ID	Scenario	Required behaviour
PIK-SOC-EDGE-001	Feed has no eligible content	Display useful empty state
PIK-SOC-EDGE-002	Feed refresh returns duplicates	Deduplicate items
PIK-SOC-EDGE-003	Followed account becomes private	Revalidate access
PIK-SOC-EDGE-004	User blocks content creator	Apply restrictions across feed
PIK-SOC-EDGE-005	Post is deleted during viewing	Remove or display unavailable state
PIK-SOC-EDGE-006	Ranking service unavailable	Use approved fallback behaviour
PIK-SOC-EDGE-007	Recommendation violates user filter	Exclude content
PIK-SOC-EDGE-008	Feed contains stale content reference	Revalidate before display
PIK-SOC-EDGE-009	Account is suspended	Apply account restrictions
PIK-SOC-EDGE-010	Content is removed after being shared	Revalidate shared references
31.2 Publishing and media
ID	Scenario	Required behaviour
PIK-SOC-EDGE-011	Post submission interrupted	Preserve draft and reconcile
PIK-SOC-EDGE-012	Duplicate publish request	Prevent duplicate publication
PIK-SOC-EDGE-013	Media upload interrupted	Recover or retry safely
PIK-SOC-EDGE-014	Media processing fails	Report failure and preserve recoverable content
PIK-SOC-EDGE-015	Media format unsupported	Reject with explanation
PIK-SOC-EDGE-016	User revokes camera permission	Stop capture and preserve available work
PIK-SOC-EDGE-017	User removes selected media	Handle unavailable source
PIK-SOC-EDGE-018	Audience changes during publishing	Revalidate before publication
PIK-SOC-EDGE-019	Account restricted during scheduled publishing	Prevent ineligible publication
PIK-SOC-EDGE-020	External audio becomes unavailable	Handle licensing restriction
31.3 Stories and reels
ID	Scenario	Required behaviour
PIK-SOC-EDGE-021	Story expires while being viewed	End or refresh viewing state
PIK-SOC-EDGE-022	Story is deleted during viewing	Stop further access
PIK-SOC-EDGE-023	Story audience changes	Revalidate access
PIK-SOC-EDGE-024	Story archive fails	Report and apply retention policy
PIK-SOC-EDGE-025	Reel processing fails	Preserve recoverable draft
PIK-SOC-EDGE-026	Reel contains unavailable audio	Apply audio availability rules
PIK-SOC-EDGE-027	Autoplay is disabled	Respect preference
PIK-SOC-EDGE-028	Reel is removed while in recommendation queue	Exclude on retrieval
PIK-SOC-EDGE-029	User reports active video	Route to Trust
PIK-SOC-EDGE-030	Video playback is interrupted	Offer safe retry
31.4 Comments and interactions
ID	Scenario	Required behaviour
PIK-SOC-EDGE-031	Parent post is deleted	Apply comment lifecycle policy
PIK-SOC-EDGE-032	Comment is removed while open	Refresh or display unavailable state
PIK-SOC-EDGE-033	User submits comment repeatedly	Prevent unintended duplicates
PIK-SOC-EDGE-034	User is blocked by content owner	Enforce interaction restriction
PIK-SOC-EDGE-035	Reaction submission fails	Reconcile displayed state
PIK-SOC-EDGE-036	User changes reaction rapidly	Preserve authoritative final state
PIK-SOC-EDGE-037	Comment thread is restricted	Apply thread permissions
PIK-SOC-EDGE-038	Mentioned account is unavailable	Display appropriate mention state
31.5 Followers and communities
ID	Scenario	Required behaviour
PIK-SOC-EDGE-039	Private-account request is repeated	Prevent duplicate requests
PIK-SOC-EDGE-040	Follow request is cancelled while pending	Reconcile state
PIK-SOC-EDGE-041	Account becomes blocked	Apply restrictions across Social
PIK-SOC-EDGE-042	Community owner deletes account	Apply ownership succession policy
PIK-SOC-EDGE-043	Community has no active moderators	Escalate or restrict administration
PIK-SOC-EDGE-044	Member is removed during a session	Revoke applicable access
PIK-SOC-EDGE-045	Community changes visibility	Revalidate all members and content
PIK-SOC-EDGE-046	Two admins change the same setting	Resolve conflicting updates
PIK-SOC-EDGE-047	Community is removed by Trust	Restrict access and apply lifecycle
PIK-SOC-EDGE-048	Member leaves while viewing content	Apply current membership state
31.6 Privacy and moderation
ID	Scenario	Required behaviour
PIK-SOC-EDGE-049	Private post URL is shared	Deny unauthorised access
PIK-SOC-EDGE-050	Saved post is deleted	Display unavailable reference
PIK-SOC-EDGE-051	User reports content then deletes account	Apply report-retention rules
PIK-SOC-EDGE-052	Moderator loses authorisation	Revoke moderation capability
PIK-SOC-EDGE-053	Appeal reverses moderation action	Apply approved restoration workflow
PIK-SOC-EDGE-054	Cached content remains after restriction	Apply cache invalidation policy
PIK-SOC-EDGE-055	Notification arrives after content deletion	Avoid exposing deleted content
PIK-SOC-EDGE-056	User attempts to bypass block via community	Apply cross-pillar Trust restrictions
32. Non-functional requirements
ID	Requirement	Expected outcome
PIK-SOC-NFR-001	Feed reliability	Feed content loads consistently
PIK-SOC-NFR-002	Publishing reliability	Content is not silently lost
PIK-SOC-NFR-003	Media performance	Supported media loads within approved targets
PIK-SOC-NFR-004	Media scalability	Media delivery supports growth
PIK-SOC-NFR-005	Privacy	Content visibility follows current permissions
PIK-SOC-NFR-006	Security	Content and account operations are authorised
PIK-SOC-NFR-007	Moderation integration	Restrictions propagate consistently
PIK-SOC-NFR-008	Accessibility	Core content workflows are accessible
PIK-SOC-NFR-009	Localisation	Content and controls support approved languages
PIK-SOC-NFR-010	Recommendation transparency	Ranking behaviour is explainable at an appropriate level
PIK-SOC-NFR-011	Deletion consistency	Content deletion propagates correctly
PIK-SOC-NFR-012	Auditability	Important moderation and privacy actions are traceable
PIK-SOC-NFR-013	Availability	Core Social surfaces degrade safely
PIK-SOC-NFR-014	Maintainability	Content types share reusable services
PIK-SOC-NFR-015	Data minimisation	Only necessary information is retained
PIK-SOC-NFR-016	Resilience	Upload and publication failures are recoverable
PIK-SOC-NFR-017	Interoperability	Supported devices display content consistently
PIK-SOC-NFR-018	User control	Feed and content preferences remain enforceable
32.1 Performance dimensions to specify later
- Feed initial load.
- Feed refresh.
- Post publication.
- Image upload.
- Video upload.
- Video processing.
- Story loading.
- Reel playback startup.
- Comment retrieval.
- Reaction submission.
- Profile loading.
- Community discovery.
- Community membership updates.
- Search and indexing.
- Content deletion propagation.
No numerical targets are approved in this report. They should be established during technical architecture and performance testing.
32.2 Security and privacy dimensions
- Content authorisation.
- Media access control.
- Account authentication.
- Session management.
- Secure media storage.
- Upload validation.
- Abuse prevention.
- Report confidentiality.
- Moderator access control.
- Retention and deletion.
- Private-profile enforcement.
- External share restrictions.
- Link access validation.
- Privacy-setting change propagation.
33. Acceptance criteria framework
33.1 Core Social acceptance
Capability	Minimum acceptance condition
Feed	Displays only eligible content
Posts	Users can create, preview, publish and manage posts
Images	Supported images can be uploaded and displayed
Videos	Supported videos can be processed and played
Stories	Stories respect audience and expiry rules
Reels	Short-form content respects playback and recommendation controls
Comments	Eligible users can comment and reply
Reactions	Interactions are correctly recorded
Shares	Shared references respect original permissions
Saves	Saved items remain private by default
Profiles	Social content respects profile visibility
Following	Follow relationships remain distinct from connections
Creator tools	Analytics respect privacy and aggregation rules
Communities	Membership and roles control access
Privacy	Audience selection is enforced
Moderation	Trust decisions propagate to all relevant surfaces
Media creation	User can preview and control content before publication
Publishing	Failed publication does not silently lose content
33.2 Detailed acceptance example: publishing a private post
A private post is considered successfully published only when:
1. The user is authenticated.
2. The account is eligible to publish.
3. The post content is validated.
4. All attached media is eligible.
5. The audience is explicitly selected.
6. The audience configuration is stored.
7. Applicable content and safety checks are completed.
8. The post is published.
9. The post is visible to the author.
10. Only authorised viewers can retrieve it.
11. Feed and profile surfaces enforce the same permissions.
12. Notifications do not expose the content to unauthorised users.
13. Shared links do not bypass the audience restriction.
33.3 Detailed acceptance example: joining a private community
1. The user opens the community.
2. The system validates that the community is available.
3. The user sees the joining requirements.
4. The user submits a membership request.
5. The request is stored.
6. An authorised administrator reviews it.
7. The administrator approves or declines.
8. If approved, membership is created.
9. The member receives the appropriate role.
10. Eligible community content becomes accessible.
11. Community notifications respect the user's preferences.
12. If membership ends, access is revoked.
Part J — Priorities, decisions and completion audit
34. Provisional feature priorities
Priorities are proposed for planning. They are not an approved MVP or release commitment.
Priority	Social capabilities	Rationale
P0 — Foundational candidate	Basic feed, posts, image publishing, profiles, likes, comments, following, audience controls, reporting integration	Establishes the core social experience
P1 — High-value expansion	Video publishing, stories, sharing, saves, replies, reactions, communities, content organisation, creator basics	Expands social expression and participation
P2 — Advanced experience	Reels, creator dashboards, scheduling, advanced community management, profile highlights, recommendation controls	Adds advanced content and community experiences
P3 — Research-dependent expansion	Advanced creator programmes, collaborative content, sophisticated creator analytics, paid content, monetisation	Requires commercial and operational validation
PX — Prohibited interpretations	Emotional scoring, covert surveillance, manipulative ranking, sensitive-trait profiling, engagement exploitation	Conflicts with Pik's product principles
34.1 Recommended sequencing
1. Content identity and permissions.
2. Post creation and publication.
3. Basic feed.
4. Social profiles and following.
5. Likes, reactions and comments.
6. Image uploads and media handling.
7. Sharing and saved content.
8. Privacy and moderation integration.
9. Video publishing.
10. Stories.
11. Communities and community permissions.
12. Reels and recommendation integration.
13. Creator tools and analytics.
14. Advanced content creation.
15. Commercial creator capabilities, if approved.
The dependency order matters more than feature count. Publishing, permissions, moderation and deletion must be dependable before expanding into more complex content formats.
35. Proposed decisions for Prompt 15
Decision ID	Proposed decision	Reason	Status
P15-D01	Social Feed should distinguish following content from recommended content	Transparency	Pending
P15-D02	Feed controls must include user-directed preferences	Autonomy	Pending
P15-D03	Pik Pulse owns ranking services, while Social owns feed presentation	Clear architecture	Pending
P15-D04	Feed ranking must not override access or Trust restrictions	Safety	Pending
P15-D05	Social posts should support text and approved media attachments	Core expression	Pending
P15-D06	Post audience must be selected or clearly inherited before publishing	Privacy	Pending
P15-D07	Location references must be optional	Physical privacy	Pending
P15-D08	Editing and deletion must have distinct lifecycle semantics	Data consistency	Pending
P15-D09	Image and video content should use shared media infrastructure	Reusability	Pending
P15-D10	Stories should have independently configurable expiry and audience controls	Content lifecycle	Pending
P15-D11	Reels should be treated as a distinct short-form content experience	Product clarity	Pending
P15-D12	Comments should support replies and owner-controlled restrictions	Interaction quality	Pending
P15-D13	Social reactions must not be interpreted as emotional or relationship evidence	Ethical integrity	Pending
P15-D14	Content sharing must preserve original access restrictions	Privacy	Pending
P15-D15	Saved content should be private by default	Privacy	Pending
P15-D16	Social profile presentation should reuse Discover's authoritative profile information	Data consistency	Pending
P15-D17	Following must remain separate from mutual connections	Product clarity	Pending
P15-D18	Creator analytics should use approved aggregate information	Privacy	Pending
P15-D19	Creator monetisation should be a separate approval decision	Commercial governance	Pending
P15-D20	Communities should support public and restricted membership models	Community flexibility	Pending
P15-D21	Community roles must have bounded permissions	Abuse prevention	Pending
P15-D22	Community messaging should use Chat infrastructure	Avoid duplication	Pending
P15-D23	Content privacy must be checked at access time	Security	Pending
P15-D24	All Social content types must support reporting	Safety	Pending
P15-D25	Pik Trust owns moderation policy and enforcement	Governance	Pending
P15-D26	Media creation should use a reusable publishing pipeline	Maintainability	Pending
P15-D27	AI content assistance must require user initiation and approval	User authorship	Pending
P15-D28	Scheduled content must be revalidated before publication	Safety and permissions	Pending
P15-D29	Sponsored content requires separate commercial and privacy approval	Transparency	Pending
P15-D30	Content deletion and restriction must propagate across all Social surfaces	Consistency	Pending
36. Research gaps and specialist review
Gap ID	Research question	Why it matters	Next action
P15-G01	Which feed types should be available initially?	Product scope	User research
P15-G02	Should the default feed be chronological, recommended or user-selectable?	User experience	Prototype testing
P15-G03	Which ranking signals produce useful discovery without intrusive profiling?	Recommendation governance	Pik Pulse research
P15-G04	What level of recommendation explanation is useful?	Transparency	UX research
P15-G05	Which post formats are necessary for the initial release?	Complexity	Product validation
P15-G06	What image and video file limits are appropriate?	Performance and cost	Engineering analysis
P15-G07	Which image-editing features are necessary?	Creation scope	User research
P15-G08	What video duration limits are appropriate?	Infrastructure and usability	Product research
P15-G09	What story expiry period should be the default?	User expectations	Product validation
P15-G10	Should story archives be enabled by default?	Privacy	Product decision
P15-G11	Which reels creation tools are essential?	Scope	Prototype testing
P15-G12	Which comment sorting model is most useful?	Interaction quality	UX research
P15-G13	Which reaction types should Pik support?	Product identity	User research
P15-G14	Should post sharing allow external links by default?	Privacy and safety	Governance review
P15-G15	Should users be able to create shared saved collections?	Collaboration	Product research
P15-G16	Which profile fields should Social display separately from Discover?	Data consistency	Architecture review
P15-G17	Should follower lists be publicly visible by default?	Privacy	User research
P15-G18	What creator analytics are genuinely useful?	Creator value	Creator research
P15-G19	Should creators have scheduled publishing at initial release?	Product scope	Prioritisation
P15-G20	What community discovery and joining rules should be supported?	Community safety	User research
P15-G21	What is the appropriate community administrator permission model?	Abuse prevention	Trust review
P15-G22	What group sizes should be supported?	Infrastructure and moderation	Engineering research
P15-G23	What content moderation automation is appropriate?	Safety	Trust and AI evaluation
P15-G24	Which moderation decisions require human review?	Fairness	Trust governance
P15-G25	What content retention rules apply to deleted media?	Privacy and law	Legal review
P15-G26	What external music licensing arrangements are feasible?	Rights management	Legal and commercial review
P15-G27	What are the infrastructure costs of video and short-form content?	Commercial viability	Infrastructure modelling
P15-G28	Which accessibility standards and media caption requirements apply?	Accessibility	Specialist audit
P15-G29	What age-appropriate Social controls are required?	Child safety	Legal and Trust review
P15-G30	Which creator monetisation models are viable without compromising user trust?	Commercial model	Business research
37. Social feature completeness audit
Required subject from Prompt 15	Coverage
Feeds	Covered
Posts	Covered
Images	Covered
Videos	Covered
Stories	Covered
Reels	Covered
Comments	Covered
Reactions	Covered
Likes	Covered
Shares	Covered
Saves	Covered
Profiles	Covered
Followers	Covered
Following	Covered
Creators	Covered
Groups	Covered
Communities	Covered
Content controls	Covered
Audience controls	Covered
Moderation	Covered
Reporting	Covered
Media creation	Covered
Publishing	Covered
Content lifecycle	Covered
Ranking inputs	Covered
User interactions	Covered
State transitions	Covered
Permissions	Covered
Dependencies	Covered
Failure cases	Covered
38. Prompt 15 final assessment
Prompt 15 complete
Report: Social Complete Decomposition

Deliverables
- 18 proposed Social modules.
- Feed architecture and ranking integration.
- Post creation, editing and publishing.
- Image and video content.
- Stories and expiry.
- Reels and short-form video.
- Comments, replies and reactions.
- Likes, shares and saved content.
- Social profiles.
- Followers and following.
- Creator tools and analytics.
- Groups and communities.
- Community membership and role permissions.
- Content privacy and audience controls.
- Moderation and reporting integration.
- Media creation and publishing pipeline.
- Content lifecycle and removal propagation.
- Logical data entities.
- Permissions and system functions.
- Event and workflow catalogues.
- Cross-pillar dependencies.
- Failure and edge-case catalogue.
- Non-functional requirements.
- Acceptance criteria.
- Provisional priorities.
- Proposed decisions and research gaps.
Decomposition: COMPLETED

Product approval: PENDING OWNER REVIEW

Moderation and privacy review: REQUIRED

Technical feasibility: REQUIRES STAGE 5

Architecture: NOT STARTED

Application development: NOT AUTHORISED
39. Final architectural conclusion
The Social pillar should operate as Pik's content-expression and community-participation layer.

Its central architectural requirement is to maintain one consistent content lifecycle across feeds, profiles, stories, reels, communities, search, notifications and shared references.

Three distinctions are especially important:
1. Content visibility is not content ownership. A user seeing a post does not acquire the right to redistribute it.
2. Social following is not a mutual human connection. Following, liking, viewing and commenting must not automatically change Connect relationship states.
3. Recommendation is not permission. Pik Pulse may identify relevant content, but Social and Pik Trust must enforce current access and safety rules.
Social should make it easier to express, share and discover experiences while keeping content ownership, privacy, audience choice and participation under user control.
Next — Prompt 16: Explore and Grow Complete Decomposition
The next report will cover:
- Place discovery.
- Restaurants and cafés.
- Activities and dates.
- Events and travel.
- Festivals and cultural experiences.
- Outfit coordination.
- Shared plans and scheduling.
- Bucket lists.
- Self-development.
- Grooming and hygiene.
- Fitness and learning.
- Personal routines.
- Promises and reminders.
- Challenges and games.
- Memories and shared goals.
- Recommendation criteria, data, workflows and external dependencies.
Stage 2 progress: 5 of 10 prompts complete.

next
Worked for 5m 41s
Stage 2 — Complete Feature Decomposition
