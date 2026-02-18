package com.sistema.donaciones.repository;

import com.sistema.donaciones.model.Donacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonacionRepository extends JpaRepository<Donacion, Integer> {
}
