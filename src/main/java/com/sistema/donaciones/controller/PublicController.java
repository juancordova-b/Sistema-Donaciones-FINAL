package com.sistema.donaciones.controller;

import com.sistema.donaciones.controller.dto.RegisterForm;
import com.sistema.donaciones.model.Donante;
import com.sistema.donaciones.model.Pais;
import com.sistema.donaciones.model.RolUsuario;
import com.sistema.donaciones.model.UsuarioSistema;
import com.sistema.donaciones.repository.UsuarioSistemaRepository;
import com.sistema.donaciones.service.CampaniaService;
import com.sistema.donaciones.service.DonanteService;
import com.sistema.donaciones.service.PaisService;
import com.sistema.donaciones.service.RolUsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class PublicController {
    private final CampaniaService campaniaService;
    private final RolUsuarioService rolUsuarioService;
    private final UsuarioSistemaRepository usuarioSistemaRepository;
    private final PasswordEncoder passwordEncoder;
    private final PaisService paisService;
    private final DonanteService donanteService;

    @GetMapping("/")
    public String landing(Model model) {
        LocalDate hoy = LocalDate.now();
        List<com.sistema.donaciones.model.Campania> lista = campaniaService.listar();
        List<com.sistema.donaciones.model.Campania> activas = lista.stream()
            .filter(c -> c.getEstado() != null && c.getEstado().toLowerCase(Locale.ROOT).contains("activa"))
            .filter(c -> (c.getFechaInicio() == null || !c.getFechaInicio().isAfter(hoy)))
            .filter(c -> (c.getFechaFin() == null || !c.getFechaFin().isBefore(hoy)))
            .limit(6)
            .collect(Collectors.toList());

        model.addAttribute("campanias", activas);
        model.addAttribute("totalCampanias", lista.size());
        model.addAttribute("totalDonantes", donanteService.listar().size());
        return "public/landing";
    }

    @GetMapping("/about")
    public String about() {
        return "public/about";
    }

    @GetMapping("/campanias-public")
    public String campaniasPublic(@RequestParam(value = "q", required = false) String q,
                                  @RequestParam(value = "estado", required = false) String estado,
                                  @RequestParam(value = "page", required = false, defaultValue = "1") int page,
                                  Model model) {
        List<com.sistema.donaciones.model.Campania> lista = campaniaService.listar();

        if (q != null && !q.isBlank()) {
            String qLower = q.toLowerCase(Locale.ROOT);
            lista = lista.stream()
                .filter(c -> (c.getNombre() != null && c.getNombre().toLowerCase(Locale.ROOT).contains(qLower))
                    || (c.getDescripcion() != null && c.getDescripcion().toLowerCase(Locale.ROOT).contains(qLower)))
                .collect(Collectors.toList());
        }
        if (estado != null && !estado.isBlank()) {
            String eLower = estado.toLowerCase(Locale.ROOT);
            lista = lista.stream()
                .filter(c -> c.getEstado() != null && c.getEstado().toLowerCase(Locale.ROOT).contains(eLower))
                .collect(Collectors.toList());
        }

        int size = 6;
        int totalPages = (int) Math.ceil((double) lista.size() / size);
        if (totalPages == 0) totalPages = 1;
        if (page < 1) page = 1;
        if (page > totalPages) page = totalPages;
        int start = (page - 1) * size;
        int end = Math.min(start + size, lista.size());
        List<com.sistema.donaciones.model.Campania> pageList = lista.subList(start, end);

        model.addAttribute("campanias", pageList);
        model.addAttribute("q", q);
        model.addAttribute("estado", estado);
        model.addAttribute("page", page);
        model.addAttribute("totalPages", totalPages);
        return "public/campanias";
    }

    @GetMapping("/campanias-public/{id}")
    public String campaniaDetalle(@PathVariable Integer id, Model model) {
        model.addAttribute("campania", campaniaService.obtener(id));
        return "public/campania_detalle";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        model.addAttribute("paises", paisService.listar());
        return "public/register";
    }

    @PostMapping("/register")
    public String register(@Valid RegisterForm form, BindingResult bindingResult, Model model) {
        if (!form.getPassword().equals(form.getConfirmarPassword())) {
            bindingResult.rejectValue("confirmarPassword", "match", "Las contrasenas no coinciden");
        }
        if (usuarioSistemaRepository.findByUsuario(form.getUsuario()).isPresent()) {
            bindingResult.rejectValue("usuario", "exists", "El usuario ya existe");
        }
        if (form.getEmail() != null && !form.getEmail().isBlank()) {
            donanteService.buscarPorEmail(form.getEmail()).ifPresent(existente ->
                bindingResult.rejectValue("email", "exists", "El email ya esta registrado"));
        }
        if (form.getTipoDonante() != null) {
            form.setTipoDonante(form.getTipoDonante().trim());
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("registerForm", form);
            model.addAttribute("paises", paisService.listar());
            return "public/register";
        }

        RolUsuario rol = rolUsuarioService.listar().stream()
            .filter(r -> "Operador".equalsIgnoreCase(r.getNombre()))
            .findFirst()
            .orElse(null);

        UsuarioSistema usuario = new UsuarioSistema();
        usuario.setNombre(form.getNombre());
        usuario.setUsuario(form.getUsuario());
        usuario.setPassword(passwordEncoder.encode(form.getPassword()));
        usuario.setRol(rol);
        usuario.setEstado(true);
        usuarioSistemaRepository.save(usuario);

        Pais pais = paisService.obtener(form.getIdPais());
        Donante donante = new Donante();
        donante.setNombre(form.getNombre());
        donante.setEmail(form.getEmail());
        donante.setTelefono(form.getTelefono());
        donante.setTipoDonante(form.getTipoDonante());
        donante.setPais(pais);
        donante.setFechaRegistro(LocalDate.now());
        donante.setEstado(true);
        donanteService.guardar(donante);

        return "redirect:/login?registro=ok";
    }
}
