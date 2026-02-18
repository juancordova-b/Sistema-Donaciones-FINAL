package com.sistema.donaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/detalles-donacion")
public class DetalleDonacionController {
    @GetMapping
    public String listar() {
        return "en_construccion";
    }

    @GetMapping("/nuevo")
    public String nuevo() {
        return "en_construccion";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id) {
        return "en_construccion";
    }

    @PostMapping
    public String guardar() {
        return "redirect:/en-construccion";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        return "redirect:/en-construccion";
    }
}
