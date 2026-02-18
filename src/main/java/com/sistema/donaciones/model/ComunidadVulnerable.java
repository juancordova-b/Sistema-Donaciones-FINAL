package com.sistema.donaciones.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "comunidad_vulnerable")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComunidadVulnerable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comunidad")
    private Integer idComunidad;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "ubicacion", length = 200)
    private String ubicacion;

    @Column(name = "descripcion", columnDefinition = "text")
    private String descripcion;

    @Column(name = "cantidad_beneficiarios")
    private Integer cantidadBeneficiarios;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pais", nullable = false)
    private Pais pais;
}
