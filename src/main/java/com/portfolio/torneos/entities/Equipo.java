package com.portfolio.torneos.entities;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "ciudad")
    private String ciudad;

    @Column(name = "estadio")
    private String estadio;
    // 1. Constructor vacío (OBLIGATORIO para Spring/JPA)
    public Equipo() {
    }

    // 2. Getters y Setters (OBLIGATORIOS para leer el JSON de Postman)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEstadio() {
        return estadio;
    }

    public void setEstadio(String estadio) {
        this.estadio = estadio;
    }
// Arriba, donde declaras la variable
@OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL)
private List<Jugador> jugadores = new ArrayList<>();

// Abajo, en tus getters y setters
public List<Jugador> getJugadores() {
    return jugadores;
}

public void setJugadores(List<Jugador> jugadores) {
    this.jugadores = jugadores;
}
}