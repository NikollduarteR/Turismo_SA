package com.example.turismopi.servicios.Ciudad;

import com.example.turismopi.models.Ciudad;
import com.example.turismopi.repositories.ciudad.CiudadRepository;
import com.example.turismopi.repositories.ciudad.CiudadRepositoryImpl;

import java.util.List;

public class CiudadServiceImpl implements CiudadService{

    private CiudadRepository ciudadRepository;

    public CiudadServiceImpl(){
        ciudadRepository = new CiudadRepositoryImpl();
    }

    @Override
    public Ciudad getCiudadById(int id_ciudad) {
        return ciudadRepository.getCiudadById(id_ciudad);
    }

    @Override
    public List<Ciudad> ListarCiudadesByDepartamento(int IDDep) {
        return ciudadRepository.ListarCiudadesByDepartamento(IDDep);
    }


}
