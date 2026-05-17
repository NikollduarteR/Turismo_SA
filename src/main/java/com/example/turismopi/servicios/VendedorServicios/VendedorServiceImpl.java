package com.example.turismopi.servicios.VendedorServicios;

import com.example.turismopi.models.Vendedor;
import com.example.turismopi.repositories.vendedor.VendedorRepository;
import com.example.turismopi.repositories.vendedor.VendedorRepositoryImpl;

import java.util.List;
import java.util.Optional;

public class VendedorServiceImpl implements VendedorService{


    private VendedorRepository vendedorRepository;
    public VendedorServiceImpl(){ vendedorRepository = new VendedorRepositoryImpl();}


    public List<Vendedor> list(int pageSize, int updateSize){
        return vendedorRepository.list(pageSize, updateSize);
    }

    public int cantVendedores(){return vendedorRepository.cantVendedores();}

    public void deleteVendedor(String cedula){
        vendedorRepository.deleteVendedor(cedula);
    }

    public void saveVendedor(Vendedor vendedor){
        vendedorRepository.saveVendedor(vendedor);
    }

    public Vendedor getVendedorById(String cedula){
        return vendedorRepository.getVendedorById(cedula);
    }

    public void updateVendedor(Vendedor v){vendedorRepository.updateVendedor(v);}

    public Optional<Vendedor> ValidarCedula(String cedula) { return vendedorRepository.ValidarCedula(cedula);}

    public Optional<Vendedor> validarCorreo(String correo){
        return vendedorRepository.validarCorreo(correo);
    }

}
