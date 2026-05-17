package com.example.turismopi.servicios.Ciudad;

import com.example.turismopi.models.Ciudad;

import java.util.List;

public interface CiudadService {

     Ciudad getCiudadById(int id_ciudad);

     List<Ciudad> ListarCiudadesByDepartamento(int IDDep); //listadesplegable


}
