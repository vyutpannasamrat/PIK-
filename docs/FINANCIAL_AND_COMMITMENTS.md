# Pik Prema Ishq Kadal — Financial Intelligence & Commitments

## 1. Double-Entry-Inspired Financial Ledger

### 1.1 Core Accounting Rules
- **Exact decimal monetary representation** (`NUMERIC`/`DECIMAL`) — **never floating-point**.
- **Currency-aware records** (e.g., INR `₹`).
- **Immutable transaction history**, transaction isolation, optimistic concurrency, audit trails, dispute workflows, explicit mutual confirmation.
- **Idempotent settlement operations**.
- **Gifts Are Not Debt**: Gifts must be recorded in `gifts` / `gift_recipients` separately and **must NEVER automatically be counted as money owed**.

### 1.2 Transaction Record Fields
Transaction ID, Creator, Participants, Total amount, Currency, Date, Expense category, Split methodology, Individual shares, Payment records, Confirmation status, Dispute status.

### 1.3 Net Settlement Calculation
Example: A paid ₹2,000, B paid ₹500; agreed shared expenses = ₹2,500 (₹1,250 each):
$$\text{Net settlement} = 1250 - 500 = ₹750$$
Person B owes Person A ₹750, subject to both parties' agreed records.

### 1.4 Breakup Settlement Workflow
Ending a relationship must **never** automatically create a payment obligation:
1. Both users end connection -> Freeze new shared records.
2. Retrieve shared expenses & reimbursements; **exclude gifts**.
3. Calculate balances & present separate statements.
4. Both users review -> If both agree, mark settlement agreed; if not, open dispute.

---

## 2. Commitments, Promises & Notification Scheduler

### 2.1 Notification Categories & Delivery
Delivered via **Firebase Cloud Messaging (FCM)** and in-app inbox:
- New message, New connection, Promise reminder, Date reminder, Birthday (user-approved), Story update, Milestone, Settlement update, Security alert.

### 2.2 Server-Side Durable Scheduler
Do NOT rely on the Android app being open. Build a durable job queue with:
- Scheduled jobs, retry queues, delivery records, deduplication, failure handling.
- **User timezone handling** (`Asia/Kolkata`, etc.) and **quiet hours** + notification preferences.
- **Recurrence Rules**:
  - Weekly: `frequency: WEEKLY, interval: 1, timezone: Asia/Kolkata, start_date: 2026-12-04, end_date: null`
  - Every 4 days: `frequency: DAILY, interval: 4`
