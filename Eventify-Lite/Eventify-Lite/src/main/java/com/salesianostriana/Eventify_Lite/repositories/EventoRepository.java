package com.salesianostriana.Eventify_Lite.repositories;

import com.salesianostriana.Eventify_Lite.models.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
