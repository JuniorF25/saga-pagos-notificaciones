package com.saga.pagos.service;

import com.saga.pagos.dto.PagoRequest;
import com.saga.pagos.dto.PagoResponse;
import com.saga.pagos.entity.EstadoPago;
import com.saga.pagos.entity.Pago;
import com.saga.pagos.repository.PagoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepository;
    private final Random random = new Random();

    @Transactional
    public PagoResponse procesarPago(PagoRequest request, String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("El header 'Idempotency-Key' es obligatorio");
        }

        // Idempotencia: si ya existe, devolver misma respuesta
        return pagoRepository.findByIdempotencyKey(idempotencyKey)
                .map(this::mapToResponse)
                .orElseGet(() -> {
                    boolean forzarFallo = Boolean.TRUE.equals(request.getForzarFallo());
                    boolean exito;
                    if (forzarFallo) {
                        exito = false;
                    } else {
                        // 70% éxito, 30% fallo
                        exito = random.nextInt(100) < 70;
                    }

                    Pago pago = new Pago();
                    pago.setIdPedido(request.getIdPedido());
                    pago.setIdempotencyKey(idempotencyKey);
                    if (exito) {
                        pago.setEstado(EstadoPago.APROBADO);
                        pago.setCodigoRespuesta("00");
                        pago.setMensaje("Pago aprobado");
                    } else {
                        pago.setEstado(EstadoPago.RECHAZADO);
                        pago.setCodigoRespuesta("51");
                        pago.setMensaje("Pago rechazado");
                    }

                    pago = pagoRepository.save(pago);
                    return mapToResponse(pago);
                });
    }

    public List<PagoResponse> listar() {
        return pagoRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    private PagoResponse mapToResponse(Pago pago) {
        return PagoResponse.builder()
                .success(pago.getEstado() == EstadoPago.APROBADO)
                .idPago(pago.getId())
                .idPedido(pago.getIdPedido())
                .estado(pago.getEstado())
                .codigoRespuesta(pago.getCodigoRespuesta())
                .mensaje(pago.getMensaje())
                .idempotencyKey(pago.getIdempotencyKey())
                .build();
    }
}

