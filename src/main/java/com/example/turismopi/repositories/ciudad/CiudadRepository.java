package com.example.turismopi.repositories.ciudad;

import com.example.turismopi.models.Ciudad;

import java.util.List;

public interface CiudadRepository {
     Ciudad getCiudadById(int id_ciudad);

     List<Ciudad> ListarCiudadesByDepartamento(int IDDep); //listadesplegable
    }
