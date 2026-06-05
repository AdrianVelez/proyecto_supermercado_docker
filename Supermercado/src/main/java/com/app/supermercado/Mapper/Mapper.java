package com.app.supermercado.Mapper;

import com.app.supermercado.Dto.DetalleVentaDTO;
import com.app.supermercado.Dto.ProductoDTO;
import com.app.supermercado.Dto.SucursalDTO;
import com.app.supermercado.Dto.VentaDTO;
import com.app.supermercado.Model.Producto;
import com.app.supermercado.Model.Sucursal;
import com.app.supermercado.Model.Venta;

import java.util.List;
import java.util.stream.Collectors;

public class Mapper {

    public static ProductoDTO toDTO(Producto producto) {

        if (producto == null) return null;

        ProductoDTO productoDTO = ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombreProducto())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .build();
        return productoDTO;
    }

    public static SucursalDTO toDTO(Sucursal sucursal){
        if(sucursal == null) return null;

        SucursalDTO sucursalDTO = SucursalDTO.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombreSucursal())
                .direccion(sucursal.getDireccion())
                .build();
        return sucursalDTO;
    }


    public static VentaDTO toDTO(Venta venta){
        if(venta == null) return null;


        List<DetalleVentaDTO> listaDetalleVentas = venta.getDetalleVentas().stream()
                .map(detalleVenta -> DetalleVentaDTO.builder()
                        .id(detalleVenta.getId())
                        .nombreProd(detalleVenta.getProducto().getNombreProducto())
                        .cantProd(detalleVenta.getCantidad())
                        .precio(detalleVenta.getPrecio())
                        .subtotal(detalleVenta.getPrecio() * detalleVenta.getCantidad())
                        .build()
                ).collect(Collectors.toList());

        var total = listaDetalleVentas.stream().map(
                detalleVentaDTO ->  detalleVentaDTO.getSubtotal())
                .reduce(0.0, Double::sum);


        VentaDTO ventaDTO =  VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .estado(venta.getEstado())
                .idSucursal(venta.getSucursal().getId())
                .detalle(listaDetalleVentas)
                .total(total)
                .build();

        return ventaDTO;

    }

}
