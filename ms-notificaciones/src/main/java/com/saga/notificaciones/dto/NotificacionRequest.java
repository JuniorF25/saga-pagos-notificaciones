package com.saga.notificaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificacionRequest {
    @NotNull
    private Long idPedido;
    @NotBlank
    private String mensaje;
    private Boolean forzarError; // opcional
}

