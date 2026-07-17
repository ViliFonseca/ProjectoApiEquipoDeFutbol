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

    @PutMapping("/{id}/resultado")
    public Partido registrarResultado(
            @PathVariable Long id,
            @RequestParam Integer golesLocal,
            @RequestParam Integer golesVisitante) {
        

        Partido partido = partidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        if ("FINALIZADO".equals(partido.getEstado())) {
            throw new RuntimeException("Este partido ya fue finalizado y no se puede modificar");
        }

        partido.setGolesLocal(golesLocal);
        partido.setGolesVisitante(golesVisitante);

        partido.setEstado("FINALIZADO");
        return partidoRepository.save(partido);
    }
}