PROMPT 34 — CHAT AND SOCIAL UX JOURNEYS
Objective: Design every messaging and social interaction from opening a chat to composing, sending, receiving, editing, deleting, searching and organising messages. Include groups, calls, stories, posts, reels, comments, media creation and sharing. Define detailed interaction behaviour, gesture rules, composer states, media previews, notification experiences and accessibility requirements.

Product: Pik — Pik Prema Ishq Kadal
Scope: Chat and Social
Deliverable: End-to-end UX journey and interaction specification. No application code.
1. Design objectives
Chat and Social are two distinct but closely connected product domains.
- Chat supports private and group communication between people who are permitted to interact.
- Social supports publishing, discovering and interacting with content within user-selected audiences and community spaces.
The UX must make it clear whether an interaction is private, group-based or publicly visible.
1.1 Core objectives
1. Make starting and managing conversations straightforward.
2. Make message composition, delivery and status understandable.
3. Give users control over message editing, deletion and media sharing.
4. Support text, images, videos, voice messages and calls through consistent interaction patterns.
5. Make group conversations manageable without creating unnecessary complexity.
6. Provide a coherent experience for posts, stories, short-form video and comments.
7. Make content audiences and resharing permissions understandable.
8. Keep safety, reporting, blocking and privacy accessible.
9. Avoid using online status, read receipts or message frequency to infer feelings or relationship quality.
10. Support accessibility, localisation and different communication preferences.
1.2 Foundational separation
Experience	Primary purpose	Visibility
One-to-one chat	Private conversation	Participants, subject to applicable platform access and security design
Group chat	Conversation among group members	Group participants
Audio call	Live voice communication	Call participants
Video call	Live audiovisual communication	Call participants
Social post	Publish content	Selected audience
Story	Temporary content sharing	Selected audience
Reel/short video	Short-form content	Selected audience
Comment	Respond to a post or video	According to content and comment permissions
Reaction	Express a lightweight response	According to content permissions
Share	Redistribute or reference content	Subject to original content permissions
A private chat message must not silently become a Social post. A public post must not automatically become permission to send a private message.
2. Chat information architecture
2.1 Proposed Chat navigation
Chat

Conversation management
All

All accessible conversations
Unread

Conversations with unread messages
Groups

Group conversations
Requests

Message requests, if enabled
Conversation screen

Messages · Media · Calls · Details · Safety
2.2 Conversation list
The conversation list should help users identify and organise conversations without turning communication into a popularity competition.

Each conversation row may contain:
- Participant or group name.
- Profile image or group avatar.
- Last permitted message preview.
- Last activity timestamp.
- Unread indicator.
- Muted indicator.
- Pinned indicator.
- Delivery or failure information where relevant.
- Group participant count, where useful.
Do not display a public score based on message frequency, response speed or conversation volume.
2.3 Conversation list actions
- Open conversation.
- Pin or unpin.
- Mute or unmute.
- Archive or restore.
- Mark as unread, where supported.
- Search conversations.
- View conversation details.
- Report or block where applicable.
Swipe gestures may provide shortcuts, but every important action must also be available through an accessible contextual menu.
2.4 Conversation-list states
State	UX behaviour
First-time	Explain how conversations appear
Empty	Show a neutral empty state and relevant navigation
Loading	Display stable placeholders
Unread	Clearly indicate unread conversations
Offline	Show last available data and connection state
Archived	Display separately from active conversations
Restricted	Apply the relevant access policy
Service error	Preserve state and offer retry
3. Complete Chat screen inventory
Screen ID	Screen	Purpose
CHA-UX-001	Chat landing	Conversation entry
CHA-UX-002	Conversation list	Browse conversations
CHA-UX-003	Conversation search	Find conversations
CHA-UX-004	Message request list	Review incoming requests
CHA-UX-005	One-to-one conversation	Private messaging
CHA-UX-006	Group conversation	Group messaging
CHA-UX-007	Message composer	Compose content
CHA-UX-008	Attachment picker	Select media and files
CHA-UX-009	Media preview	Review attachments
CHA-UX-010	Image viewer	View shared images
CHA-UX-011	Video viewer	View shared videos
CHA-UX-012	Voice recorder	Record voice messages
CHA-UX-013	Voice preview	Review before sending
CHA-UX-014	Audio call screen	Voice communication
CHA-UX-015	Video call screen	Video communication
CHA-UX-016	Incoming call screen	Accept or decline a call
CHA-UX-017	Call history	Review permitted call records
CHA-UX-018	Message actions	Reply, edit, delete, react and forward
CHA-UX-019	Message search	Find messages
CHA-UX-020	Shared media	Browse shared media
CHA-UX-021	Conversation details	Manage conversation
CHA-UX-022	Group details	Manage group information
CHA-UX-023	Participant management	Manage group membership
CHA-UX-024	Chat notification settings	Manage notifications
CHA-UX-025	Translation/transcription	Access language support
CHA-UX-026	Chat AI assistance	Request optional AI help
CHA-UX-027	Chat games	Start or manage supported games
CHA-UX-028	Shared canvas	Collaborate on shared content
CHA-UX-029	Conversation memory	Manage selected shared memories
CHA-UX-030	Block/report	Access safety workflows
CHA-UX-031	Offline and retry states	Recover communication
CHA-UX-032	Empty and error states	Explain unavailable experiences
This is a proposed screen inventory, not a final screen count. Related functions may be combined during wireframing if usability testing supports it.
4. Opening a conversation
4.1 Entry points
Users may open a conversation from:
- Chat conversation list.
- An accepted connection's profile.
- A group.
- A permitted Social interaction.
- A notification.
- A shared invitation.
- A deep link, subject to access checks.
Opening a conversation must always recheck current access permissions. A previously valid link must not bypass a later block, restriction or account change.
4.2 Conversation header
The header should include:
- Participant or group name.
- Profile or group image.
- Contextual information, where permitted.
- Audio-call action.
- Video-call action.
- Conversation details menu.
Presence information, if supported, must be optional and accurately labelled.
4.3 Header interaction
Tapping the participant name should open conversation details or the permitted profile.

The header must not imply that someone is available merely because they are shown as online.
4.4 First-time conversation
The first conversation should explain:
- Who can access the conversation.
- Whether the conversation is one-to-one or group-based.
- Relevant message-request restrictions.
- Available communication options.
- How to report or block.
- Relevant privacy and media-sharing controls.
Do not force users through a lengthy tutorial before allowing them to communicate.
5. Message composer UX
The composer is the primary interaction surface inside a conversation. It must support different message types without overwhelming the user with controls.
5.1 Composer layout
Proposed components:
1. Text input.
2. Attachment shortcut.
3. Emoji and reaction shortcut.
4. Voice-message control.
5. Send button.
6. Optional AI-assistance entry point.
7. Contextual reply indicator, when replying to a message.
The exact placement should be validated on small Android screens, larger displays, landscape mode and with the keyboard open.
5.2 Composer states
State	Behaviour
Empty	Show input hint and available actions
Typing	Display entered text
Multiline	Expand input without hiding essential controls
Replying	Show the message being replied to
Editing	Show the existing message and editing state
Attachment selected	Display attachment preview
Uploading	Show upload progress
Sending	Prevent duplicate submission
Sent	Clear the appropriate composer content
Failed	Preserve the draft and provide retry
Offline	Preserve draft and explain sending limitations
Restricted	Disable prohibited actions and explain why
5.3 Text input behaviour
- Support multiline text.
- Preserve line breaks.
- Support copy, paste and text selection.
- Support emoji and supported scripts.
- Avoid unexpectedly clearing a draft when navigating away.
- Clearly distinguish sending a message from inserting a newline.
- Respect system keyboard behaviour.
- Avoid sending automatically when a user presses Enter unless the behaviour is clearly configurable and accessible.
5.4 Draft handling
Drafts should be associated with the relevant conversation.

A user should be able to:
- Leave a conversation.
- Return later.
- Continue editing the draft.
- Discard the draft.
- Understand whether a draft is stored locally or synchronised, according to the actual implementation.
Private drafts must not appear to other participants.
5.5 Replying to a message
Proposed interaction:
1. User selects a message.
2. User chooses Reply.
3. The composer displays a compact reference to the original message.
4. User writes a response.
5. User sends.
6. The resulting message links to the referenced message where it remains accessible.
If the referenced message is deleted or no longer available, the reply must remain understandable without exposing deleted content.
5.6 AI reply assistance
AI assistance should be optional and explicitly initiated.

The interaction should be:
1. User opens AI assistance.
2. Pik explains the context available to the feature.
3. User chooses the permitted context.
4. Pik generates a draft.
5. User reviews and edits it.
6. User manually sends it.
The AI must not:
- Send messages autonomously.
- Impersonate the user.
- Pretend the draft was written by the recipient.
- Access unrelated private conversations.
- Infer affection, attraction, loyalty or consent.
- Claim that a generated message represents the user's true feelings.
Suggested label: AI-generated draft — review before sending.
5.7 Sending interaction
1. User presses Send.
2. The send control enters a pending state.
3. The system submits the message.
4. The message appears in the conversation with an appropriate status.
5. The composer clears only after the message has been safely accepted by the sending workflow.
If submission is uncertain, the UI must reconcile the message state rather than immediately create a duplicate.
6. Message delivery, status and interactions
6.1 Message status terminology
Status	Meaning
Draft	Not submitted
Sending	Submission is in progress
Sent	Accepted by the messaging service
Delivered	Delivered to the intended recipient's device or account according to the defined protocol
Read	Read status received, if enabled
Failed	Submission or delivery failed according to the defined status
Pending	Awaiting network or service reconciliation
The product must define exactly what "Delivered" means. A server acknowledgement must not be represented as proof that a human recipient has seen a message.
6.2 Read receipts
If read receipts are supported:
- Explain what they represent.
- Provide appropriate privacy controls.
- Avoid treating disabled receipts as evidence of avoidance.
- Do not use read receipts to infer emotion, interest or relationship quality.
- Avoid exposing more detailed reading behaviour than is necessary.
6.3 Typing indicators
Typing indicators should be:
- Temporary.
- Clearly labelled.
- Optional or configurable where appropriate.
- Not retained as a permanent activity history.
They indicate a current interaction state, not intention or emotional investment.
6.4 Message reactions
Users may react to messages using approved reactions.

The reaction interface should:
- Be easy to open.
- Show available reactions.
- Identify the selected reaction.
- Allow removal or replacement.
- Respect accessibility labels.
A reaction is a communication action, not a psychological assessment.
6.5 Message actions
Depending on permissions and message type:
- Reply.
- Copy.
- Edit.
- Delete for self.
- Delete for everyone, where supported.
- Forward, where permitted.
- React.
- Report.
- View relevant message information.
Not every action should appear on every message.
6.6 Editing messages
The editing journey:
1. User selects their own eligible message.
2. Chooses Edit.
3. Original text appears in the composer.
4. User modifies it.
5. User saves or cancels.
6. The message updates.
7. The interface indicates that the message was edited, subject to the approved policy.
The edit policy must specify whether previous versions are visible, retained for safety or inaccessible to ordinary users.
6.7 Deleting messages
Deletion must distinguish:
- Delete for me.
- Delete for everyone, where permitted.
- Delete an unsent draft.
- Remove a locally cached copy.
- Request deletion under the applicable retention policy.
Before deletion, the interface should explain the actual consequences.

Do not promise that deletion erases every recipient copy, screenshot, backup or legally retained record unless that outcome is technically and legally assured.
6.8 Forwarding and sharing
Forwarding must respect original content permissions.

The interface should:
- Identify the content being forwarded.
- Display its original context where appropriate.
- Respect restrictions on private media.
- Avoid implying that the original author endorsed the new audience.
- Provide a reporting route for abusive redistribution.
Private or restricted content must not be made publicly shareable by a simple forwarding action.
7. Media attachment and preview journey
7.1 Attachment types
Potential supported categories:
- Images.
- Videos.
- Audio files.
- Documents.
- Location references, if enabled.
- Shared content links.
- Supported interactive content.
Each attachment type needs its own eligibility, preview and upload rules.
7.2 Attachment flow
Media sharing journey
1. Choose attachment — Select the desired media type.
2. Select media — Use the relevant Android picker or supported input method.
3. Preview — Review the selected content and recipient.
4. Optional editing — Crop, rotate, trim or annotate where supported.
5. Confirm — Review the attachment before sending.
6. Upload — Show progress and recover from interruption.
7. Delivery — Display the resulting message status.
7.3 Media preview
A preview should show:
- Selected image or video.
- Recipient or group.
- Caption, if supported.
- File size or relevant limit.
- Editing controls.
- Remove attachment.
- Send action.
The user should be able to cancel without accidentally sending the media.
7.4 Media permission design
Use scoped system pickers where they satisfy the task rather than requesting broad access to a user's entire media library. Android recommends minimising permissions and using alternatives such as the photo picker where appropriate. developer.android.com


The UX should explain:
- Why the application needs access.
- What content the user selected.
- Whether the content is uploaded.
- Who will be able to view it.
- How to cancel or remove it before sending.
7.5 Upload states
State	User-visible behaviour
Selected	Preview available
Preparing	Media is being processed
Uploading	Progress indicator
Upload paused	Explain why and offer resume
Upload failed	Preserve selection and offer retry
Upload complete	Display message status
Unsupported format	Explain supported alternatives
File too large	Explain applicable size limit
Permission denied	Offer the system-supported alternative
7.6 Media viewer
The viewer should support:
- Full-screen viewing.
- Close and return.
- Zoom where appropriate.
- Video playback controls.
- Captions and text alternatives where relevant.
- Report.
- Save or download only where permitted.
- Clear indication when media is unavailable.
Avoid making media controls disappear permanently or relying solely on tap gestures that are inaccessible to some users.
7.7 Media privacy
The interface must clearly distinguish:
- Sending an image in a private chat.
- Posting the image to a Social audience.
- Adding the image to a Story.
- Saving the image to a shared Portal.
- Sharing an external link.
These are separate actions with different audiences and permissions.
8. Voice-message journey
8.1 Recording interaction
The voice-message control should provide:
- Start recording.
- Recording duration.
- Pause, where supported.
- Cancel.
- Preview.
- Send.
A press-and-hold gesture may be offered as a shortcut, but it must not be the only recording method.
8.2 Recording states
State	Behaviour
Idle	Recording control available
Permission needed	Explain microphone access
Recording	Show duration and recording indicator
Paused	Preserve the current recording
Preview	Allow playback
Cancelled	Discard after appropriate confirmation
Uploading	Show progress
Failed	Preserve recording where feasible
Sent	Display the voice message
8.3 Recording confirmation
Avoid accidental recordings.

A user must be able to cancel before sending, and the UI must distinguish recording from transmission.
8.4 Playback controls
- Play and pause.
- Progress indicator.
- Seek, where supported.
- Playback speed, if approved.
- Transcription, where available.
- Playback position retention, where appropriate.
8.5 Transcription
If transcription is provided:
- Label it as automatically generated.
- Allow users to report or correct errors where supported.
- Preserve the original audio.
- Do not treat transcription as a perfect record.
- Avoid using private audio for unrelated model training without separate explicit consent.
9. Audio and video call journeys
9.1 Starting a call
1. User opens an eligible conversation.
2. Selects Audio call or Video call.
3. Pik checks call eligibility.
4. Necessary permissions are requested contextually.
5. The call is initiated.
6. The recipient receives an incoming-call interface.
7. The recipient accepts or declines.
8. The call interface shows its current state.
9.2 Incoming call screen
The screen should show:
- Caller identity as permitted.
- Audio or video call type.
- Accept.
- Decline.
- Relevant safety access.
- Clear feedback if the caller is unavailable.
Avoid deceptive or overly urgent call notifications.
9.3 Audio-call interface
Potential controls:
- Mute/unmute.
- Speaker or audio-route selection.
- End call.
- Call duration.
- Connection quality indicator, if reliable.
- Relevant safety action.
9.4 Video-call interface
Potential controls:
- Camera on/off.
- Microphone mute/unmute.
- Camera switch.
- Audio route.
- End call.
- Minimise or picture-in-picture where supported.
- Connection state.
- Relevant safety action.
9.5 Call lifecycle states
State	Behaviour
Initiating	Call request submitted
Ringing	Recipient is being notified
Connecting	Establishing media session
Active	Call connected
Reconnecting	Recovering network connection
Poor connection	Explain degradation where measurable
Declined	Call ended by recipient
Unanswered	No accepted call
Failed	Connection could not be established
Ended	Call completed or terminated
9.6 Call privacy
The product must make clear:
- When microphone or camera is active.
- Whether the call is being recorded.
- Whether transcription is enabled.
- Whether any participant is using a supported recording function.
- What call information is retained.
No call recording should be introduced without a separately approved consent, disclosure, security and retention design.
9.7 Call safety
Provide accessible controls to:
- End a call.
- Block the participant.
- Report abuse.
- Access safety information.
The application should not imply that it can dispatch emergency services or guarantee personal safety.
10. Group conversation UX
10.1 Creating a group
Proposed sequence:
1. User selects New Group.
2. Enters a group name, if required.
3. Selects eligible participants.
4. Reviews the participant list.
5. Configures initial group settings.
6. Confirms creation.
7. Group conversation opens.
10.2 Group creation controls
Potential settings:
- Group name.
- Group image.
- Description.
- Participant list.
- Invite permissions.
- Message permissions.
- Admin roles.
- Join approval.
- Group visibility.
- Notification defaults.
The product must distinguish a private group from a publicly discoverable community.
10.3 Group conversation screen
Display:
- Group name and image.
- Participant information.
- Message stream.
- Composer.
- Attachment controls.
- Call controls where supported.
- Group details.
- Safety and reporting.
10.4 Participant management
Group administrators may have defined powers, such as:
- Invite participants.
- Remove participants under policy.
- Update group details.
- Manage approved roles.
- Configure participation permissions.
Admin powers must be transparent and subject to platform safety policy.
10.5 Joining a group
The interface should explain:
- Who created or administers the group.
- What its purpose is.
- Who can see membership.
- Whether joining exposes profile details.
- Whether messages are visible to new members.
- Whether approval is required.
10.6 Leaving a group
1. User opens group details.
2. Selects Leave group.
3. Pik explains the effect on membership and future access.
4. User confirms.
5. Membership ends.
6. The group list updates.
Leaving must not require the user to justify their decision.
10.7 Group safety
- Report group content or participants.
- Block individual users where appropriate.
- Leave a group without social-pressure messaging.
- Control group notifications.
- Restrict invitations according to approved policy.
- Prevent removed or blocked participants from bypassing restrictions.
11. Social information architecture
Social is the publishing and content-interaction environment. It should not become an extension of private Chat.
11.1 Proposed Social navigation
Social

Content and community interaction
Feed

Posts from permitted sources
Stories

Temporary content
Reels

Short-form video
Communities

Interest-based participation
Content detail

Post · Comments · Reactions · Sharing · Reporting
11.2 Feed screen
The feed may include:
- Posts from followed accounts.
- Content from joined communities.
- Eligible recommendations.
- Stories entry point.
- Short-form video entry point.
- Search and topic discovery.
- Content controls.
The feed must make its audience and recommendation context understandable.
11.3 Feed modes
Potential modes:
- Following.
- Communities.
- Recommended.
- Chronological, where supported.
If a personalised feed is used, the interface should provide access to personalisation controls.

Users should be able to:
- Hide a post.
- Select Not interested.
- Mute an account or topic.
- Report content.
- Manage feed preferences.
- Reset relevant recommendation settings.
11.4 Feed ranking principles
Pik Pulse owns recommendation and ranking services. Social owns content presentation and interaction.

The feed should not optimise exclusively for:
- Watch time.
- Likes.
- Comments.
- Shares.
- Session duration.
- Repeat opening.
Ranking must consider the product's approved user-value, diversity, safety and control requirements. Sponsored content, if introduced, requires separate approval and clear labelling.
11.5 Feed content states
State	UX behaviour
Loading	Show placeholders
Populated	Display eligible content
Empty	Explain how content may appear
Offline	Show available cached content, if appropriate
Content unavailable	Explain removal or access change
Personalisation paused	Show the approved non-personalised alternative
Restricted	Respect audience and safety controls
Error	Preserve position and offer retry
12. Social post creation journey
12.1 Entry points
A user may create a post from:
- Social feed.
- Profile.
- Community, if posting is permitted.
- A contextual creation shortcut.
The composer must clearly indicate the destination and audience.
12.2 Post creation flow
Create a Social post
1. Start creation — Open the post composer.
2. Choose content — Add text, images or supported video.
3. Edit — Add a caption, accessibility text or supported formatting.
4. Set audience — Select the permitted visibility level.
5. Review — Inspect content and audience.
6. Publish — Explicitly confirm publication.
7. Manage — View, edit or remove the published post where permitted.
12.3 Composer elements
- Text field.
- Media attachment.
- Preview.
- Audience selector.
- Optional topic or hashtag.
- Optional location, subject to explicit selection.
- Accessibility description.
- Draft saving.
- Publish action.
12.4 Audience selection
Potential audience categories:
Audience	Meaning
Public	Visible to the permitted public audience
Followers	Visible to permitted followers
Connections	Visible to eligible mutual connections
Selected audience	Visible to a chosen audience
Community	Visible within a specified community
Private draft	Not published
The final audience taxonomy requires a unified privacy policy across profile, Social and Chat.
12.5 Publishing confirmation
Before publication, the user should be able to verify:
- Content.
- Destination.
- Audience.
- Tagged accounts.
- Selected location, if any.
- Media.
- Resharing permissions, where applicable.
Do not make audience visibility a hidden advanced setting.
12.6 Post states
State	Behaviour
Draft	Saved but not published
Editing	User modifies draft or permitted post
Publishing	Submission in progress
Published	Available to the selected audience
Failed	Draft retained and retry available
Removed by owner	No longer ordinarily visible
Restricted	Visibility limited under policy
Under review	Applicable moderation state
Unavailable	Content no longer accessible
12.7 Editing and deleting posts
Users should be able to:
- Edit eligible content.
- Update permitted audience settings.
- Remove tags where supported.
- Delete or archive posts where approved.
- Understand the consequences for comments and reshared copies.
A post's deletion must not be represented as guaranteed removal of screenshots or external copies.
13. Stories UX journey
Stories are temporary content experiences. The word temporary must be accompanied by an accurate explanation of retention and possible copies.
13.1 Story creation
1. User opens Story creation.
2. Selects or captures media.
3. Reviews the media.
4. Adds text, stickers or approved effects.
5. Selects the audience.
6. Reviews the story.
7. Publishes.
8. Views the published story and manages it.
13.2 Story editor
Potential controls:
- Text.
- Drawing.
- Stickers.
- Captions.
- Music, if licensing and availability permit.
- Crop and rotation.
- Media selection.
- Audience selection.
- Preview.
- Publish.
13.3 Story audience
The interface must clearly identify who can view the Story.

If custom audiences or private lists are supported, the user must be able to review the list before publication.
13.4 Story viewer
The viewer should support:
- Pause and resume.
- Move to next or previous item.
- Exit.
- Mute or unmute media.
- View captions.
- Reply, if permitted.
- React, if permitted.
- Report.
- Block or mute the publisher.
Tapping the screen or swiping may be offered as shortcuts, but equivalent accessible controls must exist.
13.5 Story lifecycle
State	Meaning
Draft	Not published
Publishing	Upload in progress
Active	Visible to eligible viewers
Expired	No longer visible in the active Story experience
Archived	Stored privately if the user has enabled the feature
Deleted	Removed according to applicable policy
Restricted	Visibility limited
13.6 Expiry and retention
The UI must distinguish:
- Expiry from active viewing.
- User deletion.
- Private archival.
- Platform retention for security, moderation or legal purposes.
Never imply that a Story becomes impossible to recover or copy simply because its display period ends.
14. Reels and short-form video UX
14.1 Reels discovery
The video experience may offer:
- Vertical short-form videos.
- Captions.
- Creator information.
- Reactions.
- Comments.
- Sharing where permitted.
- Save, where permitted.
- Report.
- Recommendation controls.
14.2 Video viewer behaviour
- Tap to pause or resume.
- Visible playback controls.
- Captions toggle.
- Volume controls.
- Progress indication.
- Accessible alternatives.
- Clear route to the creator's permitted profile.
Autoplay must be controlled and should respect user preferences and device settings.
14.3 Reels creation
Proposed flow:
1. Open creation.
2. Capture or select video.
3. Trim and review.
4. Add captions or text.
5. Add permitted audio.
6. Set cover image.
7. Add description.
8. Select audience.
9. Review.
10. Publish.
14.4 Reels accessibility
- Provide captions for spoken content where feasible.
- Allow manual caption correction.
- Support descriptive text for meaningful visual content.
- Avoid relying on visual-only instructions.
- Respect reduced-motion preferences.
- Provide playback controls.
- Avoid forced endless playback.
WCAG 2.2 contains requirements for captions and alternatives for time-based media, including prerecorded and live content at relevant conformance levels. Pik should establish a practical accessibility target for user-generated video rather than assume automated captions are always accurate. w3.org+1

14.5 Reels recommendation controls
Users should be able to:
- Select Not interested.
- Hide an account.
- Mute a topic.
- Report a video.
- Pause or reset personalisation.
- Choose an alternative feed mode where supported.
Views and watch duration must not be presented as proof of personal interest in a creator.
15. Comments, reactions and discussion UX
15.1 Commenting journey
1. User opens a post or video.
2. Selects Comments.
3. Comment panel opens.
4. User reads permitted comments.
5. User composes a comment.
6. User reviews and submits.
7. Comment appears according to moderation and visibility rules.
15.2 Comment composer
Support:
- Text.
- Supported emojis.
- Replies.
- Editing, where permitted.
- Deletion, where permitted.
- Reporting.
- Accessibility labels.
15.3 Comment interaction
Each comment may provide:
- Reply.
- React.
- Edit own comment.
- Delete own comment.
- Report.
- Hide or mute the relevant account, subject to policy.
15.4 Comment threading
Threading should:
- Preserve the relationship between parent comments and replies.
- Avoid unlimited indentation.
- Support accessible navigation.
- Indicate collapsed replies.
- Provide a clear way to return to the main discussion.
15.5 Reactions
Reactions should be:
- Understandable.
- Removable where possible.
- Clearly associated with the relevant content.
- Not treated as relationship or psychological measurements.
15.6 Comment moderation states
State	Behaviour
Visible	Displayed to permitted audience
Pending review	Show an appropriate status to the author
Hidden	Not displayed to the relevant audience
Removed	No longer available under the applicable policy
Edited	Updated by its author where permitted
Reported	Routed to the relevant Trust workflow
Restricted	Subject to a defined visibility or interaction restriction
A moderation decision should have a clear user-facing explanation and an appropriate appeal route where applicable.
16. Sharing and resharing UX
Sharing is a separate action from publishing and commenting.
16.1 Share options
Potential options:
- Share within Pik.
- Send through an eligible Chat conversation.
- Share to a permitted community.
- Copy a permitted link.
- Save to an approved collection.
16.2 Share confirmation
Before sharing, show:
- The content.
- Original author.
- Destination.
- Audience.
- Any visibility limitations.
- Whether the share is a link or a copied media item.
16.3 Original-author control
The original creator's permitted audience settings must remain respected.

A private post must not become public simply because another user shares its link.
16.4 Save and bookmark
Saved content should be private by default unless the user explicitly chooses to share a collection.

The UI should distinguish:
- Save for personal access.
- Add to a shared collection.
- Share with a connection.
- Reshare publicly, where permitted.
16.5 Tags and mentions
- Users should understand when they are tagged.
- Tagging should respect the tagged user's settings.
- Users should be able to review and remove eligible tags.
- Mentions must not bypass block or privacy restrictions.
- Notifications must be configurable where appropriate.
17. Social profiles, following and communities
17.1 Social profile experience
The Social-facing profile may include:
- Approved public or audience-specific content.
- Stories.
- Reels.
- Posts.
- Follow state.
- Permitted shared interests.
- Community contributions.
It must not expose private Chat activity, hidden interests or private Portal content.
17.2 Follow and follower management
Users should be able to:
- Follow.
- Unfollow.
- Review permitted follower information.
- Remove followers where supported.
- Mute accounts.
- Restrict interactions.
- Block or report.
17.3 Communities
Community ownership remains divided:
- Social: Community discovery, membership, content and participation UX.
- Chat: Group conversation and messaging UX.
- Pik Trust: Moderation policy, safety enforcement, appeals and governance.
- Pik Pulse: Recommendation and ranking services.
17.4 Community content journey
1. User opens a community.
2. Reviews its description and rules.
3. Reviews visibility and membership conditions.
4. Joins or requests membership.
5. Views permitted content.
6. Creates content if authorised.
7. Participates in comments and discussions.
8. Reports content or leaves when desired.
17.5 Community exit
Leaving should be straightforward.

The UI should explain the effects on:
- Membership.
- Future notifications.
- Group chat access.
- Shared content access.
- Personal contributions.
- Retained records.
18. Gesture and microinteraction specification
Gestures should make common actions faster without making essential functionality invisible.
18.1 Recommended gesture catalogue
Gesture	Possible action	Required alternative
Tap conversation	Open chat	Accessible button
Long-press message	Open message actions	Contextual menu
Swipe conversation	Reveal archive or pin shortcuts	Conversation menu
Tap attachment	Open preview	Accessible media control
Swipe Story	Move between Stories	Visible navigation controls
Tap video	Pause or resume	Playback button
Swipe video	Move through feed	Next/previous controls
Long-press post	Open content actions	Overflow menu
Pull to refresh	Refresh content	Refresh control
Pinch media	Zoom	Zoom controls where feasible
18.2 Gesture safety
- Destructive actions must not depend on a swipe alone.
- Swipe directions must be consistent.
- Gestures must not conflict with Android system navigation.
- Provide undo for suitable reversible actions.
- Do not rely on colour changes alone.
- Ensure users can complete core journeys with one-handed use where practical.
WCAG 2.2 includes criteria for pointer gestures and dragging movements, requiring alternatives where those gestures are not essential. Its target-size criterion also provides a useful accessibility benchmark for interactive controls. w3.org+2

18.3 Microinteraction feedback
Interaction	Feedback
Message sent	Status update
Message failed	Error and retry
Reaction selected	Selected reaction state
Attachment added	Preview appears
Recording started	Clear recording indicator
Call connected	Connection-state confirmation
Post published	Publication confirmation
Story published	Active Story confirmation
Comment submitted	Updated comment state
Content saved	Saved-state confirmation
Content reported	Private submission confirmation
Motion and haptics should communicate meaningful changes, not artificially reward repeated engagement.
19. Notification UX
Notifications are essential for communication, but excessive notifications can undermine user control.
19.1 Chat notification categories
- New direct message.
- New group message.
- Message request.
- Missed call.
- Incoming call.
- Group invitation.
- Group membership change.
- Shared content.
- Relevant security notification.
19.2 Social notification categories
- New follower, if enabled.
- Comment.
- Reply.
- Mention or tag.
- Reaction.
- Community update.
- Story interaction.
- Content moderation outcome.
- Appeal outcome.
19.3 Notification preferences
Users should be able to control:
- Category.
- Push versus in-app notifications where supported.
- Quiet hours.
- Lock-screen preview.
- Group-specific notifications.
- Muted conversations.
- Story and Social notifications.
Essential security or policy notifications may require different treatment, but that policy must be clearly documented.
19.4 Notification copy
Good:
- "You received a message."
- "Someone replied to your comment."
- "Your post was published."
- "A group invitation is waiting for your review."
Avoid:
- "Everyone is talking without you."
- "They are ignoring you."
- "Your friends are more active than you."
- "Your connection will disappear if you do not reply."
19.5 Notification navigation
A notification should open the relevant destination only after checking that the user remains eligible to access it.

If the message or post has been deleted, restricted or made private, show an appropriate unavailable state rather than exposing stale content.
19.6 Notification privacy
Lock-screen previews should respect user preferences.

Sensitive message text should not be exposed when the user has chosen hidden previews.
20. Safety and moderation UX
Chat and Social require consistent safety access without confusing the user about who controls which action.
20.1 Safety entry points
Users should be able to access relevant controls from:
- Conversation list.
- Message menu.
- Conversation details.
- Call interface.
- Group details.
- Post menu.
- Comment menu.
- Story viewer.
- Reel viewer.
- Profile.
- Community screen.
20.2 Block versus report
Action	Purpose
Mute	Reduce or stop optional notifications or content visibility
Restrict	Limit interactions according to a defined policy
Block	Prevent interaction under the platform's access rules
Report	Request platform review
Leave group	End group membership
Hide content	Remove content from the user's own view
These actions must not be combined into one ambiguous control.
20.3 Report journey
1. User selects Report.
2. Pik explains the reporting process.
3. User selects the relevant category.
4. User may provide optional context.
5. User reviews the report.
6. User submits.
7. Pik confirms submission.
8. The report enters the Trust workflow.
9. The user receives appropriate status or outcome information under the approved policy.
20.4 Report categories
Potential categories include:
- Harassment.
- Threats.
- Unwanted sexual content.
- Impersonation.
- Spam or scams.
- Hate or discriminatory content.
- Non-consensual media.
- Privacy violation.
- Community-rule violation.
- Other safety concern.
20.5 Moderation transparency
Where appropriate, users should understand:
- That content was removed, limited or placed under review.
- Which policy category applies.
- Whether an appeal is available.
- How to submit an appeal.
- Whether the decision is final or pending.
Pik Trust owns enforcement policy and moderation governance. Social and Chat display the resulting states.
20.6 Private-message moderation boundaries
The UX must not imply that Pik silently analyses every private message for relationship insights.

Any safety processing of private communications requires a clearly documented purpose, legal basis, appropriate disclosure, data minimisation and access governance. The interface must distinguish user-initiated reports from other approved safety mechanisms.
21. Accessibility and inclusive communication
Chat and Social must work for users who communicate differently.
21.1 Text accessibility
- Support text scaling.
- Provide adequate contrast.
- Maintain readable line spacing.
- Support screen readers.
- Preserve meaningful reading order.
- Provide accessible labels for icons.
- Avoid truncating critical message or notification information.
21.2 Media accessibility
- Support text alternatives for meaningful images.
- Provide captions for video where feasible and required by the target standard.
- Allow correction of automated captions.
- Provide playback controls.
- Avoid flashing or unnecessary motion.
- Support reduced-motion preferences.
- Make recording and playback controls accessible.
WCAG 2.2 addresses text alternatives, captions, audio/video alternatives, keyboard operation, pointer gestures and target sizes. Pik should use it as a formal accessibility reference, adapted to native Android interaction patterns. w3.org+1

21.3 Screen-reader support
Examples of useful labels:
- "Send message."
- "Attach image."
- "Start voice recording."
- "Recording, 12 seconds."
- "Message sent."
- "Message delivery failed."
- "Open conversation details."
- "Play video."
- "Pause video."
- "Report post."
Message status changes should be announced without repeatedly interrupting the user.
21.4 Motor accessibility
- Provide alternatives to press-and-hold.
- Avoid requiring precise drag gestures.
- Provide sufficiently large controls.
- Allow time to review and confirm.
- Support accessible keyboard and switch interaction where relevant.
21.5 Cognitive accessibility
- Keep composer controls predictable.
- Avoid excessive pop-ups.
- Make message states clear.
- Preserve drafts.
- Use consistent terminology.
- Provide clear confirmation before destructive actions.
- Avoid ambiguous privacy language.
- Make notification preferences understandable.
21.6 Language accessibility
Pik should be designed to support:
- English.
- Telugu.
- Hindi.
- Other supported Indian languages.
- Multilingual conversations.
- Telugu-English and Hindi-English code-switching.
- International language support.
Translation must be clearly labelled and reversible where the original content remains available.

Do not assume that the language a person uses reveals their ethnicity, religion or other sensitive identity.
22. Edge cases and failure recovery
22.1 Chat edge cases
Scenario	Expected UX
Message submission times out	Reconcile status before retry
Duplicate send attempt	Prevent duplicate message creation
Recipient blocks sender	Apply access policy without revealing private details
Message deleted after reply	Preserve reply context without restoring deleted content
Conversation archived	Restore through the approved navigation
User loses connectivity	Preserve drafts and pending state
Attachment upload interrupted	Offer safe retry or resume
Unsupported file	Explain supported alternatives
Call permission denied	Explain the permission and alternative
Call connection lost	Show reconnecting or ended state
Group participant removed	Update access immediately
Group deleted	Display an appropriate unavailable state
Message request declined	Prevent prohibited repeat contact
Account deleted	Apply the approved account and retention policy
Concurrent message edits	Reconcile against the authoritative message version
22.2 Social edge cases
Scenario	Expected UX
Post audience changes	Re-evaluate viewer access
Post deleted during viewing	Show unavailable state
Story expires while open	Stop presenting it as active
Creator blocks viewer	Apply visibility and access restrictions
Comment removed	Update thread and reply references
Media upload fails	Preserve draft where feasible
Duplicate publication	Prevent accidental duplicate posts
User loses permission to post	Explain restriction
Community closes	Show a clear unavailable state
Reshared source becomes private	Apply the defined source-permission policy
Tag is removed	Update visible content and relevant notifications
Report submitted	Show confirmation without exposing internal moderation details
22.3 Offline behaviour
The application should distinguish:
- Locally saved drafts.
- Messages awaiting submission.
- Messages accepted by the service.
- Media awaiting upload.
- Social posts awaiting publication.
An offline message must not appear as delivered.

An offline post must not appear as publicly published.
22.4 Concurrent actions
Examples:
- A user deletes a message while another user replies.
- A group administrator removes a participant while that participant is typing.
- A post owner changes the audience while a viewer is opening it.
- A user reports content as the author deletes it.
- A Story expires while another user is watching it.
The UX must reflect the authoritative system state and avoid presenting outdated information as current.
23. UX metrics and validation
Chat and Social should be evaluated on communication usefulness, task completion, comprehension, user control and safety—not merely time spent in the application.
23.1 Chat UX metrics
Dimension	Proposed metric
Conversation access	Time and success rate for opening intended conversation
Composer usability	Message composition task success
Draft handling	Draft recovery success
Delivery comprehension	User understanding of message states
Editing	Successful message edit task
Deletion	Correct understanding of deletion consequences
Media	Attachment selection and sending success
Voice	Recording and playback task success
Calls	Call initiation and control comprehension
Groups	Group creation and membership-management success
Search	Message retrieval task success
Accessibility	Screen-reader and assistive-input task success
Privacy	User comprehension of audience and retention
23.2 Social UX metrics
Dimension	Proposed metric
Publishing	Post creation and publication task success
Audience	Audience-selection comprehension
Stories	Story creation and viewing task success
Reels	Playback and accessibility control success
Comments	Comment creation and management success
Sharing	Sharing-permission comprehension
Feed	User-reported relevance and control
Moderation	Reporting and appeal task success
Privacy	Visibility and resharing comprehension
Accessibility	Accessible content-creation and consumption success
23.3 Safety and autonomy guardrails
Monitor:
- Accidental message sends.
- Duplicate messages.
- Accidental public posts.
- Audience-selection errors.
- Unwanted media exposure.
- Unwanted contact reports.
- Difficulty blocking or reporting.
- Difficulty leaving groups.
- Confusion about message deletion.
- Confusion about Story expiry.
- Notification complaints.
- Accessibility failures.
- Moderation appeal patterns.
These metrics should be analysed in aggregate and with appropriate privacy protections. They must not be converted into individual relationship-quality or emotional-state scores.
23.4 Research methods
Recommended validation:
1. Moderated usability tests.
2. Unmoderated task-based tests.
3. Accessibility testing.
4. Screen-reader testing.
5. Media upload and recovery testing.
6. Low-bandwidth and offline testing.
7. Multilingual usability testing.
8. Privacy comprehension testing.
9. Content-audience comprehension testing.
10. Safety scenario testing.
11. Group administration scenario testing.
12. Longitudinal evaluation of notification usefulness.
24. Acceptance criteria
24.1 Chat acceptance criteria
ID	Acceptance criterion
CHA-AC-001	A user can open an eligible conversation from every supported entry point.
CHA-AC-002	Conversation access is revalidated against current permissions.
CHA-AC-003	A user can compose, edit and submit a text message.
CHA-AC-004	Message delivery states are accurately distinguished.
CHA-AC-005	A failed or uncertain submission does not create an unintended duplicate.
CHA-AC-006	Drafts are preserved according to the approved storage policy.
CHA-AC-007	Users can reply to a message where permitted.
CHA-AC-008	Users can edit their own eligible messages.
CHA-AC-009	Deletion controls explain their actual consequences.
CHA-AC-010	Media attachments provide preview, cancellation and recovery.
CHA-AC-011	Voice recording supports review and cancellation before sending.
CHA-AC-012	Calls expose clear connection and permission states.
CHA-AC-013	Group permissions are enforced and reflected in the UI.
CHA-AC-014	Block, report and mute are distinct and accessible.
CHA-AC-015	AI-generated drafts require user review and manual sending.
CHA-AC-016	Private drafts and conversations are not exposed through Social publishing.
24.2 Social acceptance criteria
ID	Acceptance criterion
SOC-AC-001	A user can create and review a post before publication.
SOC-AC-002	Audience selection is visible before publishing.
SOC-AC-003	A post is published only after explicit user confirmation.
SOC-AC-004	Stories clearly communicate audience and expiry behaviour.
SOC-AC-005	Reels provide accessible playback controls.
SOC-AC-006	Comments respect content and account permissions.
SOC-AC-007	Sharing does not silently expand the original audience.
SOC-AC-008	Saved content is private by default unless explicitly shared.
SOC-AC-009	Users can manage their own content and permitted tags.
SOC-AC-010	Reporting and moderation states are understandable.
SOC-AC-011	Recommendation controls are accessible.
SOC-AC-012	No Social interaction is represented as evidence of affection or relationship quality.
24.3 Accessibility acceptance criteria
- Core Chat and Social journeys can be completed without relying exclusively on gestures.
- Controls have accessible names, roles and state announcements.
- Text scales without making essential controls inaccessible.
- Video and audio experiences provide appropriate alternatives.
- Recording and playback controls are accessible.
- Reduced-motion preferences are respected.
- Audience and privacy settings are understandable.
- Errors and confirmation messages are announced appropriately.
- Critical actions are operable through supported assistive technologies.
- The UX is evaluated against WCAG 2.2 and applicable native Android accessibility guidance.
25. Proposed UX decision register
These decisions require owner review.
ID	Decision required	Recommendation
P34-D01	Chat navigation	Use clear All, Unread, Groups and Requests categories
P34-D02	Conversation list	Support pin, mute and archive
P34-D03	Message requests	Keep separate from established conversations
P34-D04	Composer	Use a unified composer with contextual attachment actions
P34-D05	Draft persistence	Preserve drafts according to an explicit retention policy
P34-D06	Message status	Define Sent, Delivered, Read and Failed precisely
P34-D07	Read receipts	Make the policy transparent and privacy-aware
P34-D08	Typing indicators	Treat as transient interaction information
P34-D09	Message editing	Permit editing under a defined policy
P34-D10	Message deletion	Distinguish deletion for self and deletion for everyone
P34-D11	Forwarding	Respect original content permissions
P34-D12	Attachments	Use scoped Android media pickers where suitable
P34-D13	Voice messages	Support preview and cancellation
P34-D14	Transcription	Clearly label automated transcription
P34-D15	Calls	Separate audio and video call controls
P34-D16	Call recording	Require separate approval and consent design
P34-D17	Group creation	Use an explicit participant-review step
P34-D18	Group administration	Define transparent participant and admin permissions
P34-D19	Group exit	Make leaving straightforward
P34-D20	AI reply assistance	Draft-only, user-reviewed, manually sent
P34-D21	Chat memories	Keep individual and shared memory permissions separate
P34-D22	Social navigation	Separate Feed, Stories, Reels and Communities
P34-D23	Feed ranking	User value, control, diversity and safety over engagement-only optimisation
P34-D24	Post publishing	Require explicit audience review
P34-D25	Stories	Explain expiry separately from retention
P34-D26	Reels	Provide playback controls and accessibility alternatives
P34-D27	Comments	Support clear threaded discussion and moderation
P34-D28	Resharing	Preserve original visibility and permission boundaries
P34-D29	Saved content	Private by default
P34-D30	Notifications	Provide category-level controls and quiet hours
P34-D31	Safety	Keep block, report, mute and restrict distinct
P34-D32	Moderation	Pik Trust owns policy and enforcement
P34-D33	Community ownership	Social owns community content UX; Chat owns group messaging
P34-D34	Accessibility	Use WCAG 2.2 and native Android guidance as design references
P34-D35	Localisation	Support multilingual content and code-switching
P34-D36	Offline recovery	Preserve drafts and reconcile pending actions
P34-D37	Media retention	Define retention, caching and deletion rules
P34-D38	Private communication	Prohibit covert analysis for relationship or emotional inference
26. Research gaps
ID	Research gap	Required investigation
P34-G01	Conversation navigation	Compare alternative inbox structures
P34-G02	Message-request comprehension	Test request and established-chat distinction
P34-G03	Composer usability	Test on different screen sizes
P34-G04	Draft behaviour	Validate user expectations for persistence
P34-G05	Message-state comprehension	Test Sent, Delivered and Read labels
P34-G06	Editing and deletion	Validate understanding of consequences
P34-G07	Attachment workflow	Test media selection and preview
P34-G08	Voice-message interaction	Test recording and cancellation alternatives
P34-G09	Call usability	Test call controls and permission requests
P34-G10	Group administration	Validate roles and participant controls
P34-G11	AI draft transparency	Test understanding of AI-generated content
P34-G12	Social navigation	Compare Feed, Stories and Reels structures
P34-G13	Feed controls	Test whether users can understand and change ranking preferences
P34-G14	Post audience selection	Validate privacy comprehension
P34-G15	Story expiry	Test understanding of expiry and retention
P34-G16	Reels accessibility	Test captions, controls and reduced motion
P34-G17	Comment threading	Validate readability and navigation
P34-G18	Resharing permissions	Test understanding of original audience restrictions
P34-G19	Community integration	Validate boundaries between Social and Chat
P34-G20	Notification usefulness	Determine meaningful notification categories
P34-G21	Safety controls	Test access to block and report
P34-G22	Moderation transparency	Test explanations and appeals
P34-G23	Offline messaging	Test recovery and duplicate prevention
P34-G24	Low-bandwidth media	Validate performance and user feedback
P34-G25	Multilingual content	Test Indian scripts and code-switching
P34-G26	Accessibility	Conduct assistive-technology usability tests
P34-G27	Media retention	Establish expectations and legally reviewed policy
P34-G28	Call privacy	Validate recording and transcription disclosures
P34-G29	Group exit	Test user understanding of access and data consequences
P34-G30	Social recommendation controls	Test user comprehension and effectiveness
27. UX risk register
ID	Risk	Mitigation
P34-R01	Users mistake sent for delivered	Define and label message states
P34-R02	Duplicate messages after network failure	Reconcile status before retry
P34-R03	Accidental media sharing	Preview and explicit confirmation
P34-R04	Private messages become Social content	Separate workflows and permission checks
P34-R05	Users misunderstand deletion	Explain retention and recipient-copy limitations
P34-R06	Read receipts create social pressure	User controls and neutral semantics
P34-R07	Typing indicators create false interpretations	Treat as transient interaction state
P34-R08	Group admins misuse permissions	Transparent roles and Trust oversight
P34-R09	Calls activate camera or microphone unexpectedly	Contextual permissions and clear indicators
P34-R10	AI messages impersonate users	Explicit labels and manual sending
P34-R11	Stories imply complete disappearance	Explain expiry versus retention
P34-R12	Private posts are reshared publicly	Preserve original audience permissions
P34-R13	Feed optimises excessive engagement	Balanced ranking objectives and controls
P34-R14	Reels autoplay undermines user control	Playback and autoplay preferences
P34-R15	Comments enable harassment	Moderation, blocking and reporting
P34-R16	Media permissions are excessive	Scoped pickers and minimum permissions
P34-R17	Captions contain errors	Label automation and allow correction
P34-R18	Notification overload	Category controls and quiet hours
P34-R19	Moderation decisions appear arbitrary	Explanations and appeal mechanisms
P34-R20	Accessibility barriers prevent communication	Inclusive design and testing
P34-R21	Regional scripts render incorrectly	Multilingual QA
P34-R22	Offline behaviour misrepresents publication	Distinguish pending from completed actions
P34-R23	Shared content survives beyond intended access	Data lifecycle and permission enforcement
P34-R24	Social popularity becomes a proxy for personal worth	No public popularity or relationship scores
P34-R25	Reporting reveals private information	Privacy-preserving Trust workflows
28. Recommended design and validation roadmap
Phase	Work	Deliverable
1	Chat and Social journey mapping	End-to-end journey maps
2	Information architecture	Navigation and screen hierarchy
3	Low-fidelity wireframes	Core screen layouts
4	Interaction specification	Composer, gestures and state transitions
5	Media workflows	Image, video, voice and call prototypes
6	Social publishing	Feed, post, Story, Reel and comment prototypes
7	Safety and privacy review	Approved permission and moderation journeys
8	Accessibility testing	Accessibility findings and corrections
9	Usability testing	Task completion and comprehension results
10	Product approval	Signed-off UX specification
28.1 Minimum usability scenarios
The following scenarios should be tested before implementation:
1. Open an existing conversation and send a message.
2. Recover a draft after leaving a conversation.
3. Edit and delete an eligible message.
4. Send an image and cancel an attachment before sending.
5. Record, preview and cancel a voice message.
6. Start and end an audio call.
7. Start and end a video call.
8. Create a group and remove a participant according to permissions.
9. Leave a group.
10. Use AI to draft a reply and manually review it.
11. Publish a post to a selected audience.
12. Create and delete a Story.
13. Watch a Reel with captions enabled.
14. Comment on a post and remove the comment.
15. Share a post without changing its original audience.
16. Report a message or post.
17. Block a participant.
18. Recover from an interrupted upload.
19. Complete core journeys using a screen reader.
20. Complete core journeys with reduced motion and text scaling.
29. Evidence and reference register
These references are standards and platform guidance. They support design requirements but do not establish that Pik's proposed UX has been validated.
Reference	Type	Relevance
W3C — WCAG 2.2	Accessibility standard	Media alternatives, captions, keyboard accessibility and interaction
W3C — What's New in WCAG 2.2	Standards guidance	Pointer gestures, focus visibility and target size
W3C — Target Size and Accessibility Guidance	Standards guidance	Accessible interactive targets
Android Developers — Minimize Permission Requests	Platform privacy guidance	Scoped permissions and media-picker alternatives
W3C — Understanding WCAG 2.2	Supporting guidance	Accessibility criteria and implementation understanding
30. Final recommendations
Chat and Social should be designed as separate experiences connected through consistent identity, privacy and safety rules.

Chat should prioritise communication control:
- Reliable message composition and delivery.
- Clear message states.
- User-controlled editing and deletion.
- Safe media and call interactions.
- Manageable groups.
- Transparent AI assistance.
Social should prioritise publishing and audience control:
- Clear feed and discovery modes.
- Explicit post and Story audiences.
- Accessible short-form video.
- Manageable comments and reactions.
- Permission-aware sharing.
- Transparent moderation.
Shared requirements:
- One coherent safety model.
- Consistent privacy controls.
- No covert emotional or relationship inference.
- No engagement-only optimisation.
- Accessible interaction alternatives.
- Clear error recovery.
- Explicit user control over publishing and communication.
31. Prompt 34 completion and approval status
Report completed
Area	Status
Chat information architecture	Specified
Conversation journeys	Specified
Composer and message states	Specified
Editing, deletion and reactions	Specified
Media and voice messages	Specified
Audio and video calls	Specified
Group conversations	Specified
Social feed	Specified
Posts and publishing	Specified
Stories and Reels	Specified
Comments, reactions and sharing	Specified
Community interaction boundaries	Specified
Notifications	Specified
Safety and moderation UX	Specified
Accessibility	Requirements proposed
UX metrics and acceptance criteria	Proposed
Decision register	Created
Research-gap register	Created
Risk register	Created
Interactive design prototypes	Not completed
User validation	Not conducted
Product-owner approval	Pending
Legal, privacy and safety review	Required
Technical implementation	Not authorised
Overall status: PROMPT 34 — CHAT AND SOCIAL UX SPECIFIED — REQUIRES PROTOTYPE VALIDATION AND OWNER APPROVAL

Development status: No application code or implementation authorisation is granted by this report.

Next
Worked for 1m 21s
STAGE 4 — USER EXPERIENCE AND INTERACTION DESIGN
