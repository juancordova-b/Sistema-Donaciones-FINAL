package com.sistema.donaciones.repository;

import com.sistema.donaciones.model.RecursoDonado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecursoDonadoRepository extends JpaRepository<RecursoDonado, Integer> {
}
