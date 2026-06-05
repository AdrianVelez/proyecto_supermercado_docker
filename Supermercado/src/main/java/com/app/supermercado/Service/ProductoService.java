package com.app.supermercado.Service;

import com.app.supermercado.Dto.ProductoDTO;
import com.app.supermercado.Exception.NotFoundExeption;
import com.app.supermercado.Mapper.Mapper;
import com.app.supermercado.Model.Producto;
import com.app.supermercado.Repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ProductoService implements iProductoService {
    @Autowired
    private ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public ProductoDTO saveProducto(ProductoDTO dto) {
        Producto producto = Producto.builder()
                .id(dto.getId())
                .categoria(dto.getCategoria())
                .nombreProducto(dto.getNombre())
                .precio(dto.getPrecio())
                .build();

        productoRepository.save(producto);
        ProductoDTO productoDTOReturn = Mapper.toDTO(producto);

        return productoDTOReturn;
    }


    @Override
    public List<ProductoDTO> getProductos() {
        List<Producto> productos = productoRepository.findAll();
        List<ProductoDTO> productosDTOReturn = productos.stream()
                .map(producto -> Mapper.toDTO(producto))
                .collect(Collectors.toList());
        return productosDTOReturn;
    }

    @Override
    public ProductoDTO getProductoById(Long id) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundExeption("El producto no se encontro"));

        ProductoDTO productoDTOReturn = Mapper.toDTO(producto);
        return productoDTOReturn;
    }

    @Transactional
    @Override
    public ProductoDTO updateProducto(Long id, ProductoDTO dto) {
        if (!productoRepository.existsById(id))throw new NotFoundExeption("El id no existe");
        Producto existeProd = productoRepository.findById(id).orElseThrow(() -> new NotFoundExeption("El producto no existe"));

        existeProd.setCategoria(dto.getCategoria());
        existeProd.setNombreProducto(dto.getNombre());
        existeProd.setPrecio(dto.getPrecio());
        productoRepository.save(existeProd);

        Producto producto = Producto.builder()
                .nombreProducto(dto.getNombre())
                .categoria(dto.getCategoria())
                .precio(dto.getPrecio())
                .build();

        return Mapper.toDTO(producto);
    }

    @Override
    public void deleteProducto(Long id) {
        if (!productoRepository.existsById(id))throw new NotFoundExeption("El id no existe");
        Producto existeProd = productoRepository.findById(id).orElseThrow(() -> new NotFoundExeption("El producto no existe"));
        productoRepository.delete(existeProd);
    }
}

