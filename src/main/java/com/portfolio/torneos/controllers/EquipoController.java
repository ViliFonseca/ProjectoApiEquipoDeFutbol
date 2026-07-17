package com.portfolio.torneos.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.portfolio.torneos.entities.Equipo;
import com.portfolio.torneos.entities.Jugador; // ¡Esta es la línea que suele faltar!
import com.portfolio.torneos.repositorios.EquipoRepositorio;
import com.portfolio.torneos.repositorios.JugadorRepositorio;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    @Autowired
    private EquipoRepositorio equipoRepository;

    @Autowired
    private JugadorRepositorio jugadorRepository;

    // Endpoint para ver todos los equipos (GET)
    @GetMapping
    public List<Equipo> obtenerTodos() {
        return equipoRepository.findAll();
    }

    // Endpoint para crear un equipo (POST)
    @PostMapping
    public Equipo crearEquipo(@RequestBody Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    // Endpoint para agregar un jugador a un equipo (POST)
    @PostMapping("/{id}/jugadores")
    public Jugador agregarJugadorAEquipo(@PathVariable Long id, @RequestBody Jugador jugador) {
        // Buscamos el equipo; si no existe, lanzamos un error
        Equipo equipo = equipoRepository.findById(id).orElseThrow(() -> new RuntimeException("Equipo no encontrado"));
        
        // Asignamos el equipo al jugador
        jugador.setEquipo(equipo);
        
        // Guardamos y devolvemos el jugador
        return jugadorRepository.save(jugador);
    }
}