package com.app.supermercado.Model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Producto {
    @Id
    @SequenceGenerator(name = "id_producto",
                    sequenceName = "sequence_generator")
    @GeneratedValue(generator = "sequence_generator",
                    strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreProducto;

    private String categoria;

    private Double precio;



}
