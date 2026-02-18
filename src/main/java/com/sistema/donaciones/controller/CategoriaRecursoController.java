package com.sistema.donaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class CategoriaRecursoController {
    @GetMapping("/categorias-recursos")
    public String listar() {
        return "en_construccion";
    }

    @GetMapping("/categorias-recursos/nuevo")
    public String nuevo() {
        return "en_construccion";
    }

    @GetMapping("/categorias-recursos/editar/{id}")
    public String editar(@PathVariable Integer id) {
        return "en_construccion";
    }

    @PostMapping("/categorias-recursos")
    public String guardar() {
        return "redirect:/en-construccion";
    }

    @PostMapping("/categorias-recursos/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        return "redirect:/en-construccion";
    }
}
