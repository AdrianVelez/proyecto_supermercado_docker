package com.app.supermercado.Service;

import com.app.supermercado.Dto.SucursalDTO;
import com.app.supermercado.Exception.NotFoundExeption;
import com.app.supermercado.Mapper.Mapper;
import com.app.supermercado.Model.Sucursal;
import com.app.supermercado.Repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class SucursalService implements iSucursalService{

    @Autowired
    SucursalRepository sucursalRepository;

    @Override
    public SucursalDTO saveSucursal(SucursalDTO dto) {
        Sucursal sucursal = Sucursal.builder()
                .id(dto.getId())
                .nombreSucursal(dto.getNombre())
                .direccion(dto.getDireccion())
                .build();
        sucursalRepository.save(sucursal);
        return Mapper.toDTO(sucursal);
    }

    @Override
    public List<SucursalDTO> getSucursales() {
        List<SucursalDTO> sucursalesDTOList = sucursalRepository.findAll().stream()
                .map(sucursal -> Mapper.toDTO(sucursal)).collect(Collectors.toList());
        return sucursalesDTOList ;
    }

    @Override
    public SucursalDTO getSucursalById(Long id) {
        Sucursal sucursal =new Sucursal();
        try {
            if (sucursalRepository.existsById(id)) {
                sucursal = sucursalRepository.findById(id).get();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage() + "Error no existe Id");
        }
        return Mapper.toDTO(sucursal);
    }

    @Override
    public SucursalDTO updateSucursal(Long id, SucursalDTO dto) {

        if (!sucursalRepository.existsById(id))throw new NoSuchElementException("No existe el Id");
        Sucursal sucursal = sucursalRepository.findById(id).orElseThrow(() -> new NotFoundExeption("No se encontro la Sucursal"));

        sucursal.setNombreSucursal(dto.getNombre());
        sucursal.setDireccion(dto.getDireccion());
        sucursalRepository.save(sucursal);

        SucursalDTO updatedSucursalDTO = Mapper.toDTO(sucursal);
        return updatedSucursalDTO;
    }

    @Override
    public void deleteSucursal(Long id) {
        if (!sucursalRepository.existsById(id)) throw new NoSuchElementException("No existe el Sucursal");
        Sucursal sucursal = sucursalRepository.findById(id).orElseThrow(() -> new NotFoundExeption("No se encontro la Sucursal"));
        sucursalRepository.delete(sucursal);
    }
}
