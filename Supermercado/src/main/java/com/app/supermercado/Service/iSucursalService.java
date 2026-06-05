package com.app.supermercado.Service;

import com.app.supermercado.Dto.SucursalDTO;

import java.util.List;

public interface iSucursalService {

    public SucursalDTO saveSucursal(SucursalDTO dto);

    public List<SucursalDTO> getSucursales();

    public SucursalDTO getSucursalById(Long id);

    public SucursalDTO updateSucursal(Long id, SucursalDTO dto);

    public void deleteSucursal(Long id);



}
