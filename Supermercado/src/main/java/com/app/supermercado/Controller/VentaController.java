package com.app.supermercado.Controller;

import com.app.supermercado.Dto.VentaDTO;
import com.app.supermercado.Service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/venta")
public class VentaController {

    @Autowired
    private VentaService ventaService;
    public  VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping("/crear")
    public ResponseEntity<VentaDTO> createVenta(@RequestBody VentaDTO ventaDTO){
        VentaDTO ventaCreada = ventaService.saveVenta(ventaDTO);
        return ResponseEntity.created(URI.create("/api/venta/"+ ventaCreada.getId())).build();
    }

    @GetMapping
    public ResponseEntity<List<VentaDTO>> findAllVenta(){
        return ResponseEntity.ok(ventaService.getVentas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaDTO> findVentaById(@PathVariable Long id){
        VentaDTO ventaDTOreturn = ventaService.getVentaDTOById(id);
        return new ResponseEntity<>(ventaDTOreturn, HttpStatus.OK);
    }

    @PutMapping("/actualizar")
    public ResponseEntity<VentaDTO> updateVenta(@RequestParam Long id,
                                                @RequestBody VentaDTO ventaDTO){
        VentaDTO ventaActualizar = ventaService.updateDTO(id, ventaDTO);
        return new ResponseEntity<>(ventaActualizar, HttpStatus.OK);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity deleteVenta( @RequestParam Long id){
        ventaService.deleteDTO(id);
        return ResponseEntity.noContent().build();
    }



}
