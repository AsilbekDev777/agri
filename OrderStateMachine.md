```mermaid
stateDiagram-v2
  [*] --> PENDING_CONFIRMATION: createOrder accepted
  PENDING_CONFIRMATION --> CONFIRMED: inventory reserved + shipment created
  PENDING_CONFIRMATION --> FAILED: reservation/shipment failure

  CONFIRMED --> IN_FULFILLMENT: picked up
  IN_FULFILLMENT --> COMPLETED: delivered

  CONFIRMED --> FAILED: unrecoverable error
  IN_FULFILLMENT --> FAILED: unrecoverable error

  FAILED --> [*]
  COMPLETED --> [*]

```