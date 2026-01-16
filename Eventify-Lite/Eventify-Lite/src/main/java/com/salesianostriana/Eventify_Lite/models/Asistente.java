package com.salesianostriana.Eventify_Lite.models;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Asistente {

    @Id
    @GeneratedValue
    private Long id;

    private String nombre;
    private String email;

    @OneToMany(mappedBy = "asistente", fetch = FetchType.LAZY)
    private List<Entrada> entradas=new ArrayList<>();
}
