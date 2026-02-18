package com.sistema.donaciones.controller;

import com.sistema.donaciones.model.Donante;
import com.sistema.donaciones.model.Pais;
import com.sistema.donaciones.service.DonanteService;
import com.sistema.donaciones.service.PaisService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
@RequestMapping("/donantes")
public class DonanteController {
    private final DonanteService donanteService;
    private final PaisService paisService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("donantes", donanteService.listar());
        return "donantes/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("donante", new Donante());
        model.addAttribute("paises", paisService.listar());
        return "donantes/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("donante", donanteService.obtener(id));
        model.addAttribute("paises", paisService.listar());
        return "donantes/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute Donante donante, BindingResult bindingResult, Model model) {
        if (donante.getTipoDonante() != null) {
            donante.setTipoDonante(donante.getTipoDonante().trim());
        }
        if (donante.getFechaRegistro() == null) {
            donante.setFechaRegistro(LocalDate.now());
        }
        if (donante.getEstado() == null) {
            donante.setEstado(true);
        }
        if (donante.getPais() != null && donante.getPais().getIdPais() != null) {
            Pais pais = paisService.obtener(donante.getPais().getIdPais());
            donante.setPais(pais);
        }
        if (donante.getPais() == null) {
            bindingResult.rejectValue("pais", "required", "Debe seleccionar un pais");
        }
        donanteService.buscarPorEmail(donante.getEmail()).ifPresent(existente -> {
            if (donante.getIdDonante() == null || !existente.getIdDonante().equals(donante.getIdDonante())) {
                bindingResult.rejectValue("email", "exists", "El email ya esta registrado");
            }
        });
        if (bindingResult.hasErrors()) {
            model.addAttribute("paises", paisService.listar());
            return "donantes/form";
        }
        donanteService.guardar(donante);
        return "redirect:/donantes";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        donanteService.eliminar(id);
        return "redirect:/donantes";
    }
}
