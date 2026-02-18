package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.AuditoriaSistema;
import com.sistema.donaciones.repository.AuditoriaSistemaRepository;
import com.sistema.donaciones.service.AuditoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditoriaServiceImpl implements AuditoriaService {
    private final AuditoriaSistemaRepository repository;

    @Override
    public List<AuditoriaSistema> listar() {
        return repository.findAll();
    }

    @Override
    public AuditoriaSistema obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public AuditoriaSistema guardar(AuditoriaSistema entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
