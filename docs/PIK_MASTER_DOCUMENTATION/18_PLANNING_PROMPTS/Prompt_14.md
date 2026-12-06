Prompt 14: Chat Complete Decomposition
Pik (Pik Prema Ishq Kadal) · Product feature specification · Version 0.1

Source prompt: Prompt 14 of the Pik Pre-Development Planning document.

Objective: Decompose the Chat pillar into a traceable hierarchy of modules, main features, subfeatures, microfeatures, interactions, workflows, system functions, permissions, data requirements, failure cases and dependencies.

Scope from the planning document: One-to-one messaging, groups, message delivery, read receipts, replies, editing, deletion, forwarding, reactions, voice messages, calls, media, files, search, themes, notification controls, presence, drafts, translation, transcription, conversation suggestions, chat games, shared canvases and memories. Composer-level details include keyboard behaviour, predictive text, multilingual typing, emoji prediction, attachment handling, offline queues, retries and accessibility.
1. Executive summary
Chat is Pik's primary real-time and asynchronous communication pillar. It must support conversations between individuals and groups while integrating with Discover, Connect, Social, Explore, Grow, Pik AI, Pik Pulse, Pik Trust and Shared Platform.

Chat is not merely a text-message screen. It includes the complete communication lifecycle:
1. Starting or opening a conversation.
2. Composing a message.
3. Selecting text, media or another message type.
4. Sending or queuing the message.
5. Delivering and synchronising it.
6. Receiving and displaying it.
7. Responding through replies, reactions or other supported interactions.
8. Searching and organising conversation history.
9. Managing notifications and privacy.
10. Handling interruptions, offline operation, errors and recovery.
11. Supporting shared experiences such as calls, games, canvases and memories.
12. Managing conversation access when connections, accounts or permissions change.
1.1 Chat architecture principles
- A message must have a clearly defined sender, recipient or conversation context.
- Sending, delivery and reading are distinct states.
- A read receipt is not evidence of attention, comprehension or intention.
- A user must be able to control relevant notification and presence settings.
- Editing and deletion must have explicit and understandable semantics.
- Group membership and administrative permissions must be enforced consistently.
- Private messages must not be covertly analysed for emotional, romantic or behavioural conclusions.
- AI assistance must remain user-controlled and must not autonomously impersonate or send messages.
- Offline operation must not falsely display a message as successfully delivered.
- Safety controls must be accessible from relevant conversation surfaces.
- Chat must remain usable with assistive technologies, multilingual keyboards and different network conditions.
1.2 Chat module architecture
Module ID	Module	Responsibility
PIK-CHA-MOD-001	Conversation management	Create, open and manage conversations
PIK-CHA-MOD-002	One-to-one messaging	Direct individual communication
PIK-CHA-MOD-003	Group messaging	Group conversations and membership
PIK-CHA-MOD-004	Message lifecycle	Sending, delivery, receipt and synchronisation
PIK-CHA-MOD-005	Message interactions	Replies, reactions, editing, deletion and forwarding
PIK-CHA-MOD-006	Media and attachments	Images, video, audio, documents and files
PIK-CHA-MOD-007	Voice messaging	Record, send and play voice messages
PIK-CHA-MOD-008	Audio and video calls	Real-time calling
PIK-CHA-MOD-009	Conversation search	Search messages and conversation content
PIK-CHA-MOD-010	Conversation organisation	Pin, archive, mute and other controls
PIK-CHA-MOD-011	Notification controls	Conversation notification preferences
PIK-CHA-MOD-012	Presence and availability	User-controlled online and activity indicators
PIK-CHA-MOD-013	Composer and keyboard	Text entry and composer interactions
PIK-CHA-MOD-014	Translation and transcription	Language accessibility and conversion
PIK-CHA-MOD-015	Conversation suggestions	Topic and interaction suggestions
PIK-CHA-MOD-016	Chat games	Optional interactive games
PIK-CHA-MOD-017	Shared canvases	Collaborative in-chat spaces
PIK-CHA-MOD-018	Chat memories	Save and organise selected conversation memories
PIK-CHA-MOD-019	Themes and personalisation	Conversation appearance
PIK-CHA-MOD-020	Safety and privacy controls	Block, report, restrict and protect conversations
PIK-CHA-MOD-021	Offline and reliability	Queues, retries, synchronisation and recovery
PIK-CHA-MOD-022	Accessibility and universal interactions	Keyboard, screen reader, haptics and interaction consistency
These modules are logical product boundaries. They do not prescribe the final backend service architecture.
Part A — Conversation management and messaging
2. Conversation management
Module PIK-CHA-MOD-001
Parent feature: PIK-CHA-CNV-001 — Conversation Management.

Purpose: Provide a central interface for accessing, opening, creating and managing conversations.
2.1 Subfeatures
ID	Subfeature	Scope
PIK-CHA-CNV-001-SF-001	Conversation list	Display accessible conversations
PIK-CHA-CNV-001-SF-002	Conversation creation	Start eligible conversations
PIK-CHA-CNV-001-SF-003	Conversation opening	Open an existing conversation
PIK-CHA-CNV-001-SF-004	Conversation preview	Display recent permitted context
PIK-CHA-CNV-001-SF-005	Conversation sorting	Organise conversation list
PIK-CHA-CNV-001-SF-006	Conversation pinning	Pin selected conversations
PIK-CHA-CNV-001-SF-007	Conversation archiving	Remove conversations from the primary list
PIK-CHA-CNV-001-SF-008	Conversation unarchiving	Restore archived conversations
PIK-CHA-CNV-001-SF-009	Conversation deletion	Remove conversation from the user's view under defined rules
PIK-CHA-CNV-001-SF-010	Conversation metadata	Display permitted participant and group information
PIK-CHA-CNV-001-SF-011	Conversation access	Enforce membership and connection permissions
2.2 Conversation-list microfeatures
- Open Chat home.
- Retrieve eligible conversation records.
- Display one-to-one conversations.
- Display group conversations.
- Display group name and image.
- Display permitted participant information.
- Display latest message preview.
- Display latest message timestamp.
- Display unread count.
- Display draft indicator.
- Display pinned state.
- Display muted state.
- Display archived state where applicable.
- Sort by the approved ordering rule.
- Load additional conversations.
- Refresh conversation list.
- Update list after message events.
- Handle unavailable conversations.
- Handle empty conversation list.
- Handle loading and failure states.
2.3 Conversation creation microfeatures
- Select an eligible person or group.
- Validate conversation eligibility.
- Check block and safety restrictions.
- Check applicable connection or messaging permissions.
- Create or retrieve the appropriate conversation.
- Avoid duplicate conversation creation where one already exists.
- Initialise conversation metadata.
- Open the conversation.
- Handle creation failure.
2.4 Conversation ordering
Possible ordering inputs:
- Latest message activity.
- Pinned status.
- User-selected organisation.
- Unread state, if approved.
Ordering must not secretly prioritise conversations based on inferred affection, relationship value or emotional importance.
2.5 Conversation state model
#chatgpt-mermaid-_r_9gs_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9gs_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9gs_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9gs_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gs_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9gs_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9gs_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9gs_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9gs_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9gs_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9gs_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gs_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gs_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9gs_ p{margin:0;}#chatgpt-mermaid-_r_9gs_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gs_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gs_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gs_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gs_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9gs_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9gs_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9gs_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9gs_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gs_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gs_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9gs_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9gs_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9gs_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9gs_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9gs_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9gs_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gs_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gs_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9gs_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9gs_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gs_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gs_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gs_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gs_ .cluster-label,#chatgpt-mermaid-_r_9gs_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gs_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gs_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gs_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9gs_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gs_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9gs_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gs_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gs_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9gs_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9gs_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9gs_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9gs_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9gs_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9gs_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9gs_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gs_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9gs_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9gs_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9gs_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9gs_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9gs_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9gs_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gs_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9gs_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gs_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}AvailableActivePinnedArchivedMutedRestrictedDeletedFromViewOpen conversationClose conversationPinUnpinArchiveUnarchiveMuteUnmuteRestriction appliedRestriction removedRemove from user's view
The state model describes conversation presentation and access. It must not be confused with the underlying message-retention state.
2.6 Conversation failure cases
Scenario	Expected behaviour
No conversations	Display a useful empty state
Conversation unavailable	Display an appropriate unavailable state
User loses access	Enforce access restrictions
Duplicate creation request	Retrieve existing eligible conversation
List synchronisation fails	Preserve last confirmed data where appropriate
New message arrives during refresh	Reconcile without duplication
Conversation is archived	Remove from primary list without falsely deleting messages
Conversation is muted	Suppress configured notifications without disabling communication
3. One-to-one messaging
Module PIK-CHA-MOD-002
Parent feature: PIK-CHA-MSG-001 — One-to-One Messaging.

Purpose: Enable two eligible participants to exchange messages in a private conversation.
3.1 Subfeatures
ID	Subfeature	Description
PIK-CHA-MSG-001-SF-001	Message composition	Create a message
PIK-CHA-MSG-001-SF-002	Text messaging	Send text
PIK-CHA-MSG-001-SF-003	Message submission	Submit a message for delivery
PIK-CHA-MSG-001-SF-004	Message reception	Receive incoming messages
PIK-CHA-MSG-001-SF-005	Message rendering	Display message content
PIK-CHA-MSG-001-SF-006	Message ordering	Display conversation history in order
PIK-CHA-MSG-001-SF-007	Message status	Display permitted delivery states
PIK-CHA-MSG-001-SF-008	Message history	Load previous messages
PIK-CHA-MSG-001-SF-009	Message pagination	Load earlier conversation history
PIK-CHA-MSG-001-SF-010	Message synchronisation	Synchronise across supported sessions
PIK-CHA-MSG-001-SF-011	Message restrictions	Apply permissions and safety rules
3.2 Composer microfeatures
- Focus message input.
- Accept text.
- Support multiline entry.
- Preserve line breaks.
- Display character or length limits where applicable.
- Support text selection.
- Support copy and paste according to platform behaviour.
- Support cursor positioning.
- Support text correction.
- Support undo and redo where supported.
- Display remaining input capacity where useful.
- Enable or disable send action according to validation.
- Save eligible draft state.
- Clear composer after confirmed submission.
- Retain text after a failed submission.
- Support accessible labels and focus order.
3.3 Text-message microfeatures
- Create message identifier.
- Associate message with conversation.
- Associate message with sender.
- Record creation timestamp.
- Validate message content.
- Validate conversation permission.
- Submit message.
- Receive authoritative submission result.
- Display pending status.
- Update delivery status.
- Display message content.
- Display sender identity.
- Apply permitted formatting.
- Handle duplicate submission.
- Handle stale conversation state.
- Handle unavailable recipient.
- Handle moderation or rate restrictions.
- Reconcile message history.
3.4 Message rendering
The renderer should support:
- Plain text.
- Multiline text.
- Links.
- Supported emoji.
- Reply references.
- Reactions.
- Edited indicators.
- Deleted-message placeholders, where required.
- Attachments.
- Voice-message cards.
- Call-event cards.
- Shared activity cards.
- Supported system messages.
Unsupported or unsafe content must be handled through defined validation and display rules.
3.5 One-to-one messaging acceptance criteria
- Eligible participants can exchange text messages.
- Messages are associated with the correct conversation.
- Messages are displayed in a consistent order.
- A failed message is not falsely presented as delivered.
- Repeated send actions do not unintentionally duplicate messages.
- Messages synchronise across supported sessions.
- Access restrictions are enforced.
- Draft text is not lost unexpectedly.
- Message history handles pagination and interrupted loading.
4. Group messaging
Module PIK-CHA-MOD-003
Parent feature: PIK-CHA-GRP-001 — Group Conversations.

Purpose: Allow multiple eligible participants to communicate within a shared conversation.
4.1 Group subfeatures
ID	Subfeature	Description
PIK-CHA-GRP-001-SF-001	Group creation	Create a group
PIK-CHA-GRP-001-SF-002	Group naming	Assign a group name
PIK-CHA-GRP-001-SF-003	Group image	Set a group photograph or icon
PIK-CHA-GRP-001-SF-004	Participant invitation	Invite eligible users
PIK-CHA-GRP-001-SF-005	Membership acceptance	Handle invitation decisions
PIK-CHA-GRP-001-SF-006	Member management	Manage participants
PIK-CHA-GRP-001-SF-007	Group roles	Manage permitted administrative roles
PIK-CHA-GRP-001-SF-008	Group permissions	Configure group capabilities
PIK-CHA-GRP-001-SF-009	Group information	Display group details
PIK-CHA-GRP-001-SF-010	Member removal	Remove members under approved rules
PIK-CHA-GRP-001-SF-011	Group exit	Leave a group
PIK-CHA-GRP-001-SF-012	Group closure	Close or dissolve an eligible group
PIK-CHA-GRP-001-SF-013	Group event messages	Display membership and group-state events
4.2 Group creation microfeatures
- Select create group.
- Select eligible participants.
- Validate participant eligibility.
- Check invitation restrictions.
- Enter group name.
- Select group image.
- Preview group information.
- Create group.
- Assign creator role.
- Initialise group permissions.
- Send permitted invitations.
- Display creation confirmation.
- Handle partial invitation failure.
4.3 Membership microfeatures
- Display pending invitation.
- Accept invitation.
- Decline invitation.
- Validate current group state.
- Add accepted member.
- Prevent duplicate membership.
- Update participant list.
- Apply member permissions.
- Display membership event.
- Remove member when authorised.
- Record eligible membership history.
- Handle account deletion or restriction.
4.4 Group role model
Candidate roles:
Role	Candidate permissions
Owner	Group ownership and approved administrative controls
Admin	Manage defined group settings and members
Moderator	Manage approved moderation actions
Member	Participate in group conversation
The exact permissions must be explicitly specified. A role label alone is not a security control.
4.5 Group permission categories
- Send messages.
- Send media.
- Invite participants.
- Approve invitations.
- Edit group information.
- Change group image.
- Pin messages.
- Delete eligible messages.
- Manage member roles.
- Remove members.
- Manage group-specific safety controls.
4.6 Group lifecycle
#chatgpt-mermaid-_r_9gt_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9gt_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9gt_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9gt_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gt_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9gt_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9gt_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9gt_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9gt_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9gt_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9gt_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gt_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gt_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9gt_ p{margin:0;}#chatgpt-mermaid-_r_9gt_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gt_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gt_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gt_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gt_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9gt_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9gt_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9gt_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9gt_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gt_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gt_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9gt_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9gt_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9gt_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9gt_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9gt_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9gt_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gt_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gt_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9gt_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9gt_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gt_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gt_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gt_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gt_ .cluster-label,#chatgpt-mermaid-_r_9gt_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gt_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gt_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gt_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9gt_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gt_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9gt_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gt_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gt_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9gt_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9gt_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9gt_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9gt_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9gt_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9gt_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9gt_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gt_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9gt_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9gt_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9gt_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9gt_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9gt_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9gt_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gt_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9gt_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gt_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}DraftActiveRestrictedClosingClosedArchivedGroup createdRestriction appliedRestriction removedOwner initiates closureClosure confirmedGroup archived for userReopen
4.7 Group-specific edge cases
Scenario	Expected behaviour
Participant already belongs to group	Avoid duplicate membership
Invitation expires	Mark invitation unavailable
Owner leaves	Apply approved ownership-transfer rules
Only owner remains	Apply defined closure or transfer policy
Admin removes another admin	Enforce role hierarchy
User is blocked by a member	Apply approved interaction restrictions
Member is removed during message submission	Enforce authoritative membership state
Group image upload fails	Retain previous image
Group closes during an active session	Prevent new actions after closure
Multiple admins act simultaneously	Reconcile permission and membership changes
4.8 Group privacy rules
- Group membership must not imply permission to contact every member privately.
- Adding a person must follow applicable invitation and consent rules.
- Group visibility must be distinct from membership.
- Group history access for new members must be explicitly defined.
- Removed members must not retain new group access.
- Group administrators must not gain access to unrelated private conversations.
- Group safety and reporting controls must be accessible.
5. Message delivery, read receipts and synchronisation
Module PIK-CHA-MOD-004
Parent feature: PIK-CHA-DEL-001 — Message Delivery and Synchronisation.

Purpose: Ensure that messages are submitted, delivered, received and synchronised with accurate status information.
5.1 Message status model
Proposed states:
State	Meaning
Draft	Message has not been submitted
Queued	Waiting for permitted submission
Sending	Submission is in progress
Sent	Server has confirmed message submission
Delivered	Delivery has been confirmed under the defined delivery model
Read	Read receipt has been received where enabled
Failed	Submission or delivery has failed under the applicable rules
Cancelled	Message submission was cancelled before authoritative acceptance
Exact semantics must be established in the technical specification.
5.2 Delivery subfeatures
- Message submission.
- Message acknowledgement.
- Delivery tracking.
- Read receipt processing.
- Status presentation.
- Event synchronisation.
- Duplicate prevention.
- Message ordering.
- Reconnection recovery.
- Delivery failure handling.
5.3 Delivery microfeatures
- Generate unique message identifier.
- Validate sender permissions.
- Submit message.
- Receive server acknowledgement.
- Store confirmed message state.
- Publish eligible delivery event.
- Deliver to recipient session.
- Receive delivery acknowledgement.
- Update delivery state.
- Receive read event if enabled.
- Update read state.
- Synchronise status across sender sessions.
- Deduplicate repeated events.
- Handle delayed event delivery.
- Handle out-of-order events.
- Reconcile local and authoritative state.
5.4 Read receipts
Read receipts should be separately controllable according to the approved privacy model.

Subfeatures:
- Read receipt preference.
- Read event generation.
- Read event delivery.
- Read state display.
- Group read-state presentation, if supported.
- Read receipt privacy controls.
Microfeatures:
- Check read-receipt setting.
- Determine whether the event may be generated.
- Record eligible read event.
- Deliver event to the sender.
- Display read state.
- Handle disabled read receipts.
- Handle incomplete or unavailable read state.
- Apply group-specific rules.
5.5 Critical interpretation rule
Read does not mean understood.

A read receipt cannot establish that a person:
- Paid attention.
- Understood the message.
- Agreed with it.
- Had time to respond.
- Intentionally ignored it.
- Felt a particular emotion.
5.6 Delivery and synchronisation failure cases
Scenario	Required response
Network unavailable	Queue eligible message
Server rejects message	Display failure
Duplicate submission	Deduplicate using message identity
Delivery acknowledgement delayed	Maintain accurate pending state
Recipient offline	Apply the supported delivery model
Read receipt disabled	Do not fabricate a read state
Multiple recipient devices	Reconcile status consistently
Events arrive out of order	Apply authoritative ordering
Session reconnects	Synchronise missing events
Local state conflicts with server	Resolve using authoritative state
Part B — Message interactions and rich communication
6. Replies, editing, deletion, forwarding and reactions
Module PIK-CHA-MOD-005
Parent feature: PIK-CHA-INT-001 — Message Interactions.
6.1 Reply to message
Subfeatures
- Reply initiation.
- Reply preview.
- Reply reference.
- Reply submission.
- Reply navigation.
Microfeatures
- Select message.
- Open reply action.
- Populate composer with reference.
- Display referenced sender and content preview.
- Enter response.
- Submit reply.
- Link reply to original message.
- Navigate to original message.
- Handle original message deletion.
- Handle unavailable original message.
6.2 Message editing
Subfeatures
- Edit own message.
- Validate edit eligibility.
- Save edited message.
- Display edited status.
- Manage edit history, if required.
Microfeatures
- Open message action menu.
- Select edit.
- Retrieve original content.
- Populate editor.
- Modify content.
- Validate edited content.
- Submit change.
- Confirm server update.
- Update all eligible sessions.
- Display edited indicator.
- Handle edit failure.
- Handle concurrent changes.
Rules
- Editing must follow a documented time and permission policy.
- Users may edit only messages they are authorised to edit.
- An edit must not silently change the meaning of a message without any visible indication where the product promises edit transparency.
- Group administrators must not be granted arbitrary editing rights over members' private messages.
6.3 Message deletion
Subfeatures
- Delete for self.
- Delete for everyone, if approved.
- Delete confirmation.
- Deleted-message presentation.
- Deletion synchronisation.
Microfeatures
- Open message menu.
- Select deletion option.
- Explain the deletion scope.
- Confirm deletion where appropriate.
- Validate permission and eligibility.
- Submit deletion.
- Update local display.
- Synchronise deletion state.
- Display placeholder where required.
- Handle offline deletion requests.
- Handle deletion failure.
Deletion distinctions
Action	Intended effect
Delete for self	Remove the message from the user's own view, subject to retention policy
Delete for everyone	Apply the approved removal behaviour across eligible participants' views
Clear conversation	Remove selected history from the user's view
Delete account	Apply account-level data deletion and retention policy
These actions must not be conflated.
6.4 Forwarding
Subfeatures
- Select message to forward.
- Choose recipient or conversation.
- Preview forwarded content.
- Submit forwarded item.
- Apply forwarding restrictions.
Microfeatures
- Open forwarding action.
- Validate forward eligibility.
- Select eligible recipient.
- Select destination conversation.
- Preview content.
- Preserve supported media.
- Apply original-content attribution where required.
- Submit forwarded item.
- Handle unavailable attachment.
- Handle restricted content.
- Cancel forwarding.
Rules
- Forwarding must respect privacy and content restrictions.
- Forwarding must not expose private metadata unnecessarily.
- A forwarded message must not falsely appear to have originated from the forwarding recipient.
6.5 Message reactions
The user's earlier Pik concepts include happy, sad, rose and angry reactions. These should be preserved as candidate reaction options, not assumed to be the final set.

Subfeatures
- Open reaction selector.
- Add reaction.
- Change reaction.
- Remove reaction.
- Display reaction totals.
- View eligible reaction participants.
- Handle reaction updates.
Microfeatures
- Open reaction control.
- Display approved reactions.
- Select reaction.
- Submit reaction.
- Update reaction display.
- Prevent duplicate identical reactions by the same user where applicable.
- Change selected reaction.
- Remove reaction.
- Update totals.
- Synchronise participant changes.
- Handle unavailable message.
Potential reaction set:
- Happy.
- Sad.
- Rose.
- Angry.
- Additional standard emoji reactions, if approved.
6.6 Message interaction rules
- Reaction is not consent.
- Reaction is not proof of romantic interest.
- A rose reaction must not automatically trigger relationship progression.
- A forwarded message must preserve accurate authorship context.
- Deleted and edited states must be consistent across sessions.
- Interaction permissions must follow message ownership and conversation membership.
7. Media and attachments
Module PIK-CHA-MOD-006
Parent feature: PIK-CHA-MED-001 — Chat Media and Attachments.

Purpose: Allow users to share supported media and files inside eligible conversations.
7.1 Attachment categories
Category	Examples
Images	JPEG, PNG, WebP and other approved image formats
Videos	Supported video formats
Audio	Supported audio files
Documents	PDF and approved office formats
Other files	Specifically permitted file types
Shared content	Pik profile, post, event or activity cards
Location	User-authorised location sharing, if approved
7.2 Media subfeatures
- Attachment picker.
- Image selection.
- Video selection.
- Audio selection.
- Document selection.
- File validation.
- Media preview.
- Media compression.
- Upload.
- Upload progress.
- Attachment submission.
- Attachment download.
- Media viewing.
- Media playback.
- Media failure recovery.
- Attachment deletion and access handling.
7.3 Attachment microfeatures
Selection
- Open attachment menu.
- Request required device permission.
- Open system picker.
- Select one or more eligible items.
- Validate file type.
- Validate size.
- Validate item count.
- Handle cancelled selection.
Preview
- Generate local preview.
- Display file name.
- Display media type.
- Display file size.
- Display duration where applicable.
- Allow removal before sending.
- Allow caption entry.
- Confirm destination conversation.
Upload
- Prepare media.
- Apply approved compression.
- Generate upload reference.
- Display progress.
- Handle interruption.
- Retry eligible failed uploads.
- Confirm upload completion.
- Submit message reference.
- Display final message state.
Receiving
- Retrieve attachment metadata.
- Check access.
- Display preview.
- Download or stream according to media type.
- Display progress.
- Handle unsupported format.
- Handle expired or unavailable media.
- Apply security and content checks.
7.4 Image-specific features
- Image selection.
- Thumbnail generation.
- Preview.
- Optional caption.
- Multi-image selection.
- Image ordering.
- Image compression.
- Full-screen viewing.
- Zoom.
- Save or download where permitted.
- Media reporting.
- Access control.
7.5 Video-specific features
- Video selection.
- Duration validation.
- File-size validation.
- Preview playback.
- Playback controls.
- Upload progress.
- Streaming or download.
- Audio control.
- Retry.
- Unsupported-format handling.
7.6 Document and file safeguards
- File-type allowlist.
- File-size limits.
- Malware scanning where applicable.
- Safe file handling.
- Download permissions.
- File availability checks.
- File-name sanitisation.
- Expiry and retention rules.
- Reporting and abuse handling.
7.7 Attachment states
#chatgpt-mermaid-_r_9gv_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9gv_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9gv_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9gv_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gv_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9gv_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9gv_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9gv_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9gv_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9gv_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9gv_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gv_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gv_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9gv_ p{margin:0;}#chatgpt-mermaid-_r_9gv_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gv_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gv_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gv_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gv_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9gv_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9gv_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9gv_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9gv_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gv_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9gv_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9gv_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9gv_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9gv_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9gv_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9gv_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9gv_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gv_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gv_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9gv_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9gv_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gv_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gv_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9gv_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9gv_ .cluster-label,#chatgpt-mermaid-_r_9gv_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gv_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gv_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gv_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9gv_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gv_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9gv_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9gv_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9gv_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9gv_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9gv_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9gv_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9gv_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9gv_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9gv_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9gv_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gv_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9gv_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9gv_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9gv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9gv_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9gv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9gv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gv_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9gv_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9gv_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}SelectedValidatingReadyRejectedUploadingUploadedInterruptedSubmittedDeliveredValidInvalidRetryMessage submitted
7.8 Attachment edge cases
Scenario	Expected behaviour
Unsupported file	Reject with explanation
File exceeds size limit	Explain permitted limits
Permission denied	Offer an appropriate alternative
Upload interrupted	Preserve recoverable upload state
Media deleted at source	Handle unavailable local file
Server upload succeeds but message submission fails	Retain upload reference safely or clean it up
Attachment unavailable to recipient	Explain the state
Malicious file detected	Block delivery or access under Trust policy
Duplicate attachment submission	Prevent unintended duplicate messages
User removes message	Apply attachment access and retention rules
8. Voice messages
Module PIK-CHA-MOD-007
Parent feature: PIK-CHA-VOI-001 — Voice Messaging.

Purpose: Allow users to record, send and listen to audio messages.
8.1 Subfeatures
- Start recording.
- Pause recording, if supported.
- Resume recording.
- Stop recording.
- Preview recording.
- Delete draft recording.
- Send voice message.
- Receive voice message.
- Play and pause audio.
- Seek through audio.
- Adjust playback speed, if approved.
- Display waveform.
- Display duration.
- Optional transcription.
- Audio accessibility controls.
8.2 Recording microfeatures
- Request microphone permission.
- Display recording control.
- Start capture.
- Display recording duration.
- Display recording state.
- Pause capture where supported.
- Resume capture.
- Stop capture.
- Generate audio preview.
- Play preview.
- Delete recording.
- Confirm send.
- Submit audio.
- Display upload status.
- Handle permission denial.
- Handle recording interruption.
8.3 Playback microfeatures
- Retrieve audio.
- Validate access.
- Load audio stream or file.
- Display waveform or progress.
- Play.
- Pause.
- Resume.
- Seek.
- Stop.
- Display elapsed time.
- Display total duration.
- Handle buffering.
- Handle unsupported audio.
- Handle playback failure.
8.4 Voice-message safeguards
- Recording must be visibly active.
- Microphone permission must be requested appropriately.
- No covert recording.
- The user must control when recording begins and ends.
- Audio transcription must be distinguishable from the original recording.
- Transcription errors must not be represented as exact speech.
- Deletion and retention rules must cover the audio asset and any generated transcript.
9. Audio and video calls
Module PIK-CHA-MOD-008
Parent feature: PIK-CHA-CAL-001 — Audio and Video Calling.

Purpose: Enable real-time voice and video communication between eligible participants.

Calling is a distinct real-time communication capability, with network, permission, privacy and safety requirements beyond ordinary messaging.
9.1 Call types
- One-to-one audio call.
- One-to-one video call.
- Group audio call, subject to scope approval.
- Group video call, subject to scope approval.
9.2 Call subfeatures
ID	Subfeature	Description
PIK-CHA-CAL-001-SF-001	Call initiation	Start an audio or video call
PIK-CHA-CAL-001-SF-002	Incoming call	Receive call invitation
PIK-CHA-CAL-001-SF-003	Call acceptance	Accept incoming call
PIK-CHA-CAL-001-SF-004	Call rejection	Decline incoming call
PIK-CHA-CAL-001-SF-005	Call termination	End active call
PIK-CHA-CAL-001-SF-006	Microphone control	Mute and unmute
PIK-CHA-CAL-001-SF-007	Camera control	Enable and disable camera
PIK-CHA-CAL-001-SF-008	Camera switching	Switch available cameras
PIK-CHA-CAL-001-SF-009	Audio routing	Select available audio route
PIK-CHA-CAL-001-SF-010	Call quality	Manage and display call quality
PIK-CHA-CAL-001-SF-011	Call history	Display permitted call records
PIK-CHA-CAL-001-SF-012	Call permissions	Enforce calling eligibility and preferences
PIK-CHA-CAL-001-SF-013	Call failure recovery	Handle dropped and failed calls
9.3 Call initiation microfeatures
- Open call control.
- Select audio or video.
- Validate recipient eligibility.
- Check calling preferences.
- Check blocking and restrictions.
- Request microphone permission.
- Request camera permission where required.
- Create call session.
- Send call invitation.
- Display outgoing call state.
- Handle unanswered call.
- Handle rejection.
- Handle unavailable recipient.
- Handle connection failure.
9.4 Incoming call microfeatures
- Receive call invitation.
- Validate invitation.
- Display caller information.
- Display call type.
- Play configured ringtone.
- Display accept action.
- Display decline action.
- Respect do-not-disturb rules.
- Apply call notification preferences.
- Accept call.
- Reject call.
- Handle expired invitation.
- Handle simultaneous calls.
9.5 Active-call microfeatures
- Connect media session.
- Display call duration.
- Display participant information.
- Mute microphone.
- Unmute microphone.
- Enable camera.
- Disable camera.
- Switch camera.
- Select speaker or earpiece.
- Handle Bluetooth audio route.
- Display connection quality.
- Handle network degradation.
- Reconnect where possible.
- End call.
- Release media resources.
- Update call history.
9.6 Call lifecycle
#chatgpt-mermaid-_r_9h0_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9h0_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9h0_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9h0_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h0_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9h0_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9h0_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9h0_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9h0_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9h0_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9h0_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h0_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h0_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9h0_ p{margin:0;}#chatgpt-mermaid-_r_9h0_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h0_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9h0_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9h0_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9h0_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9h0_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9h0_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9h0_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9h0_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h0_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9h0_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9h0_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9h0_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9h0_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9h0_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9h0_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9h0_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h0_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h0_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9h0_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9h0_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9h0_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9h0_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h0_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9h0_ .cluster-label,#chatgpt-mermaid-_r_9h0_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9h0_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9h0_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9h0_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9h0_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h0_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9h0_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9h0_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h0_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9h0_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9h0_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9h0_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9h0_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9h0_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9h0_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9h0_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h0_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9h0_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9h0_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9h0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9h0_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9h0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9h0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h0_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9h0_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h0_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}InitiatingRingingConnectingDeclinedUnansweredActiveFailedReconnectingEndedInvitation sentAcceptedRejectedTimeoutMedia connectedConnection failureNetwork interruptionRecoveredRecovery exhaustedParticipant ends call
9.7 Calling privacy and safety
- Calls must not be recorded by default.
- Recording, if ever introduced, requires separate explicit consent and legal review.
- Camera and microphone indicators must be clear.
- Permission denial must not silently enable capture.
- Users must be able to end a call immediately.
- Blocking must prevent applicable future call invitations.
- Group-call participants must be visible to participants according to the approved design.
- Call history must not expose private content.
- Location must not be shared merely because a call occurs.
9.8 Call dependencies
- Shared Platform: permissions, notifications, session management.
- Pik Trust: abuse controls, block and report.
- Chat: conversation entry point and call events.
- Media infrastructure: real-time audio/video delivery.
- Technical architecture: latency, encryption, network adaptation and provider decisions.
10. Conversation search
Module PIK-CHA-MOD-009
Parent feature: PIK-CHA-SEA-001 — Chat Search.

Purpose: Allow users to locate conversations, messages and eligible shared content.
10.1 Subfeatures
- Search conversation list.
- Search message text.
- Search within a conversation.
- Search by sender, where permitted.
- Search media and files.
- Search shared links.
- Search dates and date ranges.
- Search results.
- Navigate to matching message.
- Clear search history.
10.2 Search microfeatures
- Open search.
- Enter query.
- Select search scope.
- Validate query.
- Retrieve eligible search index.
- Apply conversation access rules.
- Return matching results.
- Display context snippet.
- Display sender.
- Display timestamp.
- Highlight matching content.
- Open original conversation.
- Navigate to message position.
- Handle deleted or unavailable messages.
- Clear query.
- Handle no results.
- Handle search failure.
10.3 Search privacy
- Search results must be restricted to conversations the user can access.
- Deleted or expired content must follow the defined search-index lifecycle.
- Private conversation content must not be exposed through external search.
- Search history retention must be explicitly defined.
- Search results must not create new access to restricted messages.
11. Conversation organisation
Parent feature: PIK-CHA-ORG-001 — Conversation Organisation.
11.1 Subfeatures
- Pin conversation.
- Unpin conversation.
- Archive conversation.
- Unarchive conversation.
- Mute conversation.
- Unmute conversation.
- Mark as unread.
- Mark as read, where supported.
- Manage conversation list.
- Clear conversation view.
- Manage saved messages, if approved.
11.2 Microfeatures
- Open conversation menu.
- Select action.
- Validate permission.
- Apply state change.
- Update conversation list.
- Synchronise state.
- Provide undo where appropriate.
- Display confirmation.
- Handle concurrent state changes.
11.3 Distinctions
- Muting changes notifications, not membership.
- Archiving changes list presentation, not message ownership.
- Marking unread is a user organisation action, not a read receipt.
- Clearing a conversation view is not necessarily permanent deletion.
- Blocking is a Trust action, not an organisation action.
12. Notification controls
Module PIK-CHA-MOD-011
Parent feature: PIK-CHA-NTF-001 — Chat Notifications.

Purpose: Give users control over how Chat communicates incoming activity.
12.1 Subfeatures
- Global chat notification settings.
- Per-conversation notifications.
- Group notification settings.
- Message notification preview.
- Sound and vibration preferences.
- Quiet hours.
- Do-not-disturb integration, where supported.
- Call notifications.
- Notification grouping.
- Notification actions.
- Notification privacy.
12.2 Microfeatures
- Open notification settings.
- Enable or disable chat notifications.
- Configure message alerts.
- Configure group alerts.
- Configure call alerts.
- Configure sounds.
- Configure vibration.
- Configure previews.
- Configure quiet periods.
- Configure per-conversation mute.
- Apply device-level notification permissions.
- Handle revoked notification permission.
- Display notification settings status.
- Restore default preferences.
12.3 Notification privacy
Potential preview choices:
- Show message content.
- Show sender and generic notification.
- Hide sensitive content.
- Disable previews.
The user's device lock-screen configuration and Pik's in-app settings must be treated as separate controls.
12.4 Notification failure cases
- Device permission disabled.
- Push service unavailable.
- Duplicate notification event.
- Stale notification action.
- User has muted conversation.
- User has left group.
- Message has been deleted before display.
- Notification arrives after account restriction.
Notifications must not bypass the underlying conversation permissions.
Part C — Presence, composer, language and AI assistance
13. Presence and availability
Module PIK-CHA-MOD-012
Parent feature: PIK-CHA-PRE-001 — Chat Presence and Availability.

Purpose: Provide optional, user-controlled indicators of availability and recent activity.
13.1 Presence subfeatures
- Online indicator.
- Last-active indicator, if approved.
- Typing indicator.
- Recording indicator.
- Calling indicator.
- Custom availability.
- Presence privacy controls.
- Presence synchronisation.
13.2 Presence microfeatures
- Retrieve permitted presence setting.
- Determine whether the user has enabled visibility.
- Display online state where permitted.
- Display typing state where permitted.
- Display recording state where permitted.
- Display call state where permitted.
- Display custom availability.
- Hide presence from selected audiences where supported.
- Update presence when settings change.
- Expire stale presence state.
- Handle unavailable presence service.
13.3 Presence governance
Presence is an operational indicator, not a psychological measurement.

Pik must not infer:
- That a person is ignoring another person.
- That someone is interested because they are online.
- That someone is unavailable because they are offline.
- That someone is deliberately avoiding a conversation.
- That typing indicates affection or intention.
Users must have clear controls over whether their presence is visible.
14. Drafts and message composition
Module: PIK-CHA-MOD-013

Parent feature: PIK-CHA-DRF-001 — Draft Management.

Purpose: Preserve unfinished messages and support reliable message composition.
14.1 Draft subfeatures
- Create draft.
- Auto-save draft.
- Edit draft.
- Restore draft.
- Delete draft.
- Manage multiple drafts.
- Draft synchronisation.
- Draft conflict handling.
14.2 Draft microfeatures
- Detect composer changes.
- Create draft record.
- Save draft locally where appropriate.
- Save draft remotely where supported.
- Associate draft with conversation.
- Update draft.
- Restore draft on conversation reopen.
- Display draft indicator.
- Delete draft.
- Handle session interruption.
- Reconcile drafts across devices.
- Resolve conflicting edits.
- Apply privacy and retention rules.
14.3 Draft rules
- A draft must never be sent automatically.
- Draft persistence must be transparent.
- A draft must not be visible to other conversation participants.
- Draft deletion must follow documented retention rules.
- Draft synchronisation must not expose private text to unauthorised sessions.
15. Composer and keyboard behaviour
Detailed interaction requirement
The composer is a major interaction surface. It must be specified beyond a simple text box.

Parent feature: PIK-CHA-CMP-001 — Message Composer.
15.1 Composer subfeatures
ID	Subfeature	Description
PIK-CHA-CMP-001-SF-001	Text input	Accept message text
PIK-CHA-CMP-001-SF-002	Multiline input	Support multiple lines
PIK-CHA-CMP-001-SF-003	Keyboard integration	Manage the device keyboard
PIK-CHA-CMP-001-SF-004	Text selection	Select and edit text
PIK-CHA-CMP-001-SF-005	Predictive text	Integrate with permitted keyboard suggestions
PIK-CHA-CMP-001-SF-006	Multilingual typing	Support multiple input languages
PIK-CHA-CMP-001-SF-007	Emoji input	Insert emoji
PIK-CHA-CMP-001-SF-008	Emoji prediction	Support permitted emoji suggestions
PIK-CHA-CMP-001-SF-009	Sticker and GIF entry	Insert supported visual content
PIK-CHA-CMP-001-SF-010	Attachment entry	Open attachment controls
PIK-CHA-CMP-001-SF-011	Send action	Submit the composed message
PIK-CHA-CMP-001-SF-012	Composer expansion	Adapt to content length
PIK-CHA-CMP-001-SF-013	Focus management	Manage keyboard and accessibility focus
PIK-CHA-CMP-001-SF-014	Draft integration	Preserve unfinished input
15.2 Keyboard behaviour
Microfeatures:
- Open keyboard on input focus.
- Close keyboard on approved dismissal.
- Maintain composer visibility when keyboard opens.
- Adjust conversation viewport.
- Preserve scroll position appropriately.
- Maintain cursor position.
- Handle keyboard height changes.
- Handle keyboard switching.
- Support system input methods.
- Support hardware keyboards where applicable.
- Avoid obscuring the send button.
- Restore focus after permitted interaction.
- Handle orientation and layout changes.
15.3 Predictive text
Pik should use operating-system and keyboard capabilities according to the applicable platform privacy model.

Requirements:
- Do not claim that Pik controls all keyboard suggestions.
- Do not transmit keyboard-entered private text to Pik AI merely because predictive text is enabled.
- Do not override user keyboard preferences.
- Do not silently replace user-entered text.
- Preserve user control over suggested completions.
15.4 Multilingual typing
Candidate requirements:
- Unicode text support.
- Multiple writing systems.
- Language switching.
- Script-aware text rendering.
- Right-to-left text support where applicable.
- Mixed-language messages.
- Indic-language typing.
- Telugu, Hindi, Punjabi and other supported-language rendering.
- Language-specific punctuation.
- Emoji and text combinations.
- Correct cursor movement in mixed-script text.
- Accessibility pronunciation support where available.
15.5 Emoji prediction and insertion
Microfeatures:
- Open emoji picker.
- Search emoji.
- Browse emoji categories.
- Insert emoji.
- Recently used emoji.
- Display emoji correctly.
- Handle unsupported glyphs.
- Support emoji sequences and skin-tone variants where supported.
- Respect user preference for emoji suggestions.
15.6 Composer visual and interaction states
State	Behaviour
Empty	No message content
Focused	Ready for input
Typing	Text is being entered
Draft	Unsubmitted content exists
Valid	Eligible to submit
Sending	Submission is in progress
Offline	Submission may be queued
Failed	Submission needs attention
Disabled	User cannot submit
Attachment selected	Attachment is being prepared
Recording	Voice recording is active
15.7 Composer acceptance criteria
- The composer remains accessible when the keyboard opens.
- Multiline text is displayed without unexpected loss.
- Switching languages does not corrupt the draft.
- Emoji insertion does not unexpectedly move or delete text.
- The send control accurately reflects submission eligibility.
- Failed sends preserve recoverable content.
- Keyboard dismissal does not erase drafts.
- Screen-reader users can access all composer actions.
- Composer behaviour remains usable on different screen sizes.
16. Translation and transcription
Module PIK-CHA-MOD-014
Parent feature: PIK-CHA-LNG-001 — Chat Language Assistance.

Purpose: Help users understand and communicate across languages through optional translation and transcription.
16.1 Translation subfeatures
- Translate a message.
- Display original text.
- Display translated text.
- Change target language.
- Switch between original and translated views.
- Retry translation.
- Report translation issue.
- Manage translation preferences.
16.2 Translation microfeatures
- Select message.
- Open translation action.
- Identify source language where supported.
- Select target language.
- Submit translation request.
- Retrieve translation.
- Display translated text.
- Preserve original text.
- Display translation status.
- Handle unsupported language.
- Handle ambiguous language.
- Handle translation failure.
- Allow the user to report an inaccurate translation.
16.3 Translation rules
- Translation must not silently replace the original message.
- The original message must remain accessible.
- Machine translation must be clearly identified.
- Translation uncertainty must be acknowledged where relevant.
- Translation must not be used to infer nationality, ethnicity or religion.
- A translated message must not be treated as an exact record of the sender's intended meaning.
16.4 Transcription subfeatures
- Transcribe voice messages.
- Transcribe call recordings only if a separately approved recording capability exists.
- Display transcript.
- Display transcription status.
- Retry transcription.
- Edit or correct a transcript where supported.
- Remove transcript.
- Manage transcript language.
16.5 Transcription microfeatures
- Select voice message.
- Request transcription.
- Validate user permission.
- Submit audio for approved processing.
- Retrieve transcript.
- Display transcript separately from audio.
- Highlight uncertain or unavailable segments where supported.
- Allow audio playback alongside transcript.
- Handle background noise.
- Handle multiple speakers where supported.
- Handle language mismatch.
- Delete transcript according to policy.
Important: Transcription of a voice message is not permission to conduct covert psychological or emotional analysis of the speaker.
17. Conversation suggestions and chat-topic recommendations
Module PIK-CHA-MOD-015
Parent feature: PIK-CHA-SUG-001 — Conversation Suggestions.

Purpose: Help users discover possible conversation topics without analysing private communication covertly or pressuring participants to interact.

This module preserves the previously discussed Pik concept of suggesting topics using mutual interests and public trends, with privacy safeguards.
17.1 Suggestion categories
- Shared interests.
- Shared activities.
- User-selected topics.
- Public trends.
- Seasonal or festival-related topics.
- Shared plans.
- Community activities.
- Optional conversation prompts.
- User-entered topic requests.
17.2 Subfeatures
ID	Subfeature	Description
PIK-CHA-SUG-001-SF-001	Suggestion entry	Open topic suggestions
PIK-CHA-SUG-001-SF-002	Shared-interest suggestions	Suggest declared mutual interests
PIK-CHA-SUG-001-SF-003	Public-trend suggestions	Suggest relevant public topics
PIK-CHA-SUG-001-SF-004	Activity suggestions	Suggest shared activities
PIK-CHA-SUG-001-SF-005	Prompt library	Provide approved conversation prompts
PIK-CHA-SUG-001-SF-006	Topic personalisation	Apply permitted user preferences
PIK-CHA-SUG-001-SF-007	Suggestion feedback	Allow dismissal and feedback
PIK-CHA-SUG-001-SF-008	Suggestion controls	Manage suggestion availability
17.3 Microfeatures
- Open suggestion panel.
- Retrieve eligible mutual interests.
- Retrieve approved public trends.
- Retrieve user-selected topic preferences.
- Generate or select topic suggestion.
- Explain suggestion source.
- Display suggestion.
- Copy suggestion to composer.
- Edit suggested wording.
- Dismiss suggestion.
- Request another suggestion.
- Disable topic suggestions.
- Record permitted feedback.
- Apply privacy exclusions.
17.4 Example suggestions
- "You both enjoy gaming. Have you played anything interesting recently?"
- "You both selected trekking as an interest. Which places would you like to explore?"
- "There is a public cricket event coming up. Would you like to discuss it?"
- "You both enjoy music. What have you been listening to lately?"
17.5 Strict restrictions
Chat suggestions must not:
- Read private messages covertly to discover conversation weaknesses.
- Analyse message history to infer attraction or disinterest.
- Suggest manipulative messages.
- Generate pressure tactics.
- Encourage repeated messages after a person has declined or stopped responding.
- Present public trends as personal knowledge about another user.
- Expose one participant's private interests without appropriate permission.
17.6 Suggestion sources and priority
Preferred source hierarchy:
1. Shared, explicitly declared interests.
2. User-selected topic preferences.
3. Explicitly shared activity context.
4. Public trends and public events.
5. User-requested general suggestions.
Private conversation analysis is not a default source.
18. Pik AI within Chat
Pik AI is a separate product pillar, but its Chat integration requires explicit feature ownership and permissions.

Integration feature: PIK-CHA-AI-001 — Chat AI Assistance.
18.1 Chat AI subfeatures
- Reply drafting.
- Message rewriting.
- Tone adjustment.
- Grammar assistance.
- Translation assistance.
- Conversation prompt assistance.
- Message summarisation, if separately approved.
- AI transparency and user controls.
18.2 Reply drafting microfeatures
- User opens AI assistance.
- Explain AI assistance purpose.
- User selects relevant context.
- User enters optional instructions.
- Generate draft.
- Display draft.
- Allow editing.
- Regenerate if requested.
- Insert draft into composer.
- Discard draft.
- Return to normal composer.
18.3 AI reply rules
- AI drafts are suggestions, not messages.
- User must review and approve content.
- AI must not autonomously send a reply.
- AI must not impersonate the user without clear user authorship and approval.
- AI must not claim to know the recipient's feelings.
- AI must not manufacture personal experiences.
- AI must not recommend coercive or deceptive communication.
- AI must not use private conversation data for unrelated training.
- Context access must be limited, transparent and controlled.
18.4 AI assistance state model
#chatgpt-mermaid-_r_9h1_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9h1_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9h1_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9h1_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h1_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9h1_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9h1_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9h1_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9h1_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9h1_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h1_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h1_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9h1_ p{margin:0;}#chatgpt-mermaid-_r_9h1_ .label{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ .cluster-label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ .cluster-label span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ .cluster-label span p{background-color:transparent;}#chatgpt-mermaid-_r_9h1_ .label text,#chatgpt-mermaid-_r_9h1_ span{fill:rgb(13, 13, 13);color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ .node rect,#chatgpt-mermaid-_r_9h1_ .node circle,#chatgpt-mermaid-_r_9h1_ .node ellipse,#chatgpt-mermaid-_r_9h1_ .node polygon,#chatgpt-mermaid-_r_9h1_ .node path{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ .rough-node .label text,#chatgpt-mermaid-_r_9h1_ .node .label text,#chatgpt-mermaid-_r_9h1_ .image-shape .label,#chatgpt-mermaid-_r_9h1_ .icon-shape .label{text-anchor:middle;}#chatgpt-mermaid-_r_9h1_ .node .katex path{fill:#000;stroke:#000;stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ .rough-node .label,#chatgpt-mermaid-_r_9h1_ .node .label,#chatgpt-mermaid-_r_9h1_ .image-shape .label,#chatgpt-mermaid-_r_9h1_ .icon-shape .label{text-align:center;}#chatgpt-mermaid-_r_9h1_ .node.clickable{cursor:pointer;}#chatgpt-mermaid-_r_9h1_ .root .anchor path{fill:rgb(143, 143, 143)!important;stroke-width:0;stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h1_ .arrowheadPath{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h1_ .edgePath .path{stroke:rgb(143, 143, 143);stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ .flowchart-link{stroke:rgb(143, 143, 143);fill:none;}#chatgpt-mermaid-_r_9h1_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9h1_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9h1_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9h1_ .labelBkg{background-color:rgba(252, 252, 252, 0.5);}#chatgpt-mermaid-_r_9h1_ .cluster rect{fill:rgb(243, 243, 243);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ .cluster text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ .cluster span{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ div.mermaidTooltip{position:absolute;text-align:center;max-width:200px;padding:2px;font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:12px;background:rgb(243, 243, 243);border:1px solid rgba(0, 0, 0, 0.1);border-radius:2px;pointer-events:none;z-index:100;}#chatgpt-mermaid-_r_9h1_ .flowchartTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h1_ rect.text{fill:none;stroke-width:0;}#chatgpt-mermaid-_r_9h1_ .icon-shape,#chatgpt-mermaid-_r_9h1_ .image-shape{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9h1_ .icon-shape p,#chatgpt-mermaid-_r_9h1_ .image-shape p{background-color:rgb(252, 252, 252);padding:2px;}#chatgpt-mermaid-_r_9h1_ .icon-shape .label rect,#chatgpt-mermaid-_r_9h1_ .image-shape .label rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9h1_ .label-icon{display:inline-block;height:1em;overflow:visible;vertical-align:-0.125em;}#chatgpt-mermaid-_r_9h1_ .node .label-icon path{fill:currentColor;stroke:revert;stroke-width:revert;}#chatgpt-mermaid-_r_9h1_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9h1_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9h1_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9h1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9h1_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9h1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9h1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h1_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9h1_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h1_ .node text{font-size:14px;font-weight:600;letter-spacing:normal;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9h1_ .edgeLabels text{font-size:13px;font-weight:600;letter-spacing:-0.08px;fill:rgb(0, 79, 153);}#chatgpt-mermaid-_r_9h1_ .node tspan[font-weight="normal"],#chatgpt-mermaid-_r_9h1_ .edgeLabels tspan[font-weight="normal"]{font-weight:600;}#chatgpt-mermaid-_r_9h1_ .edgeLabel .label rect{opacity:1;rx:13px;ry:13px;fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ .node rect,#chatgpt-mermaid-_r_9h1_ .node circle,#chatgpt-mermaid-_r_9h1_ .node ellipse,#chatgpt-mermaid-_r_9h1_ .node polygon,#chatgpt-mermaid-_r_9h1_ .node path{fill:rgb(229, 243, 255);stroke:rgba(0, 0, 0, 0.1);stroke-width:1px;}#chatgpt-mermaid-_r_9h1_ .node rect{rx:16px;ry:16px;}#chatgpt-mermaid-_r_9h1_ .mermaid-decision .label-container{fill:rgb(245, 250, 255);stroke:rgb(206, 219, 229);stroke-dasharray:2,2;}#chatgpt-mermaid-_r_9h1_ .edgePaths .flowchart-link{stroke:rgb(143, 143, 143);stroke-width:1px;stroke-linecap:round;stroke-linejoin:round;}#chatgpt-mermaid-_r_9h1_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h1_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}User opens AI assistanceExplain capability and contextUser selects contextUser provides instructionGenerate draftDisplay draftUser decisionModify draftInsert into composerReturn to normal composerUser reviews and sendsmanuallyEditInsertRegenerateDiscard
Part D — Interactive communication and personalisation
19. Chat games
Module PIK-CHA-MOD-016
Parent feature: PIK-CHA-GAM-001 — Chat Games.

Purpose: Allow conversation participants to play lightweight, optional games within Chat.

Chat games are an engagement and shared-experience capability, not a requirement for maintaining a connection.
19.1 Candidate game categories
- Trivia.
- Word games.
- Guessing games.
- Question games.
- Memory games.
- Collaborative challenges.
- Casual turn-based games.
- Interest-based games.
These are candidate categories; the actual game catalogue requires a separate feature inventory and safety review.
19.2 Subfeatures
- Open game catalogue.
- Select game.
- Invite participant.
- Accept or decline invitation.
- Start session.
- Manage turns.
- Submit game action.
- Display game state.
- Complete session.
- Restart or exit.
- Manage game notifications.
19.3 Microfeatures
- Display available games.
- Display game description.
- Display participation requirements.
- Select game.
- Create game session.
- Invite participant.
- Deliver invitation.
- Accept invitation.
- Decline invitation.
- Initialise session.
- Display game instructions.
- Receive participant action.
- Validate action.
- Update game state.
- Synchronise state.
- Display result.
- End session.
- Handle disconnect.
- Resume eligible session.
- Handle invalid or duplicate action.
19.4 Game lifecycle
#chatgpt-mermaid-_r_9h2_{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;fill:rgb(13, 13, 13);}@keyframes edge-animation-frame{from{stroke-dashoffset:0;}}@keyframes dash{to{stroke-dashoffset:0;}}#chatgpt-mermaid-_r_9h2_ .edge-animation-slow{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 50s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9h2_ .edge-animation-fast{stroke-dasharray:9,5!important;stroke-dashoffset:900;animation:dash 20s linear infinite;stroke-linecap:round;}#chatgpt-mermaid-_r_9h2_ .error-icon{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h2_ .error-text{fill:rgb(13, 13, 13);stroke:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ .edge-thickness-normal{stroke-width:1px;}#chatgpt-mermaid-_r_9h2_ .edge-thickness-thick{stroke-width:3.5px;}#chatgpt-mermaid-_r_9h2_ .edge-pattern-solid{stroke-dasharray:0;}#chatgpt-mermaid-_r_9h2_ .edge-thickness-invisible{stroke-width:0;fill:none;}#chatgpt-mermaid-_r_9h2_ .edge-pattern-dashed{stroke-dasharray:3;}#chatgpt-mermaid-_r_9h2_ .edge-pattern-dotted{stroke-dasharray:2;}#chatgpt-mermaid-_r_9h2_ .marker{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h2_ .marker.cross{stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h2_ svg{font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";font-size:16px;}#chatgpt-mermaid-_r_9h2_ p{margin:0;}#chatgpt-mermaid-_r_9h2_ defs [id$="-barbEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h2_ g.stateGroup text{fill:rgb(83, 154, 248);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9h2_ g.stateGroup text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9h2_ g.stateGroup .state-title{font-weight:bolder;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ g.stateGroup rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9h2_ g.stateGroup line{stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9h2_ .transition{stroke:rgb(143, 143, 143);stroke-width:1;fill:none;}#chatgpt-mermaid-_r_9h2_ .stateGroup .composit{fill:transparent;border-bottom:1px;}#chatgpt-mermaid-_r_9h2_ .stateGroup .alt-composit{fill:#e0e0e0;border-bottom:1px;}#chatgpt-mermaid-_r_9h2_ .state-note{stroke:rgb(107, 198, 127);fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h2_ .state-note text{fill:rgb(13, 13, 13);stroke:none;font-size:10px;}#chatgpt-mermaid-_r_9h2_ .stateLabel .box{stroke:none;stroke-width:0;fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9h2_ .edgeLabel .label rect{fill:rgb(222, 234, 251);opacity:0.5;}#chatgpt-mermaid-_r_9h2_ .edgeLabel{background-color:rgb(252, 252, 252);text-align:center;}#chatgpt-mermaid-_r_9h2_ .edgeLabel p{background-color:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9h2_ .edgeLabel rect{opacity:0.5;background-color:rgb(252, 252, 252);fill:rgb(252, 252, 252);}#chatgpt-mermaid-_r_9h2_ .edgeLabel .label text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ .label div .edgeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ .stateLabel text{fill:rgb(13, 13, 13);font-size:10px;font-weight:bold;}#chatgpt-mermaid-_r_9h2_ .node circle.state-start{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h2_ .node .fork-join{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h2_ .node circle.state-end{fill:rgb(83, 154, 248);stroke:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9h2_ .end-state-inner{fill:transparent;stroke-width:1.5;}#chatgpt-mermaid-_r_9h2_ .node rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9h2_ .node polygon{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9h2_ [id$="-barbEnd"]{fill:rgb(143, 143, 143);}#chatgpt-mermaid-_r_9h2_ .statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:rgb(83, 154, 248);stroke-width:1px;}#chatgpt-mermaid-_r_9h2_ .cluster-label,#chatgpt-mermaid-_r_9h2_ .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ .statediagram-cluster rect.outer{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9h2_ .statediagram-state .divider{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9h2_ .statediagram-state .title-state{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9h2_ .statediagram-cluster.statediagram-cluster .inner{fill:transparent;}#chatgpt-mermaid-_r_9h2_ .statediagram-cluster.statediagram-cluster-alt .inner{fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h2_ .statediagram-cluster .inner{rx:0;ry:0;}#chatgpt-mermaid-_r_9h2_ .statediagram-state rect.basic{rx:5px;ry:5px;}#chatgpt-mermaid-_r_9h2_ .statediagram-state rect.divider{stroke-dasharray:10,10;fill:rgb(243, 243, 243);}#chatgpt-mermaid-_r_9h2_ .note-edge{stroke-dasharray:5;}#chatgpt-mermaid-_r_9h2_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9h2_ .statediagram-note rect{fill:rgb(243, 243, 243);stroke:rgb(107, 198, 127);stroke-width:1px;rx:0;ry:0;}#chatgpt-mermaid-_r_9h2_ .statediagram-note text{fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ .statediagram-note .nodeLabel{color:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ .statediagram .edgeLabel{color:red;}#chatgpt-mermaid-_r_9h2_ [id$="-dependencyStart"],#chatgpt-mermaid-_r_9h2_ [id$="-dependencyEnd"]{fill:rgb(143, 143, 143);stroke:rgb(143, 143, 143);stroke-width:1;}#chatgpt-mermaid-_r_9h2_ .statediagramTitleText{text-anchor:middle;font-size:18px;fill:rgb(13, 13, 13);}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].statediagram-cluster rect{fill:rgb(222, 234, 251);stroke:url(#chatgpt-mermaid-_r_9h2_-gradient);stroke-width:1;}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].statediagram-cluster rect.outer{rx:5px;ry:5px;filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h2_ .node .neo-node{stroke:rgb(83, 154, 248);}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].node rect,#chatgpt-mermaid-_r_9h2_ [data-look="neo"].cluster rect,#chatgpt-mermaid-_r_9h2_ [data-look="neo"].node polygon{stroke:url(#chatgpt-mermaid-_r_9h2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].swimlane.cluster rect{filter:none;}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].node path{stroke:url(#chatgpt-mermaid-_r_9h2_-gradient);stroke-width:1px;}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].node .outer-path{filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].node .neo-line path{stroke:rgb(83, 154, 248);filter:none;}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].node circle{stroke:url(#chatgpt-mermaid-_r_9h2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].node circle .state-start{fill:#000000;}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].icon-shape .icon{fill:url(#chatgpt-mermaid-_r_9h2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h2_ [data-look="neo"].icon-shape .icon-neo path{stroke:url(#chatgpt-mermaid-_r_9h2_-gradient);filter:drop-shadow( 1px 2px 2px rgba(185,185,185,1));}#chatgpt-mermaid-_r_9h2_ :root{--mermaid-font-family:-apple-system-body,ui-sans-serif,-apple-system,system-ui,"Segoe UI",Helvetica,"Apple Color Emoji",Arial,sans-serif,"Segoe UI Emoji","Segoe UI Symbol";}AvailableInvitedAcceptedDeclinedReadyActivePausedCompletedCancelledInvite participantInvitation acceptedInvitation declinedStart gameParticipant disconnectsResumeGame finishedGame cancelled
19.5 Game safeguards
- Participation must be optional.
- No forced invitations.
- No punitive streaks or artificial urgency.
- No gambling or wagering functionality by default.
- No paid competitive advantage hidden inside social interaction.
- Game activity must not be treated as evidence of relationship quality.
- Users must be able to leave a game.
20. Shared canvases
Module PIK-CHA-MOD-017
Parent feature: PIK-CHA-CAN-001 — Shared Conversation Canvas.

Purpose: Provide a collaborative space for participants to create or organise selected content together.
20.1 Candidate use cases
- Shared idea board.
- Collaborative drawing.
- Trip planning notes.
- Shared activity list.
- Movie or music list.
- Bucket-list planning.
- Collaborative question board.
- Shared creative notes.
The feature should remain lightweight unless research justifies a more advanced collaborative workspace.
20.2 Subfeatures
- Create canvas.
- Select canvas type.
- Invite participants.
- Edit shared content.
- Add text.
- Add supported media.
- Add list items.
- Organise content.
- View collaboration updates.
- Manage permissions.
- Archive canvas.
- Delete canvas.
20.3 Microfeatures
- Open canvas creation.
- Select template.
- Enter title.
- Configure access.
- Create canvas.
- Add participant.
- Validate participant access.
- Add text item.
- Add list item.
- Add supported media.
- Edit item.
- Delete item.
- Reorder items.
- Save changes.
- Synchronise changes.
- Display collaboration status.
- Handle simultaneous edits.
- Handle connection interruption.
- Archive or delete canvas.
20.4 Canvas permission model
Potential permissions:
- View.
- Add.
- Edit own content.
- Edit shared content.
- Delete own content.
- Manage participants.
- Archive.
- Delete canvas.
The final permission model must distinguish ownership of the canvas from ownership of individual contributions.
20.5 Collaboration conflict cases
- Two participants edit the same item.
- Participant loses access during editing.
- Canvas is deleted while open.
- Network interruption causes unsaved edits.
- Duplicate item submission.
- A participant removes an item created by another person.
- An ended connection affects canvas access.
The system must preserve recoverable work and apply clear conflict-resolution rules.
21. Chat memories
Module PIK-CHA-MOD-018
Parent feature: PIK-CHA-MEM-001 — Chat Memories.

Purpose: Allow users to save selected messages or content from conversations for future reference.

This is distinct from the shared memories feature in the Connection Portal. Chat Memories is message-context oriented; Connection Portal memories represent selected shared experiences.
21.1 Subfeatures
- Save message.
- Unsave message.
- Save attachment reference.
- Save shared link.
- Organise saved content.
- Search saved content.
- View original context.
- Manage saved-content permissions.
- Delete saved item.
21.2 Microfeatures
- Open message action menu.
- Select save.
- Create saved-item reference.
- Associate saved item with original conversation.
- Display saved confirmation.
- Open saved items.
- Search saved items.
- Navigate to original message where accessible.
- Remove saved item.
- Handle deleted original message.
- Handle unavailable attachment.
- Apply account deletion rules.
21.3 Memory boundaries
- Saving a message does not grant permission to publish it.
- Saving a message does not override the sender's applicable privacy rights.
- A saved item must not grant access to an otherwise restricted conversation.
- Deleting a message and deleting a saved reference are distinct operations.
- Users must understand whether a saved item stores a copy or a reference.
22. Themes and conversation personalisation
Module PIK-CHA-MOD-019
Parent feature: PIK-CHA-THE-001 — Chat Themes and Personalisation.

Purpose: Let users customise the visual presentation of conversations.
22.1 Subfeatures
- Default Chat theme.
- Individual conversation theme.
- Background selection.
- Bubble appearance.
- Accent selection.
- Theme preview.
- Theme reset.
- Theme synchronisation.
- Accessibility contrast settings.
22.2 Microfeatures
- Open theme settings.
- Display approved themes.
- Select theme.
- Preview theme.
- Apply theme.
- Reset theme.
- Apply per-conversation setting.
- Synchronise permitted preferences.
- Handle unsupported theme assets.
- Respect device accessibility settings.
22.3 Theme rules
- Personal appearance settings must not change message meaning.
- Themes must maintain readable contrast.
- Important system states must remain distinguishable.
- Themes must not conceal safety or permission indicators.
- Theme choices must not affect another participant's private display settings unless the design explicitly supports a shared theme and both participants agree.
Part E — Safety, reliability and universal interactions
23. Safety and privacy controls in Chat
Trust-critical module
Module: PIK-CHA-MOD-020

Parent feature: PIK-CHA-SAF-001 — Chat Safety and Privacy.

Primary owner: Pik Trust.
23.1 Subfeatures
ID	Subfeature	Description
PIK-CHA-SAF-001-SF-001	Block user	Prevent applicable interaction
PIK-CHA-SAF-001-SF-002	Report conversation	Report relevant conduct
PIK-CHA-SAF-001-SF-003	Report message	Report a specific message
PIK-CHA-SAF-001-SF-004	Restrict interaction	Apply defined interaction restrictions
PIK-CHA-SAF-001-SF-005	Unknown sender controls	Manage message requests where supported
PIK-CHA-SAF-001-SF-006	Privacy controls	Control visibility and communication
PIK-CHA-SAF-001-SF-007	Safety notices	Display relevant safety information
PIK-CHA-SAF-001-SF-008	Moderation handoff	Route eligible reports to Trust
PIK-CHA-SAF-001-SF-009	Appeal and review	Support applicable review processes
23.2 Block microfeatures
- Open participant controls.
- Select block.
- Explain consequences.
- Confirm action.
- Validate user authority.
- Apply block state.
- Prevent applicable future messages.
- Apply call restrictions.
- Apply group and discovery restrictions as specified.
- Update relevant UI.
- Record eligible audit event.
- Allow user to unblock where permitted.
Blocking must be distinct from muting, archiving and ending a connection.
23.3 Reporting microfeatures
- Open report action.
- Select report category.
- Identify relevant message or participant.
- Collect optional explanation.
- Attach eligible supporting context.
- Display reporting explanation.
- Submit report.
- Confirm submission.
- Route to Pik Trust.
- Prevent duplicate accidental submission.
- Provide status information where appropriate.
- Apply evidence retention rules.
23.4 Safety boundaries
- Reporting must not require a user to continue engaging with the reported participant.
- The user must not be required to confront the reported participant.
- Reported users must not receive unnecessary reporter-identifying information.
- Moderation evidence access must be restricted.
- Safety actions must be auditable.
- Blocking must not be presented as an emotional judgement or relationship status.
- Automated systems must not make unsupported accusations.
24. Offline queues, retries and reliability
Module PIK-CHA-MOD-021
Parent feature: PIK-CHA-OFF-001 — Offline Messaging and Recovery.

Purpose: Keep Chat usable during temporary network interruptions and recover safely when connectivity returns.
24.1 Subfeatures
- Network-state detection.
- Offline message queue.
- Pending message presentation.
- Retry management.
- Upload recovery.
- Delivery reconciliation.
- Session recovery.
- Message deduplication.
- Conflict resolution.
- Synchronisation recovery.
24.2 Offline microfeatures
- Detect connectivity loss.
- Display offline state.
- Determine whether message can be queued.
- Validate local message.
- Create pending local record.
- Display queued state.
- Preserve message order.
- Detect network restoration.
- Resume eligible submissions.
- Apply retry policy.
- Receive server acknowledgement.
- Reconcile authoritative state.
- Remove duplicate local entries.
- Handle permanently failed messages.
- Allow user-initiated retry.
- Preserve recoverable drafts.
24.3 Retry categories
Operation	Retry treatment
Text message submission	Retry safely with duplicate prevention
Image upload	Resume or restart according to upload protocol
Video upload	Resume where supported
Document upload	Retry with integrity validation
Voice upload	Resume or restart under defined rules
Read receipt	Reconcile based on event and privacy policy
Typing indicator	Expire rather than replay stale state
Call invitation	Do not replay after expiry
Theme update	Retry idempotently
Conversation metadata update	Reconcile with authoritative state
24.4 Reliability requirements
- Retries must not create duplicate messages.
- Stale typing indicators must expire.
- Expired call invitations must not reappear.
- Message ordering must remain consistent.
- Failed attachments must not be displayed as successfully sent.
- The interface must distinguish queued, sent, delivered and failed states.
- The user must be able to recover unsent text where possible.
- Synchronisation must not bypass current permissions.
25. Accessibility and universal interactions
Module PIK-CHA-MOD-022
Parent feature: PIK-CHA-ACC-001 — Chat Accessibility.

Purpose: Ensure Chat is usable across devices, abilities, input methods, languages and accessibility preferences.
25.1 Accessibility subfeatures
- Screen-reader support.
- Keyboard navigation.
- Focus management.
- Text scaling.
- Contrast support.
- Motion reduction.
- Caption and transcript access.
- Accessible audio controls.
- Accessible media descriptions.
- Touch-target sizing.
- Haptic controls.
- Error announcements.
- Accessible notifications.
25.2 Universal microfeatures
Category	Required behaviour
Loading	Display loading feedback
Empty	Explain unavailable or absent content
Error	Identify recoverable errors
Retry	Offer retry where safe
Success	Confirm successful actions
Pending	Display unconfirmed state
Disabled	Explain unavailable actions where appropriate
Offline	Display network state
Confirmation	Confirm consequential actions
Undo	Offer reversal where supported
Haptics	Use appropriate, configurable feedback
Gestures	Provide accessible alternatives
Focus	Maintain logical focus
Screen reader	Announce state changes meaningfully
Text scaling	Avoid clipping or inaccessible controls
25.3 Specific Chat accessibility requirements
- Screen readers must distinguish sender, message content and timestamp.
- New-message announcements must be configurable and not excessively disruptive.
- Voice messages must have accessible controls.
- Video content should support captions where available.
- Call controls must be accessible.
- Reaction selection must be accessible without gestures alone.
- Message status must not depend solely on colour.
- Error states must be announced.
- The composer must support external keyboards where applicable.
- Multilingual text must render and be navigable correctly.
- Motion and animation must respect user settings.
Part F — Data, permissions and system responsibilities
26. Logical data entity catalogue
The following catalogue describes the information Chat needs conceptually. It does not prescribe the final database schema.
26.1 Core conversation entities
Entity ID	Entity	Purpose
PIK-DAT-CHA-001	Conversation	Conversation identity and metadata
PIK-DAT-CHA-002	ConversationParticipant	Participant membership
PIK-DAT-CHA-003	ConversationRole	Group permissions
PIK-DAT-CHA-004	ConversationSetting	User-specific conversation preferences
PIK-DAT-CHA-005	ConversationInvitation	Group or conversation invitations
PIK-DAT-CHA-006	ConversationEvent	Membership and conversation-state events
26.2 Message entities
Entity ID	Entity	Purpose
PIK-DAT-CHA-007	Message	Message identity and core content reference
PIK-DAT-CHA-008	MessageContent	Text or structured content
PIK-DAT-CHA-009	MessageStatus	Submission and delivery state
PIK-DAT-CHA-010	MessageReceipt	Eligible delivery or read receipt
PIK-DAT-CHA-011	MessageReply	Reply relationship
PIK-DAT-CHA-012	MessageEdit	Permitted edit information
PIK-DAT-CHA-013	MessageDeletion	Deletion state and scope
PIK-DAT-CHA-014	MessageForward	Forwarding relationship
PIK-DAT-CHA-015	MessageReaction	Reaction data
PIK-DAT-CHA-016	MessageDraft	Unsubmitted message content
PIK-DAT-CHA-017	SavedMessage	User's saved message reference
26.3 Media entities
Entity ID	Entity	Purpose
PIK-DAT-CHA-018	MediaAttachment	Attachment metadata
PIK-DAT-CHA-019	MediaUpload	Upload state
PIK-DAT-CHA-020	MediaAccess	Attachment access permissions
PIK-DAT-CHA-021	VoiceMessage	Voice-message metadata
PIK-DAT-CHA-022	MediaTranscription	Generated transcript
PIK-DAT-CHA-023	MessageTranslation	Translation result and language information
26.4 Calling entities
Entity ID	Entity	Purpose
PIK-DAT-CHA-024	CallSession	Call identity and state
PIK-DAT-CHA-025	CallParticipant	Call participant records
PIK-DAT-CHA-026	CallEvent	Call lifecycle events
PIK-DAT-CHA-027	CallPreference	User call settings
26.5 Interactive and collaborative entities
Entity ID	Entity	Purpose
PIK-DAT-CHA-028	ChatGameSession	Game session
PIK-DAT-CHA-029	ChatGameParticipant	Game participant
PIK-DAT-CHA-030	SharedCanvas	Canvas identity and settings
PIK-DAT-CHA-031	CanvasItem	Collaborative content item
PIK-DAT-CHA-032	CanvasPermission	Canvas access permissions
PIK-DAT-CHA-033	ChatMemory	Saved chat memory
PIK-DAT-CHA-034	ConversationTheme	User-specific theme settings
26.6 Preference and reliability entities
Entity ID	Entity	Purpose
PIK-DAT-CHA-035	NotificationPreference	Chat notification settings
PIK-DAT-CHA-036	PresencePreference	Presence visibility settings
PIK-DAT-CHA-037	ChatPrivacySetting	Communication privacy preferences
PIK-DAT-CHA-038	OfflineQueueItem	Pending offline operation
PIK-DAT-CHA-039	SynchronisationCheckpoint	Recovery and synchronisation state
PIK-DAT-CHA-040	ChatSafetyReportReference	Reference to Trust report
PIK-DAT-CHA-041	ChatAuditEvent	Important permitted state changes
26.7 Data sensitivity classification
Data	Proposed classification	Main consideration
Conversation membership	Personal	Access restrictions
Message content	Highly sensitive personal communication	Confidentiality and retention
Voice messages	Highly sensitive personal communication	Audio privacy
Video-call data	Highly sensitive	Camera and microphone permissions
Message reactions	Personal	Avoid emotional inference
Read receipts	Personal	User-controlled visibility
Drafts	Highly sensitive	Never expose to other participants
Attachments	Depends on content	Access and malware protection
Transcripts	Highly sensitive	Accuracy and retention
Translations	Highly sensitive	Preserve original content
Presence	Personal	User control
Saved messages	Personal	Access to original context
Shared canvas	Personal or collaborative	Contribution ownership
Game state	Personal interaction data	Limited retention
Notification previews	Potentially sensitive	Device privacy
27. Permission and access-control matrix
27.1 Conversation-level permissions
Action	One-to-one	Group	Key condition
Open conversation	Eligible participant	Current eligible member	Membership and restrictions
Send message	Eligible participant	Permitted member	Messaging permission
Send media	Eligible participant	Permitted member	Attachment policy
Edit own message	Message owner	Message owner	Edit policy
Delete own message	Message owner	Message owner	Deletion policy
Forward message	Where permitted	Where permitted	Content restrictions
React to message	Eligible participant	Eligible member	Conversation access
View message history	Eligible participant	Eligible member	History-access policy
Invite participant	Not normally applicable	Authorised member or admin	Invitation policy
Remove participant	Not normally applicable	Authorised admin	Group role
Change group settings	Not normally applicable	Authorised admin	Group permission
Report content	Eligible viewer	Eligible member	Trust policy
Block participant	User action	User action	Trust enforcement
27.2 Media permissions
- Permission to view an attachment must be derived from conversation access and attachment policy.
- Permission to download must be defined separately if necessary.
- A participant's access to a conversation must not automatically grant access to expired or deleted media.
- Media sharing must respect applicable content and privacy restrictions.
- Local media access must follow device permissions.
27.3 AI permissions
Before Chat AI processes conversation context:
1. The user must initiate the relevant assistance.
2. The system must explain the context being used.
3. The user must be able to select or limit context where appropriate.
4. The processing purpose must be defined.
5. The system must enforce applicable retention and privacy rules.
6. The generated content must be presented as a draft.
7. Sending remains under user control.
28. Logical system functions and event catalogue
28.1 Shared system functions
Function ID	System function	Primary responsibility
PIK-CHA-SYS-001	Conversation authorisation	Validate conversation access
PIK-CHA-SYS-002	Message validation	Validate message submission
PIK-CHA-SYS-003	Message identity	Generate stable message identity
PIK-CHA-SYS-004	Message submission	Submit message
PIK-CHA-SYS-005	Delivery acknowledgement	Record confirmed delivery state
PIK-CHA-SYS-006	Receipt processing	Process eligible receipts
PIK-CHA-SYS-007	Message ordering	Maintain consistent ordering
PIK-CHA-SYS-008	Message synchronisation	Reconcile sessions
PIK-CHA-SYS-009	Attachment validation	Validate media and files
PIK-CHA-SYS-010	Upload management	Manage media upload
PIK-CHA-SYS-011	Offline queue management	Store eligible pending operations
PIK-CHA-SYS-012	Retry management	Retry safe operations
PIK-CHA-SYS-013	Notification eligibility	Determine eligible notifications
PIK-CHA-SYS-014	Search retrieval	Retrieve eligible search results
PIK-CHA-SYS-015	Permission evaluation	Enforce user and conversation permissions
PIK-CHA-SYS-016	Group membership validation	Validate group participation
PIK-CHA-SYS-017	Call-session management	Manage call lifecycle
PIK-CHA-SYS-018	Media-session management	Manage call media sessions
PIK-CHA-SYS-019	Translation request management	Handle translation requests
PIK-CHA-SYS-020	Transcription request management	Handle transcription requests
PIK-CHA-SYS-021	Draft persistence	Save eligible drafts
PIK-CHA-SYS-022	Safety report routing	Route reports to Pik Trust
PIK-CHA-SYS-023	AI assistance orchestration	Handle user-initiated AI assistance
PIK-CHA-SYS-024	Audit event processing	Record defined system actions
28.2 Candidate events
Event ID	Event	Trigger
PIK-CHA-EVT-001	ConversationCreated	Conversation created
PIK-CHA-EVT-002	ParticipantInvited	Invitation sent
PIK-CHA-EVT-003	ParticipantJoined	Participant joins
PIK-CHA-EVT-004	ParticipantLeft	Participant leaves
PIK-CHA-EVT-005	MessageSubmitted	Message submitted
PIK-CHA-EVT-006	MessageSent	Submission confirmed
PIK-CHA-EVT-007	MessageDelivered	Delivery confirmed
PIK-CHA-EVT-008	MessageRead	Eligible read event received
PIK-CHA-EVT-009	MessageEdited	Message edited
PIK-CHA-EVT-010	MessageDeleted	Message deletion applied
PIK-CHA-EVT-011	MessageReacted	Reaction submitted
PIK-CHA-EVT-012	AttachmentUploaded	Attachment upload completed
PIK-CHA-EVT-013	VoiceMessageSubmitted	Voice message submitted
PIK-CHA-EVT-014	CallInitiated	Call initiated
PIK-CHA-EVT-015	CallAccepted	Call accepted
PIK-CHA-EVT-016	CallEnded	Call ended
PIK-CHA-EVT-017	ConversationMuted	Conversation muted
PIK-CHA-EVT-018	ConversationArchived	Conversation archived
PIK-CHA-EVT-019	TranslationRequested	Translation requested
PIK-CHA-EVT-020	TranscriptionRequested	Transcription requested
PIK-CHA-EVT-021	DraftSaved	Draft saved
PIK-CHA-EVT-022	ChatSafetyReportSubmitted	Report submitted
PIK-CHA-EVT-023	GameSessionStarted	Game started
PIK-CHA-EVT-024	CanvasUpdated	Shared canvas updated
Events are proposed logical contracts. The final event architecture, delivery guarantees and schemas belong in the technical design stage.
29. Chat workflow catalogue
The following workflows should receive their own detailed specifications later.
Workflow ID	Workflow	Main stages
PIK-CHA-WF-001	Start one-to-one conversation	Select person → validate → open
PIK-CHA-WF-002	Send text message	Compose → validate → submit → reconcile
PIK-CHA-WF-003	Receive message	Receive event → validate → display
PIK-CHA-WF-004	Edit message	Select → edit → submit → synchronise
PIK-CHA-WF-005	Delete message	Select → confirm → apply scope → synchronise
PIK-CHA-WF-006	Reply to message	Select → reference → compose → send
PIK-CHA-WF-007	React to message	Select → react → synchronise
PIK-CHA-WF-008	Forward message	Select → destination → preview → submit
PIK-CHA-WF-009	Send attachment	Select → validate → upload → submit
PIK-CHA-WF-010	Record voice message	Permission → record → preview → send
PIK-CHA-WF-011	Start audio call	Validate → invite → accept → connect
PIK-CHA-WF-012	Start video call	Permissions → invite → connect → manage
PIK-CHA-WF-013	Search messages	Query → retrieve → filter → navigate
PIK-CHA-WF-014	Manage notifications	Settings → configure → apply
PIK-CHA-WF-015	Save draft	Compose → persist → restore
PIK-CHA-WF-016	Translate message	Select → choose language → translate
PIK-CHA-WF-017	Transcribe voice message	Select → request → retrieve → display
PIK-CHA-WF-018	Generate conversation suggestion	Select source → generate → review → insert
PIK-CHA-WF-019	Play chat game	Select → invite → accept → play
PIK-CHA-WF-020	Collaborate on canvas	Create → invite → edit → synchronise
PIK-CHA-WF-021	Save chat memory	Select → save → organise
PIK-CHA-WF-022	Report chat content	Select → report → route to Trust
PIK-CHA-WF-023	Block participant	Select → confirm → enforce
PIK-CHA-WF-024	Recover offline messages	Queue → reconnect → retry → reconcile
30. Cross-pillar dependency matrix
Chat capability	Primary dependencies	Supporting pillar
One-to-one messaging	Account, connection permissions	Connect / Shared Platform
Group messaging	Membership and role management	Shared Platform / Pik Trust
Message delivery	Synchronisation and notification infrastructure	Shared Platform
Read receipts	Privacy preferences	Pik Trust
Replies and reactions	Message identity and event processing	Shared Platform
Editing and deletion	Retention and access policies	Pik Trust
Forwarding	Content permissions	Pik Trust
Media and attachments	Storage, upload and scanning	Shared Platform / Pik Trust
Voice messages	Microphone permissions and media delivery	Shared Platform
Audio/video calls	Real-time media infrastructure	Shared Platform
Search	Search infrastructure and permissions	Shared Platform
Notification controls	Notification service	Shared Platform
Presence	Privacy and session management	Shared Platform / Pik Trust
Translation	Language services	Pik AI
Transcription	Speech processing	Pik AI
Conversation suggestions	Shared interests and public trends	Discover / Pik Pulse
Reply assistance	User-authorised context	Pik AI
Chat games	Shared session state	Shared Platform
Shared canvases	Collaboration and access control	Shared Platform
Chat memories	Retention and media references	Shared Platform
Block and report	Trust enforcement and moderation	Pik Trust
Chat activity links	Activity and place data	Explore
Shared community chat	Group and community membership	Social
Shared personal goals	Goal and commitment data	Grow
30.1 Important integration boundaries
Connect
- Determines whether participants are permitted to interact.
- Owns connection status and mutual connection context.
- Does not own message delivery.
Chat
- Owns conversation and message lifecycles.
- Does not independently decide relationship status.
Pik Trust
- Owns moderation, blocking policy and safety restrictions.
- Chat enforces the resulting permissions.
Pik AI
- Provides optional user-initiated assistance.
- Does not independently author or send messages.
Pik Pulse
- May provide approved public-topic suggestions.
- Must not use private conversation content as an unrestricted recommendation source.
Shared Platform

- Provides identity, notifications, storage, localisation, permissions and infrastructure services.
31. Edge-case and failure catalogue
31.1 Messaging and synchronisation
ID	Scenario	Required response
PIK-CHA-EDGE-001	User sends while offline	Queue eligible message
PIK-CHA-EDGE-002	User taps send repeatedly	Prevent duplicate messages
PIK-CHA-EDGE-003	Message submission times out	Reconcile before retry
PIK-CHA-EDGE-004	Message delivered after session closes	Synchronise on next access
PIK-CHA-EDGE-005	Events arrive out of order	Apply authoritative ordering
PIK-CHA-EDGE-006	Draft conflicts across devices	Apply defined conflict resolution
PIK-CHA-EDGE-007	User loses conversation permission	Prevent further access
PIK-CHA-EDGE-008	Recipient account is restricted	Apply Trust rules
PIK-CHA-EDGE-009	Message is edited concurrently	Resolve against authoritative state
PIK-CHA-EDGE-010	Message deleted before read event arrives	Apply deletion and receipt policy
31.2 Media and calls
ID	Scenario	Required response
PIK-CHA-EDGE-011	Attachment upload interrupted	Recover or retry
PIK-CHA-EDGE-012	File is unsupported	Reject safely
PIK-CHA-EDGE-013	Media reference expires	Display unavailable state
PIK-CHA-EDGE-014	Microphone permission denied	Explain and provide alternative
PIK-CHA-EDGE-015	Camera permission denied	Allow audio-only path where possible
PIK-CHA-EDGE-016	Call invitation expires	Mark unavailable
PIK-CHA-EDGE-017	Call drops	Attempt eligible reconnection
PIK-CHA-EDGE-018	User receives simultaneous calls	Apply call-conflict policy
PIK-CHA-EDGE-019	Voice recording interrupted	Preserve or discard according to user choice
PIK-CHA-EDGE-020	Audio transcription unavailable	Preserve original audio and explain
31.3 Groups and interactions
ID	Scenario	Required response
PIK-CHA-EDGE-021	Group owner leaves	Apply ownership-transfer policy
PIK-CHA-EDGE-022	Participant removed during send	Enforce current membership
PIK-CHA-EDGE-023	Group closes while open	Prevent further submissions
PIK-CHA-EDGE-024	Two admins modify roles	Reconcile permissions
PIK-CHA-EDGE-025	Original message is deleted after reply	Preserve safe reply context
PIK-CHA-EDGE-026	Forwarded attachment becomes unavailable	Display failure state
PIK-CHA-EDGE-027	Reaction is submitted twice	Avoid unintended duplicates
PIK-CHA-EDGE-028	User blocks a group participant	Apply approved group interaction rules
31.4 Privacy, AI and safety
ID	Scenario	Required response
PIK-CHA-EDGE-029	User disables read receipts	Do not expose new read state
PIK-CHA-EDGE-030	User hides presence	Respect visibility setting
PIK-CHA-EDGE-031	User reports a message	Route report securely
PIK-CHA-EDGE-032	AI assistance service fails	Preserve original composer content
PIK-CHA-EDGE-033	AI draft is inaccurate	Allow edit or discard
PIK-CHA-EDGE-034	Translation is uncertain	Preserve original and explain
PIK-CHA-EDGE-035	User requests AI with no context permission	Ask for appropriate context selection
PIK-CHA-EDGE-036	Account deletion is requested	Apply data lifecycle and retention rules
PIK-CHA-EDGE-037	Group content is reported	Apply group-specific moderation policy
PIK-CHA-EDGE-038	Safety restrictions change during a session	Re-evaluate access before consequential actions
Part G — Quality, acceptance and governance
32. Non-functional requirements
These requirements are candidates for later technical specification. Numerical service-level targets should be established during architecture and performance planning rather than invented here.
ID	Requirement	Expected outcome
PIK-CHA-NFR-001	Reliability	Messages are not silently lost
PIK-CHA-NFR-002	Consistency	Conversation state is consistent across sessions
PIK-CHA-NFR-003	Performance	Conversation interactions respond within approved performance targets
PIK-CHA-NFR-004	Scalability	Messaging supports planned growth
PIK-CHA-NFR-005	Security	Conversation access is authenticated and authorised
PIK-CHA-NFR-006	Privacy	Private communication is protected
PIK-CHA-NFR-007	Accessibility	Core Chat functions are accessible
PIK-CHA-NFR-008	Localisation	Multilingual content is supported
PIK-CHA-NFR-009	Resilience	Temporary failures can recover safely
PIK-CHA-NFR-010	Observability	Operational failures can be detected
PIK-CHA-NFR-011	Auditability	Important security and administrative actions are traceable
PIK-CHA-NFR-012	Data lifecycle	Retention and deletion rules are enforced
PIK-CHA-NFR-013	Interoperability	Supported device and session types behave consistently
PIK-CHA-NFR-014	Maintainability	Modules can evolve without uncontrolled dependencies
PIK-CHA-NFR-015	Safety	Users can report, block and manage unwanted interactions
32.1 Performance dimensions to specify later
- Message submission latency.
- Message delivery latency.
- Conversation-list loading.
- Message-history loading.
- Attachment upload and download.
- Search response time.
- Voice-message playback startup.
- Call connection time.
- Call interruption and recovery.
- Group-message synchronisation.
- Offline queue recovery.
32.2 Security and privacy dimensions
- Authentication.
- Authorisation.
- Session security.
- Data encryption in transit.
- Data protection at rest.
- Media access controls.
- Message-retention policy.
- Account deletion.
- Device-session management.
- Administrative access controls.
- Abuse monitoring.
- Incident response.
Whether end-to-end encryption is required, and for which conversation types, remains an architecture and product-governance decision. It must not be claimed as implemented or guaranteed until the complete design, key management, recovery and moderation implications have been resolved.
33. Acceptance criteria framework
33.1 Core messaging acceptance
Feature	Minimum completion criteria
One-to-one messaging	Eligible participants can exchange messages reliably
Group messaging	Membership and roles control access
Message delivery	Submission and delivery states are accurate
Read receipts	Respect participant privacy settings
Replies	Correctly reference the original message
Editing	Only authorised edits are applied
Deletion	Scope is clear and synchronised
Forwarding	Original authorship and content restrictions are respected
Reactions	Reaction state is consistent
Media	Supported attachments can be selected, uploaded and received
Voice messages	Recording and playback work with permissions
Calls	Call lifecycle and media controls work
Search	Results respect conversation access
Notifications	User preferences are enforced
Presence	Visibility is controlled by the user
Drafts	Unsubmitted messages are preserved
Translation	Original text remains available
Transcription	Generated transcripts are distinguishable from audio
Suggestions	Suggestions use permitted sources
AI replies	User reviews and sends manually
Games	Participation is optional
Shared canvases	Access and collaboration permissions work
Memories	Saved items do not bypass access restrictions
Offline queues	Pending messages recover without duplication
Accessibility	Core workflows are usable with assistive technology
33.2 Detailed acceptance example: offline message delivery
A message is considered successfully recovered from an offline queue only when:
1. The user has submitted an eligible message.
2. The message is stored in the permitted pending state.
3. The interface clearly indicates that it is queued.
4. Network restoration is detected.
5. The message is submitted using a stable message identity.
6. Repeated submission does not create duplicates.
7. The server confirms the authoritative state.
8. The local conversation updates.
9. The recipient receives the message according to the delivery model.
10. Any final failure is presented accurately.
33.3 Detailed acceptance example: group membership
A group invitation is complete only when:
1. The group exists and is active.
2. The inviting participant has permission.
3. The recipient is eligible.
4. The invitation is recorded.
5. The recipient accepts where acceptance is required.
6. Membership is created exactly once.
7. The correct role is assigned.
8. Access to group content follows the history-access policy.
9. The group member list is updated.
10. Applicable notifications are generated.
34. Provisional feature priorities
These priorities indicate relative product importance, not an approved release plan.
Priority	Chat capabilities	Rationale
P0 — Foundational candidate	Conversation list, one-to-one text, sending, receiving, delivery states, basic group conversations, replies, reactions, basic notifications, block/report integration	Establishes functional communication
P1 — High-value expansion	Media, attachments, editing, deletion, forwarding, read receipts, search, pin, archive, mute, voice messages, drafts, multilingual composer	Completes the everyday messaging experience
P2 — Advanced experience	Audio/video calls, translation, transcription, advanced group administration, themes, chat memories, conversation suggestions	Expands communication capabilities
P3 — Research-dependent expansion	Games, shared canvases, advanced conversation intelligence, complex collaborative tools	Adds optional shared experiences
PX — Prohibited interpretations	Covert message surveillance, emotional scoring, cheating detection, affection inference, automated relationship judgements	Conflicts with Pik's ethical boundaries
34.1 Suggested implementation sequencing
The recommended sequencing is:
1. Conversation identity and permissions.
2. Core message lifecycle.
3. Message delivery and synchronisation.
4. Basic group messaging.
5. Message interactions.
6. Attachments and voice messages.
7. Search and organisation.
8. Notifications and presence controls.
9. Offline reliability.
10. Calling.
11. Language features.
12. AI assistance and conversation suggestions.
13. Games, canvases and memories.
This is a dependency-based proposal, not a final engineering schedule.
35. Proposed decisions for Prompt 14
Decision ID	Proposed decision	Reason	Status
P14-D01	Use a common message lifecycle for supported message types	Consistency	Pending
P14-D02	Distinguish sent, delivered and read states	Accurate communication status	Pending
P14-D03	Provide user controls for read receipts	Privacy	Pending
P14-D04	Provide user controls for presence	Privacy and autonomy	Pending
P14-D05	Support both one-to-one and group conversations	Core communication coverage	Pending
P14-D06	Define group roles and permissions explicitly	Prevent administrative ambiguity	Pending
P14-D07	Separate delete-for-self and delete-for-everyone semantics	User understanding	Pending
P14-D08	Make edit and deletion behaviour consistent across sessions	Data integrity	Pending
P14-D09	Include the previously proposed happy, sad, rose and angry reactions as candidate reactions	Preserve existing Pik concept	Pending
P14-D10	Support common image, video, audio and document attachments subject to approved limits	Rich communication	Pending
P14-D11	Support voice messages	Communication flexibility	Pending
P14-D12	Treat audio/video calls as a separate real-time communication capability	Different technical requirements	Pending
P14-D13	Include conversation search and organisation controls	Conversation usability	Pending
P14-D14	Integrate notification and presence privacy settings	User control	Pending
P14-D15	Preserve unfinished messages through drafts	Reliability	Pending
P14-D16	Support multilingual typing and Unicode correctly	Accessibility and international readiness	Pending
P14-D17	Preserve original text alongside translations	Accuracy	Pending
P14-D18	Distinguish transcripts from original audio	Transparency	Pending
P14-D19	Use shared interests and public trends as the default conversation-suggestion sources	Privacy	Pending
P14-D20	Require explicit user action before AI processes selected conversation context	Consent	Pending
P14-D21	Never allow AI reply assistance to send messages autonomously	User authorship	Pending
P14-D22	Preserve chat games as optional features	Voluntary participation	Pending
P14-D23	Treat shared canvases as a collaborative capability with independent permissions	Shared experience	Pending
P14-D24	Distinguish Chat Memories from Connection Portal memories	Clear ownership	Pending
P14-D25	Implement safe offline queues and duplicate prevention	Reliability	Pending
P14-D26	Integrate block and report directly into relevant Chat surfaces	Safety	Pending
P14-D27	Apply accessibility requirements to every major Chat workflow	Inclusive access	Pending
P14-D28	Define message retention, encryption and deletion policies before implementation	Security and privacy	Pending
36. Research gaps and specialist review
Gap ID	Question	Why it matters	Next action
P14-G01	Which messaging capabilities are essential for Pik's initial release?	Scope and complexity	Product research
P14-G02	What message length and attachment limits are appropriate?	Reliability and usability	Product and engineering review
P14-G03	What are the exact delivery and read-receipt semantics?	Correct user expectations	Technical specification
P14-G04	How should delete-for-everyone work?	Privacy and data consistency	Legal and product review
P14-G05	What group size and administration model should be supported?	Scale and moderation	User research
P14-G06	Should new group members access previous messages?	Privacy and group continuity	Product decision
P14-G07	Which file types should be supported?	Security and usability	Security review
P14-G08	What media retention and expiry policies are needed?	Cost and privacy	Architecture review
P14-G09	Which voice-message playback controls are necessary?	Accessibility and usability	User testing
P14-G10	Should group calls be available at launch?	Cost and technical complexity	Feasibility review
P14-G11	What call-quality targets are required?	Real-time experience	Engineering research
P14-G12	Is end-to-end encryption required for all or selected conversation types?	Privacy and system design	Security and architecture review
P14-G13	How should multi-device synchronisation behave?	Consistency	Architecture review
P14-G14	Which languages should be prioritised for translation?	International readiness	Market research
P14-G15	Which transcription languages have acceptable accuracy?	Accessibility and trust	Model evaluation
P14-G16	What data can conversation suggestions legitimately use?	Privacy	Governance review
P14-G17	Which AI context-selection controls are necessary?	Consent	Responsible AI review
P14-G18	Which chat games provide meaningful value?	Scope prioritisation	User research
P14-G19	Does the shared canvas require real-time collaboration?	Architecture complexity	Product research
P14-G20	How should saved messages behave when the original is deleted?	Data lifecycle	Privacy review
P14-G21	What should happen to messages after blocking or ending a connection?	Safety and access	Trust review
P14-G22	How should group moderation appeals work?	Governance	Trust operations
P14-G23	What accessibility standards and test coverage should be mandatory?	Inclusive product quality	Accessibility audit
P14-G24	What is the cost model for media, calls and transcription?	Commercial feasibility	Infrastructure analysis
37. Prompt 14 completeness audit
The audit below follows the exact subjects specified in Prompt 14 of the planning document.
Required subject	Coverage
One-to-one messaging	Covered
Groups	Covered
Message delivery	Covered
Read receipts	Covered
Replies	Covered
Editing	Covered
Deletion	Covered
Forwarding	Covered
Reactions	Covered
Voice messages	Covered
Calls	Covered
Media	Covered
Files	Covered
Search	Covered
Themes	Covered
Notification controls	Covered
Presence	Covered
Drafts	Covered
Translation	Covered
Transcription	Covered
Conversation suggestions	Covered
Chat games	Covered
Shared canvases	Covered
Memories	Covered
Keyboard behaviour	Covered
Predictive text	Covered
Multilingual typing	Covered
Emoji prediction	Covered
Attachment handling	Covered
Offline queues	Covered
Retries	Covered
Accessibility	Covered
38. Prompt 14 final assessment
Prompt 14 complete
Report: Chat Complete Decomposition

Deliverables
- 22 Chat modules.
- One-to-one messaging.
- Group conversations and permissions.
- Message lifecycle and delivery states.
- Read receipts and privacy controls.
- Replies, editing, deletion, forwarding and reactions.
- Image, video, audio and document attachments.
- Voice messages.
- Audio and video calls.
- Search and conversation organisation.
- Notification and presence controls.
- Drafts and composer behaviour.
- Keyboard, predictive text and multilingual typing.
- Emoji input and prediction.
- Translation and transcription.
- Conversation suggestions.
- Pik AI Chat integration.
- Chat games.
- Shared canvases.
- Chat memories.
- Themes and personalisation.
- Safety and privacy controls.
- Offline queues, retries and recovery.
- Accessibility requirements.
- Logical data entities, events and system functions.
- Workflows, permissions and acceptance criteria.
- Cross-pillar dependencies.
- Proposed decisions and research gaps.
Decomposition: COMPLETED

Technical feasibility: REQUIRES STAGE 5

Security and privacy review: REQUIRED

Owner approval: PENDING

Architecture: NOT STARTED

Application development: NOT AUTHORISED
Key conclusion
Chat must provide reliable communication without turning communication activity into a measure of emotional commitment.

The most important architectural distinction is between the message itself, its delivery state, its interaction history, its privacy permissions and the user's interpretation of it. These must remain separate throughout the product.

Pik's AI, suggestions, analytics and shared experiences should enhance communication while keeping authorship, consent and control with the participants.
Next — Prompt 15: Social Complete Decomposition
The next report will cover:
1. Social feeds and feed organisation.
2. Posts and content creation.
3. Images and videos.
4. Stories and reels.
5. Comments, reactions and likes.
6. Shares and saves.
7. Profiles, followers and following.
8. Creators and creator tools.
9. Groups and communities.
10. Content controls, privacy and audience selection.
11. Content moderation and reporting.
12. Media creation, editing and publishing.
13. Content lifecycle, ranking inputs, interactions and edge cases.
Stage 2 progress: 4 of 10 prompts complete.

next
Worked for 3m 44s
PIK — PRE-DEVELOPMENT PLANNING
Stage 2 — Complete Feature Decomposition
