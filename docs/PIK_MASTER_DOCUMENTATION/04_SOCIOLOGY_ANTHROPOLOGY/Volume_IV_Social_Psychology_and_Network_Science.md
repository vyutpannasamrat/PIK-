# Volume IV — Social Psychology, Group Behaviour, Cooperation & Social Network Science

> **Core Distinction**: Keep **individual psychological experience**, **observable social behaviour**, and **mathematical network structure** strictly separate. A message exchange is not automatically a friendship; a graph cluster is not automatically a self-identified community.

---

## 1. Levels of Analysis & Social Identity
- **Six Levels**: Individual (preferences), Dyadic (friendship/dating), Group (3+ shared-interest), Network (Social Circle), Institutional (moderation policies), Societal (cultural participation).
- **Social Identity & Self-Categorisation (Tajfel & Turner; Turner et al.)**: Social categorisation -> social identification -> social comparison; people shift dynamically between personal and overlapping group identities.
  - *Evidence*: 27-intervention meta-analysis ($N = 2{,}230$, Hedges' $g = 0.66$ for health outcomes, context-dependent); Choi & Hogg self-uncertainty meta-analysis (35 studies, $N = 4{,}657$).
  - *Pik Constraint*: Users choose their own groups/identities; never assign sensitive identities or infer them from demographics.
- **Group Cohesion**: Social, Task, Emotional, and Structural cohesion. High cohesion can foster support OR conformity/groupthink/exclusion — measure community health multi-dimensionally.

---

## 2. Social Influence, Conformity & Social Norms
- **Social Influence**: Informational, Normative, Referent informational influence.
- **Conformity (Asch; Capuano & Chekroun 2024 PRISMA review, 48 studies)**: Varies by unanimity, size, ambiguity, public/private response, culture, and dissenting allies. Support private voting and visible dissent options.
- **Descriptive vs. Injunctive Norms (Albarracín et al. 2024 Nature; 2025 social-norm RCT meta-analysis)**: Observed behaviour (*"many attend"*) $\neq$ group approval (*"everyone should attend"*). Never invent community stats; show population and time window; allow hiding popularity metrics.

---

## 3. Social Exchange, Reciprocity & Equity
- **Social Exchange Theory**: Conceptual $V = R - C$, Comparison Level ($CL$), $CL_{\text{alt}}$; 2023 systematic review (3,649 screened -> 46 reviewed).
- **Reciprocity & Equity**: $\frac{O_A}{I_A}$ vs. $\frac{O_B}{I_B}$ is *perceived* and non-commensurable across time/currencies (money vs. emotional support vs. planning).
- **Finance Rule**: Keep payments, gifts, shared expenses, reimbursements, agreed debts, non-financial contributions, and fairness perceptions strictly separate.

---

## 4. Cooperation & Social Dilemmas
- **Paradigms**: Prisoner's Dilemma, Public Goods, Dictator, Ultimatum, Trust, Gift-Exchange, Common-Pool Resource, Volunteer's Dilemma.
- **Meta-Analyses**:
  - **Jin, Spadaro & Balliet (2025)**: 6 decades, 2,340 effects ($N = 229{,}528$) + 909 within-study manipulations — lower conflict of interest, communication, and sanctions strongly linked to cooperation.
  - **Balliet, Mulder & Van Lange (2011)**: 187 effect sizes — reward ($d = 0.51$) and punishment ($d = 0.70$) in experimental dilemmas.
- **Pik Rule**: Build collaborative shared goals/bucket lists/events without compulsory competition or penalising unequal participation.

---

## 5. Homophily, Weak Ties & Social Capital
- **Homophily (McPherson, Smith-Lovin & Cook, 2001)**: Status homophily vs. Value homophily; **opportunity structures** (proximity, classes, workplaces) often explain ties better than conscious preference. Combine shared-interest discovery with cross-interest/community exploration.
- **Strength of Weak Ties (Granovetter, 1973)**: Strong ties (emotional support) + Weak ties (bridging new information/communities) are both essential.
- **Social Capital (Liu, Ainsworth & Baumeister, 2016)**: 58 articles — bridging ($k=50, N=22{,}290, r=.32$) and bonding ($k=43, N=19{,}439, r=.26$), correlational. Support Emotional, Instrumental, Informational, Appraisal, and Companionship support without equating contact count to support.

---

## 6. Social Network Math, Centrality, Community & Contagion
- **Multiplex Graphs ($G=(V,E)$)**: Never collapse Follow, Confirmed Friendship, Dating Interest, Group Membership, Block, Mute, Event Participation, and Shared Commitment into one generic edge.
- **Centrality (Das, Samanta & Pal, 2018)**: Degree $C_D(i) = \frac{k_i}{n-1}$, Betweenness $C_B(v) = \sum_{s \neq v \neq t} \frac{\sigma_{st}(v)}{\sigma_{st}}$, Closeness $C_C$ / Harmonic $C_H(v) = \sum_{u \neq v} \frac{1}{d(v,u)}$, Eigenvector $Ax = \lambda x$. *Never display centrality as a public popularity/worth ranking.*
- **Community Detection**: Newman (2006) modularity $Q = \frac{1}{2m}\sum_{ij}(A_{ij} - \frac{k_i k_j}{2m})\delta(c_i, c_j)$; Louvain, Leiden, Girvan–Newman, Spectral, Label Propagation, Infomap, **Overlapping** communities (2024 ML mapping study). Users belong to multiple overlapping groups; never convert inferred clusters into visible labels.
- **Contagion vs. Homophily (Aral, Muchnik & Sundararajan, 2009)**: 27.4M IM users — earlier methods overestimated peer influence by 300–700% (homophily accounted for >50% of perceived contagion). Separate verified referrals from causal influence claims.
- **Diffusion & Dynamics**: SIR equations ($\frac{dS}{dt}=-\beta SI$, $\frac{dI}{dt}=\beta SI-\gamma I$, $\frac{dR}{dt}=\gamma I$) are epidemiological analogies only; evaluate Independent Cascade / Linear Threshold and SIENA/SAOM longitudinal models with strict assumptions.

---

## 7. Social Network Data Engineering & Experiments
- **Conceptual PostgreSQL Tables**: `social_nodes`, `social_edges`, `groups`, `group_memberships`, `social_interactions`.
- **15 Domain Events**: `FriendRequestCreated`, `FriendRequestAccepted`, `FriendshipEnded`, `UserFollowed`, `UserUnfollowed`, `GroupCreated`, `GroupJoined`, `GroupLeft`, `GroupInvitationSent`, `GroupInvitationAccepted`, `GroupInvitationDeclined`, `EventJoined`, `EventCancelled`, `UserBlocked`, `UserUnblocked`.
- **Data Minimisation**: Social graphs can leak sensitive associations (religion, politics, health, orientation, location); keep private groups private and enforce blocks everywhere.
- **Cluster-Randomised Experiments**: Adjust sample sizes with Design Effect $DE = 1 + (m-1)\rho$ when randomising communities.

---

## 8. Next Volume Queue (Communication Science, Linguistics & Interpersonal Interaction)
30 topics queued: Linguistics, Psycholinguistics, Sociolinguistics, Pragmatics, Speech-act theory, Conversation analysis, Turn-taking, Conversational repair, Active listening, Nonverbal communication, Paralinguistics, Text-based communication, Multilingual communication, Code-switching, CMC, CSCW, Communication accommodation theory, Uncertainty reduction theory, Social information processing theory, Hyperpersonal communication, Self-disclosure, Communication privacy management, Conflict communication, Interpersonal responsiveness, Emotional validation, Apologies & forgiveness, Humour & play, Miscommunication, Conversation initiation/maintenance, Computational linguistics & NLP.
