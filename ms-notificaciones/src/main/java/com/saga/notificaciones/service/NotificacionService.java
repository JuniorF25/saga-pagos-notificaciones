package com.saga.notificaciones.service;

import com.saga.notificaciones.dto.NotificacionRequest;
import com.saga.notificaciones.dto.NotificacionResponse;
import com.saga.notificaciones.entity.RegistroNotificacion;
import com.saga.notificaciones.repository.RegistroNotificacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final RegistroNotificacionRepository repository;

    public NotificacionResponse enviar(NotificacionRequest request) {
        if (Boolean.TRUE.equals(request.getForzarError())) {
            throw new RuntimeException("Error controlado al enviar notificación");
        }
        RegistroNotificacion reg = new RegistroNotificacion();
        reg.setIdPedido(request.getIdPedido());
        reg.setMensaje(request.getMensaje());
        reg.setFecha(LocalDateTime.now());
        reg = repository.save(reg);

        return NotificacionResponse.builder()
                .success(true)
                .registroId(reg.getId())
                .idPedido(reg.getIdPedido())
                .mensaje("Notificación registrada")
                .build();
    }

    public List<NotificacionResponse> listar() {
        return repository.findAll().stream().map(reg -> NotificacionResponse.builder()
                .success(true)
                .registroId(reg.getId())
                .idPedido(reg.getIdPedido())
                .mensaje(reg.getMensaje())
                .build()).collect(Collectors.toList());
    }
}

