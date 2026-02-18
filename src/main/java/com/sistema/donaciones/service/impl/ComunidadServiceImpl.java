package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.ComunidadVulnerable;
import com.sistema.donaciones.repository.ComunidadVulnerableRepository;
import com.sistema.donaciones.service.ComunidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComunidadServiceImpl implements ComunidadService {
    private final ComunidadVulnerableRepository repository;

    @Override
    public List<ComunidadVulnerable> listar() {
        return repository.findAll();
    }

    @Override
    public ComunidadVulnerable obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public ComunidadVulnerable guardar(ComunidadVulnerable entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
