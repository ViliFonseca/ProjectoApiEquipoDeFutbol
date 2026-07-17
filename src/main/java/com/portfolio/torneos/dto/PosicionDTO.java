package com.portfolio.torneos.dto;

public class PosicionDTO {
    private String equipoNombre;
    private int puntos;
    private int partidosJugados;
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;
    private int golesAfavor;
    private int golesEnContra;
    private int diferenciaGoles;

    public PosicionDTO(String equipoNombre) {
        this.equipoNombre = equipoNombre;
        this.puntos = 0;
        this.partidosJugados = 0;
        this.partidosGanados = 0;
        this.partidosEmpatados = 0;
        this.partidosPerdidos = 0;
        this.golesAfavor = 0;
        this.golesEnContra = 0;
        this.diferenciaGoles = 0;
    }

    // Método auxiliar para actualizar las estadísticas sumando un partido
    public void acumularPartido(int golesFavor, int golesContra) {
        this.partidosJugados++;
        this.golesAfavor += golesFavor;
        this.golesEnContra += golesContra;
        this.diferenciaGoles = this.golesAfavor - this.golesEnContra;

        if (golesFavor > golesContra) {
            this.puntos += 3;
            this.partidosGanados++;
        } else if (golesFavor == golesContra) {
            this.puntos += 1;
            this.partidosEmpatados++;
        } else {
            this.partidosPerdidos++;
        }
    }

    // --- GETTERS Y SETTERS ---
    public String getEquipoNombre() { return equipoNombre; }
    public int getPuntos() { return puntos; }
    public int getPartidosJugados() { return partidosJugados; }
    public int getPartidosGanados() { return partidosGanados; }
    public int getPartidosEmpatados() { return partidosEmpatados; }
    public int getPartidosPerdidos() { return partidosPerdidos; }
    public int getGolesAfavor() { return golesAfavor; }
    public int getGolesEnContra() { return golesEnContra; }
    public int getDiferenciaGoles() { return diferenciaGoles; }
}