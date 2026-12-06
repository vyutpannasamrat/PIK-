Prompt 39 — Visual design system, accessibility and localisation
Stage 4 — UX Design Next in sequence

Project: Pik Prema Ishq Kadal
Prompt: 39 of 80
Research status: Discovery and expanded research

1. Original prompt objective
The following is the exact objective from the original planning document:

Establish Pik's visual identity, colour system, typography, spacing, iconography, illustration, motion, component library and design tokens. Research accessibility standards, assistive technology, contrast, text scaling, reduced motion and inclusive interaction. Define localisation and multilingual UX, including Indian scripts, Telugu-English and Hindi-English code-switching, and international language support.

This prompt establishes the visual and interaction language that will be shared across all ten Pik pillars.

Important distinction: Prompt 38 defined how interfaces behave. Prompt 39 defines how those interfaces look, communicate and remain accessible across different devices, languages and abilities.

2. Research objectives
The research will establish:

Pik's visual identity and design philosophy.

Primary and secondary colour systems.

Light and dark themes.

Typography and multilingual font strategy.

Spacing, grids and layout standards.

Iconography and illustration guidelines.

Motion and animation design.

Reusable component library.

Design tokens and their governance.

Accessibility standards and assistive technology.

Contrast, scaling and reduced-motion requirements.

Inclusive design and interaction.

Indian language localisation.

Telugu-English and Hindi-English code-switching.

Internationalisation and future language expansion.

3. Design philosophy: what should Pik look and feel like?
Pik should not visually resemble a conventional swipe-based dating application.

Its visual identity should communicate a broader social experience encompassing friendship, dating, discovery, communication, entertainment, shared activities and personal growth.

3.1 Proposed visual personality
Attribute

Intended experience

Human

Warm, approachable and emotionally comfortable

Modern

Contemporary mobile-first design

Expressive

Allows personality to emerge

Playful

Fun without becoming childish

Premium

Refined typography and carefully composed layouts

Inclusive

Comfortable across different demographics

Trustworthy

Clear, consistent and transparent

Social

Encourages interaction and shared experiences

Adaptive

Supports different contexts and preferences

3.2 Visual design principles
Principle 1 — Personality without visual chaos

Pik should support expressive profiles, colourful social content and playful experiences without making the interface overwhelming.

Principle 2 — Consistency without monotony

The ten pillars should share a design language while retaining distinctive visual identities.

Principle 3 — Emotion without manipulation

Animations, colours and illustrations should communicate emotion without creating unnecessary urgency or engagement pressure.

Principle 4 — Premium without exclusion

A sophisticated design must remain readable, accessible and usable on affordable Android devices.

Principle 5 — Clarity before decoration

Navigation, privacy, safety, financial operations and important decisions must prioritise clarity over visual effects.

4. Visual identity architecture
Pik should have one overarching visual identity with controlled variations across its pillars.

PIK
PREMA · ISHQ · KADAL
More than meeting people. More to experience together.

Proposed visual identity characteristics

Depth
Warmth
Energy
Comfort
Balance
Expression
Exploratory palette only. These are not approved brand colours or final accessibility-tested tokens.

4.1 Brand identity components
The design system should contain:

Primary wordmark.

Secondary wordmark.

Application icon.

Monochrome logo.

Light-background logo.

Dark-background logo.

Pillar-specific iconography.

Brand illustration style.

Typography system.

Colour system.

Motion principles.

Photography guidelines.

4.2 Logo requirements
The Pik logo should remain identifiable at:

Application icon size.

Notification size.

Profile size.

Splash-screen size.

Website header size.

Promotional graphic size.

The logo must remain legible in monochrome and on both light and dark backgrounds.

Do not embed essential text or functional controls inside the logo artwork.

5. Colour system
Colour is one of the most important elements of Pik's identity.

The system must support emotional expression while maintaining usability, accessibility and consistency.

5.1 Colour architecture
Pik should use semantic colour roles instead of assigning arbitrary colours to individual screens.

Colour role

Purpose

Primary

Main brand identity and important actions

Secondary

Supporting brand expression

Tertiary

Accent and expressive elements

Background

Main screen background

Surface

Cards, sheets and containers

On-surface

Primary text and icons

Outline

Borders and separators

Success

Successful operations

Warning

Caution and attention

Error

Errors and destructive states

Information

Neutral informational feedback

5.2 Proposed brand palette
Deep Plum

#342443

Brand depth and identity
Rose

#D989A8

Warmth and connection
Golden Amber

#E8B85C

Energy and discovery
Sage

#76988A

Balance and calm
Lavender

#8B82BE

Creativity and expression
Warm Ivory

#F2EEE8

Comfort and simplicity
Proposed — not approved
These colours are exploratory brand candidates. Their suitability for functional text, controls and accessibility has not yet been established.

5.3 Light and dark themes
Pik should support both light and dark themes.

Pik
Discover people

Explore connections

Meet people who share your interests.

Explore

Light theme concept
Pik
Discover people

Explore connections

Meet people who share your interests.

Explore

Dark theme concept
Requirements:

Support system-controlled theme selection.

Provide an optional manual theme preference.

Maintain semantic colour roles across both themes.

Check text and icon contrast independently.

Avoid using pure black and pure white everywhere without design justification.

Preserve the meaning of status colours between themes.

Ensure user-generated media remains visually distinguishable from application surfaces.

5.4 Colour must not be the only communication mechanism
Examples:

Green checkmark plus a success label.

Red error indicator plus explanatory text.

Selected tab plus an accessible selected-state announcement.

Verification badge plus a written verification description.

This is particularly important for users with colour-vision deficiencies.

5.5 Pillar colour differentiation
Each pillar can have a supporting accent, but all must remain part of the common design system.

Pillar

Proposed accent

Personality

Discover

Rose

Discovery

Connect

Plum

Connection

Chat

Lavender

Communication

Social

Amber

Expression

Explore

Sage

Experiences

Grow

Teal

Development

Pik AI

Indigo

Intelligence

Pik Pulse

Violet

Recommendations

Pik Trust

Blue

Confidence and security

Shared Platform

Neutral

Consistency

These accents are navigational and expressive identifiers, not independent colour systems.

6. Typography system
Typography must work across English, Telugu, Hindi and future international languages.

A font that looks excellent in English can produce poor visual results in Telugu or Devanagari if its script support, glyph shaping or line metrics are unsuitable.

6.1 Typography hierarchy
Pik should establish five semantic typography categories:

Display.

Headline.

Title.

Body.

Label.

This is consistent with the Material Design typography model. 

Android Developers

6.2 Proposed typography scale
Role

Proposed size

Typical use

Display Large

36 sp

Major introductory moments

Display Medium

32 sp

Feature introductions

Headline Large

28 sp

Main screen headings

Headline Medium

24 sp

Section headings

Headline Small

20 sp

Subsection headings

Title Large

22 sp

Prominent cards

Title Medium

16 sp

Card titles

Title Small

14 sp

Compact titles

Body Large

16 sp

Main body text

Body Medium

14 sp

Supporting content

Body Small

12 sp

Secondary information

Label Large

14 sp

Important controls

Label Medium

12 sp

Compact controls

Label Small

11 sp

Supplementary metadata

These are initial design values, not a fixed limit on accessibility scaling.

6.3 Typography weights
Weight

Purpose

Regular

Reading and general content

Medium

Emphasised body text

Semibold

Section headings and buttons

Bold

Major headings

Extra bold

Brand expression, sparingly

6.4 Font selection strategy
Branding Toolkit
Inter

Candidate for Latin-script interface typography.

Font reference
Noto Sans Telugu UI
Noto Sans Telugu

Candidate for Telugu interface and content.

Font reference
More than 800 languages in a single typeface: creating Noto for Google | Monotype.
Noto Sans Devanagari

Candidate for Hindi and other supported Devanagari content.

Font reference
These are candidates, not final font approvals. Actual glyph coverage, shaping, readability and cross-script consistency must be tested on target Android devices.

6.5 Multilingual typography rules
Never force Latin-script letter spacing onto Telugu or Devanagari text.

Support script-specific line heights.

Prevent clipping of vowel signs and combining marks.

Test conjunct characters and complex shaping.

Allow headings to wrap naturally.

Avoid fixed-height text containers.

Maintain readable line lengths.

Test mixed-script usernames and messages.

Preserve correct cursor movement and text selection.

6.6 User-generated content
Pik must support arbitrary user-generated text.

Examples:

Telugu text with English words.

Hindi text with English technical terms.

English messages containing Telugu phrases.

Emojis mixed with multiple scripts.

Names containing diacritics.

International usernames.

The application must not assume that every message uses the selected interface language.

7. Spacing and layout system
Pik should use a consistent spacing scale rather than arbitrary padding values.

7.1 Proposed spacing tokens
Base spacing scale

4 dp

8 dp

12 dp

16 dp

24 dp

32 dp

40 dp

48 dp

64 dp

Token

Value

Usage

space-1

4 dp

Tight icon spacing

space-2

8 dp

Compact controls

space-3

12 dp

Card internal spacing

space-4

16 dp

Standard padding

space-6

24 dp

Section separation

space-8

32 dp

Major spacing

space-10

40 dp

Large composition spacing

space-12

48 dp

Major screen regions

space-16

64 dp

Large layout separation

7.2 Layout principles
Use predictable horizontal screen padding.

Maintain consistent card spacing.

Avoid unnecessary nested containers.

Preserve adequate touch space.

Support content expansion.

Avoid fixed heights where text may wrap.

Allow adaptive layouts across phone and tablet screens.

Keep primary navigation consistent.

7.3 Responsive layout classes
Layout class

Intended use

Compact

Small mobile screens

Medium

Larger phones and compact tablets

Expanded

Tablets and large displays

The system should use available screen width and content requirements rather than relying exclusively on device names.

8. Shape, elevation and surface design
Pik should use a controlled shape system.

8.1 Proposed shape tokens
Shape

Proposed value

Use

Extra small

4 dp

Compact elements

Small

8 dp

Small controls

Medium

12 dp

Standard cards

Large

16 dp

Prominent cards

Extra large

24 dp

Bottom sheets and major containers

Full

50%

Pills and circular controls

8.2 Surface hierarchy
Background surfaces.

Content surfaces.

Elevated cards.

Modal surfaces.

Floating controls.

Navigation surfaces.

Overlay surfaces.

Avoid excessive shadows and nested card designs.

Material Design 3 provides a useful foundation for defining colour, typography, shape, motion and semantic design tokens. 

Android Developers
+1

9. Iconography and illustration system
Icon Styles by Hugeicons on Dribbble
Virtual characters social communication concept business flat vector hand drawn illustration
Designers System
9.1 Iconography principles
Pik should use a coherent icon family.

Requirements:

Consistent stroke weight.

Consistent corner treatment.

Consistent optical alignment.

Consistent sizing.

Clear active and inactive states.

Recognisable meanings.

Accessible descriptions for functional icons.

Avoid mixing unrelated icon styles from different libraries.

9.2 Icon categories
Category

Examples

Navigation

Home, discover, chat, profile

Communication

Message, call, microphone

Social

Like, comment, share, save

Discovery

Search, filter, location

Relationships

Connect, accept, decline

AI

Assistant, suggestion, insight

Safety

Shield, report, block

Financial

Wallet, payment, gift

Media

Camera, video, gallery

Activities

Calendar, ticket, event

9.3 Illustration style
Illustrations should be:

Friendly.

Inclusive.

Culturally adaptable.

Consistent in line and shape language.

Appropriate to the context.

Lightweight where possible.

Do not use illustrations to replace essential instructions.

9.4 Pillar-specific illustration language
Each pillar can use contextual illustrations, but the underlying visual style must remain consistent.

Examples:

Discover: people and exploration.

Connect: connection and relationships.

Chat: conversations and communication.

Social: creative expression.

Explore: events and experiences.

Grow: progress and personal development.

Pik AI: intelligence and assistance.

Pik Pulse: discovery signals and relevance.

Pik Trust: protection and confidence.

10. Motion and animation design
Motion should be functional, expressive and accessible.

10.1 Motion categories
Category

Purpose

Feedback motion

Confirm user actions

Navigation motion

Communicate screen transitions

Loading motion

Communicate ongoing activity

Expressive motion

Support brand personality

Contextual motion

Explain relationships between elements

Accessibility-aware motion

Adapt to reduced-motion preferences

10.2 Motion design requirements
Avoid animation that blocks interaction.

Avoid unnecessary continuous movement.

Preserve important information when motion is disabled.

Avoid flashing effects.

Keep transitions consistent.

Use motion to explain changes in context.

Test animations on lower-powered devices.

Prompt 38 already defines interaction-state feedback and preliminary timing targets. Prompt 39 owns the reusable visual motion language and accessibility rules.

11. Component library architecture
Pik should establish a central reusable component library.

The purpose is to prevent ten pillars from independently creating visually inconsistent versions of the same controls.

11.1 Component hierarchy
Foundation

Colour · Typography · Spacing · Shape · Motion

Primitive components

Text · Icon · Button · Divider · Input · Surface

Composite components

Cards · Navigation bars · Profile headers · Forms · Sheets

Pillar-specific components

Discover cards · Chat composer · AI insights · Trust panels

Complete screens

Consistent experiences across Pik

11.2 Core reusable components
Component

Required variants

Buttons

Primary, secondary, tertiary, destructive, text

Icon buttons

Standard, selected, disabled

Text fields

Standard, multiline, search, password

Selection controls

Checkbox, radio, switch

Cards

Standard, interactive, media, profile

Avatars

Small, medium, large, group

Badges

Status, verification, category

Chips

Filter, selectable, informational

Dialogues

Confirmation, warning, information

Bottom sheets

Standard, expandable, modal

Navigation

Bottom navigation, tabs, top bar

Snackbars

Success, information, error

Progress

Linear, circular, skeleton

Media

Image, video, audio

Forms

Standard, multi-step, adaptive

Lists

Standard, selectable, grouped

11.3 Component specifications
Every reusable component must document:

Component ID.

Component name.

Purpose.

Variants.

Dimensions.

Typography.

Colour tokens.

States.

Accessibility semantics.

Interaction behaviour.

Responsive behaviour.

Localisation requirements.

Usage restrictions.

11.4 Component ownership
Establish a central design-system owner.

Pillar teams may request new components, but should not independently modify foundational tokens.

A component modification should be assessed for its impact on every dependent pillar.

12. Design tokens and governance
Design tokens are reusable named values that define the visual language.

They provide a common vocabulary between design documentation and implementation.

12.1 Token categories
Category

Examples

Colour

Primary, surface, error

Typography

Body size, headline weight

Spacing

Space-2, space-4

Shape

Corner-medium

Elevation

Level-1, level-2

Motion

Duration-short, easing-standard

Iconography

Icon-size-small

Components

Button-height, card-padding

12.2 Three-level token architecture
Level 1 — Primitive tokens

Raw design values.

Example: a brand colour, base spacing unit or font-size value.

Level 2 — Semantic tokens

The purpose of the value.

Example: primary action background, main text colour or error surface.

Level 3 — Component tokens

Values assigned to specific components.

Example: primary button background or profile card corner radius.

12.3 Proposed token naming convention
Token

Purpose

color.brand.primary

Primary brand colour

color.text.primary

Main text

color.surface.default

Standard surface

color.status.error

Error state

type.body.medium

Standard body typography

type.heading.large

Large heading

space.4

Standard spacing

shape.corner.medium

Medium corner radius

motion.duration.short

Short transition

component.button.primary

Primary button configuration

These are naming examples, not final implementation declarations.

12.4 Design governance
Every design-system change should have:

A change request.

A reason for the change.

Affected components.

Affected pillars.

Accessibility assessment.

Visual regression assessment.

Version identification.

Approval.

Documentation update.

Critical rule: No pillar should introduce private colour, typography or spacing values when an approved shared token already exists.

13. Accessibility standards and compliance framework
Mandatory design requirement
Accessibility must be a foundational product requirement, not a feature added after the visual design is finished.

13.1 Primary standards
Standard

Application to Pik

WCAG 2.2 AA

Accessibility design baseline

Android Accessibility Guidelines

Native Android interaction

Material Design accessibility

Component and interaction guidance

WAI-ARIA principles where applicable

Semantics for web-based content

Unicode standards

Correct multilingual text handling

Platform accessibility APIs

TalkBack and assistive technology

WCAG 2.2 provides criteria covering perceivability, operability, understandability and robustness. Its Level AA requirements should inform Pik's accessibility acceptance criteria. 

W3C
+1

13.2 Visual accessibility
Requirement

Baseline

Normal text contrast

Minimum 4.5:1

Large text contrast

Minimum 3:1

Non-text UI contrast

Minimum 3:1 where applicable

Text scaling

Support 200% without loss of content or functionality

Colour independence

Colour cannot be the only indicator

Text wrapping

Avoid clipping and overlapping

Focus visibility

Clear visible focus indication

Responsive content

No inappropriate information loss

These contrast and resizing requirements follow WCAG 2.2 AA criteria. 

W3C
+2

13.3 Motor accessibility
Pik should support users with reduced dexterity.

Requirements:

Adequate touch-target sizes.

Comfortable spacing between adjacent controls.

Alternatives to swipe-only operations.

No essential functionality requiring precise gestures.

No unnecessarily short interaction timeouts.

Predictable focus navigation.

Support for Android Switch Access.

13.4 Hearing accessibility
For audio and video functionality:

Provide captions where appropriate.

Provide text alternatives for important audio information.

Do not rely exclusively on sound notifications.

Make recording and call states visually identifiable.

Provide controls for audio output.

Avoid autoplay with unexpected sound.

13.5 Cognitive accessibility
Pik should:

Use simple language.

Maintain predictable navigation.

Avoid excessive simultaneous information.

Break complex tasks into understandable steps.

Preserve user progress.

Avoid unnecessary time pressure.

Use consistent terminology.

Explain consequences before consequential actions.

13.6 Screen-reader accessibility
Android TalkBack must be supported across essential workflows.

Every functional element should expose:

Accessible name.

Role.

Current state.

Relevant interaction information.

Meaningful contextual description.

Decorative elements should not create unnecessary screen-reader noise.

Jetpack Compose provides semantics mechanisms for communicating component roles, labels, state and other information to accessibility services. 

Android Developers
+1

13.7 Accessibility testing matrix
Technology or setting

Required validation

TalkBack

Screen-reader navigation

Switch Access

Alternative input

Magnification

Enlarged content

Large font settings

Text reflow

High contrast needs

Colour visibility

Reduced motion

Animation alternatives

Keyboard navigation

Focus movement

Captions

Audio/video accessibility

External input

Keyboard and switch compatibility

Android's own guidance recommends testing with TalkBack and Accessibility Scanner, while recognising that automated tools cannot replace manual testing. 

Android Developers
+1

14. Inclusive design requirements
Pik's user base will have different ages, languages, cultural backgrounds, accessibility requirements and levels of digital familiarity.

14.1 Inclusive profile design
The interface should:

Avoid assuming a single relationship intention.

Avoid forcing unnecessary demographic disclosures.

Support user-controlled identity and preference presentation.

Avoid stereotypes in illustrations.

Use inclusive examples.

Avoid presenting one appearance or lifestyle as the default standard.

14.2 Inclusive communication
Support different communication styles.

Avoid requiring voice communication.

Provide text alternatives.

Support assistive technologies.

Avoid culturally specific idioms in critical instructions.

Ensure translated safety messages preserve their meaning.

14.3 Inclusive emotional experiences
The visual system must not shame users for:

Having no connections.

Receiving no responses.

Rejecting a recommendation.

Changing relationship preferences.

Taking a break.

Using accessibility features.

Declining optional permissions.

These principles must apply to empty states, onboarding, notifications and retention interfaces.

15. Localisation and internationalisation architecture
This is particularly important for Pik because the initial Indian market contains many languages and script systems.

Pik should be designed for internationalisation from the beginning rather than attempting to translate an English-only application later.

15.1 Internationalisation versus localisation
Concept

Meaning

Internationalisation (i18n)

Designing the application to support different languages and regions

Localisation (l10n)

Adapting the actual experience to a particular language and culture

Translation

Converting text from one language into another

Transcreation

Adapting messaging while preserving its intended emotional effect

Internationalisation is an architectural requirement. Localisation is an ongoing content and product process.

15.2 Proposed language roadmap
Language expansion strategy
Initial language foundation

English

Telugu

Hindi

Indian language expansion

Tamil

Kannada

Malayalam

Bengali

Marathi

Gujarati

Punjabi

Odia

International expansion

Spanish

French

German

Italian

Portuguese

Arabic

Other market-driven languages

Proposed rollout sequence. Language availability must be based on translation quality, demand and support readiness.

15.3 Language selection
Users should be able to choose their preferred Pik interface language independently of the phone's system language.

Requirements:

Offer an understandable language picker.

Display language names in their native scripts.

Remember user preferences.

Support changing language without losing progress.

Provide a fallback when a translation is unavailable.

Avoid partially translated critical safety flows.

Android supports per-app language preferences through its language configuration and locale APIs, including integration with Android 13's system-level app language settings. 

Android Developers
+1

15.4 Locale-aware formatting
Pik must correctly format:

Dates.

Time.

Currency.

Numbers.

Measurement units.

Calendars.

Plural forms.

Address formats.

Phone numbers.

For example, the same event may need different date formatting in India, the United States and Europe.

Unicode CLDR provides structured locale data and rules that can support this type of internationalisation. 

Unicode
+1

15.5 Script support
Pik should account for:

Latin.

Telugu.

Devanagari.

Tamil.

Kannada.

Malayalam.

Bengali.

Gujarati.

Gurmukhi.

Odia.

Arabic and other future right-to-left scripts.

This requires proper font coverage, shaping, bidirectional layout support and script-aware typography.

15.6 Mixed-language content
Mixed-script content must be treated as a first-class requirement.

Examples:

Telugu-English

ఈ weekend ఏదైనా movie కి వెళ్దామా?
Hindi-English

आज evening coffee के लिए चलते हैं?
English-Telugu

Let's plan something ఈ weekend!
Illustrative user-generated messages, not approved translation strings.

Pik must preserve:

Original characters.

Punctuation.

Emoji placement.

Word order.

User-selected scripts.

Cursor and selection behaviour.

Searchability across supported scripts.

15.7 Hinglish and code-switching
Hinglish and Telugu-English code-switching should not be treated as malformed language.

The system should support:

Mixed-language interface content where approved.

User-generated code-switching.

Mixed-language search queries.

Multilingual content moderation.

Language-aware recommendations.

Translation as an optional user-initiated capability.

An important research finding is that Unicode CLDR includes mechanisms for representing hybrid language locales, which demonstrates that multilingual and mixed-language use cases require more nuanced treatment than simply selecting one language per message. Unicode+1

15.8 Translation quality control
All critical interface content should undergo:
1. Translation.
2. Native-speaker review.
3. Contextual review.
4. Cultural review.
5. UI layout validation.
6. Accessibility review.
7. Final approval.
AI translation may assist the process, but should not independently approve safety, privacy, consent or legal terminology.
16. Localisation of emotional and social language
Pik is not a conventional utility application. Its language often communicates emotion, attraction, rejection, affection, humour and social intent.

Literal translation is therefore insufficient.
16.1 Emotional language categories
Category	Localisation requirement
Affection	Preserve warmth without exaggerating intimacy
Friendship	Maintain casual, welcoming language
Dating	Avoid awkward or overly formal translations
Rejection	Preserve dignity and neutrality
Safety	Maintain precise instructions
Humour	Adapt culturally rather than translate literally
Notifications	Avoid unnatural phrasing
AI responses	Preserve intended tone and uncertainty
Financial communication	Maintain exact monetary meaning
Privacy	Avoid ambiguous consent language
16.2 Tone consistency
Pik should define a multilingual content style guide.

For example:
- Friendly, not overly familiar.
- Romantic where contextually appropriate, not presumptive.
- Playful without being childish.
- Clear during safety-related situations.
- Neutral during moderation and rejection.
- Respectful during financial operations.
16.3 Cultural adaptation
Pik must not assume that every market shares the same conventions regarding:
- Dating.
- Friendship.
- Public profile information.
- Gifts.
- Family involvement.
- Social interactions.
- Festivals.
- Personal boundaries.
- Communication etiquette.
Cultural adaptation should be based on research and user validation, not stereotypes.
17. Content design and writing system
The visual design system must include a content design standard.
17.1 Writing principles
Context	Writing style
Navigation	Short and recognisable
Buttons	Action-oriented
Instructions	Clear and direct
Empty states	Encouraging and neutral
Errors	Specific and actionable
Safety	Precise and non-judgmental
AI explanations	Transparent and understandable
Financial information	Exact and unambiguous
Notifications	Relevant and concise
Onboarding	Progressive and approachable
17.2 Text-length resilience
All components must be tested with:
- Short English labels.
- Longer translated labels.
- Telugu script.
- Devanagari script.
- Mixed-language text.
- Long usernames.
- Long profile descriptions.
- Emoji-heavy content.
Do not assume translated strings will have the same length as their English equivalents.
17.3 Text embedded in graphics
Important information should not be baked into image assets.

Prefer real text components so content can be:
- Resized.
- Translated.
- Read by screen readers.
- Selected and copied.
- Reflowed.
This is consistent with WCAG's guidance on images of text. W3C

18. Design-system documentation and handoff
Prompt 39 should produce a central design-system specification.
18.1 Required design documentation
Document	Contents
Brand guidelines	Logo, visual personality and identity
Colour specification	Colour roles, themes and contrast
Typography specification	Font families, scales and script support
Layout specification	Spacing, grids and responsive layouts
Shape specification	Corners, surfaces and elevation
Iconography specification	Icon family and usage
Illustration specification	Visual style and asset rules
Motion specification	Animation and accessibility
Component catalogue	Reusable components and variants
Token registry	Semantic design values
Accessibility guidelines	Standards and testing
Localisation guidelines	Language and script handling
Content style guide	Voice, tone and terminology
Change governance	Versioning and approvals
18.2 Design-to-development handoff
Every approved component should have:
- Design reference.
- Component identifier.
- Variants.
- Dimensions.
- Token references.
- State definitions.
- Accessibility requirements.
- Interaction specifications.
- Localisation considerations.
- Acceptance criteria.
The handoff should minimise interpretation by engineers and prevent individual pillars from creating inconsistent implementations.
18.3 Version management
Recommended versioning:
- Major version: foundational design-system changes.
- Minor version: backward-compatible components or token additions.
- Patch version: corrections and minor refinements.
Breaking changes require impact assessment across all dependent screens and pillars.
19. Acceptance criteria
The following requirements should be used to evaluate the eventual design system.
ID	Requirement	Acceptance condition
P39-01	Visual identity	Approved brand guidelines exist
P39-02	Colour architecture	Semantic colour roles are documented
P39-03	Theme support	Light and dark themes are specified
P39-04	Colour accessibility	Required contrast checks pass
P39-05	Typography	Semantic typography scale is documented
P39-06	Script compatibility	Supported scripts render correctly
P39-07	Spacing	Standard spacing tokens are established
P39-08	Layout	Responsive layout rules are defined
P39-09	Shape system	Shared shape tokens are documented
P39-10	Iconography	Consistent icon library is established
P39-11	Illustration	Illustration guidelines are documented
P39-12	Motion	Motion system is documented
P39-13	Reduced motion	Motion alternatives are specified
P39-14	Component library	Reusable component catalogue exists
P39-15	Design tokens	Naming and governance are established
P39-16	Screen readers	TalkBack support is specified
P39-17	Motor accessibility	Alternative interactions are defined
P39-18	Text scaling	200% resizing support is validated
P39-19	Colour independence	Status is not communicated through colour alone
P39-20	Cognitive accessibility	Navigation and content principles are established
P39-21	Language selection	Independent app-language selection is specified
P39-22	Telugu support	Telugu typography and layout are validated
P39-23	Hindi support	Devanagari typography and layout are validated
P39-24	Code-switching	Mixed-language content is supported
P39-25	Locale formatting	Regional formatting is defined
P39-26	Translation quality	Native-speaker review process exists
P39-27	RTL readiness	Right-to-left support requirements are documented
P39-28	Governance	Design changes require controlled approval
P39-29	Cross-pillar consistency	All ten pillars use shared design foundations
P39-30	Design handoff	Engineering-ready specifications are documented
19.1 Proposed validation metrics
Metric	Measurement
Contrast compliance	Percentage of applicable combinations passing
Font rendering defects	Clipped or incorrectly rendered text
Screen-reader task completion	Successful completion of essential tasks
Text scaling failures	Layout failures at increased font settings
Localisation defects	Incorrect or incomplete translated content
Component reuse	Percentage of eligible screens using shared components
Design inconsistency	Number of unauthorised visual deviations
Translation comprehension	User comprehension across supported languages
Accessibility defect severity	Number and severity of accessibility issues
Cross-device consistency	Visual and functional consistency across tested devices
Targets must be approved through Prompt 40's usability validation framework.
20. Research risks and unresolved questions
Research area	Unresolved question	Why it matters	Next action
Brand identity	Which visual direction best communicates Pik's product positioning?	Determines brand recognition	Comparative design research
Colour palette	Which colours provide the best balance of expression and accessibility?	Affects visual identity and readability	Contrast and preference testing
Font selection	Which font combination works best across Indian scripts?	Affects readability and consistency	Device-based typography testing
Dark theme	Should dark theme be fully customisable or primarily system-controlled?	Affects design complexity	User preference research
Motion	Which animations improve comprehension without distraction?	Affects usability	Motion usability testing
Component system	How many components need custom treatment?	Affects design-system complexity	Component inventory audit
Code-switching	How should mixed-language search and content classification work?	Affects discovery and moderation	Multilingual user research
RTL	Which right-to-left markets are planned for launch?	Affects architecture and layout	Market prioritisation
Translation	Which content needs human approval?	Affects quality and operational cost	Content governance design
Accessibility	Which assistive-technology combinations require launch-blocking validation?	Affects inclusion	Accessibility test planning
International typography	Which fonts provide adequate glyph coverage?	Prevents missing characters	Font coverage analysis
Cultural adaptation	Which localised experiences require separate design research?	Prevents inappropriate assumptions	Regional research
20.1 Important limitation
This report establishes a detailed proposed design framework. It does not establish that the palette, typography, component library or translations have been validated with actual users.

The following work remains necessary:
- Visual identity exploration.
- Font and script rendering tests.
- Contrast testing of final colour pairs.
- Accessibility audits.
- Native-speaker review.
- User preference research.
- Component prototyping.
- Cross-device testing.
EXPANDED_COVERAGE — NOT FINAL APPROVAL
21. Proposed product decisions
The following decisions are recommended for formal review.
Decision ID	Proposed decision	Status
P39-D01	Pik will use one unified design system across all pillars	Proposed
P39-D02	Light and dark themes will be supported	Proposed
P39-D03	Colour will use semantic tokens	Proposed
P39-D04	Typography will use script-aware font fallbacks	Proposed
P39-D05	Shared components will be centrally governed	Proposed
P39-D06	Accessibility will be a launch requirement	Proposed
P39-D07	WCAG 2.2 AA will be the accessibility baseline	Proposed
P39-D08	TalkBack support will be mandatory	Proposed
P39-D09	User font scaling will be respected	Proposed
P39-D10	Reduced-motion preferences will be respected	Proposed
P39-D11	English, Telugu and Hindi will be initial language candidates	Proposed
P39-D12	Mixed-language user content will be supported	Proposed
P39-D13	Language selection will be independent of device language	Proposed
P39-D14	Native-speaker review will be required for critical translations	Proposed
P39-D15	Future RTL support will be considered in the foundation	Proposed
P39-D16	Design tokens and components will have version governance	Proposed
These decisions are not approved implementation specifications. They must be reviewed against the other planning-stage findings.
22. Research source register
The following are the principal sources used for this research.
Source	Research application
W3C — WCAG 2.2	Accessibility requirements
WCAG — Contrast Minimum	Colour contrast
WCAG — Resize Text	Text scaling
Android — Accessibility Design	Native Android accessibility
Jetpack Compose — Semantics	Screen-reader semantics
Android — Scalable Content	Dynamic font scaling
Material Design 3 — Theming	Brand and design systems
Material Design 3 — Design Tokens	Semantic tokens and typography
Android — Language Support	Per-app language preferences
Android — Multilingual Support	Internationalisation
Unicode CLDR	Locale and language data
Unicode — Hybrid Locales	Mixed-language localisation
Evidence limitations
The source register provides an initial authoritative foundation. It does not constitute a complete systematic review of typography research, Indian-language UX studies, multilingual moderation research or accessibility testing across all device categories.

Those remain open research areas.
23. Prompt 39 completion assessment
Prompt 39
Visual design system, accessibility and localisation
Report produced
Deliverable	Status
Visual identity framework	Covered
Colour system	Covered
Light and dark themes	Covered
Typography system	Covered
Indian script typography	Covered
Spacing and layout	Covered
Iconography and illustration	Covered
Motion system	Covered
Component library	Covered
Design tokens	Covered
Accessibility framework	Covered
Assistive technology	Covered
Inclusive design	Covered
Localisation architecture	Covered
Telugu-English and Hindi-English	Covered
Internationalisation	Covered
Acceptance criteria	Covered
Research gaps	Covered
Outstanding: Final brand approval, production-ready design tokens, font validation, accessibility audits, native-speaker validation, visual prototypes and formal product approval.
24. Next prompt — Prompt 40
Next in sequence
40. UX validation and usability testing framework
Stage 4 — UX Design

Exact original objective:

Establish usability evaluation methods, prototypes, task scenarios, user testing, accessibility testing, heuristic evaluation, cognitive walkthroughs and success metrics. Define usability thresholds, issue severity, research participant selection, test documentation and design approval criteria. Produce a validation framework that can be applied before development.
Research scope
1. Usability evaluation methodologies.
2. Prototype fidelity and testing strategy.
3. User research and participant recruitment.
4. Task scenarios across all ten pillars.
5. Accessibility testing.
6. Nielsen heuristic evaluation.
7. Cognitive walkthroughs.
8. Quantitative and qualitative success metrics.
9. Usability thresholds and issue severity.
10. Research documentation and evidence management.
11. Design validation and approval gates.
12. Pre-development UX readiness criteria.
Expected output: A comprehensive validation framework demonstrating how Pik's entire UX will be tested and approved before application development begins.
Sequence continuity: Prompt 36 completed, Prompt 37 previously produced, Prompt 38 completed, Prompt 39 completed. Next is Prompt 40.

The eight-stage planning requirement remains in force: completing a report does not automatically approve its proposed decisions. No application development begins before all planning stages are completed and an explicit GO decision is issued.

next
Worked for 1m 13s
