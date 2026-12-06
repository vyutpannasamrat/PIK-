Stage 1 — Prompt 08: Complete product ecosystem and end-to-end lifecycle
Product strategy and lifecycle architecture · Version 0.1

Objective: Map the complete Pik user lifecycle from initial discovery of the product through installation, registration, onboarding, profile creation, verification, exploration, connection, messaging, social participation, shared activities, relationship progression, retention, inactivity, reactivation and account deletion. Cover individual, friendship, dating, group and community journeys. Identify transitions, dependencies, user choices and abandonment points.
1. Executive overview
Pik should be designed around the complete lifecycle of a user's participation in the platform, not around isolated screens or features.

A user does not necessarily enter Pik to use all ten pillars. One person may join to find friends, another to date, another to discover a gaming community, and another to organise shared activities. Their journeys may overlap, remain separate or change over time.

The product must therefore support:
- Different entry points and user intentions.
- Progressive onboarding rather than forcing every user through every feature.
- Clear movement between discovery, connection and participation.
- Explicit consent at important transitions.
- Independent user control over profile, privacy and visibility.
- Multiple connection types without assuming one must become another.
- Useful experiences even when users do not form a connection.
- Account inactivity, reactivation and deletion without coercion.
1.1 The proposed end-to-end lifecycle
Pik user lifecycle
1. Awareness and discovery
   
   User learns what Pik is and whether it is relevant.
2. Installation and entry
   
   User installs the app and chooses to begin.
3. Registration and account setup
   
   User establishes an account and understands basic controls.
4. Onboarding and intent selection
   
   User chooses what they want from Pik.
5. Profile creation and verification
   
   User creates an appropriate identity and optionally completes relevant verification.
6. Exploration and discovery
   
   User explores people, communities, content and experiences.
7. Connection and participation
   
   User chooses to connect, message, follow, join or participate.
8. Development and shared experiences
   
   Connections may develop through communication, activities and memories.
9. Retention and continued use
   
   User returns because Pik continues to provide useful value.
10. Inactivity, reactivation or exit
    
    User may pause, return, export information or delete the account.
This lifecycle is not a mandatory linear funnel. Users can skip stages, revisit stages, use only selected pillars or leave at any point.
2. Lifecycle architecture and ten-pillar responsibilities
The ten pillars must work together while retaining clear responsibilities.
Pillar	Lifecycle responsibilities
Discover	Profile, preferences, intent selection, search and people discovery
Connect	Connection requests, matching, mutual acceptance and connection progression
Chat	One-to-one and group communication
Social	Posts, stories, feeds, followers, communities and social participation
Explore	Activities, places, events, shared experiences and recommendations
Grow	Personal goals, learning, self-development and individual progress
Pik AI	Optional assistance across selected workflows
Pik Pulse	Personalised discovery and recommendation experiences
Pik Trust	Verification, safety, moderation, privacy and user controls
Shared Platform	Accounts, identity, permissions, notifications, data and common services
2.1 Shared lifecycle principle
A user action in one pillar may create an opportunity in another pillar, but this must not automatically grant permission to use the user's information for every other purpose.

For example:
- Declaring an interest in music may improve music-related discovery.
- It should not automatically reveal private listening activity.
- Joining a community should not automatically make the user's entire profile public.
- Accepting a connection should not automatically establish romantic intent.
-- Sharing a location for one activity should not imply permanent location tracking.
The platform needs explicit, purpose-specific permission boundaries.
3. Lifecycle stage 1 — Awareness and product discovery
counselling-directory.org.uk
Objective
Help prospective users understand Pik before they install it.
3.1 Possible discovery channels
- Google Play Store.
- Official website.
- Search engines.
- Social media content.
- Creator and community recommendations.
- University and campus communities.
- Events and activity partnerships.
- Friends and existing users.
- Referral links.
- Regional and interest-based campaigns.
3.2 What users need to understand
Before installation, users should be able to answer:
1. What is Pik?
2. What can I do on it?
3. Is it for friendship, dating, communities or all of these?
4. Can I use only the parts I want?
5. Who can discover my profile?
6. What safety and privacy controls exist?
7. Does it require access to contacts, location or photos?
8. Can I leave and delete my account?
3.3 Required product assets
- Clear product description.
- Accurate app-store screenshots.
- Product introduction website.
- Privacy policy.
- Terms of service.
- Community guidelines.
- Safety information.
- Explanation of age restrictions.
- Clear explanation of verification limitations.
- Support and contact information.
3.4 Potential abandonment points
Abandonment reason	Required response
User cannot understand the product	Simplify the product description
Product seems too broad	Explain primary use cases
User assumes it is only a dating app	Explain multiple connection intentions
User does not trust the platform	Make privacy and safety information accessible
User cannot see a relevant use case	Show segment-specific examples
User thinks the app is another generic social network	Communicate the connection lifecycle proposition
Success criteria: Prospective users correctly understand Pik's core purpose and the specific value relevant to them.
4. Lifecycle stage 2 — Installation and first launch
Objective
Make the transition from product interest to first use simple and transparent.
4.1 First-launch sequence
1. User installs Pik.
2. User opens Pik.
3. Welcome screen introduces the product.
4. User can view basic product information.
5. User chooses to register, sign in or exit.
6. User receives access to privacy and safety information.
7. The application explains which permissions may be requested later.
4.2 Permission principles
Pik should not request every permission immediately.
Permission	When it may be relevant	User control
Notifications	When user wants alerts	Enable, disable or customise
Location	When using nearby discovery or location-based activities	Precise, approximate or disabled where feasible
Contacts	Only if a clearly explained contact-discovery feature is used	Skip or revoke
Camera	When capturing profile or social media	Grant when needed
Microphone	When recording audio or making calls	Grant when needed
Photos and videos	When uploading media	Select permitted media
Calendar	If calendar integration is introduced	Optional and purpose-specific
A denied permission should not prevent unrelated core functionality.
4.3 Failure cases
- Installation interrupted.
- App cannot connect to the server.
- Registration service unavailable.
- Permission denied.
- User exits onboarding.
- User has an older unsupported application version.
- User loses connectivity during first launch.
The application should preserve recoverable progress without retaining unnecessary data.
5. Lifecycle stage 3 — Registration and account creation
Objective
Create a secure account with the least reasonable friction.
5.1 Proposed registration methods
- Phone number with one-time password.
- Email with verification.
- Supported third-party sign-in, if later approved.
The product should avoid making one method mandatory if a reasonable alternative is available.
5.2 Registration journey
#chatgpt-mermaid-_r_8cq_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8cq_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8cq_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8cq_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8cq_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8cq_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8cq_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8cq_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8cq_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8cq_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cq_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cq_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8cq_ p{margin:0;}#chatgpt-mermaid-_r_8cq_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8cq_ .label text,#chatgpt-mermaid-_r_8cq_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ .node rect,#chatgpt-mermaid-_r_8cq_ .node circle,#chatgpt-mermaid-_r_8cq_ .node ellipse,#chatgpt-mermaid-_r_8cq_ .node polygon,#chatgpt-mermaid-_r_8cq_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ .rough-node .label text,#chatgpt-mermaid-_r_8cq_ .node .label text,#chatgpt-mermaid-_r_8cq_ .image-shape .label,#chatgpt-mermaid-_r_8cq_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8cq_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ .rough-node .label,#chatgpt-mermaid-_r_8cq_ .node .label,#chatgpt-mermaid-_r_8cq_ .image-shape .label,#chatgpt-mermaid-_r_8cq_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8cq_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8cq_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cq_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cq_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8cq_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8cq_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8cq_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8cq_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8cq_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8cq_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cq_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8cq_ .icon-shape,#chatgpt-mermaid-_r_8cq_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8cq_ .icon-shape p,#chatgpt-mermaid-_r_8cq_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8cq_ .icon-shape .label rect,#chatgpt-mermaid-_r_8cq_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8cq_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8cq_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8cq_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8cq_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8cq_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8cq_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8cq_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8cq_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8cq_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cq_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8cq_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cq_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8cq_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8cq_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8cq_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8cq_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ .node rect,#chatgpt-mermaid-_r_8cq_ .node circle,#chatgpt-mermaid-_r_8cq_ .node ellipse,#chatgpt-mermaid-_r_8cq_ .node polygon,#chatgpt-mermaid-_r_8cq_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8cq_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8cq_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8cq_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8cq_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cq_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Open PikChoose sign up or sign inSelect registration methodEnter required detailsVerify email or phoneVerification successful?Create accountRetry or choose recoveryReview essential terms andprivacyContinue to onboardingYesNo
5.3 Account information
Potential minimum information:
- Unique account identifier.
- Email or phone number, depending on registration method.
- Date of birth or appropriate age-eligibility information.
- Authentication credentials or identity-provider reference.
- Account status.
- Essential consent and policy acknowledgement records.
Additional profile information should be collected during profile creation, not indiscriminately during registration.
5.4 Age and eligibility boundaries
Pik should distinguish:
- General platform eligibility.
- Adult-only dating eligibility.
- Access to particular age-restricted features.
- Age assurance and verification requirements.
Dating functionality must be limited to adults. Age checks must not rely solely on a user's selected profile age where stronger assurance is necessary.
5.5 Recovery and duplicate accounts
The registration system should account for:
- Lost phone access.
- Lost email access.
- Forgotten credentials.
- Duplicate registration attempts.
- Suspicious registration patterns.
- Account recovery requests.
- Compromised accounts.
Recovery procedures should not expose private information or make account takeover easier.
6. Lifecycle stage 4 — Onboarding and intent selection
barchart.com
Objective
Understand why the user joined and configure an initial experience without forcing unnecessary disclosures.

This is one of Pik's most important stages because the product supports multiple connection intentions.
6.1 Proposed intent selection
The user should be able to select one or more intentions:
- Friendship.
- Adult dating.
- Casual social connections.
- Interest-based communities.
- Shared activities and experiences.
- International friendships.
- Personal growth and exploration.
These should be separate choices rather than one combined personality label.
6.2 Intent characteristics
Intent	User's selected objective	Relevant product areas
Friendship	Find and develop friendships	Discover, Connect, Chat
Adult dating	Explore consensual adult romantic connections	Discover, Connect, Chat, Trust
Casual social	Meet people for informal interaction	Discover, Social, Explore
Communities	Join interest-based groups	Social, Explore, Chat
Shared experiences	Find people and activities to participate in	Explore, Discover, Chat
International	Connect across countries and cultures	Discover, Chat, Grow
Personal growth	Develop individual interests and goals	Grow, Explore
A user should be allowed to choose multiple intentions, change them later or use Pik without declaring every possible intention.
6.3 Onboarding flow
#chatgpt-mermaid-_r_8cu_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8cu_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8cu_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8cu_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8cu_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8cu_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8cu_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8cu_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8cu_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8cu_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cu_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cu_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8cu_ p{margin:0;}#chatgpt-mermaid-_r_8cu_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8cu_ .label text,#chatgpt-mermaid-_r_8cu_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ .node rect,#chatgpt-mermaid-_r_8cu_ .node circle,#chatgpt-mermaid-_r_8cu_ .node ellipse,#chatgpt-mermaid-_r_8cu_ .node polygon,#chatgpt-mermaid-_r_8cu_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ .rough-node .label text,#chatgpt-mermaid-_r_8cu_ .node .label text,#chatgpt-mermaid-_r_8cu_ .image-shape .label,#chatgpt-mermaid-_r_8cu_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8cu_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ .rough-node .label,#chatgpt-mermaid-_r_8cu_ .node .label,#chatgpt-mermaid-_r_8cu_ .image-shape .label,#chatgpt-mermaid-_r_8cu_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8cu_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8cu_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cu_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cu_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8cu_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8cu_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8cu_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8cu_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8cu_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8cu_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8cu_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8cu_ .icon-shape,#chatgpt-mermaid-_r_8cu_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8cu_ .icon-shape p,#chatgpt-mermaid-_r_8cu_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8cu_ .icon-shape .label rect,#chatgpt-mermaid-_r_8cu_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8cu_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8cu_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8cu_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8cu_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8cu_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8cu_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8cu_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8cu_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8cu_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cu_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8cu_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8cu_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8cu_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8cu_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8cu_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8cu_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ .node rect,#chatgpt-mermaid-_r_8cu_ .node circle,#chatgpt-mermaid-_r_8cu_ .node ellipse,#chatgpt-mermaid-_r_8cu_ .node polygon,#chatgpt-mermaid-_r_8cu_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8cu_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8cu_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8cu_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8cu_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8cu_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}WelcomeExplain PikChoose primary intentOptional secondary intentsSelect discovery preferencesChoose initial visibility settingsExplain safety and privacyReview choicesEnter PikComplete profile progressively
6.4 Onboarding questions
Initial questions should be limited to information necessary for a useful starting experience.

Examples:
- Which experiences brought you to Pik?
- Which interests would you like to explore?
- Are you interested in local discovery, online connections or both?
- Which languages do you prefer?
- How would you like others to discover you?
- What types of interactions would you prefer to avoid?
Questions about sensitive information should not be mandatory without a clear and necessary reason.
6.5 Adaptive questionnaire model
Pik may use adaptive questionnaires and contextual follow-up questions.

The questionnaire should:
1. Ask only relevant questions.
2. Explain why important information is requested.
3. Allow users to skip optional questions.
4. Allow answers to be edited.
5. Distinguish preference strength from certainty.
6. Avoid presenting inferred traits as facts.
7. Avoid diagnosing personality or mental health.
8. Revisit preferences only when the user chooses or when there is a clear reason.
6.6 Onboarding abandonment points
Point	Potential issue	Mitigation
Intent selection	User is unsure what category applies	Allow multiple choices and skip
Questionnaires	Too many questions	Progressive profiling
Privacy setup	Unclear consequences	Explain each visibility choice
Permission requests	Too many early requests	Request contextually
Profile completion	User lacks suitable photos or information	Permit a useful incomplete profile
Verification	Process is difficult	Explain its purpose and alternatives
Recommendation: Onboarding should lead to a usable first experience, not require a fully completed profile.
7. Lifecycle stage 5 — Profile creation and evolution
dribbble.com
Objective
Allow users to express relevant identity information while controlling what other people can see.
7.1 Proposed profile sections
Section	Possible information
Basic identity	Display name, profile photo, age where applicable
Introduction	Biography and self-description
Interests	Music, movies, gaming, travel, sports, food, art, technology
Languages	Languages the user chooses to disclose
Intentions	Friendship, adult dating, casual social, communities
Preferences	User-selected discovery preferences
Activities	Hobbies and optional activity interests
Social expression	Public posts or selected content
Verification	Clearly labelled verification states
Profile controls	Visibility, audience and information-sharing settings
7.2 Profile visibility levels
The profile system should support understandable audience controls.

Possible configurations:
- Visible to relevant discovery audiences.
- Visible only to accepted connections.
- Visible to community members in applicable contexts.
- Hidden from discovery.
- Temporarily paused.
These are conceptual access states. Exact audience rules must be defined later.
7.3 Profile evolution and levels
Pik previously proposed profile evolution and profile levels.

These can represent the amount of information a user chooses to provide or the completion of optional profile steps.

They must not imply:
- That a higher-level profile is more honest.
- That a person is more trustworthy because they have more information.
- That a user is emotionally mature.
- That an incomplete profile is suspicious.
- That a person is a better potential friend or partner.
A profile level should communicate profile completeness, not human worth.
7.4 Profile editing lifecycle
Users should be able to:
- Edit information.
- Replace or remove photos.
- Change selected interests.
- Change declared intentions.
- Change profile visibility.
- Review verification status.
- See how profile information is used.
- Remove optional information.
Changes to an intention should not silently change the status of existing connections.
8. Lifecycle stage 6 — Verification and trust establishment
Objective
Give users meaningful information about verification without creating false confidence.
8.1 Verification categories
Potential categories include:
- Email verification.
- Phone verification.
- Age assurance.
- Profile-photo or likeness verification.
- Identity-document verification, where justified.
- Community membership verification, where relevant.
Not all categories need to exist at launch.
8.2 Verification state model
State	Meaning
Not started	User has not attempted verification
In progress	Verification process has begun
Verified	A specific verification check passed
Failed	The check could not be completed successfully
Expired	A time-limited verification needs renewal
Under review	Further review is required
Revoked	The previous verification status is no longer valid
The interface must explain exactly what has been verified.

For example, phone verification does not prove that someone's biography is true. Identity verification does not establish their intentions, character or safety.
8.3 Trust lifecycle
1. User sees verification information.
2. User understands what the check covers.
3. User chooses whether to complete optional checks.
4. The platform processes the check.
5. The result is displayed accurately.
6. User can review relevant information and seek support.
7. Verification can be renewed or revoked where appropriate.
8.4 Trust and safety dependencies
Verification must work alongside:
- Blocking.
- Reporting.
- Moderation.
- Privacy controls.
- Impersonation response.
- Scam detection.
- Appeals.
- Account recovery.
No verification process can eliminate all harmful behaviour.
9. Lifecycle stage 7 — Exploration and discovery
dribbble.com
Objective
Help users find relevant people, communities, content and activities based on their selected intentions and preferences.
9.1 Discovery destinations
Pik should distinguish four discovery destinations.
Destination	What the user discovers	Primary pillar
People	Individuals and potential connections	Discover
Communities	Groups organised around interests	Social
Content	Posts, stories and shared media	Social
Experiences	Activities, events, places and things to do	Explore
These destinations may share recommendation infrastructure but should not be confused in the user interface.
9.2 Discovery journey
1. User opens a discovery destination.
2. Pik applies the user's active intent and preferences.
3. User views relevant results.
4. User explores a profile, community or activity.
5. User can save, dismiss, follow, join or initiate an appropriate interaction.
6. User can adjust preferences or recommendation settings.
7. User can report inappropriate results.
9.3 Discovery controls
Potential controls include:
- Location and distance.
- Age eligibility where applicable.
- Language.
- Interests.
- Connection intentions.
- Online or activity availability, if voluntarily shared.
- Community category.
- Event type.
- Accessibility requirements where voluntarily supplied and appropriate.
- Content categories.
- Recommendation preferences.
Filters should be explainable and should not silently introduce sensitive demographic inferences.
9.4 Pik Pulse's role
Pik Pulse may rank and recommend:
- People.
- Communities.
- Content.
- Activities.
- Events.
- Relevant topics.
Recommendations should consider declared preferences, context and permitted signals.

Users should have:
- A way to understand why a recommendation appeared.
- Controls to adjust or reset recommendations.
- A way to dismiss irrelevant suggestions.
- A way to report harmful content.
- Reasonable alternatives to algorithmic discovery.
9.5 Exploration without connection
A user should be able to use Pik without immediately contacting another person.

Examples:
- Browsing communities.
- Reading public posts.
- Saving an activity.
- Exploring interests.
- Using Grow.
- Learning how Pik works.
This is important because the platform should provide value before users form a connection.
9.6 Discovery abandonment points
Problem	Mitigation
No relevant people nearby	Expand discovery options only with user permission
Repetitive recommendations	Improve diversity and recommendation controls
Too many results	Offer useful filters
Poor profile quality	Improve profile guidance and verification clarity
Unwanted recommendations	Provide dismiss and feedback controls
Low local user density	Offer communities and activities as alternative entry points
10. Lifecycle stage 8 — Connection formation
scienceofpeople.com
Objective
Convert discovery into voluntary interaction with clear expectations.
10.1 Different interaction types
Pik must not treat all social interactions as equivalent.
Interaction	Meaning
Follow	Receive or access a user's eligible social content
Connect request	Request a connection
Match	A reciprocal dating-related discovery outcome, where applicable
Join community	Become a member under community rules
Message	Initiate or continue permitted communication
Save	Privately bookmark a profile, post or activity
Invite	Ask someone to participate in an activity
Block	Prevent or restrict interaction
Report	Notify Pik of potentially harmful conduct
A follow is not a connection request. A match is not consent to intimacy. A message is not evidence of romantic interest.
10.2 Connection request lifecycle
#chatgpt-mermaid-_r_8d8_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8d8_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8d8_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8d8_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8d8_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8d8_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8d8_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8d8_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8d8_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8d8_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8d8_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8d8_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8d8_ p{margin:0;}#chatgpt-mermaid-_r_8d8_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8d8_ .label text,#chatgpt-mermaid-_r_8d8_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ .node rect,#chatgpt-mermaid-_r_8d8_ .node circle,#chatgpt-mermaid-_r_8d8_ .node ellipse,#chatgpt-mermaid-_r_8d8_ .node polygon,#chatgpt-mermaid-_r_8d8_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ .rough-node .label text,#chatgpt-mermaid-_r_8d8_ .node .label text,#chatgpt-mermaid-_r_8d8_ .image-shape .label,#chatgpt-mermaid-_r_8d8_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8d8_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ .rough-node .label,#chatgpt-mermaid-_r_8d8_ .node .label,#chatgpt-mermaid-_r_8d8_ .image-shape .label,#chatgpt-mermaid-_r_8d8_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8d8_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8d8_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8d8_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8d8_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8d8_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8d8_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8d8_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8d8_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8d8_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8d8_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8d8_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8d8_ .icon-shape,#chatgpt-mermaid-_r_8d8_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8d8_ .icon-shape p,#chatgpt-mermaid-_r_8d8_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8d8_ .icon-shape .label rect,#chatgpt-mermaid-_r_8d8_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8d8_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8d8_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8d8_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8d8_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8d8_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8d8_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8d8_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8d8_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8d8_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8d8_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8d8_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8d8_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8d8_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ .node rect,#chatgpt-mermaid-_r_8d8_ .node circle,#chatgpt-mermaid-_r_8d8_ .node ellipse,#chatgpt-mermaid-_r_8d8_ .node polygon,#chatgpt-mermaid-_r_8d8_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8d8_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8d8_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8d8_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8d8_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8d8_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Discover a personReview profileChoose an allowed interactionSend connection requestRecipient decisionConnection establishedRequest closedRequest remains pending orexpiresInteraction restrictedPermitted communicationNo repeated pressureSafety controls applyAcceptDeclineIgnoreBlock
10.3 Important rules
- Users should be able to decline without providing a reason.
- Repeated unwanted requests should be restricted.
- Pending requests should not be treated as accepted connections.
- No relationship state should be inferred from message activity.
- Users should be able to disconnect.
- Users should be able to block and report independently of connection status.
10.4 Connection Portal
The Connection Portal is intended to support the development of connections.

Potential information:
- Current mutually acknowledged connection type.
- Connection preferences.
- Shared interests.
- Shared activities.
- Important dates, if users choose to record them.
- Mutually accepted commitments.
- Shared memories.
- Connection settings.
The portal should not assign an automatic relationship label based on communication patterns.
10.5 Non-linear connection development
A connection may:
- Remain a friendship.
- Develop into a romantic connection through mutual choice.
- Remain a casual social connection.
- Become inactive.
- Change its boundaries.
- End.
- Continue through a community or group context.
There must be no forced progression ladder.
11. Lifecycle stage 9 — Messaging and communication
dribbble.com
Objective
Provide reliable communication after users choose to interact.
11.1 Communication lifecycle
1. A user initiates an eligible conversation.
2. The recipient receives an appropriate notification or request.
3. The recipient accepts, declines, blocks or reports as applicable.
4. Both participants can communicate under the relevant controls.
5. Users can share supported media.
6. Users can mute, archive, search or leave the conversation.
7. Users can block or report.
8. Conversations remain subject to privacy, retention and deletion policies.
11.2 Communication capabilities
The proposed Chat pillar includes:
- Text messages.
- Replies.
- Editing and deletion.
- Message reactions.
- Voice notes.
- Audio and video calls.
- Images and videos.
- File sharing.
- GIFs and stickers.
- Translation and transcription.
- Read receipts and typing indicators.
- Presence controls.
- Search.
- Conversation themes.
- Pin, mute and archive.
- Group conversations.
- Shared memories and games.
These are proposed capabilities, not a commitment to launch every feature simultaneously.
11.3 Conversation suggestions
Pik may suggest conversation topics using:
- Mutual interests.
- Public community trends.
- Shared activities.
- Explicitly shared profile information.
- User-provided prompts.
It should not secretly inspect private message content to generate conversation suggestions.
11.4 Communication analytics
If communication analytics are introduced, they should remain descriptive.

Potential examples:
- Message counts.
- Message balance.
- Reply intervals.
- User-controlled activity summaries.
- Conversation frequency.
They must not claim to determine:
- Love.
- Attraction.
- Loyalty.
- Commitment.
- Emotional investment.
- Relationship quality.
- Honesty.
A person replying slowly does not establish disinterest. A person replying frequently does not establish affection.
12. Lifecycle stage 10 — Social participation
lifetips.alibaba.com
Objective
Give users ways to express themselves and participate socially beyond one-to-one communication.
12.1 Social participation journeys
Users may:
- Create a post.
- Upload photos or videos.
- Share stories.
- Publish short-form content.
- React or comment.
- Like, save or share content.
- Follow creators or other users.
- Join groups and communities.
- Participate in discussions.
- Create a group.
- Manage audience settings.
12.2 Content lifecycle
#chatgpt-mermaid-_r_8df_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8df_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8df_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8df_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8df_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8df_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8df_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8df_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8df_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8df_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8df_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8df_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8df_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8df_ p{margin:0;}#chatgpt-mermaid-_r_8df_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8df_ .label text,#chatgpt-mermaid-_r_8df_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ .node rect,#chatgpt-mermaid-_r_8df_ .node circle,#chatgpt-mermaid-_r_8df_ .node ellipse,#chatgpt-mermaid-_r_8df_ .node polygon,#chatgpt-mermaid-_r_8df_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8df_ .rough-node .label text,#chatgpt-mermaid-_r_8df_ .node .label text,#chatgpt-mermaid-_r_8df_ .image-shape .label,#chatgpt-mermaid-_r_8df_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8df_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8df_ .rough-node .label,#chatgpt-mermaid-_r_8df_ .node .label,#chatgpt-mermaid-_r_8df_ .image-shape .label,#chatgpt-mermaid-_r_8df_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8df_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8df_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8df_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8df_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8df_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8df_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8df_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8df_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8df_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8df_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8df_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8df_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8df_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8df_ .icon-shape,#chatgpt-mermaid-_r_8df_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8df_ .icon-shape p,#chatgpt-mermaid-_r_8df_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8df_ .icon-shape .label rect,#chatgpt-mermaid-_r_8df_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8df_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8df_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8df_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8df_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8df_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8df_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8df_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8df_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8df_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8df_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8df_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8df_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8df_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8df_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8df_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8df_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8df_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8df_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8df_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8df_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8df_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8df_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8df_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8df_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8df_ .node rect,#chatgpt-mermaid-_r_8df_ .node circle,#chatgpt-mermaid-_r_8df_ .node ellipse,#chatgpt-mermaid-_r_8df_ .node polygon,#chatgpt-mermaid-_r_8df_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8df_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8df_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8df_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8df_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8df_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Create contentChoose audienceReview contentPublishEligible users discover contentInteractions and discussionModeration and reports ifneededEdit, archive or delete
12.3 Audience controls
Every content type should have clear audience rules, such as:
- Public.
- Followers.
- Connections.
- Specific groups.
- Private or self-only.
The precise options may vary by content type, but the user should understand who can access content before publishing.
12.4 Social participation without pressure
Pik should not require:
- Posting regularly.
- Maintaining a public profile.
- Responding to every interaction.
- Sharing private experiences.
- Participating in popularity rankings.
A user who prefers private discovery and messaging should still receive a useful experience.
13. Lifecycle stage 11 — Communities and groups
Objective
Support recurring participation around interests, goals and shared activities.
13.1 Community lifecycle
1. User discovers a community.
2. User reviews its purpose and rules.
3. User requests membership or joins if permitted.
4. Community rules and visibility are presented.
5. User participates in discussions or activities.
6. Moderators enforce community standards.
7. User may mute, leave or report the community.
8. The community may be archived or closed by its authorised administrators.
13.2 Community types
Potential categories:
- Gaming.
- Music.
- Movies and entertainment.
- Sports.
- Travel.
- Fitness.
- Technology.
- Education.
- Art and creativity.
- Food.
- Professional interests.
- Local activities.
- Cultural and festival participation.
13.3 Group governance
Each community needs:
- Defined ownership.
- Member roles.
- Moderation permissions.
- Rules and guidelines.
- Reporting procedures.
- Member removal and appeal procedures.
- Privacy and discoverability controls.
- Ownership transfer or closure processes.
13.4 Group-to-individual transitions
Community participation may lead to a voluntary individual connection.

However:
- Community membership does not imply consent to private messages.
- Participation does not imply dating interest.
- A moderator role does not imply personal trustworthiness.
- Group interactions must not automatically expose private profile details.
14. Lifecycle stage 12 — Explore and shared experiences
mytripflow.com
Objective
Help users turn shared interests into real or virtual experiences.
14.1 Explore destinations
- Restaurants and cafés.
- Movies and entertainment.
- Local events.
- Travel.
- Outdoor activities.
- Gaming activities.
- Cultural and festival activities.
- Workshops and learning.
- Sports and fitness.
- Group experiences.
- Online activities.
14.2 Shared activity lifecycle
#chatgpt-mermaid-_r_8dj_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8dj_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8dj_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8dj_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8dj_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8dj_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8dj_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8dj_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8dj_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8dj_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dj_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dj_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8dj_ p{margin:0;}#chatgpt-mermaid-_r_8dj_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8dj_ .label text,#chatgpt-mermaid-_r_8dj_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ .node rect,#chatgpt-mermaid-_r_8dj_ .node circle,#chatgpt-mermaid-_r_8dj_ .node ellipse,#chatgpt-mermaid-_r_8dj_ .node polygon,#chatgpt-mermaid-_r_8dj_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ .rough-node .label text,#chatgpt-mermaid-_r_8dj_ .node .label text,#chatgpt-mermaid-_r_8dj_ .image-shape .label,#chatgpt-mermaid-_r_8dj_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8dj_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ .rough-node .label,#chatgpt-mermaid-_r_8dj_ .node .label,#chatgpt-mermaid-_r_8dj_ .image-shape .label,#chatgpt-mermaid-_r_8dj_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8dj_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8dj_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dj_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dj_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8dj_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8dj_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8dj_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8dj_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8dj_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8dj_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dj_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8dj_ .icon-shape,#chatgpt-mermaid-_r_8dj_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8dj_ .icon-shape p,#chatgpt-mermaid-_r_8dj_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8dj_ .icon-shape .label rect,#chatgpt-mermaid-_r_8dj_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8dj_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8dj_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8dj_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8dj_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8dj_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8dj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8dj_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8dj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8dj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dj_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8dj_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dj_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8dj_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8dj_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8dj_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8dj_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ .node rect,#chatgpt-mermaid-_r_8dj_ .node circle,#chatgpt-mermaid-_r_8dj_ .node ellipse,#chatgpt-mermaid-_r_8dj_ .node polygon,#chatgpt-mermaid-_r_8dj_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8dj_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8dj_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8dj_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8dj_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dj_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Discover activityReview detailsCheck preferences andconstraintsCreate or invite to planInvite participantsParticipant responseConfirm shared planAdjust or continue withoutthemCoordinate activityParticipateOptional shared memory orfeedbackAcceptDecline
14.3 Planning information
Possible information includes:
- Activity type.
- Date and time.
- Location.
- Estimated budget.
- Participant preferences.
- Accessibility requirements.
- Travel distance.
- Availability.
- Reservation details, where supported.
14.4 Shared expense records
The previously proposed expense feature may support:
- Shared activity expenses.
- Date costs.
- Gifts.
- Reimbursements.
- Voluntarily agreed contributions.
The product must distinguish between a gift and an agreed reimbursement. Gifts should not automatically become debts.

A financial record must not be presented as a legal obligation unless the relevant users explicitly agree to the terms and the product has appropriate legal and operational support.
14.5 Real-world safety
Where real-world meetings are involved, users should have access to:
- Clear venue information.
- Optional check-ins.
- Explicit location sharing.
- Optional trusted-contact features.
- Block and report controls.
- Safety guidance.
Location sharing must be deliberate, time-bounded where appropriate and revocable.
15. Lifecycle stage 13 — Connection progression and maintenance
Objective
Support users as their connections change without deciding what those connections mean on their behalf.
15.1 Connection states
The following is a proposed state model. It is not a mandatory progression sequence.
State	Description
Discovered	A person has been encountered through Pik
Interaction initiated	A permitted interaction has started
Request pending	A connection request awaits a response
Connected	Required mutual acceptance has occurred
Active interaction	Users are voluntarily interacting
Shared participation	Users participate in activities or communities
Mutually defined connection	Participants choose to acknowledge a particular connection type
Paused or inactive	Interaction has reduced or stopped
Disconnected	The connection has ended
A user may move between relevant states, skip states or end the connection.
15.2 Mutual progression
If Pik supports relationship progression, the following rules should apply:
- Both participants must explicitly confirm a relevant state.
- Either participant can decline.
- Either participant can withdraw their acknowledgement.
- No state is inferred from message history.
- No exclusivity is assumed.
- No user is pressured to progress.
- The system must support friendship and non-romantic connections equally.
15.3 Shared memories
Users may choose to save:
- Shared photographs.
- Activity memories.
- Important dates.
- Notes.
- Bucket-list items.
- Shared plans.
- Voluntary commitments.
Access must be controlled. A shared memory must not become permanently accessible to both participants regardless of later privacy changes.
15.4 Promises and commitments
If users record commitments, Pik should distinguish:
- A personal reminder.
- A shared plan.
- A voluntarily accepted commitment.
- An informal promise.
- A mutually agreed financial obligation.
The product should not turn informal social interactions into coercive obligations.
15.5 Changing or ending a connection
Users should be able to:
- Change a connection label they control.
- Remove a mutual connection state where applicable.
- End a connection.
- Remove shared visibility.
- Delete or hide selected memories subject to the relevant access rules.
- Block or report.
- Retain control of their own account and personal data.
An ended connection must not automatically delete either person's entire Pik account.
16. Lifecycle stage 14 — Retention and continued value
Objective
Give users meaningful reasons to return without manufacturing urgency or social pressure.
16.1 Healthy retention sources
Potential reasons for returning include:
- Relevant people discovery.
- New community discussions.
- Messages and calls.
- Shared activity plans.
- Events and interests.
- User-selected reminders.
- Personal goals and progress.
- Saved memories.
- Useful recommendations.
16.2 Retention by segment
Segment	Natural reason to return
Friendship seekers	New relevant people and ongoing conversations
Dating users	Relevant discovery and voluntary communication
Casual social users	Activities and social opportunities
Community members	Discussions and recurring group activities
International users	Cross-cultural conversations and shared interests
Established connections	Plans, memories and coordination
Grow users	Personal goals and learning activities
16.3 Notification lifecycle
Notifications should be:
- Relevant.
- Actionable.
- Configurable.
- Frequency-controlled.
- Respectful of quiet hours.
- Free of manipulative urgency.
Examples:
- A direct message.
- A response to a request.
- An upcoming activity the user chose to attend.
- A community update the user opted into.
- A personal reminder created by the user.
Avoid:
- False claims that someone is waiting.
- Artificial scarcity.
- Guilt-based reminders.
- Repeated alerts for ignored requests.
- Notifications implying romantic interest without evidence.
16.4 Retention measurement
Retention should be measured separately by intent and use case.

A user who joins for a single successful activity may have received real value even if they do not return daily.

Pik should distinguish:
- Ongoing utility.
- Successful completion of a user goal.
- Temporary participation.
- Voluntary disengagement.
- Unwanted churn caused by poor product experience.
17. Lifecycle stage 15 — Inactivity, pause and reactivation
Objective
Allow users to step away without losing control of their accounts or being subjected to pressure campaigns.
17.1 Inactivity states
State	Meaning
Active	User is currently using the service
Inactive	User has not used the service for a defined period
Paused	User deliberately limits or suspends participation
Hidden	User is not available in selected discovery surfaces
Reactivating	User has begun returning
Deleted	Account deletion has been completed under the applicable process
Inactivity should not automatically mean that the user has abandoned a connection.
17.2 Pause controls
Possible controls:
- Pause discovery.
- Hide profile from new recommendations.
- Pause dating discovery while retaining friendship access.
- Mute notifications.
- Temporarily leave selected communities.
- Disable selected social features.
- Pause the entire account.
A user should understand what remains visible and what is disabled during each pause mode.
17.3 Reactivation journey
1. User returns to Pik.
2. User authenticates.
3. Pik explains any significant policy or account changes.
4. User reviews privacy and visibility settings.
5. User decides whether to resume discovery.
6. User can review pending connections and messages.
7. User chooses whether to resume notifications.
8. User continues or leaves again.
17.4 Reactivation restrictions
Do not:
- Automatically restore permissions that the user revoked.
- Re-enable location sharing without renewed permission.
- Re-enable dating discovery without appropriate user confirmation.
- Send excessive notifications.
- Reveal previously hidden information.
- Assume previous relationship states remain current.
18. Lifecycle stage 16 — Account exit, export and deletion
Objective
Make leaving Pik understandable and reliable.
18.1 Exit options
Users should be able to:
- Log out.
- Pause their account.
- Hide their profile.
- Disable selected pillars.
- Delete selected content.
- Export eligible personal information.
- Delete their account.
These options should not be presented as equivalent.
18.2 Proposed deletion journey
#chatgpt-mermaid-_r_8dk_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_8dk_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8dk_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_8dk_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_8dk_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_8dk_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_8dk_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_8dk_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_8dk_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_8dk_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dk_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dk_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_8dk_ p{margin:0;}#chatgpt-mermaid-_r_8dk_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_8dk_ .label text,#chatgpt-mermaid-_r_8dk_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ .node rect,#chatgpt-mermaid-_r_8dk_ .node circle,#chatgpt-mermaid-_r_8dk_ .node ellipse,#chatgpt-mermaid-_r_8dk_ .node polygon,#chatgpt-mermaid-_r_8dk_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ .rough-node .label text,#chatgpt-mermaid-_r_8dk_ .node .label text,#chatgpt-mermaid-_r_8dk_ .image-shape .label,#chatgpt-mermaid-_r_8dk_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_8dk_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ .rough-node .label,#chatgpt-mermaid-_r_8dk_ .node .label,#chatgpt-mermaid-_r_8dk_ .image-shape .label,#chatgpt-mermaid-_r_8dk_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_8dk_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_8dk_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dk_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dk_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_8dk_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8dk_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8dk_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8dk_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_8dk_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_8dk_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_8dk_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_8dk_ .icon-shape,#chatgpt-mermaid-_r_8dk_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_8dk_ .icon-shape p,#chatgpt-mermaid-_r_8dk_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_8dk_ .icon-shape .label rect,#chatgpt-mermaid-_r_8dk_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_8dk_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_8dk_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_8dk_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_8dk_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_8dk_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_8dk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_8dk_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_8dk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_8dk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dk_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_8dk_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_8dk_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8dk_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_8dk_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_8dk_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_8dk_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ .node rect,#chatgpt-mermaid-_r_8dk_ .node circle,#chatgpt-mermaid-_r_8dk_ .node ellipse,#chatgpt-mermaid-_r_8dk_ .node polygon,#chatgpt-mermaid-_r_8dk_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_8dk_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_8dk_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_8dk_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_8dk_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_8dk_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Open account settingsSelect account deletionExplain deletion consequencesOffer export optionConfirm identityUser confirms deletionRestrict account accessBegin deletion workflowDelete or anonymise eligibledataHandle required retentionexceptionsComplete deletionProvide confirmation
18.3 Data categories to consider
- Account identifiers.
- Profile information.
- Uploaded media.
- Messages and attachments.
- Social posts and comments.
- Community membership.
- Connection records.
- Activity plans.
- Shared memories.
- Verification records.
- Consent records.
- Security and fraud-prevention logs.
- Financial records, if applicable.
Each category needs a defined retention and deletion policy.

Some information may require limited retention for legal, security or dispute-resolution reasons. These exceptions must be documented, justified and disclosed appropriately.
18.4 Shared-data complications
Deletion becomes more complicated where information involves multiple users.

Examples:
- A shared photograph.
- A group message.
- A shared expense record.
- A community post.
- A jointly recorded memory.
Pik must define ownership, access, deletion and retention rules for these cases before implementation.
18.5 No retention manipulation
Account deletion should not require:
- Repeated confirmation screens designed to discourage leaving.
- Contacting customer support unnecessarily.
- Purchasing a subscription cancellation service.
- Explaining personal reasons.
- Waiting through unjustified delays.
19. Five primary end-to-end user journeys
The platform's lifecycle must be tested through different user types rather than a single generic journey.
Journey A — Individual seeking friendship
Scenario: A student moves to a new city and wants to build a social circle.
Step	User action	Pik response
1	Discovers Pik	Understands friendship discovery
2	Installs Pik	Sees introductory experience
3	Registers	Creates account
4	Selects friendship	Configures friendship discovery
5	Creates profile	Adds interests and introduction
6	Explores people	Sees relevant friendship candidates
7	Sends a request	Request is delivered
8	Request is accepted	Connection is established
9	Starts conversation	Chat becomes available
10	Plans an activity	Explore supports coordination
11	Participates	Optional shared memory
12	Returns	New discovery and ongoing interactions
Possible abandonment points:
- Insufficient relevant users.
- Unwanted dating approaches.
- Poor recommendations.
- Low response rates.
- Excessive onboarding.
Success outcome: The user has a relevant, mutually accepted friendship connection or meaningful community participation. The user is not required to reach a particular relationship status.
Journey B — Adult dating seeker
jagran.com
Scenario: An adult user wants to explore romantic connections.
Step	User action	Pik response
1	Discovers Pik	Understands adult dating functionality
2	Registers	Establishes account and age eligibility
3	Selects adult dating	Dating features become eligible
4	Configures preferences	User selects relevant discovery boundaries
5	Completes profile	Expresses interests and intentions
6	Reviews verification	Understands what has been checked
7	Explores profiles	Views relevant adults
8	Initiates interaction	Sends a permitted request
9	Receives mutual acceptance	Eligible communication begins
10	Communicates	Uses Chat
11	Plans a meeting	Optional Explore journey
12	Changes connection status	Only if mutually confirmed
Safety dependencies:
- Adult-only access.
- Impersonation controls.
- Reporting and blocking.
- Unwanted-contact protections.
- Clear location-sharing controls.
- Safety information for offline meetings.
Success outcome: A relevant and voluntary interaction that meets the user's chosen objective. Pik cannot guarantee a romantic outcome.
Journey C — Community-oriented user
inkl.com
Scenario: A user wants to find a gaming community.
Step	User action	Pik response
1	Discovers Pik	Learns about communities
2	Registers	Creates account
3	Selects gaming interests	Establishes discovery context
4	Explores communities	Receives relevant groups
5	Reviews group rules	Understands expectations
6	Joins community	Membership is established
7	Participates	Reads and contributes
8	Joins group activity	Coordinates through Chat or Explore
9	Forms individual connections	Optional and voluntary
10	Continues participation	Receives relevant group updates
Success outcome: Meaningful community participation, even without forming one-to-one connections.
Journey D — International friendship seeker
practiceme.app
Scenario: A user wants to connect with people from another country.
Step	User action	Pik response
1	Discovers Pik	Understands international discovery
2	Registers	Creates account
3	Selects international friendship	Configures intent
4	Selects languages and interests	Sets preferences
5	Explores international profiles	Views relevant people
6	Sends request	Initiates voluntary interaction
7	Connects	Establishes mutual connection
8	Uses translation assistance	Communicates across language barriers
9	Participates in shared activities	Uses digital experiences
10	Maintains friendship	Continues communication
Success outcome: A useful international connection supported by clear language and privacy controls.
Journey E — Existing connection maintaining shared experiences
Scenario: Two people who already know each other use Pik to organise shared activities.
Step	User action	Pik response
1	Discovers Pik	Understands shared activity capabilities
2	Registers	Creates account
3	Establishes connection	Connects with the other participant
4	Opens shared space	Views permitted shared information
5	Explores activities	Finds relevant options
6	Creates plan	Proposes a shared activity
7	Confirms plan	Participants agree
8	Coordinates	Chat supports logistics
9	Participates	Activity takes place
10	Saves memory	Participants choose what to retain
Success outcome: A completed shared experience and an organised record of information users choose to preserve.
20. Cross-lifecycle dependencies and transition rules
A lifecycle map must show where one stage depends on another.
Transition	Dependency	Required safeguard
Registration → onboarding	Valid account	Transparent data collection
Onboarding → discovery	Intent and preferences	Editable choices
Profile → verification	Required information and consent	Clear verification scope
Discovery → connection	Eligible interaction	Recipient control
Connection → chat	Accepted interaction or permitted messaging rules	Anti-abuse controls
Chat → shared activity	Voluntary invitation	Explicit participant acceptance
Community → individual connection	User-initiated transition	No automatic private-contact consent
Connection → relationship progression	Mutual acknowledgement	No inferred relationship status
Activity → shared memory	User choice	Audience and retention controls
Active → paused	User decision	Visibility and notification clarity
Paused → reactivated	Authentication and renewed choices	Do not restore revoked permissions
Account → deletion	Identity confirmation and request	Transparent deletion and retention policy
20.1 Critical transition rule
A transition must not occur merely because it is technically possible.

For example, a person joining a community should not automatically be added to a dating discovery pool. A person sending a message should not automatically create a connection. A person attending an event should not automatically share their location with other participants.

Every transition needs a defined user action, permission, eligibility rule or mutually accepted state.
21. Lifecycle-wide abandonment and failure register
This register identifies where users may stop, become frustrated or encounter a failed journey.
ID	Lifecycle stage	Potential failure	Severity	Proposed mitigation
P08-F01	Awareness	Product proposition is unclear	High	Clear segment-specific messaging
P08-F02	Installation	App compatibility or installation failure	Medium	Compatibility and error handling
P08-F03	Registration	OTP or email verification failure	High	Retry and alternative recovery
P08-F04	Onboarding	Too many questions	High	Progressive onboarding
P08-F05	Intent	User cannot find a suitable intention	Medium	Multiple selections and customisation
P08-F06	Profile	User does not want to disclose information	High	Optional fields and privacy controls
P08-F07	Verification	Verification fails or is inaccessible	High	Transparent failure and appeal process
P08-F08	Discovery	Insufficient relevant users	Critical	Focused launch and local density
P08-F09	Discovery	Irrelevant recommendations	High	Feedback and preference controls
P08-F10	Connection	Requests are ignored or declined	Medium	Respectful request limits
P08-F11	Chat	Unwanted communication	Critical	Block, report and moderation
P08-F12	Social	Harassment or harmful content	Critical	Reporting and moderation
P08-F13	Communities	Poor community governance	High	Roles, rules and appeals
P08-F14	Explore	Activities are unavailable or inaccurate	High	Reliable data and transparent availability
P08-F15	Shared experiences	Participants disagree or cancel	Medium	Cancellation and coordination controls
P08-F16	Progression	Users feel pressured to define a connection	High	Mutual and optional states
P08-F17	Retention	Notifications become excessive	High	Notification controls
P08-F18	Reactivation	Old settings are restored unexpectedly	High	Re-consent and settings review
P08-F19	Deletion	User cannot complete account deletion	Critical	Clear deletion workflow
P08-F20	Shared data	Deletion creates conflicting user expectations	High	Defined shared-data policies
22. Lifecycle analytics and instrumentation requirements
Pik needs lifecycle analytics to understand whether users can complete intended journeys.

However, analytics should be designed around user actions and product outcomes, not inferred emotional states.
22.1 Proposed event categories
Category	Example event	Purpose
Acquisition	app_first_open	Measure first use
Registration	account_created	Measure account creation
Onboarding	intent_selected	Understand selected use cases
Profile	profile_completed	Measure optional profile completion
Verification	verification_completed	Measure verification process
Discovery	discovery_result_viewed	Understand discovery use
Connection	connection_request_sent	Measure initiation
Connection	connection_request_accepted	Measure reciprocal outcomes
Chat	conversation_started	Measure communication initiation
Social	content_published	Measure social participation
Community	community_joined	Measure community adoption
Explore	activity_plan_created	Measure activity planning
Shared experience	activity_marked_completed	Measure voluntary completion reporting
Retention	session_started	Measure return usage
Privacy	visibility_setting_changed	Monitor user control
Safety	report_submitted	Monitor safety workflows
Exit	account_deletion_requested	Understand exit process
Exit	account_deletion_completed	Verify completion
These are conceptual event names, not implementation instructions.
22.2 Analytics safeguards
- Do not collect unnecessary message content.
- Avoid collecting precise location without an explicit purpose.
- Separate operational security logs from product analytics.
- Use appropriate aggregation and access restrictions.
- Define retention periods.
- Avoid sensitive-trait inference.
- Do not use message frequency to infer affection.
- Do not use activity completion as proof of relationship quality.
- Make consent and applicable privacy rights part of the analytics design.
22.3 Funnel measurement
Pik should track separate funnels for different intentions.

For example:

Friendship funnel

Registration → Friendship intent → Profile setup → Discovery → Request → Mutual acceptance → Voluntary communication.

Dating funnel

Registration → Adult eligibility → Dating intent → Profile → Discovery → Mutual interaction → Communication → Optional shared activity.

Community funnel

Registration → Interest selection → Community discovery → Membership → Participation → Repeat participation.

Shared-experience funnel

Discovery → Activity review → Plan creation → Invitation → Confirmation → Completion.

A user should not be considered unsuccessful because they do not follow a different segment's funnel.
23. Recommended launch lifecycle
Pik's entire ecosystem should not necessarily launch simultaneously.

The following is a proposed sequencing model, subject to the results of later technical, safety and market research.
Phase	Lifecycle capabilities	Strategic purpose
Foundation	Account, registration, onboarding, profile, privacy, safety	Establish a trustworthy product
Core discovery	Intent selection, people discovery, basic recommendations	Deliver the primary proposition
Core connection	Requests, mutual acceptance, basic Chat	Complete the discovery-to-communication journey
Community participation	Groups, community discovery and moderation	Create additional sources of user value
Shared experiences	Activities, planning, invitations and coordination	Extend connections into shared experiences
Social expansion	Feed, stories, publishing and creator capabilities	Support broader participation
Personal development	Grow and selected personal tools	Add independent individual utility
Advanced assistance	Pik AI and advanced Pulse capabilities	Improve selected workflows after validation
Important: The ordering does not mean existing approved features are discarded. It is a deployment and prioritisation proposal. Every feature should remain traceable in the eventual master inventory.
24. Critical architectural decisions to carry forward
The lifecycle report establishes several requirements for later planning stages.
1. Intent must be distinct from identity. A user's current goal is not a permanent personality classification.
2. Profiles must be progressively created. Users should not need to disclose everything before receiving value.
3. Verification must be specific. Every verification indicator should state what was actually checked.
4. Discovery destinations must be distinguishable. People, content, communities and experiences are different objects.
5. Follow, connect, match, message and join must remain separate actions.
6. Connection progression must be mutual where required. No automatic relationship inference.
7. Chat privacy must be independent of AI assistance. No covert message analysis.
8. Community membership must not grant private-contact consent.
9. Shared activity participation must be voluntary.
10. Location sharing must be purpose-specific and revocable.
11. Inactivity must not be treated as relationship abandonment.
12. Reactivation must respect previous privacy choices.
13. Deletion must account for shared data and legitimate retention exceptions.
14. Safety and privacy must span every lifecycle stage.
15. The platform must provide value even when a user does not form a connection.
25. Decisions and unresolved questions
Decision ID	Proposed decision	Status
P08-D01	Adopt the complete lifecycle model as the baseline product journey	Pending
P08-D02	Support multiple user intentions	Pending
P08-D03	Use progressive onboarding	Pending
P08-D04	Separate profile completeness from trustworthiness	Pending
P08-D05	Separate discovery of people, content, communities and experiences	Pending
P08-D06	Keep follow, connect, match, message and join as distinct actions	Pending
P08-D07	Require mutual confirmation for applicable connection progression	Pending
P08-D08	Keep personal growth independent of relationship outcomes	Pending
P08-D09	Support inactivity and account pause	Pending
P08-D10	Provide transparent export and deletion journeys	Pending
P08-D11	Define shared-data deletion and retention rules	Pending
P08-D12	Measure outcomes separately by user intention	Pending
P08-D13	Design all ten pillars around shared privacy and safety requirements	Pending
P08-D14	Launch progressively instead of releasing all pillars together	Pending
Outstanding research questions
- Which onboarding questions are essential?
- How should users switch between connection intentions?
- Which discovery filters are genuinely useful?
- How should requests expire?
- How should profile information be displayed to different audiences?
- Which profile verification methods are appropriate and accessible?
- How should users manage shared memories after disconnecting?
- What happens to group content when a member deletes an account?
- Which location-based experiences are worth supporting?
- How should local user density be measured?
- What is the minimum viable lifecycle for each user segment?
- Which parts of the ecosystem should work independently?
These questions should be resolved in the relevant later prompts rather than prematurely fixed here.
26. Final deliverable and assessment
Prompt 08 complete
Report: Complete Product Ecosystem and End-to-End Lifecycle

Deliverables covered
- Full lifecycle map.
- Ten-pillar responsibilities.
- Registration and onboarding journeys.
- Profile and verification lifecycle.
- Discovery and connection formation.
- Messaging and social participation.
- Communities and shared experiences.
- Connection development and maintenance.
- Retention, inactivity and reactivation.
- Export and account deletion.
- Five segment-specific end-to-end journeys.
- Transition dependencies and failure register.
- Lifecycle analytics and launch sequencing.
Strategic status: LIFECYCLE ARCHITECTURE DEFINED

Owner approval: PENDING

Detailed UX design: NOT YET COMPLETED

Technical architecture: NOT YET AUTHORISED

Application development: NOT AUTHORISED
Planning-document alignment: This report addresses Prompt 08 in the original Pik planning document. Pik_Pre_Development_Planning.md

Next: Stage 1 — Prompt 09: Product principles, ethical boundaries and governance.

That report will establish the rules that govern Pik's behaviour: consent, autonomy, emotional safety, user control, inclusivity, fairness, accessibility, privacy, scientific integrity, responsible AI, transparent recommendations and non-manipulative engagement. It will also establish explicit prohibitions and a governance framework that later feature and technical decisions must follow.

next
Worked for 1m 15s
