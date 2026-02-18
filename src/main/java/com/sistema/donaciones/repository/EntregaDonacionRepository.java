package com.sistema.donaciones.repository;

import com.sistema.donaciones.model.EntregaDonacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntregaDonacionRepository extends JpaRepository<EntregaDonacion, Integer> {
}
