package com.sistema.donaciones.repository;

import com.sistema.donaciones.model.Donante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DonanteRepository extends JpaRepository<Donante, Integer> {
    Optional<Donante> findByEmail(String email);
}
