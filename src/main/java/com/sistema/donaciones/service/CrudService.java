package com.sistema.donaciones.service;

import java.util.List;

public interface CrudService<T, ID> {
    List<T> listar();
    T obtener(ID id);
    T guardar(T entidad);
    void eliminar(ID id);
}
