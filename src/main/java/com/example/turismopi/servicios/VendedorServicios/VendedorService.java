package com.example.turismopi.servicios.VendedorServicios;

import com.example.turismopi.models.Vendedor;

import java.util.List;
import java.util.Optional;

public interface VendedorService {


     List<Vendedor> list(int pageSize, int updateSize);
     int cantVendedores();
     void deleteVendedor(String cedula);

     void saveVendedor(Vendedor vendedor);
     Vendedor getVendedorById(String cedula);
     void updateVendedor(Vendedor v);

     Optional<Vendedor> ValidarCedula(String cedula);
     Optional<Vendedor> validarCorreo(String correo);


}
