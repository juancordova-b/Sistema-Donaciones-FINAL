package com.sistema.donaciones.repository;

import com.sistema.donaciones.model.EstadoEntrega;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstadoEntregaRepository extends JpaRepository<EstadoEntrega, Integer> {
}
