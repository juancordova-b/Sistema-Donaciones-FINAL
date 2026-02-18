package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.CategoriaRecursoDonado;
import com.sistema.donaciones.repository.CategoriaRecursoDonadoRepository;
import com.sistema.donaciones.service.CategoriaRecursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaRecursoServiceImpl implements CategoriaRecursoService {
    private final CategoriaRecursoDonadoRepository repository;

    @Override
    public List<CategoriaRecursoDonado> listar() {
        return repository.findAll();
    }

    @Override
    public CategoriaRecursoDonado obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public CategoriaRecursoDonado guardar(CategoriaRecursoDonado entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
