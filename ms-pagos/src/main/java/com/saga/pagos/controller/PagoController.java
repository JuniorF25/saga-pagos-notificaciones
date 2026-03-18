package com.saga.pagos.controller;

import com.saga.pagos.dto.PagoRequest;
import com.saga.pagos.dto.PagoResponse;
import com.saga.pagos.service.PagoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService pagoService;

    @PostMapping("/procesar")
    public ResponseEntity<PagoResponse> procesar(@RequestHeader(name = "Idempotency-Key", required = true) String idempotencyKey,
                                                 @Valid @RequestBody PagoRequest request) {
        return ResponseEntity.ok(pagoService.procesarPago(request, idempotencyKey));
    }

    @GetMapping
    public ResponseEntity<List<PagoResponse>> listar() {
        return ResponseEntity.ok(pagoService.listar());
    }
}

