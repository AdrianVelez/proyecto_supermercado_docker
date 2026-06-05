package com.app.supermercado.Service;

import com.app.supermercado.Dto.SucursalDTO;
import com.app.supermercado.Dto.VentaDTO;

import java.util.List;

public interface iVentaService {

    public VentaDTO saveVenta(VentaDTO dto);

    public List<VentaDTO> getVentas();

    public VentaDTO getVentaDTOById(Long id);

    public VentaDTO updateDTO(Long id, VentaDTO dto);

    public void deleteDTO(Long id);
}
