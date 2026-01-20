```mermaid
flowchart LR
classDef svc fill:#e3f2fd,stroke:#1e88e5,stroke-width:1px;
classDef infra fill:#ede7f6,stroke:#5e35b1,stroke-width:1px;


U[Users / Partners] --> GW[API Gateway]:::svc
GW --> ID[Identity Service]:::svc
GW --> CA[Catalog Service]:::svc
GW --> PR[Procurement Service]:::svc
GW --> LO[Logistics Service]:::svc


PR --> PG[(PostgreSQL)]:::infra
CA --> MG[(MongoDB)]:::infra
LO --> LG[(Cassandra/PG)]:::infra


PR --> K[(Kafka)]:::infra
CA --> K
LO --> K


GW --> OBS[Observability
Prometheus/Grafana/Tracing]:::infra
ID --> OBS
CA --> OBS
PR --> OBS
LO --> OBS
```