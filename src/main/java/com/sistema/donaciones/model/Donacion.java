package com.sistema.donaciones.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "donacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_donacion")
    private Integer idDonacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_donante", nullable = false)
    private Donante donante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_campania")
    private Campania campania;

    @Column(name = "tipo_donacion", nullable = false, length = 30)
    private String tipoDonacion;

    @Column(name = "estado_donacion", nullable = false, length = 30)
    private String estadoDonacion;

    @Column(name = "fecha_donacion", nullable = false)
    private LocalDate fechaDonacion;

    @Column(name = "monto")
    private java.math.BigDecimal monto;

    @Column(name = "descripcion", columnDefinition = "text")
    private String descripcion;

    @OneToMany(mappedBy = "donacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleDonacionRecurso> detalles;
}
