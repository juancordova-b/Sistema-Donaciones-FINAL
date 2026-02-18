package com.sistema.donaciones.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estado_entrega")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoEntrega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estado_entrega")
    private Integer idEstadoEntrega;

    @Column(name = "descripcion", nullable = false, length = 50)
    private String descripcion;
}
