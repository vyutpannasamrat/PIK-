# Volume V — Communication Science, Linguistics, Conversation Dynamics & Interpersonal Interaction

> **Central Principle**: A message is observable evidence of communication, NOT a transparent window into the sender's internal state. Text, response timing, punctuation, emojis, and language patterns are ambiguous and must NEVER be treated as reliable proof of attraction, honesty, anger, commitment, or affection.

---

## 1. Communication Models, Pragmatics & Speech Acts
- **Linear, Interactional & Transactional Models**: Linear (notifications/broadcasts), Interactional (chat Q&A/support), Transactional (ongoing conversations/conflict/groups — model as a sequence of events, not isolated messages).
- **Semantics vs. Pragmatics**: Literal sentence (*"Can you open the window?"*) vs. contextual communicative intention (request).
- **Speech-Act Theory (Austin & Searle)**: Locutionary, Illocutionary, Perlocutionary acts; 5 categories (Assertive, Directive, Commissive, Expressive, Declaration). Map to uncertain NLP labels (`Greeting`, `Question`, `Request`, `Invitation`, `Agreement`, `Disagreement`, `Gratitude`, `Apology`, `Promise`, `Boundary`, `Clarification`, `Farewell`) — never verified facts about user intent.
- **Politeness & Face (Goffman; Brown & Levinson)**: Positive face (acceptance) vs. Negative face (autonomy); directness/indirectness vary culturally -> provide user-controlled communication style preferences (`direct`, `gentle`, `playful`, `detailed`).

---

## 2. Conversation Analysis (CA): Turn-Taking, Adjacency Pairs & Repair
- **Turn-Taking & Adjacency Pairs**: Greeting->Greeting, Question->Answer, Invitation->Accept/Refuse, Apology->Acknowledgement, Request->Compliance/Refusal/Negotiation. A delayed reply is NOT a deliberate refusal.
- **Conversation Rescue**: Offer context-aware options (answer, follow-up, acknowledge, share related experience, clarify, change topic, polite close) — never assume every unanswered message needs another message.
- **Conversational Repair**: Self-initiated self-repair, other-initiated repair, clarification, reformulation -> make edit, typo correction, reply-to-specific, quote, undo accidental reaction, and "clarify misunderstanding" effortless.

---

## 3. Self-Disclosure, Perceived Partner Responsiveness & CMC
- **Self-Disclosure & Liking**: Bidirectional/moderated meta-analytic links; 2022 experiment ($N=253$) showed higher-intensity disclosure increased PPR and intimacy (face-to-face > CMC); 5-study online/offline comparison showed deeper online disclosure sometimes *reduced* intimacy/satisfaction. *Rule*: Pace disclosure optionally, allow skipping, never reward sensitive disclosure with ranking boosts.
- **Perceived Partner Responsiveness (PPR)**: Understanding, Validation, Caring (2022 study: baseline responsiveness shapes interpretation; 2023 review). AI must never auto-generate intimate/romantic language for the user.
- **CMC — Walther's Social Information Processing & Hyperpersonal Model (25-yr review)**: Asynchronous text lacks cues and can trigger idealisation via selective self-presentation and feedback loops. Keep verification explicit, avoid over-claiming compatibility, and support safe online-to-offline transitions.
- **Communication Accommodation Theory (Giles; 149-article review, 76 effects, $N=18{,}382$; 2025 operationalisation)**: Convergence, divergence, maintenance -> support language/tone/voice-vs-text preferences without mocking slang or dialect.

---

## 4. Emojis, Reactions & Multilingual Code-Switching
- **Emoji Pragmatics**: 2021 WhatsApp study ($N=50$), 2021 warmth/comprehension study, 2024 incongruence studies ($N=723, 309, 296$) -> incongruent emojis reduce comprehension and shift perceived valence toward the emoji.
- **Reaction Architecture**: Distinguish message reactions (`Happy`, `Sad`, `Rose`, `Angry` + expanded library), standalone emojis, replies, edits, and removals. A `Rose` reaction is NOT proof of romantic interest; a `Sad` reaction is NOT depression.
- **Multilingual & Hinglish Code-Switching (India-First)**:
  - Studies: Hindi–English Twitter script-mixing (ACL Anthology), 2024 open-access computational Hinglish evolution (Nature), 2023 Indian code-switching survey, 2024 Andhra University 500-update study.
  - **Rule**: Support language/script ID, transliteration, code-mixing, and **optional user-triggered translation** (always preserve original message + allow reporting bad translations; never auto-translate everything).

---

## 5. Communication Privacy Management (CPM) & Conflict Repair
- **Petronio's CPM Theory**: Privacy ownership, privacy control, privacy turbulence, co-owned information boundaries. Receiving a message/photo NEVER grants permission to forward, publish, or feed into AI training.
- **Privacy Calculus**: $D = f(B_p, R_p, C_p)$; 2024 meta-analysis (130 samples, 110 articles, $N=53{,}024$) + 2024 309-study review.
- **Conflict & Apologies**: Demand–withdraw (74-study meta-analysis, $N=14{,}255$) is relational/contextual — never label users. Emotional apologies (2025 meta-analysis, 22 studies) facilitate forgiveness, but apologies never obligate forgiveness or reconciliation.
- **Connection Repair**: Voluntary non-accusatory framing -> both state perspectives -> optional mutually confirmed agreement -> either can decline anytime.

---

## 6. Computational Linguistics, NLP Evaluation & 8-System Architecture
- **NLP Boundary**: Sentiment (pos/neg/neutral) $\neq$ emotion recognition $\neq$ internal state. Sarcasm, irony, Hinglish, negation, and slang break naive classifiers.
- **Mandatory Evaluation Metrics**: Precision, Recall, $F_1$, Calibration, plus **per-language/script/code-mixed** false-positive/false-negative rates and user correction rates.
- **8 Purpose-Specific Communication Systems**: (1) Communication Context Engine, (2) Conversation Flow Engine, (3) Multilingual Communication Engine, (4) Conversation Rescue Engine, (5) Communication Preference Engine, (6) Privacy & Consent Engine, (7) Conflict Repair Assistant, (8) Opt-in Communication Analytics.


---

## 7. Message Processing Pipeline & Conceptual Communication DDL
- **Pipeline**: `User sends message -> Consent & access checks -> Language & script detection -> Message storage -> Safety checks -> Optional NLP -> Conversation context -> Optional assistance -> User reviews suggestion -> User decides whether to send -> Recipient receives`.
- **Rules**: AI suggestions are NEVER sent automatically; original messages remain distinguishable from suggestions; moderation and relationship analytics have separate purposes/access policies; users can disable optional AI features.
- **Conceptual PostgreSQL Tables**: `communication_preferences`, `conversation_messages`, `message_reactions`, `ai_processing_permissions`, `conversation_suggestions`.

---

## 8. Proposed Communication Experiments & Ethical Limits
- **10 Proposed Studies**: Conversation starters, Starter diversity, Optional translation, Code-mixing support, Communication preferences, Message clarification, Emoji reactions, Conflict repair, Privacy controls, Conversation summaries.
- **Prohibited Optimization Targets**: Never optimize for increasing personal disclosure, keeping someone messaging against their wishes, emotional dependency, exploiting delayed replies, inducing jealousy, or bypassing boundaries.
- **Measurement Rule**: Never substitute raw message counts for comprehension, responsiveness, intimacy, or communication satisfaction.

---

## 9. Named Key Sources & Regional Language Backlog
- **Exact Attributions Added**: Walther (1996); Walther & Whitty (2020); Collins & Miller (1994); Choi & Toma (2022); Lee, Gillath & Miller (2019); Soliz & Giles (2014); Forest (2022); Russell et al. (2025); Ashuri & Halperin (2024); Srivastava, Bali & Choudhury (2020); Demand–withdraw meta-analysis (2014).
- **Regional Language Backlog**: Dedicated evaluation of Telugu, Punjabi, Hindi, Tamil, Bengali, Kannada, and Malayalam corpora, script/code-mixing, translation, and moderation performance remains required.
- **Next Volume Queue**: 30 topics on Attraction, Friendship Formation & Relationship Development.
