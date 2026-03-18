package com.saga.notificaciones.repository;

import com.saga.notificaciones.entity.RegistroNotificacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroNotificacionRepository extends JpaRepository<RegistroNotificacion, Long> {
}

