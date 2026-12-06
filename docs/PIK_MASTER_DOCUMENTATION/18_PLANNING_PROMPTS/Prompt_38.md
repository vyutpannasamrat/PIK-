Prompt 38 — Interaction states, microinteractions and error recovery
Stage 4 — UX Design Next in sequence

Project: Pik Prema Ishq Kadal
Prompt: 38 of 80
Status: Detailed UX research and product specification

1. Research objective
Design the complete interaction-state, microinteraction, feedback, transition and error-recovery framework for Pik.

The objective is to ensure that every interaction across Pik feels predictable, responsive, understandable and reliable.

Pik is not a simple dating application. It combines discovery, dating, friendship, social networking, messaging, AI assistance, recommendations, verification, safety, events and shared financial experiences.

Consequently, an interaction that works perfectly in one pillar may create problems in another.

For example:

A failed message delivery must not appear as a successfully delivered message.

A payment must not be repeated because the user tapped twice.

A deleted account must not continue appearing in discovery.

A blocked user must not regain access through another social surface.

An AI response must not display as complete when generation has failed.

A failed image upload must not force users to select the image again.

A connection request must not be duplicated because of network latency.

Core design principle: Every user action must have an understandable system response, a truthful status and an appropriate recovery path.

This prompt establishes a reusable interaction framework for all ten Pik pillars.

2. Research foundations
Interaction design should be informed by established usability, accessibility, mobile-platform and resilient-system principles.

2.1 Visibility of system status
Jakob Nielsen's usability heuristics identify visibility of system status as a fundamental usability principle.

Users should receive appropriate feedback about what the system is doing.

For Pik, this means:

Show when an operation begins.

Show when it is processing.

Show when it succeeds.

Show when it fails.

Explain when an operation is waiting for another event.

Never imply completion when the system has only received a request.

2.2 Error prevention and recovery
Nielsen's error-prevention and recovery principles are especially important for Pik because some operations have social, financial or privacy consequences.

Examples:

Sending a gift.

Sharing location.

Deleting a conversation.

Blocking another person.

Submitting a report.

Deleting an account.

Changing privacy permissions.

The design must distinguish reversible actions from irreversible actions.

2.3 Android interaction guidelines
Android's official design guidance and Jetpack Compose architecture documentation provide relevant foundations for:

UI state management.

Event handling.

Loading and empty states.

Navigation.

Lifecycle handling.

State restoration.

Responsive layouts.

System permission interactions.

Reference: Android Developers — Jetpack Compose.

2.4 Accessibility
WCAG 2.2 requires accessible feedback and error handling, including identifying errors, providing suggestions where appropriate, maintaining accessible status messages and respecting interaction requirements.

Pik should also respect Android accessibility services, including TalkBack, font scaling and reduced-motion preferences.

Reference: W3C — WCAG 2.2.

2.5 Resilient interaction design
Pik must assume that:

Mobile networks disconnect.

Requests time out.

Users switch applications.

Devices run out of memory.

Background applications are suspended.

Services become temporarily unavailable.

Multiple devices interact with the same account.

Two users perform conflicting actions simultaneously.

The interface must be designed around these conditions rather than assuming a permanently connected, perfectly functioning environment.

3. Complete interaction-state taxonomy
Pik must establish a common state vocabulary that can be reused across all pillars.

The following states are mandatory design categories from the original Prompt 38.

3.1 State catalogue
State

Meaning

Expected UX

Loading

Information is being retrieved

Display an appropriate loading indicator

Success

Operation completed successfully

Confirm completion

Empty

No relevant content exists

Explain why and provide a useful next action

Offline

Network connection unavailable

Explain connectivity limitations

Error

Operation failed

Explain the problem and recovery

Permission denied

Required permission unavailable

Explain why it is needed and offer settings guidance

Disabled

Feature is unavailable or switched off

Explain the reason and available alternatives

Pending

Operation is awaiting completion

Display its current status

Retrying

System is attempting recovery

Communicate retry activity

Deleted

Resource has been deleted

Reflect deletion accurately

Expired

Resource is no longer valid

Explain expiration and available alternatives

Restricted

Access or functionality is limited

Explain the restriction and applicable next steps

These states must be extended with contextual sub-states where necessary.

For example, a message can be:

Draft.

Sending.

Sent.

Delivered.

Read.

Failed.

Retrying.

Scheduled.

Edited.

Deleted.

A payment can be:

Not initiated.

Awaiting confirmation.

Processing.

Successful.

Failed.

Reversed.

Refunded.

Disputed.

A recommendation can be:

Loading.

Available.

Viewed.

Dismissed.

Hidden.

No longer eligible.

Unavailable.

Important: States must reflect actual system conditions, not merely visual animations or optimistic assumptions.

3.2 Global state versus local state
Pik should distinguish two categories.

Global or domain state

Represents the actual status of an operation or resource, such as a completed payment, blocked user or delivered message.

Local UI state

Represents the current interface presentation, such as an expanded panel, focused input, selected tab or visible tooltip.

A local UI transition must never falsely change the underlying domain status.

For example, tapping a heart icon can immediately animate, but the connection action must still be tracked separately until the server confirms it.

This separation follows Android's recommended distinction between persistent UI state and transient events. 

Android Developers
+1

4. Loading-state design
DevExpress Shimmer View for MAUI | .NET Multi-platform App UI | DevExpress Documentation
The Mental Load of Being Reachable - The Product Man
Loading UI designs, themes, templates and downloadable graphic elements on Dribbble
4.1 Loading-state categories
Pik should not use one loading animation everywhere.

Loading type

Appropriate use

Initial screen loading

Opening a screen for the first time

Inline loading

Loading one section or component

Skeleton loading

Loading predictable content structures

Button loading

Processing a user-triggered action

Background loading

Refreshing content without blocking the screen

Upload progress

Uploading images, videos or documents

Streaming loading

Receiving AI-generated or real-time content

Pagination loading

Fetching additional feed or search results

4.2 Skeleton loading
Skeleton interfaces should preserve the expected structure of content.

Examples:

Profile skeletons resemble profile cards.

Chat skeletons resemble message bubbles.

Feed skeletons resemble posts.

Event skeletons resemble event cards.

Dashboard skeletons resemble actual dashboard sections.

Example — Discover loading

Illustrative skeleton layout. It should reflect the final component structure.

Requirements:

Avoid large blank screens.

Preserve layout stability.

Do not display skeletons indefinitely.

Switch to an appropriate error or empty state when loading cannot continue.

Avoid flashing skeletons for content that loads almost instantly.

Respect reduced-motion settings.

4.3 Button loading
When a user initiates an operation, the button should communicate that the request is being processed.

Example:

Connection request
Default

Ready
Send request
Processing

Loading
Sending request...

Completed

Success
Request sent

Prevent duplicate submissions while a non-repeatable operation is processing.

4.4 Loading timeout policy
Loading must have an operational timeout strategy.

Proposed UX behaviour:

Situation

UX response

Very short operation

No indicator may be necessary

Brief operation

Inline progress

Longer operation

Progress indicator and contextual status

Long upload

Progress percentage where available

Uncertain duration

Indeterminate progress and explanation

Timeout

Transition to an appropriate error or pending state

Background operation

Allow the user to continue where safe

Do not invent progress percentages when the backend cannot provide meaningful progress information.

5. Success-state design
Success screen UI by Jaime Velasquez on Dribbble
Payment Success State UI – Clear, Reassuring & Clean :: Behance
Kelly Kang Portfolio
5.1 Success feedback levels
Pik should use three levels of confirmation.

Level 1 — Lightweight confirmation

For low-risk actions.

Examples:

Preference saved.

Post liked.

Story muted.

Notification setting updated.

Level 2 — Contextual confirmation

For actions that affect another user or change an important application state.

Examples:

Connection request sent.

Profile updated.

User blocked.

Report submitted.

Media uploaded.

Level 3 — Full confirmation

For significant financial, privacy or account operations.

Examples:

Payment completed.

Gift purchased.

Account deletion request accepted.

Subscription cancelled.

Identity verification completed.

5.2 Success feedback rules
Every success response must:

Identify the completed operation.

Confirm the correct resource.

Avoid claiming more than the system actually completed.

Provide a next action where useful.

Preserve a record for consequential operations where appropriate.

For example:

"Report submitted" does not mean "Report investigated."

"Deletion request received" does not mean "All personal data deleted."

"Payment initiated" does not mean "Payment completed."

"Verification submitted" does not mean "Identity verified."

5.3 Undo functionality
Undo should be available when an action can be safely reversed.

Potential applications:

Action

Proposed recovery

Archive conversation

Undo

Dismiss recommendation

Undo where supported

Mute notification category

Undo

Remove saved item

Undo

Delete draft

Restore where supported

Hide post

Undo

Unfollow

Undo where safe

Block account

Explicit unblocking through controls

Do not offer a misleading Undo action when the operation has already triggered an irreversible external consequence.

Material Design snackbars provide a useful model for lightweight, non-blocking feedback with a single contextual action. 

Material Design 3 Guidelines
+1

6. Empty-state design
Empty state - No messages by Niall Kiddle on Dribbble
Search & No Results | Empty States Screens by Vatsal Mehta on Dribbble
No Notifications & Add Bookmarks | Empty States Screens by Vatsal Mehta on Dribbble
An empty state must not simply communicate the absence of data.

It should help users understand why the screen is empty and what they can do next.

6.1 Empty-state categories
Category

Example

Recommended response

First-use empty

No conversations yet

Explain how to start

No results

Search returned nothing

Suggest refining the search

No recommendations

No eligible profiles currently available

Explain discovery settings

No activity

No notifications

Explain where updates appear

Filtered empty

Filters exclude all results

Offer filter adjustments

Deleted-content empty

Conversation was deleted

Explain available recovery limitations

Permission-dependent empty

Contacts unavailable

Explain the optional permission

Offline empty

No cached information

Explain the connection requirement

Temporarily unavailable

Service is unavailable

Provide retry or alternative

Restricted empty

User cannot access the resource

Explain the restriction appropriately

6.2 Empty-state structure
Every important empty state should contain:

A clear title.

A short explanation.

An appropriate illustration or icon where useful.

One primary next action.

Optional secondary action.

No misleading urgency.

Example:

Your conversations start here

You haven't started a conversation yet. Explore people and communities to find someone you'd like to connect with.

Explore Discover
6.3 Important distinction
An empty state must never imply that a user is unpopular, undesirable or rejected.

For example, "Nobody is interested in you" is unacceptable.

Prefer neutral language such as "No new connections right now."

7. Offline-state design
Basics of Native Mobile Design course lesson | Uxcel
7.1 Offline operating modes
Pik should distinguish:

Fully online.

Temporarily disconnected.

Offline with cached content.

Offline with queued operations.

Reconnecting.

Synchronising.

Synchronisation conflict.

Permanently unavailable network service.

7.2 Offline banner
You're offline

Some Pik features may be unavailable. Your locally saved information remains accessible where supported.
Offline mode
Retry connection

7.3 Offline capability matrix
Feature

Offline behaviour

View cached profiles

Allow where data is available and still valid

View cached messages

Allow

Compose messages

Save locally as drafts

Send messages

Queue where safe, with clear pending status

Browse cached content

Allow

Discover new people

Require network

Generate AI responses

Explain service unavailability unless supported offline

Upload media

Preserve the upload draft

Submit reports

Preserve draft and provide alternative urgent safety guidance

Change privacy settings

Do not falsely claim the server-side setting changed

Payments

Do not queue as completed transactions

Verification

Explain that verification requires connectivity

Account deletion

Clearly distinguish a saved request from an accepted server-side request

Android's offline-first architecture guidance recommends maintaining useful local data and synchronising changes when connectivity returns, while considering conflict resolution. 

Android Developers
+1

7.4 Reconnection behaviour
When connectivity returns:

Detect restored connectivity.

Resume eligible background synchronisation.

Revalidate pending operations.

Identify conflicts.

Avoid duplicate submissions.

Update the user-facing state.

Preserve operations that require explicit confirmation.

Critical rule: Reconnection must not automatically repeat financial, privacy-sensitive or irreversible actions without appropriate transaction-state checks.

8. Error-state design
Error & No Internet Connection by Akshay Syal on Dribbble
Form validation in React and React Native | by TechInsights | Medium
Mobile banking application service unavailable, outage or service down, network offline by hacker cyber attack, security issue, warning sign or error message on financial service mobile application.
8.1 Error taxonomy
Pik should maintain a standard error classification system.

Error class

Meaning

Validation error

User input does not meet requirements

Authentication error

User authentication is missing or invalid

Authorisation error

User lacks permission

Network error

Connectivity failure

Timeout error

Operation exceeded the allowed time

Server error

Backend processing failed

Conflict error

Resource changed or conflicts with another operation

Rate-limit error

Requests temporarily exceed permitted limits

Resource-not-found error

Requested resource does not exist or is inaccessible

Expired-resource error

Resource is no longer valid

Moderation error

Operation is restricted by policy

Payment error

Payment processing failed or requires investigation

Media error

Upload, decoding or processing failed

Dependency error

An external service is unavailable

8.2 Error-message design
Every user-facing error should contain:

What failed.

Why it failed, when known.

Whether the user's information was preserved.

Whether the operation may have succeeded despite the missing response.

What the user can do next.

Example:

Message couldn't be sent

Your message could not be confirmed as delivered.

Your message has been saved so you can retry.

Try again
Keep as draft
8.3 Error language rules
Avoid:

Unknown error.

Something went wrong.

Request failed.

Invalid operation.

Error 500.

These phrases may be acceptable as supplementary technical diagnostics but are insufficient as the only user-facing explanation.

Prefer:

"We couldn't load your messages."

"Your photo upload was interrupted."

"This connection request is no longer available."

"We couldn't verify your payment status. Check your transaction history before trying again."

8.4 Error persistence
Not all errors should disappear automatically.

Error type

Persistence

Minor temporary feedback

May disappear

Form validation

Remains until corrected

Failed payment

Remains accessible in transaction history

Security warning

Remains accessible in security centre

Moderation restriction

Remains accessible in account status

Failed upload

Remains available for retry or removal

Privacy operation failure

Remains until resolved or dismissed with status preserved

WCAG's error-identification guidance supports clear identification and actionable assistance rather than relying on generic error messages. 

W3C
+1

9. Permission-denied states

Pik will request access to sensitive device capabilities, including:

Camera.

Microphone.

Location.

Photos and videos.

Contacts.

Notifications.

Bluetooth, where relevant.

9.1 Permission interaction lifecycle
Permission not requested

Explain why the feature needs the permission before triggering the system request.

Permission requested

Use the appropriate Android permission interface.

Permission granted

Activate the relevant functionality.

Permission denied

Explain what functionality is unavailable and provide an alternative where possible.

Permission permanently denied or unavailable

Explain how the user can manage the permission through device settings, where applicable.

Permission revoked

Detect the change when the application resumes and update the interface.

9.2 Permission UX requirements
Ask only when the permission is relevant.

Explain the purpose in context.

Do not bundle unrelated permissions.

Do not repeatedly pressure users who decline.

Provide alternative workflows where possible.

Recheck permissions after returning from system settings.

Never pretend that a denied permission was granted.

9.3 Example
Enable location for nearby experiences

Location helps Pik show relevant nearby activities and places.

Location access is optional. You can continue using other Pik features without it.

Not now
Continue
Location access must not be confused with permission to publish or continuously share a user's location with other people.

10. Disabled and restricted states
Disabled and restricted states must be visually distinguishable.

10.1 Disabled
A disabled feature is not currently available for use.

Possible reasons:

User has switched it off.

A required setting is unavailable.

A prerequisite has not been completed.

The feature is not supported on the current device.

The feature is temporarily unavailable.

Example:

Voice calling

Unavailable

Disabled
Enable microphone access to use voice calling.

10.2 Restricted
A restricted feature has been limited because of an applicable account, safety, eligibility or policy condition.

Examples:

Messaging restricted.

Account temporarily suspended.

Feature unavailable due to age eligibility.

Certain content unavailable due to regional requirements.

Interaction blocked by another user's privacy settings.

The interface must:

Explain the restriction where appropriate.

Avoid disclosing another user's private information.

State whether the restriction is temporary or ongoing, when known.

Provide a review or appeal route where applicable.

Avoid implying that the user can bypass the restriction.

10.3 Disabled versus restricted
Attribute

Disabled

Restricted

Cause

Configuration or availability

Eligibility, policy or access limitation

User control

Often user-adjustable

May require review or external change

Appeal

Usually unnecessary

May be appropriate

Explanation

Feature availability

Reason for access limitation

Recovery

Enable or complete prerequisite

Resolve condition or await review

11. Pending and retrying states
These states are especially important because Pik relies on real-time communication and external services.

11.1 Pending
Pending means an operation has been initiated but has not reached a final confirmed state.

Examples:

Connection request awaiting acceptance.

Identity verification awaiting review.

Payment awaiting confirmation.

Gift delivery awaiting processing.

Account deletion awaiting completion.

Media awaiting processing.

The user must be able to distinguish pending from successful.

11.2 Retrying
Retrying means an operation is being attempted again following a recoverable failure.

The interface should communicate:

What is being retried.

Whether the retry is automatic or user-initiated.

Whether the original action is still pending.

Whether user intervention is required.

Whether the operation can safely be repeated.

11.3 Retry policy
Pik should use different retry policies according to operation type.

Operation

Retry behaviour

Load feed

Automatic retry may be appropriate

Refresh profile

Automatic retry may be appropriate

Load messages

Retry with duplicate-safe retrieval

Send message

Retry only with duplicate protection

Upload photo

Resume supported uploads

Generate AI response

Retry within a controlled budget

Submit report

Use submission identity to avoid duplicates

Payment

Verify transaction status before another attempt

Purchase gift

Check transaction status before retry

Delete account

Check request status before resubmission

Google's SRE guidance explains why uncontrolled retries can amplify service overload and why retry budgets and carefully scoped retry policies matter. 

sre.google

11.4 Retry feedback example
Reconnecting message

Retrying
Your message is waiting to be sent.

Pik is attempting to reconnect. You can continue browsing while the message remains pending.

Illustrative interface

12. Deleted and expired states
12.1 Deleted state
Deletion can occur through several mechanisms:

User-initiated deletion.

Account deletion.

Content removal by moderation.

Automatic retention expiry.

Removal by another authorised party.

Resource deletion by its owner.

These scenarios should not all produce identical messages.

Scenario

Required explanation

User deleted own content

Content was deleted

Another user deleted their content

Content is no longer available

Conversation deleted locally

Explain whether deletion affects other participants

Account deleted

Account is no longer available, subject to actual completion

Moderation removed content

Explain applicable moderation action

Resource removed for safety

Show appropriate availability message without compromising safety

12.2 Deletion confirmation
Before consequential deletion, Pik should explain:

What will be deleted.

What will remain.

Whether deletion affects other users.

Whether restoration is possible.

Whether the action is reversible.

Whether retention exceptions apply.

Example:

Delete this conversation?

This will remove the conversation from your account.

It may not delete copies or records held by the other participant or records retained under applicable requirements.

Cancel
Delete conversation
12.3 Expired state
Expired resources may include:

Stories.

Temporary media.

Verification links.

Connection invitations.

Event registrations.

Time-limited offers.

Password-reset links.

Session tokens.

The UX should distinguish natural expiration from deletion or moderation removal.

Example:

This story has expired

Temporary content is no longer available.
The application must not imply that expired content can always be restored.

13. Confirmation and destructive-action framework
Pik needs a consistent confirmation policy.

Not every tap should trigger a confirmation dialog. Excessive confirmations create friction and encourage users to approve actions without reading.

13.1 Risk-based confirmation
Risk category

Example

Confirmation approach

Low

Like a post

No confirmation

Low

Save an item

Immediate action with undo where supported

Moderate

Unfollow someone

Contextual confirmation or undo

Moderate

Unmatch

Clear confirmation

High

Send financial gift

Explicit transaction confirmation

High

Share live location

Clear consent and visibility explanation

High

Delete account

Detailed confirmation and authentication where appropriate

High

Change security credentials

Reauthentication where appropriate

Critical

Sensitive financial or account operation

Strong confirmation and server-side validation

13.2 Confirmation design rules
A confirmation screen must communicate:

The exact action.

The target resource.

Its consequences.

Whether it is reversible.

Any relevant financial or privacy implications.

The final confirmation action.

Avoid vague buttons such as "Yes" and "OK" for destructive operations.

Prefer:

Delete account.

Send ₹500 gift.

Block this account.

Remove shared location.

Cancel subscription.

13.3 Confirmation versus undo
Use confirmation when preventing an unintended action is more important than speed.

Use undo when an action is safe to perform immediately and can be reliably reversed.

Do not use undo as a substitute for consent when a sensitive external action has already occurred.

14. Microinteraction design system
Favorite Button Animation by Marius for TeleSoftas on Dribbble
BOT - Facebook Messenger - Help par ThomasTimmermans  - page 1 - OpenClassrooms
Microinteractions V :: Behance
Microinteractions are small interface responses to user actions or system events.

In Pik, they should communicate meaning, reinforce user control and improve perceived responsiveness.

They must not become distracting decorations or mechanisms for compulsive engagement.

14.1 Microinteraction categories
Category

Purpose

Examples

Recognition

Acknowledge user input

Button press feedback

State transition

Communicate change

Toggle switching

Progress

Show ongoing work

Upload progress

Feedback

Confirm a result

Save confirmation

Guidance

Explain an available action

Contextual tooltip

Navigation

Support movement

Screen transition

Error prevention

Prevent accidental operations

Confirmation interaction

Recovery

Support correction

Undo action

14.2 Interaction specifications
Interaction

Proposed behaviour

UX purpose

Like

Brief visual response

Confirm selection

Save

Icon changes state

Show saved status

Follow

Button transitions to Following

Confirm relationship state

Message send

Bubble enters sending state

Show progress

Message received

Subtle arrival transition

Identify new content

Typing indicator

Animated three-dot indicator

Communicate activity

Voice recording

Recording indicator and elapsed time

Show active recording

Upload

Progress indicator

Communicate transfer

AI generation

Streaming text with clear generation state

Distinguish incomplete output

Toggle

Immediate visual state transition

Confirm preference change

Verification

Progress and outcome indicators

Communicate verification lifecycle

Payment

Processing and final receipt

Communicate financial status

Report submission

Confirmation and reference

Confirm submission

Block

Clear state change

Confirm restriction

Location sharing

Persistent sharing indicator

Communicate ongoing permission

14.3 Timing and motion principles
The following are proposed starting values for prototype testing, not universal platform requirements.

Interaction

Initial design target

Button press feedback

80–120 ms

Small icon transition

120–180 ms

Toggle transition

150–220 ms

Snackbar entrance

150–250 ms

Standard screen transition

200–300 ms

Bottom sheet transition

200–300 ms

Complex visual transition

250–350 ms

The design team must validate these values on actual Android devices.

Principles:

Use motion to explain cause and effect.

Avoid unnecessary bouncing and exaggerated scaling.

Do not delay important actions for decorative animations.

Avoid flashing or rapidly alternating visual elements.

Respect the system's reduced-motion setting.

Keep important status changes visible without animation.

14.4 Haptic feedback
Haptics should provide meaningful confirmation for appropriate interactions.

Interaction

Proposed haptic

Ordinary button tap

Standard system touch feedback

Successful toggle

Light confirmation

Important selection

Light or appropriate selection feedback

Error

Appropriate error feedback

Recording start

Distinct confirmation

Financial confirmation

Optional restrained feedback

Destructive action

No celebratory feedback

Haptics must be optional where appropriate and must never be the only way of communicating an important state.

14.5 Gestures
Pik should support familiar gestures while preserving discoverability.

Gesture

Proposed application

Tap

Select or activate

Long press

Reveal contextual actions

Swipe horizontally

Navigate supported media or cards

Swipe down

Refresh where appropriate

Swipe up

Expand or reveal additional content

Pinch

Zoom media

Drag

Reorder supported items

Edge swipe

System navigation where supported

Important safeguards:

Critical actions must have an alternative button or accessible control.

Swipe gestures must not accidentally trigger destructive actions.

Gesture conflicts must be resolved consistently.

The application must not depend on precise motor control for essential tasks.

15. Cross-pillar interaction specifications
This is one of the most important sections of Prompt 38.

A common state framework must apply across all ten pillars, but each pillar needs its own operation-specific rules.

Pik's ten pillars
01

Discover

Discovery and exploration

02

Connect

Relationships and connections

03

Chat

Messaging and calls

04

Social

Posts, stories and media

05

Explore

Activities and experiences

06

Grow

Personal development

07

Pik AI

AI assistance

08

Pik Pulse

Recommendations

09

Pik Trust

Safety and security

10

Shared Platform

Common services

15.1 Discover
Operation

States

Load profiles

Loading, success, empty, error

Refresh discovery

Refreshing, success, offline

Open profile

Loading, available, restricted, unavailable

Change filters

Applying, applied, error

Load more

Loading more, end reached, failed

Hide profile

Processing, hidden, failed

15.2 Connect
Operation

States

Send connection request

Sending, sent, failed

Receive request

Pending, accepted, rejected, expired

Accept request

Processing, connected, failed

Decline request

Processing, declined

Unmatch

Confirming, processing, completed

Block user

Confirming, processing, blocked

Undo eligible action

Restoring, restored, failed

15.3 Chat
Operation

States

Load conversation

Loading, loaded, empty, unavailable

Send message

Draft, sending, sent, failed

Receive message

Incoming, received

Delivery

Sent, delivered, read where supported

Upload media

Preparing, uploading, processing, completed, failed

Voice recording

Ready, recording, paused, processing, sent

Voice/video call

Initiating, ringing, connected, reconnecting, ended, failed

Delete message

Confirming, deleting, deleted

Message edit

Editing, saving, updated, failed

Search messages

Searching, results, no results, failed

15.4 Social
Operation

States

Create post

Draft, uploading, publishing, published, failed

Like post

Selected, pending, confirmed, reverted

Comment

Draft, submitting, posted, failed

Upload story

Uploading, processing, published, failed

View story

Available, viewed, expired

Report content

Submitting, received, failed

Delete post

Confirming, deleting, deleted

15.5 Explore
Operation

States

Find activities

Loading, available, empty, error

Join activity

Pending, registered, full, unavailable

Cancel registration

Confirming, processing, cancelled

Event reminder

Scheduled, delivered, failed

Location-based discovery

Permission required, loading, available, unavailable

15.6 Grow
Operation

States

Complete questionnaire

Draft, in progress, completed

Save progress

Saving, saved, failed

Track development

Loading, updated, unavailable

Generate AI guidance

Generating, completed, failed

Review progress

Available, empty, stale

15.7 Pik AI
Operation

States

Submit prompt

Draft, submitting, accepted

Generate response

Generating, streaming, completed

Generation interrupted

Paused, retrying, failed

Edit prompt

Editing, resubmitting

Save insight

Saving, saved, failed

Correct AI assumption

Updating, corrected, failed

AI unavailable

Disabled, offline, service unavailable

15.8 Pik Pulse
Operation

States

Generate recommendations

Loading, available, empty

Explain recommendation

Loading explanation, available, unavailable

Submit feedback

Submitting, accepted, failed

Update preferences

Saving, saved, failed

Reset personalisation

Confirming, processing, completed

Refresh ranking

Refreshing, updated, unavailable

15.9 Pik Trust
Operation

States

Verify identity

Not started, submitted, processing, verified, failed

Submit report

Draft, submitting, received, failed

Review report

Pending, reviewing, resolved

Submit appeal

Draft, submitted, under review, resolved

Update privacy

Saving, saved, failed

Delete account

Requested, processing, completed, failed

Security review

Alerted, investigating, resolved

15.10 Shared Platform
Operation

States

Authenticate

Loading, authenticated, failed

Sync data

Pending, syncing, synced, conflict

Notifications

Scheduled, delivered, failed

Payment

Pending, processing, success, failed, reversed

Gift

Initiated, processing, delivered, failed

Media storage

Uploading, processing, stored, failed

Account settings

Loading, updating, saved, failed

Architecture requirement: Each pillar must use the shared state vocabulary while retaining its own business-specific state transitions.

16. Critical recovery scenarios
Pik must be designed around failures that could cause financial loss, privacy violations, duplicate operations or relationship confusion.

These scenarios require stronger safeguards than ordinary interface errors.

16.1 Duplicate message submission
Scenario: A user taps Send multiple times because the network is slow.

Expected behaviour:

Assign a unique operation identifier to the message submission.

Prevent accidental duplicate submission.

Track the operation's status.

Retry using duplicate-safe request handling.

Display one logical message in the conversation.

Show a truthful delivery status.

16.2 Payment timeout with uncertain outcome
Scenario: A user sends a gift, but the payment provider does not return a response.

Expected behaviour:

Display Payment status being checked.

Do not immediately classify the transaction as failed.

Check the authoritative transaction record.

Reconcile the result.

Display success, failure or unresolved status.

Allow the user to inspect the transaction record.

The user must not be encouraged to pay again until the previous transaction's status is established.

16.3 Conflicting account actions
Scenario: Two devices modify the same profile simultaneously.

Expected behaviour:

Detect stale information.

Identify conflicting fields.

Preserve recoverable user input.

Refresh the authoritative version.

Ask the user to resolve material conflicts.

Avoid silently overwriting newer information.

16.4 User blocks another user during an active conversation
Expected behaviour:

Stop further eligible interaction.

Update the conversation interface.

Prevent new messages according to the blocking rules.

Update relevant discovery surfaces.

Apply the restriction consistently across connected pillars.

Avoid revealing private blocking information.

16.5 Interrupted media upload
Expected behaviour:

Preserve the media draft.

Display upload progress accurately.

Resume where technically supported.

Validate file integrity.

Avoid creating duplicate posts.

Provide an explicit discard option.

16.6 AI generation interrupted
Expected behaviour:

Distinguish partial generated text from a complete response.

Preserve the original user prompt.

Indicate whether the output is incomplete.

Offer a safe retry.

Avoid silently presenting partial output as a final answer.

16.7 Account deletion during pending operations
Expected behaviour:

Prevent inappropriate new account activity.

Explain which operations are still pending.

Apply the approved account-deletion policy.

Preserve legally required records where applicable.

Prevent deletion-state inconsistencies across pillars.

Confirm the actual completion state.

16.8 Device process termination
Scenario: Android terminates Pik while the user is uploading a photo or filling in a long questionnaire.

Expected behaviour:

Restore eligible UI state.

Preserve recoverable drafts.

Recover operation status from authoritative records.

Reconcile with the server.

Avoid repeating irreversible actions.

Android recommends combining ViewModels, saved-state APIs and persistent storage according to the durability requirements of each piece of state. 

Android Developers
+1

17. Navigation and transition specifications
17.1 Transition categories
Transition

Use case

Design requirement

Forward navigation

Open a profile

Preserve logical navigation history

Back navigation

Return to previous screen

Restore appropriate previous state

Modal transition

Open confirmation

Maintain contextual focus

Bottom-sheet transition

Display additional actions

Preserve underlying context

Tab transition

Change main pillar

Maintain supported independent state

Content expansion

Expand a post

Communicate additional content

Shared-element transition

Open media or profile

Maintain visual continuity where useful

Error transition

Failed screen operation

Preserve recoverable user input

17.2 Navigation consistency
Pik should establish the following rules:

Back navigation must not unexpectedly submit or discard content.

Switching pillars must not silently reset important drafts.

Opening a modal must not lose the underlying screen's state.

Dismissing a bottom sheet must return the user to the correct context.

Deep links must respect authentication and authorisation.

Expired links must lead to an understandable recovery screen.

Notifications must open the relevant resource only if the user remains authorised to access it.

17.3 State preservation
The following information should be considered for preservation:

Information

Proposed preservation

Text drafts

Persistent local storage where appropriate

Search queries

Saved UI state

Selected filters

Saved UI state

Scroll position

Screen state

Open conversation

Navigation state

Upload progress

Recoverable operation record

Payment status

Authoritative transaction record

Privacy changes

Server-confirmed preference record

AI conversation

Applicable conversation history and settings

Questionnaire progress

Persistent draft, subject to consent and retention rules

The architecture team should assign a specific persistence strategy to each category during Prompt 42 and Prompt 44.

18. Interaction state architecture
This section defines the logical state-management contract for future engineering.

18.1 Recommended architecture
Pik should adopt unidirectional data flow for Android UI state management.

User interaction

Tap, swipe, input, system event

UI event / intent

Explicit requested operation

ViewModel / state holder

Business and UI logic coordination

Domain and data layers

Validation, persistence, APIs, repositories

Updated UI state

Success, error, pending, empty, etc.

This is consistent with Android's state-production and state-holder recommendations. 

Android Developers
+1

18.2 State ownership
State type

Responsible layer

Button pressed

UI component

Selected tab

Navigation/UI layer

Screen loading

Screen state holder

Form validation

UI and domain validation

Authentication status

Authentication/domain layer

Message delivery

Messaging backend and local synchronisation

Payment status

Payment domain and authoritative provider record

Verification status

Verification service

Moderation status

Trust/moderation service

AI generation status

AI orchestration service

Recommendation availability

Pulse service

Account deletion

Account lifecycle service

18.3 Operation identity and idempotency
Every important operation should have a unique identity.

Examples:

Message submission ID.

Payment transaction ID.

Gift operation ID.

Report submission ID.

Account-deletion request ID.

Upload operation ID.

This enables Pik to distinguish a repeated request from a new request.

A retry must not automatically create a second transaction.

18.4 State-machine design
Each domain operation should have explicitly defined permitted transitions.

Example: connection request.

Connection request state machine
Draft
Sending
Confirmed

Pending response
Failure

Failed / Retryable
Accepted / Declined / Expired
Illustrative logical flow. Final permitted transitions must be validated against Connect's approved business rules.

A state machine should define:

Initial state.

Permitted events.

Valid transitions.

Terminal states.

Retryable states.

Timeout behaviour.

Recovery conditions.

Authoritative state source.

Invalid transitions must be rejected by the domain layer, not merely hidden by the UI.

19. Accessibility requirements for interaction states
Accessibility must be incorporated into the state framework itself.

19.1 Screen-reader communication
Important changes must be communicated without relying exclusively on animation or colour.

Examples:

"Message sending."

"Message sent."

"Upload failed. Retry available."

"Payment status is being checked."

"Connection request accepted."

"Location permission denied."

19.2 Focus management
When a dialog, bottom sheet or error screen opens:

Place focus appropriately.

Maintain predictable focus order.

Prevent focus from becoming trapped unintentionally.

Return focus to the originating control when dismissed.

Avoid obscuring the focused element.

Support Android accessibility navigation.

19.3 Motion accessibility
Pik should:

Respect Android reduced-motion preferences.

Provide alternatives to motion-dependent interactions.

Avoid excessive parallax and continuous movement.

Avoid requiring users to shake or tilt their devices.

Ensure no important information is communicated only through movement.

19.4 Touch accessibility
Essential controls should have sufficiently large interaction areas and appropriate spacing.

The design baseline should account for WCAG 2.2 target-size requirements, Android touch guidance and real-device usability testing.

19.5 Haptic accessibility
Haptic feedback must supplement visual and auditory feedback rather than replace it.

Users should be able to use Pik's essential features with haptics disabled.

20. Interaction governance and consistency rules
The following rules should apply across the entire product.

Every asynchronous operation must have a defined status.

Every failure must have an appropriate recovery strategy.

Every important operation must distinguish local UI feedback from confirmed backend completion.

Every irreversible operation must have an appropriate consent and confirmation process.

Every retryable operation must have a duplicate-prevention strategy.

Every empty state must communicate a meaningful next step.

Every restricted state must communicate the limitation appropriately.

Every permission request must have a clear purpose.

Every important interaction must be accessible without relying on colour, sound or motion alone.

Every persistent operation must survive appropriate lifecycle interruptions.

Every financial operation must use authoritative transaction-state verification.

Every safety-related action must respect the user's privacy and protection requirements.

Every microinteraction must communicate a meaningful state or affordance.

Every pillar must use the common interaction-state vocabulary.

No pillar may invent contradictory meanings for shared states.

No operation may be displayed as completed without the appropriate completion evidence.

User-entered content must be preserved wherever safe and technically possible.

Retry behaviour must not amplify backend overload.

Important status changes must be available through accessible feedback.

State transitions must be documented and testable.

21. Quality assurance and testing framework
Prompt 38 should produce testable requirements, not merely visual design guidelines.

21.1 Testing categories
Testing type

What it validates

State-transition testing

Valid and invalid state changes

UI testing

Correct interface representation

Network testing

Offline, timeout and reconnect behaviour

Lifecycle testing

State preservation after process interruption

Concurrency testing

Simultaneous operations

Idempotency testing

Prevention of duplicate operations

Accessibility testing

Screen readers, focus and motion

Animation testing

Smoothness and reduced-motion support

Recovery testing

Restoration following failures

Security testing

Permissions and restricted-state enforcement

Financial testing

Transaction consistency

Cross-pillar testing

Consistent behaviour across all ten pillars

21.2 Critical test scenarios
Test ID

Scenario

Expected result

P38-T01

User double-taps Send

One logical message

P38-T02

Network disconnects during upload

Draft preserved

P38-T03

App process terminates during questionnaire

Eligible progress restored

P38-T04

Payment response times out

Transaction status checked

P38-T05

User retries report submission

No duplicate report

P38-T06

Permission revoked externally

Interface updates

P38-T07

Another device blocks a user

Relevant surfaces reconcile

P38-T08

AI generation is interrupted

Partial response clearly identified

P38-T09

User deletes an account

Accurate deletion lifecycle

P38-T10

Screen reader encounters error

Error communicated accessibly

P38-T11

User changes system motion preference

Motion behaviour adapts

P38-T12

Backend returns conflicting state

UI reconciles with authoritative state

P38-T13

User switches applications during upload

Recoverable upload state maintained

P38-T14

Server experiences overload

Retry limits prevent excessive requests

P38-T15

Resource expires while displayed

Interface updates to expired state

21.3 Proposed quality targets
These are initial engineering and usability targets to validate during later planning stages.

Metric

Proposed target

Critical operation status accuracy

100%

Duplicate financial transactions from retries

0

Duplicate logical messages from retries

0

Critical state-transition test coverage

100%

Critical destructive-action confirmation coverage

100%

Critical screen accessibility testing

100%

Recoverable draft preservation

100% of supported scenarios

Unhandled critical state transitions

0

These targets refer to defined test coverage and expected behaviour, not guarantees of production reliability.

22. Research gaps and unresolved decisions
The following require further investigation before engineering approval.

Research gap

Why it matters

Next action

Detailed timing standards

Different devices and interaction contexts behave differently

Conduct motion and usability testing

Offline messaging consistency

Multiple devices can produce conflicts

Define messaging synchronisation contracts

Payment recovery

Provider-specific transaction states differ

Research payment-provider integration requirements

Media upload resumption

Depends on storage and media providers

Evaluate resumable upload protocols

Haptic design

Device capabilities differ

Test Android hardware

State restoration

Different operations require different durability

Map state persistence requirements

Retry policy

Uncontrolled retries can overload services

Define per-operation retry budgets

Cross-pillar blocking

Must prevent inconsistent access

Formalise shared authorisation rules

Moderation recovery

Reversed decisions require downstream reconciliation

Define moderation event lifecycle

International accessibility

Device and language support varies

Conduct regional testing

Research status
EXPANDED_COVERAGE
The interaction-state taxonomy, microinteraction framework, recovery principles, cross-pillar requirements and preliminary test framework have been established.

However, device testing, detailed engineering contracts, specialist security review and usability validation remain outstanding.

23. Source register
These sources provide the initial research foundation.

Reference

Relevance

Android — UI State Production

UI events and state management

Android — State Holders and UI State

State ownership and architecture

Android — Saving UI States

Lifecycle recovery

Android — Offline-First Architecture

Offline operations and synchronisation

Google SRE — Handling Overload

Retry budgets and service resilience

W3C — WCAG 2.2

Accessibility and interaction states

W3C — Error Identification

Error feedback and correction

Material Design — Snackbar Guidelines

Confirmation, undo and feedback

Material Design 3

Components, motion and interaction patterns

Android — Haptic Feedback

Android haptic interaction guidance

24. Prompt 38 completion assessment
Prompt 38
Interaction states, microinteractions and error recovery

Research report produced
Deliverable

Status

Complete interaction-state taxonomy

Covered

Loading and success states

Covered

Empty and offline states

Covered

Error and recovery states

Covered

Permission-denied states

Covered

Pending and retrying states

Covered

Deleted and expired states

Covered

Microinteractions and animations

Covered

Haptics and gestures

Covered

Cross-pillar interaction mapping

Covered

State-management architecture

Covered

QA and acceptance criteria

Covered

Outstanding: Detailed prototypes, device testing, engineering specifications, external service contracts and formal approval.

Documentation boundary: Prompt 38 defines interaction behaviour and recovery requirements. It does not replace Prompt 39's visual design system, accessibility and localisation specifications or Prompt 40's usability validation framework.

25. Next prompt — Prompt 39
Next in sequence
39. Visual design system, accessibility and localisation
Stage 4 — UX Design

Establish Pik's:

Visual identity.

Colour system.

Typography.

Spacing.

Iconography.

Illustration.

Motion.

Component library.

Design tokens.

Research accessibility standards, assistive technology, contrast, text scaling, reduced motion and inclusive interaction.

Define localisation and multilingual UX, including Indian scripts, Telugu-English and Hindi-English code-switching, and international language support.

Execution instruction: Build on the completed Prompts 36–38. Do not repeat their research or prematurely begin application development.

Planning progress: Prompt 36 completed, Prompt 37 previously completed, Prompt 38 completed. Next: Prompt 39.

The eight-stage planning requirement remains in force. No application code should be written until the complete planning and development-readiness process receives an explicit GO decision.

next
