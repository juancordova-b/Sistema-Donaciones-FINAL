package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.UsuarioSistema;
import com.sistema.donaciones.repository.UsuarioSistemaRepository;
import com.sistema.donaciones.service.UsuarioSistemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioSistemaServiceImpl implements UsuarioSistemaService {
    private final UsuarioSistemaRepository repository;

    @Override
    public List<UsuarioSistema> listar() {
        return repository.findAll();
    }

    @Override
    public UsuarioSistema obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public UsuarioSistema guardar(UsuarioSistema entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
