Prompt 16: Explore and Grow Complete Decomposition
Source prompt: Decompose place discovery, restaurants, cafés, activities, dates, events, travel, festivals, cultural experiences, outfit coordination, shared plans, bucket lists, self-development, grooming, hygiene, fitness, learning, routines, promises, reminders, challenges, games, memories and shared goals. Define the data, recommendation criteria, user workflows and external dependencies for each capability.
1. Purpose and scope
This report decomposes the Explore and Grow pillars into a structured feature hierarchy. It establishes their responsibilities, major modules, subfeatures, microfeatures, workflows, logical data entities, recommendation inputs, permissions, system functions, dependencies and acceptance criteria.

The two pillars are related but have different jobs:
- Explore: Helps users discover and organise places, activities, experiences, events, travel ideas and things they can do alone or with others.
- Grow: Helps users pursue personal development, build routines, maintain commitments, learn skills and work towards individual or mutually agreed goals.
The intended product experience should connect discovery to action without making Pik responsible for operating every external service involved.

For example:
- Explore may recommend a restaurant; it does not automatically become the restaurant's booking or payment operator.
- Explore may suggest a trip; it does not automatically become a travel agency.
- Grow may help organise a fitness goal; it does not become a healthcare provider.
- Grow may support grooming and hygiene routines; it does not diagnose medical or dermatological conditions.
- A shared promise can create a reminder; it does not establish a legal or financial obligation.
1.1 Product boundaries
Capability	Primary owner	Boundary
Discover people	Discover	Explore does not own people matching
Connect with people	Connect	An activity invitation is not a connection request
Discuss plans	Chat	Chat owns private messages
Share activity experiences	Social	Social owns posts and content publishing
Discover places and activities	Explore	Does not own external venue operations
Personal development	Grow	Does not provide clinical treatment
AI-assisted planning	Pik AI	User controls and approves suggestions
Recommendation ranking	Pik Pulse	Explore and Grow define eligible recommendation contexts
Safety and moderation	Pik Trust	Explore and Grow surface safety controls
Shared calendar and reminders infrastructure	Shared Platform	Explore and Grow own domain-specific use cases
1.2 Feature hierarchy used in this report
Level	Meaning	Example
L0	Pik product	Pik
L1	Pillar	Explore
L2	Domain or module	Place Discovery
L3	Main feature	Restaurant Discovery
L4	Subfeature	Cuisine Filtering
L5	Microfeature	Select cuisine
L6	Interaction/system function	Validate selected cuisine and update eligible results
A feature is a user-visible capability. A microfeature is a smaller behaviour within that capability. A component is a reusable interface or technical unit. A workflow is a sequence of user and system actions. A shared service is infrastructure used by multiple pillars.

All identifiers, release priorities and design choices below are proposed identifiers and candidates. They do not represent implementation or owner approval.
Part A — Explore pillar
2. Explore master module architecture
Pillar: Explore
Explore is the discovery and planning layer for activities and experiences.
2.1 Main module catalogue
Module ID	Module	Responsibility
PIK-EXP-MOD-001	Place Discovery	Discover places and venues
PIK-EXP-MOD-002	Restaurant and Café Discovery	Discover food and dining options
PIK-EXP-MOD-003	Activity Discovery	Discover things to do
PIK-EXP-MOD-004	Date and Shared Experience Ideas	Suggest experiences for people together
PIK-EXP-MOD-005	Event Discovery	Discover local and relevant events
PIK-EXP-MOD-006	Travel and Trip Discovery	Discover destinations and trip ideas
PIK-EXP-MOD-007	Festival and Cultural Experiences	Discover festivals and cultural activities
PIK-EXP-MOD-008	Outfit and Occasion Coordination	Coordinate clothing ideas for activities
PIK-EXP-MOD-009	Shared Planning	Create and manage plans
PIK-EXP-MOD-010	Bucket Lists	Maintain desired future experiences
PIK-EXP-MOD-011	Memories and Experience Records	Preserve selected experience records
PIK-EXP-MOD-012	Explore Recommendations	Personalise eligible discovery
PIK-EXP-MOD-013	Explore Search and Filters	Search and refine experiences
PIK-EXP-MOD-014	Explore Invitations and Participation	Invite and coordinate participants
PIK-EXP-MOD-015	Explore Safety and Preferences	Apply safety, privacy and accessibility controls
The modules are a functional decomposition. They need not become separate screens or backend services.
3. Place Discovery
Module PIK-EXP-MOD-001
Main feature: PIK-EXP-PLC-001 — Place Discovery.

Purpose: Help users discover relevant physical places using location, category, preferences, accessibility needs and other explicitly permitted criteria.
3.1 Place categories
Candidate categories include:
- Restaurants.
- Cafés and coffee shops.
- Dessert shops and bakeries.
- Parks and gardens.
- Shopping areas.
- Cinemas and theatres.
- Museums and galleries.
- Tourist attractions.
- Sports venues.
- Gaming centres.
- Libraries and learning spaces.
- Adventure and outdoor locations.
- Trekking and nature destinations.
- Cultural venues.
- Event venues.
- Other approved public places.
The catalogue should be extensible. A user should not be forced into a fixed category when the desired place is not represented.
3.2 Place Discovery subfeatures
ID	Subfeature	Description
PIK-EXP-PLC-001-SF-001	Place Search	Search for a place
PIK-EXP-PLC-001-SF-002	Category Browsing	Browse by place type
PIK-EXP-PLC-001-SF-003	Nearby Discovery	Discover places near an authorised reference location
PIK-EXP-PLC-001-SF-004	Destination Discovery	Discover places in a selected destination
PIK-EXP-PLC-001-SF-005	Place Details	Display relevant place information
PIK-EXP-PLC-001-SF-006	Place Photos	Display available photographs
PIK-EXP-PLC-001-SF-007	Place Ratings	Display attributed third-party or platform-supported ratings
PIK-EXP-PLC-001-SF-008	Place Filters	Refine place results
PIK-EXP-PLC-001-SF-009	Map Discovery	Explore places geographically
PIK-EXP-PLC-001-SF-010	Place Saving	Save a place for later
PIK-EXP-PLC-001-SF-011	Place Comparison	Compare eligible places
PIK-EXP-PLC-001-SF-012	Place Availability Information	Display sourced opening or availability information
PIK-EXP-PLC-001-SF-013	Directions Handoff	Open directions through an external navigation provider
PIK-EXP-PLC-001-SF-014	Place Feedback	Collect permitted user feedback
PIK-EXP-PLC-001-SF-015	Place Reporting	Report incorrect or unsafe listings
3.3 Search and discovery microfeatures
- Enter place name.
- Enter category or activity.
- Select destination.
- Select distance range.
- Select a permitted reference location.
- Request location permission when needed.
- Use manually selected location when permission is declined.
- Display location accuracy where relevant.
- Select map or list presentation.
- Sort results.
- Apply filters.
- Clear filters.
- Open place details.
- View place images.
- View sourced address.
- View sourced contact details where available.
- View opening hours where available.
- View rating and review provenance.
- Save place.
- Remove saved place.
- Share eligible place reference.
- Report incorrect place details.
3.4 Place filtering
Candidate filters:
Filter	Example
Category	Café, restaurant, park
Distance	Nearby, selected radius
Price	Budget range
Rating	Minimum sourced rating
Opening hours	Open at a selected time, if reliable data exists
Accessibility	Wheelchair access or other supported accessibility information
Environment	Indoor, outdoor, quiet, lively
Group suitability	Solo, small group, larger group
Activity suitability	Conversation, entertainment, exercise, learning
Dietary information	User-selected dietary requirements where supported by reliable venue data
Language	User-selected language preference where reliable information exists
A filter should not appear as a factual guarantee when the underlying provider has not verified the information.
3.5 Place detail page
A place detail page may include:
- Name.
- Category.
- Address.
- Map location.
- Photos.
- Description.
- Opening hours.
- Contact details.
- Website or external listing.
- Price indication.
- Rating and source.
- Accessibility information.
- Relevant facilities.
- Available activities.
- Directions link.
- Save control.
- Share control.
- Add to plan control.
- Report incorrect information.
3.6 Location privacy
Location access must be purpose-specific and user-controlled.

Requirements:
- Nearby discovery must not silently activate continuous location tracking.
- Users may enter a destination manually.
- Precise location must not be disclosed to another user merely because they are planning an activity together.
- Sharing a meeting point requires an explicit action.
- Location permission may be revoked.
- A saved place does not imply that the user visited it.
- Location history must not be used to infer private routines or relationships without an explicitly approved, lawful and consent-based purpose.
3.7 Place discovery acceptance criteria
- Users can search without granting precise location access.
- Search results identify their source where practical.
- Place details distinguish verified information from estimates or unavailable fields.
- Filters operate on available data rather than inventing attributes.
- Place sharing does not expose the user's current location.
- Saving a place does not create a shared plan automatically.
- Directions use an explicit external handoff.
- Incorrect or unsafe place information can be reported.
4. Restaurant and Café Discovery
Module PIK-EXP-MOD-002
Main feature: PIK-EXP-RES-001 — Restaurant and Café Discovery.

Purpose: Help users identify food and beverage venues suitable for their preferences, budget, destination and planned occasion.
4.1 Restaurant and café subfeatures
ID	Subfeature	Description
PIK-EXP-RES-001-SF-001	Restaurant Search	Search restaurants
PIK-EXP-RES-001-SF-002	Café Search	Search cafés
PIK-EXP-RES-001-SF-003	Cuisine Discovery	Discover by cuisine
PIK-EXP-RES-001-SF-004	Price Filtering	Filter by expected spend
PIK-EXP-RES-001-SF-005	Dietary Preference Filtering	Filter by selected dietary needs
PIK-EXP-RES-001-SF-006	Ambience Filtering	Filter by venue atmosphere
PIK-EXP-RES-001-SF-007	Occasion Suggestions	Suggest venues for an occasion
PIK-EXP-RES-001-SF-008	Menu Information	Display sourced menu information
PIK-EXP-RES-001-SF-009	Opening-Hour Information	Display sourced hours
PIK-EXP-RES-001-SF-010	Reservation Handoff	Link to an available booking provider
PIK-EXP-RES-001-SF-011	Food Experience Saving	Save a restaurant or café
PIK-EXP-RES-001-SF-012	Dining Plan Creation	Add a venue to a shared plan
4.2 Cuisine and food preferences
Candidate preferences:
- Indian regional cuisines.
- South Indian.
- North Indian.
- Andhra.
- Punjabi.
- Italian.
- Chinese.
- Japanese.
- Korean.
- Thai.
- Mediterranean.
- Middle Eastern.
- Mexican.
- Continental.
- Bakery and desserts.
- Vegetarian.
- Vegan.
- Other user-defined categories.
This is a discovery taxonomy, not a statement about a user's identity or cultural background.
4.3 Dietary and accessibility controls
Users may optionally specify:
- Vegetarian preference.
- Vegan preference.
- Food allergies.
- Dietary restrictions.
- Religious or personal food restrictions.
- Preferred cuisines.
- Ingredient exclusions.
- Accessibility needs.
Important: A venue listing or menu label is not a guarantee that food is free from an allergen or cross-contamination. Pik must communicate the limitations of third-party information and encourage direct confirmation with the venue where safety depends on it.
4.4 Dining recommendation inputs
Permitted recommendation criteria may include:
- Selected location or destination.
- Preferred cuisine.
- Budget range.
- Chosen occasion.
- Group size.
- Selected ambience.
- Dietary preferences.
- Accessibility requirements.
- User-selected time.
- Sourced opening hours.
- Available external booking information.
Do not infer dietary restrictions from religion, name, language, location or photographs.
4.5 Reservation and ordering boundaries
Explore may:
- Display available reservation information from a supported provider.
- Link to a restaurant's reservation page.
- Handoff to an external booking service.
- Record a user's manually confirmed booking details in a plan.
Explore does not automatically:
- Guarantee a table.
- Confirm restaurant availability without a real provider confirmation.
- Process restaurant payments.
- Manage refunds.
- Operate food delivery.
- Guarantee dietary safety.
Any direct booking or payment integration is a separate scope and legal decision.
5. Activity Discovery
Module PIK-EXP-MOD-003
Main feature: PIK-EXP-ACT-001 — Activity Discovery.

Purpose: Help users discover activities they can enjoy individually or with other participants.
5.1 Activity categories
- Outdoor activities.
- Indoor entertainment.
- Sports.
- Gaming.
- Creative workshops.
- Art and photography.
- Learning experiences.
- Food experiences.
- Music and performances.
- Movies.
- Fitness activities.
- Adventure activities.
- Nature experiences.
- Cultural activities.
- Volunteering.
- Local exploration.
- Relaxation and leisure.
5.2 Activity subfeatures
ID	Subfeature	Description
PIK-EXP-ACT-001-SF-001	Activity Search	Search activities
PIK-EXP-ACT-001-SF-002	Activity Categories	Browse activity types
PIK-EXP-ACT-001-SF-003	Activity Recommendations	Receive relevant suggestions
PIK-EXP-ACT-001-SF-004	Activity Details	View activity information
PIK-EXP-ACT-001-SF-005	Difficulty Information	Display sourced difficulty
PIK-EXP-ACT-001-SF-006	Duration Information	Display expected duration
PIK-EXP-ACT-001-SF-007	Cost Information	Display estimated or sourced costs
PIK-EXP-ACT-001-SF-008	Group Suitability	Display suitable group formats
PIK-EXP-ACT-001-SF-009	Activity Saving	Save activities
PIK-EXP-ACT-001-SF-010	Activity Planning	Add activities to plans
PIK-EXP-ACT-001-SF-011	Activity Completion	Record user-confirmed completion
PIK-EXP-ACT-001-SF-012	Activity Feedback	Collect optional feedback
5.3 Activity detail fields
- Activity name.
- Category.
- Description.
- Location.
- Duration.
- Estimated cost.
- Required equipment.
- Difficulty.
- Age restrictions, where relevant.
- Accessibility information.
- Group size.
- Provider or organiser.
- Booking requirement.
- Safety considerations.
- Cancellation conditions, if supplied.
- External information link.
5.4 Activity recommendation rules
Recommendations should consider:
- User-selected interests.
- Activity type.
- Location and distance preference.
- Budget.
- Time available.
- Physical accessibility requirements.
- Group size.
- Experience level.
- Weather or seasonal information only when supported by a reliable data source.
A user selecting trekking as an interest must not be assumed to have advanced mountaineering experience. Activity suitability should be based on explicit preferences and verified requirements, not inferred ability.
6. Dates and Shared Experiences
Module PIK-EXP-MOD-004
Main feature: PIK-EXP-DAT-001 — Date and Shared Experience Suggestions.

Purpose: Help users plan enjoyable shared activities when they voluntarily want to spend time together.

This capability must support friendship, dating, family or group activities where appropriate. It must not assume that every shared plan is romantic.
6.1 Date and experience subfeatures
ID	Subfeature	Description
PIK-EXP-DAT-001-SF-001	Occasion Selection	Select an occasion
PIK-EXP-DAT-001-SF-002	Shared Preference Collection	Collect participants' selected preferences
PIK-EXP-DAT-001-SF-003	Date Idea Recommendations	Suggest experiences
PIK-EXP-DAT-001-SF-004	Budget Coordination	Compare agreed budget ranges
PIK-EXP-DAT-001-SF-005	Time Coordination	Identify mutually suitable time options
PIK-EXP-DAT-001-SF-006	Venue Selection	Select a venue
PIK-EXP-DAT-001-SF-007	Activity Combination	Combine multiple activities
PIK-EXP-DAT-001-SF-008	Shared Plan Creation	Create an agreed plan
PIK-EXP-DAT-001-SF-009	Plan Invitation	Invite participants
PIK-EXP-DAT-001-SF-010	Plan Confirmation	Record participant confirmation
PIK-EXP-DAT-001-SF-011	Plan Changes	Modify agreed plans
PIK-EXP-DAT-001-SF-012	Plan Cancellation	Cancel a plan
6.2 Occasion types
- First meeting.
- Friendship meetup.
- Casual outing.
- Birthday.
- Anniversary.
- Celebration.
- Movie outing.
- Food outing.
- Outdoor activity.
- Group experience.
- Travel experience.
- User-defined occasion.
The user must choose the occasion or explicitly accept a suggestion. Pik must not infer that a first meeting is a date or that a birthday plan represents a romantic commitment.
6.3 Shared preference inputs
- Preferred activity.
- Preferred venue type.
- Budget range.
- Time availability.
- Destination.
- Travel distance.
- Accessibility requirements.
- Dietary preferences.
- Indoor or outdoor preference.
- Group size.
- Optional atmosphere preference.
Only information shared for that planning purpose should be used in the recommendation.
6.4 Shared experience workflow
#chatgpt-mermaid-_r_9nv_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9nv_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9nv_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9nv_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9nv_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9nv_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9nv_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9nv_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9nv_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9nv_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9nv_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9nv_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9nv_ p{margin:0;}#chatgpt-mermaid-_r_9nv_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9nv_ .label text,#chatgpt-mermaid-_r_9nv_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ .node rect,#chatgpt-mermaid-_r_9nv_ .node circle,#chatgpt-mermaid-_r_9nv_ .node ellipse,#chatgpt-mermaid-_r_9nv_ .node polygon,#chatgpt-mermaid-_r_9nv_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ .rough-node .label text,#chatgpt-mermaid-_r_9nv_ .node .label text,#chatgpt-mermaid-_r_9nv_ .image-shape .label,#chatgpt-mermaid-_r_9nv_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9nv_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ .rough-node .label,#chatgpt-mermaid-_r_9nv_ .node .label,#chatgpt-mermaid-_r_9nv_ .image-shape .label,#chatgpt-mermaid-_r_9nv_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9nv_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9nv_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9nv_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9nv_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9nv_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9nv_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9nv_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9nv_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9nv_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9nv_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9nv_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9nv_ .icon-shape,#chatgpt-mermaid-_r_9nv_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9nv_ .icon-shape p,#chatgpt-mermaid-_r_9nv_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9nv_ .icon-shape .label rect,#chatgpt-mermaid-_r_9nv_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9nv_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9nv_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9nv_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9nv_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9nv_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9nv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9nv_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9nv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9nv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9nv_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9nv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9nv_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9nv_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9nv_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9nv_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9nv_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ .node rect,#chatgpt-mermaid-_r_9nv_ .node circle,#chatgpt-mermaid-_r_9nv_ .node ellipse,#chatgpt-mermaid-_r_9nv_ .node polygon,#chatgpt-mermaid-_r_9nv_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9nv_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9nv_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9nv_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9nv_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9nv_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Start Shared ExperienceSelect Occasion or ActivityChoose ParticipantsCollect Voluntary PreferencesGenerate Eligible SuggestionsReview OptionsSelect Proposed PlanSend InvitationParticipant ResponseRecord ConfirmationUpdate ProposalDeclinedPlan ActiveUpdate or CancelAcceptSuggest ChangesDecline
6.5 Consent and autonomy
- An invitation is not an accepted plan.
- Silence is not acceptance.
- A declined invitation must not trigger repeated pressure.
- Each participant can express availability independently.
- A participant may leave a plan where appropriate.
- A plan must not automatically change relationship status.
- Sharing a plan must not reveal a participant's location history.
- Any live location sharing requires separate explicit permission.
6.6 Budget coordination
A shared budget is a planning preference, not a debt.

Potential capabilities:
- Set an estimated overall budget.
- Set an optional individual budget range.
- Compare cost estimates.
- Record an agreed split if participants explicitly choose.
- Display actual costs entered by participants.
- Link to the separate shared-expenses functionality owned by Connect, where relevant.
Explore must not create an obligation to pay merely because a person accepted an invitation.
7. Event Discovery
Module PIK-EXP-MOD-005
Main feature: PIK-EXP-EVT-001 — Event Discovery.

Purpose: Help users discover public and eligible events that may interest them.
7.1 Event categories
- Concerts.
- Music festivals.
- Sports events.
- Cricket matches.
- Theatre.
- Film screenings.
- Cultural programmes.
- College events.
- Workshops.
- Conferences.
- Exhibitions.
- Community events.
- Food festivals.
- Religious or cultural celebrations.
- Outdoor events.
- Local meetups.
7.2 Event subfeatures
- Search events.
- Browse categories.
- Filter by destination.
- Filter by date.
- Filter by cost.
- View event details.
- View organiser details.
- View event schedule.
- Save event.
- Add event to plan.
- Share event.
- View external ticket information.
- Handoff to ticket provider.
- Track manually confirmed attendance.
- Report inaccurate event information.
7.3 Event information model
- Event identity.
- Name.
- Description.
- Category.
- Organiser.
- Venue.
- Address.
- Start and end time.
- Time zone.
- Age restrictions.
- Price information.
- Accessibility.
- Capacity information where sourced.
- Ticketing provider.
- Cancellation information.
- External source.
- Last-updated time.
7.4 Event lifecycle
#chatgpt-mermaid-_r_9o0_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9o0_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o0_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o0_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o0_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9o0_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9o0_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9o0_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9o0_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9o0_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9o0_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o0_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o0_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9o0_ p{margin:0;}#chatgpt-mermaid-_r_9o0_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o0_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o0_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o0_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o0_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o0_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9o0_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9o0_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9o0_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o0_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o0_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o0_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o0_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o0_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o0_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o0_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9o0_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o0_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o0_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o0_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o0_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o0_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o0_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o0_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o0_ .cluster-label,#chatgpt-mermaid-_r_9o0_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o0_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o0_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o0_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9o0_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o0_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9o0_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o0_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o0_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9o0_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o0_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o0_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9o0_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9o0_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o0_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9o0_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o0_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9o0_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9o0_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9o0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9o0_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9o0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9o0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o0_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9o0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o0_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DiscoveredSavedPlannedAttendingCancelledAttendedUnavailableUser confirmsUser confirms
7.5 Event data quality
Events frequently change. Pik should:
- Display the source.
- Display when information was last updated where practical.
- Distinguish scheduled from cancelled events.
- Avoid presenting old event information as current.
- Revalidate external links.
- Clearly distinguish an event being saved from a ticket being purchased.
- Avoid claiming ticket availability without current provider information.
Ticket purchase, refund handling and event operations remain external unless separately approved.
8. Travel and Trip Discovery
Module PIK-EXP-MOD-006
Main feature: PIK-EXP-TRV-001 — Travel and Trip Discovery.

Purpose: Help users discover destinations, trip ideas and activities, and organise travel plans individually or with other participants.
8.1 Travel subfeatures
ID	Subfeature	Description
PIK-EXP-TRV-001-SF-001	Destination Discovery	Discover destinations
PIK-EXP-TRV-001-SF-002	Destination Profiles	View destination information
PIK-EXP-TRV-001-SF-003	Trip Ideas	Explore trip suggestions
PIK-EXP-TRV-001-SF-004	Budget Planning	Estimate trip budgets
PIK-EXP-TRV-001-SF-005	Duration Planning	Select trip length
PIK-EXP-TRV-001-SF-006	Itinerary Planning	Organise trip activities
PIK-EXP-TRV-001-SF-007	Accommodation Discovery	Discover accommodation information
PIK-EXP-TRV-001-SF-008	Transport Information	View transport options
PIK-EXP-TRV-001-SF-009	Travel Checklist	Organise preparation items
PIK-EXP-TRV-001-SF-010	Shared Trip Planning	Plan with other participants
PIK-EXP-TRV-001-SF-011	Travel Saving	Save destinations and trips
PIK-EXP-TRV-001-SF-012	Trip Status	Track a user's selected trip status
PIK-EXP-TRV-001-SF-013	Travel Information Handoff	Open external travel providers
8.2 Destination profile
Candidate fields:
- Destination name.
- Country and region.
- Description.
- Destination category.
- Recommended activity types.
- Seasonal considerations.
- Travel duration suggestions.
- Cost estimate.
- Accessibility information.
- Local transport information.
- Accommodation references.
- Safety information from appropriate sources.
- Local cultural considerations.
- Source and update time.
8.3 Trip planning inputs
- Origin selected by the user.
- Destination.
- Travel dates.
- Trip duration.
- Number of participants.
- Budget range.
- Travel style.
- Activity preferences.
- Accommodation preferences.
- Accessibility requirements.
- Transport preferences.
- Required documents or preparation reminders, where reliable and appropriately sourced.
8.4 Trip itinerary capabilities
- Create trip.
- Add destination.
- Add activity.
- Add venue.
- Add event.
- Arrange itinerary order.
- Add date and time.
- Add travel notes.
- Add participant.
- Invite participant.
- Confirm participant.
- Edit itinerary.
- Remove itinerary item.
- Export or share itinerary where supported.
- Mark activity completed.
- Archive trip.
8.5 Travel safety boundaries
Pik must not:
- Guarantee destination safety.
- Provide emergency-response services.
- Guarantee visa eligibility.
- Guarantee entry into a country.
- Replace official travel advisories.
- Guarantee transport or accommodation availability.
- Automatically share a traveller's location.
It may link to relevant official information and external providers. Important travel claims should be dated and sourced.
8.6 External dependencies
- Place and map providers.
- Travel information providers.
- Weather services where needed.
- Accommodation listings.
- Transport information.
- External booking providers.
- Currency conversion services.
- Official government travel information.
- Calendar and notification services.
Each integration needs a defined data source, licensing position, failure strategy and user-facing limitation.
9. Festivals and Cultural Experiences
Module PIK-EXP-MOD-007
Main feature: PIK-EXP-FES-001 — Festival and Cultural Experience Discovery.

Purpose: Help users discover, remember and participate in festivals, cultural occasions and related activities.
9.1 Cultural experience subfeatures
- Festival calendar.
- Regional festival discovery.
- Cultural event discovery.
- Festival detail pages.
- Personal festival preferences.
- Celebration preferences.
- Festival reminders.
- Festival activity ideas.
- Outfit ideas.
- Food and venue suggestions.
- Trip and visit planning.
- Shared celebration planning.
- Cultural learning resources.
- Festival memory collection.
9.2 Festival categories
- National and public holidays.
- Regional festivals.
- Religious festivals.
- Cultural celebrations.
- Seasonal celebrations.
- Community celebrations.
- International cultural events.
- Local fairs and festivals.
9.3 Critical preference separation
Pik must separate:
1. Belief or affiliation: Sensitive personal information and not required for participation.
2. Celebration preference: Whether a user wants to participate in a particular event.
3. Cultural interest: Whether a user wants to learn about or explore a culture.
4. Reminder preference: Whether a user wants notifications about a particular occasion.
These are not interchangeable.

A person may enjoy Diwali, Christmas, Eid, Holi, Pongal, Onam or another festival without belonging to a particular religion or community. A person may also choose not to celebrate a festival associated with their background.

The product must not infer belief from:
- Name.
- Location.
- Language.
- Clothing.
- Photographs.
- Friends.
- Previous festival participation.
9.4 Festival preference microfeatures
- Browse festival.
- Search festival.
- View description.
- Select interest.
- Select celebration preference.
- Select reminder preference.
- Select reminder date.
- Mute festival reminders.
- Add festival to calendar.
- Discover related activities.
- Save cultural experience.
- Invite others to an activity.
- Remove preference.
- Review and update preferences.
9.5 Festival data requirements
- Festival name.
- Alternate names.
- Description.
- Category.
- Relevant regions.
- Date or date range.
- Calendar system where applicable.
- Whether date varies annually.
- Source.
- Cultural context.
- Optional public-event references.
- Update status.
Dates must not be hard-coded as permanently fixed when they vary by lunar calendar, regional observance or official announcement.
10. Outfit and Occasion Coordination
Module PIK-EXP-MOD-008
Main feature: PIK-EXP-OUT-001 — Outfit and Occasion Coordination.

Purpose: Help users plan suitable clothing and appearance for selected activities, occasions, weather conditions and personal preferences.

This module is an optional lifestyle-planning capability, not a body-image or attractiveness-scoring system.
10.1 Outfit subfeatures
- Occasion selection.
- Activity-based outfit suggestions.
- Weather-aware outfit suggestions.
- Colour coordination.
- Clothing category suggestions.
- Existing wardrobe preferences.
- Shared outfit planning.
- Packing suggestions.
- Outfit saving.
- Outfit checklist.
- Cultural and dress-code information.
- Optional grooming checklist.
10.2 Occasion categories
- Casual outing.
- Café visit.
- Restaurant visit.
- Date.
- Wedding.
- Festival.
- College event.
- Formal event.
- Business event.
- Travel.
- Trekking.
- Sports.
- Beach or outdoor activity.
- User-defined occasion.
10.3 Outfit recommendation inputs
- User-selected style.
- Occasion.
- Activity.
- Weather data where available.
- Formality level.
- Clothing preferences.
- Comfort requirements.
- Budget.
- User-entered wardrobe items.
- Cultural or venue dress-code information where sourced.
10.4 Outfit microfeatures
- Select occasion.
- Select activity.
- Select style preference.
- Select colour preference.
- Enter clothing items.
- Add wardrobe item.
- Remove wardrobe item.
- Select weather context.
- View outfit combinations.
- Save outfit.
- Create packing checklist.
- Share optional outfit idea.
- Add outfit to trip plan.
- Dismiss recommendation.
10.5 Privacy and inclusion
- Do not rate attractiveness.
- Do not infer gender identity from clothing.
- Do not impose gendered outfit rules.
- Do not shame users about appearance, body shape or weight.
- Do not assume that a user owns recommended items.
- Provide comfortable and accessible alternatives.
- Make cultural dress-code information descriptive rather than prescriptive.
Part B — Shared planning and experiences
11. Shared Planning
Module PIK-EXP-MOD-009
Main feature: PIK-EXP-PLN-001 — Shared Experience Planning.

Purpose: Provide a common place to organise an activity, outing, event or trip with other participants.

Shared Planning is the coordination layer connecting Explore discoveries to real-world plans.
11.1 Planning subfeatures
ID	Subfeature	Description
PIK-EXP-PLN-001-SF-001	Create Plan	Start a new plan
PIK-EXP-PLN-001-SF-002	Plan Details	Define purpose and description
PIK-EXP-PLN-001-SF-003	Participant Selection	Select participants
PIK-EXP-PLN-001-SF-004	Invitations	Invite participants
PIK-EXP-PLN-001-SF-005	Availability Collection	Collect optional availability
PIK-EXP-PLN-001-SF-006	Date and Time Selection	Select proposed schedule
PIK-EXP-PLN-001-SF-007	Place Selection	Select a venue or meeting point
PIK-EXP-PLN-001-SF-008	Activity Selection	Add planned activities
PIK-EXP-PLN-001-SF-009	Budget Preferences	Record agreed estimates
PIK-EXP-PLN-001-SF-010	Plan Confirmation	Confirm participation
PIK-EXP-PLN-001-SF-011	Plan Editing	Modify an active plan
PIK-EXP-PLN-001-SF-012	Plan Cancellation	Cancel a plan
PIK-EXP-PLN-001-SF-013	Plan Reminders	Send permitted reminders
PIK-EXP-PLN-001-SF-014	Plan Discussion Handoff	Open the relevant Chat conversation
PIK-EXP-PLN-001-SF-015	Plan Completion	Record completion
PIK-EXP-PLN-001-SF-016	Plan Feedback	Collect optional feedback
PIK-EXP-PLN-001-SF-017	Plan Archive	Preserve completed or cancelled plan records
11.2 Plan creation microfeatures
- Open plan creation.
- Select plan type.
- Enter plan title.
- Add description.
- Select individual or group context.
- Select participants.
- Choose destination.
- Add activities.
- Select proposed date.
- Select proposed time.
- Select time zone.
- Add estimated duration.
- Enter optional budget.
- Select visibility.
- Preview plan.
- Save draft.
- Send invitation.
- Display plan status.
11.3 Participant response states
State	Meaning
Invited	Invitation sent
Accepted	Participant accepted
Declined	Participant declined
Suggested change	Participant proposed a modification
Pending	No final response
Withdrawn	Participant withdrew
Removed	Participant was removed by an authorised plan owner
Completed	Plan was completed
Cancelled	Plan was cancelled
A pending invitation must never be interpreted as acceptance.
11.4 Plan lifecycle
#chatgpt-mermaid-_r_9o1_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9o1_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o1_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o1_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o1_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9o1_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9o1_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9o1_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9o1_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9o1_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9o1_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o1_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o1_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9o1_ p{margin:0;}#chatgpt-mermaid-_r_9o1_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o1_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o1_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o1_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o1_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o1_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9o1_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9o1_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9o1_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o1_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o1_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o1_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o1_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o1_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o1_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o1_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9o1_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o1_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o1_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o1_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o1_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o1_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o1_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o1_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o1_ .cluster-label,#chatgpt-mermaid-_r_9o1_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o1_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o1_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o1_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9o1_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o1_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9o1_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o1_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o1_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9o1_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o1_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o1_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9o1_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9o1_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o1_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9o1_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o1_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9o1_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9o1_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9o1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9o1_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9o1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9o1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o1_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9o1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o1_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftProposedAwaitingResponsesConfirmedModifiedDeclinedActiveCompletedCancelledArchived
11.5 Shared plan conflict handling
The system must account for:
- Participants selecting different dates.
- Participants having overlapping commitments.
- A venue becoming unavailable.
- A participant declining.
- A plan owner changing the location.
- An event being cancelled.
- A plan being duplicated.
- A participant leaving a group.
- A participant being blocked by another participant.
- A user revoking location permission.
- A reminder arriving after cancellation.
The plan owner should not be able to silently change a confirmed plan's material details without notifying affected participants.
11.6 Plan permissions
Action	Plan owner	Participant
View plan	Yes	If invited or authorised
Edit title and description	Yes	No, unless delegated
Suggest date or time	Yes	Yes
Confirm attendance	Yes	Yes
Decline invitation	Yes	Yes
Change venue	Yes, with notification	Suggest only unless delegated
Cancel entire plan	Yes	No, but may withdraw
Leave plan	Where applicable	Yes
View private participant details	Only permitted fields	Only permitted fields
Share plan externally	If enabled and authorised	If enabled and authorised
11.7 Plan safety
- Invitations require explicit action.
- Participants can decline without penalty.
- Location sharing is separate from plan participation.
- Private plan details remain restricted.
- Users must be able to report inappropriate invitations.
- Block and account-restriction states must be enforced.
- A plan must not imply romantic interest or exclusivity.
- A plan must not create an automatic financial obligation.
12. Bucket Lists
Module PIK-EXP-MOD-010
Main feature: PIK-EXP-BKT-001 — Bucket List Management.

Purpose: Help users maintain a collection of experiences, destinations, activities and goals they want to pursue.

Bucket Lists can be personal or voluntarily shared.
12.1 Bucket-list subfeatures
- Create bucket list.
- Add item.
- Remove item.
- Edit item.
- Categorise items.
- Set optional target date.
- Set optional location.
- Add notes.
- Add reference image.
- Mark item as completed.
- Reopen completed item.
- Share selected list.
- Collaborate on shared list.
- Add item to plan.
- Archive list.
- Delete list.
12.2 Bucket-list categories
- Travel.
- Adventure.
- Trekking.
- Food.
- Learning.
- Fitness.
- Creative activities.
- Career and professional experiences.
- Cultural experiences.
- Personal milestones.
- Friendship experiences.
- Dating experiences.
- Family experiences.
- User-defined categories.
12.3 Bucket-list item fields
- Item title.
- Description.
- Category.
- Destination or venue reference.
- Estimated cost.
- Optional target date.
- Priority chosen by the user.
- Completion state.
- Notes.
- Supporting media reference.
- Owner.
- Visibility.
- Optional participants.
- Created date.
- Updated date.
12.4 Completion workflow
1. User opens a bucket list.
2. User selects an item.
3. User chooses to mark it completed.
4. Pik asks for confirmation.
5. Completion is recorded.
6. User may optionally add a memory.
7. The item remains in the completed collection.
Completion must be user-confirmed. Pik must not infer that a user completed an activity from location, photographs or other passive signals.
12.5 Shared bucket lists
Shared lists may support:
- Inviting collaborators.
- Accepting or declining collaboration.
- Adding shared items.
- Voting on optional priorities.
- Discussing items through Chat.
- Converting selected items into plans.
- Marking items complete with an appropriate confirmation rule.
The owner must control who can edit, view or remove items.
13. Memories and Experience Records
Module PIK-EXP-MOD-011
Main feature: PIK-EXP-MEM-001 — Experience Memories.

Purpose: Allow users to preserve selected records of activities, outings, trips, events and experiences.

This module complements Social, but it is not a replacement for the Social feed.
13.1 Memory subfeatures
- Create memory.
- Add title.
- Add description.
- Add date.
- Add place reference.
- Add activity reference.
- Attach user-selected media.
- Add participants with appropriate permission.
- Organise memories.
- Search memories.
- Save privately.
- Share a selected memory.
- Add to a trip.
- Add to a bucket-list item.
- Archive memory.
- Delete memory.
13.2 Memory privacy
- Private memories are private by default.
- Participants must not be added to a shared memory without an appropriate permission basis.
- Sharing a memory must not automatically publish it to Social.
- A memory must not reveal hidden participants or precise location information.
- Media ownership and redistribution rules remain applicable.
- Users must be able to remove their participation reference where appropriate.
13.3 Memories versus Social posts
Explore memory	Social post
Primarily personal or selected-group record	Socially published content
Private by default	Audience selected at publication
May contain planning notes	Designed for social expression
Can be linked to plans and trips	Can be linked to Social interactions
Does not require public engagement	Supports reactions, comments and sharing
Completion can be user-confirmed	Publication is the main lifecycle
13.4 Memory lifecycle
Draft → Saved → Organised → Shared (optional) → Archived or Deleted

A memory may remain private throughout its lifecycle.
Part C — Grow pillar
14. Grow master module architecture
Pillar: Grow
Grow supports personal development and voluntarily selected shared goals.

It should be useful even if a person never uses dating, friendship or community features.
14.1 Main module catalogue
Module ID	Module	Responsibility
PIK-GRO-MOD-001	Personal Development	Organise personal growth
PIK-GRO-MOD-002	Grooming and Hygiene	Manage personal-care routines
PIK-GRO-MOD-003	Fitness and Activity Goals	Organise fitness-related goals
PIK-GRO-MOD-004	Learning and Skills	Plan learning activities
PIK-GRO-MOD-005	Habit and Routine Management	Create and manage routines
PIK-GRO-MOD-006	Promises and Commitments	Record voluntary commitments
PIK-GRO-MOD-007	Reminders and Milestones	Manage reminders and progress
PIK-GRO-MOD-008	Challenges and Missions	Support optional structured challenges
PIK-GRO-MOD-009	Games and Playful Progress	Support goal-related games
PIK-GRO-MOD-010	Shared Goals	Coordinate mutual goals
PIK-GRO-MOD-011	Personal Progress Dashboard	Display user-controlled progress
PIK-GRO-MOD-012	Grow Recommendations	Suggest relevant development activities
PIK-GRO-MOD-013	Reflection and Journaling	Support optional self-reflection
PIK-GRO-MOD-014	Grow Privacy and Controls	Protect personal development information
15. Personal Development
Module PIK-GRO-MOD-001
Main feature: PIK-GRO-DEV-001 — Personal Development Planning.

Purpose: Help users define personal objectives, organise steps and review progress.
15.1 Personal development categories
- Personal organisation.
- Communication skills.
- Confidence-building activities.
- Time management.
- Career development.
- Professional skills.
- Learning.
- Creativity.
- Social participation.
- Financial literacy education.
- Personal discipline.
- Self-reflection.
- Reading.
- Language learning.
- Lifestyle organisation.
Pik may support educational and organisational activities. It must not claim to diagnose or treat psychological conditions.
15.2 Subfeatures
ID	Subfeature	Description
PIK-GRO-DEV-001-SF-001	Goal Creation	Create a personal goal
PIK-GRO-DEV-001-SF-002	Goal Categorisation	Assign a goal category
PIK-GRO-DEV-001-SF-003	Goal Description	Define desired outcome
PIK-GRO-DEV-001-SF-004	Milestone Creation	Break a goal into milestones
PIK-GRO-DEV-001-SF-005	Action Planning	Define actionable steps
PIK-GRO-DEV-001-SF-006	Progress Tracking	Record progress
PIK-GRO-DEV-001-SF-007	Goal Review	Review progress
PIK-GRO-DEV-001-SF-008	Goal Adjustment	Change target or schedule
PIK-GRO-DEV-001-SF-009	Goal Completion	Mark goal complete
PIK-GRO-DEV-001-SF-010	Goal Archiving	Archive a goal
15.3 Goal creation microfeatures
- Open goal creation.
- Enter goal title.
- Enter optional description.
- Select category.
- Select goal type.
- Define measurable target where appropriate.
- Define target date optionally.
- Add milestones.
- Add action steps.
- Select reminder preference.
- Choose privacy.
- Preview goal.
- Save goal.
- Edit goal.
- Pause goal.
- Resume goal.
- Complete goal.
- Archive goal.
15.4 Goal types
- Outcome-based goal.
- Activity-based goal.
- Learning goal.
- Routine-based goal.
- Milestone-based goal.
- Experience-based goal.
- Open-ended goal.
Not every goal needs a numerical score or percentage. Some goals are qualitative and should remain so.
15.5 Goal states
#chatgpt-mermaid-_r_9o2_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9o2_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o2_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o2_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o2_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9o2_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9o2_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9o2_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9o2_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9o2_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9o2_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o2_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o2_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9o2_ p{margin:0;}#chatgpt-mermaid-_r_9o2_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o2_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o2_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o2_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o2_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o2_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9o2_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9o2_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9o2_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o2_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o2_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o2_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o2_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o2_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o2_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o2_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9o2_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o2_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o2_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o2_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o2_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o2_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o2_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o2_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o2_ .cluster-label,#chatgpt-mermaid-_r_9o2_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o2_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o2_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o2_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9o2_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o2_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9o2_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o2_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o2_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9o2_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o2_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o2_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9o2_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9o2_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o2_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9o2_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o2_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9o2_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9o2_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9o2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9o2_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9o2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9o2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o2_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9o2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o2_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftActivePausedCompletedAbandonedModifiedArchived
15.6 Personal progress rules
- Progress is based on user-entered or explicitly connected information.
- Users may correct their progress.
- Missing activity is not automatically failure.
- Pausing is not failure.
- Goals may be changed without shame-based messaging.
- Users can disable reminders.
- Progress must not be shared without permission.
- Pik must not assign a psychological score based on completed goals.
16. Grooming and Hygiene
Module PIK-GRO-MOD-002
Main feature: PIK-GRO-GRM-001 — Personal Grooming and Hygiene Planning.

Purpose: Help users organise everyday grooming and hygiene activities through optional checklists and reminders.
16.1 Grooming categories
- General hygiene.
- Bathing routines.
- Oral hygiene.
- Hair care.
- Skincare routines.
- Nail care.
- Shaving or beard grooming.
- Clothing and laundry.
- Personal organisation.
- Occasion preparation.
- Travel hygiene checklists.
16.2 Grooming subfeatures
- Create routine.
- Select routine category.
- Add activity.
- Configure schedule.
- Configure reminder.
- Track completion.
- Pause routine.
- Edit routine.
- Delete routine.
- Create occasion checklist.
- Create travel checklist.
- Save personal-care notes.
- Manage privacy.
16.3 Microfeatures
- Select routine template.
- Create custom routine.
- Add activity.
- Remove activity.
- Set repeat frequency.
- Set preferred time.
- Enable reminder.
- Disable reminder.
- Mark activity complete.
- Skip activity.
- Reschedule activity.
- Pause routine.
- Resume routine.
- View history.
- Edit routine.
- Delete routine.
16.4 Safety and health boundaries
- Grooming suggestions must not diagnose skin or hair conditions.
- Hygiene reminders must not shame or humiliate users.
- The product must not prescribe medical treatments.
- Product recommendations, if ever added, require separate product discovery and commercial governance.
- Sensitive health information must not be collected unnecessarily.
- Personal-care routines must be adjustable or dismissible.
16.5 Grooming acceptance criteria
- Users can create custom routines.
- Reminders are optional.
- A missed reminder does not generate punitive messaging.
- Users can delete routine history according to the applicable data policy.
- The product does not make medical claims.
- Users can pause or change routines without losing unrelated goals.
17. Fitness and Activity Goals
Module PIK-GRO-MOD-003
Main feature: PIK-GRO-FIT-001 — Fitness and Activity Goal Management.

Purpose: Help users organise general fitness and physical activity goals without turning Pik into a clinical health-management system.
17.1 Fitness categories
- Walking.
- Running.
- Cycling.
- Strength training.
- Stretching.
- Yoga and mobility.
- Sports practice.
- General physical activity.
- Outdoor exercise.
- Trekking preparation as a general activity-planning context.
- Personal activity consistency.
17.2 Subfeatures
ID	Subfeature	Description
PIK-GRO-FIT-001-SF-001	Fitness Goal Creation	Define an activity goal
PIK-GRO-FIT-001-SF-002	Activity Selection	Choose an activity
PIK-GRO-FIT-001-SF-003	Schedule Planning	Plan activity sessions
PIK-GRO-FIT-001-SF-004	Session Logging	Record completed sessions
PIK-GRO-FIT-001-SF-005	Progress Review	Review recorded progress
PIK-GRO-FIT-001-SF-006	Routine Management	Maintain activity routines
PIK-GRO-FIT-001-SF-007	Fitness Challenges	Participate in optional challenges
PIK-GRO-FIT-001-SF-008	Shared Activity Goals	Coordinate activity with others
PIK-GRO-FIT-001-SF-009	Activity Integration	Connect supported activity sources
PIK-GRO-FIT-001-SF-010	Fitness Privacy	Control sharing of activity data
17.3 Fitness goal fields
- Goal title.
- Activity type.
- User-defined target.
- Optional frequency.
- Optional duration.
- Optional distance or count.
- Target period.
- Reminder schedule.
- Privacy setting.
- Optional integration reference.
- Progress entries.
- Completion state.
17.4 Fitness microfeatures
- Select activity.
- Create activity target.
- Select frequency.
- Set optional duration.
- Set reminder.
- Record session.
- Edit session.
- Delete incorrect session.
- View progress.
- Pause goal.
- Resume goal.
- Complete goal.
- Share selected milestone.
17.5 Health and safety boundaries
Pik may support general activity organisation, but it must not:
- Diagnose injuries.
- Prescribe treatment.
- Determine whether a user is medically fit.
- Recommend unsafe exercise escalation.
- Interpret activity data as a medical result.
- Shame users for missed workouts.
- Assume a user's physical capacity from appearance or demographic information.
Where third-party health or activity integrations are considered, the product must define explicit consent, data minimisation, security, retention and deletion requirements.
18. Learning and Skills
Module PIK-GRO-MOD-004
Main feature: PIK-GRO-LRN-001 — Learning and Skill Development.

Purpose: Help users organise learning objectives, study sessions, practice and skill-development progress.
18.1 Learning categories
- Academic learning.
- Programming.
- Technology.
- Languages.
- Communication.
- Professional development.
- Creative skills.
- Music.
- Photography.
- Business skills.
- Financial literacy.
- General knowledge.
- Personal interests.
- Practical skills.
18.2 Learning subfeatures
- Create learning goal.
- Select subject.
- Define skill.
- Organise learning resources.
- Create study plan.
- Schedule learning sessions.
- Record study activity.
- Create milestones.
- Track practice.
- Review progress.
- Create revision reminders.
- Share learning goals.
- Participate in group learning activities.
- Link to external learning platforms.
18.3 Learning-plan microfeatures
- Enter subject.
- Enter learning objective.
- Select skill category.
- Add learning resource.
- Add external resource link.
- Create learning milestones.
- Schedule study session.
- Record completed session.
- Add personal notes.
- Set revision reminder.
- Review milestones.
- Adjust study plan.
- Archive learning goal.
18.4 Learning data model
A learning plan may contain:
- Learning objective.
- Skill or subject.
- Resource references.
- Planned sessions.
- Completed sessions.
- Milestones.
- Optional assessment records entered by the user.
- Target date.
- Review notes.
- Privacy configuration.
18.5 Learning boundaries
- Pik does not issue academic qualifications.
- Pik must not misrepresent external course completion.
- External learning credentials must be verified by their issuing provider if represented as verified.
- User-entered progress must be labelled as self-reported.
- Learning streaks must not become coercive.
- Users can use the feature without sharing their progress socially.
19. Habit and Routine Management
Module PIK-GRO-MOD-005
Main feature: PIK-GRO-HAB-001 — Habit and Routine Management.

Purpose: Help users create, maintain, review and adjust voluntary routines.
19.1 Routine categories
- Morning routine.
- Evening routine.
- Study routine.
- Fitness routine.
- Grooming routine.
- Reading routine.
- Language practice.
- Creative practice.
- Personal organisation.
- Social or community activity.
- Custom routines.
19.2 Routine subfeatures
ID	Subfeature	Description
PIK-GRO-HAB-001-SF-001	Routine Creation	Create a routine
PIK-GRO-HAB-001-SF-002	Routine Templates	Select a template
PIK-GRO-HAB-001-SF-003	Activity Management	Add or remove activities
PIK-GRO-HAB-001-SF-004	Frequency Configuration	Set repetition
PIK-GRO-HAB-001-SF-005	Reminder Configuration	Set reminders
PIK-GRO-HAB-001-SF-006	Completion Tracking	Record completion
PIK-GRO-HAB-001-SF-007	Routine History	View recorded history
PIK-GRO-HAB-001-SF-008	Routine Adjustment	Change schedule
PIK-GRO-HAB-001-SF-009	Routine Pause	Temporarily pause
PIK-GRO-HAB-001-SF-010	Routine Archive	Archive a routine
19.3 Routine microfeatures
- Select template.
- Enter routine title.
- Add activity.
- Set order.
- Set frequency.
- Select days.
- Set time.
- Configure notification.
- Set optional completion criteria.
- Save routine.
- Mark activity complete.
- Skip activity.
- Reschedule activity.
- Pause routine.
- Resume routine.
- Edit routine.
- Delete routine.
- Review activity history.
19.4 Routine scheduling
Supported schedule patterns may include:
- Daily.
- Selected weekdays.
- Weekly.
- Monthly.
- Custom intervals.
- One-time routine.
- Flexible schedule.
Users should be able to change frequency without having to delete and recreate a routine.
19.5 Habit tracking safeguards
- Streaks are optional.
- Missing a day does not automatically reset all progress.
- A user can pause without penalty.
- Reminders must be configurable.
- The system must not use shame or fear to increase engagement.
- A completed routine is a user-recorded event, not proof of personal discipline or character.
20. Promises and Voluntary Commitments
Module PIK-GRO-MOD-006
Main feature: PIK-GRO-PRO-001 — Promise and Commitment Management.

Purpose: Help users record voluntary promises, commitments and agreed actions, individually or between consenting participants.

This module must be carefully separated from legal agreements, financial contracts and relationship-status claims.
20.1 Promise categories
- Personal promises.
- Learning commitments.
- Shared activity commitments.
- Friendship commitments.
- Couple or partner commitments.
- Family commitments.
- Project commitments.
- Routine commitments.
- User-defined commitments.
20.2 Promise subfeatures
- Create promise.
- Create personal commitment.
- Invite participant.
- Request acknowledgement.
- Record agreed description.
- Set target date.
- Set reminder.
- Track progress.
- Update commitment.
- Mark completed.
- Mark withdrawn.
- Record mutually agreed change.
- Archive commitment.
- Delete eligible commitment.
20.3 Promise microfeatures
- Enter title.
- Enter description.
- Select personal or shared.
- Select participants.
- Define intended action.
- Select target date.
- Select reminder preferences.
- Preview promise.
- Send invitation.
- Accept or decline.
- Record acknowledgement.
- Edit agreed details.
- Notify participants of changes.
- Record completion.
- Record withdrawal.
- Archive.
20.4 Promise state model
#chatgpt-mermaid-_r_9o3_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9o3_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o3_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o3_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o3_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9o3_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9o3_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9o3_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9o3_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9o3_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9o3_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o3_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o3_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9o3_ p{margin:0;}#chatgpt-mermaid-_r_9o3_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o3_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o3_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o3_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o3_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o3_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9o3_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9o3_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9o3_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o3_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o3_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o3_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o3_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o3_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o3_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o3_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9o3_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o3_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o3_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o3_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o3_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o3_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o3_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o3_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o3_ .cluster-label,#chatgpt-mermaid-_r_9o3_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o3_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o3_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o3_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9o3_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o3_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9o3_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o3_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o3_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9o3_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o3_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o3_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9o3_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9o3_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o3_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9o3_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o3_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9o3_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9o3_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9o3_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9o3_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9o3_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9o3_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o3_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9o3_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o3_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftProposedAwaitingAcknowledgementAcceptedDeclinedActiveUpdatedCompletedWithdrawnArchived
20.5 Promise consent requirements
- A promise created by one person is not automatically a shared promise.
- Each participant must explicitly accept a shared commitment.
- A user can decline.
- A user can withdraw according to the applicable rules.
- Material changes must be visible to affected participants.
- A reminder must not imply that a person has breached a legal contract.
- Pik must not assign guilt, blame or relationship quality based on completion.
- Financial promises must not be treated as debts without an explicit and separately governed agreement.
20.6 Personal and shared commitments
Personal commitment	Shared commitment
Created by one user	Created by one user and accepted by others
Private by default	Visible to accepted participants
User controls completion	Completion follows the agreed confirmation rule
No other user acceptance needed	Explicit acceptance required
Personal reminders	Participant-specific reminders
21. Reminders and Milestones
Module PIK-GRO-MOD-007
Main feature: PIK-GRO-REM-001 — Personal and Shared Reminders.

Purpose: Provide reminders for goals, routines, promises, milestones and selected activities.

Reminder delivery should use the Shared Platform notification infrastructure. Grow owns the reminder context and user-facing configuration for Grow-related items.
21.1 Reminder subfeatures
- Create reminder.
- Edit reminder.
- Delete reminder.
- Set date and time.
- Set recurrence.
- Set time zone.
- Set notification channel.
- Set advance notice.
- Snooze reminder.
- Dismiss reminder.
- Mark related action complete.
- Pause reminders.
- Configure quiet periods.
- Manage overdue reminders.
- View reminder history.
21.2 Reminder microfeatures
- Select reminder source.
- Enter reminder title.
- Add optional description.
- Select date.
- Select time.
- Select time zone.
- Configure recurrence.
- Select delivery preference.
- Configure advance notification.
- Preview reminder.
- Save reminder.
- Deliver eligible notification.
- Snooze.
- Dismiss.
- Mark completed.
- Reschedule.
- Cancel.
- Handle missed delivery.
- Reconcile changes across devices.
21.3 Reminder categories
- Personal goals.
- Learning sessions.
- Fitness activities.
- Grooming routines.
- Hygiene routines.
- Habits.
- Promises.
- Milestones.
- Shared goals.
- Explore plans.
- Bucket-list target dates.
21.4 Reminder state model
Draft → Scheduled → Due → Delivered → Completed / Snoozed / Dismissed / Cancelled / Expired

A reminder being delivered does not mean the associated task was completed.
21.5 Reminder governance
- User controls reminder frequency.
- Users can mute individual reminder categories.
- Quiet periods must be respected.
- Repeated missed reminders must not lead to increasingly aggressive messaging.
- Reminders for shared commitments must respect each participant's notification settings.
- Cancellation of an underlying plan or promise must cancel or update associated reminders.
- The system must not send reminders after the user has deleted the relevant item, subject to legally required retention and operational constraints.
22. Challenges and Missions
Module PIK-GRO-MOD-008
Main feature: PIK-GRO-CHL-001 — Personal and Shared Challenges.

Purpose: Offer optional structured activities that help users practise a skill, build a routine or pursue a selected goal.
22.1 Challenge categories
- Learning challenges.
- Reading challenges.
- Fitness challenges.
- Creative challenges.
- Photography challenges.
- Language practice.
- Personal organisation.
- Social participation.
- Outdoor experiences.
- Shared activity challenges.
- Custom user-created challenges.
22.2 Challenge subfeatures
ID	Subfeature	Description
PIK-GRO-CHL-001-SF-001	Challenge Discovery	Browse challenges
PIK-GRO-CHL-001-SF-002	Challenge Details	View requirements
PIK-GRO-CHL-001-SF-003	Challenge Participation	Join a challenge
PIK-GRO-CHL-001-SF-004	Challenge Creation	Create a custom challenge
PIK-GRO-CHL-001-SF-005	Challenge Scheduling	Set a challenge period
PIK-GRO-CHL-001-SF-006	Task Completion	Record completed tasks
PIK-GRO-CHL-001-SF-007	Progress Tracking	Track progress
PIK-GRO-CHL-001-SF-008	Shared Challenges	Participate with others
PIK-GRO-CHL-001-SF-009	Challenge Completion	Complete or end challenge
PIK-GRO-CHL-001-SF-010	Challenge Review	Review the experience
22.3 Challenge microfeatures
- Browse challenge catalogue.
- Filter by category.
- View duration.
- View task requirements.
- View difficulty information where meaningful.
- Review optional participation requirements.
- Join challenge.
- Decline challenge.
- Leave challenge.
- Set personal schedule.
- Record task completion.
- Add optional notes.
- View progress.
- Pause challenge.
- Complete challenge.
- Archive challenge.
- Report inappropriate challenge.
22.4 Challenge lifecycle
#chatgpt-mermaid-_r_9o4_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9o4_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o4_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o4_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o4_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9o4_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9o4_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9o4_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9o4_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9o4_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9o4_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o4_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o4_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9o4_ p{margin:0;}#chatgpt-mermaid-_r_9o4_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o4_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o4_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o4_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o4_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o4_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9o4_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9o4_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9o4_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o4_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9o4_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o4_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9o4_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o4_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o4_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o4_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9o4_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o4_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o4_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o4_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9o4_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o4_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o4_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o4_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o4_ .cluster-label,#chatgpt-mermaid-_r_9o4_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o4_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o4_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o4_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9o4_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o4_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9o4_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9o4_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o4_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9o4_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o4_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9o4_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9o4_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9o4_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9o4_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9o4_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o4_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9o4_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9o4_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9o4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9o4_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9o4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9o4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o4_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9o4_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o4_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}AvailableJoinedDeclinedActivePausedCompletedLeftExpiredArchived
22.5 Challenge safety
- Challenges must not encourage dangerous activities.
- Physical activity challenges must not pressure users to exceed their capacity.
- No punitive leaderboards for health-related activity.
- No public ranking of sensitive personal development information.
- Users must be able to leave.
- User-created challenges must follow platform policy.
- The product must not imply that challenge completion proves a personal trait.
23. Games and Playful Progress
Module PIK-GRO-MOD-009
Main feature: PIK-GRO-GAM-001 — Grow Games and Playful Progress.

Purpose: Use optional playful interactions to make selected learning, personal goals and shared activities more engaging.

This module must coordinate with Chat's chat-game features rather than duplicating them.
23.1 Candidate game types
- General knowledge quizzes.
- Language vocabulary games.
- Memory games.
- Learning quizzes.
- Creative prompts.
- Collaborative missions.
- Habit-related mini challenges.
- Goal-based cooperative games.
- Shared activity games.
- Icebreaker activities where appropriate.
23.2 Subfeatures
- Game discovery.
- Game selection.
- Game rules.
- Solo game session.
- Shared game session.
- Game invitation.
- Session state.
- Score or progress.
- Completion.
- Replay.
- Game history.
- Game privacy.
- Game reporting.
23.3 Game microfeatures
- Browse games.
- View instructions.
- Start session.
- Select difficulty where applicable.
- Invite participant.
- Accept or decline invitation.
- Begin round.
- Record response.
- Validate response.
- Update session state.
- Display progress.
- Complete session.
- Offer replay.
- Exit session.
- Report inappropriate game content.
23.4 Game ownership boundaries
Game context	Owner
Game embedded in a private Chat conversation	Chat
Standalone learning or goal game	Grow
Community-wide game or competition	Social, with Chat integration as needed
Game recommendation	Pik Pulse
AI-generated game prompt	Pik AI, subject to approval
Safety and abuse policy	Pik Trust
Game session notifications	Shared Platform
23.5 Game safeguards
- No gambling mechanics.
- No coercive streaks.
- No manipulative rewards.
- No paid chance-based rewards without separate review.
- No public disclosure of personal goal progress by default.
- No game result used to score relationship quality.
- No competitive design that pressures users to reveal sensitive information.
24. Shared Goals
Module PIK-GRO-MOD-010
Main feature: PIK-GRO-SHR-001 — Shared Goal Management.

Purpose: Allow two or more consenting participants to define and work towards a shared goal.
24.1 Shared goal examples
- Learn a language together.
- Complete a reading list.
- Plan a trip.
- Visit a set of destinations.
- Practise a creative activity.
- Build a shared fitness routine.
- Complete a project.
- Organise a shared event.
- Work towards a mutually agreed experience.
- Maintain a shared activity routine.
24.2 Shared-goal subfeatures
- Create shared goal.
- Invite participants.
- Accept or decline participation.
- Define shared objective.
- Define responsibilities.
- Create milestones.
- Assign optional tasks.
- Set schedule.
- Set reminders.
- Track individual progress.
- Track shared progress.
- Record changes.
- Pause goal.
- Withdraw participant.
- Complete goal.
- Archive goal.
24.3 Shared-goal data fields
- Goal title.
- Description.
- Goal category.
- Owner.
- Participants.
- Participant permissions.
- Shared target.
- Individual targets, if applicable.
- Milestones.
- Tasks.
- Task owners.
- Schedule.
- Reminder preferences.
- Progress entries.
- Completion rules.
- Privacy settings.
- Change history.
24.4 Shared-goal acceptance workflow
#chatgpt-mermaid-_r_9o5_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9o5_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o5_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o5_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o5_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9o5_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9o5_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9o5_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9o5_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9o5_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o5_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o5_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9o5_ p{margin:0;}#chatgpt-mermaid-_r_9o5_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9o5_ .label text,#chatgpt-mermaid-_r_9o5_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ .node rect,#chatgpt-mermaid-_r_9o5_ .node circle,#chatgpt-mermaid-_r_9o5_ .node ellipse,#chatgpt-mermaid-_r_9o5_ .node polygon,#chatgpt-mermaid-_r_9o5_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ .rough-node .label text,#chatgpt-mermaid-_r_9o5_ .node .label text,#chatgpt-mermaid-_r_9o5_ .image-shape .label,#chatgpt-mermaid-_r_9o5_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9o5_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ .rough-node .label,#chatgpt-mermaid-_r_9o5_ .node .label,#chatgpt-mermaid-_r_9o5_ .image-shape .label,#chatgpt-mermaid-_r_9o5_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9o5_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9o5_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o5_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o5_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9o5_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o5_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o5_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o5_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9o5_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9o5_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o5_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9o5_ .icon-shape,#chatgpt-mermaid-_r_9o5_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o5_ .icon-shape p,#chatgpt-mermaid-_r_9o5_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9o5_ .icon-shape .label rect,#chatgpt-mermaid-_r_9o5_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o5_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9o5_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9o5_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9o5_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9o5_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9o5_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o5_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9o5_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o5_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9o5_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9o5_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9o5_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9o5_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ .node rect,#chatgpt-mermaid-_r_9o5_ .node circle,#chatgpt-mermaid-_r_9o5_ .node ellipse,#chatgpt-mermaid-_r_9o5_ .node polygon,#chatgpt-mermaid-_r_9o5_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9o5_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9o5_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9o5_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9o5_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o5_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}Create Shared GoalDefine GoalInvite ParticipantsParticipant ResponseParticipant JoinsNo MembershipDefine MilestonesAssign Optional TasksRecord ProgressGoal ReviewAgree ChangesConfirm CompletionArchive GoalAcceptDeclineContinueModifyComplete
24.5 Shared progress rules
- Individual progress is visible only according to the agreed permissions.
- Shared progress does not automatically expose private notes.
- Participants may correct their entries.
- Task ownership must be explicit.
- Shared completion must follow a predefined or mutually agreed rule.
- A participant leaving must not silently delete another participant's work.
- Shared goals must not be interpreted as relationship commitments unless participants explicitly define them that way.
25. Reflection and Journaling
Module PIK-GRO-MOD-013
Main feature: PIK-GRO-JRN-001 — Personal Reflection and Journaling.

Purpose: Give users an optional private space to record thoughts, learning reflections, experiences and goal reviews.

This is a proposed supporting module because reflection can support the Grow workflows, but it should not become an unbounded collection of sensitive personal information.
25.1 Subfeatures
- Create journal entry.
- Add title.
- Add text.
- Associate with goal.
- Associate with routine.
- Associate with learning session.
- Add optional mood label selected by user.
- Search entries.
- Edit entry.
- Delete entry.
- Archive entry.
- Export entries where supported.
- Configure privacy.
- Disable journaling.
25.2 Journal safeguards
- Private by default.
- No automatic sharing with friends or partners.
- No covert AI analysis.
- No psychological diagnosis.
- AI summarisation, if approved later, must be user-initiated and context-specific.
- Users must be able to review and correct generated summaries.
- Journal data must not be used for relationship scoring or advertising profiles.
- Retention and deletion policies must be clearly disclosed.
26. Personal Progress Dashboard
Module PIK-GRO-MOD-011
Main feature: PIK-GRO-DASH-001 — Grow Progress Dashboard.

Purpose: Present the user's selected goals, routines, commitments, learning progress and milestones in one manageable view.
26.1 Dashboard subfeatures
- Active goals.
- Upcoming milestones.
- Today's routines.
- Learning sessions.
- Fitness activities.
- Grooming routines.
- Pending promises.
- Shared goals.
- Active challenges.
- Recent completions.
- Optional progress summaries.
- Reminder overview.
- Privacy settings.
- Dashboard customisation.
26.2 Dashboard microfeatures
- Retrieve eligible user goals.
- Retrieve active routines.
- Retrieve upcoming reminders.
- Retrieve milestones.
- Retrieve pending commitments.
- Retrieve active challenges.
- Filter by category.
- Sort by user preference.
- Pin selected items.
- Hide selected modules.
- Open item details.
- Mark eligible item complete.
- Configure dashboard visibility.
- Display empty state.
26.3 Dashboard rules
- Users select which categories appear.
- Private content must remain private.
- No ranking of personal worth.
- No guilt-based overdue warnings.
- Completed items should not crowd out active priorities.
- A user can hide or disable the dashboard.
- Dashboard metrics must clearly state their source and calculation.
Part D — Recommendations and planning intelligence
27. Explore and Grow recommendation architecture
Recommendations are a shared intelligence capability, but the domain pillars define what makes a recommendation eligible and useful.

Primary responsibility: Pik Pulse owns recommendation and ranking infrastructure.

Domain responsibilities:
- Explore defines experience, place and activity recommendation contexts.
- Grow defines development, learning and routine recommendation contexts.
- Pik AI provides optional conversational assistance.
- Shared Platform manages permitted user preferences and notification delivery.
- Pik Trust governs safety-related restrictions.
27.1 Recommendation categories
Recommendation ID	Recommendation	Domain
PIK-EXP-REC-001	Place recommendations	Explore
PIK-EXP-REC-002	Restaurant and café recommendations	Explore
PIK-EXP-REC-003	Activity recommendations	Explore
PIK-EXP-REC-004	Date and shared experience suggestions	Explore
PIK-EXP-REC-005	Event recommendations	Explore
PIK-EXP-REC-006	Travel destination suggestions	Explore
PIK-EXP-REC-007	Festival and cultural suggestions	Explore
PIK-EXP-REC-008	Outfit and occasion suggestions	Explore
PIK-GRO-REC-001	Personal development suggestions	Grow
PIK-GRO-REC-002	Grooming routine suggestions	Grow
PIK-GRO-REC-003	Fitness activity suggestions	Grow
PIK-GRO-REC-004	Learning resource suggestions	Grow
PIK-GRO-REC-005	Habit and routine suggestions	Grow
PIK-GRO-REC-006	Challenge suggestions	Grow
PIK-GRO-REC-007	Shared goal suggestions	Grow
27.2 Recommendation input classification
Input	Classification	Permitted treatment
Explicit interests	User-declared	May be used when relevant
Selected activity categories	User-declared	May be used
Selected budget	User-declared	May be used for matching
Selected location	User-provided or permission-based	Use for the stated purpose
Selected date/time	User-provided	Use for availability matching
Accessibility requirements	User-provided sensitive context	Use only for the requested experience
Dietary restrictions	User-provided potentially sensitive context	Use only when needed for food discovery
Explicit feedback	User-declared	May improve recommendations
Saved items	User action	Use only under disclosed personalisation rules
Previous activity completion	User-confirmed	May inform optional suggestions
Passive location history	Potentially sensitive	Do not use as a default recommendation signal
Private journal entries	Highly sensitive	Exclude from default recommendation inputs
Private messages	Highly sensitive	Exclude from covert analysis
Relationship status	Sensitive context	Do not assume or infer
Religious belief	Sensitive personal data	Do not infer or use for festival targeting
Sexual orientation	Sensitive personal data	Do not infer
Health conditions	Sensitive personal data	Do not infer or use for ordinary recommendations
Appearance	Personal and potentially sensitive	Do not use to rank or judge users
27.3 Explore recommendation criteria
Place and activity suggestions may use:
1. Explicit category preference.
2. Selected destination.
3. User-defined distance.
4. Selected budget.
5. Selected time.
6. Activity suitability.
7. User-selected accessibility requirements.
8. Verified or sourced opening information.
9. Availability data when connected to a reliable provider.
10. Explicit user feedback.
27.4 Grow recommendation criteria
Personal development suggestions may use:
1. Explicitly selected goal.
2. Selected skill or subject.
3. Preferred learning format.
4. Available time.
5. User-selected difficulty.
6. Selected reminder frequency.
7. User-confirmed progress.
8. User feedback.
9. Accessibility and format preferences.
27.5 Recommendation workflow
#chatgpt-mermaid-_r_9o6_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9o6_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o6_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9o6_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9o6_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9o6_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9o6_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9o6_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9o6_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9o6_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o6_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o6_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9o6_ p{margin:0;}#chatgpt-mermaid-_r_9o6_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9o6_ .label text,#chatgpt-mermaid-_r_9o6_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ .node rect,#chatgpt-mermaid-_r_9o6_ .node circle,#chatgpt-mermaid-_r_9o6_ .node ellipse,#chatgpt-mermaid-_r_9o6_ .node polygon,#chatgpt-mermaid-_r_9o6_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ .rough-node .label text,#chatgpt-mermaid-_r_9o6_ .node .label text,#chatgpt-mermaid-_r_9o6_ .image-shape .label,#chatgpt-mermaid-_r_9o6_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9o6_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ .rough-node .label,#chatgpt-mermaid-_r_9o6_ .node .label,#chatgpt-mermaid-_r_9o6_ .image-shape .label,#chatgpt-mermaid-_r_9o6_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9o6_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9o6_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o6_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o6_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9o6_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o6_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o6_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o6_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9o6_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9o6_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9o6_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9o6_ .icon-shape,#chatgpt-mermaid-_r_9o6_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9o6_ .icon-shape p,#chatgpt-mermaid-_r_9o6_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9o6_ .icon-shape .label rect,#chatgpt-mermaid-_r_9o6_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9o6_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9o6_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9o6_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9o6_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9o6_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9o6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9o6_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9o6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9o6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o6_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9o6_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9o6_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9o6_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9o6_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9o6_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9o6_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ .node rect,#chatgpt-mermaid-_r_9o6_ .node circle,#chatgpt-mermaid-_r_9o6_ .node ellipse,#chatgpt-mermaid-_r_9o6_ .node polygon,#chatgpt-mermaid-_r_9o6_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9o6_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9o6_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9o6_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9o6_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9o6_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User Opens Explore or GrowIdentify RecommendationContextRetrieve Permitted PreferencesApply Eligibility and SafetyRulesRetrieve Candidate ItemsApply User FiltersRank Eligible CandidatesDisplay RecommendationsUser ActionSave ReferenceOpen DetailsRecord FeedbackUpdate ControlsEndSaveSelectDismissAdjust Preferences
27.6 Recommendation controls
Users should be able to:
- Dismiss a recommendation.
- Request fewer similar recommendations.
- Select preferred categories.
- Change budget.
- Change destination.
- Change distance.
- Change recommendation frequency.
- Disable personalisation where supported.
- View why an item was suggested at an appropriate level.
- Correct inaccurate preferences.
- Report unsafe or misleading recommendations.
27.7 Recommendation quality metrics
Candidate measurements:
- Relevant result rate.
- User-selected recommendation rate.
- Save rate.
- Plan creation rate.
- Explicit feedback quality.
- Incorrect information reports.
- Dismissal rate.
- Recommendation diversity.
- Availability accuracy.
- Accessibility information quality.
- User-reported satisfaction.
Clicks and saves alone do not establish that an experience was enjoyable or successful.
27.8 Ranking safeguards
- Safety and eligibility rules precede ranking.
- Paid placements must be clearly labelled.
- Ranking must not silently prioritise commercial interests over user-selected constraints.
- No hidden urgency or manufactured scarcity.
- Users must retain meaningful controls.
- Recommendations must not imply guaranteed availability.
- The system must distinguish sponsored results from organic results.
- No sensitive-trait inference.
- No ranking based on presumed relationship status or emotional state.
28. External dependencies and integration register
Explore and Grow rely on external information and shared infrastructure. Each integration must have a defined purpose, owner, data contract and failure strategy.
Dependency ID	External or shared dependency	Main use	Risk
PIK-DEP-001	Map provider	Place discovery and maps	Provider coverage and licensing
PIK-DEP-002	Places database/provider	Venue details	Incorrect or stale listings
PIK-DEP-003	Reviews or ratings provider	Venue ratings	Licensing and provenance
PIK-DEP-004	Restaurant booking provider	Reservation handoff	Availability and provider dependency
PIK-DEP-005	Event information provider	Event discovery	Stale or cancelled events
PIK-DEP-006	Ticket provider	Ticket handoff	Price and availability changes
PIK-DEP-007	Travel information provider	Destination information	Accuracy and regional coverage
PIK-DEP-008	Accommodation provider	Accommodation discovery	Listing quality and booking dependency
PIK-DEP-009	Transport information provider	Travel planning	Service changes
PIK-DEP-010	Weather provider	Optional context for activities	Forecast uncertainty
PIK-DEP-011	Currency conversion provider	Travel budget estimates	Rate freshness
PIK-DEP-012	Calendar integration	Plan and reminder scheduling	Permission and sync conflicts
PIK-DEP-013	Notification infrastructure	Reminders and invitations	Delivery failures
PIK-DEP-014	Chat	Plan discussion	Permission and conversation access
PIK-DEP-015	Connect	Eligible mutual-connection context	Relationship-state consistency
PIK-DEP-016	Social	Shared content and experiences	Content permission consistency
PIK-DEP-017	Pik AI	Optional planning assistance	Hallucinations and data access
PIK-DEP-018	Pik Pulse	Recommendation ranking	Ranking quality and transparency
PIK-DEP-019	Pik Trust	Safety and moderation	Restriction propagation
PIK-DEP-020	Shared Platform	Identity, accounts and settings	Common-service availability
PIK-DEP-021	Optional activity integrations	User-authorised activity records	Sensitive data handling
PIK-DEP-022	External learning platforms	Learning-resource links	Content availability and credential verification
28.1 Integration principles
- Prefer read-only discovery integrations where possible.
- Use explicit user handoff for booking, payment and ticket purchase.
- Identify external source ownership.
- Store only the information necessary for the feature.
- Respect provider licensing.
- Validate external references before displaying them as current.
- Handle provider downtime without corrupting user plans.
- Do not present a third-party action as completed unless the provider confirms it.
- Provide a clear fallback if a provider becomes unavailable.
Part E — Data and system decomposition
29. Explore logical data entity catalogue
This is a conceptual entity inventory. It does not prescribe final physical database tables.
29.1 Places and discovery
Entity ID	Entity	Purpose
PIK-DAT-EXP-001	PlaceReference	Canonical external or internal place reference
PIK-DAT-EXP-002	PlaceCategory	Place classification
PIK-DAT-EXP-003	PlaceDetailSnapshot	Sourced place information
PIK-DAT-EXP-004	PlacePhotoReference	Photo reference
PIK-DAT-EXP-005	PlaceSource	Source and provenance
PIK-DAT-EXP-006	PlaceAvailabilitySnapshot	Sourced availability or opening information
PIK-DAT-EXP-007	PlacePreference	User-selected place preferences
PIK-DAT-EXP-008	SavedPlace	Saved place reference
PIK-DAT-EXP-009	PlaceFeedback	User feedback
PIK-DAT-EXP-010	PlaceSearchRequest	Search context
29.2 Restaurants and cafés
Entity ID	Entity	Purpose
PIK-DAT-EXP-011	DiningPreference	Cuisine and dining preference
PIK-DAT-EXP-012	DietaryPreference	User-provided dietary preference
PIK-DAT-EXP-013	MenuReference	External menu reference
PIK-DAT-EXP-014	DiningVenueReference	Restaurant or café reference
PIK-DAT-EXP-015	DiningPlanReference	Dining plan reference
PIK-DAT-EXP-016	ReservationHandoff	External booking handoff reference
29.3 Activities and events
Entity ID	Entity	Purpose
PIK-DAT-EXP-017	Activity	Activity identity
PIK-DAT-EXP-018	ActivityCategory	Activity classification
PIK-DAT-EXP-019	ActivityPreference	User-selected activity preference
PIK-DAT-EXP-020	ActivityRequirement	Equipment, skill or participation requirement
PIK-DAT-EXP-021	Event	Event identity
PIK-DAT-EXP-022	EventSchedule	Event date and time
PIK-DAT-EXP-023	EventOrganiser	Organiser reference
PIK-DAT-EXP-024	EventTicketReference	External ticket information
PIK-DAT-EXP-025	SavedActivity	Saved activity
PIK-DAT-EXP-026	EventParticipationRecord	User-confirmed participation status
29.4 Travel and festivals
Entity ID	Entity	Purpose
PIK-DAT-EXP-027	Destination	Destination identity
PIK-DAT-EXP-028	DestinationInformation	Sourced destination information
PIK-DAT-EXP-029	Trip	Trip identity
PIK-DAT-EXP-030	TripParticipant	Trip participation
PIK-DAT-EXP-031	TripItineraryItem	Itinerary entry
PIK-DAT-EXP-032	TripBudgetEstimate	Budget estimate
PIK-DAT-EXP-033	TravelChecklist	Preparation checklist
PIK-DAT-EXP-034	Festival	Festival identity
PIK-DAT-EXP-035	FestivalDate	Date and calendar information
PIK-DAT-EXP-036	FestivalPreference	User-selected interest or celebration preference
PIK-DAT-EXP-037	FestivalReminder	Festival reminder reference
29.5 Outfits and shared plans
Entity ID	Entity	Purpose
PIK-DAT-EXP-038	OutfitPreference	User-selected clothing preferences
PIK-DAT-EXP-039	WardrobeItemReference	Optional user-entered clothing item
PIK-DAT-EXP-040	OutfitSuggestion	Suggested outfit combination
PIK-DAT-EXP-041	SharedPlan	Shared plan identity
PIK-DAT-EXP-042	PlanParticipant	Plan participation
PIK-DAT-EXP-043	PlanInvitation	Invitation record
PIK-DAT-EXP-044	PlanActivity	Activity within a plan
PIK-DAT-EXP-045	PlanSchedule	Plan schedule
PIK-DAT-EXP-046	PlanBudget	Optional estimated budget
PIK-DAT-EXP-047	PlanChangeRecord	Material plan changes
PIK-DAT-EXP-048	PlanReminderReference	Reminder link
29.6 Bucket lists and memories
Entity ID	Entity	Purpose
PIK-DAT-EXP-049	BucketList	Bucket-list identity
PIK-DAT-EXP-050	BucketListItem	Bucket-list entry
PIK-DAT-EXP-051	BucketListCollaborator	Collaborator permission
PIK-DAT-EXP-052	ExperienceMemory	Memory identity
PIK-DAT-EXP-053	MemoryMediaReference	Attached media reference
PIK-DAT-EXP-054	MemoryParticipant	Participant reference
PIK-DAT-EXP-055	MemoryPrivacySetting	Memory visibility
30. Grow logical data entity catalogue
30.1 Personal development
Entity ID	Entity	Purpose
PIK-DAT-GRO-001	PersonalGoal	Goal identity
PIK-DAT-GRO-002	GoalCategory	Goal classification
PIK-DAT-GRO-003	GoalTarget	Optional target
PIK-DAT-GRO-004	GoalMilestone	Milestone
PIK-DAT-GRO-005	GoalAction	Action step
PIK-DAT-GRO-006	GoalProgressEntry	User-entered progress
PIK-DAT-GRO-007	GoalReview	Review record
PIK-DAT-GRO-008	GoalPrivacySetting	Goal visibility
30.2 Grooming, fitness and learning
Entity ID	Entity	Purpose
PIK-DAT-GRO-009	GroomingRoutine	Grooming routine
PIK-DAT-GRO-010	GroomingActivity	Routine activity
PIK-DAT-GRO-011	FitnessGoal	Fitness goal
PIK-DAT-GRO-012	FitnessActivityType	Activity classification
PIK-DAT-GRO-013	FitnessSession	User-recorded activity
PIK-DAT-GRO-014	LearningGoal	Learning objective
PIK-DAT-GRO-015	LearningResourceReference	Learning resource
PIK-DAT-GRO-016	LearningSession	Learning session
PIK-DAT-GRO-017	LearningMilestone	Learning milestone
30.3 Habits and reminders
Entity ID	Entity	Purpose
PIK-DAT-GRO-018	Habit	Habit identity
PIK-DAT-GRO-019	Routine	Routine identity
PIK-DAT-GRO-020	RoutineActivity	Activity within routine
PIK-DAT-GRO-021	RoutineSchedule	Routine frequency
PIK-DAT-GRO-022	RoutineCompletion	User-recorded completion
PIK-DAT-GRO-023	Reminder	Reminder identity
PIK-DAT-GRO-024	ReminderSchedule	Delivery schedule
PIK-DAT-GRO-025	ReminderPreference	User reminder settings
30.4 Promises and challenges
Entity ID	Entity	Purpose
PIK-DAT-GRO-026	Promise	Promise identity
PIK-DAT-GRO-027	PromiseParticipant	Participant acknowledgement
PIK-DAT-GRO-028	PromiseChangeRecord	Mutually acknowledged changes
PIK-DAT-GRO-029	Challenge	Challenge identity
PIK-DAT-GRO-030	ChallengeTask	Challenge task
PIK-DAT-GRO-031	ChallengeParticipation	Participation record
PIK-DAT-GRO-032	ChallengeProgress	User-entered progress
PIK-DAT-GRO-033	GameSessionReference	Game session reference
30.5 Shared goals and reflection
Entity ID	Entity	Purpose
PIK-DAT-GRO-034	SharedGoal	Shared goal identity
PIK-DAT-GRO-035	SharedGoalParticipant	Participant and permissions
PIK-DAT-GRO-036	SharedGoalTask	Shared task
PIK-DAT-GRO-037	SharedGoalMilestone	Shared milestone
PIK-DAT-GRO-038	SharedGoalProgress	Shared progress record
PIK-DAT-GRO-039	JournalEntry	Private journal entry
PIK-DAT-GRO-040	ReflectionNote	Optional reflection
PIK-DAT-GRO-041	GrowDashboardPreference	Dashboard configuration
PIK-DAT-GRO-042	GrowPrivacySetting	Grow data visibility
30.6 Data sensitivity classification
Data	Proposed classification	Primary concern
Saved places	Personal preference data	Location-interest profiling
Dining preferences	Personal preference data	Sensitive dietary context
Dietary restrictions	Potentially sensitive personal data	Health, belief or personal privacy
Trip plans	Personal activity data	Physical safety
Trip participants	Personal relationship context	Unwanted disclosure
Location and meeting points	Potentially sensitive	Physical safety
Festival preferences	Personal preference data	Sensitive belief inference
Outfit preferences	Personal preference data	Body and appearance privacy
Bucket lists	Personal data	Exposure of personal aspirations
Memories	Potentially sensitive personal content	Unwanted sharing
Fitness records	Potentially sensitive	Health-related inference
Grooming routines	Personal data	Health and body-image concerns
Learning goals	Personal data	Education and career privacy
Promises	Interpersonal context	Misinterpretation and coercion
Shared goals	Interpersonal context	Consent and participation
Journal entries	Highly sensitive personal content	Confidentiality
Reminder history	Personal activity data	Behavioural profiling
Data minimisation requirement: Grow should not collect health, biometric or other sensitive information merely to make a general routine feature appear more intelligent.
31. Explore and Grow permission model
31.1 Explore permissions
Action	Individual owner	Invited participant	Other eligible user
Search public places	Yes	Yes	Yes
Save a place	Yes	Yes	Yes
Create personal plan	Yes	No	No
View private plan	Yes	If authorised	No
Accept invitation	No	Yes	No
Decline invitation	No	Yes	No
Edit shared plan	Yes	If delegated	No
Change participant status	Limited	Own status	No
View private trip notes	Yes	If authorised	No
Edit shared bucket list	Yes	If collaborator	No
View private memory	Yes	If explicitly shared	No
Add someone to memory	Yes, subject to permission	According to sharing rules	No
31.2 Grow permissions
Action	Personal owner	Shared participant	Other user
Create personal goal	Yes	No	No
View private goal	Yes	No	No
Edit personal goal	Yes	No	No
Create personal routine	Yes	No	No
View private routine	Yes	No	No
Create personal promise	Yes	No	No
Accept shared promise	No	Yes	No
Edit shared promise	Yes, subject to agreement	As agreed	No
View shared goal	Yes	If accepted	No
Record own progress	Yes	Yes, for own entries	No
View another participant's private progress	No	Only if explicitly permitted	No
View private journal	Yes	No	No
Manage personal reminders	Yes	Own reminders only	No
31.3 Permission enforcement rules
- Personal records are private by default.
- Shared records require an explicit sharing decision.
- Membership or connection status alone does not grant access to Grow data.
- A shared plan does not automatically expose a participant's personal calendar.
- A shared goal does not automatically expose individual progress notes.
- A participant leaving a shared goal must not erase other participants' records.
- Blocking and safety restrictions must be respected across Explore and Grow.
- Users must be able to revoke optional sharing.
- Permission changes must propagate to linked screens, notifications and external references.
32. Logical system function catalogue
32.1 Explore system functions
Function ID	Function	Responsibility
PIK-EXP-SYS-001	Place Search	Retrieve eligible place results
PIK-EXP-SYS-002	Place Detail Retrieval	Retrieve sourced place details
PIK-EXP-SYS-003	Place Filter Evaluation	Apply selected filters
PIK-EXP-SYS-004	Location Permission Evaluation	Check authorised location use
PIK-EXP-SYS-005	Place Source Validation	Validate source and freshness
PIK-EXP-SYS-006	Restaurant Discovery	Retrieve dining venues
PIK-EXP-SYS-007	Dining Preference Evaluation	Apply selected dining preferences
PIK-EXP-SYS-008	Activity Discovery	Retrieve activity candidates
PIK-EXP-SYS-009	Activity Suitability Evaluation	Apply explicit requirements
PIK-EXP-SYS-010	Date Suggestion Generation	Generate eligible shared experience ideas
PIK-EXP-SYS-011	Event Retrieval	Retrieve event information
PIK-EXP-SYS-012	Event Freshness Validation	Check source freshness
PIK-EXP-SYS-013	Destination Discovery	Retrieve destinations
PIK-EXP-SYS-014	Trip Itinerary Management	Manage trip entries
PIK-EXP-SYS-015	Festival Calendar Retrieval	Retrieve festival dates
PIK-EXP-SYS-016	Festival Preference Management	Manage selected preferences
PIK-EXP-SYS-017	Outfit Suggestion Generation	Generate optional suggestions
PIK-EXP-SYS-018	Shared Plan Creation	Create plans
PIK-EXP-SYS-019	Participant Invitation Management	Manage invitations
PIK-EXP-SYS-020	Plan Permission Enforcement	Enforce plan access
PIK-EXP-SYS-021	Plan Change Propagation	Notify affected participants
PIK-EXP-SYS-022	Bucket List Management	Manage list and items
PIK-EXP-SYS-023	Memory Management	Manage experience memories
PIK-EXP-SYS-024	Explore Recommendation Handoff	Request eligible rankings
PIK-EXP-SYS-025	External Provider Handoff	Open supported external services
32.2 Grow system functions
Function ID	Function	Responsibility
PIK-GRO-SYS-001	Goal Creation	Create goals
PIK-GRO-SYS-002	Goal Progress Management	Record progress
PIK-GRO-SYS-003	Milestone Management	Create and manage milestones
PIK-GRO-SYS-004	Grooming Routine Management	Manage grooming routines
PIK-GRO-SYS-005	Fitness Goal Management	Manage fitness goals
PIK-GRO-SYS-006	Fitness Session Recording	Record user activity
PIK-GRO-SYS-007	Learning Plan Management	Manage learning objectives
PIK-GRO-SYS-008	Learning Session Recording	Record learning sessions
PIK-GRO-SYS-009	Habit Management	Manage habits
PIK-GRO-SYS-010	Routine Scheduling	Manage recurrence
PIK-GRO-SYS-011	Routine Completion Recording	Record user-confirmed completion
PIK-GRO-SYS-012	Promise Management	Manage promises
PIK-GRO-SYS-013	Promise Acknowledgement	Record participant consent
PIK-GRO-SYS-014	Reminder Scheduling	Manage reminders
PIK-GRO-SYS-015	Challenge Management	Manage challenges
PIK-GRO-SYS-016	Challenge Progress Recording	Record participation
PIK-GRO-SYS-017	Game Session Handoff	Connect to game infrastructure
PIK-GRO-SYS-018	Shared Goal Management	Manage shared goals
PIK-GRO-SYS-019	Shared Progress Management	Manage authorised progress
PIK-GRO-SYS-020	Journal Management	Manage private journal entries
PIK-GRO-SYS-021	Dashboard Assembly	Assemble Grow dashboard
PIK-GRO-SYS-022	Grow Recommendation Handoff	Request eligible recommendations
PIK-GRO-SYS-023	Grow Privacy Enforcement	Enforce visibility settings
PIK-GRO-SYS-024	Grow Data Deletion	Apply data lifecycle policy
33. Candidate event catalogue
Events are logical proposals for later API and event-contract design.
33.1 Explore events
Event ID	Event	Trigger
PIK-EXP-EVT-001	PlaceSearched	Place search submitted
PIK-EXP-EVT-002	PlaceSaved	Place saved
PIK-EXP-EVT-003	PlaceRemoved	Saved place removed
PIK-EXP-EVT-004	ActivityViewed	Activity details opened
PIK-EXP-EVT-005	ActivitySaved	Activity saved
PIK-EXP-EVT-006	ActivityAddedToPlan	Activity added to plan
PIK-EXP-EVT-007	EventSaved	Event saved
PIK-EXP-EVT-008	EventUnavailable	Event marked unavailable
PIK-EXP-EVT-009	DestinationSaved	Destination saved
PIK-EXP-EVT-010	TripCreated	Trip created
PIK-EXP-EVT-011	TripUpdated	Trip modified
PIK-EXP-EVT-012	ItineraryItemAdded	Itinerary updated
PIK-EXP-EVT-013	FestivalPreferenceChanged	Preference changed
PIK-EXP-EVT-014	FestivalReminderCreated	Reminder created
PIK-EXP-EVT-015	OutfitSaved	Outfit saved
PIK-EXP-EVT-016	SharedPlanCreated	Plan created
PIK-EXP-EVT-017	PlanInvitationSent	Invitation sent
PIK-EXP-EVT-018	PlanInvitationAccepted	Invitation accepted
PIK-EXP-EVT-019	PlanInvitationDeclined	Invitation declined
PIK-EXP-EVT-020	PlanChanged	Plan changed
PIK-EXP-EVT-021	PlanCancelled	Plan cancelled
PIK-EXP-EVT-022	PlanCompleted	Completion recorded
PIK-EXP-EVT-023	BucketListCreated	List created
PIK-EXP-EVT-024	BucketListItemAdded	Item added
PIK-EXP-EVT-025	BucketListItemCompleted	Completion confirmed
PIK-EXP-EVT-026	MemoryCreated	Memory created
PIK-EXP-EVT-027	MemoryShared	Memory shared
33.2 Grow events
Event ID	Event	Trigger
PIK-GRO-EVT-001	GoalCreated	Goal created
PIK-GRO-EVT-002	GoalUpdated	Goal modified
PIK-GRO-EVT-003	GoalPaused	Goal paused
PIK-GRO-EVT-004	GoalCompleted	Goal completed
PIK-GRO-EVT-005	MilestoneCreated	Milestone created
PIK-GRO-EVT-006	MilestoneCompleted	Completion recorded
PIK-GRO-EVT-007	GroomingRoutineCreated	Routine created
PIK-GRO-EVT-008	GroomingActivityCompleted	Activity completed
PIK-GRO-EVT-009	FitnessGoalCreated	Goal created
PIK-GRO-EVT-010	FitnessSessionRecorded	Session recorded
PIK-GRO-EVT-011	LearningGoalCreated	Goal created
PIK-GRO-EVT-012	LearningSessionRecorded	Session recorded
PIK-GRO-EVT-013	HabitCreated	Habit created
PIK-GRO-EVT-014	RoutineCompleted	Routine completion recorded
PIK-GRO-EVT-015	PromiseProposed	Promise proposed
PIK-GRO-EVT-016	PromiseAccepted	Participant accepted
PIK-GRO-EVT-017	PromiseDeclined	Participant declined
PIK-GRO-EVT-018	PromiseUpdated	Promise changed
PIK-GRO-EVT-019	PromiseCompleted	Completion recorded
PIK-GRO-EVT-020	ReminderCreated	Reminder created
PIK-GRO-EVT-021	ReminderDelivered	Reminder delivered
PIK-GRO-EVT-022	ReminderCancelled	Reminder cancelled
PIK-GRO-EVT-023	ChallengeJoined	Challenge joined
PIK-GRO-EVT-024	ChallengeProgressUpdated	Progress recorded
PIK-GRO-EVT-025	ChallengeCompleted	Completion recorded
PIK-GRO-EVT-026	SharedGoalCreated	Shared goal created
PIK-GRO-EVT-027	SharedGoalParticipantAccepted	Participant accepted
PIK-GRO-EVT-028	SharedGoalProgressUpdated	Progress recorded
PIK-GRO-EVT-029	SharedGoalCompleted	Goal completed
PIK-GRO-EVT-030	JournalEntryCreated	Entry created
PIK-GRO-EVT-031	JournalEntryDeleted	Entry deleted
Event publication must not expose private content or personal progress to unauthorised consumers.
34. Workflow catalogue
Workflow ID	Workflow	Main stages
PIK-EXP-WF-001	Discover Place	Search → filter → view details
PIK-EXP-WF-002	Discover Restaurant	Search → apply preferences → compare
PIK-EXP-WF-003	Discover Activity	Browse → inspect → save
PIK-EXP-WF-004	Create Date Idea	Select occasion → review suggestions → plan
PIK-EXP-WF-005	Discover Event	Search → inspect → save or handoff
PIK-EXP-WF-006	Discover Destination	Search → inspect → save
PIK-EXP-WF-007	Create Trip	Select destination → add itinerary → invite
PIK-EXP-WF-008	Create Festival Reminder	Select festival → set preference → schedule
PIK-EXP-WF-009	Coordinate Outfit	Select occasion → select preferences → review
PIK-EXP-WF-010	Create Shared Plan	Define → invite → confirm
PIK-EXP-WF-011	Modify Shared Plan	Propose changes → notify → confirm where required
PIK-EXP-WF-012	Cancel Shared Plan	Select → confirm → notify
PIK-EXP-WF-013	Create Bucket List	Create → add items → organise
PIK-EXP-WF-014	Complete Bucket Item	Select → confirm → record
PIK-EXP-WF-015	Create Memory	Select experience → add notes/media → save
PIK-GRO-WF-001	Create Personal Goal	Define → categorise → save
PIK-GRO-WF-002	Track Goal	Open → record progress → review
PIK-GRO-WF-003	Create Grooming Routine	Select activities → schedule → save
PIK-GRO-WF-004	Create Fitness Goal	Select activity → define target → schedule
PIK-GRO-WF-005	Record Fitness Session	Select goal → enter session → save
PIK-GRO-WF-006	Create Learning Plan	Define skill → add resources → schedule
PIK-GRO-WF-007	Record Learning Session	Open plan → record session → review
PIK-GRO-WF-008	Create Habit	Define activity → frequency → reminder
PIK-GRO-WF-009	Complete Routine	Open routine → record activity → update state
PIK-GRO-WF-010	Create Promise	Propose → invite → acknowledge
PIK-GRO-WF-011	Complete Promise	Open → record completion → notify
PIK-GRO-WF-012	Manage Reminder	Create → schedule → deliver → update
PIK-GRO-WF-013	Join Challenge	Browse → review → join
PIK-GRO-WF-014	Complete Challenge	Record tasks → review → complete
PIK-GRO-WF-015	Create Shared Goal	Define → invite → accept → organise
PIK-GRO-WF-016	Update Shared Goal	Edit → notify → apply agreed change
PIK-GRO-WF-017	Create Journal Entry	Write → save → organise
PIK-GRO-WF-018	Review Grow Dashboard	Retrieve → filter → review
35. Cross-pillar ownership and integration
Capability	Primary owner	Integration
Discover people for an activity	Discover	Explore provides the activity context
Send an activity invitation	Explore	Connect and Chat where eligible
Manage interpersonal connection	Connect	Shared plans do not modify relationship state
Discuss a plan	Chat	Explore owns plan details
Share trip photographs	Social	Explore owns trip references
Discover restaurants	Explore	External places provider
Book a restaurant	External provider	Explore may hand off
Discover events	Explore	External event provider
Buy tickets	External provider	Explore may hand off
Create personal goals	Grow	Shared Platform
Create grooming routines	Grow	Shared reminders
Track fitness goals	Grow	Optional authorised activity integration
Create learning plans	Grow	External learning resources
Send reminders	Shared Platform	Explore/Grow own reminder context
Generate activity suggestions	Pik Pulse	Explore defines eligible candidates
Generate learning suggestions	Pik Pulse	Grow defines eligible candidates
Generate a planning draft	Pik AI	User must review and approve
Moderate unsafe content or conduct	Pik Trust	Explore and Grow surface controls
Manage calendar notifications	Shared Platform	Explore and Grow define events
35.1 Cross-pillar conflict rules
Explore versus Connect
- An activity invitation is not a connection request.
- A plan is not a relationship milestone.
- Attendance does not prove romantic intent.
- A declined plan does not change connection status.
Explore versus Chat
- Chat owns messages.
- Explore owns the structured plan.
- Chat messages must not silently alter confirmed plan details.
Explore versus Social
- A memory is not automatically a post.
- A shared activity does not authorise publication of another person's photographs.
- Social audience permissions continue to apply.
Explore versus Pik Pulse
- Ranking cannot override safety, accessibility or user-selected filters.
- Paid results require clear labels.
- Sponsored venues must not be disguised as organic recommendations.
Grow versus Connect
- Personal goals are private unless shared.
- A shared goal requires voluntary acceptance.
- Missed goals cannot be used as evidence of commitment or affection.
- Personal progress must not be displayed as a relationship-quality metric.
Grow versus Pik AI
- AI may help organise a goal or suggest a learning schedule.
- It must not diagnose or make unsupported health claims.
- Generated plans require user review.
- Journal access requires an explicit and narrowly scoped user action if such assistance is approved.
Part F — Edge cases, non-functional requirements and acceptance
36. Explore edge-case catalogue
36.1 Place and restaurant discovery
ID	Scenario	Required behaviour
PIK-EXP-EDGE-001	User declines location permission	Allow manual destination search
PIK-EXP-EDGE-002	Location is inaccurate	Communicate uncertainty
PIK-EXP-EDGE-003	Place no longer exists	Mark listing unavailable or report it
PIK-EXP-EDGE-004	Place details conflict across providers	Display provenance or suppress uncertain fields
PIK-EXP-EDGE-005	Opening hours are stale	Avoid claiming current availability
PIK-EXP-EDGE-006	Venue is closed	Display sourced status
PIK-EXP-EDGE-007	Dietary information is missing	Do not infer suitability
PIK-EXP-EDGE-008	User changes budget	Refresh eligible results
PIK-EXP-EDGE-009	External booking provider is unavailable	Offer a safe external fallback or show unavailable state
PIK-EXP-EDGE-010	Place listing is duplicated	Deduplicate or identify duplicate records
PIK-EXP-EDGE-011	Place is reported as unsafe	Route to appropriate review
PIK-EXP-EDGE-012	User revokes location permission	Stop location-dependent operations
36.2 Activities and dates
ID	Scenario	Required behaviour
PIK-EXP-EDGE-013	Activity requires unavailable equipment	Communicate requirement
PIK-EXP-EDGE-014	Activity difficulty is unknown	Do not invent a difficulty rating
PIK-EXP-EDGE-015	Activity is unsuitable for selected accessibility needs	Exclude or clearly disclose limitation
PIK-EXP-EDGE-016	Participants disagree on activity	Allow alternatives
PIK-EXP-EDGE-017	One participant declines	Do not treat invitation as accepted
PIK-EXP-EDGE-018	User changes occasion	Re-evaluate suggestions
PIK-EXP-EDGE-019	Suggested activity is unavailable	Remove or flag stale suggestion
PIK-EXP-EDGE-020	Date suggestion is mistaken for a romantic invitation	Preserve neutral activity semantics
36.3 Events and travel
ID	Scenario	Required behaviour
PIK-EXP-EDGE-021	Event is cancelled	Update eligible references and notify affected planners
PIK-EXP-EDGE-022	Event date changes	Display updated information
PIK-EXP-EDGE-023	Ticket provider reports sold out	Display provider status
PIK-EXP-EDGE-024	Travel information is outdated	Show source and update limitations
PIK-EXP-EDGE-025	Trip participants disagree	Preserve proposed and accepted itinerary states
PIK-EXP-EDGE-026	Trip destination becomes inaccessible	Allow changes and cancellation
PIK-EXP-EDGE-027	Currency provider is unavailable	Mark estimates unavailable or stale
PIK-EXP-EDGE-028	Weather source is unavailable	Do not invent a forecast
PIK-EXP-EDGE-029	Time zone changes across destinations	Preserve correct local times
PIK-EXP-EDGE-030	External booking is not confirmed	Do not mark it booked
36.4 Festivals and outfits
ID	Scenario	Required behaviour
PIK-EXP-EDGE-031	Festival date changes	Update sourced calendar information
PIK-EXP-EDGE-032	User likes a festival but does not celebrate it	Preserve separate preference states
PIK-EXP-EDGE-033	User changes reminder preference	Update notifications
PIK-EXP-EDGE-034	Festival has regional variations	Display relevant regional context
PIK-EXP-EDGE-035	Outfit suggestion lacks suitable items	Offer alternatives, not pressure to purchase
PIK-EXP-EDGE-036	Weather data is unavailable	Do not claim weather suitability
PIK-EXP-EDGE-037	Cultural dress information is disputed	Use neutral sourced descriptions
PIK-EXP-EDGE-038	User rejects outfit suggestions	Respect preference without repeated prompts
36.5 Shared plans and memories
ID	Scenario	Required behaviour
PIK-EXP-EDGE-039	Participant never responds	Keep invitation pending or expire according to policy
PIK-EXP-EDGE-040	Plan owner changes venue	Notify affected participants
PIK-EXP-EDGE-041	Participant withdraws	Update participant status
PIK-EXP-EDGE-042	Plan is cancelled	Cancel dependent reminders
PIK-EXP-EDGE-043	User is blocked by participant	Apply Trust restrictions
PIK-EXP-EDGE-044	Plan is shared outside intended audience	Enforce plan visibility
PIK-EXP-EDGE-045	Two users edit simultaneously	Resolve update conflict
PIK-EXP-EDGE-046	Participant leaves a shared list	Apply collaboration access rules
PIK-EXP-EDGE-047	Memory contains media of a non-consenting participant	Apply privacy and content rules
PIK-EXP-EDGE-048	Original place or event is deleted	Preserve an appropriate unavailable reference
37. Grow edge-case catalogue
37.1 Goals and routines
ID	Scenario	Required behaviour
PIK-GRO-EDGE-001	User misses a goal deadline	Offer optional adjustment
PIK-GRO-EDGE-002	User pauses a goal	Preserve existing progress
PIK-GRO-EDGE-003	User changes goal target	Recalculate only applicable progress
PIK-GRO-EDGE-004	Routine frequency changes	Update future schedule
PIK-GRO-EDGE-005	Reminder is disabled	Stop relevant notifications
PIK-GRO-EDGE-006	Two reminders conflict	Apply user's notification preferences
PIK-GRO-EDGE-007	User deletes a routine	Apply related reminder lifecycle
PIK-GRO-EDGE-008	User records completion incorrectly	Allow correction
PIK-GRO-EDGE-009	Routine is duplicated	Offer duplicate detection or merge handling
PIK-GRO-EDGE-010	User changes time zone	Reconcile future reminder times
37.2 Grooming, fitness and learning
ID	Scenario	Required behaviour
PIK-GRO-EDGE-011	User finds a grooming reminder inappropriate	Allow editing or disabling
PIK-GRO-EDGE-012	User has a health-related limitation	Do not prescribe an exercise plan
PIK-GRO-EDGE-013	Activity integration disconnects	Preserve user-entered records
PIK-GRO-EDGE-014	Imported activity conflicts with manual record	Allow reconciliation
PIK-GRO-EDGE-015	Learning resource is removed	Display unavailable resource
PIK-GRO-EDGE-016	User changes learning objective	Allow plan revision
PIK-GRO-EDGE-017	Session is recorded twice	Allow correction
PIK-GRO-EDGE-018	External course credential is unverified	Label as unverified or self-reported
PIK-GRO-EDGE-019	User pauses learning	Preserve progress
PIK-GRO-EDGE-020	User wants to hide progress	Apply privacy settings
37.3 Promises and shared goals
ID	Scenario	Required behaviour
PIK-GRO-EDGE-021	Shared promise is not accepted	Do not activate it as shared
PIK-GRO-EDGE-022	Participant withdraws	Update participant status
PIK-GRO-EDGE-023	Promise details change	Require appropriate acknowledgement
PIK-GRO-EDGE-024	User marks promise complete	Apply defined completion rule
PIK-GRO-EDGE-025	Participants disagree about completion	Preserve disagreement without inventing a resolution
PIK-GRO-EDGE-026	Shared goal owner deletes account	Apply ownership and data policy
PIK-GRO-EDGE-027	Participant leaves shared goal	Preserve other participants' records
PIK-GRO-EDGE-028	Shared task is reassigned	Notify affected participants
PIK-GRO-EDGE-029	One participant edits a shared milestone	Apply role permissions
PIK-GRO-EDGE-030	Shared goal becomes inactive	Offer archive or closure controls
37.4 Challenges, games and journals
ID	Scenario	Required behaviour
PIK-GRO-EDGE-031	Challenge becomes unavailable	Preserve user history
PIK-GRO-EDGE-032	User leaves a challenge	Stop challenge reminders
PIK-GRO-EDGE-033	Challenge requires unsafe activity	Remove or restrict it
PIK-GRO-EDGE-034	Game session disconnects	Recover or close session safely
PIK-GRO-EDGE-035	Game content is inappropriate	Provide reporting
PIK-GRO-EDGE-036	Journal entry is deleted	Apply deletion policy
PIK-GRO-EDGE-037	AI journal assistance is requested without context permission	Do not access journal content
PIK-GRO-EDGE-038	User requests data export	Include eligible records
PIK-GRO-EDGE-039	User disables Grow	Respect preference and retention rules
PIK-GRO-EDGE-040	Dashboard cannot retrieve one module	Display other available modules safely
38. Non-functional requirements
38.1 Explore
ID	Requirement	Expected outcome
PIK-EXP-NFR-001	Search performance	Search results arrive within approved targets
PIK-EXP-NFR-002	Source provenance	External information is attributable
PIK-EXP-NFR-003	Information freshness	Stale information is identifiable
PIK-EXP-NFR-004	Location privacy	Location access is purpose-limited
PIK-EXP-NFR-005	Recommendation quality	Recommendations respect selected criteria
PIK-EXP-NFR-006	External resilience	Provider failures do not corrupt plans
PIK-EXP-NFR-007	Shared-plan consistency	Participant changes propagate correctly
PIK-EXP-NFR-008	Time-zone correctness	Dates and times remain accurate
PIK-EXP-NFR-009	Accessibility	Discovery and planning are accessible
PIK-EXP-NFR-010	Localisation	Regional names, dates and languages are supported
PIK-EXP-NFR-011	Privacy	Personal plans and memories are protected
PIK-EXP-NFR-012	Auditability	Important changes are traceable
PIK-EXP-NFR-013	Reliability	Saved plans remain recoverable
PIK-EXP-NFR-014	Security	External handoffs and user data are protected
38.2 Grow
ID	Requirement	Expected outcome
PIK-GRO-NFR-001	Data privacy	Personal progress is private by default
PIK-GRO-NFR-002	Data correction	Users can correct self-entered records
PIK-GRO-NFR-003	Reminder reliability	Eligible reminders are delivered consistently
PIK-GRO-NFR-004	Schedule correctness	Recurring routines are calculated accurately
PIK-GRO-NFR-005	Time-zone handling	Schedules remain correct across travel
PIK-GRO-NFR-006	Accessibility	Goal and routine controls are accessible
PIK-GRO-NFR-007	User autonomy	Goals and reminders are adjustable
PIK-GRO-NFR-008	Deletion	Eligible data can be deleted
PIK-GRO-NFR-009	Export	Eligible records can be exported
PIK-GRO-NFR-010	Shared permissions	Shared data is visible only to authorised participants
PIK-GRO-NFR-011	Resilience	User-entered progress is not silently lost
PIK-GRO-NFR-012	Auditability	Important shared changes are traceable
PIK-GRO-NFR-013	Interoperability	Optional integrations follow approved contracts
PIK-GRO-NFR-014	Explainability	Progress summaries disclose their basis
38.3 Universal interaction requirements
Both pillars must support:
- Loading.
- Empty.
- Success.
- Failure.
- Offline.
- Pending.
- Disabled.
- Permission denied.
- Retry.
- Confirmation.
- Undo where appropriate.
- Duplicate prevention.
- Accessibility labels.
- Text scaling.
- Keyboard navigation where applicable.
- Screen-reader support.
- Reduced motion.
- Localised dates, numbers and currencies.
- Appropriate touch-target sizes.
No numerical performance thresholds are approved here. Those belong in technical architecture and UX validation.
39. Acceptance criteria framework
39.1 Explore acceptance criteria
Capability	Minimum acceptance condition
Place discovery	User can search and view eligible place details
Restaurant discovery	User can filter dining venues using selected preferences
Activity discovery	User can inspect and save eligible activities
Date suggestions	Suggestions respect explicit preferences and selected context
Events	Event information includes appropriate source and availability caveats
Travel	Users can create and edit trip plans
Festivals	Interest and celebration preferences are separate
Outfit coordination	Suggestions are optional and non-judgemental
Shared planning	Invitations require explicit participant action
Bucket lists	Users can create, edit and complete items
Memories	Private memories remain private by default
Recommendations	User controls and safety rules are enforced
39.2 Grow acceptance criteria
Capability	Minimum acceptance condition
Personal development	Users can create and manage goals
Grooming	Users can create optional routines
Fitness	Users can record self-selected activity goals
Learning	Users can organise learning resources and sessions
Habits	Users can configure repeat schedules
Promises	Shared commitments require acknowledgement
Reminders	Users can configure, snooze and disable reminders
Challenges	Participation is voluntary
Games	Sessions respect privacy and safety rules
Shared goals	Participant access and progress permissions are enforced
Journal	Entries remain private by default
Dashboard	Users control which modules are displayed
39.3 Detailed acceptance example: shared plan
A shared plan is considered confirmed only when:
1. An authorised user creates a plan.
2. The plan has a valid owner.
3. The plan details are stored.
4. Participants are explicitly selected.
5. Invitations are successfully sent.
6. Each participant's response is recorded independently.
7. The plan's confirmation state reflects the required participant responses.
8. Material changes are communicated.
9. The plan is visible only to authorised participants.
10. Associated reminders follow the plan's current state.
11. Cancellation updates dependent plan information.
12. No relationship or financial status is changed automatically.
39.4 Detailed acceptance example: shared promise
A shared promise is considered active only when:
1. An authorised user creates the proposal.
2. The intended participants are identified.
3. The promise description is visible to invitees.
4. Each participant receives an invitation.
5. Each participant explicitly accepts.
6. The accepted version is stored.
7. Any material modification is communicated.
8. Appropriate acknowledgement is obtained.
9. Reminders respect each participant's preferences.
10. Withdrawal and completion are recorded without inferring blame or relationship quality.
Part G — Priorities, decisions and completion audit
40. Provisional feature priorities
These are planning candidates, not approved release commitments.
Priority	Explore	Grow
P0 — Foundational candidate	Place discovery, basic venue details, activity discovery, saved places, basic shared plans, invitations	Personal goals, routines, basic reminders, milestones, progress tracking
P1 — High-value expansion	Restaurant discovery, date ideas, events, bucket lists, trip planning, memories	Grooming routines, learning plans, fitness goals, promises, shared goals
P2 — Advanced experience	Festival tracker, outfit coordination, advanced itinerary planning, richer recommendations	Challenges, games, reflection, advanced dashboard, progress summaries
P3 — Research-dependent expansion	Advanced external booking integrations, travel partnerships, collaborative experiences	Advanced integrations, sophisticated personalisation, expanded learning partnerships
PX — Prohibited interpretations	Covert location tracking, fabricated availability, manipulative sponsored rankings	Medical diagnosis, shame-based tracking, coercive reminders, psychological scoring
40.1 Recommended implementation dependency order
Explore
1. Place and activity data model.
2. Place and activity discovery.
3. Search, filters and saved items.
4. Basic restaurant discovery.
5. Shared plan creation and invitations.
6. Event and destination discovery.
7. Bucket lists.
8. Trip itinerary management.
9. Memories.
10. Festivals and cultural experiences.
11. Outfit coordination.
12. Advanced recommendations and integrations.
Grow
1. Personal goal management.
2. Milestones and progress entries.
3. Habit and routine management.
4. Shared reminder infrastructure integration.
5. Learning plans.
6. Grooming routines.
7. Fitness goals.
8. Promises and acknowledgements.
9. Shared goals.
10. Challenges and games.
11. Reflection and journaling.
12. Advanced progress dashboard.
The initial release should prioritise reliable personal records, permissions, user control and reminders before adding sophisticated recommendations or integrations.
41. Proposed decisions for Prompt 16
Decision ID	Proposed decision	Reason	Status
P16-D01	Explore owns discovery of places and experiences	Clear ownership	Pending
P16-D02	Explore should support individual and shared discovery	Broader use cases	Pending
P16-D03	Manual location search must remain available	Location autonomy	Pending
P16-D04	Precise location access must be purpose-specific	Privacy	Pending
P16-D05	Place details must distinguish sourced from estimated information	Accuracy	Pending
P16-D06	Restaurant discovery should support cuisine, budget and ambience preferences	Discovery usefulness	Pending
P16-D07	Dietary information must not be inferred from identity	Privacy and safety	Pending
P16-D08	Direct booking and payment remain separate integration decisions	Scope control	Pending
P16-D09	Activity discovery should support solo and group experiences	Product flexibility	Pending
P16-D10	Date suggestions should not assume romantic intent	Autonomy	Pending
P16-D11	Shared plans require explicit participant responses	Consent	Pending
P16-D12	Event information must carry source and freshness information	Reliability	Pending
P16-D13	Travel discovery should initially use external information handoffs	Operational simplicity	Pending
P16-D14	Festival belief and celebration preferences must remain separate	Sensitive-data protection	Pending
P16-D15	Festival reminders must be optional	User control	Pending
P16-D16	Outfit suggestions must be non-judgemental and inclusive	User wellbeing	Pending
P16-D17	Shared plans must support material change notifications	Coordination	Pending
P16-D18	Bucket lists should support private and shared modes	Flexibility	Pending
P16-D19	Memories should be private by default	Privacy	Pending
P16-D20	Grow must support standalone personal development	Product purpose	Pending
P16-D21	Personal goals should support qualitative and quantitative targets	Flexibility	Pending
P16-D22	Grooming features should be organisational, not diagnostic	Safety	Pending
P16-D23	Fitness features should support general activity organisation only	Health boundary	Pending
P16-D24	Learning plans should support external resources without claiming certification	Accuracy	Pending
P16-D25	Habit routines must support pause and adjustment	Autonomy	Pending
P16-D26	Shared promises require explicit acknowledgement	Consent	Pending
P16-D27	Reminder infrastructure should be shared across pillars	Consistency	Pending
P16-D28	Challenges must remain voluntary and non-punitive	Ethical engagement	Pending
P16-D29	Grow games should remain separate from Chat games by purpose and ownership	Architecture	Pending
P16-D30	Shared goals should support individual and collective progress	Flexibility	Pending
P16-D31	Personal journaling should be private by default	Data sensitivity	Pending
P16-D32	Grow dashboard modules should be configurable	User control	Pending
P16-D33	Pik Pulse owns ranking infrastructure	Architectural consistency	Pending
P16-D34	Explore and Grow define domain-specific recommendation eligibility	Domain ownership	Pending
P16-D35	AI assistance requires explicit user initiation and review	Responsible AI	Pending
P16-D36	Personal progress must not be interpreted as relationship quality	Ethical integrity	Pending
P16-D37	External booking, ticketing and travel operations remain conditional	Scope control	Pending
P16-D38	Health, financial and legal obligations must not be inferred from ordinary Grow records	Safety	Pending
42. Research gaps and specialist review
Gap ID	Research question	Why it matters	Next action
P16-G01	Which place categories are most important for initial users?	Product scope	User research
P16-G02	Which places-data providers offer sufficient Indian coverage?	Market and integration feasibility	Provider evaluation
P16-G03	How accurate are third-party opening-hour records?	User trust	Data quality study
P16-G04	What place details should be displayed first?	Usability	Prototype testing
P16-G05	Which dining filters create genuine decision value?	Recommendation usefulness	User research
P16-G06	How should dietary preferences be represented safely?	Privacy and safety	Specialist review
P16-G07	What activity categories should be available at launch?	Scope	User research
P16-G08	How should activity difficulty and safety information be sourced?	Physical safety	Specialist review
P16-G09	What shared planning model is easiest to understand?	UX	Usability testing
P16-G10	Should shared plans support multiple owners?	Permissions	Architecture review
P16-G11	What participant confirmation rules are appropriate?	Consent	Product research
P16-G12	How should plan changes be handled after confirmation?	Coordination	Workflow testing
P16-G13	Which event providers offer reliable regional coverage?	Data quality	Provider research
P16-G14	What travel features create value without becoming an operational travel service?	Scope	Product validation
P16-G15	Which travel information requires official sources?	Safety	Legal and content review
P16-G16	How should trip budgets handle uncertain costs?	Financial accuracy	UX and data research
P16-G17	How should festival dates and regional variations be maintained?	Calendar accuracy	Data-source review
P16-G18	How can festival discovery remain inclusive without inferring religion?	Privacy	Ethical review
P16-G19	What cultural information requires regional expert validation?	Accuracy	Cultural review
P16-G20	What outfit coordination features are genuinely useful?	Product value	User research
P16-G21	Should wardrobe management be part of Pik or a later extension?	Scope	Product decision
P16-G22	What privacy model is appropriate for shared memories?	Consent	Trust review
P16-G23	Which bucket-list collaboration features are necessary?	Complexity	Prototype testing
P16-G24	Which Grow features should be available independently of social connections?	Product positioning	User research
P16-G25	What goal templates are useful without becoming prescriptive?	Usability	Research
P16-G26	What grooming routine templates are appropriate across different cultures and preferences?	Inclusion	Specialist review
P16-G27	What fitness functionality can be safely provided without medical scope?	Safety	Health specialist review
P16-G28	Which activity integrations are worth supporting?	Technical feasibility	Integration assessment
P16-G29	What learning integrations are reliable and useful?	Learning value	Provider research
P16-G30	How should habit progress be presented without coercive streaks?	Ethical design	Behavioural research
P16-G31	What promise acknowledgement model is understandable?	Consent	UX research
P16-G32	How should participants resolve disagreements about shared completion?	Governance	Product research
P16-G33	What reminder frequency gives utility without notification fatigue?	User experience	Experimentation
P16-G34	What challenge formats encourage participation without pressure?	Ethical engagement	User research
P16-G35	Which games belong in Grow rather than Chat or Social?	Ownership	Architecture review
P16-G36	What shared-goal permissions are necessary?	Privacy	Trust and UX review
P16-G37	Should journaling be part of the first Grow release?	Sensitive-data burden	Scope review
P16-G38	What dashboard metrics are useful without becoming personal scores?	User wellbeing	Product research
P16-G39	Which recommendation signals are acceptable for each domain?	Responsible personalisation	Pik Pulse review
P16-G40	What are the costs and limitations of the required external integrations?	Commercial and technical feasibility	Engineering assessment
43. Product governance and risk register
Risk ID	Risk	Potential impact	Required mitigation
P16-R01	Inaccurate venue information	Wasted journeys and reduced trust	Source provenance and freshness
P16-R02	Incorrect opening hours	Failed plans	Revalidation
P16-R03	Unsafe or misleading activity information	Physical harm	Safety review and clear limitations
P16-R04	Unauthorised location exposure	Physical safety and privacy harm	Permission enforcement
P16-R05	Outdated event information	Missed or cancelled events	Source updates
P16-R06	External booking confusion	Financial and trust problems	Clear handoff states
P16-R07	Shared-plan coercion	Social pressure	Decline and withdrawal controls
P16-R08	Unauthorised sharing of memories	Privacy harm	Private-by-default controls
P16-R09	Festival preference misinterpretation	Sensitive identity inference	Preference separation
P16-R10	Body-image pressure from outfit features	User harm	Inclusive non-judgemental design
P16-R11	Medical interpretation of fitness data	Health harm	Strict product boundary
P16-R12	Shame-based routine notifications	Emotional pressure	Non-punitive reminders
P16-R13	Promise features treated as legal contracts	Misunderstanding and conflict	Explicit disclaimers and limited semantics
P16-R14	Shared-goal data exposed to unauthorised participants	Privacy harm	Fine-grained permissions
P16-R15	Sensitive journal data accessed by AI without consent	Serious privacy breach	Explicit access and strict data boundaries
P16-R16	Recommendation bias	Unfair or irrelevant suggestions	Auditing and user controls
P16-R17	Paid placement hidden in recommendations	Loss of trust	Clear sponsorship labels
P16-R18	Excessive external integrations	Operational complexity	Integration prioritisation
P16-R19	Reminder delivery failures	Missed commitments	Retry and failure handling
P16-R20	Duplicate or inconsistent shared records	Data integrity problems	Idempotency and authoritative state
44. Prompt 16 completeness audit
Required subject from source prompt	Coverage
Place discovery	Covered
Restaurants	Covered
Cafés	Covered
Activities	Covered
Dates	Covered
Events	Covered
Travel	Covered
Festivals	Covered
Cultural experiences	Covered
Outfit coordination	Covered
Shared plans	Covered
Bucket lists	Covered
Self-development	Covered
Grooming	Covered
Hygiene	Covered
Fitness	Covered
Learning	Covered
Routines	Covered
Promises	Covered
Reminders	Covered
Challenges	Covered
Games	Covered
Memories	Covered
Shared goals	Covered
Data entities	Covered
Recommendation criteria	Covered
User workflows	Covered
External dependencies	Covered
45. Final assessment
Prompt 16 complete
Report: Explore and Grow Complete Decomposition

Deliverables
- 15 Explore modules.
- 14 Grow modules.
- Place, restaurant and café discovery.
- Activities, dates and shared experiences.
- Events and travel.
- Festivals and cultural preferences.
- Outfit coordination.
- Shared plans and invitations.
- Bucket lists and memories.
- Personal development.
- Grooming and hygiene routines.
- Fitness and learning goals.
- Habits and routines.
- Promises and commitments.
- Reminders and milestones.
- Challenges and games.
- Shared goals.
- Reflection and journaling.
- Progress dashboard.
- Recommendation inputs and controls.
- External integration register.
- Logical data entities.
- Permission matrix.
- System functions and events.
- Workflow catalogue.
- Cross-pillar responsibilities.
- Edge cases and non-functional requirements.
- Acceptance criteria.
- Proposed decisions and research gaps.
Decomposition: COMPLETED

Owner approval: PENDING

Scientific and specialist review: REQUIRED FOR SELECTED FEATURES

Technical feasibility: REQUIRES STAGE 5

Architecture: NOT STARTED

Application development: NOT AUTHORISED
46. Final architectural conclusion
Explore and Grow should form Pik's experience and personal-development layer.

Explore helps users move from interest to discovery, from discovery to planning, and from planning to an experience. Grow helps users move from intention to action, from action to reflection, and from reflection to an adjusted personal goal.

The most important architectural distinction is that these pillars should support human autonomy rather than control it:
1. Explore can suggest an experience, but the user decides whether to participate.
2. A shared plan requires explicit participation, not inferred consent.
3. Grow can organise a goal, but it cannot determine a person's worth from progress.
4. A promise is not automatically a legal or financial obligation.
5. Personal memories, routines, journals and progress remain under the user's control.
6. AI and recommendations can assist, but must not silently take over decisions.
The proposed architecture keeps Explore useful as an independent discovery product and Grow useful as an independent personal-development product, while allowing both to integrate with Pik's social and connection features when users choose.
Next — Prompt 17: Pik AI, Pik Pulse and Pik Trust Decomposition
This report will decompose:
- Pik AI assistance and conversational assistance.
- Profile and questionnaire intelligence.
- People and content recommendations.
- Content ranking and trend detection.
- Safety intelligence and fraud prevention.
- Privacy controls and security monitoring.
- Moderation and explainability.
- Deterministic rules versus machine learning versus generative AI.
- Consent, human oversight, model limitations and user controls.
Stage 2 progress: 6 of 10 prompts complete.

No application code has been authorised, and no interim Markdown file has been created.

next
Worked for 6m 46s
Stage 2 — Complete Feature Decomposition
