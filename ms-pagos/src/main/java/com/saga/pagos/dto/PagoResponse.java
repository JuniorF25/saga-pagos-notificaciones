package com.saga.pagos.dto;

import com.saga.pagos.entity.EstadoPago;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PagoResponse {
    private boolean success;
    private Long idPago;
    private Long idPedido;
    private EstadoPago estado;
    private String codigoRespuesta;
    private String mensaje;
    private String idempotencyKey;
}

