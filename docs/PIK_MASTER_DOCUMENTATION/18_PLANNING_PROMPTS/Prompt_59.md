Prompt 59 — Payments, gifts, expenses and financial compliance
Research objective: Establish compliant payment, subscription, refund, gift, expense and financial-record systems.
1. First distinguish the financial capabilities
Pik's features may involve several legally different activities:
Capability	Nature
Subscription	Payment for access to Pik services
Gift recommendation	Recommendation only; no financial transaction
Gift purchase	Purchase from an external merchant or integrated provider
Expense tracking	Record of a user-entered or mutually acknowledged expense
Expense split	Calculation of a proposed contribution
Payment collection	Actual movement or acceptance of funds
Stored credits	Potential stored-value or prepaid-payment implications
Recurring billing	Mandated recurring payment process
The product must not assume that these are all ordinary database features. Actual handling of money can trigger regulated obligations.
2. Indian payment-provider requirements
The Reserve Bank of India's 2025 Master Direction on Regulation of Payment Aggregators establishes requirements for entities undertaking payment-aggregator business. The current RBI page indicates an update dated 11 November 2026. It addresses authorisation, governance, dispute management, security, fraud prevention and merchant due diligence. rbi.org.in+1


Recommended architecture: Pik should integrate with an appropriately authorised payment provider rather than independently receive, pool, hold or settle user funds.

The distinction matters:
- Using a payment provider does not automatically make Pik a payment aggregator.
- Pik's actual role in the transaction matters.
- Collecting funds for multiple merchants or controlling settlement can change the regulatory analysis.
- The final business model needs Indian payments counsel review.
3. Subscriptions and recurring payments
The RBI's Digital Payments — E-mandate Framework, 2026 covers recurring transactions using cards, prepaid payment instruments and UPI. It includes mandate registration, authentication, notifications, revocation and dispute-resolution requirements. rbi.org.in


NPCI's October 2025 UPI AutoPay enhancement requires user-driven mandate lifecycle controls, including viewing and porting mandates. It also prohibits inducements to solicit mandate portability. npci.org.in


Pik should therefore provide:
- Clear subscription price and billing interval.
- Explicit recurring-payment authorisation.
- A visible subscription-management route.
- Cancellation and mandate-revocation guidance.
- Renewal and transaction notifications where applicable.
- Clear refund and dispute policies.
- No misleading cancellation journey or hidden recurring charges.
4. Gifts and expense records
Pik should distinguish three different concepts:
- Gift: A voluntary transfer with no expectation of repayment.
- Expense contribution: A mutually acknowledged share of a cost.
- Debt or loan: A separate agreement with repayment expectations.
The application must not automatically transform a gift into a debt or treat an unaccepted expense suggestion as an obligation.

For shared expenses, record:
- Creator and participants.
- Amount and currency.
- Purpose and date.
- Whether the record is proposed, accepted, disputed or settled.
- Evidence or receipt, if voluntarily attached.
- Change history.
- User corrections and dispute status.
A “settled” label should mean the relevant users have confirmed the settlement or a connected payment provider has supplied a reliable transaction status. A manually edited expense record is not proof that money moved.
5. Gift and financial safety
- No coercive gift prompts.
- No public ranking of who spends more.
- No automatic debt calculation from relationship activity.
- No sharing of financial information without permission.
- No pressure to disclose income or spending capacity.
- No suggestion that payment creates emotional entitlement.
- Provide reporting for suspected financial exploitation.
6. Tax and cross-border considerations
Tax treatment can depend on the nature of the transaction, parties, amounts, jurisdiction and whether Pik is selling a service, acting as an intermediary or facilitating a gift. This cannot be resolved through a universal product rule.

Proposed Pik decisions
1. Use a regulated third-party provider for payments.
2. Do not launch an internal wallet or stored-value system without separate regulatory analysis.
3. Treat expense sharing as an optional recordkeeping feature, not debt enforcement.
4. Keep gifts distinct from loans and expense contributions.
5. Make subscription cancellation and refund information clear.
6. Keep financial records access-controlled and auditable.
Research gaps
- Payment provider and merchant-of-record model are not selected.
- App-store billing rules require separate review.
- Tax treatment of gift-related features needs Indian tax advice.
- International payment, foreign-exchange and cross-border settlement rules remain open.
Research status: EXPANDED_COVERAGE — REQUIRES_SPECIALIST_REVIEW
