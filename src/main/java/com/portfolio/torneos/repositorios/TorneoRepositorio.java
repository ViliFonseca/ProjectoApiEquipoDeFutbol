package com.portfolio.torneos.repositorios;

import com.portfolio.torneos.entities.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TorneoRepositorio extends JpaRepository<Torneo, Long> {
}