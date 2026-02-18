package com.sistema.donaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "donante", uniqueConstraints = {
    @UniqueConstraint(name = "uk_donante_email", columnNames = "email")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_donante")
    private Integer idDonante;

    @NotBlank
    @Size(max = 150)
    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Email
    @Size(max = 100)
    @Column(name = "email", length = 100)
    private String email;

    @Size(max = 20)
    @Column(name = "telefono", length = 20)
    private String telefono;

    @Size(max = 200)
    @Column(name = "direccion", length = 200)
    private String direccion;

    @NotBlank
    @Size(max = 30)
    @Column(name = "tipo_donante", nullable = false, length = 30)
    private String tipoDonante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pais", nullable = false)
    @NotNull
    private Pais pais;

    @Column(name = "fecha_registro", nullable = false)
    @NotNull
    private LocalDate fechaRegistro;

    @Column(name = "estado")
    private Boolean estado;
}
