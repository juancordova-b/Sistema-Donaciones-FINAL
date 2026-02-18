package com.sistema.donaciones.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "entrega_donacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntregaDonacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entrega")
    private Integer idEntrega;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_donacion", nullable = false)
    private Donacion donacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_comunidad", nullable = false)
    private ComunidadVulnerable comunidad;

    @Column(name = "fecha_programada")
    private LocalDate fechaProgramada;

    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado_entrega", nullable = false)
    private EstadoEntrega estadoEntrega;

    @Column(name = "observaciones", columnDefinition = "text")
    private String observaciones;

    @ManyToMany
    @JoinTable(
        name = "asignacion_voluntario_entrega",
        joinColumns = @JoinColumn(name = "id_entrega"),
        inverseJoinColumns = @JoinColumn(name = "id_voluntario")
    )
    private Set<Voluntario> voluntarios = new HashSet<>();
}
