package com.sistema.donaciones.service;

import com.sistema.donaciones.model.Donante;

import java.util.Optional;

public interface DonanteService extends CrudService<Donante, Integer> {
    Optional<Donante> buscarPorEmail(String email);
}
