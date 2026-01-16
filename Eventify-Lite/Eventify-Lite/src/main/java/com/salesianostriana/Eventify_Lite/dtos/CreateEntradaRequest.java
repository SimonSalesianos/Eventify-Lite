package com.salesianostriana.Eventify_Lite.dtos;

import java.time.LocalDate;

public record CreateEntradaRequest(

    Long id,
    LocalDate fechaCompra,
    String estado


) {
}
