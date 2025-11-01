package com.prueba.consumopokeapi.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name ="items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Items {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column
    private String descripcion;
}
