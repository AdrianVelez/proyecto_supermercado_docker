package com.app.supermercado.Dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaDTO {

    //Datos de la venta
    private Long id;
    private LocalDate fecha;
    private String estado;

    //datos de la sucursal
    private Long idSucursal;

    //Lista de detalles
    private List<DetalleVentaDTO> detalle;

    //Total de venta
    private Double total;


}
