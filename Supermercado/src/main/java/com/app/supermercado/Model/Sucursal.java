package com.app.supermercado.Model;

import jakarta.persistence.*;
import lombok.*;

@Builder
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Sucursal {

    @Id
    @SequenceGenerator(name = "id_sucursal",
                        sequenceName = "sequence_name")
    @GeneratedValue( generator = "sequence_generator",
            strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreSucursal;
    private String direccion;


}
