package com.sistema.donaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class PaisController {
    @GetMapping("/paises")
    public String listar() {
        return "en_construccion";
    }

    @GetMapping("/paises/nuevo")
    public String nuevo() {
        return "en_construccion";
    }

    @GetMapping("/paises/editar/{id}")
    public String editar(@PathVariable Integer id) {
        return "en_construccion";
    }

    @PostMapping("/paises")
    public String guardar() {
        return "redirect:/en-construccion";
    }

    @PostMapping("/paises/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        return "redirect:/en-construccion";
    }
}
