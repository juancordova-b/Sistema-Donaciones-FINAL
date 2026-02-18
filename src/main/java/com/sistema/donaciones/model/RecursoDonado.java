package com.sistema.donaciones.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recurso_donado")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecursoDonado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_recurso")
    private Integer idRecurso;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "text")
    private String descripcion;

    @Column(name = "unidad_medida", length = 50)
    private String unidadMedida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria_recurso", nullable = false)
    private CategoriaRecursoDonado categoria;
}
