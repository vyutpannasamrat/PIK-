PROMPT 36 — PIK AI, PIK PULSE AND PIK TRUST UX
Objective: Specify how AI assistance, recommendation explanations, user feedback, ranking controls, safety warnings, verification, moderation, privacy dashboards and security notifications appear to users. Define transparency, consent prompts, explainability, correction mechanisms, override controls and appeal journeys.

Product: Pik — Pik Prema Ishq Kadal
Scope: Pik AI, Pik Pulse and Pik Trust
Deliverable: Detailed UX and interaction specification. No application code.
1. Purpose and design philosophy
Pik AI, Pik Pulse and Pik Trust are three distinct capabilities that must work together without becoming one opaque intelligence system.

Their responsibilities differ:
Pillar	Primary responsibility	User-facing question
Pik AI	Generative assistance	"How can Pik help me?"
Pik Pulse	Discovery and recommendations	"Why am I seeing this?"
Pik Trust	Safety, verification and protection	"How can I stay in control and get help?"
1.1 Pik AI
Pik AI provides user-initiated assistance, including:
- Drafting and rewriting.
- Conversation suggestions based on permitted context.
- Translation.
- Transcription.
- Summarisation.
- Goal and activity organisation.
- Personalised explanations.
- Optional planning assistance.
- Help understanding Pik features.
AI must not impersonate users, send messages autonomously, publish content autonomously or make relationship decisions.
1.2 Pik Pulse
Pik Pulse determines which eligible content, people, activities and experiences may be recommended.

Its UX must expose:
- Recommendation reasons.
- Preference controls.
- Feedback mechanisms.
- Ranking controls.
- Content diversity controls.
- Sensitive recommendation boundaries.
- Personalisation settings.
1.3 Pik Trust
Pik Trust handles:
- Identity and profile verification.
- Safety warnings.
- Reporting.
- Blocking and restrictions.
- Moderation outcomes.
- Appeals.
- Privacy and security dashboards.
- Account security notifications.
The interface must distinguish verification from honesty, moderation from punishment, and security warnings from unsupported accusations.
2. Unified information architecture
2.1 Entry points
Pik AI, Pik Pulse and Pik Trust

Three distinct capabilities with shared governance
Pik AI

Assistance
Pik Pulse

Discovery
Pik Trust

Protection
SHARED CONTROL SURFACES
AI and data permissions
Recommendation controls
Privacy dashboard
Safety and security centre
Reports and appeals
Account controls
2.2 Navigation placement
Recommended entry points:
- AI assistant accessible from relevant screens and a dedicated AI area.
- Recommendation explanations available directly on recommendation cards.
- Recommendation preferences available from Explore, Discover and Social.
- Trust Centre accessible from Settings, profiles, conversations and safety-sensitive interactions.
- Privacy dashboard accessible from Settings.
- Verification status visible on profiles and account settings.
A user should not need to enter Settings to find an urgent block or report action.
3. Screen inventory
Screen ID	Screen	Purpose
APT-UX-001	AI landing	Introduce AI assistance
APT-UX-002	AI conversation	Interact with assistant
APT-UX-003	AI context selection	Choose permitted context
APT-UX-004	AI consent prompt	Explain processing and permissions
APT-UX-005	AI draft preview	Review generated content
APT-UX-006	AI editing	Modify generated content
APT-UX-007	AI output explanation	Explain limitations and sources
APT-UX-008	AI history	Manage prior interactions
APT-UX-009	AI settings	Configure AI capabilities
APT-UX-010	AI feedback	Submit feedback
PLS-UX-001	Pulse landing	Discover recommended content
PLS-UX-002	Recommendation detail	Explain recommendation
PLS-UX-003	Why this recommendation	Show contributing factors
PLS-UX-004	Recommendation preferences	Configure interests
PLS-UX-005	Ranking controls	Control recommendation behaviour
PLS-UX-006	Content diversity settings	Configure discovery diversity
PLS-UX-007	Recommendation feedback	Provide feedback
PLS-UX-008	Personalisation dashboard	Review recommendation data
PLS-UX-009	Reset recommendations	Reset eligible personalisation
PLS-UX-010	Sensitive content controls	Restrict categories
TRU-UX-001	Trust Centre	Central safety and security entry
TRU-UX-002	Verification overview	Explain verification
TRU-UX-003	Verification process	Complete a verification flow
TRU-UX-004	Verification result	Display status
TRU-UX-005	Safety warning	Explain a safety concern
TRU-UX-006	Report centre	Submit a report
TRU-UX-007	Report category	Select report reason
TRU-UX-008	Report evidence	Add optional supporting material
TRU-UX-009	Report confirmation	Confirm submission
TRU-UX-010	Report status	Review report progress
TRU-UX-011	Moderation decision	Explain an action
TRU-UX-012	Appeal submission	Challenge a decision
TRU-UX-013	Appeal status	Track an appeal
TRU-UX-014	Block and restriction settings	Manage blocked accounts
TRU-UX-015	Privacy dashboard	Review personal data controls
TRU-UX-016	Data permissions	Review consent
TRU-UX-017	Security dashboard	Review account security
TRU-UX-018	Security notification	Explain security events
TRU-UX-019	Login sessions	Manage active sessions
TRU-UX-020	Account recovery	Recover account access
PART A — PIK AI UX
4. AI onboarding and first-use experience
4.1 First-use objective
The first AI interaction must establish:
1. What Pik AI can do.
2. What it cannot do.
3. What information it needs.
4. Whether it uses the current screen's context.
5. Whether information is shared with external AI providers.
6. How users can correct or delete applicable AI interaction history.
4.2 First-use journey
1. User selects Pik AI.
2. Pik displays a short introduction.
3. User reviews the available capabilities.
4. User reviews privacy and context controls.
5. User selects a task.
6. Pik asks for context only if needed.
7. User submits a request.
8. AI generates an output.
9. User reviews and edits the result.
10. User decides whether to use it.
4.3 AI introduction screen
Suggested layout:
Meet Pik AI
Get help with everyday communication, planning and organisation.
What Pik AI can help with
- Draft and improve messages.
- Translate and explain text.
- Organise goals and plans.
- Summarise content you choose to share.
- Suggest activities and conversation starters.
You remain in control

Pik AI does not send messages, publish posts or make decisions on your behalf.

AI outputs can be inaccurate. Review important information before acting on it.
5. AI task selection
Avoid presenting AI as a blank chatbot with no indication of its capabilities.

Offer task-specific entry points.
5.1 Suggested AI tasks
Task	Description
Write something	Draft a message or caption
Improve writing	Adjust tone, clarity or grammar
Translate	Translate user-provided text
Explain something	Explain selected content
Summarise	Summarise selected permitted content
Plan an activity	Organise an experience
Organise goals	Structure a user-defined goal
Generate ideas	Suggest activities or topics
Understand Pik	Explain product functionality
5.2 Task selection interaction
When the user selects a task:
1. Show the expected input.
2. Explain whether context is required.
3. Offer manual entry.
4. Offer optional permitted context.
5. Provide an explicit Generate action.
The interface should not silently attach conversation history, profile data or private memories.
6. AI context selection and consent
6.1 Context categories
Potential context sources:
- Text entered directly.
- Selected message.
- Selected profile information.
- Selected interests.
- Selected shared plan.
- Selected goal.
- Selected memory.
- Selected public content.
Each context source must have a defined purpose and access boundary.
6.2 Context selection screen
Choose what Pik AI can use

Illustrative interaction. Nothing is selected by default.
[ ] Text I enter here
[ ] Interests I select
[ ] This shared plan
[ ] This message I select
Selected context

0
Private reflections, unrelated chats and other data remain excluded unless separately and explicitly supported by a future permission.
6.3 Consent rules
- Context selection must be purpose-specific.
- Consent must be revocable where ongoing access is involved.
- One-time context use must not silently become permanent access.
- AI use must not bypass the underlying data's sharing permissions.
- Private data must not be included merely because it is technically accessible.
- Third-party processing must be disclosed accurately.
6.4 Private chat restrictions
Pik AI must not silently analyse private conversations to infer:
- Love or attraction.
- Loyalty.
- Cheating.
- Honesty.
- Emotional state.
- Sexual interest.
- Mental health.
- Relationship quality.
- Consent.
User-selected text may be processed for a narrowly defined task, such as translation or rewriting, but this does not authorise unrelated inference.
7. AI generation and output UX
7.1 Generation states
State	Interface behaviour
Idle	Ready for request
Preparing	Validate input and permissions
Generating	Show progress
Completed	Display output
Partial	Explain incomplete output
Failed	Explain failure and offer retry
Cancelled	Stop generation where possible
Restricted	Explain why the request cannot be completed
Expired	Explain that the output or context is no longer available
7.2 Output presentation
Every AI output should offer appropriate controls:
- Edit.
- Regenerate.
- Copy.
- Discard.
- Ask for a revision.
- View relevant limitations.
- Report a problem.
Where external facts are provided, show sources or clearly indicate when a statement has not been independently verified.
7.3 AI message draft example
AI-generated draft
Review required
"Hey! I came across this place and thought it might be interesting. Would you like to check it out sometime?"

Generated from the text and preferences you selected. Not sent.
Copy
Edit
Regenerate
Discard
The actual send action remains in the originating Chat composer and must be initiated by the user.
7.4 AI tone controls
Allow users to select writing characteristics such as:
- Friendly.
- Formal.
- Casual.
- Concise.
- Detailed.
- Playful.
- Warm.
- Professional.
These are output-style choices, not psychological personality classifications.
8. AI corrections, feedback and overrides
8.1 Correction mechanisms
Users should be able to:
- Correct misunderstood names or facts.
- Clarify the intended meaning.
- Change the tone.
- Remove unwanted context.
- Ask for a shorter or longer response.
- Request a different suggestion.
- Report inappropriate output.
8.2 Feedback categories
- Incorrect information.
- Irrelevant suggestion.
- Inappropriate content.
- Privacy concern.
- Unclear explanation.
- Unwanted tone.
- Technical problem.
- Other.
8.3 Feedback flow
1. User selects feedback.
2. Chooses a category.
3. Optionally adds a description.
4. Reviews the information being submitted.
5. Submits.
6. Receives confirmation.
Feedback submission must not silently include unrelated private conversations.
9. AI limitations and safety warnings
9.1 When to show a warning
Show a contextual warning when:
- The user requests a diagnosis.
- The user requests certainty about another person's intentions.
- The model provides uncertain factual information.
- The output may be used in a high-stakes situation.
- The system cannot access the required source.
- The request exceeds available permissions.
9.2 AI safety copy
Pik AI can make mistakes

Pik AI generates suggestions based on the information available to it. It cannot reliably determine another person's thoughts, feelings, intentions or honesty.

Use your own judgement, review important information and decide what you want to do.

Pik AI will not send messages or take actions on your behalf.
9.3 AI refusal UX
A refusal should:
- State the limitation briefly.
- Avoid shaming the user.
- Explain what can be supported instead.
- Avoid revealing internal safety mechanisms.
- Preserve access to unrelated product functionality.
PART B — PIK PULSE UX
10. Recommendation experience
Pik Pulse should make discovery feel relevant while allowing users to understand and control personalisation.
10.1 Recommendation surfaces
- Discover people.
- Social feed.
- Stories and short videos.
- Communities.
- Places and activities.
- Events and festivals.
- Games and experiences.
10.2 Recommendation card
A recommendation card should contain:
1. Content or profile.
2. Relevant description.
3. Recommendation explanation.
4. Save or dismiss action.
5. Feedback control.
6. Optional personalisation controls.
10.3 Why this recommendation?
Example:
Why you're seeing this
Matches an interest you selected
Related to a category you follow
Relevant to the location you selected
These are recommendation factors, not guarantees of suitability or personal compatibility.
10.4 Recommendation explanation requirements
Explanations must:
- Identify actual factors used.
- Use understandable language.
- Avoid invented reasons.
- Avoid revealing another user's private data.
- Distinguish direct preferences from inferred behavioural signals.
- Provide a way to correct inaccurate preferences.
11. Recommendation feedback
11.1 Feedback actions
- Interested.
- Not interested.
- Show less like this.
- Show more like this.
- Not relevant.
- Already seen.
- Hide.
- Report.
These actions must have distinct meanings.

For example, "Not interested" should not automatically mean that the user wants to block a person.
11.2 Feedback journey
1. User opens the recommendation menu.
2. Selects an action.
3. Pik applies the action or explains its consequences.
4. User receives visible confirmation.
5. User may undo where appropriate.
11.3 Undo
For reversible feedback:
- Show a short confirmation.
- Offer Undo.
- Preserve the prior state until the action is finalised where feasible.
Blocking and reporting must remain distinct and must not be undone by a generic recommendation reset.
12. Ranking and personalisation controls
12.1 User-controlled settings
Potential controls:
- Interest categories.
- Preferred content types.
- Discovery distance.
- Recommendation frequency.
- Content sensitivity.
- Repeated-content reduction.
- Diversity preferences.
- Personalisation pause.
- Recommendation reset.
12.2 Recommendation control example
Your recommendation preferences

Illustrative controls; final options require research and owner approval.

Recommendation balance
More personalised
Balanced discovery
More diverse discovery
[x] Reduce repeated recommendations
[ ] Pause personalisation
Selected settings: balanced; repeated content reduction on; personalisation active.
12.3 Personalisation pause
When paused:
- Explain which personalisation signals stop being used.
- Explain which baseline eligibility and safety rules still apply.
- Do not imply that all ranking or content ordering stops.
- Allow the user to resume.
The exact meaning of "pause" must match actual system behaviour.
12.4 Reset recommendations
Reset should explain:
- Which preferences or history will be reset.
- Which account settings remain unchanged.
- Whether reset affects recommendations immediately or progressively.
- Whether the action can be reversed.
Resetting recommendations must not delete user content, conversations or connections.
13. Recommendation transparency and boundaries
Pik Pulse must not expose another person's private behaviour as an explanation.

Examples of prohibited explanations:
- "They viewed your profile repeatedly."
- "They are emotionally interested in you."
- "They are likely to be loyal."
- "They are hiding something."
- "Their response time indicates attraction."
Recommendation explanations must not turn platform activity into psychological claims.
13.1 Paid and sponsored content
If commercial recommendations are introduced:
- Clearly label sponsored content.
- Explain relevant commercial ranking factors.
- Do not disguise advertising as organic recommendation.
- Do not allow payment to override safety or eligibility.
- Provide appropriate ad preference controls.
- Maintain separation between commercial and organic ranking.
PART C — PIK TRUST UX
14. Trust Centre
The Trust Centre is the central destination for user protection, privacy and account security.
14.1 Trust Centre landing screen
Pik Trust Centre
Manage your safety, privacy and account protection.
Verification

Review verification status
Reports

Submit and track reports
Privacy

Manage permissions
Security

Protect account access
Quick actions
- Block an account.
- Report a problem.
- Review active sessions.
- Manage data permissions.
15. Verification UX
15.1 Verification purpose
Verification provides evidence that a specific verification process was completed.

It does not prove:
- Honesty.
- Character.
- Loyalty.
- Safety in all circumstances.
- Relationship intentions.
- Identity beyond the scope of the verification method.
15.2 Verification categories
Potential verification types:
- Email verification.
- Phone verification.
- Profile photo verification.
- Identity document verification.
- Other approved verification mechanisms.
These methods have different assurance levels and must not be represented as equivalent.
15.3 Verification journey
1. User opens Verification.
2. Reviews the available method.
3. Reads the purpose and data-use explanation.
4. Selects a method.
5. Reviews the information required.
6. Explicitly consents.
7. Completes the verification process.
8. Receives a pending or completed status.
9. Reviews the outcome.
10. Can request help or appeal an eligible decision.
15.4 Verification status
Status	Meaning
Not started	No process initiated
Pending	Awaiting processing
Verified	Specified process passed
Unsuccessful	Specified process did not pass
Expired	Verification no longer valid
Rejected	Submission did not meet requirements
Under review	Additional assessment required
Withdrawn	User withdrew where permitted
15.5 Profile badge UX
The profile badge must describe the method accurately.

Examples:
- Phone verified.
- Photo verified.
- Identity document verified.
Avoid a universal "100% genuine" badge.
15.6 Verification privacy
Before collecting sensitive verification material, explain:
- What is collected.
- Why it is collected.
- Who processes it.
- How long it is retained.
- Whether third parties are involved.
- How users can request deletion, subject to applicable legal obligations.
Verification data should not become a general-purpose profile attribute or recommendation signal without a separately justified and disclosed purpose.
16. Safety warnings
16.1 Warning categories
- Suspicious account activity.
- Reported content.
- Potential impersonation.
- Potential scam indicators.
- Unsafe external links.
- Unusual account access.
- Community rule violations.
- Content restrictions.
- Age eligibility restrictions.
A warning must be based on an actual supported signal or policy event, not speculative profiling.
16.2 Warning presentation
Safety reminder
Be cautious when someone requests money, sensitive personal information or access to your accounts.

Pik cannot guarantee that every account or interaction is safe.
Available actions
- Review safety guidance.
- Report this interaction.
- Block this account.
- Dismiss.
16.3 Warning rules
- Avoid declaring a person fraudulent without a substantiated decision.
- Explain what triggered a system-generated warning when safe to do so.
- Do not expose sensitive reporter information.
- Allow users to report false or misleading warnings.
- Keep warnings proportionate to the actual risk.
17. Reporting journey
17.1 Report entry points
Users should be able to report:
- A profile.
- A message.
- A post.
- A Story.
- A comment.
- A group.
- A community.
- An account security issue.
- A safety incident.
17.2 Report categories
Potential categories:
- Harassment or bullying.
- Threats or intimidation.
- Impersonation.
- Spam.
- Scam or fraudulent activity.
- Unwanted sexual content.
- Non-consensual content.
- Hate or discriminatory content.
- Underage account or age-related concern.
- Privacy violation.
- Other policy violation.
17.3 Report flow
1. Select report target — Choose the content or account.
2. Choose a reason — Select the closest applicable category.
3. Provide details — Add optional explanation.
4. Add evidence — Select relevant evidence where appropriate.
5. Review privacy — Understand what will be submitted.
6. Submit — Send the report.
7. Confirmation — Receive a report reference.
8. Follow up — Review eligible status updates.
17.4 Report confirmation
The confirmation should explain:
- Report submitted.
- Reference number.
- What happens next at a high level.
- Whether the reported person is notified, if applicable.
- How to access support.
- How to block the reported account.
Never promise a particular moderation outcome or resolution time unless an operational service-level commitment exists.
17.5 Evidence handling
Evidence collection should be proportionate.
- User selects relevant material.
- Show exactly what will be attached.
- Avoid automatically submitting unrelated chat history.
- Explain any retention limitations.
- Restrict access to authorised moderation personnel and systems.
18. Moderation outcome UX
18.1 Moderation states
State	Meaning
Received	Report submitted
Queued	Awaiting review
In review	Under assessment
Action taken	A policy action was applied
No action	Available evidence did not establish a violation
More information needed	Additional information required
Closed	Case completed
Appealed	Decision challenged
Reopened	Eligible case reopened
18.2 User-facing outcome
The report owner should receive an appropriate status update without disclosure of another user's confidential account information.

Example:
Report update
Review completed
Your report has been reviewed. Appropriate action was taken under Pik's policies.

For privacy and safety reasons, we may not be able to share details about another account.
18.3 Moderation action notification
Where a user is subject to moderation, the notice should explain:
- Which policy area was involved.
- What content or behaviour was considered.
- The action applied.
- The duration, where relevant.
- Whether the action is temporary or permanent.
- How to appeal.
- What functionality remains available.
18.4 Proportionate moderation
Possible actions, subject to policy:
- Content removal.
- Content restriction.
- Warning.
- Temporary feature restriction.
- Temporary account suspension.
- Account termination.
The UI must not describe an automated detection as a final human-reviewed finding if no human review occurred.
19. Appeal journey
19.1 Appeal entry points
- Moderation decision screen.
- Account restriction notification.
- Report outcome, where an eligible appeal is supported.
- Trust Centre.
19.2 Appeal flow
1. User opens the decision.
2. Reviews the reason and applicable policy.
3. Selects Appeal.
4. Explains the disagreement.
5. Adds optional supporting information.
6. Reviews the submission.
7. Submits.
8. Receives an appeal reference.
9. Reviews the appeal status.
10. Receives the outcome.
19.3 Appeal states
- Not eligible.
- Draft.
- Submitted.
- Under review.
- Additional information requested.
- Decision upheld.
- Decision modified.
- Decision reversed.
- Closed.
19.4 Appeal fairness
- Provide a meaningful explanation.
- Provide a route to contest mistakes.
- Avoid requiring unnecessary personal data.
- Apply consistent appeal eligibility rules.
- Use appropriate independent review for serious or consequential decisions.
- Preserve an audit trail.
20. Block and restriction UX
20.1 Block action
The block control should be available from:
- Profiles.
- Chats.
- Group member information, where appropriate.
- Report confirmation.
- Trust Centre.
20.2 Block confirmation
Explain the practical consequences, such as:
- The blocked account cannot contact the user through covered Pik surfaces.
- Certain profile or content interactions may be restricted.
- Existing group interactions may need separate handling.
- The block can be reviewed in Settings.
Do not expose the user's private reason for blocking to the blocked account.
20.3 Blocked accounts list
Display:
- Account name and identifier.
- Date blocked.
- Unblock action.
- Report history shortcut, where permitted.
Unblocking must not automatically recreate a connection or restore previously removed permissions.
21. Privacy dashboard
21.1 Purpose
The Privacy Dashboard gives users a clear view of how their information is controlled.
21.2 Proposed sections
Section	Controls
Profile visibility	Who can view profile information
Discovery	Who can discover the user
Location	Location permission and sharing
AI context	Context permissions
Recommendation data	Personalisation settings
Social visibility	Post and Story audiences
Chat privacy	Read receipts, presence and related controls
Memories	Private and shared content
Connected accounts	External integrations
Data export	Request an export
Data deletion	Request eligible deletion
Consent history	Review relevant permission choices
21.3 Privacy dashboard design
Your privacy controls
Profile visibility
Configured
Location permissions
Review
AI context permissions
Review
Recommendation personalisation
Review
Data export and deletion
Available
21.4 Privacy change confirmation
For meaningful privacy changes:
1. Explain the current setting.
2. Explain the new setting.
3. Identify affected features.
4. Confirm the action.
5. Display the resulting state.
A privacy control must not use ambiguous labels such as "enhanced experience" when the actual behaviour is data sharing.
22. Security dashboard and notifications
22.1 Security dashboard
Include:
- Recent login activity.
- Active sessions.
- Recognised devices, where supported.
- Account recovery methods.
- Password or authentication settings.
- Two-factor authentication status, if supported.
- Connected external accounts.
- Recent security alerts.
22.2 Security notification categories
- New login.
- New device.
- Password changed.
- Recovery method changed.
- Authentication setting changed.
- Connected account added or removed.
- Suspicious access event.
- Account recovery initiated.
22.3 Security notification example
New sign-in to your Pik account

A sign-in to your account was detected from a device that may not be familiar.

If this was you, no action may be required.

If you do not recognise this activity, review your active sessions and secure your account.

Review account security
22.4 Session management
Users should be able to:
- View active sessions.
- Review relevant device information.
- Sign out a selected session.
- Sign out other sessions.
- Review recent account activity.
Avoid displaying more precise location information than is necessary to help identify a session.
23. Cross-pillar integration rules
Integration	Allowed UX	Boundary
AI → Chat	Draft and rewrite	User manually sends
AI → Social	Caption and post assistance	User manually publishes
AI → Explore	Planning assistance	User approves plan
AI → Grow	Goal organisation	User owns goal
AI → Trust	Explain policy and settings	No autonomous moderation decision
Pulse → Discover	Recommend eligible profiles	No sensitive trait inference
Pulse → Social	Rank eligible content	Explain and control ranking
Pulse → Explore	Recommend places and activities	Use permitted preferences
Pulse → Grow	Suggest relevant activities	No coercive habit pressure
Trust → Chat	Block, report and safety warnings	Clear consequences
Trust → Social	Content reporting and moderation	Appeal available where eligible
Trust → Discover	Verification information	Verification is not honesty
Trust → Shared plans	Safety reporting	No unsupported safety guarantees
24. Accessibility, localisation and inclusive UX
24.1 Accessibility
All three pillars should support:
- Screen-reader labels.
- Logical focus order.
- Text scaling.
- High contrast.
- Reduced motion.
- Clear touch targets.
- Keyboard and switch access where supported.
- Captions for audio/video.
- Alternatives to gesture-only actions.
- Understandable warning and error language.
24.2 AI accessibility
- Allow users to read generated output at their preferred text size.
- Support text alternatives to voice interaction.
- Do not require speech input.
- Clearly identify generated content.
- Keep error and refusal messages understandable.
24.3 Pulse accessibility
- Avoid conveying recommendation state only through colour.
- Make explanation controls discoverable.
- Support predictable focus when feeds update.
- Avoid unexpected automatic movement or video playback.
- Provide controls for motion-heavy content.
24.4 Trust accessibility
- Safety warnings must be readable and distinguishable.
- Report flows should not rely on small icons alone.
- Important moderation decisions must be available as text.
- Appeal controls must be easy to locate.
- Avoid time-limited interactions that prevent users from understanding decisions.
24.5 Localisation
The design must account for:
- English.
- Telugu.
- Hindi.
- Other Indian languages as supported.
- International languages during expansion.
Special attention is required for:
- Text expansion.
- Indian-script rendering.
- Font fallback.
- Mixed-language input.
- Telugu-English and Hindi-English code-switching.
- Date, time and currency formats.
- Cultural differences in safety and privacy language.
25. UX acceptance criteria
25.1 Pik AI
ID	Acceptance criterion
AI-AC-001	AI capabilities are explained before first use.
AI-AC-002	Users can select permitted context.
AI-AC-003	Unselected private context is not silently attached.
AI-AC-004	Generated messages are presented as drafts.
AI-AC-005	AI cannot send messages autonomously.
AI-AC-006	AI cannot publish content autonomously.
AI-AC-007	AI output can be edited, regenerated or discarded.
AI-AC-008	Relevant limitations are communicated.
AI-AC-009	Feedback does not silently include unrelated private data.
AI-AC-010	AI does not claim to know another person's internal emotional state.
AI-AC-011	Users can access applicable AI history and controls.
AI-AC-012	External processing is disclosed accurately.
25.2 Pik Pulse
ID	Acceptance criterion
PLS-AC-001	Recommendations have an accessible explanation.
PLS-AC-002	Explanations use actual contributing factors.
PLS-AC-003	Users can provide recommendation feedback.
PLS-AC-004	Not interested is distinct from block.
PLS-AC-005	Personalisation settings are accessible.
PLS-AC-006	Users can pause or reset eligible personalisation.
PLS-AC-007	Sponsored content is distinguishable.
PLS-AC-008	Private behaviour of other users is not exposed.
PLS-AC-009	Recommendation explanations avoid emotional or psychological claims.
PLS-AC-010	Feedback changes have understandable consequences.
25.3 Pik Trust
ID	Acceptance criterion
TRU-AC-001	Trust Centre is accessible from relevant surfaces.
TRU-AC-002	Verification methods are explained accurately.
TRU-AC-003	Verification does not imply honesty or safety guarantees.
TRU-AC-004	Users can report eligible content and accounts.
TRU-AC-005	Report submission displays a confirmation.
TRU-AC-006	Users can block without completing a report.
TRU-AC-007	Moderation notices explain relevant actions.
TRU-AC-008	Eligible decisions provide an appeal path.
TRU-AC-009	Appeal status is visible.
TRU-AC-010	Privacy controls are centrally accessible.
TRU-AC-011	Users can review active sessions.
TRU-AC-012	Security notifications provide actionable guidance.
TRU-AC-013	Sensitive report evidence is protected.
TRU-AC-014	Trust notifications do not expose reporter identity unnecessarily.
TRU-AC-015	Safety and security claims reflect actual system capabilities.
26. Proposed UX decision register
ID	Decision	Recommendation
P36-D01	AI entry point	Contextual entry plus dedicated assistant
P36-D02	AI first-use	Explain capabilities and limitations
P36-D03	AI context	Explicit context selection
P36-D04	AI consent	Purpose-specific consent
P36-D05	AI drafting	Draft-only, user-controlled sending
P36-D06	AI publishing	No autonomous publishing
P36-D07	AI history	Provide review and applicable deletion controls
P36-D08	AI transparency	Label generated content
P36-D09	AI limitations	Contextual warnings
P36-D10	AI feedback	User-controlled feedback
P36-D11	AI inference	Prohibit sensitive emotional and relationship inference
P36-D12	Pulse explanations	Explain actual recommendation factors
P36-D13	Pulse feedback	Provide distinct feedback actions
P36-D14	Ranking control	Provide personalisation settings
P36-D15	Personalisation pause	Explain exact effect
P36-D16	Recommendation reset	Separate from account data deletion
P36-D17	Commercial ranking	Label sponsored recommendations
P36-D18	Sensitive data	No sensitive trait inference
P36-D19	Trust Centre	Single central safety and security destination
P36-D20	Verification	Show method-specific status
P36-D21	Verification badge	No universal trustworthiness badge
P36-D22	Reports	Consistent cross-pillar report workflow
P36-D23	Evidence	Explicit user-selected evidence
P36-D24	Moderation	Explain decisions and consequences
P36-D25	Appeals	Provide meaningful eligible appeal path
P36-D26	Blocking	Accessible independent block action
P36-D27	Privacy dashboard	Centralise user-facing privacy controls
P36-D28	Security dashboard	Show sessions and security events
P36-D29	Security notifications	Provide actionable guidance
P36-D30	Accessibility	Integrate accessibility into all three pillars
P36-D31	Localisation	Support Indian multilingual UX
P36-D32	Governance	Separate AI, ranking and moderation authority
27. Research gaps
ID	Research gap	Required investigation
P36-G01	AI first-use	Test user understanding of capabilities
P36-G02	Context selection	Test comprehension of context permissions
P36-G03	AI transparency	Determine how generated content should be labelled
P36-G04	AI output trust	Measure appropriate trust calibration
P36-G05	AI feedback	Test feedback categories and reporting
P36-G06	AI history	Validate history and deletion expectations
P36-G07	AI language support	Evaluate multilingual output quality
P36-G08	Pulse explanations	Test explanation comprehension
P36-G09	Recommendation controls	Validate setting terminology
P36-G10	Ranking feedback	Test action consequences
P36-G11	Personalisation pause	Test understanding of pause behaviour
P36-G12	Recommendation diversity	Evaluate user-perceived relevance and variety
P36-G13	Sponsored content	Test advertising recognition
P36-G14	Verification comprehension	Test understanding of verification levels
P36-G15	Verification privacy	Validate data-use explanations
P36-G16	Report categories	Test category completeness
P36-G17	Report evidence	Test evidence-selection comprehension
P36-G18	Moderation outcomes	Evaluate decision explanations
P36-G19	Appeal UX	Test appeal discoverability and usability
P36-G20	Block consequences	Validate user understanding
P36-G21	Privacy dashboard	Test discoverability of controls
P36-G22	Security notifications	Test recognition and appropriate action
P36-G23	Session management	Validate session information usefulness
P36-G24	Multilingual Trust UX	Test translations and cultural clarity
P36-G25	Accessibility	Conduct assistive-technology usability tests
P36-G26	Safety warning calibration	Test whether warnings are understood without overclaiming
28. UX risk register
ID	Risk	Mitigation
P36-R01	Users overtrust AI	Clear limitations and review controls
P36-R02	Private data used unexpectedly	Explicit context selection
P36-R03	AI impersonates user	No autonomous sending
P36-R04	AI generates misleading claims	Source and uncertainty communication
P36-R05	AI infers sensitive relationship attributes	Prohibited inference boundaries
P36-R06	AI feedback leaks private content	Explicit feedback payload review
P36-R07	Recommendation explanations are fabricated	Explanation provenance checks
P36-R08	Ranking controls are misleading	Exact behavioural definitions
P36-R09	Paid content disguised as organic	Clear sponsorship labels
P36-R10	Recommendation feedback unintentionally blocks people	Distinct actions
P36-R11	Verification creates false confidence	Method-specific badges
P36-R12	Sensitive identity documents are over-retained	Retention minimisation
P36-R13	Reporting exposes users to retaliation	Confidentiality protections
P36-R14	Automated moderation is mistaken for human review	Explicit review-status labelling
P36-R15	Appeal process lacks fairness	Documented review and audit
P36-R16	Security alerts cause unnecessary panic	Calibrated warnings
P36-R17	Privacy controls are hard to find	Central dashboard
P36-R18	Blocking has unclear effects	Clear consequence explanation
P36-R19	Accessibility failures obstruct safety actions	Assistive-technology testing
P36-R20	Poor localisation changes policy meaning	Professional translation and review
P36-R21	Inaccurate warnings harm innocent users	Evidence-based thresholds and correction
P36-R22	Trust Centre implies guaranteed protection	Explicit capability boundaries
29. Recommended design and validation roadmap
Phase	Work	Deliverable
1	AI entry and context selection	AI UX prototype
2	AI drafting and output controls	Draft and revision interactions
3	AI limitations and feedback	Safety and transparency flows
4	Pulse recommendation explanations	Explanation prototype
5	Ranking and feedback controls	Personalisation dashboard
6	Trust Centre	Safety and security navigation
7	Verification and reporting	Verification and report prototypes
8	Moderation and appeals	Decision and appeal journeys
9	Privacy and security dashboards	Account-control prototypes
10	Accessibility and localisation	Tested interaction specifications
11	User research	Usability findings
12	Product-owner review	Approved UX requirements
29.1 Minimum usability scenarios
1. Ask Pik AI to draft a message.
2. Review and edit the generated draft.
3. Confirm that the AI did not send the message.
4. Select and remove context.
5. Ask AI to explain a limitation.
6. Report an inappropriate AI output.
7. Understand why a profile is recommended.
8. Mark a recommendation as irrelevant.
9. Pause recommendation personalisation.
10. Reset eligible recommendation preferences.
11. Identify sponsored content.
12. Review a verification badge and understand its limits.
13. Report a profile.
14. Block an account without reporting.
15. Review a moderation decision.
16. Submit an eligible appeal.
17. Review privacy permissions.
18. Review active account sessions.
19. Respond to a suspicious-login notification.
20. Complete core Trust Centre actions using a screen reader.
30. Reference and evidence register
The following are foundational references for the UX and governance design. They are not evidence that Pik's specific implementation has passed testing.
Source	Relevance
NIST AI Risk Management Framework	AI risk governance and trustworthiness
NIST AI RMF Playbook	Operationalising AI risk controls
W3C — WCAG 2.2	Accessible interaction and interface requirements
Android — Privacy and Security	Android privacy and security practices
Google Play — User Data Policy	User-data transparency and protection expectations
MeitY — Data Protection Framework	Indian data-protection policy context
31. Final recommendations
Pik AI
Treat AI as an assistant, not an autonomous participant in a user's social life.
- User-initiated tasks.
- Explicit context selection.
- Transparent outputs.
- Manual review.
- No autonomous communication.
- No emotional or relationship diagnosis.
Pik Pulse
Treat recommendation systems as controllable discovery infrastructure.
- Explain why content appears.
- Let users correct preferences.
- Offer meaningful feedback.
- Make sponsored placement transparent.
- Avoid sensitive inference.
- Do not equate engagement with user benefit.
Pik Trust
Treat safety and privacy as core product infrastructure.
- Accessible reporting and blocking.
- Method-specific verification.
- Clear moderation decisions.
- Meaningful appeal mechanisms.
- Central privacy controls.
- Actionable security notifications.
- Accurate claims about what Pik can and cannot protect.
Central design principle: Pik AI should assist, Pik Pulse should explain and adapt, and Pik Trust should protect. None should silently override user autonomy.
32. Prompt 36 completion and approval status
Report completed
Area	Status
AI onboarding and first use	Specified
AI context selection and consent	Specified
AI drafting and output UX	Specified
AI feedback and corrections	Specified
AI limitations and warnings	Specified
Recommendation explanations	Specified
Recommendation feedback	Specified
Ranking and personalisation controls	Specified
Verification UX	Specified
Safety warnings	Specified
Reporting workflow	Specified
Moderation outcome UX	Specified
Appeal journey	Specified
Blocking and restrictions	Specified
Privacy dashboard	Specified
Security dashboard	Specified
Accessibility and localisation	Requirements proposed
Acceptance criteria	Proposed
Decision register	Created
Research-gap register	Created
Risk register	Created
Interactive prototypes	Not completed
User validation	Not conducted
Product-owner approval	Pending
Legal, privacy and security review	Required
Technical implementation	Not authorised
Overall status: PROMPT 36 — PIK AI, PIK PULSE AND PIK TRUST UX SPECIFIED — REQUIRES PROTOTYPE VALIDATION AND OWNER APPROVAL

Development status: No application code or implementation authorisation is granted by this report.

Next
Worked for 1m 18s
STAGE 4 — USER EXPERIENCE AND INTERACTION DESIGN
