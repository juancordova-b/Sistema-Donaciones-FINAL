package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.RolUsuario;
import com.sistema.donaciones.repository.RolUsuarioRepository;
import com.sistema.donaciones.service.RolUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RolUsuarioServiceImpl implements RolUsuarioService {
    private final RolUsuarioRepository repository;

    @Override
    public List<RolUsuario> listar() {
        return repository.findAll();
    }

    @Override
    public RolUsuario obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public RolUsuario guardar(RolUsuario entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
