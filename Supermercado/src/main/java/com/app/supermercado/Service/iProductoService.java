package com.app.supermercado.Service;

import com.app.supermercado.Dto.ProductoDTO;

import java.util.List;

public interface iProductoService {
    public ProductoDTO saveProducto(ProductoDTO dto);
    public List<ProductoDTO> getProductos();
    public ProductoDTO getProductoById(Long id);
    public ProductoDTO updateProducto(Long id, ProductoDTO dto);
    public void deleteProducto(Long id);

}
