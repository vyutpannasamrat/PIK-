PROMPT 35 — EXPLORE AND GROW UX JOURNEYS
Objective: Design journeys for discovering places, planning dates, selecting activities, exploring festivals, coordinating outfits, travelling, setting shared goals, managing promises, tracking routines, building memories and participating in games. Include location consent, budgets, availability, calendar behaviour and shared decision-making.

Product: Pik — Pik Prema Ishq Kadal
Scope: Explore and Grow
Deliverable: End-to-end UX journey and interaction specification. No application code.
1. Design objectives
Explore and Grow address two related but different user needs:
- Explore: Help people discover activities, places and experiences, individually or together.
- Grow: Help people organise personal goals, shared commitments, routines, memories and activities that they voluntarily choose to pursue.
Explore is primarily about discovering and coordinating experiences. Grow is about supporting chosen activities and goals over time.

Neither pillar should become an authority over the user's personal life or relationships.
1.1 Core UX objectives
1. Make discovery relevant without requiring excessive personal information.
2. Support individual and mutually agreed plans.
3. Make budgets, time, availability and location constraints visible.
4. Provide explicit consent before accessing or sharing location.
5. Make shared planning collaborative rather than assigning responsibility to one person.
6. Allow users to decline suggestions without social pressure.
7. Keep promises and commitments voluntary and editable.
8. Support private personal goals separately from shared goals.
9. Make memories and calendars controllable by their contributors.
10. Use games and challenges to encourage participation without punitive streaks or coercive rewards.
2. Explore information architecture
2.1 Proposed Explore navigation
Explore

Discover experiences and make plans
PlacesRestaurants and destinations
ActivitiesThings to do together
DatesDate ideas and planning
FestivalsCultural and seasonal events
TravelTrips and itineraries
OutfitsStyle and occasion planning
Plan and coordinate

Budget · Availability · Preferences · Calendar · Shared decisions
2.2 Explore screen inventory
Screen ID	Screen	Purpose
EXP-UX-001	Explore landing	Main discovery entry
EXP-UX-002	Place discovery	Find places
EXP-UX-003	Place search	Search by name or category
EXP-UX-004	Place filters	Refine discovery
EXP-UX-005	Place details	Inspect a destination
EXP-UX-006	Place map	Understand geographic context
EXP-UX-007	Activity discovery	Find experiences
EXP-UX-008	Activity details	Inspect an activity
EXP-UX-009	Date inspiration	Explore date ideas
EXP-UX-010	Date planner	Coordinate a date
EXP-UX-011	Festival discovery	Explore festivals and events
EXP-UX-012	Festival details	View festival information
EXP-UX-013	Outfit inspiration	Explore outfit ideas
EXP-UX-014	Outfit coordination	Coordinate selected outfits
EXP-UX-015	Travel discovery	Explore trips
EXP-UX-016	Trip planner	Build an itinerary
EXP-UX-017	Shared plan	Collaborate on a plan
EXP-UX-018	Budget planner	Manage proposed costs
EXP-UX-019	Availability planner	Compare available times
EXP-UX-020	Calendar	View personal and shared events
EXP-UX-021	Plan invitation	Invite another participant
EXP-UX-022	Plan response	Accept, decline or propose changes
EXP-UX-023	Plan confirmation	Confirm agreed details
EXP-UX-024	Plan management	Edit, cancel or complete a plan
EXP-UX-025	Saved places	Manage saved destinations
EXP-UX-026	Saved activities	Manage saved experiences
EXP-UX-027	Explore preferences	Configure discovery preferences
EXP-UX-028	Location settings	Control location access
3. Place discovery journey
Place discovery should help users find restaurants, cafés, parks, attractions, entertainment venues and other destinations relevant to their plans.
3.1 Entry points
- Explore landing page.
- Date inspiration.
- Shared plan.
- Festival or event page.
- Search.
- Saved places.
- A recommendation from Pik Pulse.
3.2 Discovery flow
1. User opens Places.
2. Selects a category or searches.
3. Optionally enters a city, neighbourhood or location.
4. Optionally enables current-location access.
5. Applies filters.
6. Reviews results.
7. Opens a place.
8. Reviews available details.
9. Saves it or proposes it for a plan.
3.3 Search and filters
Proposed filters:
Filter	UX purpose
Category	Restaurant, café, park, activity, attraction
Area	City, neighbourhood or manually entered location
Distance	Limit search radius
Price range	Match a stated budget
Rating	Optional quality signal, with source attribution
Accessibility	Identify known accessibility information
Cuisine	Narrow food discovery
Indoor/outdoor	Match activity preferences
Occasion	Casual outing, date, celebration, group activity
Availability	Show verified availability only when a reliable source exists
Do not display a venue as available, open or bookable unless the relevant data source supports that claim.
3.4 Place result card
A result card may show:
- Name.
- Category.
- Location.
- Price band, if supported.
- Rating and review count, if sourced.
- Relevant photos.
- Accessibility information, where available.
- Save action.
- Add to plan action.
Sponsored placement, if ever introduced, must be clearly labelled and must not masquerade as an organic recommendation.
3.5 Place detail screen
Suggested content hierarchy:
1. Place name and category.
2. Photos.
3. Address and geographic context.
4. Description.
5. Operating hours, with source and update information.
6. Price information.
7. Accessibility details.
8. Facilities and amenities.
9. User reviews or external review references, where licensed.
10. Directions.
11. Save.
12. Propose to a plan.
3.6 Map and directions
The map experience should be optional. Users must also be able to search by city, area or manually entered address.

An external maps handoff is a practical initial design: the user selects Directions, reviews the destination and opens the chosen navigation application. Google Maps URLs support place search and directions, including origin, destination and travel-mode parameters. developers.google.com+1


The map must not reveal another participant's current location unless that person explicitly shares it for that purpose.
3.7 Place recommendation explanations
Good explanations:
- "Matches your selected cuisine."
- "Within the budget you entered."
- "Located in the area you selected."
- "Suitable for an outdoor activity."
Avoid:
- "You will both love this place."
- "This is where your relationship should go."
- "Your partner secretly prefers this venue."
Recommendations should be based on disclosed preferences and explainable information.
4. Location consent and privacy UX
Location is particularly sensitive because Explore may involve physical meetings and travel.
4.1 Location modes
Offer three modes:
1. Manual location: User enters a city, area or address.
2. Approximate location: Used when broad geographic relevance is sufficient.
3. Precise location: Used only when a specific feature genuinely requires it and the user chooses to enable it.
4.2 Permission sequence
Do not request location permission immediately during registration.

Instead:
1. User opens a location-dependent feature.
2. Pik explains why location would help.
3. User chooses manual location or device location.
4. If device location is selected, request the minimum required Android permission.
5. Explain the result.
6. Provide a way to change or revoke the setting.
Android distinguishes approximate and precise location and recommends requesting only the level needed. Google Play also prefers foreground access over background access wherever possible. developer.android.com+2

4.3 Location consent copy
Suggested wording:
Use your location for nearby suggestions

Pik can use your location while you are using Explore to suggest nearby places and activities.

You can also enter a location manually instead.

Your location will not be shared with another person unless you explicitly choose to share it.

You can change your location permissions at any time in Settings.
4.4 Location-sharing distinction
The interface must distinguish:
- Using location to search for venues.
- Showing a destination on a shared plan.
- Sharing a meeting point.
- Sharing live location.
- Sharing a trip itinerary.
These are not interchangeable permissions.

Live location sharing should be a separate, optional feature with:
- Explicit recipient selection.
- Purpose.
- Duration.
- Start and stop controls.
- Clear active-sharing indicator.
- Immediate revocation.
- No automatic renewal without renewed consent.
Recommendation: Do not make continuous background location a prerequisite for ordinary Explore functionality. Android and Google Play guidance emphasises minimum-scope, foreground access for typical location features. Play Console Help+2

5. Activity discovery journey
Activities extend Explore beyond venue discovery.
5.1 Activity categories
Potential categories:
- Food experiences.
- Outdoor activities.
- Sports.
- Entertainment.
- Art and culture.
- Music.
- Gaming.
- Learning workshops.
- Fitness activities.
- Nature and sightseeing.
- Local events.
- At-home activities.
5.2 Activity discovery
1. User opens Activities.
2. Chooses a category or enters a search.
3. Selects individual or group context.
4. Applies optional filters.
5. Reviews activity cards.
6. Opens an activity.
7. Saves it or proposes it to a shared plan.
5.3 Activity detail
Display:
- Activity name.
- Description.
- Venue or location, if applicable.
- Expected duration, where supported.
- Price estimate or verified price.
- Physical requirements, where relevant.
- Age restrictions, where relevant.
- Accessibility information.
- Booking requirements.
- Provider information.
- Cancellation information, if sourced.
5.4 Activity suitability
Do not infer physical ability, health status or comfort from a profile.

Allow users to specify their own requirements and constraints. Examples include:
- "Prefer low physical effort."
- "Prefer indoor activities."
- "Need wheelchair-accessible access."
- "Prefer activities under two hours."
These should be treated as user-selected filters, not inferred traits.
6. Date inspiration and planning journey
Date planning should support consensual adult dating as one use case, not assume every connection is romantic.
6.1 Date inspiration
The user may explore:
- Casual coffee.
- Dinner.
- Movies.
- Outdoor walks.
- Cultural events.
- Games.
- Creative activities.
- Day trips.
- Celebrations.
- At-home activities.
The interface should also support friendship and group outings using the same underlying activity-planning capability.
6.2 Date planning flow
Collaborative date planning
1. Choose an experience — Select a date idea or activity.
2. Select participants — Choose the people invited.
3. Share preferences — Add budget, time, area and activity preferences.
4. Explore options — Review eligible places and activities.
5. Propose choices — Send one or more options for review.
6. Discuss — Use Chat or the shared plan discussion.
7. Agree — Confirm a mutually acceptable option.
8. Add to calendar — Add the confirmed event with consent.
9. Manage — Edit, reschedule or cancel.
6.3 Date planner screen
Sections:
- Plan title.
- Participants.
- Occasion or activity.
- Preferred date range.
- Time window.
- Location or area.
- Budget.
- Travel preferences.
- Candidate venues.
- Notes.
- Confirmation status.
6.4 Shared decision-making
Every participant should be able to:
- Accept a proposal.
- Decline a proposal.
- Suggest an alternative.
- Change their availability.
- Edit their own constraints.
- Withdraw from the plan.
A proposal is not a confirmed booking.

A plan should only become Confirmed after the required participants explicitly agree to the relevant details.
6.5 Date-planning status
Status	Meaning
Draft	Private plan being prepared
Proposed	Shared with participants
Reviewing	Participants are considering options
Changes requested	At least one participant proposed a change
Accepted	Participant accepted the proposal
Confirmed	Required participants agreed
Booked	External booking is confirmed, if verified
Completed	Marked completed by the relevant user or participants
Cancelled	Plan cancelled
Expired	Proposal no longer active
Do not treat a plan as booked merely because the participants confirmed an idea.
7. Budget planning UX
Budgeting should make shared spending transparent without creating financial pressure.
7.1 Budget fields
- Total estimated budget.
- Currency.
- Individual optional contribution.
- Expected venue or activity cost.
- Transport estimate.
- Food estimate.
- Other optional costs.
- Actual amount, if participants choose to record it.
7.2 Budget display
Illustrative shared plan budget
₹3,000
Example estimate only
Venue and activity

₹1,500
Food

₹1,000
Transport

₹500
Estimated total

₹3,000
7.3 Cost states
Clearly distinguish:
- Estimated cost.
- Quoted cost.
- Confirmed booking cost.
- Actual expense.
- Individually agreed contribution.
- Unallocated expense.
7.4 Shared expense safeguards
- No automatic debt creation.
- No automatic assumption of equal contribution.
- No pressure notifications for payment.
- No public financial scores.
- No debt collection functionality.
- No implication that paying more establishes greater affection or commitment.
A user-recorded expense is not automatically a binding financial obligation.
8. Availability and calendar UX
8.1 Availability planner
Users may share availability voluntarily.

The interface should allow:
- Select dates.
- Select time windows.
- Mark unavailable.
- Suggest alternatives.
- Withdraw previously shared availability.
- Set availability expiry.
Do not expose a user's complete personal calendar merely to coordinate a plan.
8.2 Availability display
Show only the information necessary for coordination, such as:
- Available.
- Unavailable.
- Tentative.
- Not shared.
Do not expose unrelated appointment titles or personal event details.
8.3 Calendar integration
Calendar integration should be opt-in.

Two possible approaches:
1. Create an event using an Android calendar intent so the user can review and save it.
2. Integrate with an authorised calendar provider after explicit permission and account connection.
Android provides calendar intents for event insertion, allowing the user to review the event in a calendar application. This is a suitable lower-permission starting point.
8.4 Calendar event fields
- Event name.
- Date.
- Start time.
- End time.
- Venue or meeting point.
- Participants, where supported.
- Notes.
- Reminder preference.
8.5 Calendar lifecycle
State	Behaviour
Draft	Event details being prepared
Proposed	Shared plan not yet confirmed
Confirmed	Required participants agreed
Calendar pending	Awaiting user calendar action
Added	User confirmed calendar insertion
Updated	Plan details changed
Cancelled	Plan cancelled
Completed	Event finished
A change to a shared plan must not silently overwrite a participant's personal calendar event.
9. Festival discovery journey
Pik's festival experience should help people discover, understand and participate in cultural occasions without assuming that everyone celebrates the same festivals or follows the same beliefs.
9.1 Festival categories
- National and public holidays.
- Regional festivals.
- Religious festivals.
- Cultural celebrations.
- Seasonal events.
- Community celebrations.
- Local fairs and events.
- International cultural occasions.
9.2 Festival discovery flow
1. User opens Festivals.
2. Selects a location or region.
3. Chooses optional interests and celebration preferences.
4. Browses upcoming festivals.
5. Opens a festival detail page.
6. Reviews cultural information and local events.
7. Saves the festival or proposes an activity.
8. Optionally creates a shared plan.
9.3 Festival detail screen
Include:
- Festival name.
- Date or date range.
- Region and location.
- Cultural background.
- Common traditions.
- Public events and activities.
- Local celebration options.
- Clothing or outfit inspiration.
- Food and experience suggestions.
- Sources for cultural information.
- Save and share controls.
Cultural explanations should be reviewed and sourced. Avoid presenting a regional or religious tradition as universal when practices vary.
9.4 Festival preference settings
Users should be able to distinguish:
- Interested in learning about a festival.
- Interested in attending public events.
- Interested in celebrating.
- Interested in cultural activities.
- Not interested in recommendations for this occasion.
Do not infer belief or religious identity from a user's interest in attending a festival.
9.5 Festival notifications
Potential reminders:
- Upcoming festival.
- Saved event approaching.
- Shared activity proposal.
- Confirmed plan reminder.
Users should control which categories they receive.
9.6 Festival planning
A festival plan may include:
- Participants.
- Date and time.
- Activity.
- Location.
- Outfit preferences.
- Budget.
- Travel arrangements.
- Food preferences.
- Meeting point.
No participant should be pressured to attend or celebrate.
10. Outfit inspiration and coordination journey
Outfit coordination is an optional social experience, not a mechanism for judging appearance or enforcing matching styles.
10.1 Outfit discovery
Potential categories:
- Casual.
- Formal.
- Traditional.
- Festival.
- Travel.
- Outdoor.
- Seasonal.
- Occasion-based.
- Themed group outfits.
10.2 Outfit flow
1. User opens Outfit Inspiration.
2. Selects an occasion.
3. Selects optional style preferences.
4. Browses inspiration.
5. Saves preferred ideas.
6. Optionally shares selected ideas with participants.
7. Participants respond or suggest alternatives.
8. The group finalises its own choices.
10.3 Outfit detail screen
Display:
- Outfit inspiration image.
- Clothing category.
- Style description.
- Optional colour palette.
- Occasion suitability.
- Weather context, if reliable.
- Optional product or shopping references, if introduced later.
- Save and share controls.
10.4 Coordination controls
Participants may choose:
- Same colour family.
- Complementary colours.
- Similar theme.
- Traditional or contemporary style.
- No coordination.
Each participant retains control over their own clothing choice.
10.5 Outfit privacy
- Private saved inspiration by default.
- No automatic sharing of personal photos.
- No appearance ranking.
- No body-shape or sensitive-attribute inference.
- No assumption that another participant must dress in a particular way.
11. Travel discovery and planning journey
Travel planning extends Explore into multi-day and multi-location experiences.
11.1 Travel discovery
Potential categories:
- Day trips.
- Weekend trips.
- Nature and adventure.
- Cultural tourism.
- City exploration.
- Road trips.
- Group travel.
- International travel.
11.2 Travel planning flow
Shared travel planning
1. Start a trip — Enter destination or travel theme.
2. Set dates — Select proposed travel dates.
3. Invite participants — Add people who may join.
4. Collect constraints — Budget, duration, travel preferences and accessibility needs.
5. Explore destinations — Review potential places and activities.
6. Build itinerary — Add locations, activities and travel intervals.
7. Review costs — Separate estimates from verified prices.
8. Agree — Participants review and confirm the plan.
9. Book externally — Use an authorised provider or booking service, if available.
10. Manage trip — Update itinerary and notify participants of changes.
11.3 Trip planner fields
- Trip name.
- Destination.
- Start and end dates.
- Participants.
- Departure location.
- Travel mode preference.
- Budget range.
- Accommodation preference.
- Activity preferences.
- Accessibility requirements.
- Daily itinerary.
- Important notes.
- Booking references, if manually added or securely integrated.
11.4 Itinerary structure
Each itinerary day may contain:
Field	Purpose
Day	Calendar date
Stop	Destination or activity
Start time	Planned start
End time	Planned end
Travel interval	Time between stops
Estimated cost	Planning estimate
Booking state	Unbooked, proposed or confirmed
Notes	Participant-specific information
The itinerary should flag unrealistic overlaps and insufficient transfer time where reliable route information is available.
11.5 Travel coordination
Participants should be able to:
- Suggest destinations.
- Add or remove activities.
- Comment on itinerary items.
- Accept or reject proposed dates.
- Set individual budget constraints.
- Withdraw from a trip.
- Review changes.
No participant should be treated as committed to travel simply because they were invited.
11.6 Travel booking boundary
Initial Explore should focus on discovery, itinerary creation and handoff to external providers.

Direct booking, payments, refunds, insurance, transport operations and accommodation fulfilment are separate business and regulatory capabilities. They require dedicated product, legal, security and operational assessment before being added.
11.7 Travel safety
- Show provider and source information.
- Do not invent availability or prices.
- Allow manual destination entry.
- Avoid automatic live-location sharing.
- Keep emergency contacts optional and user-controlled.
- Provide a clear route to external navigation.
- Do not promise emergency response or guaranteed traveller safety.
12. Shared plan experience
A shared plan is the common coordination layer for dates, activities, festivals and trips.
12.1 Shared plan screen
Suggested sections:
1. Plan title and status.
2. Participants.
3. Proposed date and time.
4. Location.
5. Activity or itinerary.
6. Budget.
7. Discussion.
8. Participant responses.
9. Calendar action.
10. Edit, withdraw and cancel actions.
12.2 Plan participant states
State	Meaning
Invited	Invitation sent
Considering	Participant has not decided
Accepted	Participant accepts the current proposal
Changes proposed	Participant wants modifications
Declined	Participant declined
Withdrawn	Participant left the plan
Confirmed	Required agreement achieved
12.3 Shared versus private information
The plan must distinguish:
- Shared plan information.
- Individual availability.
- Individual budget constraints.
- Private notes.
- Shared discussion.
- Calendar details.
- External booking references.
A participant should not automatically gain access to another participant's private calendar, personal goals or saved content.
12.4 Plan editing
Changes to time, venue, budget or participants should produce a visible update.

Participants should be able to review the changed details and reconfirm where the change materially affects their agreement.
12.5 Plan cancellation
The cancellation flow should:
1. Identify the plan.
2. Explain the effect of cancellation.
3. Identify any external booking that may need separate cancellation.
4. Ask for confirmation.
5. Notify affected participants.
6. Preserve the appropriate record.
Cancelling a Pik plan must not imply that an external reservation or purchase has also been cancelled.
13. Grow information architecture
Grow supports personal development and voluntary shared activities.
13.1 Proposed Grow navigation
Grow

Personal and shared development
GoalsPersonal and shared objectives
RoutinesOptional recurring activities
PromisesVoluntary commitments
MemoriesSelected experiences
GamesShared playful activities
ReflectionPrivate personal reflection
13.2 Grow screen inventory
Screen ID	Screen	Purpose
GRO-UX-001	Grow landing	Main Grow entry
GRO-UX-002	Personal goals	Manage personal goals
GRO-UX-003	Goal creation	Create a goal
GRO-UX-004	Goal detail	Review goal progress
GRO-UX-005	Shared goals	Manage mutually agreed goals
GRO-UX-006	Shared goal invitation	Invite another participant
GRO-UX-007	Goal progress	Update progress
GRO-UX-008	Routine list	Manage routines
GRO-UX-009	Routine creation	Create a routine
GRO-UX-010	Routine detail	Review routine settings
GRO-UX-011	Routine check-in	Record an optional activity
GRO-UX-012	Promise list	View voluntary commitments
GRO-UX-013	Promise creation	Create a promise
GRO-UX-014	Promise detail	Review terms and status
GRO-UX-015	Promise update	Modify or withdraw
GRO-UX-016	Memory collection	Browse saved memories
GRO-UX-017	Memory creation	Create a memory
GRO-UX-018	Memory detail	Review selected content
GRO-UX-019	Shared memories	Manage mutually shared memories
GRO-UX-020	Bucket list	Manage experiences to pursue
GRO-UX-021	Games landing	Discover games
GRO-UX-022	Game invitation	Invite participants
GRO-UX-023	Game session	Participate in a game
GRO-UX-024	Challenge detail	Review optional challenge
GRO-UX-025	Reflection	Private reflection
GRO-UX-026	Grow reminders	Configure reminders
GRO-UX-027	Grow settings	Manage privacy and preferences
GRO-UX-028	Grow history	Review permitted activity history
14. Personal goals journey
Goals should support self-directed development without implying that Pik can measure a person's worth or success.
14.1 Goal categories
Examples:
- Learning.
- Fitness and movement.
- Reading.
- Creative work.
- Travel.
- Personal organisation.
- Social activities.
- Skill development.
- Hobby exploration.
- Financial planning as a personal organisational activity, without turning Pik into a financial service.
14.2 Goal creation flow
1. User selects Create Goal.
2. Enters a goal title.
3. Adds an optional description.
4. Chooses a target or milestone.
5. Sets an optional date.
6. Selects private or shared visibility.
7. Configures optional reminders.
8. Saves the goal.
14.3 Goal detail
Display:
- Goal title.
- Description.
- Target.
- Milestones.
- Optional progress.
- Target date.
- Reminder settings.
- Visibility.
- Edit and archive actions.
14.4 Goal progress
Progress should be user-controlled.

Possible representations:
- Not started.
- In progress.
- Paused.
- Completed.
- Archived.
- Discontinued.
Do not automatically classify a user as unsuccessful for pausing or abandoning a goal.
14.5 Shared goals
A shared goal requires explicit agreement from each participant.

Examples:
- Read a book together.
- Learn a language.
- Visit a destination.
- Complete a creative project.
- Try a new activity.
- Exercise together, if both choose.
Each participant should retain control over their own progress entries.
14.6 Shared goal invitation
The invitation must display:
- Goal title.
- Purpose.
- Expected participation.
- Target date, if any.
- Shared visibility.
- Reminder expectations.
- Accept, decline and discuss actions.
A declined invitation should not trigger repeated requests.
14.7 Shared goal lifecycle
State	Meaning
Draft	Created privately
Invited	Awaiting participants
Active	Required participants accepted
Paused	Participants or owner paused it
Completed	Marked completed
Withdrawn	Participant withdrew
Archived	No longer active
Shared goals must never be treated as proof of relationship progression or commitment.
15. Routines and habit tracking journey
Routines should support user-selected repetition without making users feel punished for missing a day.
15.1 Routine categories
- Reading.
- Learning.
- Exercise.
- Creative practice.
- Personal organisation.
- Relaxation.
- Hobby practice.
- Social activities.
- Other user-defined routines.
15.2 Routine creation
1. User selects Create Routine.
2. Names the routine.
3. Sets a desired frequency.
4. Chooses a reminder, if needed.
5. Sets a private or shared visibility.
6. Reviews the configuration.
7. Saves.
15.3 Routine frequency
Potential options:
- Daily.
- Selected days.
- Weekly.
- Monthly.
- Custom schedule.
- No schedule.
15.4 Routine check-in
A check-in should allow:
- Completed.
- Partially completed.
- Skipped.
- Not applicable.
- Add private note.
Do not force users to explain why they skipped a routine.
15.5 Streaks and progress
Recommendation:
- Make streaks optional.
- Do not reset a user's entire history after one missed day.
- Avoid shame-based notifications.
- Do not use routine completion to rank users.
- Provide pause and restart.
- Allow users to disable progress tracking.
A missed routine is simply an incomplete entry, not a moral failure.
15.6 Routine privacy
Personal routines should be private by default.

Shared routine visibility must require an explicit choice. Participants should be able to leave shared routines without losing control over their personal history.
16. Promises and commitments journey
Promises are a distinct Grow feature because they represent a commitment that a user voluntarily chooses to record.
16.1 Promise creation
A user may create:
- A personal promise.
- A promise to another participant.
- A mutually acknowledged commitment.
The system must distinguish these types.
16.2 Promise creation fields
- Title.
- Description.
- Participants.
- Expected action.
- Optional due date.
- Optional reminder.
- Visibility.
- Agreement status.
- Optional completion evidence, if the user chooses.
16.3 Promise confirmation
For a promise involving another person:
1. Initiator creates the proposal.
2. Recipient receives an invitation.
3. Recipient reviews the proposed wording.
4. Recipient accepts, declines or requests changes.
5. The promise becomes mutually acknowledged only after the required acceptance.
A unilateral statement must not be represented as a mutual commitment.
16.4 Promise states
State	Meaning
Draft	Not shared
Proposed	Awaiting response
Accepted	Mutually acknowledged
Changes requested	Wording or terms need revision
Active	Commitment is in progress
Completed	Marked complete
Paused	Temporarily inactive
Withdrawn	No longer active
Expired	Due date passed without completion
16.5 Promise management
Participants should be able to:
- Review the original wording.
- Update their own proposed terms.
- Request changes.
- Pause.
- Withdraw.
- Mark completed.
- Configure reminders.
Where an accepted commitment changes materially, the updated version should require renewed agreement.
16.6 Promise safeguards
Promises must not become:
- Debt instruments.
- Legal contracts.
- Proof of love or loyalty.
- Evidence of cheating or dishonesty.
- A mechanism for monitoring another person's behaviour.
- A tool for coercive reminders.
Pik should not make a judgement about whether someone is a good or bad person because a promise was not completed.
17. Memories and shared experiences journey
Memories should let users preserve experiences they deliberately choose to save.
17.1 Memory creation
Potential memory content:
- Photo.
- Video.
- Text.
- Date.
- Place.
- Activity.
- Selected participants.
- Optional notes.
- Optional tags.
17.2 Memory creation flow
1. User selects Create Memory.
2. Chooses permitted content.
3. Adds a title or caption.
4. Selects a date and optional place.
5. Chooses private or shared visibility.
6. Reviews the selected content.
7. Saves the memory.
17.3 Memory visibility
Type	Visibility
Private memory	Creator only
Shared memory	Explicitly selected participants
Community memory	Approved community audience, if supported
Public content reference	Public only if independently permitted
A person appearing in a photograph should not automatically be treated as having consented to every form of publication or redistribution.
17.4 Shared memories
Shared memories require explicit participant selection and clear visibility.

Participants should be able to:
- View the memory.
- Add permitted contributions.
- Manage their own uploaded content.
- Remove their participation where applicable.
- Request removal of content that affects their privacy.
- Understand what remains visible after a connection ends.
17.5 Memory lifecycle
- Draft.
- Saved.
- Shared.
- Edited.
- Archived.
- Deleted.
- Restricted.
17.6 Memory safeguards
- No automatic creation from private messages.
- No automatic public publishing.
- No automatic location tagging.
- No forced relationship milestones.
- No assumption that a shared memory proves emotional significance.
- Clear retention and deletion controls.
18. Bucket lists and experiences
Bucket lists are collections of things a user would like to experience.
18.1 Bucket-list types
- Personal bucket list.
- Shared bucket list.
- Travel bucket list.
- Learning bucket list.
- Activities bucket list.
- Festival and cultural experiences.
18.2 Bucket-list item
Each item may include:
- Title.
- Description.
- Category.
- Optional location.
- Optional target date.
- Private or shared visibility.
- Status.
- Related plan.
18.3 Statuses
- Want to try.
- Considering.
- Planned.
- In progress.
- Completed.
- No longer interested.
Users should be able to remove an item without needing to justify the change.
18.4 Shared bucket lists
A shared bucket-list item may be:
- Suggested by one participant.
- Accepted by others.
- Modified collaboratively.
- Converted into a plan.
- Completed by participants.
A suggestion is not a commitment until participants agree.
19. Games and challenges UX
Games provide optional shared experiences. They should not be used to force conversation, disclosure or emotional vulnerability.
19.1 Game categories
- Trivia.
- Word games.
- Puzzle games.
- Creative prompts.
- Collaborative games.
- Light conversation games.
- Knowledge challenges.
- Team activities.
19.2 Game discovery
1. User opens Games.
2. Selects a category.
3. Reviews game rules and content.
4. Checks participant and age eligibility.
5. Starts a solo or shared session.
6. Invites participants, if applicable.
7. Plays.
8. Ends or exits the session.
19.3 Game detail
Show:
- Game name.
- Description.
- Rules.
- Number of participants.
- Expected duration.
- Content category.
- Optional accessibility information.
- Start and invite actions.
19.4 Shared game invitation
The invitation should show:
- Game.
- Participant list.
- Expected duration.
- Optional content description.
- Accept or decline controls.
19.5 Challenges
Challenges may support:
- Learning a skill.
- Trying an activity.
- Completing a creative task.
- Exploring a location.
- Reading or watching selected content.
Participation must be optional.
19.6 Ethical gamification
Do not use:
- Punitive streak loss.
- Social ranking based on participation.
- Public shame for incomplete challenges.
- Artificial urgency.
- Compulsory daily check-ins.
- Relationship progression rewards.
- Rewards for disclosing private information.
Games should remain enjoyable even when a user chooses to stop.
20. Reflection and personal notes
Reflection provides a private space for a user to record thoughts about personal goals and experiences.
20.1 Reflection screen
Potential capabilities:
- Private text entry.
- Optional prompts.
- Date-based organisation.
- Search.
- Archive.
- Export or deletion, subject to product policy.
20.2 Privacy defaults
Reflection content should be private by default.

It must not automatically:
- Enter a shared memory.
- Appear in a connection's Portal.
- Become a Social post.
- Be used for recommendation or relationship scoring.
- Be analysed for mental-health diagnosis.
20.3 Optional prompts
Examples:
- "What did you enjoy about this experience?"
- "What would you like to try next?"
- "What did you learn?"
- "What would you like to remember?"
Prompts should be optional and non-judgemental.
21. Reminders and notifications in Grow
21.1 Reminder categories
- Goal reminder.
- Routine reminder.
- Promise due date.
- Shared plan update.
- Calendar event.
- Travel itinerary change.
- Game invitation.
- Memory anniversary, if enabled.
21.2 Reminder controls
Users should be able to:
- Enable or disable individual reminders.
- Change reminder timing.
- Pause reminders.
- Set quiet hours.
- Dismiss a reminder.
- Remove an associated goal or routine.
- Control shared versus personal notifications.
21.3 Reminder language
Good:
- "Your reading routine is scheduled for today."
- "Your shared plan has a proposed time change."
- "Your goal has a milestone due this week."
- "A participant responded to your invitation."
Avoid:
- "You failed again."
- "You are disappointing everyone."
- "They are waiting for you to prove you care."
- "Your relationship is falling behind."
22. Cross-pillar journeys and integration
Explore and Grow should connect with other Pik pillars without creating unwanted information sharing.
Integration	Expected behaviour	Permission boundary
Explore → Chat	Share a place or plan	User chooses recipient
Explore → Connect	Propose an experience to an eligible connection	Explicit invitation
Explore → Calendar	Add confirmed plan	User-controlled calendar handoff
Explore → Social	Share a selected experience	Explicit audience selection
Explore → Pik Pulse	Receive place and activity suggestions	Permitted preference context
Explore → Pik Trust	Report unsafe venue or content information	Defined reporting process
Grow → Chat	Discuss a shared goal or promise	Explicit sharing
Grow → Connection Portal	Add a shared memory or goal	Mutual visibility consent
Grow → Calendar	Schedule selected routines or goals	User-controlled event creation
Grow → Social	Publish selected achievements	Explicit publishing
Grow → Pik AI	Request help organising goals	User-selected context
Grow → Pik Trust	Report misuse or harassment	Defined safety workflow
22.1 Data ownership principles
- Personal goals belong to their creator.
- Shared goals require explicit participation.
- Private routines remain private.
- Shared memories have defined contributor permissions.
- Personal reflections are private.
- Calendar access is separate from plan visibility.
- Location access is separate from live location sharing.
- A connection ending must not automatically expose private data or erase another person's independently owned records.
23. Error states and recovery
23.1 Explore failure scenarios
Scenario	Expected UX
Location permission denied	Continue with manual location
Approximate location only	Explain reduced geographic precision
Location unavailable	Allow retry or manual entry
No search results	Suggest broader filters
Place information unavailable	Explain missing information
Venue hours uncertain	Avoid claiming open status
Price unavailable	Label price as unavailable
External booking fails	Preserve plan and show provider handoff status
Map application unavailable	Show address and directions alternatives
Participant declines plan	Keep proposal declined; do not repeatedly prompt
Availability conflict	Offer alternative times
Budget exceeded	Show estimate difference without judgement
Calendar handoff cancelled	Keep the Pik plan unchanged
Trip itinerary conflict	Identify overlapping items
Festival date uncertain	Show source and uncertainty
Shared plan participant withdraws	Update participation and plan status
23.2 Grow failure scenarios
Scenario	Expected UX
Goal invitation declined	Close invitation without pressure
Shared goal participant withdraws	Update membership and shared status
Routine reminder missed	No punitive reset
Goal date passes	Allow pause, revision or archive
Promise terms changed	Request renewed agreement where necessary
Memory upload fails	Preserve draft where feasible
Shared memory access revoked	Apply updated permissions
Game participant leaves	End or continue according to game rules
Reminder delivery fails	Preserve settings and explain where possible
Calendar event handoff cancelled	Do not mark it as added
User deletes reflection	Apply the disclosed deletion process
Connection ends	Preserve separate private and shared ownership rules
23.3 Offline states
Explore and Grow should clearly distinguish:
- Locally saved drafts.
- Shared plans not yet synchronised.
- Confirmed plans.
- External booking status.
- Calendar events.
- Pending memory uploads.
- Routine entries awaiting synchronisation.
Offline completion must not be presented as a successful shared update until the server has confirmed it.
24. Acceptance criteria
24.1 Explore acceptance criteria
ID	Acceptance criterion
EXP-AC-001	Users can search for places using a manual location.
EXP-AC-002	Location permission is requested only when a location-dependent feature is initiated.
EXP-AC-003	Users can use Explore without enabling precise location.
EXP-AC-004	Place information displays source and availability limitations where relevant.
EXP-AC-005	Users can save and remove saved places.
EXP-AC-006	Activity details communicate relevant restrictions and requirements.
EXP-AC-007	Date proposals distinguish proposals from confirmed plans.
EXP-AC-008	Participants can accept, decline or request changes.
EXP-AC-009	Budget displays distinguish estimates from actual costs.
EXP-AC-010	Calendar handoff requires an explicit user action.
EXP-AC-011	Festival preferences distinguish interest from belief.
EXP-AC-012	Outfit coordination remains voluntary.
EXP-AC-013	Travel itineraries support multiple stops and dates.
EXP-AC-014	External bookings are not represented as completed without confirmation.
EXP-AC-015	Location sharing is separate from venue search.
EXP-AC-016	Plan cancellation explains external booking consequences.
24.2 Grow acceptance criteria
ID	Acceptance criterion
GRO-AC-001	Users can create and manage private goals.
GRO-AC-002	Shared goals require participant acceptance.
GRO-AC-003	Users can pause or discontinue goals.
GRO-AC-004	Personal routines remain private by default.
GRO-AC-005	Routine check-ins are voluntary.
GRO-AC-006	Missed routines do not create punitive penalties.
GRO-AC-007	Shared promises distinguish proposed from mutually accepted commitments.
GRO-AC-008	Accepted promise changes follow the approved renewed-consent process.
GRO-AC-009	Memories have explicit visibility settings.
GRO-AC-010	Shared memories preserve contributor and access permissions.
GRO-AC-011	Bucket-list items can be removed without penalty.
GRO-AC-012	Games can be exited without social punishment.
GRO-AC-013	Reflection is private by default.
GRO-AC-014	Reminders are configurable and can be disabled.
GRO-AC-015	No Grow metric is used as a relationship-quality score.
24.3 Shared acceptance criteria
- Explore and Grow must work without unnecessary location or calendar permissions.
- Shared actions must distinguish proposed, accepted and confirmed states.
- Private data must not become shared automatically.
- Users must be able to withdraw from shared activities.
- Notifications must be configurable.
- Core actions must have accessible alternatives to gestures.
- Offline actions must not be represented as confirmed prematurely.
- Users must be able to review, export or delete applicable personal data according to the approved data lifecycle policy.
25. Proposed UX decision register
ID	Decision required	Recommendation
P35-D01	Explore navigation	Use Places, Activities, Dates, Festivals, Travel and Outfits
P35-D02	Place discovery	Support manual location and optional device location
P35-D03	Location accuracy	Use approximate location where sufficient
P35-D04	Background location	Exclude from initial Explore scope
P35-D05	Map integration	Provide optional map and external navigation handoff
P35-D06	Place data	Display provenance and freshness where available
P35-D07	Place filters	Support category, location, budget and accessibility
P35-D08	Date inspiration	Support friendship, dating and group activity contexts
P35-D09	Shared plans	Use a common coordination object
P35-D10	Plan confirmation	Require explicit participant agreement
P35-D11	Budget	Distinguish estimates, actuals and agreed contributions
P35-D12	Shared expenses	Do not automatically create debts
P35-D13	Calendar	Start with user-confirmed calendar handoff
P35-D14	Calendar permissions	Avoid broad calendar access where handoff is sufficient
P35-D15	Festivals	Separate cultural interest from belief
P35-D16	Festival content	Provide sourced cultural explanations
P35-D17	Outfit coordination	Make matching optional
P35-D18	Travel	Begin with discovery and itinerary planning
P35-D19	Travel booking	External provider handoff initially
P35-D20	Live location	Separate opt-in capability, not default behaviour
P35-D21	Grow navigation	Use Goals, Routines, Promises, Memories, Games and Reflection
P35-D22	Personal goals	Private by default
P35-D23	Shared goals	Require explicit acceptance
P35-D24	Routines	Make check-ins and streaks optional
P35-D25	Promises	Distinguish unilateral and mutually acknowledged commitments
P35-D26	Promise changes	Require renewed agreement for material changes
P35-D27	Memories	Require explicit audience and contributor permissions
P35-D28	Bucket lists	Support personal and shared lists
P35-D29	Games	Make participation voluntary
P35-D30	Reflection	Keep private by default
P35-D31	Reminders	Provide category-level controls and quiet hours
P35-D32	Connection ending	Preserve private/shared data ownership boundaries
P35-D33	AI support	User-requested organisation and suggestions only
P35-D34	Progress analytics	Descriptive, not judgemental
P35-D35	Commercial features	Defer payments and direct booking pending separate review
26. Research gaps
ID	Research gap	Required investigation
P35-G01	Place discovery	Validate category and filter priorities
P35-G02	Location permission	Test manual versus approximate location
P35-G03	Location comprehension	Test understanding of search versus sharing
P35-G04	Map experience	Compare embedded maps with external navigation
P35-G05	Place information	Determine which details users trust
P35-G06	Activity discovery	Validate category taxonomy
P35-G07	Date planning	Test multi-person proposal workflows
P35-G08	Shared decisions	Test acceptance and decline interactions
P35-G09	Budget comprehension	Test estimate and actual-cost distinction
P35-G10	Availability	Determine minimum information needed
P35-G11	Calendar	Validate calendar handoff and time-zone behaviour
P35-G12	Festival preferences	Test distinction between cultural interest and belief
P35-G13	Festival information	Identify reliable regional information sources
P35-G14	Outfit coordination	Test optional versus shared style controls
P35-G15	Travel planning	Validate itinerary complexity
P35-G16	Travel accessibility	Test representation of accessibility needs
P35-G17	External booking	Assess provider and transaction requirements
P35-G18	Personal goals	Validate goal-setting usability
P35-G19	Shared goals	Test invitation and withdrawal behaviour
P35-G20	Routine tracking	Evaluate non-punitive progress presentation
P35-G21	Promise UX	Test mutual agreement comprehension
P35-G22	Shared memories	Validate ownership and removal controls
P35-G23	Bucket lists	Test personal versus shared lists
P35-G24	Games	Identify preferred game categories
P35-G25	Reflection	Test privacy expectations
P35-G26	Notifications	Determine useful reminder frequency
P35-G27	Connection ending	Test shared-data consequences
P35-G28	Offline experience	Test pending and synchronisation states
P35-G29	Multilingual UX	Test local-language planning and reminders
P35-G30	Accessibility	Conduct assistive-technology usability tests
27. UX risk register
ID	Risk	Mitigation
P35-R01	Excessive location collection	Minimum-scope permissions
P35-R02	Location exposed to another person	Separate sharing consent
P35-R03	Inaccurate venue information	Source and freshness indicators
P35-R04	Misleading venue availability	Avoid unsupported open/bookable claims
P35-R05	Unwanted date pressure	Voluntary proposals and easy decline
P35-R06	Budget creates financial pressure	Estimates, no automatic obligations
P35-R07	Calendar information exposed	Handoff-first approach
P35-R08	External booking cancellation misunderstood	Separate booking and plan status
P35-R09	Cultural stereotyping	Regional sources and user controls
P35-R10	Religious identity inferred	Separate interest and belief
P35-R11	Outfit pressure	Optional coordination
P35-R12	Travel safety overstated	Accurate limitations and user controls
P35-R13	Unrealistic itineraries	Conflict and travel-time validation
P35-R14	Shared goals become coercive	Explicit consent and withdrawal
P35-R15	Routine tracking causes guilt	Non-punitive progress
P35-R16	Promises become debt or coercion	No legal or financial enforcement
P35-R17	Memories expose private media	Explicit audience controls
P35-R18	Shared data becomes inaccessible after connection ending	Defined ownership and retention rules
P35-R19	Games encourage compulsive engagement	No punitive streaks or manipulative rewards
P35-R20	Private reflection is exposed	Private defaults and access controls
P35-R21	Excessive reminders	Granular notification settings
P35-R22	AI gives inappropriate personal advice	Limited, transparent, user-initiated assistance
P35-R23	Incorrect calendar synchronisation	Explicit confirmation and reconciliation
P35-R24	Accessibility barriers	Accessible alternatives and testing
P35-R25	External provider data misuse	Vendor due diligence and data governance
28. Recommended design and validation roadmap
Phase	Work	Deliverable
1	Explore and Grow information architecture	Navigation map
2	Place and activity discovery	Discovery wireframes
3	Date and shared planning	Collaborative plan prototype
4	Budget and availability	Planning interaction specification
5	Calendar and location	Permission and integration flows
6	Festivals, outfits and travel	Discovery and coordination prototypes
7	Goals, routines and promises	Grow wireframes
8	Memories, bucket lists and games	Shared-experience prototypes
9	Privacy and safety review	Approved data and permission model
10	Accessibility and usability	Testing results and corrections
11	Product-owner approval	Signed-off UX specification
28.1 Minimum usability scenarios
Before implementation, test at least these scenarios:
1. Find a nearby place without granting precise location.
2. Search using a manually entered city.
3. Save and remove a place.
4. Propose a date activity.
5. Decline a shared plan.
6. Change the date of a proposed plan.
7. Review an estimated budget.
8. Add an agreed plan to a calendar.
9. Explore a festival without declaring a religious preference.
10. Coordinate outfits voluntarily.
11. Build a three-day trip itinerary.
12. Withdraw from a proposed trip.
13. Create a personal goal.
14. Invite someone to a shared goal.
15. Pause a routine.
16. Propose and mutually accept a promise.
17. Create a private memory.
18. Create a shared memory.
19. Add an item to a bucket list.
20. Leave a game session.
21. Create a private reflection.
22. Disable Grow reminders.
23. Revoke location access.
24. Review what happens to shared data when a connection ends.
29. Evidence and reference register
The following sources support specific platform and privacy design decisions. They do not constitute validation of Pik's product concepts.
Reference	Relevance
Android Developers — Request Location Permissions	Approximate and precise location; foreground and background access
Android Developers — Privacy Checklist	Location minimisation and privacy-by-design
Google Play — Background Location Permissions	Minimum scope and foreground-access preference
Android Developers — Runtime Location Permissions	Incremental permission requests
Google Maps Platform — Maps URLs Quick Reference	External map and navigation handoff
Android Developers — Calendar Provider and Intents	User-confirmed calendar insertion without broad calendar permissions
Google Play — User Data Policy	Transparency, consent, security and deletion obligations
30. Final recommendations
Explore
Prioritise:
- Place and activity discovery.
- Shared date and activity planning.
- Budget and availability coordination.
- Festival discovery.
- Optional outfit coordination.
- Travel discovery and itinerary planning.
- Calendar handoff.
- Explicit location consent.
Defer direct booking, payments, travel operations and continuous background location until separate validation and approval.
Grow
Prioritise:
- Personal goals.
- Shared goals.
- Routines.
- Voluntary promises.
- Private and shared memories.
- Bucket lists.
- Optional games.
- Private reflection.
- User-controlled reminders.
Do not create a system that scores users based on their discipline, promises, shared activities or relationship participation.
Central design principle
Explore helps people decide what they want to experience. Grow helps them organise what they voluntarily choose to pursue. Pik must never turn either experience into an obligation imposed on another person.
31. Prompt 35 completion and approval status
Report completed
Area	Status
Place discovery	Specified
Activity discovery	Specified
Date inspiration and planning	Specified
Shared plans	Specified
Location consent and privacy	Specified
Budget and availability	Specified
Calendar behaviour	Specified
Festival discovery	Specified
Outfit coordination	Specified
Travel discovery and itinerary	Specified
Personal goals	Specified
Shared goals	Specified
Routines	Specified
Promises	Specified
Memories	Specified
Bucket lists	Specified
Games and challenges	Specified
Reflection	Specified
Notifications and reminders	Specified
Error recovery	Specified
Acceptance criteria	Proposed
Decision register	Created
Research-gap register	Created
Risk register	Created
Interactive prototypes	Not completed
User validation	Not conducted
Product-owner approval	Pending
Legal, privacy and safety review	Required
Technical implementation	Not authorised
Overall status: PROMPT 35 — EXPLORE AND GROW UX SPECIFIED — REQUIRES PROTOTYPE VALIDATION AND OWNER APPROVAL

Development status: No application code or implementation authorisation is granted by this report.

Bext
Worked for 7s
STAGE 4 — USER EXPERIENCE AND INTERACTION DESIGN
