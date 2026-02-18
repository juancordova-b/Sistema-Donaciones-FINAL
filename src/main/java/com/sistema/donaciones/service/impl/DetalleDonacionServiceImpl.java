package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.DetalleDonacionRecurso;
import com.sistema.donaciones.repository.DetalleDonacionRecursoRepository;
import com.sistema.donaciones.service.DetalleDonacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleDonacionServiceImpl implements DetalleDonacionService {
    private final DetalleDonacionRecursoRepository repository;

    @Override
    public List<DetalleDonacionRecurso> listar() {
        return repository.findAll();
    }

    @Override
    public DetalleDonacionRecurso obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public DetalleDonacionRecurso guardar(DetalleDonacionRecurso entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
