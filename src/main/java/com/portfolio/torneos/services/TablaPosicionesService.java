package com.portfolio.torneos.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.portfolio.torneos.entities.Partido;
import com.portfolio.torneos.dto.PosicionDTO;
import com.portfolio.torneos.repositorios.PartidoRepositorio;

import java.util.*;

@Service
public class TablaPosicionesService {

    @Autowired
    private PartidoRepositorio partidoRepository;

    // Indicamos que devuelve una lista de PosicionDTO: List<PosicionDTO>
    public List<PosicionDTO> calcularTabla(Long idTorneo) {
        
        // Indicamos que es una lista de Partidos: List<Partido>
        List<Partido> partidos = partidoRepository.findByTorneoId(idTorneo);
        
        // Indicamos que el mapa tiene claves String y valores PosicionDTO: Map<String, PosicionDTO>
        Map<String, PosicionDTO> tablaMap = new HashMap<>();

        for (Partido partido : partidos) {
            // Solo contamos los partidos que ya se jugaron del todo
            if ("FINALIZADO".equals(partido.getEstado())) {
                String local = partido.getEquipoLocal().getNombre();
                String visitante = partido.getEquipoVisitante().getNombre();

                // Si el equipo no está en el mapa, lo inicializamos
                tablaMap.putIfAbsent(local, new PosicionDTO(local));
                tablaMap.putIfAbsent(visitante, new PosicionDTO(visitante));

                // Ahora Java sabe que el mapa devuelve un PosicionDTO y te dejará usar estos métodos
                tablaMap.get(local).acumularPartido(partido.getGolesLocal(), partido.getGolesVisitante());
                tablaMap.get(visitante).acumularPartido(partido.getGolesVisitante(), partido.getGolesLocal());
            }
        }

        // Indicamos que la lista contiene objetos PosicionDTO: List<PosicionDTO>
        List<PosicionDTO> tablaOrdenada = new ArrayList<>(tablaMap.values());

        // Ordenamos: Primero por puntos desc (mayor a menor). Si empatan, por diferencia de goles desc.
        // Como ahora p1 y p2 son del tipo PosicionDTO, Java no marcará errores de compilación aquí
        tablaOrdenada.sort((p1, p2) -> {
            if (p1.getPuntos() != p2.getPuntos()) {
                return Integer.compare(p2.getPuntos(), p1.getPuntos());
            }
            return Integer.compare(p2.getDiferenciaGoles(), p1.getDiferenciaGoles());
        });

        return tablaOrdenada;
    }
}