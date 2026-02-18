package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.EstadoEntrega;
import com.sistema.donaciones.repository.EstadoEntregaRepository;
import com.sistema.donaciones.service.EstadoEntregaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstadoEntregaServiceImpl implements EstadoEntregaService {
    private final EstadoEntregaRepository repository;

    @Override
    public List<EstadoEntrega> listar() {
        return repository.findAll();
    }

    @Override
    public EstadoEntrega obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public EstadoEntrega guardar(EstadoEntrega entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
