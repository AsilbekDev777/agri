```mermaid
flowchart TB
%% C3 - Components inside Procurement (Orders) Service
    classDef comp fill:#e3f2fd,stroke:#1e88e5,stroke-width:1px;
    classDef port fill:#fff3e0,stroke:#fb8c00,stroke-width:1px;
    classDef impl fill:#ede7f6,stroke:#5e35b1,stroke-width:1px;
    classDef infra fill:#f3f4f6,stroke:#6b7280,stroke-width:1px;


    Controller["OrdersController<br/>(Inbound Adapter)"]:::comp
    AppSvc["OrderApplicationService<br/>(Use-case Orchestrator)"]:::comp
    Domain["Order Aggregate + Domain Services<br/>(Domain Model)"]:::comp


    RepoPort[["OrderRepository<br/>(Port)"]]:::port
    RepoImpl["JpaOrderRepository<br/>(Spring Data JPA)"]:::impl


    CatalogPort[["CatalogClient<br/>(Port)"]]:::port
    CatalogImpl["CatalogHttpClient<br/>(Feign/WebClient)"]:::impl


    LogisticsPort[["LogisticsClient<br/>(Port)"]]:::port
    LogisticsImpl["LogisticsHttpClient<br/>(Feign/WebClient)"]:::impl


    EventPort[["EventPublisher<br/>(Port)"]]:::port
    OutboxWriter["OutboxWriter<br/>(Transactional Outbox)"]:::impl
    OutboxPublisher["OutboxPublisher<br/>(CDC/Relay to Kafka)"]:::infra
    Kafka[(Kafka)]:::infra


    Controller --> AppSvc --> Domain
    AppSvc --> RepoPort --> RepoImpl
    AppSvc --> CatalogPort --> CatalogImpl
    AppSvc --> LogisticsPort --> LogisticsImpl
    AppSvc --> EventPort --> OutboxWriter --> OutboxPublisher --> Kafka
```
