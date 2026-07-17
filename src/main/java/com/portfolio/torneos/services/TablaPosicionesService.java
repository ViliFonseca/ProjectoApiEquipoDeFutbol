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
    public List<PosicionDTO> calcularTabla(Long idTorneo) {
        
        List<Partido> partidos = partidoRepository.findByTorneoId(idTorneo);
        
        Map<String, PosicionDTO> tablaMap = new HashMap<>();

        for (Partido partido : partidos) {
            if ("FINALIZADO".equals(partido.getEstado())) {
                String local = partido.getEquipoLocal().getNombre();
                String visitante = partido.getEquipoVisitante().getNombre();

                tablaMap.putIfAbsent(local, new PosicionDTO(local));
                tablaMap.putIfAbsent(visitante, new PosicionDTO(visitante));

                tablaMap.get(local).acumularPartido(partido.getGolesLocal(), partido.getGolesVisitante());
                tablaMap.get(visitante).acumularPartido(partido.getGolesVisitante(), partido.getGolesLocal());
            }
        }

        List<PosicionDTO> tablaOrdenada = new ArrayList<>(tablaMap.values());

        tablaOrdenada.sort((p1, p2) -> {
            if (p1.getPuntos() != p2.getPuntos()) {
                return Integer.compare(p2.getPuntos(), p1.getPuntos());
            }
            return Integer.compare(p2.getDiferenciaGoles(), p1.getDiferenciaGoles());
        });

        return tablaOrdenada;
    }
}