package com.app.supermercado.Service;

import com.app.supermercado.Dto.VentaDTO;
import com.app.supermercado.Exception.NotFoundExeption;
import com.app.supermercado.Mapper.Mapper;
import com.app.supermercado.Model.DetalleVenta;
import com.app.supermercado.Model.Sucursal;
import com.app.supermercado.Model.Venta;
import com.app.supermercado.Repository.ProductoRepository;
import com.app.supermercado.Repository.SucursalRepository;
import com.app.supermercado.Repository.VentaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Transactional
@Service
public class VentaService implements iVentaService{

    @Autowired
    private VentaRepository ventaRepository;
    @Autowired
    private SucursalRepository sucursalRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public VentaService(VentaRepository ventaRepository, SucursalRepository sucursalRepository, ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.sucursalRepository = sucursalRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public VentaDTO saveVenta(VentaDTO dto) {

        if(!sucursalRepository.existsById(dto.getIdSucursal())) throw new NotFoundExeption("Sucursal no encontrado");
        Sucursal sucursalById = sucursalRepository.findById(dto.getIdSucursal()).orElseThrow(() -> new NotFoundExeption("Sucursal"));

        List<DetalleVenta> ventas = dto.getDetalle().stream().map(
                detalleVentaDTO -> DetalleVenta.builder()
                        .id(detalleVentaDTO.getId())
                        .producto(productoRepository.findByNombreProducto(detalleVentaDTO.getNombreProd()).get())
                        .cantidad(detalleVentaDTO.getCantProd())
                        .precio(detalleVentaDTO.getPrecio()).build()
        ).collect(Collectors.toList());

        Venta venta = Venta.builder()
                .id(dto.getId())
                .fecha(dto.getFecha())
                .estado(dto.getEstado())
                .total(dto.getTotal())
                .sucursal(sucursalById)
                .detalleVentas(ventas)
                .build();

        ventaRepository.save(venta);

        return Mapper.toDTO(venta) ;
    }

    @Override
    public List<VentaDTO> getVentas() {
        List<VentaDTO> ventasDto = ventaRepository.findAll().stream().map(
                venta -> Mapper.toDTO(venta)
        ).collect(Collectors.toList());

        return ventasDto;
    }

    @Override
    public VentaDTO getVentaDTOById(Long id) {
        if (!ventaRepository.existsById(id)) throw new NotFoundExeption("No existe el Id");
        Venta venta = ventaRepository.findById(id).orElseThrow(() -> new NotFoundExeption("Venta no existe"));
        return Mapper.toDTO(venta);
    }


    @Override
    public VentaDTO updateDTO(Long id, VentaDTO dto) {
        if (!ventaRepository.existsById(id)) throw new NotFoundExeption("No existe el Id");
        Venta venta = ventaRepository.findById(id).orElseThrow(() -> new NotFoundExeption("Venta no existe"));

        Sucursal sucursalByid = null;
        if(sucursalRepository.existsById(dto.getIdSucursal())){
            Sucursal sucursalById = sucursalRepository.findById(dto.getIdSucursal())
                    .orElseThrow(() -> new NotFoundExeption("Sucursal"));
        }



        List<DetalleVenta> ventas = dto.getDetalle().stream().map(
                detalleVentaDTO -> DetalleVenta.builder()
                        .id(detalleVentaDTO.getId())
                        .producto(productoRepository.findByNombreProducto(detalleVentaDTO.getNombreProd()).get())
                        .cantidad(detalleVentaDTO.getCantProd())
                        .precio(detalleVentaDTO.getPrecio()).build()
        ).collect(Collectors.toList());

        venta.setFecha(dto.getFecha());
        venta.setEstado(dto.getEstado());
        venta.setTotal(dto.getTotal());
        venta.setSucursal(sucursalByid);
        venta.setDetalleVentas(ventas);

        ventaRepository.save(venta);

        return Mapper.toDTO(venta);
    }

    @Override
    public void deleteDTO(Long id) {
        if (!ventaRepository.existsById(id)) throw new NotFoundExeption("Id de venta no encontrada");
        ventaRepository.deleteById(id);
    }
}
