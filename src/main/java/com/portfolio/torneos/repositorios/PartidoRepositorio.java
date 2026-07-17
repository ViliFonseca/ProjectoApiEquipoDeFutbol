package com.portfolio.torneos.repositorios;

import com.portfolio.torneos.entities.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface PartidoRepositorio extends JpaRepository<Partido, Long> {
    
    List<Partido> findByTorneoId(Long idTorneo);
}