# PIK Customer Support System — Architecture & Data Model (`F-28`, `ADR-039`)

## 1. Scope & Core Principles
- **100% Human-Operated**: Every customer support reply is authored by an authenticated human `SupportStaff` member. Zero LLM/AI chatbots, zero AI-generated replies, and zero AI reply suggestions.
- **Navigation**: `You / Profile → Settings → Help & Support` (`PikRoute.HelpCentre`, `PikRoute.ContactSupport`, `PikRoute.MySupportTickets`, `PikRoute.SupportTicketDetail`).
- **E2EE & Secret Isolation**: Support staff **never** have access to `encrypted_messages`, Signal ratchet keys, passwords, OTPs, UPI PINs, CVVs, or private cryptographic keys. Users may voluntarily attach screenshots/evidence.

## 2. Support Categories (15 Initial, PO-Extensible)
1. Account and Login
2. Profile and Verification
3. Friends, Dating and Casual Discovery
4. Matching and Connections
5. Chat and Messaging
6. Voice and Video Calls
7. Posts, Stories and Media
8. Payments and Subscriptions
9. DUO WALLET and Shared Expenses
10. Privacy and Data Requests
11. Security and Suspicious Activity (`is_safety_urgent = true`)
12. Harassment, Abuse and User Reports (`is_safety_urgent = true`)
13. Technical Problems
14. Bugs and Feature Issues
15. Other

## 3. Ticket Lifecycle & Transitions
Primary lifecycle: `SUBMITTED → OPEN → ASSIGNED → IN_PROGRESS → WAITING_FOR_USER → RESOLVED → CLOSED`
Additional states: `REOPENED` (eligible from `RESOLVED` within 14 days), `ESCALATED` (from `OPEN`, `ASSIGNED`, `IN_PROGRESS`, `WAITING_FOR_USER`).
Every transition writes an immutable `SupportStatusHistory` record with actor identity, role, reason, and UTC timestamp.

## 4. Relational Schema (`0007_customer_support.sql`)
- `support_categories`, `support_roles` (`SUPPORT_AGENT`, `SENIOR_SUPPORT_AGENT`, `SUPPORT_MANAGER`, `SAFETY_SPECIALIST`, `SYSTEM_ADMIN`), `support_staff`, `support_tickets`, `support_messages`, `support_attachments` (with `scan_status`: `PENDING | CLEAN | QUARANTINED`), `support_assignments`, `support_status_history`, `support_internal_notes` (staff-only, excluded from customer APIs/RLS), `support_audit_events` (append-only), `help_articles` (`tsvector` search).

## 5. API Endpoints (`/api/v1/support/*` & `/api/v1/admin/support/*`)
- `GET /api/v1/support/categories`
- `GET /api/v1/support/articles?q=&category=`
- `POST /api/v1/support/tickets`
- `GET /api/v1/support/tickets` (owner-scoped)
- `GET /api/v1/support/tickets/:id` (IDOR-guarded; strips `internalNotes` for customers)
- `POST /api/v1/support/tickets/:id/messages`
- `POST /api/v1/support/tickets/:id/reopen`
- `POST /api/v1/support/tickets/:id/escalate`
- `GET /api/v1/admin/support/queue` (RBAC-guarded)
- `POST /api/v1/admin/support/tickets/:id/notes` (staff-only internal note)
- `PATCH /api/v1/admin/support/tickets/:id/status` (validates state machine transitions)
