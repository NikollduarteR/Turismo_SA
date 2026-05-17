package com.example.turismopi.repositories.vendedor;

import com.example.turismopi.models.Vendedor;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface VendedorRepository {


    List<Vendedor> list(int pageSize, int updateSize);
    int cantVendedores();
    Vendedor getVendedorById(String cedula);
     void updateVendedor(Vendedor v);
     void saveVendedor(Vendedor vendedor);
     void deleteVendedor(String cedula);
     Optional<Vendedor> ValidarCedula(String cedula);

    Optional<Vendedor> validarCorreo(String correo);


    }
