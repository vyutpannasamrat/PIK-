# Pik Prema Ishq Kadal — Design System & Connection State Machine

## 1. Visual Identity & Design Direction
Never use generic dating-app templates, generic blue-and-white SaaS interfaces, or repetitive purple gradient cards.

- **Direction**: Distinctive, bold, expressive, premium, youthful, playful, emotionally engaging, visually memorable.
- **UI Stack**: Jetpack Compose + Material 3 + custom Pik design system (`core-designsystem`).
- **System Pillars**:
  - Custom typography & rich visual hierarchy.
  - Distinctive, bold color combinations (accessible contrast & thoughtful dark/light themes).
  - Feature-specific recognizable visual identities unified under one design system.
  - Creative animated elements, material-inspired connection graphics, smooth micro-interactions, interactive transitions, custom badges, and high-quality empty states.
- **Media & Capture**: Coil (image loading), CameraX (Snap-like camera & filters), Media3 (audio & video playback).
- **Animation Technologies**: Jetpack Compose Animation, Lottie, Rive, custom Canvas drawing, vector animations, particle effects, Material shaders where supported.

---

## 2. Expressive Chat Reactions & Themes
- **4 Primary Expressive Chat Reactions**: **Happy**, **Sad**, **Rose**, **Angry** (with animated/fading visual effects), alongside an expanded reaction library, stickers, and GIFs.
- **Custom Chat Themes**: Per-connection or user-customizable chat themes.

---

## 3. Gamification & Connection State Machine
Ranks MUST be implemented as a server-authoritative state machine — a connection must never jump from `Stranger` to `Partner` merely due to high message volume. Store rank definitions and animation metadata on the backend so new badges and visual events can be added without a full app update.

### 3.1 17-Stage Material-Based Visual Progression
| Stage | Rank | Material / Visual Metaphor |
| :--- | :--- | :--- |
| **01** | `Randoms` | Two disconnected objects |
| **02** | `Stranger` | Two loose bricks |
| **03** | `Pik` (Someone I Know) | Two bricks beginning to align |
| **04** | `Hi & Hello` | Initial brick contact / spark |
| **05** | `Friend` | Connected bricks |
| **06** | `Close Friend` | Bricks with cement |
| **07** | `Best Friend` | Reinforced iron structure |
| **08** | `Crush` | Developing connection with animated threads / strings |
| **09** | `Date` | A bridge beginning to form |
| **10** | `Partner` | Strong interconnected structure |
| **11** | `Love` | Glowing, reinforced structure |
| **12** | `True Love` | Deeply luminous reinforced structure |
| **13** | `Prema` | Interwoven, growing structures |
| **14** | `Ishq` | Elaborate interconnected structure |
| **15** | `Kadal` | Dynamic, living connection |
| **16** | `Partner for Life` | Complete, stable structure |
| **17** | `Ready to Settle` | Unique final animated monument |

- **Strands / Stress Visuals**: Visual strings/ropes show connection tension (strands fraying when neglected/unanswered, or being repaired during Connection Repair).
- **Below / Safety Flags**: Behaviour-triggered safety demotions or flags (e.g., spam/creep/stalking behaviours) handled strictly by the Safety & Moderation subsystem with abuse prevention and appeals.
- **Rank Asset Definitions**: `rank_randoms.json`, `rank_stranger.json`, `rank_friend.json`, `rank_close_friend.json`, `rank_crush.json`, `rank_date.json`, `rank_partner.json`, `rank_prema.json`, `rank_ishq.json`, `rank_kadal.json`, `rank_lifetime.json`.

### 3.2 Connection Portal Contents & Breakup Archive
The Connection Portal displays:
- Current rank & rank history
- Shared achievements & mutual milestones (`Memory Lane`, `First Everything`)
- Connection activities & `Promise Garden` (things promised to each other)
- Communication patterns (opt-in) & shared interests
- Connection strengths and areas to improve

**Mandatory Rules**:
1. **Mutual consent** and **explicit status confirmation** required for upgrades.
2. **Non-linear progression**: Users may choose friendship (`Friend` / `Close Friend` / `Best Friend`) without ever pursuing romance.
3. Supports **reversal of status**, **rejection of upgrade**, **expired requests**, **relationship termination**, **historical status retention**, and **abuse prevention**.
4. **Partner Discovery Pause**: When a mutually confirmed exclusive romantic partner (`Partner`+) is active, discovery recommendations for other users are paused.
5. **Breakup Archive**: Ending a relationship transitions the portal into a **relationship archive** rather than silently deleting everything, letting both parties retain independent control over their own records and shared media access.
