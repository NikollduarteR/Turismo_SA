package com.example.turismopi.servicios.Departamento;

import com.example.turismopi.models.Departamento;
import com.example.turismopi.repositories.departamento.DepartamentoRepository;
import com.example.turismopi.repositories.departamento.DepartamentoRepositoryImpl;

import java.util.List;

public class DepartamentoServiceImpl implements DepartamentoService{

    private DepartamentoRepository departamentoRepository;

    public  DepartamentoServiceImpl(){
        departamentoRepository = new DepartamentoRepositoryImpl();
    }

    public Departamento getDepaById(int id_departamento){
        return   departamentoRepository.getDepaById(id_departamento);
    }

    public List<Departamento> listarDepa(){
        return  departamentoRepository.listarDepa();
    }

}
