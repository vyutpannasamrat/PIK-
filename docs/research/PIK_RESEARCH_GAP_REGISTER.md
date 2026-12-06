# Pik Prema Ishq Kadal — Research Gap & Licensing Blocker Register

## 1. High-Priority Gaps & Blockers
| Gap ID | Category | Description | Impact on Pik | Next Action |
| :--- | :--- | :--- | :--- | :--- |
| `GAP-001` | **Licensing Blocker** | **HEXACO-PI-R** (60/100/200) is copyrighted by Lee & Ashton and requires formal permission, graduate psychology qualifications, and per-administration fees for commercial apps. | Cannot embed HEXACO-PI-R items directly in Pik without commercial license. | Use **IPIP Big Five** (Public Domain) + IPIP Honesty-Humility / fairness proxies, or seek formal HEXACO commercial license if needed. |
| `GAP-002` | **Legal / Compliance** | India **DPDP Act 2023 & Rule 10** invalidates self-declared 18+ checkboxes/DOB; requires verifiable age assurance (e.g., DigiLocker virtual tokens / privacy-preserving age estimation). | Blocks production onboarding in India until age-verification vendor/integration is selected & legally reviewed. | Keep `AgeVerificationProvider` abstracted behind interface (`BLOCKED` pending provider + legal review). |
| `GAP-003` | **Cross-Cultural Validity** | Non-Hindi Indian language psychometric invariance (Telugu, Tamil, Bengali, Malayalam, Kannada, Marathi, Punjabi) for attachment & Big Five scales is sparse. | Comparing scores across regional languages without scalar invariance testing is invalid. | Run multi-group CFA / DIF validation before cross-language score normalization. |
| `GAP-004` | **NLP Limitation** | Hinglish/code-mixed sentiment & emotion models suffer from unstandardized Romanized spelling, negation/sarcasm errors, and scarce fine-grained emotion corpora. | High false-positive risk if applied to private chats. | Do NOT deploy chat emotion/sentiment classifiers on private messages; restrict NLP to opt-in topic matching. |
| `GAP-005` | **Dataset Licensing** | Individual dataset commercial-use terms on OSF, ICPSR, and Harvard Dataverse have not yet been audited per-dataset. | Prevents immediate offline ML training on external corpora. | Audit dataset licences in Batch 4 before downloading any participant-level data. |

## 2. Medium-Priority Gaps
- `GAP-006`: Rural & Tier-2/Tier-3 Indian young-adult digital friendship & dating studies (current qualitative studies skew toward Bengaluru, Mumbai, Delhi/NCR).
- `GAP-007`: Direct DOI resolution and full-text effect-size extraction for redirected `search_web` links (`SRC-0001`..`SRC-0016`).
- `GAP-008`: Undiscovered disciplines in Volume IV (HCI/Dark Patterns, Health/Hygiene behaviour change, Spatial/Geofencing privacy, Care Ethics).
