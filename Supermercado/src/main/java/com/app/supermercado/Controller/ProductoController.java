package com.app.supermercado.Controller;


import com.app.supermercado.Dto.ProductoDTO;
import com.app.supermercado.Model.Producto;
import com.app.supermercado.Service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/producto")
public class ProductoController {

    @Autowired
    private ProductoService productoService;
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping("/crear")
    public ResponseEntity<ProductoDTO> saveProducto(@RequestBody ProductoDTO productoDTO) {
        ProductoDTO productoDTOResult = productoService.saveProducto(productoDTO);
        return ResponseEntity.created(URI.create("/api/producto/" + productoDTOResult.getId())).body(productoDTOResult);
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> getAllProductos() {
        List<ProductoDTO> listaProductosDTO =  productoService.getProductos();
        return new ResponseEntity<>(listaProductosDTO, HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO>getProductoById(@PathVariable Long id){
        ProductoDTO productoDTOResult = productoService.getProductoById(id);
        return new ResponseEntity<>(productoDTOResult, HttpStatus.OK);
    }

    @PutMapping()
    public ResponseEntity<ProductoDTO> updateProducto(@RequestParam Long id,
                                                      @RequestBody ProductoDTO productoDTO) {
        ProductoDTO productoDTOResult = productoService.updateProducto(id, productoDTO);
        return new ResponseEntity<>(productoDTOResult, HttpStatus.OK);
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<ProductoDTO> deleteProducto(@PathVariable Long id){
        productoService.deleteProducto(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
