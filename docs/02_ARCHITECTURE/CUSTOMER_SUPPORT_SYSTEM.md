# PIK Customer Support System (`F-28`, `ADR-039`)

## 1. Core Mandate
- **100% Human-Operated**: Every customer reply is written by an authenticated human `SupportStaff` member. Zero AI chatbots, zero LLM-generated replies, and zero AI reply suggestions (`AI_SUPPORT_FORBIDDEN`).
- **Navigation**: `You / Profile → Settings → Help & Support` (`HelpSupportScreen`, `PikRoute.HelpCentre`, `PikRoute.ContactSupport`, `PikRoute.MySupportTickets`, `PikRoute.SupportTicketDetail`).
- **E2EE & Secret Isolation**: Staff **never** access `encrypted_messages`, Signal ratchet keys, passwords, OTPs, UPI PINs, CVVs, or private cryptographic keys. Users may voluntarily attach screenshots/evidence.

## 2. Support Categories (15 Initial, PO-Extensible)
`Account and Login` · `Profile and Verification` · `Friends, Dating and Casual Discovery` · `Matching and Connections` · `Chat and Messaging` · `Voice and Video Calls` · `Posts, Stories and Media` · `Payments and Subscriptions` · `DUO WALLET and Shared Expenses` · `Privacy and Data Requests` · `Security and Suspicious Activity` *(urgent)* · `Harassment, Abuse and User Reports` *(urgent)* · `Technical Problems` · `Bugs and Feature Issues` · `Other`.

## 3. Ticket Lifecycle & Transitions
- **Primary Flow**: `SUBMITTED → OPEN → ASSIGNED → IN_PROGRESS → WAITING_FOR_USER → RESOLVED → CLOSED`
- **Additional States**: `REOPENED` (eligible from `RESOLVED` within 14 days) and `ESCALATED` (from `OPEN`, `ASSIGNED`, `IN_PROGRESS`, `WAITING_FOR_USER`).
- Every transition writes an immutable `SupportStatusHistory` row with actor ID, role, reason, and UTC timestamp.

## 4. Internal Staff Console & RBAC
- **Roles**: `SUPPORT_AGENT`, `SENIOR_SUPPORT_AGENT`, `SUPPORT_MANAGER`, `SAFETY_SPECIALIST`, `SYSTEM_ADMIN`.
- **Isolation**: `support_internal_notes` are strictly excluded from customer APIs and RLS; every staff read/action writes `support_audit_events`.
- **Urgent Safety Separation**: `Security and Suspicious Activity` and `Harassment, Abuse and User Reports` auto-prioritize as `URGENT` for `SAFETY_SPECIALIST` review.
