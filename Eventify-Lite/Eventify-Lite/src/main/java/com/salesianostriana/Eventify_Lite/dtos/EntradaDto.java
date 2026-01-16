package com.salesianostriana.Eventify_Lite.dtos;

import com.salesianostriana.Eventify_Lite.models.Asistente;
import com.salesianostriana.Eventify_Lite.models.Evento;

import java.time.LocalDate;

public record EntradaDto(

        String estado,
        LocalDate fechaCompra,
        Asistente asistente,
        Evento evento,
        String titulo



) {
}
