package com.sistema.donaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuditoriaController {
    @GetMapping("/auditoria")
    public String listar() {
        return "en_construccion";
    }
}
