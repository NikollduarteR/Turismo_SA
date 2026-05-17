package com.example.turismopi.repositories.Login;

import com.example.turismopi.models.Vendedor;

import java.util.Optional;

public interface loginRepository {

     Optional<Vendedor> ValidarLogin(String correo, String password);  // el opcioanl permite que la base de datos envie un null

    }
