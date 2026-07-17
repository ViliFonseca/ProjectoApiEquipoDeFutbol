package com.portfolio.torneos.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.portfolio.torneos.entities.Partido;
import com.portfolio.torneos.repositorios.PartidoRepositorio;

@RestController
@RequestMapping("/api/partidos")
public class PartidoController {

    @Autowired
    private PartidoRepositorio partidoRepository;

    // Utilizamos PUT porque estamos actualizando un recurso existente
    @PutMapping("/{id}/resultado")
    public Partido registrarResultado(
            @PathVariable Long id,
            @RequestParam Integer golesLocal,
            @RequestParam Integer golesVisitante) {
        
        // 1. Buscamos el partido en la base de datos
        Partido partido = partidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        // (Opcional pero recomendado) Validamos que no esté cerrado
        if ("FINALIZADO".equals(partido.getEstado())) {
            throw new RuntimeException("Este partido ya fue finalizado y no se puede modificar");
        }

        // 2. Actualizamos el marcador
        partido.setGolesLocal(golesLocal);
        partido.setGolesVisitante(golesVisitante);
        
        // 3. Cambiamos el estado a FINALIZADO
        partido.setEstado("FINALIZADO");

        // 4. Guardamos los cambios
        return partidoRepository.save(partido);
    }
}