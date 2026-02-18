package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.Pais;
import com.sistema.donaciones.repository.PaisRepository;
import com.sistema.donaciones.service.PaisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaisServiceImpl implements PaisService {
    private final PaisRepository repository;

    @Override
    public List<Pais> listar() {
        return repository.findAll();
    }

    @Override
    public Pais obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Pais guardar(Pais entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
