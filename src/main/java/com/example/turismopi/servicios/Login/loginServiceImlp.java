package com.example.turismopi.servicios.Login;

import com.example.turismopi.models.Vendedor;
import com.example.turismopi.repositories.Login.loginRepository;
import com.example.turismopi.repositories.Login.loginRepositoryImpl;
import com.example.turismopi.repositories.planturistico.PlanRepository;
import com.example.turismopi.repositories.planturistico.PlanRepositoryImpl;

import java.util.Optional;

public class loginServiceImlp implements loginService{


    private loginRepository loginRepository;
    public loginServiceImlp() { loginRepository = new loginRepositoryImpl();}

    @Override

    public Optional<Vendedor> ValidarLogin(String correo, String password) {
        return loginRepository.ValidarLogin(correo,password);
    }
}
