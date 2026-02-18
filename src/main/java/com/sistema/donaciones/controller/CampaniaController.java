package com.sistema.donaciones.controller;

import com.sistema.donaciones.model.Campania;
import com.sistema.donaciones.service.CampaniaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/campanias")
public class CampaniaController {
    private final CampaniaService campaniaService;
    private static final java.util.Set<String> ESTADOS_VALIDOS = java.util.Set.of(
        "Activa", "Pausada", "Finalizada", "Cancelada"
    );

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("campanias", campaniaService.listar());
        return "campanias/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("campania", new Campania());
        return "campanias/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("campania", campaniaService.obtener(id));
        return "campanias/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute Campania campania, BindingResult bindingResult) {
        if (campania.getEstado() != null) {
            campania.setEstado(campania.getEstado().trim());
        }
        if (campania.getEstado() == null || campania.getEstado().isBlank()) {
            bindingResult.rejectValue("estado", "required", "El estado es obligatorio");
        } else {
            String normalizado = capitalizar(campania.getEstado());
            if (!ESTADOS_VALIDOS.contains(normalizado)) {
                bindingResult.rejectValue("estado", "invalid", "Estado invalido");
            } else {
                campania.setEstado(normalizado);
            }
        }
        if (campania.getFechaInicio() != null && campania.getFechaFin() != null
            && campania.getFechaFin().isBefore(campania.getFechaInicio())) {
            bindingResult.rejectValue("fechaFin", "range", "La fecha fin no puede ser menor que la fecha inicio");
        }
        if (bindingResult.hasErrors()) {
            return "campanias/form";
        }
        campaniaService.guardar(campania);
        return "redirect:/campanias";
    }

    private String capitalizar(String value) {
        String v = value.trim().toLowerCase(java.util.Locale.ROOT);
        return v.substring(0, 1).toUpperCase(java.util.Locale.ROOT) + v.substring(1);
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        campaniaService.eliminar(id);
        return "redirect:/campanias";
    }
}
