```mermaid
sequenceDiagram
  autonumber
  actor Buyer
  participant GW as API Gateway
  participant PR as Procurement Service
  participant CA as Catalog Service
  participant LO as Logistics Service
  participant DB as PostgreSQL (Orders+Outbox)
  participant OP as Outbox Publisher (Relay/CDC)
  participant K as Kafka

  Buyer->>GW: POST /procurement/orders\n(Idempotency-Key, X-Correlation-Id)
  GW->>PR: createOrder(cmd)

  PR->>DB: INSERT orders + outbox (single TX)
  DB-->>PR: TX committed

  PR-->>GW: 202 Accepted (orderId)

  OP->>DB: Poll/CDC outbox
  DB-->>OP: Outbox records
  OP->>K: Publish procurement.order.created.v1

  PR->>CA: ReserveInventory(orderItems)
  alt Reservation OK
    CA-->>PR: ReservationConfirmed
    PR->>LO: CreateShipment(order)
    alt Shipment OK
      LO-->>PR: ShipmentCreated(shipmentId)
      PR->>DB: UPDATE order state=CONFIRMED + outbox (TX)
      OP->>DB: Poll/CDC outbox
      DB-->>OP: stateChanged event
      OP->>K: Publish procurement.order.stateChanged.v1 (CONFIRMED)
    else Shipment Failed
      LO-->>PR: Error
      PR->>CA: ReleaseReservation(orderItems)
      CA-->>PR: Released
      PR->>DB: UPDATE order state=FAILED + outbox (TX)
      OP->>DB: Poll/CDC outbox
      DB-->>OP: stateChanged event
      OP->>K: Publish procurement.order.stateChanged.v1 (FAILED)
    end
  else Reservation Failed
    CA-->>PR: Error
    PR->>DB: UPDATE order state=FAILED + outbox (TX)
    OP->>DB: Poll/CDC outbox
    DB-->>OP: stateChanged event
    OP->>K: Publish procurement.order.stateChanged.v1 (FAILED)
  end

```