PROMPT 33 — DISCOVER AND CONNECT UX JOURNEYS
Objective: Design complete user journeys for people discovery, search, filtering, profile viewing, compatibility information, friendship requests, dating intentions, casual connections, connection acceptance, Connection Portal progression and relationship management. Define all screens, interactions, transitions, feedback, empty states, errors, permissions and privacy choices.

Product: Pik — Pik Prema Ishq Kadal
Scope: Discover and Connect
Deliverable: UX journey and interaction-design specification, not application code.

This report follows the Discover and Connect UX prompt in the planning document. It translates the previously established feature decomposition and consent boundaries into user-visible journeys.
1. UX objectives and design principles
Discover and Connect must make it easy for users to find people, understand why they are being shown, express their intentions, initiate voluntary interaction and manage connections without ambiguity or pressure.

The experience must satisfy these objectives:
1. Make connection intentions clear before users initiate contact.
2. Keep discovery controls understandable and reversible.
3. Present profile information with clear provenance and visibility.
4. Distinguish friendship, adult dating and casual social intentions.
5. Make connection requests explicit and recipient-controlled.
6. Distinguish following, requesting, accepting and becoming connected.
7. Make progression through the Connection Portal voluntary and mutual.
8. Allow connections to pause, change or end without coercion.
9. Provide accessible feedback for every important action.
10. Preserve privacy, safety and user autonomy throughout the journey.
1.1 Foundational interaction principles
Principle	UX requirement
Intent clarity	Users understand the purpose of an interaction
Consent	Requests require an explicit user action
Mutuality	Shared relationship states require mutual confirmation
Reversibility	Users can undo or change appropriate choices
Transparency	Recommendation and verification labels are accurate
Privacy	Visibility and sharing controls are understandable
Progressive disclosure	Complex options appear when relevant
Non-coercion	No artificial urgency or forced progression
Accessibility	Core journeys work with assistive technologies
Consistency	Common controls behave consistently across Discover and Connect
1.2 Terminology that must remain distinct
Term	Meaning
Profile view	A user views another person's permitted profile information
Follow	A one-way subscription to permitted public or shared updates
Connection request	An explicit request to establish a connection
Accepted request	The recipient has accepted the request
Active connection	A mutual connection relationship exists
Connection Portal	A private area for managing mutually shared connection information
Friendship intention	A user-declared intention to explore friendship
Dating intention	A user-declared adult dating intention
Casual social intention	A user-declared interest in casual social interaction
Relationship progression	A voluntary, mutually confirmed change in a connection's status
Block	A safety and access restriction
Report	A request for platform review of potentially harmful behaviour
A profile view is not consent to contact. A follow is not a mutual connection. An accepted request is not consent to romantic or sexual interaction.
2. Discover and Connect information architecture
The user-facing navigation should separate the discovery experience from the management of established connections.
2.1 Proposed navigation hierarchy
Discover

People discovery and search
For You

Personalised, controlled discovery
Search

Direct search and filters
Interests

Interest-based discovery
Intentions

Friendship, dating, casual social
Profile

View, understand and choose an interaction
Follow

One-way updates, where permitted
Connect

Mutual connection request
Connect

Requests · Connections · Connection Portal
2.2 Connect navigation
Proposed Connect tabs:
- Requests: Incoming and outgoing requests, including pending states.
- Connections: Existing mutual connections.
- Connection Portal: Shared information and mutually confirmed progression.
- Archived or ended: Connections that are paused or ended, where retention is permitted.
Safety controls such as block, report and restrict should remain accessible from profiles, request details and connection management.
2.3 Navigation behaviour
- Preserve search filters when users return from a profile.
- Preserve scroll position where doing so is predictable and useful.
- Make the current destination visually and programmatically identifiable.
- Provide a clear back action.
- Do not make swipe gestures the only way to navigate.
- Do not use hidden navigation as the only way to reach safety controls.
- Use consistent placement for profile actions and overflow menus.
- Warn users before discarding meaningful unsaved changes.
Android's navigation guidance supports clearly labelled top-level destinations and distinguishes navigation between destinations from tabs within a destination. The final navigation structure must be tested against Pik's actual information density and device sizes. Material Design 3 Guidelines+1

3. Complete Discover screen inventory
Screen ID	Screen	Purpose
DIS-UX-001	Discover landing	Entry point for people discovery
DIS-UX-002	For You	Controlled personalised discovery
DIS-UX-003	Search	Search for people
DIS-UX-004	Search suggestions	Display suggested search terms
DIS-UX-005	Filter panel	Refine discovery
DIS-UX-006	Active filters	Show applied filters
DIS-UX-007	Interest discovery	Browse people by declared interests
DIS-UX-008	Connection intention selector	Choose friendship, dating or casual social context
DIS-UX-009	Discovery result list	Display eligible profiles
DIS-UX-010	Profile preview	Show a condensed profile
DIS-UX-011	Full profile	Show permitted profile information
DIS-UX-012	Profile interests	Display declared interests
DIS-UX-013	Profile questionnaire answers	Display answers users have chosen to share
DIS-UX-014	Verification information	Explain verification status and scope
DIS-UX-015	Recommendation explanation	Explain permitted relevance factors
DIS-UX-016	Follow confirmation	Explain follow behaviour
DIS-UX-017	Connection request composer	Compose a request
DIS-UX-018	Request preview	Review before sending
DIS-UX-019	Request sent	Confirm submission
DIS-UX-020	Discovery preferences	Manage discovery settings
DIS-UX-021	Block confirmation	Confirm access restriction
DIS-UX-022	Report flow	Submit a safety report
DIS-UX-023	Discovery empty state	Explain unavailable results
DIS-UX-024	Discovery error state	Recover from failures
This is a proposed inventory, not a final visual-design specification. The exact screen count may change after wireframing and usability testing.
4. Discover landing journey
4.1 Entry conditions
A user may enter Discover from:
- Main navigation.
- A shared profile link.
- A user-approved recommendation.
- A search shortcut.
- An interest category.
- An invitation to explore a community or connection category.
The application must check account eligibility, discovery settings and any relevant restrictions before showing people.
4.2 Landing screen content
The proposed Discover landing page contains:
1. Screen title.
2. Connection-intention context.
3. Search field.
4. Filter shortcut.
5. Interest shortcuts.
6. Recommendation feed or result list.
7. Recommendation explanation entry point.
8. Personalisation controls.
9. Safety and privacy access.
4.3 First-time Discover experience
First-time discovery
1. Explain discovery — Briefly explain that users can explore people according to their own selected intentions.
2. Select an intention — Let the user choose a discovery context or skip it where permitted.
3. Set optional preferences — Offer interests, language and other relevant filters.
4. Explain personalisation — State which information may be used to organise suggestions.
5. Show discovery — Present eligible results with controls to refine or reset.
4.4 First-time interaction rules
- Do not force users to complete every questionnaire before discovery.
- Do not require location permission merely to open Discover.
- Do not imply that a profile is incomplete or undesirable because optional fields are skipped.
- Clearly label any unavailable function.
- Do not create artificial urgency by displaying fake activity or limited-time profile availability.
4.5 Landing states
State	User-visible behaviour
Initial loading	Show stable loading placeholders
First-time	Explain discovery and offer optional preferences
Results available	Show eligible profile results
No results	Explain the reason where possible and offer filter adjustment
Offline	Preserve current state and offer retry
Restricted	Explain that discovery is unavailable without revealing another user's private restriction details
Service error	Show a recoverable error
Personalisation paused	Show non-personalised or explicitly filtered discovery
5. Search and filtering journey
5.1 Search entry
The search field should support:
- Names or usernames, subject to privacy settings.
- Declared interests.
- Interest categories.
- Languages users have chosen to display.
- Connection intentions users have chosen to make discoverable.
- Permitted profile attributes.
- Relevant public topics.
Search must not expose hidden profile attributes or reveal users who have opted out of the relevant discovery context.
5.2 Search interaction sequence
1. User opens Discover.
2. User taps the search field.
3. Keyboard appears.
4. User enters a query.
5. Search suggestions may appear.
6. User submits or selects a suggestion.
7. Search results load.
8. User optionally applies filters.
9. User opens a result.
10. On returning, the previous query and filter state are preserved.
5.3 Search suggestions
Suggestions may include:
- Recently used search terms, with a clear option to remove them.
- Popular interest categories, clearly distinguished from personalised suggestions.
- Typing corrections.
- Search categories.
- User-declared interest terms.
Search suggestions must not expose another person's private search history.
5.4 Proposed filter groups
Filter group	Example options	UX rule
Connection intention	Friendship, adult dating, casual social	Must match permitted user-selected intent
Interests	Music, trekking, movies, gaming, food	Multi-select
Language	Languages users choose to display	No ethnicity inference
Location	User-selected distance or area	Optional permission
Age eligibility	Adult dating eligibility constraints	Enforce server-side
Profile attributes	Only attributes explicitly made discoverable	No hidden-field access
Verification	Verified-status filter, where appropriate	Explain what verification means
Availability	Optional user-declared availability	Do not infer from online status
5.5 Filter panel behaviour
The filter panel should provide:
- Clear group headings.
- Selected-value indicators.
- Apply action.
- Reset action.
- Cancel action.
- Active-filter count.
- Clear indication of mandatory eligibility constraints versus optional preferences.
Do not place mandatory safety restrictions in a user-removable preference group.
5.6 Filter interaction example
Example: Discover preferences
Connection intention
Friendship
Adult dating
Casual social connection
Interests

Select one or more interests.
[x] Trekking
[x] Photography
[ ] Gaming
[ ] Music
[ ] Movies
[ ] Food
[ ] Travel
[ ] Technology
Language
Any language
English
Telugu
Hindi
Malayalam
[ ] Show profiles with the relevant verification status
Current selections

Intent: friendship

Interests: Trekking, Photography

Language: Any

Verification filter: Off
ResetReview selections
Illustrative design prototype only. These controls do not access or change a live Pik account.
5.7 Search result design
Each result should display only information that the profile owner has permitted to be shown in that discovery context.

Potential elements:
- Profile image or approved avatar.
- Display name.
- Optional short description.
- User-declared interests.
- Connection intention, if discoverable.
- Selected language.
- Verification indicator with an explanation.
- Recommendation reason, where applicable.
- Follow and connect actions.
Avoid:
- Popularity scores.
- Attractiveness ratings.
- Relationship compatibility percentages.
- Online-status pressure.
- Unverified claims about user behaviour.
- Public rankings of people.
5.8 Search failure and empty states
Scenario	Recommended response
No results	Explain that no eligible profiles matched the current search
Too many filters	Offer to relax optional filters
Misspelled query	Offer a correction without changing it automatically
Network failure	Preserve query and filters; offer retry
Search service unavailable	Explain temporary unavailability
User blocked by viewer	Do not expose the blocking user's private information
Profile no longer available	Explain that the profile cannot currently be viewed
Search history cleared	Confirm that local or server-side history was cleared according to the applicable retention policy
6. Profile viewing journey
6.1 Profile entry points
A profile can be opened from:
- Discover results.
- Search results.
- A permitted public post.
- A community member list.
- A mutual connection's shared content, where visibility permits.
- A direct profile link, subject to privacy and eligibility.
6.2 Profile structure
Proposed profile sections:
1. Profile header.
2. Profile images and approved media.
3. Short introduction.
4. Connection intentions.
5. Declared interests.
6. Languages selected for display.
7. Optional hobbies and activities.
8. Selected questionnaire answers.
9. User-approved profile details.
10. Verification information.
11. Follow and connect controls.
12. Report and block access.
6.3 Profile information hierarchy
The profile should prioritise information that helps users understand the person's declared interests and intentions.

It should not encourage disclosure merely to increase a profile-completeness percentage.

Suggested hierarchy:
- Identity and introduction.
- Connection intentions.
- Shared interests.
- Optional personal details.
- Selected questions and answers.
- Verification explanation.
- Interaction controls.
6.4 Profile visibility rules
Every field should have an explicit visibility state.
Visibility	Meaning
Public	Visible to permitted public audiences
Discoverable	Visible in relevant discovery contexts
Connections only	Visible to approved connections
Selected audience	Visible to a user-defined audience
Private	Visible only to the owner and authorised processing systems
Hidden or removed	Not available for ordinary profile display
The interface must not imply that hidden information is available to another user.
6.5 Questionnaire answers
- Only answers selected for sharing should appear.
- Users should be able to edit or remove shared answers.
- Sensitive or highly personal questions should not be displayed by default.
- Users should understand who can see an answer before sharing it.
- Skipping a question must not be represented as a negative trait.
6.6 Profile confidence versus verification
These concepts must not be merged.

Profile information coverage may indicate how much information a user has chosen to provide.

Verification status indicates that a defined verification procedure was completed.

Neither establishes honesty, authenticity of every statement, character, trustworthiness or relationship suitability.

Suggested labels:
- "Profile details added."
- "Identity check completed" only when that accurately describes the actual check.
- "Photo check completed" where applicable.
- "Some profile information has not been verified."
Avoid a single universal "trust score".
6.7 Recommendation explanations
Acceptable examples:
- "You both selected trekking."
- "This profile lists photography as an interest."
- "You selected friendship discovery."
- "This profile is within the distance range you chose."
Unacceptable examples:
- "You are 96% compatible."
- "This person is emotionally available."
- "This person is likely to fall in love with you."
- "They are loyal."
- "They are secretly interested in you."
The explanation must be supported by permitted data and accurately describe what the system used.
6.8 Profile actions
Primary actions:
- Follow.
- Connect.
- View shared interests.
- Return to discovery.
Secondary actions:
- Share profile, subject to privacy.
- Mute or hide recommendations.
- Report.
- Block.
- Manage visibility or safety preferences.
The Connect action should be visually clear, but it should not dominate the profile to the point of encouraging impulsive requests.
7. Follow journey
Follow is a one-way relationship and must be separate from mutual connection.
7.1 Follow sequence
1. User views a profile.
2. User selects Follow.
3. System checks whether following is permitted.
4. Follow state is updated.
5. Confirmation is shown.
6. User may optionally manage notification preferences.
7.2 Follow states
State	Meaning
Not following	No follow relationship
Following	Follow action completed
Requested	Private account follow request pending, if supported
Removed	Follow relationship ended
Restricted	Follow action unavailable under applicable rules
7.3 Follow UX safeguards
- Clearly explain whether a follow is public or private.
- Do not treat follow as a connection request.
- Do not automatically enable every notification.
- Provide an unfollow action.
- Respect account privacy settings.
- Avoid exposing private follower lists unless the owner has permitted it.
8. Connection request journey
Connection requests are one of the most consequential interactions in Discover and Connect.

The request must be voluntary, understandable and reversible where appropriate.
8.1 Request initiation
1. User opens an eligible profile.
2. User selects Connect.
3. Pik presents the selected connection intention.
4. User chooses the relevant intention, where multiple intentions are available.
5. User may write an optional introduction.
6. User reviews the recipient and request context.
7. User explicitly confirms.
8. Pik records the request and displays its status.
8.2 Request composer
The composer should include:
- Recipient identity.
- Selected connection intention.
- Optional introductory message.
- Clear explanation of what sending means.
- Privacy reminder where appropriate.
- Cancel action.
- Send request action.
Do not preselect a romantic intention merely because the user is browsing an adult dating category.
8.3 Request-intention examples
Intention	Suggested user-facing explanation
Friendship	"I'd like to connect as friends."
Adult dating	"I'd like to explore a dating connection."
Casual social	"I'd like to connect casually and see whether we share interests."
These labels describe the sender's stated intention, not the recipient's consent to any particular activity.
8.4 Request confirmation
Before sending, the user should see:
- Who will receive the request.
- What intention is attached.
- Whether an introductory message will be sent.
- Whether the request can be cancelled.
- What happens after the recipient responds.
The action should not be disguised as a simple profile like or follow.
8.5 Request state model
Connection request lifecycle
Draft
Pending
Accepted
Mutual connection can begin
Declined
No connection created
Other possible transitions
- Sender cancels a pending request.
- Request expires under an approved policy.
- Recipient blocks the sender.
- Platform restricts the request due to safety or eligibility rules.
8.6 Incoming request screen
An incoming request should show:
- Sender's permitted profile information.
- Declared connection intention.
- Introductory message, if provided.
- Accept.
- Decline.
- View profile.
- Report.
- Block.
Declining should not require the recipient to explain their decision.
8.7 Decline behaviour
After a decline:
- The request is closed.
- The sender receives only the status information allowed by the product's disclosure policy.
- No automatic second request should be sent.
- The system must respect any retry restriction.
- The recipient should not be pressured to reconsider.
8.8 Cancellation behaviour
A sender may cancel a pending request where policy allows.

The UI should distinguish:
- Request cancelled by sender.
- Request declined by recipient.
- Request expired.
- Request unavailable due to a restriction.
These states must not be collapsed into a misleading generic "failed" state.
8.9 Duplicate requests
The system should prevent confusing duplicate requests between the same two users in the same applicable context.

If an existing request is pending, display its status and permitted actions rather than generating another request.
8.10 Connection request notification
Notifications should be:
- Accurate.
- Respectful.
- Configurable.
- Rate-limited.
- Free of misleading urgency.
Examples:
- "You received a connection request."
- "Your request was accepted."
- "Your request was cancelled."
Do not use emotionally manipulative notification copy such as "Your chance at love is disappearing."
9. Accepted connection and initial interaction
Acceptance establishes a mutual connection within the scope of the selected product intention. It does not establish romance, exclusivity, sexual consent or a commitment.
9.1 Acceptance journey
1. Recipient selects Accept.
2. Pik displays a concise confirmation.
3. Recipient confirms.
4. The connection becomes active.
5. Both users receive an appropriate confirmation.
6. Available communication options are presented according to each user's settings.
7. The Connection Portal becomes available where applicable.
9.2 Acceptance confirmation
Suggested copy:
You're connected. You can now start a conversation and explore shared interests together. You both remain in control of what you share and how the connection develops.

9.3 Initial connection screen
Potential elements:
- Connection confirmation.
- Shared declared interests.
- Start chat.
- View profile.
- Explore an activity together.
- Manage connection.
- Open Connection Portal.
Avoid immediately asking users to label their relationship.
9.4 First-message experience
The chat entry point may offer optional prompts based on:
- Declared shared interests.
- Publicly available content.
- User-selected conversation topics.
- A user-requested AI draft.
It must not inspect private conversations to infer what either user should say.

Example prompt:
You both selected photography. Would you like to start with a conversation about favourite places to take photos?

The prompt must be optional and dismissible.
10. Connection Portal UX
The Connection Portal is a private, shared space for information and activities that both connected users choose to manage together.

It is not a mandatory relationship-status system.
10.1 Portal purpose
The Portal should help connected users:
- View shared connection information.
- Manage mutually agreed milestones.
- Plan shared activities.
- Maintain a shared bucket list.
- Record memories.
- Coordinate promises and commitments.
- Manage shared expenses where explicitly agreed.
- Understand and change their connection settings.
10.2 Portal entry
The Portal should be available only when the required mutual connection state exists.

A user should be able to:
- Open the Portal.
- View shared content.
- Review visibility and contribution settings.
- Leave or end the relevant shared space, subject to data and agreement rules.
10.3 Proposed Portal navigation
Section	Purpose
Overview	Shared information and connection settings
Journey	Mutually confirmed progression milestones
Plans	Shared activities and future plans
Memories	User-approved shared memories
Bucket list	Shared activities users want to explore
Promises	Explicitly recorded commitments
Expenses	Mutually acknowledged shared expense records
Calendar	Shared events and dates
Settings	Permissions, visibility, export and exit controls
10.4 Portal overview screen
The overview should show:
- Connection participants.
- Selected connection intention.
- Current mutually confirmed status, if any.
- Shared activities.
- Recent shared updates, subject to privacy.
- Pending invitations or decisions.
- Portal settings.
It should not display a relationship-quality score.
10.5 Shared versus individual information
This distinction is critical.
Information type	Ownership
Personal journal	Individual
Private goals	Individual
Shared activity plan	Shared when explicitly created or accepted
Shared memory	Shared according to participant permissions
Individual promise	Individual until accepted by another participant
Mutual commitment	Shared after acknowledgement and agreement
Shared expense proposal	Proposed, not yet agreed
Shared expense agreement	Agreed by the relevant participants
Relationship status	Mutual only where the status requires mutual confirmation
A user must not be able to publish another participant's private information into the shared Portal without permission.
10.6 Shared information permissions
Each shared item should identify:
- Creator.
- Participants.
- Visibility.
- Editing permissions.
- Acknowledgement state.
- Agreement state, where relevant.
- Created and modified timestamps.
- Retention and deletion rules.
10.7 Portal notifications
Notifications should distinguish:
- New shared item.
- Invitation to contribute.
- Request for acknowledgement.
- Shared plan update.
- Reminder.
- Expense proposal.
- Mutually confirmed status change.
An invitation to acknowledge a shared item must not imply that agreement has already occurred.
11. Relationship progression UX
Relationship progression should be voluntary, non-linear and mutually confirmed wherever the state represents a shared relationship status.
11.1 Progression principles
- No mandatory progression timeline.
- No requirement to move from friendship to romance.
- No automatic transition based on chat activity.
- No inference from shared expenses, gifts or dates.
- No pressure to disclose exclusivity.
- No public status unless both participants choose it.
- Either participant may decline a proposed change.
- A relationship may remain in the same state indefinitely.
- Users may choose to end or pause the connection.
11.2 Progression proposal journey
1. A participant opens Connection Portal.
2. Selects "Discuss a connection status change" or an equivalent neutral action.
3. Reviews the proposed status.
4. Sends a proposal to the other participant.
5. The other participant reviews it.
6. They may accept, decline or leave it pending.
7. The shared status changes only after the required mutual confirmation.
11.3 Proposed status model
State	Meaning
Connected	A mutual connection exists
Friendship	Both users confirm this shared status
Exploring dating	Both users confirm this shared status
Dating	Both users confirm this shared status
Exclusive	Both users explicitly confirm exclusivity
Paused	The shared connection is paused according to the applicable rules
Ended	The connection has ended
These are proposed labels. The final taxonomy requires product-owner approval and cultural and usability validation.
11.4 Progression screen
The screen should explain:
- Current mutually confirmed status.
- Proposed new status.
- Who initiated the proposal.
- What changes if accepted.
- Whether the status will be visible to others.
- How either user can later change or end it.
11.5 Declined progression
If a proposal is declined:
- The existing status remains unchanged.
- No automatic retry occurs.
- The proposer is not told private reasons unless the other user voluntarily provides them.
- The system must not treat the decline as evidence of a psychological state.
11.6 Pending progression
If a proposal remains pending:
- It is shown as awaiting a response.
- Notifications follow the user's notification settings.
- The proposer may cancel the proposal.
- The system must not create artificial countdown pressure.
11.7 Exclusivity
Exclusivity must never be inferred from:
- Message frequency.
- Dating activity.
- Profile visibility.
- Time spent together.
- Shared expenses.
- Gifts.
- Calendar events.
- A mutual connection.
It requires explicit mutual confirmation.
12. Connection management UX
A connection must remain manageable after acceptance.
12.1 Connection detail screen
Potential content:
- Connection name and profile image.
- Connection intention.
- Current mutual status, if any.
- Chat shortcut.
- Connection Portal shortcut.
- Shared activities.
- Shared memories.
- Privacy and notification settings.
- Pause or end controls.
- Report and block controls.
12.2 Pause connection
Pause is a temporary state that should be clearly explained.

Potential behaviour:
- Hide or reduce connection reminders.
- Pause optional shared activity prompts.
- Preserve permitted shared records.
- Avoid presenting pause as rejection.
- Allow either participant to review the pause settings.
The precise visibility and messaging behaviour must be defined before implementation.
12.3 End connection
The end-connection flow should distinguish:
- End the mutual connection.
- Leave a shared group or activity.
- Remove access to the Connection Portal.
- Unfollow.
- Block.
- Report.
These actions have different consequences and should not be bundled into one ambiguous button.
12.4 End-connection confirmation
Suggested copy:
Ending this connection will change how you interact with this person on Pik. Review the effects on chat access and shared information before confirming.

The confirmation screen should explain the actual consequences of the selected action.
12.5 Ending a connection
1. User opens connection management.
2. Selects End connection.
3. Pik explains the effects.
4. User reviews shared-data consequences.
5. User confirms.
6. Connection status is updated.
7. Each participant receives the permitted notification.
8. Related access permissions are updated.
12.6 Unmatch versus end connection
If Pik supports an unmatch function, its semantics must be defined separately.

Potential distinction:
- End connection: Ends the mutual connection while retaining permitted historical records.
- Unmatch: Removes the match relationship and may restrict future contact.
- Block: Prevents interaction according to platform policy.
- Report: Requests Trust review.
The final definitions require policy and legal review.
12.7 Reconnection
Reconnection should not be automatic.

If allowed:
- Both users must be eligible.
- Any previous block or safety restriction must be respected.
- The system should not expose private reasons for the earlier ending.
- Any new connection request must follow the approved consent flow.
12.8 Shared data after ending
This requires explicit product policy.

Potential approaches:
Data type	Proposed handling
Individual private content	Remains under the owner's control
Shared memories	Apply defined participant and retention rules
Shared plans	Mark as ended or cancelled where appropriate
Shared expense agreements	Preserve permitted records for legitimate purposes
Gifts	Do not create a debt
Promises	Preserve only according to their actual agreement and retention rules
Shared calendar events	Remove or update access as defined
Chat history	Apply the separate Chat retention and deletion policy
Ending a connection must not silently transfer ownership of another person's personal content.
13. UX permissions and privacy architecture
The interface must communicate what each action exposes and who can access the resulting information.
13.1 Permission categories
Permission	Example
Profile visibility	Whether an attribute appears in discovery
Discovery eligibility	Whether a user can appear in a specific discovery context
Follow visibility	Whether follower relationships are visible
Connection visibility	Whether a connection is publicly displayed
Shared Portal access	Whether a participant can view or edit shared items
Location permission	Whether a feature may use device location
Notification permission	Whether the user receives a category of notification
Media permission	Whether an image or video can be accessed
Contact permission	Whether contact-based discovery is enabled, if ever supported
13.2 Permission request design
A permission prompt should explain:
1. What is being requested.
2. Why it is needed.
3. Which feature needs it.
4. What happens if the user declines.
5. How the permission can be changed later.
Avoid asking for location, contacts, microphone or camera access before the user encounters a feature that needs it.
13.3 Location permission
Location-based discovery must support a manual alternative.

The user should be able to:
- Search by a manually selected area.
- Select a distance range.
- Avoid precise location sharing.
- Disable location use.
- Change location preferences.
A search radius is not consent to disclose a live location to other users.
13.4 Profile visibility controls
Visibility controls should be accessible from the relevant field or from a central profile-privacy page.

The user should understand the difference between:
- Visible on profile.
- Used for discovery.
- Used for recommendations.
- Shared with a connection.
- Private to the user.
A field may be private on the public profile while still being processed for an explicitly authorised internal feature. That distinction must be disclosed accurately.
13.5 Data correction and deletion
Users should have access to:
- Edit profile details.
- Remove optional answers.
- Reset discovery preferences.
- Remove or update interests.
- Review visibility.
- Request export.
- Request deletion.
- Review relevant consent settings.
Deletion and export must account for shared records and legitimate retention obligations. The interface should explain any exceptions instead of promising impossible instant deletion of every copy.
14. Error states, edge cases and recovery
The design must specify what happens when the expected journey cannot continue.
14.1 Discover errors
Error or edge case	Expected UX
No eligible profiles	Explain and offer optional filter changes
Search service unavailable	Preserve query and offer retry
Profile removed	Show a neutral unavailable state
Profile visibility changed	Refresh and explain that content is no longer available
User blocked	Enforce restrictions without revealing private block details
Location denied	Offer manual location search
Invalid filter combination	Identify the conflicting filters
Duplicate results	Suppress duplicates where appropriate
Stale recommendation	Refresh or mark the result unavailable
User changes discovery intention	Update eligible results after confirmation
14.2 Connect errors
Error or edge case	Expected UX
Request already pending	Show the existing request
Request already accepted	Open the connection instead of sending another request
Recipient no longer eligible	Explain that the request cannot be sent
Recipient disabled requests	Explain unavailability without revealing private settings
Network fails during submission	Show uncertain status and safely reconcile before retry
Duplicate submission	Prevent duplicate request creation
Recipient declines	Close request without demanding a reason
Request cancelled	Show cancellation confirmation
Account restricted	Apply the relevant restriction and explain available next steps
User blocks recipient	Apply block immediately according to Trust policy
14.3 Connection Portal errors
Error or edge case	Expected UX
No active mutual connection	Explain why the Portal is unavailable
Shared item not accessible	Explain permission restriction
Participant removed	Re-evaluate access and ownership
Conflict during simultaneous edits	Preserve both versions or request conflict resolution
Shared expense disputed	Keep agreement and payment states distinct
Connection ended	Apply the agreed retention and access policy
Offline update	Mark pending synchronisation
Duplicate submission	Prevent duplicate records
14.4 Network uncertainty
One particularly important interaction is a request submission that times out.

The user may not know whether the request reached the server.

The interface should not encourage repeated taps.

Recommended behaviour:
1. Disable repeated submission while the action is being reconciled.
2. Check the authoritative request state.
3. Display the actual status.
4. Offer retry only if the request was not created.
5. Preserve the user's draft if safe and appropriate.
14.5 Concurrent actions
The application must account for cases where two users act at nearly the same time.

Examples:
- A user accepts while the sender cancels.
- A user blocks while a request is pending.
- Both users propose different progression statuses.
- One user ends a connection while the other edits a shared plan.
The system must define authoritative state transitions and show a comprehensible result to both users.
15. Feedback, motion and interaction behaviour
15.1 Feedback principles
Every meaningful user action should provide appropriate feedback.
Action	Feedback
Search submitted	Loading and results state
Filter applied	Updated result count or result list
Follow selected	Follow-state confirmation
Request sent	Request-pending confirmation
Request accepted	Connection confirmation
Request declined	Updated request state
Shared item created	Creation confirmation
Shared status accepted	Mutual-status confirmation
Connection ended	End-state confirmation
Report submitted	Private report receipt confirmation
15.2 Motion
Motion should communicate state changes, not create pressure.

Suitable uses:
- Expanding a filter panel.
- Showing a selected tab.
- Confirming an action.
- Revealing a new request state.
Avoid:
- Endless animated discovery feeds.
- Excessive movement that interferes with reading.
- Countdown animations that create false urgency.
- Motion as the only indication of status.
Respect reduced-motion preferences.
15.3 Haptic feedback
Haptics may be used for meaningful interactions such as:
- Confirmation.
- Selection.
- Important status change.
They must be configurable and must not replace visual or spoken feedback.
15.4 Destructive actions
Actions such as block, end connection or delete should:
- Be clearly labelled.
- Explain the consequences.
- Avoid accidental activation.
- Offer confirmation where appropriate.
- Avoid using ambiguous icons alone.
Do not make safety actions difficult to access merely to reduce user churn.
16. Accessibility and inclusive interaction requirements
Pik is Android-first. Discover and Connect must support users with different visual, auditory, motor, cognitive and language requirements.
16.1 Touch targets
Android's accessibility guidance recommends touch targets of at least 48 × 48 dp for interactive elements. Where visual icons are smaller, the interactive hit area should still meet the recommended size. Android Accessibility Help+1


Apply this to:
- Follow and Connect buttons.
- Filter controls.
- Profile overflow menus.
- Request acceptance and decline.
- Report and block.
- Back navigation.
- Portal settings.
- Connection progression controls.
16.2 Screen-reader support
Every meaningful interactive element should have:
- A meaningful accessible name.
- An appropriate role.
- A clear state.
- A logical reading order.
- A useful description where the label alone is insufficient.
Examples:
- "Connect, button."
- "Following, button."
- "Connection request pending."
- "Verification information, button."
- "Friendship intention selected."
Do not expose sensitive profile information through accessibility announcements when the user does not have permission to see it.
16.3 Gesture alternatives
Swipe gestures may supplement interaction but must not be the only way to complete an important action.

Provide visible alternatives for:
- Opening a profile.
- Removing a result.
- Navigating between sections.
- Accepting or declining requests.
- Opening contextual menus.
Android recommends supporting accessibility actions rather than relying exclusively on gestures. developer.android.com+1

16.4 Visual accessibility
Requirements:
- Adequate text and control contrast.
- Scalable text.
- No reliance on colour alone.
- Clear focus indicators.
- Readable text over images.
- Avoidance of unnecessary text truncation.
- Consistent icon meanings.
- Accessible loading and error announcements.
WCAG 2.2 provides relevant criteria for focus visibility, target size, pointer gestures and accessible interaction. Pik should use WCAG 2.2 AA as a proposed design and testing target, with additional criteria considered where feasible. w3.org+2

16.5 Cognitive accessibility
- Use plain language.
- Avoid ambiguous labels such as "Level up your relationship".
- Explain consequences before irreversible actions.
- Keep request and progression states simple.
- Avoid unnecessary multi-step forms.
- Preserve progress during interruptions.
- Allow users to skip optional information.
- Provide predictable navigation.
- Avoid excessive notification prompts.
16.6 Language and localisation
The interface should be designed for translation from the beginning.

Consider:
- Telugu, Hindi, English and other supported languages.
- Longer translated labels.
- Different text direction where relevant.
- Script rendering and font support.
- Code-switching in user-generated content.
- Regional date and time formats.
- User-selected language preferences.
A user's chosen language should not be treated as evidence of ethnicity or religion.
17. Notifications and communication UX
Discover and Connect notifications should be useful, accurate and controllable.
17.1 Notification categories
Category	Example	Control
Connection requests	New request received	Configurable
Request updates	Request accepted or cancelled	Configurable
Connection activity	Relevant shared update	Configurable
Portal invitations	Invitation to contribute	Configurable
Progression proposals	Request to review a status change	Configurable
Safety and security	Important account or safety notification	Governed by policy
Recommendations	Optional discovery suggestions	Opt-in or configurable
17.2 Notification copy
Good:
- "You received a connection request."
- "Your connection request was accepted."
- "A shared plan was updated."
- "A connection-status proposal needs your review."
Avoid:
- "Someone is waiting for your love."
- "Your relationship is falling behind."
- "Don't lose your match."
- "They might forget you if you don't reply."
17.3 Notification preferences
Users should be able to:
- Disable optional discovery notifications.
- Set quiet hours.
- Control notification categories.
- Choose in-app versus push notification preferences where supported.
- Review important safety notifications separately.
- Manage notification previews on the lock screen.
The application should not assume that all users want to receive every update about another person's activity.
18. UX content and microcopy standards
The language used in Discover and Connect can influence how users understand consent, mutuality and relationship status.
18.1 Writing principles
- Neutral rather than emotionally manipulative.
- Direct rather than ambiguous.
- Clear about whether an action is one-way or mutual.
- Honest about what verification means.
- Explicit about what AI generated.
- Respectful when a request is declined.
- Non-judgemental when a user skips or changes an answer.
18.2 Recommended terminology
Avoid	Prefer
Your perfect match	Suggested profile
95% soulmate compatibility	Shared interests
They secretly like you	No inference or equivalent factual wording
Relationship failed	Connection ended
Incomplete person profile	Optional profile details not added
Rejected by someone	Request declined, if the status is disclosed
Your relationship level	Mutually confirmed connection status
Trust score	Specific verification or safety status
Must complete profile	Add optional profile details
18.3 Confirmation copy examples
Sending a request
Send this connection request to [display name]? They can accept or decline. Sending a request does not establish a mutual connection.

Accepting a request
Accept this request and establish a mutual connection? You can manage your connection preferences at any time.

Ending a connection
End this connection? Review the effects on chat access and shared information before continuing.

Changing a mutual status
Propose this status change? It will only update after the other participant confirms.

19. UX metrics and validation
Pik should evaluate whether Discover and Connect help users achieve their stated goals without creating unwanted pressure or privacy costs.
19.1 Discover metrics
- Search task completion rate.
- Search-result relevance reported by users.
- Filter comprehension.
- Time required to find a relevant result.
- Zero-result frequency.
- Profile information comprehension.
- Recommendation explanation comprehension.
- User control discoverability.
- Personalisation reset success.
- Accessibility task completion.
19.2 Connect metrics
- Request composition completion.
- Request-state comprehension.
- Duplicate request frequency.
- Request cancellation success.
- Recipient control comprehension.
- Acceptance and decline action comprehension.
- Connection-management task completion.
- Ability to end or pause a connection.
- Report and block accessibility.
Acceptance rate must not become an individual popularity score or be presented as a measure of attractiveness.
19.3 Connection Portal metrics
- Portal setup completion.
- Shared-item creation success.
- Permission comprehension.
- Shared-data visibility comprehension.
- Mutual-status proposal comprehension.
- Shared-plan completion.
- Expense agreement comprehension.
- Exit and data-management task success.
19.4 Trust and autonomy guardrails
Monitor:
- Accidental request submissions.
- Reports of unwanted contact.
- Block and restriction task success.
- Confusion about relationship status.
- Confusion about verification.
- Unintended exposure of private information.
- Notification complaints.
- User-reported pressure.
- Difficulties ending connections.
- Accessibility failures.
These are diagnostic product indicators, not psychological measurements of users.
19.5 Research methods
Recommended validation:
1. Moderated usability testing.
2. Unmoderated task-based testing.
3. Accessibility testing with assistive technology.
4. Scenario-based consent comprehension tests.
5. Diary studies of discovery and connection journeys.
6. Prototype comparison studies.
7. Longitudinal testing of connection-management comprehension.
8. Multilingual usability testing.
9. Privacy-control comprehension testing.
10. Safety scenario testing.
Research must include unsuccessful, declined, paused and ended journeys, not only successful connection creation.
20. Acceptance criteria
The following are proposed UX acceptance criteria. They are not a substitute for the full feature-level specification standard established earlier.
20.1 Discover acceptance criteria
ID	Acceptance criterion
DIS-AC-001	A user can open Discover without being forced to complete every optional profile field.
DIS-AC-002	A user can identify the selected discovery intention.
DIS-AC-003	Search results respect eligibility and visibility constraints.
DIS-AC-004	A user can apply, inspect and clear optional filters.
DIS-AC-005	Search state is preserved when returning from a profile where appropriate.
DIS-AC-006	No-result and service-error states provide understandable next actions.
DIS-AC-007	Profile information is displayed according to its visibility settings.
DIS-AC-008	Recommendation explanations are grounded in permitted information.
DIS-AC-009	Personalisation can be paused or reset according to the approved policy.
DIS-AC-010	Safety controls remain accessible from relevant discovery surfaces.
20.2 Connect acceptance criteria
ID	Acceptance criterion
CON-AC-001	Follow and Connect are visibly distinct actions.
CON-AC-002	A request displays its selected intention before submission.
CON-AC-003	The sender explicitly confirms the request.
CON-AC-004	A recipient can accept or decline without providing a reason.
CON-AC-005	Duplicate pending requests are prevented.
CON-AC-006	Request states are clearly distinguished.
CON-AC-007	Network uncertainty does not create duplicate submissions.
CON-AC-008	Connection acceptance does not imply romantic or sexual consent.
CON-AC-009	A user can pause or end a connection through an understandable workflow.
CON-AC-010	Block and report actions are available and distinct.
20.3 Connection Portal acceptance criteria
ID	Acceptance criterion
POR-AC-001	Portal access requires the applicable mutual connection state.
POR-AC-002	Shared and individual information are distinguishable.
POR-AC-003	Participants can understand who can view and edit shared information.
POR-AC-004	Shared status changes require the defined mutual confirmation.
POR-AC-005	Declining a status proposal does not automatically change the existing status.
POR-AC-006	Shared expenses distinguish proposal, acknowledgement, agreement and payment.
POR-AC-007	Ending a connection applies the defined shared-data access and retention rules.
POR-AC-008	No relationship-quality score is displayed.
20.4 Accessibility acceptance criteria
- All core journeys can be completed without relying solely on swipe gestures.
- Interactive Android targets meet the 48 × 48 dp design recommendation where applicable.
- Screen-reader labels identify actions and state.
- Text scaling does not make critical actions unavailable.
- Colour is not the only way to communicate request or connection states.
- Motion can be reduced.
- Error and confirmation messages are accessible.
- Core journeys are tested with supported assistive technologies.
21. Proposed UX decision register
These decisions require product-owner review.
ID	Decision required	Recommendation
P33-D01	Discover navigation model	Separate Discover from Connect
P33-D02	Discovery landing	Use a search-first entry with optional personalised discovery
P33-D03	Intention selection	Make the active context explicit
P33-D04	Filter behaviour	Provide visible active filters and reset
P33-D05	Profile hierarchy	Prioritise declared interests and intentions
P33-D06	Verification presentation	Explain the exact verification scope
P33-D07	Recommendation explanations	Use factual, source-grounded explanations
P33-D08	Follow semantics	Keep Follow separate from Connect
P33-D09	Request composer	Make connection intention explicit
P33-D10	Request cancellation	Permit cancellation of pending requests where policy allows
P33-D11	Duplicate requests	Prevent duplicates
P33-D12	Decline behaviour	Do not require a reason
P33-D13	Connection acceptance	Present a neutral mutual-connection confirmation
P33-D14	Connection Portal	Keep it optional and private by default
P33-D15	Shared information	Separate individual and shared ownership
P33-D16	Progression	Require mutual confirmation for shared status
P33-D17	Exclusivity	Require explicit mutual confirmation
P33-D18	Pause connection	Provide a distinct temporary state
P33-D19	End connection	Provide a clear, reversible-to-review but not necessarily reversible action
P33-D20	Unmatch semantics	Define separately from block and end connection
P33-D21	Reconnection	Require a new permitted mutual process
P33-D22	Location	Provide manual discovery alternatives
P33-D23	Notifications	Make optional social notifications configurable
P33-D24	Accessibility	Adopt WCAG 2.2 AA as a proposed target and Android accessibility guidance
P33-D25	Multilingual UX	Design for localisation from the start
P33-D26	Shared-data retention	Establish a separate policy for each shared data type
P33-D27	Profile completeness	Avoid presenting it as an honesty or quality score
P33-D28	Safety access	Keep block and report accessible throughout the journey
22. Research gaps and unresolved UX questions
The following require user research, prototype testing or policy decisions before finalising the experience.
ID	Research gap	Required investigation
P33-G01	Discover navigation complexity	Compare alternative navigation structures
P33-G02	Intention comprehension	Test whether users understand friendship, dating and casual social distinctions
P33-G03	Filter usability	Test filter discovery and configuration
P33-G04	Search expectations	Identify common search behaviours and terminology
P33-G05	Profile information hierarchy	Test what information users need before initiating contact
P33-G06	Verification comprehension	Test whether users understand verification limitations
P33-G07	Recommendation explanations	Test clarity, accuracy and perceived usefulness
P33-G08	Follow versus Connect	Test whether users understand the difference
P33-G09	Request composer	Test whether users understand what they are sending
P33-G10	Decline experience	Test recipient control and sender-facing status communication
P33-G11	Connection Portal	Validate whether users understand its purpose
P33-G12	Progression terminology	Test whether proposed statuses are understandable across cultures
P33-G13	Mutual confirmation	Test whether users understand that a proposal is not an established status
P33-G14	Connection pause	Determine expected behaviour during a pause
P33-G15	Connection ending	Test comprehension of consequences
P33-G16	Shared-data ownership	Investigate expectations around memories, plans and expenses
P33-G17	Location permissions	Test privacy comprehension and manual alternatives
P33-G18	Accessibility	Conduct assistive-technology testing
P33-G19	Multilingual interaction	Test regional-language and code-switching experiences
P33-G20	Social notifications	Determine which notifications are genuinely useful
P33-G21	Profile completeness	Test whether users interpret completion indicators as quality or honesty scores
P33-G22	Safety-control discoverability	Test access to block, report and restriction controls
P33-G23	Search privacy	Validate expectations around search history and visibility
P33-G24	Reconnection	Establish user expectations after an ended connection
P33-G25	Shared status changes	Test how users understand, accept and decline progression proposals
23. UX risk register
ID	Risk	Mitigation
P33-R01	Users confuse Follow with Connect	Separate labels and interaction outcomes
P33-R02	Users mistake acceptance for romantic consent	Explicitly explain connection scope
P33-R03	Users interpret profile coverage as honesty	Avoid honesty-oriented scores
P33-R04	Verification creates false confidence	Explain what was and was not checked
P33-R05	Recommendations appear psychologically authoritative	Use factual explanations only
P33-R06	Request flows create social pressure	Neutral copy and voluntary actions
P33-R07	Declining creates embarrassment	No mandatory explanation
P33-R08	Repeated requests become harassment	Duplicate prevention and restrictions
P33-R09	Progression implies a fixed relationship timeline	Non-linear and optional progression
P33-R10	One participant changes a shared status unilaterally	Mutual confirmation
P33-R11	Private information enters the shared Portal	Field-level permissions
P33-R12	Connection ending causes unexpected data loss	Explain retention and access effects
P33-R13	Location permission is over-collected	Contextual permission requests and manual search
P33-R14	Users cannot find safety controls	Persistent access to block and report
P33-R15	Notification copy manipulates emotions	Neutral and informative wording
P33-R16	Users cannot understand shared expense states	Separate proposal, agreement and payment
P33-R17	Users accidentally send requests	Review and explicit confirmation
P33-R18	Offline failures create duplicate requests	Idempotent submission and status reconciliation
P33-R19	Screen-reader users cannot complete journeys	Assistive-technology testing
P33-R20	Regional-language interfaces truncate content	Localisation and text-expansion testing
P33-R21	Users interpret a declined request as personal judgement	Neutral status communication
P33-R22	Shared records expose information after connection ending	Defined access and retention policy
P33-R23	Discovery ranking creates popularity concentration	Diversity and exposure controls
P33-R24	Users cannot distinguish private from public information	Clear visibility labels and previews
P33-R25	Safety restrictions reveal private enforcement details	Privacy-preserving explanations
24. Design and validation roadmap
The following sequence is recommended before implementation.
Phase	Work	Deliverable
1	Journey mapping	Discover and Connect journey maps
2	Information architecture	Navigation hierarchy and screen map
3	Low-fidelity design	Wireframes for all core screens
4	Interaction specification	Action, state and transition definitions
5	Content design	Labels, explanations, errors and confirmations
6	Accessibility review	Accessibility findings and corrections
7	Usability testing	Task-completion and comprehension results
8	Privacy and safety review	Approved permission and safety flows
9	High-fidelity prototype	Interactive UX prototype
10	Product approval	Signed-off UX specification
24.1 Recommended usability scenarios
Test at least these scenarios:
1. A new user discovers people without completing every optional questionnaire.
2. A user searches for people interested in trekking.
3. A user changes from friendship discovery to adult dating discovery.
4. A user opens a profile and understands the verification label.
5. A user follows someone without sending a connection request.
6. A user sends a friendship request.
7. A recipient declines a request.
8. A sender cancels a pending request.
9. A recipient accepts a request.
10. Two connected users open the Connection Portal.
11. One user proposes a relationship-status change.
12. The other user declines that proposal.
13. A user pauses a connection.
14. A user ends a connection.
15. A user blocks and reports another user.
16. A user completes the core discovery journey using a screen reader.
17. A user completes the journey with location permission disabled.
18. A user recovers from an interrupted connection-request submission.
Testing must include successful and unsuccessful paths.
25. Final recommendations
The Discover and Connect experience should be built around three distinct stages:

Discover: Find people using transparent, user-controlled criteria.

Connect: Express an intention and establish a mutual connection only when accepted.

Manage: Maintain, change, pause or end the connection through understandable and voluntary controls.

The most important UX decisions are:
1. Keep Follow, Connect, chat and relationship progression distinct.
2. Make the selected connection intention visible.
3. Use declared information for profile and recommendation explanations.
4. Explain verification without implying trustworthiness.
5. Keep requests voluntary and declines pressure-free.
6. Make Connection Portal optional and private by default.
7. Require mutual confirmation for shared relationship-status changes.
8. Separate personal information from shared information.
9. Explain the consequences of pausing and ending a connection.
10. Make accessibility and safety part of every journey rather than separate add-ons.
26. Evidence and reference register
The following external references support the accessibility and interaction-design recommendations. They are standards and platform guidance, not evidence that Pik's proposed journeys have already been validated.
Reference	Type	Relevance
W3C — WCAG 2.2	Accessibility standard	Focus, interaction, target size and accessible content
W3C — Understanding Focus Appearance	Supporting guidance	Keyboard focus visibility
Android Accessibility — Touch Target Size	Platform guidance	Recommended 48 × 48 dp touch targets
Android Developers — Make Apps More Accessible	Platform guidance	Touch, accessibility and interaction design
Android Developers — Accessibility Foundations	Platform guidance	Assistive input and alternatives to gestures
Material Design — Navigation Bar Guidelines	Design-system guidance	Top-level navigation and state behaviour
Material Design — Navigation Accessibility	Design-system guidance	Navigation labels and assistive technology
27. Prompt 33 completion and approval status
Report completed
Area	Status
Discover UX journeys	Specified
Search and filtering UX	Specified
Profile viewing UX	Specified
Follow and connection requests	Specified
Request acceptance and decline	Specified
Connection Portal UX	Specified
Relationship progression UX	Specified
Connection management	Specified
Privacy and permission interactions	Specified
Error and recovery states	Specified
Accessibility requirements	Proposed
UX metrics and acceptance criteria	Proposed
Decision register	Created
Research-gap register	Created
Risk register	Created
Interactive visual design	Not completed
User validation	Not conducted
Product-owner approval	Pending
Legal and safety review	Required
Technical implementation	Not authorised
Overall status: PROMPT 33 — UX JOURNEYS SPECIFIED — REQUIRES PROTOTYPE VALIDATION AND OWNER APPROVAL

Development status: No application code or implementation authorisation is granted by this report.

Next
Worked for 1m 48s
STAGE 4 — USER EXPERIENCE AND INTERACTION DESIGN
