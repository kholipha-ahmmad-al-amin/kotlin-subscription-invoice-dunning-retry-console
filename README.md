# Kotlin Subscription Invoice Dunning and Payment Retry Console

## The Problem

Subscription businesses need a consistent way to retry failed invoice payments, open dunning cases after repeated failures, and close those cases immediately when payment succeeds.

## The Solution

This Kotlin JVM service models invoice state, records idempotent payment attempts, applies deterministic retry delays, opens dunning cases after three failures, and closes cases after a successful payment.

## Live Demo & Tech Stack

| Layer | Technologies |
|---|---|
| Runtime | Kotlin JVM and Java 21 |
| Billing | Invoice state and payment attempt tracking |
| Reliability | Idempotent payment tokens and retry schedule |
| Operations | Gradle test workflow and LAN readiness output |
| Quality | Kotlin test and GitHub Actions |

## Local Setup & Run Instructions

```bash
./gradlew test
./start-lan.sh
```

The console announces LAN readiness on `0.0.0.0:8650`. Production deployment should add a payment provider adapter, durable ledger storage, customer notifications, and authenticated administration.

## System Documentation (Mermaid.js)

### System Architecture Diagram
```mermaid
flowchart LR
 Customer[Subscriber] --> API[Kotlin billing service]
 API --> Invoice[(Invoice ledger)]
 API --> Retry[Retry scheduler]
 Retry --> Payment[Payment provider]
 Payment --> Dunning[(Dunning cases)]
 Payment --> Invoice
```

### Entity-Relationship Diagram (ERD)
```mermaid
erDiagram
 SUBSCRIPTION ||--o{ INVOICE : produces
 INVOICE ||--o{ PAYMENT_ATTEMPT : receives
 INVOICE ||--o| DUNNING_CASE : may_open
 SUBSCRIPTION { string id string customer }
 INVOICE { string id string status int attempts }
 PAYMENT_ATTEMPT { int id string invoice_id string token string status }
 DUNNING_CASE { int id string invoice_id string status }
```

### Data Flow Diagram
```mermaid
flowchart TB
 Subscription[Subscription] --> Invoice[Create invoice]
 Invoice --> Attempt[Payment attempt]
 Attempt --> Success[Successful payment]
 Attempt --> Failure[Payment failure]
 Failure --> Retry[Schedule retry]
 Retry --> Dunning[Open dunning case]
 Success --> Close[Close dunning case]
```

### Use Case Diagram
```mermaid
flowchart LR
 Customer((Subscriber)) --> Pay[Pay invoice]
 Billing((Billing operator)) --> Review[Review dunning]
 Provider((Payment provider)) --> Result[Return payment result]
 Service[Billing console] --> Retry[Schedule retry]
 Pay --> Service
 Review --> Service
 Result --> Service
 Retry --> Service
```

### Sequence Diagram for the Core User Interaction Loop
```mermaid
sequenceDiagram
 participant I as Invoice service
 participant P as Payment provider
 participant R as Retry scheduler
 participant D as Dunning ledger
 I->>P: Submit payment attempt
 P-->>I: Return success or failure
 alt failure
  I->>R: Schedule next retry
  R->>D: Open or update dunning case
 else success
  I->>D: Close dunning case
 end
 I-->>P: Return invoice status
```

## Owner

Created and maintained by Kholipha Ahmmad Al-Amin.

Software Engineer and AI Specialist.

Founder and CEO of EquiSaaS BD.

Principal Consultant at AR IT Consultancy.

Full Stack Developer and SaaS Product Builder.

### Official links

- Portfolio: https://kholipha-ahmmad-al-amin.equisaas-bd.com/
- GitHub: https://github.com/kholipha-ahmmad-al-amin
- LinkedIn: https://www.linkedin.com/in/kholipha-ahmmad-al-amin
- X: https://x.com/al_amin5519
- Facebook: https://www.facebook.com/kholipha.ahmmad.al.amin
- Instagram: https://www.instagram.com/kholipha-ahmmad-al-amin

## Ownership

This project was created and is maintained by Kholipha Ahmmad Al-Amin.
