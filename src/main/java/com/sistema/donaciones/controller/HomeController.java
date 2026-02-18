package com.sistema.donaciones.controller;

import com.sistema.donaciones.service.CampaniaService;
import com.sistema.donaciones.service.DonanteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final DonanteService donanteService;
    private final CampaniaService campaniaService;

    @GetMapping("/admin")
    public String index(Model model) {
        var donantes = donanteService.listar();
        var campanias = campaniaService.listar();

        long donantesActivos = donantes.stream().filter(d -> Boolean.TRUE.equals(d.getEstado())).count();
        long donantesInactivos = donantes.stream().filter(d -> Boolean.FALSE.equals(d.getEstado())).count();

        Map<String, Long> campaniasPorEstado = campanias.stream()
            .collect(Collectors.groupingBy(c -> c.getEstado() == null ? "Sin estado" : c.getEstado(),
                Collectors.counting()));

        model.addAttribute("totalDonantes", donantes.size());
        model.addAttribute("totalCampanias", campanias.size());
        model.addAttribute("donantesActivos", donantesActivos);
        model.addAttribute("donantesInactivos", donantesInactivos);
        model.addAttribute("campaniasPorEstado", campaniasPorEstado);
        model.addAttribute("campaniasEstadosLabels", campaniasPorEstado.keySet());
        model.addAttribute("campaniasEstadosValores", campaniasPorEstado.values());
        return "admin/index";
    }

    @GetMapping("/en-construccion")
    public String enConstruccion() {
        return "en_construccion";
    }
}
