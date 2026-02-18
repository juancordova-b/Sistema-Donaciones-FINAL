package com.sistema.donaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class EstadoEntregaController {
    @GetMapping("/estados-entrega")
    public String listar() {
        return "en_construccion";
    }

    @GetMapping("/estados-entrega/nuevo")
    public String nuevo() {
        return "en_construccion";
    }

    @GetMapping("/estados-entrega/editar/{id}")
    public String editar(@PathVariable Integer id) {
        return "en_construccion";
    }

    @PostMapping("/estados-entrega")
    public String guardar() {
        return "redirect:/en-construccion";
    }

    @PostMapping("/estados-entrega/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        return "redirect:/en-construccion";
    }
}
