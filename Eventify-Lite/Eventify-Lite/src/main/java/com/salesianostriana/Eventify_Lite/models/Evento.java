package com.salesianostriana.Eventify_Lite.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Evento {

    @Id
    @GeneratedValue
    private Long id;

    private String titulo;
    private LocalDate fecha;
    private int aforoMaximo;
    private int entradasVendidas;


    @OneToMany(mappedBy = "evento", fetch = FetchType.LAZY)
    private List<Entrada> entradas=new ArrayList<>();









}
