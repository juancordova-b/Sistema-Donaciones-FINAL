package com.sistema.donaciones.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CatalogoController {
    @GetMapping("/catalogos")
    public String catalogos() {
        return "en_construccion";
    }
}
