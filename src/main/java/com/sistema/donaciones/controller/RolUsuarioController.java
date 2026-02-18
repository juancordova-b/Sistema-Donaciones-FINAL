package com.sistema.donaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class RolUsuarioController {
    @GetMapping("/roles")
    public String listar() {
        return "en_construccion";
    }

    @GetMapping("/roles/nuevo")
    public String nuevo() {
        return "en_construccion";
    }

    @GetMapping("/roles/editar/{id}")
    public String editar(@PathVariable Integer id) {
        return "en_construccion";
    }

    @PostMapping("/roles")
    public String guardar() {
        return "redirect:/en-construccion";
    }

    @PostMapping("/roles/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        return "redirect:/en-construccion";
    }
}
