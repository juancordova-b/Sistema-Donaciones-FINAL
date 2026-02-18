package com.sistema.donaciones.repository;

import com.sistema.donaciones.model.UsuarioSistema;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioSistemaRepository extends JpaRepository<UsuarioSistema, Integer> {
    @EntityGraph(attributePaths = {"rol"})
    Optional<UsuarioSistema> findByUsuarioAndEstadoTrue(String usuario);

    Optional<UsuarioSistema> findByUsuario(String usuario);
}
