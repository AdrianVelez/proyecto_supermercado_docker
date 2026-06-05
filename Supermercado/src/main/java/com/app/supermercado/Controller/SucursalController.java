package com.app.supermercado.Controller;

import com.app.supermercado.Dto.SucursalDTO;
import com.app.supermercado.Service.SucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursal")
public class SucursalController {
    @Autowired
    private SucursalService sucursalService;

    @PostMapping("/crear")
    public ResponseEntity<SucursalDTO> createSucural(@RequestBody SucursalDTO sucursalDTO){
        SucursalDTO sucursalDTOReturn = sucursalService.saveSucursal(sucursalDTO);
        return ResponseEntity.created(URI.create("/api/sucursal"+ sucursalDTO.getId())).body(sucursalDTOReturn);
    }

    @GetMapping
    public ResponseEntity<List<SucursalDTO>> findSucursales(){
        List<SucursalDTO> listaSucursalesDTO = sucursalService.getSucursales();
        return new ResponseEntity<>(listaSucursalesDTO, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SucursalDTO> findSucursalById(@PathVariable Long id){
        return ResponseEntity.ok(sucursalService.getSucursalById(id));
    }

    @PutMapping("/actualizar")
    public ResponseEntity<SucursalDTO> updateSucursal(@RequestParam Long id,
                                                      @RequestBody SucursalDTO sucursalDTO){
        SucursalDTO sucursalDTOReturn = sucursalService.saveSucursal(sucursalDTO);
        return ResponseEntity.ok(sucursalDTOReturn);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> deleteSucursal(@RequestParam Long id){
        sucursalService.deleteSucursal(id);
        return ResponseEntity.noContent().build();
    }




}
