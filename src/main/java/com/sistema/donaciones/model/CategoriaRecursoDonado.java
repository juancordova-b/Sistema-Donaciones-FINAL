package com.sistema.donaciones.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categoria_recurso_donado")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaRecursoDonado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria_recurso")
    private Integer idCategoriaRecurso;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "text")
    private String descripcion;
}
