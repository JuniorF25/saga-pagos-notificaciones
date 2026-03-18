package com.saga.notificaciones.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificacionResponse {
    private boolean success;
    private Long registroId;
    private Long idPedido;
    private String mensaje;
}

