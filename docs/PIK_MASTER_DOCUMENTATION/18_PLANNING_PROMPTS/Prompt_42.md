Prompt 42 — Android application architecture
Original objective:
Design the Android application architecture, including Kotlin, Jetpack Compose, UI state management, navigation, dependency injection, networking, local persistence, background processing, media, permissions, offline support, notifications and testing. Define module boundaries, design system integration, application lifecycle handling, error recovery and accessibility.

Research scope:
- Android application structure and module boundaries.
- Kotlin and Jetpack Compose architecture.
- UI state management and unidirectional data flow.
- Navigation and deep links.
- Dependency injection.
- Networking and API integration.
- Room, DataStore and local persistence.
- Background processing and WorkManager.
- Media capture and playback.
- Runtime permissions.
- Offline-first data synchronisation.
- Push notifications.
- Application lifecycle and process recreation.
- Error recovery.
- Accessibility integration.
- Android testing strategy.
Expected output: A complete Android application architecture specification aligned with Pik's product requirements and the technical direction evaluated in Prompt 41.
The proposed technology baseline from Prompt 41 remains subject to approval. Prompt 42 will examine the Android client in greater technical depth without treating this report as authorisation to begin implementation.

The eight-stage planning process and explicit GO/NO-GO requirement remain in force. 

next
Worked for 1m 41s
Prompt 42 — Android application architecture
Stage 5 — System Architecture
 Research report


Original objective from Pik_Pre_Development_Planning.md:
Design the Android application architecture, including Kotlin, Jetpack Compose, UI state management, navigation, dependency injection, networking, local persistence, background processing, media, permissions, offline support, notifications and testing. Define module boundaries, design system integration, application lifecycle handling, error recovery and accessibility.

Expected outcome: A complete Android application architecture specification aligned with Pik's product requirements and the proposed technical direction from Prompt 41.

This prompt goes deeper into the Android client. It defines how the application should be structured, how screens and data interact, how local and remote state stay consistent, and how the app behaves through interruptions, permission changes, process death, poor connectivity and accessibility services.

It remains a research and architecture specification. It does not authorise application implementation.
1. Android architecture objectives
Pik's Android application needs to support a large product ecosystem without becoming one enormous collection of screens and tightly coupled classes.

The architecture must support:
1. Account creation, login, verification and onboarding.
2. Adaptive profile questionnaires and profile editing.
3. Discover and Connect experiences.
4. Private conversations, group chats and calls.
5. Social feeds, posts, stories, comments and media.
6. Explore, activities, festivals and date planning.
7. Grow features, shared goals, promises and memories.
8. Pik AI and recommendation interfaces.
9. Pik Pulse notifications and user controls.
10. Pik Trust, reporting, blocking and privacy controls.
11. Accessibility, localisation and multilingual content.
12. Offline use, background synchronisation and multi-device consistency.
1.1 Architectural principles
Principle	Application
Feature modularity	Each major feature has a defined module boundary
Unidirectional data flow	UI events flow towards state-changing logic; state flows back to UI
Single source of truth	Each piece of data has a clearly defined authoritative owner
Offline resilience	Appropriate user work is retained locally
Lifecycle awareness	Components survive or recover from Android lifecycle changes
Least privilege	Features request only the permissions they need
Testability	Business logic can be tested without launching the full application
Accessibility	Components support assistive technology and system settings
Design-system consistency	Shared components use centrally governed tokens and patterns
API independence	Feature logic does not depend on backend implementation details
Android's architecture recommendations emphasise separation of concerns, UI and data layers, repositories, unidirectional data flow and lifecycle-aware state management. developer.android.com+1

2. Recommended Android technology baseline
The following stack carries forward the proposed Prompt 41 direction. It is a candidate baseline, subject to validation against current Android requirements and the team's capabilities.
Layer	Proposed technology	Responsibility
Language	Kotlin	Application implementation
UI	Jetpack Compose	Declarative user interface
Design	Material 3 + Pik Design System	Shared visual language
UI state	ViewModel + StateFlow	Screen state
Async operations	Kotlin Coroutines and Flow	Concurrent and reactive work
Navigation	AndroidX Navigation	Routes, navigation and deep links
Dependency injection	Hilt	Dependency graph
Networking	Retrofit + OkHttp	HTTP communication
Serialization	Kotlin Serialization	Typed payloads
Local database	Room	Structured local data
Preferences	DataStore	Small persistent settings
Background work	WorkManager	Deferrable persistent tasks
Image loading	Coil	Image loading and caching
Camera	CameraX	Camera integration
Media	AndroidX Media3	Audio/video playback
Paging	Paging 3	Large feeds and message lists
Push	Firebase Cloud Messaging or suitable provider	Remote notifications
Testing	JUnit, Compose UI testing, Espresso where needed	Quality assurance
Performance	Macrobenchmark and Android profiling	Startup and runtime performance
Official Android documentation describes Jetpack Compose as Android's recommended modern toolkit for native UI and provides architecture guidance for building maintainable applications. developer.android.com+2

2.1 Important version-management rule
Do not select library versions from old tutorials or copy dependency versions from an unrelated project.

The project should maintain:
- A central Gradle version catalogue.
- Explicit dependency version ownership.
- Android Gradle Plugin compatibility checks.
- Kotlin and Compose compiler compatibility checks.
- Minimum and target SDK policy.
- Dependency vulnerability monitoring.
- A documented upgrade process.
The final version matrix should be verified against official release documentation immediately before implementation.
3. Application architecture and module boundaries
3.1 Layered architecture
The Android application should use three logical layers:
Presentation layer

Compose screens · UI components · ViewModels · UI state
Domain layer — optional but recommended for complex features

Use cases · domain models · business rules · repository contracts
Data layer

Repositories · remote data sources · local data sources · synchronisation
Remote

Backend APIs
Local

Room, DataStore, files
Android's guidance strongly recommends defined UI and data layers, repositories as data access points, Coroutines and Flow for communication, and an optional domain layer for complex or reusable business logic. developer.android.com+2


Presentation layer
- Displays data and handles user interaction.
- Does not directly access Room, DataStore, network clients or Firebase.
- Receives screen state from ViewModels.
- Sends user actions to the ViewModel.
Domain layer
- Holds reusable business rules.
- Defines use cases where they add clarity.
- Uses domain models that do not depend on Android UI classes.
- Avoids duplicating backend authority: critical business rules must still be enforced server-side.
Data layer
- Owns repository implementations.
- Coordinates local and remote sources.
- Handles mapping between network DTOs, database entities and domain models.
- Applies caching and synchronisation policies.
- Exposes immutable data streams and suspend operations.
3.2 Unidirectional data flow
The preferred pattern is:
1. A user performs an action.
2. The UI sends an intent/action to its ViewModel.
3. The ViewModel invokes a use case or repository.
4. The data layer performs the operation.
5. The repository exposes the resulting state.
6. The ViewModel publishes a new immutable UI state.
7. Compose recomposes the affected UI.
User action

Tap, swipe, type, submit
ViewModel

Handles action and coordinates work
Use case / Repository

Business operation and data access
New immutable UI state
Compose renders updated screen
For Pik, this avoids scattered state updates when several screens display the same information—for example, a profile's connection status appearing in discovery, chat and the connection-management area.
3.3 Screen state versus application state
These must not be confused.
State type	Examples	Owner
Local UI state	Expanded card, selected tab, temporary dialog	Compose state holder
Screen state	Loading profile, selected filters, visible messages	Screen ViewModel
Shared feature state	Active conversation, connection summary	Feature repository / scoped state
Persistent user state	Theme, language, onboarding progress	DataStore or backend
Cached domain data	Profiles, messages, saved activities	Room
Server-authoritative state	Consent, account status, expense acceptance	Backend
Avoid a single global ViewModel holding every feature's state. That creates a hidden dependency between unrelated product areas and makes lifecycle management difficult.
4. Proposed Android module architecture
Pik should use feature-oriented modularisation with shared platform modules.

The following is a proposed module catalogue, not a final Gradle project structure.
4.1 Top-level modules
Module	Responsibility
:app	Application entry point, activity and root navigation
:core:common	Common utilities and result types
:core:designsystem	Pik tokens, typography, theme and reusable components
:core:ui	Shared UI patterns and common state rendering
:core:model	Shared stable data models
:core:network	HTTP client, interceptors and serialization
:core:database	Room database and migrations
:core:datastore	Persistent settings and preferences
:core:auth	Authentication integration and session access
:core:media	Media abstractions and upload coordination
:core:notifications	Push token and notification integration
:core:analytics	Privacy-controlled event abstraction
:core:testing	Shared test fixtures and utilities
4.2 Feature modules
Feature module	Responsibilities
:feature:onboarding	Registration, age eligibility and initial setup
:feature:profile	Profile and questionnaire interface
:feature:discover	People discovery, search and filters
:feature:connect	Requests, connection status and connection portal
:feature:chat	Conversations, messages and group interfaces
:feature:social	Feed, posts, stories, comments and interactions
:feature:explore	Places, activities, dates and festivals
:feature:grow	Goals, promises, routines and memories
:feature:ai	AI assistant and recommendation interface
:feature:pulse	Notifications, preferences and activity summaries
:feature:trust	Reporting, blocking, verification and privacy controls
:feature:settings	Account settings and application preferences
4.3 Dependency direction
The desired dependency structure is:
- :app composes features and shared infrastructure.
- Feature UI modules depend on their own data/domain abstractions and shared core modules.
- Core modules must not depend on feature modules.
- One feature must not import another feature's implementation internals.
- Cross-feature operations use explicit interfaces or navigation contracts.
- Infrastructure implementations remain behind interfaces where substitution or isolated testing matters.
Example: The chat feature may need to show a user's profile preview. It should request an authorised profile summary through a defined interface rather than importing the profile screen's ViewModel or database DAO.
4.4 Avoiding over-modularisation
Modularisation has costs:
- More Gradle configuration.
- More build graph complexity.
- More interface and model management.
- More module-level testing.
- Greater temptation to create artificial abstractions.
Start with the modules that establish real ownership boundaries. Split a module when independent testing, dependency control, team ownership or build performance justifies it.
5. UI state management with Kotlin and Compose
5.1 StateFlow and ViewModel
For screen-level state, the recommended default is:
- A screen-level ViewModel.
- A single immutable UiState model for related screen state.
- A StateFlow exposed to Compose.
- Explicit user actions passed to ViewModel functions.
- Lifecycle-aware collection using collectAsStateWithLifecycle.
Android's current recommendations describe this approach and advise keeping ViewModels independent of Android lifecycle types such as Activity and Context. developer.android.com+2

5.2 State representation
For Pik's complex screens, use a state model that can represent:
- Initial loading.
- Content available.
- Empty result.
- Partial content.
- Refresh in progress.
- Offline/stale data.
- Recoverable error.
- Access denied.
- Account restricted.
- Pending user action.
Do not model every possible screen as one enormous sealed state if several conditions can coexist. For example, a feed may display existing content while refreshing and also show a non-blocking warning.
5.3 State ownership examples
Screen	Screen-level state	Persistent state
Discover	Current results, filters, loading	Saved preferences and cached results
Chat	Visible messages, composer, send state	Drafts and message cache
Profile	Current profile and edit validation	Cached profile and server profile
Explore	Selected filters and place list	Saved places and plans
Grow	Goal details and progress	Cached goal records
Trust	Form state and submission status	Server report/block records
5.4 One-off UI effects
Examples include:
- Showing a snackbar.
- Opening a system permission screen.
- Launching a media picker.
- Navigating to a route.
Do not create fragile, replayable one-time events that may be lost or repeated when the UI collector stops and starts.

Instead, model durable outcomes as state when they need to survive lifecycle transitions, and use appropriate UI effect patterns for truly transient actions. Navigation should generally be driven by a defined navigation event/action rather than business logic hidden inside a composable.
6. Navigation architecture
Pik has many feature areas, so navigation should be designed around stable destinations and a clear back-stack model.
6.1 Proposed navigation model
Use a single-activity architecture with Compose navigation.

Potential top-level destinations:
1. Home / Feed.
2. Discover.
3. Chat.
4. Explore.
5. Profile.
Additional destinations:
- Onboarding.
- Connection Portal.
- Profile details.
- Questionnaire.
- Chat conversation.
- Group conversation.
- Media viewer.
- Date/experience plan.
- Festival detail.
- Goal detail.
- Memory detail.
- AI assistant.
- Notification centre.
- Trust centre.
- Privacy dashboard.
- Settings.
Android's architecture recommendations now identify Navigation 3 for multi-screen Compose apps and deep linking. Evaluate its maturity and compatibility at implementation time, rather than treating a navigation library choice as permanent. developer.android.com+1

6.2 Navigation contract
A destination should be described by:
- Stable route identifier.
- Required arguments.
- Optional arguments.
- Authentication requirement.
- Eligibility requirement.
- Back-stack behaviour.
- Deep-link pattern.
- Restoration behaviour.
- Access-control checks.
Avoid passing entire user profiles, message histories or large serialised objects through navigation arguments. Pass stable identifiers and load authorised data from the repository.
6.3 Deep links
Deep links may originate from:
- Push notifications.
- Shared profile links.
- Shared posts.
- Activity invitations.
- Festival links.
- Connection requests.
- App shortcuts.
A deep link must not bypass authentication, eligibility, visibility or privacy checks.

For example, a shared private profile link should not automatically reveal private profile fields. The backend must decide which fields the current viewer is allowed to access.
6.4 Navigation state restoration
The app should preserve:
- Current top-level tab.
- Navigation back stack where appropriate.
- Selected conversation.
- Feed scroll position.
- Search query.
- Active filter selection.
- Unsaved form drafts.
Restoration should not blindly reopen a screen whose underlying data has been deleted, access revoked or account state changed.
7. Dependency injection and object lifecycle
Hilt is a suitable candidate because it integrates dependency injection with Android components and the Jetpack ecosystem.
7.1 Dependency injection responsibilities
Use dependency injection to provide:
- API clients.
- Repositories.
- Database and DAOs.
- Data sources.
- Use cases.
- Session abstractions.
- Media upload services.
- Notification handlers.
- Analytics interfaces.
- Test doubles.
7.2 Scope rules
Scope	Example
Application singleton	HTTP client, database, DataStore
User/session scope	Authenticated repository context
Feature scope	Feature-specific coordinator
Navigation destination	Screen ViewModel
UI composition	Local state holder
A key design issue is account switching.

If one person logs out and another signs in on the same device, user-specific caches and feature state must not leak across sessions. Session changes should trigger a defined cleanup or partitioning process.
7.3 Dependency injection governance
- Avoid injecting the entire application container into feature classes.
- Keep constructors explicit.
- Avoid service locator patterns in feature logic.
- Use interfaces where multiple implementations or test isolation justify them.
- Keep production and test bindings separate.
- Do not store privileged secrets in dependency injection modules.
8. Networking and API integration
8.1 Networking stack
The proposed networking stack is:
- Retrofit for typed HTTP API interfaces.
- OkHttp for connection management and interceptors.
- Kotlin Serialization for request and response models.
- Coroutines for asynchronous operations.
- Repository implementations to isolate the UI from network details.
8.2 Networking architecture
Feature ViewModel
Repository
Local source

Room / DataStore
Remote source

Retrofit / OkHttp
Backend API
8.3 Networking requirements
Requirement	Architectural rule
Authentication	Attach valid session credentials through a controlled client
Refresh	Refresh credentials safely; prevent concurrent refresh races
Timeouts	Configure connection, read and write timeouts
Retry	Retry only operations with safe semantics or idempotency protection
Cancellation	Cancel obsolete requests when their owner is no longer active
Pagination	Use cursor-based pagination where the API supports it
Error handling	Convert transport and server failures into typed application errors
Logging	Redact tokens, personal data and message content
Versioning	Handle API compatibility and unsupported versions
Connectivity	Do not assume connectivity means backend availability
8.4 Typed error model
The client should distinguish:
- No network.
- DNS or connection failure.
- Request timeout.
- Authentication expired.
- Permission denied.
- Resource not found.
- Rate limited.
- Validation failure.
- Server unavailable.
- Unsupported app/API version.
- Unknown failure.
The UI should receive a meaningful, safe error category, not raw server exception text.
8.5 Authentication and session management
The client should:
- Keep access tokens in protected storage appropriate to their sensitivity.
- Avoid storing credentials in plain preferences.
- Support token expiry and controlled renewal.
- Clear user-specific state at logout.
- Handle account suspension and deletion.
- Prevent authenticated screens from rendering stale information after a session transition.
- Require server-side authorisation for every protected operation.
Android's security guidance and the Android Keystore system should inform any local key-storage design. Encryption at rest alone does not replace access control or secure session handling.
9. Local persistence architecture
Pik requires different local storage mechanisms for different data types.
9.1 Room versus DataStore
Requirement	Room	DataStore
Structured relational records	Strong fit	Not intended
Relationships and joins	Supported	Not intended
Complex queries	Supported	Limited
Reactive data observation	Flow support	Flow support
Small preferences	Possible but unnecessary	Strong fit
Transactional structured updates	Supported	Typed update support
Large cached datasets	Suitable	Not suitable
Android recommends Room rather than direct SQLite APIs for structured local persistence. It provides compile-time query verification and database migration support. DataStore is intended for smaller key-value or typed-object data; Room is more suitable for larger datasets and relational integrity. developer.android.com+1

9.2 Proposed local storage catalogue
Data	Storage	Reason
Cached profiles	Room	Structured and queryable
Discovery results	Room	Offline browsing and pagination
Conversation metadata	Room	Structured local cache
Recent messages	Room	Search, ordering and local rendering
Message drafts	Room or protected local storage	Draft persistence
Saved activities	Room	Offline access
Goal progress cache	Room	Structured records
UI preferences	DataStore	Small persistent settings
Theme and language	DataStore	User preferences
Onboarding progress	DataStore or backend	Depends on authority and recovery requirements
Temporary media files	App-specific files	Processing and upload staging
Authentication secrets	Protected credential/key storage	Sensitive session handling
9.3 What must not be treated as authoritative local state
The device must not independently decide:
- Whether a user is verified.
- Whether a report has been accepted by the server.
- Whether a connection is officially established.
- Whether a payment or expense allocation is settled.
- Whether consent has been recorded server-side.
- Whether a message was delivered to another device.
- Whether a block has been applied across the platform.
The UI may show an optimistic pending state, but it must distinguish that from server confirmation.
9.4 Database design and migration
The local Room database needs:
- Versioned schemas.
- Tested migrations.
- Transactional writes.
- Indexes for frequent queries.
- Pagination-friendly queries.
- Cleanup policies.
- Account-specific data isolation.
- Schema export and review.
Destructive migration fallback must not be used in production where it could silently erase valuable user data or drafts.
10. Offline-first architecture and synchronisation
Offline support is not simply showing the last downloaded screen. It requires a defined model for what can be read, edited, queued and reconciled.

Android's offline-first architecture guidance recommends a local source of truth for data exposed to the UI, with repositories coordinating network and local sources. developer.android.com+2

10.1 Three classes of offline operation
Operation type	Example	Offline handling
Read-only cached	Previously viewed profile	Display cached data with freshness status
Draftable action	Compose a post or message	Save draft locally
Shared server mutation	Accept connection or submit expense	Queue only where semantics permit; show pending until acknowledged
Not every action should be queued. Some require fresh server-side eligibility and state checks.
10.2 Synchronisation architecture
User reads or edits content
Local repository updates Room

UI renders local state immediately where safe
Pending operation recorded

Operation ID · payload reference · retry state
WorkManager schedules eligible synchronisation
Backend validates and processes
Server result reconciled into local state
10.3 Pending operation record
A synchronisable operation should have:
- Stable operation ID.
- User/account ID.
- Operation type.
- Target entity ID.
- Minimal payload or payload reference.
- Creation timestamp.
- Retry count.
- Last attempt time.
- Current status.
- Idempotency key where applicable.
- Conflict-resolution policy.
Do not persist unnecessary sensitive content in a retry queue.
10.4 Conflict resolution
Conflict	Proposed policy
Profile edit from two devices	Server version and explicit conflict handling
Message draft	Preserve local draft until successful send or user deletion
Message delivery	Server message ID and idempotency
Expense update	Require authoritative server validation
Shared goal update	Version-aware reconciliation
Deleted content	Do not resurrect deleted data from stale cache
Consent withdrawal	Treat server-acknowledged withdrawal as authoritative
10.5 Offline UI requirements
The app should visibly distinguish:
- Online and synchronised.
- Offline with cached content.
- Changes waiting to sync.
- Sync in progress.
- Sync failed.
- Conflict requiring user action.
- Data too old to safely use.
The interface must never imply that a pending operation has succeeded.
11. Background processing
Android restricts background execution to protect battery, privacy and system resources.

Pik must use the correct execution mechanism for each task.
11.1 WorkManager
WorkManager is the proposed default for persistent, deferrable work.

Official Android documentation describes WorkManager as appropriate for work that should continue after the app leaves the visible state, including tasks that persist across app restarts and device reboots. It supports constraints, chaining and retry policies. developer.android.com+2

11.2 Task allocation
Task	Preferred mechanism
Retry failed media upload	WorkManager
Upload queued user content	WorkManager
Synchronise eligible cached data	WorkManager
Refresh non-urgent cached content	WorkManager
Process an immediate visible action	Coroutine in appropriate lifecycle scope
Maintain a live conversation	Foreground UI and real-time connection while appropriate
Active audio/video call	Call-specific foreground execution where platform rules permit
Receive push notification	FCM service integration
Long-running user-visible transfer	Evaluate current foreground-service requirements
WorkManager should not be used as a substitute for a real-time socket or continuous background polling.
11.3 Retry strategy
Use:
- Exponential backoff for transient failures.
- Constraints such as network availability.
- Unique work names to prevent duplicate jobs.
- Idempotency keys for retryable server mutations.
- Bounded retries and clear terminal failure states.
- Cancellation when the user logs out or deletes the relevant account data.
11.4 Battery and network awareness
The application should:
- Avoid frequent background polling.
- Batch uploads where possible.
- Respect metered-network settings.
- Use constraints for large transfers.
- Avoid keeping the CPU awake unnecessarily.
- Avoid repeated wakeups for non-urgent notifications.
- Defer expensive AI/media processing to backend services where possible.
12. Media architecture
Pik's media features include profile photos, posts, stories, chat attachments, voice notes, shared memories and potentially video calls.
12.1 Media libraries
Capability	Proposed approach
Camera capture	CameraX
Gallery selection	Android Photo Picker
Image loading	Coil
Video playback	Media3
Audio playback	Media3 or suitable Android audio APIs
Uploads	App-managed upload coordinator
Local temporary media	App-specific storage
Remote media	Backend-authorised object storage
Android recommends CameraX for most new camera use cases because it provides a consistent, high-level API across a broad range of Android devices. developer.android.com+1

12.2 Media pipeline
1. User selects or captures media.
2. App validates basic file metadata and size.
3. App displays a preview.
4. User confirms the upload.
5. Backend authorises the upload.
6. Client uploads through a controlled mechanism.
7. Server processes and moderates media.
8. Server records approved media metadata.
9. Client receives the authoritative result.
10. UI displays the approved media.
12.3 Media lifecycle
Media should have explicit states:
- Selected.
- Previewed.
- Upload pending.
- Uploading.
- Uploaded.
- Processing.
- Moderation pending.
- Available.
- Rejected.
- Failed.
- Deleted.
12.4 Media failure recovery
If an upload fails:
- Preserve a recoverable local file only as long as policy permits.
- Show a clear retry option.
- Avoid duplicate uploads through stable operation IDs.
- Do not show a failed or unapproved upload as publicly available.
- Delete temporary files when they are no longer needed.
- Respect account deletion and media deletion requests.
12.5 Media privacy
- Do not request broad media-library access if the Photo Picker meets the requirement.
- Do not expose local file paths to backend APIs.
- Do not retain location metadata without a defined purpose.
- Protect temporary media files.
- Ensure media access is authorised server-side.
- Respect private, friends-only and public visibility distinctions.
13. Runtime permissions and privacy controls
Pik will request access to sensitive device capabilities. Permission requests must be contextual and proportionate.
13.1 Permission catalogue
Permission/capability	Pik use	Request approach
Camera	Capture profile photos, posts and media	When user chooses camera
Microphone	Voice notes and calls	When starting recording or calling
Location	Nearby places and opted-in location features	When a location feature is selected
Notifications	Messages, requests and updates	Explain value before requesting
Contacts	Optional contact discovery	Only if explicitly approved as a feature
Photos/media	Select uploads	Prefer system Photo Picker
Bluetooth	Only if a confirmed feature requires it	Just-in-time
Calendar	Optional activity scheduling	Request only when user chooses calendar integration
13.2 Permission architecture rules
1. Request a permission only when the associated feature is being used.
2. Explain what capability it enables.
3. Explain the consequence of denial.
4. Allow the user to continue where possible.
5. Handle temporary and permanent denial.
6. Re-check permission status when returning to the feature.
7. Never assume a previously granted permission remains granted.
8. Avoid bundling unrelated permissions into a single onboarding prompt.
9. Provide a settings route for managing optional access.
10. Use platform pickers and delegated system capabilities where they avoid broad access.
13.3 Notification permission
Android 13 and later require runtime permission to post notifications. Firebase's Android guidance recommends explaining the feature and allowing the user to continue if they decline. firebase.google.com+1


Pik should not make notification permission a condition for account creation or ordinary app use.
13.4 Permission denial behaviour
Permission denied	Graceful fallback
Camera	Choose an existing image
Microphone	Use text chat
Location	Browse without nearby filtering
Notifications	In-app notification centre
Contacts	Manual search or invite
Calendar	Copy event details or manage inside Pik
Photos	Capture through a permitted camera flow or choose another supported input
13.5 Permission and consent distinction
Android permission and product consent are separate concepts.

A device permission allows an app to access a platform capability. It does not automatically establish consent for every product use of the resulting data.

For example, permission to access location does not mean Pik can use that location for recommendations, display it to other users or retain it indefinitely.
14. Push notification architecture
Pik needs notifications for messages, connection requests, invitations, reminders, safety events and relevant product updates.
14.1 Notification categories
Category	Example
Messaging	New message
Connections	Request received or accepted
Social	Comment or mention
Explore	Activity invitation
Grow	Shared goal reminder
Trust	Security or moderation update
Account	Login or account-status alert
Product	User-selected feature updates
14.2 Notification payload principles
Push payloads should contain only what is required to route and render the notification.

Avoid including sensitive content such as:
- Full private message bodies.
- Private profile answers.
- Financial information.
- Verification evidence.
- Sensitive report details.
For private conversations, the notification can say a new message is available without exposing the message content on the lock screen.
14.3 Notification handling
The client should:
1. Receive a push payload.
2. Validate its structure.
3. Identify the relevant notification category.
4. Store or reconcile notification metadata where appropriate.
5. Apply current user preferences and system permission status.
6. Display the notification if allowed.
7. Open the correct destination on user interaction.
8. Revalidate access to the destination.
Push delivery is not a guaranteed event log. The app must reconcile missed notifications with backend state when it next synchronises.
14.4 Notification channels and preferences
Provide Android notification channels and Pik-level preferences for categories such as:
- Messages.
- Connection activity.
- Social activity.
- Reminders.
- Safety and security.
- Marketing or promotional content.
Safety-critical account information should not be mixed with promotional notification preferences, but its delivery must still respect platform capabilities and applicable policies.
15. Application lifecycle and process-death handling
Android can destroy an application's process while it is in the background to reclaim system resources. A robust application must not assume that in-memory state will always remain available.

Android's activity lifecycle documentation explains that process death can destroy the activity and all in-memory objects. It recommends preserving lightweight UI state with saved instance state and rememberSaveable, using ViewModels for screen state, and persistent storage for larger or durable data. developer.android.com+2

15.1 State preservation strategy
State	Preservation mechanism
Current text-field selection	Compose state / rememberSaveable where suitable
Expanded UI element	rememberSaveable
Current screen data	ViewModel and repository
Current feed page	ViewModel and persisted pagination state if needed
Chat draft	Room
Unsent media upload	Durable upload record and temporary file
Authentication session	Secure session storage and backend validation
User preferences	DataStore
Cached profile data	Room
Navigation back stack	Navigation state restoration
Do not place large API responses, media files or full message histories into saved instance state.
15.2 Lifecycle scenarios to test
- Screen rotation.
- App backgrounding.
- App foregrounding.
- Process death while viewing a profile.
- Process death during message composition.
- Process death during upload.
- Device reboot with pending background work.
- Network transition while a conversation is open.
- Account logout while a feature screen is active.
- Notification tap while the app is already running.
15.3 Multi-window and adaptive layouts
Although Pik is Android-first and initially phone-focused, the UI architecture should not hard-code a single screen width.

It should support:
- Compact phones.
- Large phones.
- Foldables.
- Tablets.
- Split-screen and multi-window.
- Landscape where relevant.
- System font scaling.
The same feature state should be usable by different layout configurations.
16. Design-system integration
Prompt 39 defined the visual design system and accessibility principles. Prompt 42 must make those decisions implementable in Android.
16.1 Design-system module
The proposed :core:designsystem module should contain:
- Colour tokens.
- Typography tokens.
- Spacing tokens.
- Shape tokens.
- Elevation tokens.
- Motion tokens.
- Light and dark themes.
- Reusable buttons and controls.
- Input fields.
- Cards and surfaces.
- Navigation components.
- Dialogs and bottom sheets.
- Loading and empty states.
- Error and offline indicators.
- Accessibility semantics.
16.2 Component hierarchy
Design tokens

Colour · type · spacing · shape · motion
Primitive components

Text · icons · buttons · inputs · surfaces
Composite components

Profile card · message bubble · activity card · media tile
Feature screens

Discover · Chat · Explore · Grow · Trust
16.3 Component governance
Every shared component should have:
- A defined purpose.
- Supported variants.
- State definitions.
- Accessibility behaviour.
- Localisation requirements.
- Preview examples.
- Automated tests.
- Usage documentation.
- Version/change history.
Feature teams should not independently recreate shared controls with inconsistent spacing, colours or accessibility behaviour.
16.4 Design tokens and Android resources
Use a consistent mapping from approved design tokens to Android theme definitions.

The architecture should support:
- Light theme.
- Dark theme.
- System theme.
- Font scaling.
- Dynamic layout adaptation.
- High-contrast considerations.
- Reduced motion.
- Localised typography.
The proposed Prompt 39 palette remains exploratory until the design system receives formal approval.
17. Error recovery and resilience at the client
Errors should be treated as normal application states, not unexpected exceptions that crash the screen.
17.1 Error categories
Category	Example	UI behaviour
Network	No connection	Offline state and retry
Timeout	Slow backend	Retry with retained user input
Authentication	Expired session	Controlled reauthentication
Authorisation	Feature access denied	Explain access limitation
Validation	Invalid questionnaire answer	Highlight field and explain correction
Conflict	Data changed elsewhere	Refresh and resolve
Rate limiting	Too many requests	Explain delay and retry window
Media	Upload failed	Preserve recoverable work
Storage	Local cache unavailable	Rebuild cache where possible
Version	Unsupported API	Update or compatibility message
Account state	Suspended or deleted	Restrict access appropriately
17.2 Retry policy
Retry should depend on operation semantics.
- Safe reads may be retried automatically with backoff.
- Idempotent writes may be retried with the same idempotency key.
- Non-idempotent writes must not be blindly repeated.
- Authentication failures require session handling, not endless retry.
- Validation failures require user correction.
- Permanent authorisation failures should not be retried automatically.
17.3 Error presentation hierarchy
1. Inline field validation for form errors.
2. Inline banners for feature-level problems.
3. Snackbars for brief recoverable outcomes.
4. Full-screen states for blocking failures.
5. Dialogs only when the user must make an explicit decision.
17.4 Error recovery acceptance principle
A recoverable failure must not destroy unrelated user work.

For example, if an image upload fails while composing a social post, Pik should preserve the text draft and clearly identify which media item needs attention.
18. Accessibility architecture
Accessibility must be built into the design system and feature architecture rather than added as a final QA exercise.

Android's Compose accessibility model uses semantics to expose component meaning and behaviour to assistive services and automated UI tests. developer.android.com+1

18.1 Required accessibility capabilities
Area	Requirement
TalkBack	Controls have meaningful labels and roles
Touch targets	Actionable controls have sufficiently large targets
Contrast	Text and controls meet the approved contrast standard
Text scaling	Layout adapts to larger font sizes
Keyboard	Focus order and keyboard operation work
Switch Access	Important workflows can be completed without touch gestures
Motion	Reduced-motion preferences are respected
Colour	Meaning is not communicated by colour alone
Forms	Labels, errors and instructions are associated
Media	Relevant images have descriptions; decorative images are ignored
Video	Captions and accessible controls where applicable
Localisation	Content is correctly announced in its language
18.2 Compose semantics
Custom components should provide:
- Meaningful content descriptions.
- Correct roles.
- State descriptions.
- Heading semantics where appropriate.
- Click and custom-action semantics.
- Clear grouping of related content.
- Logical focus order.
Do not add redundant descriptions to components whose text is already exposed correctly.
18.3 Gestures and alternative controls
Pik may use swipe gestures for social interactions, but a gesture must not be the only way to perform an essential action.

For example:
- Swiping a profile may be supported by visible action buttons.
- Long-press message actions should also be available through a contextual menu.
- Drag-and-drop reordering should have alternative controls.
- Voice-note recording must have accessible start, stop and cancel controls.
18.4 Accessibility validation
Android's documentation recommends combining manual assistive-technology testing, analysis tools and automated tests. It specifically identifies TalkBack, Switch Access, Accessibility Scanner and Compose accessibility testing as useful methods. developer.android.com+2

19. Android testing architecture
Pik's Android application should have a testing pyramid, with fast tests for business logic and progressively more integrated tests for real platform behaviour.
19.1 Testing layers
End-to-end tests

Critical user journeys and integrated behaviour
Integration tests

Repository, database, API and synchronisation
Unit tests

Use cases, ViewModels, validation and business logic
19.2 Test categories
Test type	What it validates
Unit	ViewModels, use cases, reducers and validators
Repository	Local/remote source coordination
Database	Room queries and migrations
API contract	Request/response compatibility
Compose UI	Rendering, actions and semantics
Navigation	Deep links and back-stack behaviour
WorkManager	Scheduling, retries and constraints
Permission	Granted, denied and revoked states
Lifecycle	Rotation, recreation and process death
Offline	Cached reads and pending actions
Media	Capture, selection, upload and failure
Notifications	Payload handling and destination routing
Accessibility	TalkBack, Switch Access and semantic checks
Performance	Startup, scrolling, rendering and memory
Security	Token handling, data leakage and access boundaries
19.3 Feature-specific test scenarios
Discover and Connect
- Filters survive navigation where intended.
- A blocked account does not appear in prohibited surfaces.
- Connection state is refreshed after a server mutation.
- Offline data is visibly marked as potentially stale.
Chat
- Draft is preserved after navigation and process recreation.
- A failed message send is not shown as delivered.
- Duplicate retries do not create duplicate messages.
- Message ordering and pagination remain correct.
- Multi-device updates reconcile correctly.
Social
- Failed media upload does not erase post text.
- Deleted or restricted content is not resurrected by stale cache.
- Feed pagination does not duplicate entries.
Explore and Grow
- Activity plans display correct local date/time formatting.
- Offline edits are clearly pending.
- Shared changes require backend acknowledgement.
Trust
- Block and report flows provide clear submission status.
- Sensitive evidence is not exposed through logs or notifications.
- Privacy settings reflect server-authoritative state.
19.4 Compose UI testing
Compose provides testing APIs for locating UI elements, verifying their semantics and performing user actions. These APIs also support synchronisation with the UI, reducing flaky tests. developer.android.com+1

19.5 Device and OS coverage
The test matrix should include:
- Minimum supported Android version.
- Current supported Android versions.
- Multiple screen sizes.
- At least one lower-memory device.
- Different device manufacturers.
- Different network conditions.
- Dark and light themes.
- Multiple language/script configurations.
- TalkBack and Switch Access.
- Font scaling configurations.
The minimum SDK must be selected after analysing feature compatibility, market coverage, dependency support and maintenance cost.
20. Performance and app-quality architecture
A social application with image feeds, chat and media can become slow through excessive recomposition, inefficient image loading, large memory usage and unbounded data caches.
20.1 Performance requirements
Area	Architectural control
Startup	Minimise main-thread initialisation
UI rendering	Stable state and efficient Compose recomposition
Feed	Paging and lazy rendering
Images	Resizing, caching and controlled decoding
Database	Indexed queries and bounded result sets
Networking	Pagination and request cancellation
Memory	Release large media references when no longer needed
Battery	Avoid polling and excessive background work
Build	Modular build graph and dependency discipline
Android's architecture guidance includes R8 optimisation, Baseline Profiles and Macrobenchmark as part of application performance work. developer.android.com+1

20.2 Proposed performance validation
Do not assign arbitrary production targets before prototypes and benchmarks.

Measure:
- Cold and warm startup.
- Time to first meaningful screen.
- Scroll smoothness.
- Image display latency.
- Message send acknowledgement.
- Feed pagination latency.
- Memory use during long sessions.
- Battery consumption during chat and media use.
- Crash and ANR rates.
Establish target thresholds after testing on representative low-, mid- and high-tier Android devices.
21. Client security and privacy architecture
The Android client is not a trusted security boundary. Any value supplied by the application can be modified, intercepted or replayed by a sufficiently capable attacker.
21.1 Client security requirements
Area	Required architecture
Authentication	Secure token lifecycle and session renewal
Local credentials	Protected storage and Android Keystore where appropriate
Network	TLS and certificate validation
Sensitive local data	Minimise storage and protect retained data
Screenshots	Apply restrictions selectively to genuinely sensitive screens
Clipboard	Avoid copying sensitive values automatically
Logging	Redact personal data and secrets
Deep links	Validate arguments and recheck authorisation
Media	Use controlled file access and temporary storage
Account switching	Clear or isolate user-specific local data
Logout	Invalidate session and clean up appropriate local state
Device compromise	Avoid relying exclusively on client-side security controls
21.2 User-data separation
Pik should separate local data by account identity and ensure cached information is not exposed after logout.

A suitable account transition should:
1. Stop user-specific background work.
2. Disconnect authenticated real-time sessions.
3. Clear sensitive in-memory state.
4. Remove or partition user-specific cached records according to policy.
5. Revoke or invalidate session credentials.
6. Reinitialise the application for the next account.
Account deletion must also propagate to local files, drafts, caches and queued operations where applicable.
21.3 Security and privacy testing
Include tests for:
- Accessing another user's cached records.
- Logging out during an active upload.
- Changing accounts without restarting the app.
- Opening expired deep links.
- Replaying a previously used operation.
- Accessing private data from notification previews.
- Inspecting logs for sensitive values.
- Revoking permissions while a feature is active.
22. Complete Android architecture blueprint
The following is the proposed client architecture, combining the decisions from the preceding sections.
Pik Android application
Single Android application

Kotlin · Jetpack Compose · Adaptive UI
Feature modules
Onboarding
Profile
Discover
Connect
Chat
Social
Explore
Grow
AI
Pulse
Trust
Settings
Shared application architecture
ViewModels and UI state
Domain use cases
Repositories
Navigation contracts
Design system
Dependency injection
Remote data

REST · WebSocket · Push
Local data

Room · DataStore · Files
Background work

WorkManager
Device services

Camera · Media · Permissions
Pik backend

Authenticated APIs · Authoritative domain state · Media services
22.1 Architecture ownership
Responsibility	Primary owner
Rendering	Compose UI
Screen state	ViewModel
Reusable business rules	Domain use cases
Data coordination	Repository
HTTP communication	Network data source
Local persistence	Room and DataStore
Background scheduling	WorkManager
Navigation	Navigation layer
Media access	Media abstraction
Permission handling	UI/platform integration
Accessibility	Design system and feature components
Server-authoritative decisions	Backend
23. Proposed Android engineering decisions
ID	Proposed decision	Status
P42-D01	Kotlin as the Android application language	Proposed
P42-D02	Jetpack Compose for new UI	Proposed
P42-D03	Single-activity application architecture	Proposed
P42-D04	Layered architecture with UI and data layers	Proposed
P42-D05	Domain layer for complex reusable business logic	Proposed
P42-D06	Unidirectional data flow	Proposed
P42-D07	Screen-level ViewModels exposing immutable state	Proposed
P42-D08	StateFlow and lifecycle-aware state collection	Proposed
P42-D09	Feature-oriented Gradle modularisation	Proposed
P42-D10	Shared Pik Design System module	Proposed
P42-D11	Hilt as dependency injection candidate	Proposed
P42-D12	Retrofit and OkHttp as networking candidates	Proposed
P42-D13	Kotlin Serialization for API models	Proposed
P42-D14	Room for structured local persistence	Proposed
P42-D15	DataStore for small persistent settings	Proposed
P42-D16	Offline-first repository design where appropriate	Proposed
P42-D17	WorkManager for persistent deferrable background work	Proposed
P42-D18	CameraX for in-app camera functionality	Proposed
P42-D19	System Photo Picker for user-selected media	Proposed
P42-D20	Media3 for appropriate media playback	Proposed
P42-D21	Coil for image loading	Proposed
P42-D22	Paging for large feeds and message lists	Proposed
P42-D23	Contextual runtime permission requests	Proposed
P42-D24	Push notification integration with FCM or equivalent	Proposed
P42-D25	Server-authoritative shared-state changes	Proposed
P42-D26	Lifecycle and process-death recovery	Proposed
P42-D27	Accessibility semantics integrated into components	Proposed
P42-D28	Unit, integration, UI and accessibility testing	Proposed
P42-D29	Privacy-safe logging and telemetry	Proposed
P42-D30	Account-specific local data isolation	Proposed
These decisions are not final technology approvals.
24. Prompt 42 acceptance criteria
ID	Acceptance requirement	Status
P42-01	Kotlin and Compose architecture evaluated	Covered
P42-02	Layered architecture defined	Covered
P42-03	UI state management defined	Covered
P42-04	Navigation architecture defined	Covered
P42-05	Dependency injection responsibilities defined	Covered
P42-06	Networking architecture defined	Covered
P42-07	Local persistence architecture defined	Covered
P42-08	Background processing defined	Covered
P42-09	Media architecture defined	Covered
P42-10	Runtime permission architecture defined	Covered
P42-11	Offline support and synchronisation defined	Covered
P42-12	Notification architecture defined	Covered
P42-13	Feature module boundaries proposed	Covered
P42-14	Design-system integration defined	Covered
P42-15	Lifecycle and process-death handling defined	Covered
P42-16	Error recovery defined	Covered
P42-17	Accessibility architecture defined	Covered
P42-18	Android testing strategy defined	Covered
P42-19	Client security and privacy addressed	Covered
P42-20	Proposed decision register produced	Covered
Completion assessment
Prompt 42
Android application architecture
Research report produced
Outstanding before architecture approval:
- Final minimum and target Android SDK selection.
- Dependency and library version compatibility validation.
- Actual Gradle module dependency graph.
- Final navigation-library selection.
- Detailed local database schema.
- Offline conflict-resolution specification.
- Permission and notification UX approval.
- Device compatibility testing.
- Performance and battery benchmarks.
- Accessibility validation with representative users.
- Engineering review and approval of module ownership.
Implementation status: No Android application code has been authorised or produced by this report.
25. Research limitations and open questions
Question	Why unresolved
What is the exact minimum Android version?	Requires device-market and dependency compatibility analysis
Which navigation implementation will be adopted?	Needs a prototype and lifecycle/deep-link evaluation
How much data should be cached locally?	Requires privacy, retention and storage decisions
Which chat history should be available offline?	Requires messaging and privacy policy decisions
Should media upload resume after process death?	Requires media pipeline and storage design
Which push provider will be selected?	Depends on backend and cloud integration
Which Android device range is the launch target?	Requires product-market and testing strategy
Which permissions are essential at launch?	Requires feature-by-feature scope approval
How should user data be isolated on shared devices?	Requires account and privacy policy decisions
What are the acceptable performance targets?	Requires prototype benchmarks
The architecture describes recommended patterns. It does not demonstrate that the proposed client has been built, benchmarked or validated.
26. Research source register
The following official documentation supports the technical recommendations.

Android architecture and state
- Android Developers — Recommendations for Android Architecture
- Android Developers — Guide to App Architecture
- Android Developers — Data Layer
- Android Developers — ViewModel Overview
Persistence and lifecycle
- Android Developers — Room Persistence Library
- Android Developers — DataStore
- Android Developers — Activity Lifecycle
- Android Developers — Saving and Restoring UI State
Background work, media and notifications
- Android Developers — WorkManager Persistent Tasks
- Android Developers — WorkManager Retry and Backoff
- Android Developers — CameraX
- Android Developers — Choosing a Camera Library
- Firebase — Android Cloud Messaging Setup
Accessibility and testing
- Android Developers — Compose Semantics
- Android Developers — Compose UI Testing
- Android Developers — Compose Accessibility Testing
- Android Developers — Inspecting and Debugging Accessibility
Original Pik planning source

- Pik_Pre_Development_Planning.md, Prompt 42. Pik_Pre_Development_Planning.md

27. Next prompt in the original sequence
Next — Prompt 43
Backend architecture and service boundaries
Original objective:
Design backend responsibilities, domain boundaries, service ownership, business logic, authentication, authorisation, profile services, messaging, social content, recommendations, payments, notifications and administration. Evaluate modular monolith versus microservices, service extraction criteria, API gateways, internal communication, resilience and deployment topology.

Research scope:
- Backend domain responsibilities and ownership.
- Service and module boundaries.
- Authentication and authorisation.
- Profile, messaging and social-content services.
- Recommendation and AI integration boundaries.
- Payment and expense-related backend responsibilities.
- Notification and administration services.
- Modular monolith versus microservices.
- API gateway architecture.
- Internal service communication.
- Resilience and failure isolation.
- Deployment topology and service extraction criteria.
Expected output: A complete backend architecture and service-boundary specification for Pik.
Prompt 42 is complete as a research report. Prompt 43 will continue from the original planning document, without treating the proposed architecture as approved implementation work.

The eight-stage planning requirement and the prohibition on development before the full planning process and explicit approval remain in force. 

auto next for next 10 prmots continue automatically next next next
Worked for 2m 39s
Confirmed. I’ve retrieved the original planning document and identified the next ten prompts: 43–52. I’ll treat “next” as authorisation to advance through this batch without asking you to type it repeatedly.

The sequence is:
43. Backend architecture and service boundaries
44. Complete database and data modelling
45. API catalogue, contracts and integration architecture
46. Real-time communication, media and notification infrastructure
47. Pik AI architecture and intelligence systems
48. Pik Pulse and recommendation architecture
49. Events, analytics, search and data infrastructure
50. Scalability, resilience, deployment and disaster recovery
51. Global legal and regulatory landscape
52. Privacy architecture and data governance
I’ll preserve the original objectives, distinguish proposed decisions from verified requirements, and keep implementation on hold.
