package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.Campania;
import com.sistema.donaciones.repository.CampaniaRepository;
import com.sistema.donaciones.service.CampaniaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CampaniaServiceImpl implements CampaniaService {
    private final CampaniaRepository repository;

    @Override
    public List<Campania> listar() {
        return repository.findAll();
    }

    @Override
    public Campania obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Campania guardar(Campania entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
