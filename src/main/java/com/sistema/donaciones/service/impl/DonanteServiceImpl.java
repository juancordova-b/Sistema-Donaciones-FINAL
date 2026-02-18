package com.sistema.donaciones.service.impl;

import com.sistema.donaciones.model.Donante;
import com.sistema.donaciones.repository.DonanteRepository;
import com.sistema.donaciones.service.DonanteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DonanteServiceImpl implements DonanteService {
    private final DonanteRepository repository;

    @Override
    public List<Donante> listar() {
        return repository.findAll();
    }

    @Override
    public Donante obtener(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Donante guardar(Donante entidad) {
        return repository.save(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public java.util.Optional<Donante> buscarPorEmail(String email) {
        if (email == null || email.isBlank()) {
            return java.util.Optional.empty();
        }
        return repository.findByEmail(email);
    }
}
