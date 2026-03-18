package com.saga.pagos.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PagoRequest {
    @NotNull
    private Long idPedido;
    private Boolean forzarFallo; // opcional
}

