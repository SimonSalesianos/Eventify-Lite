package com.salesianostriana.Eventify_Lite.repositories;

import com.salesianostriana.Eventify_Lite.models.Asistente;
import com.salesianostriana.Eventify_Lite.models.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EntradaRepository extends JpaRepository<Entrada, Long> {

    List<Entrada> findByEntradasActivasAsistente(String estado, Asistente asistente);

   // @Query("SELECT en FROM Entradas en");



}
