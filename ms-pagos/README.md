ms-pagos

- Microservicio que simula el procesamiento de pagos con idempotencia basada en header `Idempotency-Key`.

Endpoints
- POST `/pagos/procesar` — requiere header `Idempotency-Key` y body `{ idPedido, forzarFallo? }`.
- GET `/pagos` — lista de pagos procesados.

Reglas de Idempotencia
- Si llega una solicitud con la misma `Idempotency-Key`, no reprocesa y devuelve exactamente el mismo resultado de la primera vez.

Simulación
- 70% éxito por defecto; si `forzarFallo=true`, retorna fallo.

H2
- Consola en `/h2-console`.

