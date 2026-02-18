package com.sistema.donaciones.controller.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterForm {
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Email
    @Size(max = 100)
    private String email;

    @Size(max = 20)
    private String telefono;

    @NotBlank
    @Size(max = 30)
    private String tipoDonante;

    @NotNull
    private Integer idPais;

    @NotBlank
    @Size(max = 50)
    private String usuario;

    @NotBlank
    @Size(min = 6, max = 100)
    private String password;

    @NotBlank
    @Size(min = 6, max = 100)
    private String confirmarPassword;
}
