package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.Donacion;
import com.sistema.donaciones.repository.DonacionRepository;
import com.sistema.donaciones.service.DonacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DonacionServiceImpl implements DonacionService {
    private final DonacionRepository repository;

    @Override
    public List<Donacion> listar() {
        return repository.findAll();
    }

    @Override
    public Donacion obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Donacion guardar(Donacion entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
