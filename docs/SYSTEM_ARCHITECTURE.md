# Pik Prema Ishq Kadal — System Architecture

## 1. High-Level Architecture

```
ANDROID CLIENT (Kotlin · Jetpack Compose · Offline-first)
  HTTPS · WebSockets · WebRTC · Secure Auth
        │
        ▼
API GATEWAY / BACKEND FOR FRONTEND (BFF)
  Authentication · Rate Limiting · Authorization · Request Validation · API Versioning · Session Management
        │
        ▼
MODULAR APPLICATION BACKEND (Modular Monolith initially; extract services only when justified)
  Identity · Verification · Profile · Questionnaire · Discovery · Matching · Messaging · Media
  Social · Connection · Intelligence · Financial · Recommendations · Commitments · Notification · Safety · Administration
        │
        ▼
DATA & INFRASTRUCTURE
  PostgreSQL (Primary DB + PostGIS + pgvector) · Redis (Cache & Presence) · Object Storage + CDN
  Event Streaming (Kafka / Transactional Outbox) · Search Engine · AI Services (Python + FastAPI)
```

**Core Principle**: Separate into independently maintainable modules, **without** starting with 20 microservices. Start with a modular backend (or Supabase + modular services) and extract independently deployable services only when traffic, team ownership, or deployment requirements justify it.

---

## 2. Android Application Engineering

### 2.1 Native Technology Stack
| Technology | Responsibility |
| :--- | :--- |
| **Kotlin** | Primary programming language |
| **Jetpack Compose** | Entire application UI |
| **Material 3 + Custom Design System** | UI components & theming |
| **Navigation 3** | Screen navigation |
| **ViewModel** | Screen state and business interaction |
| **Kotlin Coroutines** | Asynchronous operations |
| **StateFlow / SharedFlow** | Lifecycle-aware reactive state |
| **Hilt** | Dependency injection |
| **Room** | Local offline-first database |
| **DataStore** | Local preferences |
| **Retrofit / OkHttp** | HTTP networking |
| **Kotlin Serialization** | Data serialization |
| **WorkManager** | Background tasks & sync |
| **Paging 3** | Large lists and feeds |
| **Coil** | Image loading |
| **CameraX** | Camera and media capture |
| **Media3** | Audio and video playback |
| **Macrobenchmark** | Performance & startup testing |

### 2.2 Layered Architecture
- **Presentation Layer**: Compose UI, ViewModels, Navigation 3, unidirectional data flow, lifecycle-aware state collection.
- **Domain Layer**: Business rules, state machines, and use cases.
- **Data Layer**: Repositories, API clients, WebSocket/realtime clients, and Room/DataStore persistence.

### 2.3 Repository & Gradle Module Structure
```text
pik-prema-ishq-kadal/
├── app/
├── core/
│   ├── core-common/
│   ├── core-designsystem/
│   ├── core-database/
│   ├── core-network/
│   ├── core-security/
│   ├── core-navigation/
│   ├── core-analytics/
│   ├── core-notifications/
│   └── core-testing/
├── feature/
│   ├── authentication/
│   ├── onboarding/
│   ├── verification/
│   ├── profile/
│   ├── discovery/
│   ├── matching/
│   ├── social/
│   ├── feed/
│   ├── stories/
│   ├── chat/
│   ├── calls/
│   ├── connection/
│   ├── intelligence/
│   ├── expenses/
│   ├── gifts/
│   ├── recommendations/
│   ├── promises/
│   ├── selfcare/
│   ├── achievements/
│   ├── settings/
│   └── safety/
├── domain/
├── data/
├── build-logic/
└── docs/
```

**Module Isolation Rule**: Each feature is independently testable with its own UI, domain logic, data access, and contracts. One feature module (e.g., `expenses`) must never directly manipulate another module's database tables (e.g., `chat`); cross-module communication happens strictly via defined interfaces and domain events.

---

## 3. Backend Engineering

### 3.1 Initial & Target Stack
- **Primary Database**: PostgreSQL (transactional relational data, PostGIS geospatial queries, pgvector, complex analytics).
- **Initial Managed Evaluation**: **Supabase** (Authentication, PostgreSQL, Storage, Realtime, Server Functions). Must be load-tested against quotas, connection limits, realtime throughput, and storage costs before committing to large-scale deployment.
- **Cache & Ephemeral State**: **Redis** (caching, ephemeral presence, rate limiting, short-lived coordination).
- **AI / ML Services**: **Python + FastAPI**, `scikit-learn`, `PyTorch` (when needed), `pgvector`.
- **Event Streaming**: **Apache Kafka** (when scale warrants) + Transactional Outbox pattern from day one.
- **Search**: PostgreSQL full-text search + indexed filtering initially; evaluate OpenSearch / Elasticsearch as scale grows.

### 3.2 Backend Domain Modules
| Module | Deep Technical Responsibility |
| :--- | :--- |
| **Identity** | Registration, authentication, sessions, device management, account recovery |
| **Verification** | Age (18+), identity, and photo verification workflows |
| **Profile** | Profile attributes, preferences, privacy settings, and profile versions |
| **Questionnaire** | Adaptive question selection and answer history |
| **Discovery** | Candidate retrieval, hard filtering, and 3-mode feeds (Friends/Dating/Casual) |
| **Matching** | Multi-dimensional compatibility scoring and ranking |
| **Messaging** | Message persistence, sequence ordering, delivery/read receipts, sync |
| **Media** | Signed upload URLs, async processing, compression, moderation, access control |
| **Social** | Stories (server-side expiry), posts, feeds, reactions, comments, groups |
| **Connection** | Mutual relationship state machine, ranks, badges, milestones |
| **Intelligence** | Profile evolution, contradiction engine, communication analytics |
| **Financial** | Double-entry-inspired expense ledger, gifts, and settlement calculations |
| **Recommendations** | Food, movie, gift (with Gift Memory), activity, and local trend engines |
| **Commitments** | Promises, goals, routines, shared calendar, and recurrence rules |
| **Notification** | FCM push notifications, in-app notifications, quiet hours, scheduler |
| **Safety** | Reporting, blocking, moderation cases, spam/abuse prevention, appeals |
| **Administration** | Web admin operations, RBAC, audit trails, feature flags |

---

## 4. Admin Panel & Operations Dashboard
Separate web-based admin platform with strict RBAC, per-admin attribution, immutable audit logs, and **no unrestricted default access to private user data**:
- User management (search, suspend, manage accounts)
- Verification case review
- Moderation (reports, evidence, appeals)
- Chat safety (authorized investigation of reported content only)
- Financial operations (disputes, transaction audits)
- Recommendation & matching analytics
- Questionnaire management (add, edit, version questions)
- Badge & rank definition management
- System notifications & feature flags
- Platform analytics, system health, and audit centre

---

## 5. Scalability Roadmap & Targets

### 5.1 Planning Stages (Must Be Validated via Load Testing)
| Stage | Registered Users | Architecture |
| :--- | :--- | :--- |
| **Prototype** | 100 – 1,000 | Local development and test backend |
| **Early Launch** | 1,000 – 10,000 | Managed PostgreSQL and realtime (e.g., Supabase) |
| **Growth** | 10,000 – 100,000 | Redis caching, background queues, optimized queries |
| **Expansion** | 100,000 – 1M | Read replicas, dedicated media processing, table partitioning |
| **Large Scale** | 1M – 10M | Independently scalable services and regional infrastructure |
| **Massive Scale** | 10M+ | Multi-region architecture, distributed data, advanced traffic management |

### 5.2 Non-Negotiable Scaling Rules
1. Never execute expensive recommendation algorithms inside the main chat request.
2. Never synchronously process videos during upload.
3. Never perform complex analytics on every raw message; use aggregated tables.
4. Always use cursor pagination for feeds, messages, and discovery.
5. Cache frequently accessed public profile data; isolate private user data.
6. Monitor connection pools, add indexes from query plans, enforce rate limits & backpressure.
7. Design retry operations to be idempotent; keep media outside the primary relational DB.
8. Build graceful degradation when optional AI or recommendation services fail or time out.

### 5.3 Initial Performance Targets (To Validate, Not Promises)
- **Cold app startup**: < 2.5s on reference devices
- **Normal API response**: P95 < 300ms
- **Chat message delivery**: P95 < 1s
- **Discovery screen initial load**: < 2s
- **Crash-free sessions**: > 99.8%
- **Critical API availability**: 99.9% monthly
- Track **p50, p95, and p99** latencies (never averages alone).
