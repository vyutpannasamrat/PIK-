Prompt 66 — UX, accessibility and usability validation
Original objective: Validate the complete screen inventory, navigation, interaction patterns, accessibility, localisation, readability, error recovery and learnability. Define usability test protocols and measurable acceptance thresholds. Identify cognitive overload, inconsistent patterns, unnecessary steps and experiences that could create emotional or social pressure.
1. Accessibility and usability standards
WCAG 2.2 is a current W3C Recommendation and adds success criteria beyond WCAG 2.1. It addresses a range of visual, auditory, physical, speech, cognitive, language and learning needs. ISO/IEC 40500:2025 also adopts WCAG 2.2 as an international standard. w3.org+2


For Pik's Android-first product, WCAG is a useful reference, but web-oriented criteria must be translated into applicable native Android accessibility practices. Android's own accessibility guidance recommends a combination of automated tools, semantics inspection and testing with users with disabilities. developer.android.com+1

2. UX validation dimensions
Dimension	What to evaluate
Learnability	Can a first-time user understand the interface?
Efficiency	Can a returning user complete common tasks without unnecessary steps?
Memorability	Can users return after inactivity and understand the interface?
Error prevention	Does Pik prevent accidental high-impact actions?
Error recovery	Can users undo or safely recover from mistakes?
Accessibility	Can users operate core flows with assistive technology?
Readability	Are content and controls understandable at different text sizes?
Cognitive load	Does the interface demand unnecessary memory or attention?
Emotional safety	Does the UI avoid coercive urgency, guilt and social pressure?
Localisation	Does the interface work across scripts, languages, currencies and time zones?
3. Critical Pik usability scenarios
Test the following tasks with realistic participants:
1. Register and understand the age and privacy requirements.
2. Complete a profile while skipping optional questions.
3. Find people for a selected intent.
4. Understand why a profile or post is recommended.
5. Decline or block a connection request.
6. Find a message and manage media permissions.
7. Report harassment.
8. Propose a shared activity and withdraw it.
9. Revoke location or calendar access.
10. Correct a profile preference.
11. Understand a compatibility explanation.
12. Delete an account and understand what happens to shared records.
4. Accessibility test matrix
Include:
- Screen-reader navigation and meaningful labels.
- Focus order and focus visibility.
- Text scaling and layout reflow.
- Contrast and non-colour status indicators.
- Touch target size and spacing.
- Keyboard and switch-access navigation where applicable.
- Captions and transcripts for supported audio/video.
- Reduced-motion preferences.
- Accessible error identification and recovery.
- Alternative ways to complete gestures.
- Clear semantics for custom Compose components.
- Accessible authentication and verification.
Android Compose testing uses the semantics tree, which is also used by accessibility services. The platform provides automated testing and UI inspection tools, but automated checks cannot replace actual assistive-technology and user testing. developer.android.com+1

5. Proposed usability measurement
Use task-level metrics:
- Task completion rate.
- Time on task.
- Critical error rate.
- Number of assistance requests.
- Abandonment rate.
- Misunderstanding rate.
- User-reported ease and confidence.
- Accessibility defects by severity.
- Recovery success rate.
Do not set universal numeric targets before baseline testing. A 90% completion target might be reasonable for one task but inappropriate for a complex safety or account-recovery journey. Thresholds should be set by task criticality and risk.
6. Emotional and social-pressure audit
