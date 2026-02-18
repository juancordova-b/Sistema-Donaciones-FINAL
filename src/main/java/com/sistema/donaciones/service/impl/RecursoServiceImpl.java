package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.RecursoDonado;
import com.sistema.donaciones.repository.RecursoDonadoRepository;
import com.sistema.donaciones.service.RecursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecursoServiceImpl implements RecursoService {
    private final RecursoDonadoRepository repository;

    @Override
    public List<RecursoDonado> listar() {
        return repository.findAll();
    }

    @Override
    public RecursoDonado obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public RecursoDonado guardar(RecursoDonado entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
