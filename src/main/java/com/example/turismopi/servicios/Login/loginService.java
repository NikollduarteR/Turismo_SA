package com.example.turismopi.servicios.Login;

import com.example.turismopi.models.Vendedor;

import java.util.Optional;

public interface loginService {
     Optional<Vendedor> ValidarLogin(String correo, String password); // el opcioanl permite que la base de datos envie un null

    }
