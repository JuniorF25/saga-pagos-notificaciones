ms-notificaciones

- Microservicio que simula envío de notificaciones, persistiendo un registro en H2.

Endpoints
- POST `/notificaciones/enviar` — body `{ idPedido, mensaje, forzarError? }`. Si `forzarError=true`, responde 500 controlado.
- GET `/notificaciones` — lista de notificaciones registradas.

H2
- Consola en `/h2-console`.

