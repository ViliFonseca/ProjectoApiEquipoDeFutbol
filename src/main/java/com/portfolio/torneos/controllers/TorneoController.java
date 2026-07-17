package com.portfolio.torneos.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.portfolio.torneos.entities.Torneo;
import com.portfolio.torneos.entities.Partido;
import com.portfolio.torneos.entities.Equipo;
import com.portfolio.torneos.repositorios.TorneoRepositorio;
import com.portfolio.torneos.repositorios.PartidoRepositorio;
import com.portfolio.torneos.repositorios.EquipoRepositorio;
import com.portfolio.torneos.services.TablaPosicionesService;
import com.portfolio.torneos.dto.PosicionDTO;
import java.util.List;

@RestController
@RequestMapping("/api/torneos")
public class TorneoController {

    @Autowired
    private TorneoRepositorio torneoRepository;
    
    @Autowired
    private PartidoRepositorio partidoRepository;
    
    @Autowired
    private EquipoRepositorio equipoRepository;
    // 2. Inyecta el servicio debajo de tus otros @Autowired:
@Autowired
private TablaPosicionesService tablaService;

    @PostMapping
    public Torneo crearTorneo(@RequestBody Torneo torneo) {
        return torneoRepository.save(torneo);
    }
    @GetMapping
    public List obtenerTorneos() {
        return torneoRepository.findAll();
    }
    @PostMapping("/{idTorneo}/partidos")
    public Partido programarPartido(
            @PathVariable Long idTorneo, 
            @RequestParam Long idLocal, 
            @RequestParam Long idVisitante) {
        
        if (idLocal.equals(idVisitante)) {
            throw new RuntimeException("Un equipo no puede jugar contra sí mismo");
        }
        Torneo torneo = torneoRepository.findById(idTorneo)
        .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));
        Equipo local = equipoRepository.findById(idLocal)
            .orElseThrow(() -> new RuntimeException("Equipo local no encontrado"));
        Equipo visitante = equipoRepository.findById(idVisitante)
            .orElseThrow(() -> new RuntimeException("Equipo visitante no encontrado"));
        Partido partido = new Partido();
        partido.setTorneo(torneo);
        partido.setEquipoLocal(local);
        partido.setEquipoVisitante(visitante);
        
        return partidoRepository.save(partido);
    }
    @GetMapping("/{idTorneo}/partidos")
    public List obtenerPartidosDeTorneo(@PathVariable Long idTorneo) {
        return partidoRepository.findByTorneoId(idTorneo);
    }
    // 3. Añade este método al final de la clase:
@GetMapping("/{idTorneo}/posiciones")
public List obtenerTablaPosiciones(@PathVariable Long idTorneo) {
    return tablaService.calcularTabla(idTorneo);
    
}
}