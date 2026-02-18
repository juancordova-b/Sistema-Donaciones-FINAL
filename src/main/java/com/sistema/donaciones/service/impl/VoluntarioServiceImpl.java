package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.Voluntario;
import com.sistema.donaciones.repository.VoluntarioRepository;
import com.sistema.donaciones.service.VoluntarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoluntarioServiceImpl implements VoluntarioService {
    private final VoluntarioRepository repository;

    @Override
    public List<Voluntario> listar() {
        return repository.findAll();
    }

    @Override
    public Voluntario obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Voluntario guardar(Voluntario entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
