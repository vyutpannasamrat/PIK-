PROMPT 29 — HUMAN-COMPUTER INTERACTION, UX PSYCHOLOGY, USABILITY AND BEHAVIOURAL DESIGN
Product: Pik — Pik Prema Ishq
Research scope: Human-computer interaction (HCI), cognitive psychology, usability engineering, information architecture, interaction design, accessibility, interface feedback, onboarding, navigation, choice architecture and ethical behavioural design.

Primary product areas: All ten Pik pillars, with particular emphasis on Shared Platform, Discover, Chat, Social, Explore, Pik AI, Pik Pulse and Pik Trust.
1. Executive purpose
Pik is intended to bring multiple human-connection experiences into one platform. That creates a significant design challenge: users must be able to discover, understand and use a broad product ecosystem without feeling overwhelmed.

A platform can have excellent features and still fail if users:
- Cannot find the feature they need.
- Do not understand what an action will do.
- Accidentally share private information.
- Cannot distinguish a suggestion from a confirmed action.
- Receive too many notifications.
- Find onboarding too long or intrusive.
- Struggle with inconsistent navigation.
- Cannot use the interface comfortably with their device, language or accessibility needs.
Human-computer interaction research provides the foundations for designing interfaces around human capabilities, limitations, goals and contexts.

Central design principle: Pik should make complex capabilities understandable, predictable, accessible and controllable. The interface should help users accomplish their intentions rather than maximise time spent inside the application.
2. Human-computer interaction foundations
Human-computer interaction is an interdisciplinary field concerned with the design, evaluation and implementation of interactive computing systems for human use.

It draws on:
- Cognitive psychology.
- Human factors and ergonomics.
- Computer science.
- Interaction design.
- Information science.
- Accessibility research.
- Visual perception.
- Behavioural science.
- Sociology and communication.
2.1 The human-centred design perspective
A human-centred design process begins with understanding users, their tasks and their environments.

It does not begin by deciding which screens the application should contain.

For Pik, this means understanding questions such as:
- Why does someone want to discover another person?
- What makes a connection request understandable?
- What does a user expect when they send a message?
- How does someone know whether an expense is merely proposed or agreed?
- What information should be visible before sharing a location?
- How does a user recover from an accidental action?
- How can someone leave a conversation or community safely?
2.2 ISO 9241-210
ISO 9241-210 provides an international framework for human-centred design of interactive systems.

Its core principles include:
1. Design based on an explicit understanding of users, tasks and environments.
2. Involve users throughout design and development.
3. Evaluate designs using user-centred evaluation.
4. Address the whole user experience.
5. Include multidisciplinary perspectives.
6. Iterate designs rather than assuming the first version is correct.
Pik should use these principles throughout product planning, prototyping, testing and release.
2.3 The human-centred design cycle
Human-centred design cycle
1. Understand context — Identify users, goals, environments and constraints.
2. Define requirements — Translate user needs into usability, accessibility and functional requirements.
3. Create design solutions — Develop information architecture, interaction models and prototypes.
4. Evaluate — Test usability, comprehension, accessibility and safety.
5. Iterate — Improve the design based on evidence.
Adapted from the human-centred design approach in ISO 9241-210.
A design is not complete merely because the screens have been implemented. It must be evaluated in realistic usage contexts.
3. Usability: the fundamental quality of an interface
Usability concerns whether specified users can achieve specified goals effectively, efficiently and satisfactorily in a specified context of use.

These dimensions are important for Pik.
3.1 Effectiveness
Effectiveness concerns whether users can complete their intended tasks accurately and completely.

Examples:
- A user successfully changes their profile privacy.
- A participant correctly accepts or declines a connection request.
- A user successfully blocks another account.
- A group member understands and confirms an expense allocation.
3.2 Efficiency
Efficiency concerns the resources required to complete a task.

Examples:
- How many steps are required to mute a conversation?
- How long does it take to find a saved message?
- How many interactions are required to create a shared plan?
- How easily can a user change notification preferences?
Efficiency should not be pursued at the expense of safety or comprehension.

For example, a confirmation step before sharing precise location may be appropriate even if it adds an interaction.
3.3 Satisfaction
Satisfaction concerns the user's experience of using the system.

It includes:
- Clarity.
- Comfort.
- Confidence.
- Perceived control.
- Predictability.
- Visual and interaction quality.
- Trust in the interface.
A user may complete a task successfully but still feel uncomfortable because the interface was confusing or pressured them into sharing information.
3.4 Usability versus engagement
These are different concepts.
Usability	Engagement
Can the user accomplish their goal?	Does the user continue interacting?
Measures task success and effort	Measures participation and activity
Can improve through simplification	Can increase through additional interaction
Should support user intent	Can conflict with user intent if poorly designed
Pik should prioritise task success and user benefit over unnecessary engagement.
4. Cognitive psychology and cognitive load
Cognitive psychology studies processes such as attention, perception, memory, learning, reasoning and decision-making.

These processes directly affect how people use digital products.
4.1 Working memory
Working memory is the limited-capacity system used to temporarily maintain and manipulate information.

An interface can place unnecessary demands on working memory when users must:
- Remember information from a previous screen.
- Recall unfamiliar terminology.
- Compare options across multiple pages.
- Remember which permissions they granted.
- Understand complex relationship states.
- Track several incomplete tasks.
Pik design implication: Keep important context visible when it is needed.

For example, when a user is agreeing to a shared expense, the interface should display the amount, allocation method, participants and agreement status together.
4.2 Cognitive load theory
Cognitive load theory distinguishes three commonly discussed forms of cognitive load:
Type	Meaning	Pik example
Intrinsic load	Complexity inherent in the task	Understanding a complicated shared-expense agreement
Extraneous load	Unnecessary complexity caused by presentation	Hiding important information across several screens
Germane load	Cognitive effort used to build useful understanding	Learning how Pik's connection controls work
The practical design goal is to avoid unnecessary cognitive effort while providing enough explanation for users to understand important actions.

The terminology originates in learning research. Its application to interface design is useful, but individual cognitive load cannot be accurately inferred just by counting screens or buttons.
4.3 Recognition versus recall
Recognition means identifying information that is presented.

Recall means retrieving information from memory.

Recognition is generally easier to support through interface design.

Examples:
- Display available privacy choices rather than expecting users to remember setting names.
- Show the current connection status.
- Display the selected expense allocation method.
- Show which audience can see a social post.
- Provide visible descriptions for icons.
Nielsen's usability heuristics explicitly recommend recognition rather than recall, along with timely feedback, consistency and error prevention. NN/G+1

4.4 Attention and visual hierarchy
Users do not process every interface element equally.

Visual hierarchy helps them understand:
1. What is most important.
2. What action is available.
3. What information is secondary.
4. What can be ignored until later.
Pik should use hierarchy to clarify task importance, not to manipulate attention toward paid or engagement-generating actions.
4.5 Hick's law: an important qualification
Hick's law describes the relationship between choice uncertainty and reaction time under particular choice-reaction conditions.

A commonly used representation is:
\[
T = a + b\log_2(n+1)
\]
Where:
- \(T\) = reaction time.
- \(n\) = number of alternatives.
- \(a,b\) = empirical parameters.
It is often simplified into the advice that fewer choices always produce faster decisions.

That interpretation is too broad.

A 2020 CHI paper, How Relevant is Hick's Law for HCI?, argues that the law is frequently misunderstood and that many interface decisions involve visual search, task knowledge and decision processes beyond the simple choice-reaction paradigm. doi.org+1


Pik application: Organise choices by user intent and task context. Do not arbitrarily remove useful options merely to reduce the number of visible choices.
4.6 Fitts's law and target selection
Fitts's law models the relationship between target size, distance and the time required to acquire a target in pointing tasks.

A common formulation is:
\[
MT = a + b\log_2\left(1+\frac{D}{W}\right)
\]
Where:
- \(MT\) = movement time.
- \(D\) = distance to the target.
- \(W\) = target width along the movement axis.
For Pik, this provides a useful design consideration for mobile touch controls:
- Important actions should be easy to reach.
- Small destructive controls should not be placed beside frequent actions.
- Frequently used controls should have practical target sizes.
- Controls should be sufficiently separated to reduce accidental taps.
Fitts's law is a model, not a substitute for testing on actual Android devices.
5. Information architecture
Information architecture concerns how information, features and navigation are organised so users can find and understand them.

This is particularly important for Pik because it contains ten product pillars.
5.1 The information architecture problem
If every feature is placed directly in the main navigation, the interface may become difficult to understand.

For example, users should not have to navigate through a long list of unrelated options to perform a basic task such as:
- Finding a person.
- Sending a message.
- Creating a post.
- Planning an activity.
- Changing privacy settings.
5.2 Organisation by user mental models
A mental model is the user's understanding of how a system works.

Pik should use familiar concepts and terminology wherever possible.

For example:
User intention	Expected product area
Find people	Discover
Develop a connection	Connect
Communicate	Chat
Share content	Social
Find activities	Explore
Manage personal goals	Grow
Request AI assistance	Pik AI
Control recommendations	Pik Pulse
Manage safety and privacy	Pik Trust
Change general app settings	Shared Platform
The user should not need to understand Pik's internal architecture to use it.
5.3 Navigation hierarchy
A proposed conceptual hierarchy:
Pik information architecture
Pik home and primary navigation
Discover

People and profiles
Connect

Connection requests and progression
Chat

Conversations and calls
Social

Feed, posts and communities
Explore

Activities and experiences
Grow

Personal goals and routines
Pik AI

User-requested assistance
Pik Pulse

Recommendations and controls
Pik Trust

Safety and privacy
Shared Platform

Settings and common services
Conceptual product map, not a final mobile navigation specification.
The ten pillars define product ownership. They do not necessarily need to become ten equally prominent navigation buttons.
5.4 Navigation principles
- Keep primary navigation stable.
- Use familiar labels.
- Preserve context when moving between related tasks.
- Make back navigation predictable.
- Avoid hiding essential controls behind unexplained gestures.
- Provide search when users need to locate content or settings.
- Keep safety and privacy controls discoverable.
- Use consistent navigation patterns across pillars.
5.5 Cross-pillar navigation
Pik's integrated design creates an opportunity to move between related experiences.

Example:

A user discovers a shared interest in a profile, starts a conversation, and proposes an activity.

The transition should preserve relevant context without exposing information that the user has not authorised for sharing.

The system must distinguish:
- Navigation between features.
- Permission to share information.
- Consent to initiate an interaction.
- Agreement to participate in an activity.
One must never be treated as proof of another.
6. Progressive disclosure and interface complexity
Progressive disclosure means presenting essential information first while making additional detail available when needed.

It can be useful when a feature has multiple levels of complexity.
6.1 Example: profile creation
Instead of requiring users to complete every profile field immediately:
Level 1 — Essential profile
- Display name.
- Basic profile information.
- Optional profile photo.
- Initial discovery preferences.
Level 2 — Enrichment
- Interests.
- Communication preferences.
- Activities.
- Additional profile questions.
Level 3 — Optional detail
- More specific interests.
- Additional self-description.
- Optional cultural preferences.
- More refined discovery preferences.
Users should be able to use core functions without completing every optional section.
6.2 Progressive disclosure is not concealment
There is an important distinction:
- Progressive disclosure makes complexity available when relevant.
- Concealment hides information users need to make an informed decision.
For example, a location-sharing permission should clearly explain its scope before the user confirms it.

Privacy consequences, financial obligations and irreversible actions must not be buried behind multiple layers of navigation.
6.3 Contextual help
Help should appear near the task where it is needed.

Examples:
- Explain connection states inside the connection interface.
- Explain expense agreement status inside the expense record.
- Explain recommendation controls within the discovery settings.
- Explain visibility choices when publishing content.
This reduces the need to remember instructions from a separate tutorial.
7. Onboarding and first-time experience
Onboarding introduces users to the product and helps them reach an initial useful outcome.

It should not become a long questionnaire that users must complete before they can understand Pik.
7.1 Onboarding objectives
Pik onboarding should establish:
1. What Pik does.
2. What the user wants to use it for.
3. What information is required.
4. Which permissions are optional.
5. How privacy and safety controls work.
6. How to reach an initial useful experience.
7.2 User-intent onboarding
Pik supports several connection intentions.

Users should be able to select relevant intentions without being forced into one fixed category.

Possible initial choices:
- Friendship.
- Adult dating.
- Casual social connections.
- Interest-based communities.
- International connections.
- Existing-connection experiences.
- Personal growth and shared activities.
A user may select more than one, change their selections later or use non-dating areas without activating dating discovery.
7.3 Minimum necessary onboarding
Onboarding should separate:
Information	Treatment
Account credentials	Required for account creation
Age eligibility	Required where needed for age-restricted services
Basic profile	Required only to the extent needed for selected functionality
Interests	Optional, with clear usefulness explained
Precise location	Optional and permission-based
Contacts	Optional; no forced upload
Notifications	Request permission contextually
Sensitive identity details	Do not require for general onboarding
Additional questionnaire responses	Progressive and optional where possible
7.4 Permission timing
Request permissions when the user attempts a feature that needs them.

For example:
- Request microphone access when starting a voice message or call.
- Request camera access when taking a profile photo or starting a video call.
- Request location access when using a location-dependent feature.
- Request notification permission after explaining the value of notifications.
Permission prompts should describe what the permission enables.
7.5 Onboarding success metrics
- Registration completion.
- Time to first useful action.
- Profile completion by optional field.
- Permission acceptance and rejection.
- Onboarding abandonment.
- User comprehension.
- Early task success.
- Privacy-setting comprehension.
A high permission acceptance rate is not automatically evidence of good onboarding.
8. Interaction design and system feedback
Interaction design concerns how users act on the interface and how the system responds.

A reliable interface makes action outcomes understandable.
8.1 Visibility of system status
Users should know what the system is doing.

Examples:
Action	Expected feedback
Sending a message	Sending, sent, failed or queued
Uploading a photo	Upload progress and completion
Sending a connection request	Pending status
Accepting a request	Active connection status
Publishing a post	Published or failed
Saving an activity	Saved confirmation
Recording an expense	Draft or proposed status
Changing privacy	Updated setting confirmation
Nielsen's first usability heuristic emphasises timely visibility of system status. NN/G

8.2 Feedback should be proportionate
Not every action requires a full-screen confirmation.

Possible feedback mechanisms include:
- Inline status.
- Toast message.
- Button state change.
- Progress indicator.
- Confirmation dialog.
- Undo action.
- Persistent status label.
The mechanism should match the action's importance and reversibility.
8.3 Error prevention
Preventing mistakes is often preferable to explaining them after they occur.

Examples:
- Validate form fields before submission.
- Warn when leaving an unsaved draft.
- Confirm irreversible deletion.
- Make audience selection visible before publishing.
- Distinguish blocking from reporting.
- Show the exact expense allocation before agreement.
- Confirm the recipient before sharing sensitive information.
8.4 Error recovery
When something goes wrong, users should understand:
1. What happened.
2. What information or action was affected.
3. Whether the action was completed.
4. What they can do next.
5. Whether retrying is safe.
Avoid vague errors such as "Something went wrong" when a more specific explanation is available.
8.5 Undo and reversibility
Provide undo wherever safe and practical.

Examples:
- Undo an accidental archive.
- Restore an unsent draft.
- Cancel a pending request.
- Undo a temporary content edit.
- Revert an incorrect preference change.
Not all actions can be reversed. Sending a message, exposing information or notifying another person may have consequences even if the sender later deletes the content.

Pik must communicate these limitations honestly.
9. Interface consistency and design systems
Consistency allows users to transfer knowledge from one part of the application to another.
9.1 Visual consistency
Pik should define shared standards for:
- Typography.
- Spacing.
- Colour.
- Iconography.
- Buttons.
- Cards.
- Navigation.
- Dialogs.
- Form controls.
- Loading states.
- Empty states.
- Error states.
9.2 Behavioural consistency
Similar actions should behave similarly.

For example:
- The same gesture should not delete content in one pillar and archive it in another without clear explanation.
- Privacy controls should use consistent terminology.
- Confirmation dialogs should follow predictable conventions.
- Search should behave consistently unless there is a clearly explained difference.
9.3 Design tokens and components
A design system should define reusable design tokens and components.
Category	Example
Colour tokens	Primary, secondary, surface, warning, error
Typography tokens	Display, heading, body, caption
Spacing tokens	Consistent spacing scale
Shape tokens	Corner radii and borders
Elevation tokens	Surface hierarchy
Button components	Primary, secondary, destructive
Form components	Input, selection, date picker
Feedback components	Toast, alert, progress
Navigation components	Top bar, bottom navigation
Accessibility components	Focus indicators and semantic labels
A shared design system reduces inconsistency, but it must still allow specialised interactions where a pillar has genuinely different requirements.
10. Mobile-first interaction design for Android
Pik is Android-first, so its interface must be designed around mobile interaction rather than simply shrinking a desktop layout.
10.1 Touch interaction
Android accessibility guidance recommends touch targets of at least 48 × 48 dp for interactive elements. Adequate spacing between controls is also important to reduce accidental activation. Android Accessibility Help+1


Pik should apply this especially to:
- Message reactions.
- Call controls.
- Block and report actions.
- Privacy toggles.
- Connection request buttons.
- Navigation icons.
- Expense agreement controls.
- Media playback controls.
10.2 Reachability
Important controls should be positioned with mobile ergonomics in mind.

Consider:
- One-handed use.
- Different hand sizes.
- Large-screen devices.
- Small-screen devices.
- Landscape orientation.
- Foldable devices.
- Screen magnification.
- Software keyboards.
Do not place frequently used controls in difficult-to-reach areas without a compelling reason.
10.3 Gesture design
Gestures can make interfaces efficient, but they should not be the only way to access essential functions.

Examples:
- Swipe to archive a conversation.
- Swipe between media items.
- Long-press to open contextual actions.
- Pull to refresh a feed.
For every important gesture, provide a visible or accessible alternative.
10.4 Accidental touch prevention
Pik should distinguish high-frequency actions from destructive actions.

For example:
- Opening a conversation should be immediate.
- Blocking someone should be deliberate.
- Deleting an account should require clear confirmation.
- Publishing private content should require visible audience awareness.
10.5 Native platform conventions
Where appropriate, Pik should follow Android platform conventions for:
- Back navigation.
- System permission prompts.
- Keyboard behaviour.
- Share sheets.
- Accessibility services.
- System text scaling.
- Notifications.
- Media controls.
Custom design should not unnecessarily replace familiar system behaviour.
11. Accessibility and inclusive design
Accessibility is a foundational product requirement, not a separate feature for a small user group.

The W3C's WCAG 2.2 Recommendation provides testable accessibility requirements covering perceivability, operability, understandability and robustness. It includes improvements relevant to mobile use, users with low vision, users with cognitive disabilities and users with limited dexterity. w3.org+1

11.1 Visual accessibility
Support:
- Adequate text contrast.
- Text resizing.
- Screen magnification.
- Clear focus indicators.
- Alternative text for meaningful images.
- Non-colour-only status communication.
- Readable typography.
- Avoidance of unnecessary visual clutter.
11.2 Auditory accessibility
Support:
- Captions for relevant video content.
- Text alternatives for audio information.
- Visual notifications where appropriate.
- Transcripts for supported voice content.
- User-controlled sound and vibration.
11.3 Motor accessibility
Support:
- Adequate touch targets.
- Alternative gesture-free controls.
- Accessible focus order.
- Compatibility with assistive input.
- Sufficient time to complete interactions.
- Avoidance of time-critical tasks unless genuinely necessary.
11.4 Cognitive accessibility
Support:
- Plain language.
- Predictable navigation.
- Consistent layouts.
- Clear instructions.
- Simple error messages.
- Reduced unnecessary memory demands.
- Avoidance of unexpected context changes.
- User-controlled notification frequency.
W3C cognitive-accessibility guidance specifically highlights readable, predictable and navigable experiences. W3C+1

11.5 Language accessibility
Pik should plan for:
- English.
- Indian regional languages.
- Localised date and time formats.
- Regional number and currency formatting.
- Multilingual content.
- Code-switching in communication.
- Text expansion in translated interfaces.
Translation should preserve meaning and user intent rather than mechanically replacing words.
11.6 Accessibility testing
Test with users who use:
- Screen readers.
- Screen magnification.
- Larger text.
- Switch access.
- Alternative input methods.
- Captions.
- Reduced motion settings.
Automated accessibility checks are useful but cannot replace testing with people.
12. Forms, questionnaires and profile interaction
Pik includes adaptive questionnaires and evolving profiles. These must be designed carefully because users may be asked to provide personal information.
12.1 Questionnaire design
A good questionnaire should:
- Explain why a question is being asked.
- Use understandable language.
- Avoid unnecessary repetition.
- Separate required and optional questions.
- Allow users to revise answers.
- Provide an option to skip sensitive questions.
- Avoid presenting uncertain interpretations as facts.
12.2 Progressive questionnaire structure
A possible sequence:
1. Essential profile information.
2. User-selected connection intentions.
3. Broad interests.
4. Communication preferences.
5. Optional lifestyle and activity preferences.
6. Optional deeper profile questions.
7. Contextual follow-up questions when useful.
12.3 Adaptive questions
Adaptive questionnaires select subsequent questions based on previous responses.

Potential benefits:
- Reduced irrelevant questions.
- More relevant profile information.
- Better use of user time.
- More flexible onboarding.
Potential risks:
- Repetitive follow-ups.
- Biased question selection.
- Inconsistent experiences.
- Unclear reasons for questions.
- Over-collection of personal information.
Pik should explain the purpose of adaptive questions and provide a way to skip or change answers.
12.4 Questionnaire progress
Progress indicators should be accurate.

Do not imply that a profile is incomplete or inferior simply because the user chooses not to disclose optional information.

A profile-level system should represent the amount and type of information available, not honesty, maturity or relationship suitability.
12.5 Form validation
Use:
- Inline validation.
- Clear labels.
- Specific error explanations.
- Appropriate keyboard types.
- Input masks only where helpful.
- Save-and-resume functionality.
- Clear distinction between draft and submitted answers.
WCAG 2.2 includes requirements for labels, error identification and suggestions for correcting detected errors. w3.org

13. Notifications, interruptions and attention
Notifications are a major HCI issue for Pik because the product includes messaging, social activity, connections, communities, reminders and AI-assisted experiences.
13.1 Notifications are interruptions
A notification can interrupt a user's current task even when they do not open the application.

A 2015 experimental study found that mobile notifications alone disrupted performance on an attention-demanding task, even without direct device interaction. pubmed.ncbi.nlm.nih.gov


A 2023 field experiment involving 247 participants found that reducing communication-app notification interruptions improved performance and reduced strain in the studied work context. pubmed.ncbi.nlm.nih.gov+1


A 2026 study in Computers in Human Behavior reported transient cognitive-processing slowdowns following social-media-style notifications in its experimental task. Its specific results should not be treated as a universal estimate for every user or every notification. doi.org

13.2 Notification categories
Pik should distinguish:
Category	Examples	Proposed treatment
Direct communication	Messages and calls	User-controlled
Connection activity	Requests and confirmations	Relevant, configurable
Social activity	Comments, reactions, mentions	Configurable
Community activity	Group updates and announcements	Configurable
Explore	Activity reminders and plans	Optional
Grow	Personal goal reminders	Optional
AI	Completion of requested tasks	Contextual
Trust and security	Account and safety alerts	Separate essential policy
Commercial	Offers and sponsored content	Clearly labelled and controllable
13.3 Notification principles
1. Do not send notifications merely to increase application opens.
2. Allow users to control notification categories.
3. Provide quiet hours.
4. Avoid repeated reminders after dismissal.
5. Do not create artificial urgency.
6. Avoid implying that users must reply immediately.
7. Do not use read receipts to create response pressure.
8. Distinguish essential security notifications from optional engagement notifications.
9. Support notification batching where appropriate.
10. Respect operating-system notification settings.
13.4 Social pressure and telepressure
Telepressure refers to the perceived pressure to respond quickly to messages.

Pik must not create interface expectations that a person should always be available.

Examples of risky design:
- "Your friend is waiting. Reply now."
- Repeated alerts that another person is online.
- Public response-time comparisons.
- Warnings that a conversation will disappear if the user does not respond.
A message notification should inform, not demand.
14. Trust, privacy and consent as UX properties
Trust is influenced not only by privacy policies and technical security, but also by what users can understand and control through the interface.
14.1 Privacy by design in the interface
Users should understand:
- What information is collected.
- Why it is collected.
- Who can see it.
- Whether it is shared.
- How long it is retained, where relevant.
- How to change permissions.
- How to withdraw optional consent.
14.2 Consent must be meaningful
A consent interface should be:
- Specific.
- Understandable.
- Voluntary.
- Unambiguous.
- Revocable where applicable.
Avoid combining unrelated permissions into one confusing choice.

For example, agreeing to display a profile photo must not automatically mean agreeing to precise location sharing.
14.3 High-impact interaction safeguards
Action	UX requirement
Sharing precise location	Explain scope, recipients and duration
Publishing content	Display audience clearly
Sending a connection request	Explain the action and its visibility
Starting a call	Show recipient and permission status
Recording an expense agreement	Display amount and allocation before acceptance
Blocking a user	Explain expected effect
Reporting a user	Explain report handling at an appropriate level
Deleting an account	Explain consequences and recovery limitations
Enabling AI context access	Explain what information the assistant can use
14.4 Privacy is not a dark-pattern opportunity
The interface must not make privacy-protective options difficult to find while making data sharing prominent.

The FTC's Bringing Dark Patterns to Light report describes interface practices that can manipulate users into choices affecting subscriptions, purchases, privacy and other interests. Federal Trade Commission


Pik should explicitly prohibit such patterns.
15. Ethical behavioural design and dark patterns
Behavioural design uses knowledge of human behaviour to shape interactions.

It can help users accomplish goals, but it can also manipulate them.

Pik must distinguish supportive design from coercive design.
15.1 Supportive behavioural design
Examples:
- Showing a reminder the user requested.
- Helping users find a relevant setting.
- Providing clear progress on an optional personal goal.
- Offering an easy way to pause notifications.
- Making a privacy setting understandable.
- Suggesting an affordable activity based on declared constraints.
15.2 Dark patterns
Dark patterns are interface practices that steer, pressure or deceive users into decisions that may not serve their interests.

Potential examples in Pik:
Dark pattern	Example	Required position
Confirmshaming	"No, I don't care about my friendships"	Prohibited
Forced continuity	Making subscription cancellation difficult	Prohibited
Hidden costs	Revealing fees only at the final step	Prohibited
False urgency	Fake countdowns for gifts or activities	Prohibited
Privacy obstruction	Hiding privacy-protective options	Prohibited
Social pressure	Suggesting everyone else has already joined	Prohibited when misleading
Roach motel	Easy enrolment but difficult exit	Prohibited
Nagging	Repeatedly asking users to enable a declined permission	Prohibited
Misleading defaults	Preselecting unnecessary data sharing	Prohibited
Emotional manipulation	Implying a user must purchase a gift to prove affection	Prohibited
15.3 Ethical persuasion versus manipulation
A useful distinction:
- Ethical guidance helps users understand a decision.
- Manipulation attempts to control the decision by hiding information, exploiting cognitive weaknesses or obstructing alternatives.
Pik should support informed choice, not maximise conversion at any cost.
15.4 Special safeguards for connection-related experiences
Pik must never use:
- Fear of losing a relationship to drive engagement.
- Another person's online status to pressure a response.
- Gift suggestions to imply emotional obligation.
- Compatibility scores to pressure users into continuing a connection.
- Streaks to punish inactivity.
- Social popularity indicators to create status anxiety.
- AI-generated emotional interpretations to influence a user's relationship decisions.
16. UX design for AI interactions
Pik AI requires a distinct interaction model because users may interpret its outputs as authoritative or personally informed.
16.1 AI transparency
The interface should communicate:
- When content is AI-generated.
- What information the AI used.
- Whether information is uncertain.
- Whether the output is a suggestion or an action.
- Whether the user must review it.
- How to correct or dismiss it.
16.2 Human control
Pik AI must not autonomously:
- Send messages.
- Accept or decline connection requests.
- Publish content.
- Change privacy settings.
- Share precise location.
- Make payments.
- Record financial agreements.
- End or alter a relationship.
The user must remain in control of these actions.
16.3 AI drafting interface
A suitable drafting interaction:
1. User explicitly requests assistance.
2. User chooses the context to share.
3. Pik AI generates a draft.
4. The user reviews and edits it.
5. The user manually sends or discards it.
The interface must not make the generated draft look like an already-sent message.
16.4 AI uncertainty and correction
AI-generated summaries should provide a way to:
- Correct inaccurate information.
- Remove an incorrect interpretation.
- Regenerate an output.
- Restrict context.
- Disable optional AI assistance.
- Review relevant AI settings.
16.5 Prohibited emotional interface patterns
Pik AI must not present unsupported claims such as:
- "They definitely love you."
- "This person is losing interest."
- "Your relationship is unhealthy."
- "They are cheating."
- "This person is emotionally unavailable."
It may help users reflect on information they explicitly provide, but it must not claim to know another person's internal emotional state.
17. UX design for each Pik pillar
Pillar	Main HCI challenge	Recommended design approach
Discover	Too much profile information and discovery complexity	Clear profile hierarchy, filters and progressive detail
Connect	Ambiguous connection states	Explicit states, clear actions and mutual confirmation
Chat	High-frequency interaction and interruption	Fast, consistent messaging with strong notification controls
Social	Information overload and privacy confusion	Clear audience controls and understandable feed organisation
Explore	Complex group decisions	Shared preferences, budget filters and transparent comparisons
Grow	Motivation pressure and information overload	Optional goals, flexible progress and non-punitive reminders
Pik AI	Users over-trusting generated content	Transparency, uncertainty and manual user control
Pik Pulse	Opaque recommendations	Explainable controls, feedback and personalisation settings
Pik Trust	Safety controls being difficult to find	Prominent, predictable and accessible safety workflows
Shared Platform	Inconsistent common experiences	Shared design system and universal interaction standards
17.1 Discover
Users should be able to understand:
- Who a person is according to their declared profile.
- Which intentions they have selected.
- Which profile details are optional.
- Why a recommendation appears, where explainability is available.
- How to control discovery filters.
Do not turn profile completeness into a ranking of personal worth.
17.2 Connect
Connection states must be visible and unambiguous.

For example:
- Draft.
- Pending.
- Accepted.
- Declined.
- Cancelled.
- Expired.
- Active.
- Paused.
- Ended.
Users should not confuse following someone with having a mutual connection.
17.3 Chat
The conversation interface should make message states clear.

Examples:
- Sending.
- Sent.
- Delivered, if supported.
- Read, if enabled.
- Failed.
- Queued offline.
Read receipts and online presence must remain user-controlled where applicable.
17.4 Social
The publishing experience should show:
- Intended audience.
- Attached media.
- Mentioned users.
- Location information, if included.
- Visibility and sharing settings.
The interface should reduce accidental exposure.
17.5 Explore
Group planning should show:
- Options.
- Costs.
- Distance.
- Availability.
- Participants.
- Individual constraints.
- Agreement status.
No participant should be assumed to have agreed merely because they viewed a proposal.
17.6 Grow
Personal development should be flexible.

Users should be able to:
- Pause goals.
- Change targets.
- Modify reminders.
- Delete goals.
- Keep progress private.
- Resume without being penalised.
17.7 Pik AI
AI-generated content must be visibly distinguishable from user-authored content.

Users must be able to review, edit and reject outputs.
17.8 Pik Pulse
Recommendation controls should be understandable.

Users should be able to:
- Give feedback.
- Remove unwanted recommendations.
- Reset preferences.
- Pause personalisation.
- Understand paid placements.
- Control discovery categories.
17.9 Pik Trust
Safety actions should not be hidden behind unrelated settings.

Block, report, mute, restrict and privacy controls must be distinguishable.
17.10 Shared Platform
Common services should behave consistently, particularly:
- Authentication.
- Settings.
- Notifications.
- Privacy permissions.
- Account management.
- Data export.
- Deletion.
- Accessibility.
- Support.
18. UX research and evaluation methodology
A product should not rely on the design team's assumptions about usability.

It must evaluate interfaces with representative users.
18.1 Research methods
Method	Purpose
User interviews	Understand goals, expectations and problems
Contextual inquiry	Observe tasks in real usage environments
Moderated usability testing	Observe users completing defined tasks
Unmoderated usability testing	Collect task results remotely
Card sorting	Understand how users group information
Tree testing	Evaluate navigation findability
Prototype testing	Evaluate proposed interactions before development
Accessibility testing	Identify barriers for users with disabilities
Diary studies	Understand longer-term usage patterns
Surveys	Collect structured feedback
A/B testing	Compare defined design alternatives
Analytics	Identify task friction and failure patterns
18.2 Moderated usability testing
A moderator gives participants realistic tasks and observes their interactions.

Participants may be asked to think aloud, describing what they expect and why they choose particular actions.

GOV.UK's usability-testing guidance recommends this approach for identifying whether users understand and can complete relevant tasks. GOV.UK


Example Pik tasks:
- Change profile visibility.
- Send and cancel a connection request.
- Find a conversation.
- Block and report an account.
- Publish a post to a selected audience.
- Propose a shared activity.
- Dispute an expense allocation.
- Change notification settings.
- Review AI-generated text before sending.
18.3 Card sorting
Card sorting can help determine how users expect features to be grouped.

For Pik, it can help answer:
- Should cultural activities appear under Explore?
- Should connection milestones appear under Connect?
- Should community notifications be grouped with Social?
- Where do users expect AI settings?
- Where should shared expenses be located?
The results should inform, not dictate, the final information architecture.
18.4 Tree testing
Tree testing evaluates whether users can find information within a proposed navigation hierarchy without relying on visual styling.

It is particularly useful for:
- Settings.
- Privacy controls.
- Notification categories.
- Safety options.
- Account deletion.
- Shared-expense management.
18.5 Accessibility evaluation
Combine:
- Automated checks.
- Manual inspection.
- Assistive-technology testing.
- User testing with disabled participants.
- Platform-specific accessibility testing.
18.6 A/B testing safeguards
A/B tests should compare clearly defined alternatives.

They must not experiment with:
- Hiding privacy controls.
- Making cancellation more difficult.
- Increasing social pressure.
- Manipulating relationship anxiety.
- Reducing access to safety features.
A higher conversion rate does not automatically mean a better user experience.
19. UX metrics and measurement framework
Pik should evaluate usability at the task and journey levels.
19.1 Core usability metrics
Metric	Definition
Task success rate	Percentage of participants who complete a task
Time on task	Time required to complete a task
Error rate	Frequency of interaction errors
Critical error rate	Frequency of errors with significant consequences
Task abandonment	Percentage of users who stop before completion
Navigation success	Ability to locate the intended feature
First-attempt success	Completion without assistance or retry
Satisfaction	User-reported experience
Confidence	User-reported understanding of the result
Accessibility defects	Identified accessibility barriers
19.2 UX quality dimensions
Proposed framework:
\[
UXQ = f(Eff,\;Effi,\;Sat,\;Acc,\;Trust,\;Control)
\]
Where:
- \(Eff\) = effectiveness.
- \(Effi\) = efficiency.
- \(Sat\) = satisfaction.
- \(Acc\) = accessibility.
- \(Trust\) = perceived trustworthiness.
- \(Control\) = user control.
This is a conceptual quality model, not a validated numerical scoring formula.
19.3 Product-specific metrics
Product area	Useful UX metric
Discover	Successful profile and filter discovery
Connect	Correct understanding of connection status
Chat	Successful message composition and retrieval
Social	Correct audience selection before publishing
Explore	Successful activity planning
Grow	Ease of changing or pausing goals
Pik AI	User comprehension of AI-generated content
Pik Pulse	Understanding and use of recommendation controls
Pik Trust	Successful access to safety actions
Shared Platform	Successful settings, privacy and account-management tasks
19.4 Metrics that should not drive UX decisions alone
- Daily active users.
- Session duration.
- Notification opens.
- Number of profile views.
- Number of messages.
- Number of posts.
- Number of connections.
- Purchase conversion.
- Subscription conversion.
These can describe product behaviour, but they do not establish that the interface is usable, accessible or beneficial.
20. Proposed Pik UX design standards
The following standards are proposed for the future design system.
ID	Standard	Proposed requirement
P29-UX-001	User-centred design	Validate designs against real user needs
P29-UX-002	Navigation consistency	Keep primary navigation predictable
P29-UX-003	System feedback	Communicate important action outcomes
P29-UX-004	Error prevention	Prevent avoidable mistakes
P29-UX-005	Error recovery	Explain errors and available recovery
P29-UX-006	Recognition over recall	Keep relevant information visible
P29-UX-007	Progressive disclosure	Introduce complexity when relevant
P29-UX-008	Consent clarity	Explain information sharing before confirmation
P29-UX-009	Privacy discoverability	Make privacy controls easy to locate
P29-UX-010	Reversibility	Support undo or cancellation where practical
P29-UX-011	Accessibility	Adopt WCAG 2.2 AA as a proposed cross-platform benchmark, with Android-specific testing
P29-UX-012	Touch usability	Target at least 48 × 48 dp for Android interactive controls
P29-UX-013	Notification autonomy	Provide granular user-controlled notifications
P29-UX-014	Plain language	Avoid unnecessary technical and psychological jargon
P29-UX-015	AI transparency	Distinguish AI-generated content from user-authored content
P29-UX-016	Commercial transparency	Clearly label sponsored recommendations
P29-UX-017	Financial clarity	Show expense terms before agreement
P29-UX-018	Safety accessibility	Keep essential safety actions discoverable
P29-UX-019	Cognitive accessibility	Use predictable interactions and understandable content
P29-UX-020	Cross-pillar consistency	Use shared components and common interaction rules
WCAG 2.2 AA is a proposed product benchmark here, not a claim that the entire Android application is automatically covered by web conformance testing. Native Android interfaces need appropriate platform-specific evaluation as well.
21. Proposed UX design and research experiments
Experiment	Objective	Evaluation
P29-E01 — Navigation architecture	Compare alternative primary navigation structures	Tree testing and task success
P29-E02 — Onboarding length	Compare minimal and progressive onboarding	Completion, comprehension and abandonment
P29-E03 — Profile information hierarchy	Test how users understand profile sections	Findability and comprehension
P29-E04 — Connection states	Test understanding of connection lifecycle	State-recognition accuracy
P29-E05 — Privacy controls	Test visibility and comprehension of audience controls	Task success and privacy understanding
P29-E06 — Expense agreements	Test whether users understand financial obligations	Agreement comprehension
P29-E07 — Notification controls	Compare category-level and frequency-level settings	Control comprehension and satisfaction
P29-E08 — AI draft interface	Test understanding of generated versus sent content	User comprehension and correction
P29-E09 — Accessibility	Test representative tasks with assistive technologies	Accessibility task completion
P29-E10 — Progressive disclosure	Compare staged and fully expanded interfaces	Task performance and perceived complexity
P29-E11 — Error recovery	Test undo, cancellation and correction patterns	Recovery success
P29-E12 — Community discovery	Test information organisation and search	Findability and relevance
Experiments should include different levels of digital literacy, language preference, device capability and accessibility needs.
22. Decisions requiring product-owner approval
Decision ID	Proposed decision	Status
P29-D01	Adopt human-centred design as the product-wide UX methodology	Pending
P29-D02	Evaluate usability through effectiveness, efficiency and satisfaction	Pending
P29-D03	Organise navigation around user intentions	Pending
P29-D04	Keep the ten pillars as ownership domains rather than automatically making all ten primary navigation destinations	Pending
P29-D05	Use progressive disclosure for complex optional capabilities	Pending
P29-D06	Keep essential privacy information visible at decision points	Pending
P29-D07	Use a shared design system	Pending
P29-D08	Follow Android interaction and accessibility conventions where appropriate	Pending
P29-D09	Use 48 × 48 dp as the baseline interactive target size	Pending
P29-D10	Adopt WCAG 2.2 AA as a proposed accessibility benchmark	Pending
P29-D11	Support multilingual and cognitive accessibility	Pending
P29-D12	Require clear system feedback for consequential actions	Pending
P29-D13	Provide undo and recovery where feasible	Pending
P29-D14	Separate acknowledgement from agreement in financial workflows	Pending
P29-D15	Make notification categories independently configurable	Pending
P29-D16	Prohibit engagement-driven notification pressure	Pending
P29-D17	Make permission requests contextual	Pending
P29-D18	Require AI-generated content transparency	Pending
P29-D19	Require user review before AI-generated communications are sent	Pending
P29-D20	Prohibit dark patterns	Pending
P29-D21	Evaluate usability before major releases	Pending
P29-D22	Include accessibility testing in release readiness	Pending
P29-D23	Prohibit experimentation that weakens privacy or safety controls	Pending
P29-D24	Measure task success rather than relying on engagement alone	Pending
P29-D25	Make essential Trust controls consistently accessible	Pending
23. Research gaps
Gap ID	Research question
P29-G01	Which primary navigation model is easiest for Pik's target users?
P29-G02	How many primary navigation destinations can users comfortably understand in Pik's context?
P29-G03	Which onboarding information is genuinely necessary?
P29-G04	How do Indian users understand Pik's ten product pillars?
P29-G05	Which features should use progressive disclosure?
P29-G06	Which profile questions create unnecessary cognitive burden?
P29-G07	How should multilingual content be organised?
P29-G08	What accessibility barriers appear on commonly used Android devices?
P29-G09	Which notification categories users value most?
P29-G10	What notification frequency is acceptable to different user groups?
P29-G11	How should the application support low-bandwidth environments?
P29-G12	How should users understand AI-generated suggestions?
P29-G13	Which privacy controls are difficult to discover?
P29-G14	Which interaction patterns cause accidental sharing?
P29-G15	What is the best approach for displaying complex connection states?
P29-G16	How should community governance information be presented?
P29-G17	How can financial agreements be made understandable without oversimplification?
P29-G18	Which visual and interaction patterns work best for users with cognitive disabilities?
P29-G19	How should accessibility be tested across regional languages?
P29-G20	What is the appropriate balance between custom Pik design and native Android conventions?
24. UX risk register
Risk ID	Risk	Required mitigation
P29-R01	Too many features overwhelm users	Clear hierarchy and progressive disclosure
P29-R02	Navigation becomes inconsistent	Shared information architecture
P29-R03	Users misunderstand connection states	Explicit labels and transitions
P29-R04	Accidental publication or sharing	Audience confirmation and visible permissions
P29-R05	Inaccessible touch controls	Android accessibility testing
P29-R06	Poor cognitive accessibility	Plain language and predictable interactions
P29-R07	Notification fatigue	Granular controls and quiet hours
P29-R08	Users mistake AI drafts for sent messages	Distinct visual states and manual sending
P29-R09	Users misunderstand expense obligations	Explicit agreement and status labels
P29-R10	Users cannot locate safety controls	Consistent, prominent access
P29-R11	Dark patterns undermine trust	Formal ethical design review
P29-R12	Overly long onboarding reduces completion	Minimum necessary onboarding
P29-R13	Poor translation changes meaning	Native-language review and testing
P29-R14	Users cannot recover from mistakes	Undo and correction workflows
P29-R15	Commercial goals distort interface design	Independent user-benefit evaluation
P29-R16	Visual complexity reduces comprehension	Hierarchy and usability testing
P29-R17	Custom gestures exclude some users	Alternative accessible controls
P29-R18	Privacy settings are difficult to understand	Contextual explanations and testing
P29-R19	A/B testing introduces harmful pressure	Ethical experiment approval
P29-R20	Design consistency becomes excessive uniformity	Shared foundations with appropriate pillar-specific interactions
25. Final recommendations
The research leads to fifteen recommendations for Pik.
1. Adopt ISO 9241-210 human-centred design principles throughout the product lifecycle.
2. Organise interfaces around users' intentions, not internal organisational structures.
3. Preserve the ten-pillar architecture without forcing all pillars into primary navigation.
4. Use progressive disclosure for optional and complex capabilities.
5. Reduce unnecessary memory and attention demands.
6. Make important system states visible and understandable.
7. Use clear confirmation and recovery for consequential actions.
8. Design Android interfaces around reliable touch, native conventions and accessibility.
9. Establish accessibility as a release requirement.
10. Make onboarding useful without demanding excessive personal information.
11. Give users control over notification frequency and timing.
12. Make privacy, consent and safety controls easy to find.
13. Clearly distinguish AI suggestions from user-authored and user-sent content.
14. Prohibit manipulative interface patterns and engagement pressure.
15. Measure UX through task success, accessibility, satisfaction and user control—not screen time alone.
26. Scientific and standards evidence register
Source	Contribution	Evidence status
ISO 9241-210:2019	Human-centred design lifecycle and principles	International standard; current version confirmed by ISO
Nielsen's 10 Usability Heuristics	Interaction design evaluation principles	Established professional heuristic framework
WCAG 2.2	Accessibility success criteria	W3C Recommendation
Android Accessibility Guidance	Touch targets and Android accessibility	Official platform guidance
Hick's Law research review	Choice and reaction-time theory	Established theory with application limitations
CHI 2020 Hick's Law paper	Critical evaluation of simplistic HCI applications	Peer-reviewed HCI research
Stothart et al. (2015)	Attentional cost of mobile notifications	Experimental study
Ohly and Bastin (2023)	Notification interruptions and performance	Field experiment
Fournier et al. (2026)	Social-media notification effects on cognitive processing	Recent experimental research
FTC (2022)	Dark patterns and consumer protection	Regulatory research report
GOV.UK usability testing guidance	Practical user research methodology	Official service-design guidance
Primary sources
- ISO 9241-210:2019 — Human-centred design.
- Nielsen's 10 Usability Heuristics.
- W3C Web Content Accessibility Guidelines 2.2.
- Android Accessibility Guidance.
- How Relevant is Hick's Law for HCI?.
- The Attentional Cost of Receiving a Cell Phone Notification.
- Effects of Task Interruptions Caused by Notifications.
- Attention Hijacked: How Social Media Notifications Disrupt Cognitive Processing.
- FTC — Bringing Dark Patterns to Light.
- GOV.UK — Moderated Usability Testing.
27. Prompt 29 completion status
PROMPT 29 — COMPLETED
Human-Computer Interaction, UX Psychology, Usability and Behavioural Design
Deliverable	Status
HCI foundations	Reviewed
Human-centred design	Reviewed
Usability principles	Reviewed
Cognitive psychology and cognitive load	Reviewed
Information architecture	Proposed
Progressive disclosure	Reviewed
Onboarding	Proposed
Interaction design and feedback	Reviewed
Design systems	Proposed
Android-first UX	Reviewed
Accessibility	Reviewed
Questionnaire UX	Reviewed
Notifications and interruptions	Reviewed
Privacy and consent UX	Reviewed
Ethical behavioural design	Reviewed
AI interaction design	Reviewed
Ten-pillar UX mapping	Completed
UX research methods	Defined
Metrics and evaluation	Proposed
Experiments	Defined
Decisions and research gaps	Documented
Risk register	Defined
Scientific approval: Pending

Product-owner approval: Pending

Representative-user testing: Not conducted

Android accessibility audit: Not conducted

Pik-specific usability experiments: Not conducted

Design system approval: Pending

Technical implementation: Not authorised
Key conclusion: Pik's complexity should exist in its capabilities, not in the user's experience of using them. A successful interface will make powerful features feel understandable, predictable and safe while preserving individual autonomy.
Next — Stage 3, Prompt 30
Psychometrics, Questionnaire Science, Measurement Validity and Adaptive Assessment

The next report will examine:
- Questionnaire construction and measurement theory.
- Reliability and validity.
- Construct operationalisation.
- Likert scales and response formats.
- Item Response Theory (IRT).
- Computerised Adaptive Testing (CAT).
- Bayesian measurement and uncertainty.
- Differential Item Functioning (DIF).
- Cross-cultural and multilingual measurement.
- Personality and preference questionnaires.
- Profile confidence versus profile completeness.
- Adaptive question selection and stopping rules.
- Bias, fairness and privacy.
- Scientific safeguards for Pik's evolving profile and recommendation systems.
No application code will be written during this research stage.

Next
STAGE 3 — SCIENTIFIC AND RESEARCH VALIDATION
