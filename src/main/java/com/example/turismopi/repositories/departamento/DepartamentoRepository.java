package com.example.turismopi.repositories.departamento;

import com.example.turismopi.models.Departamento;

import java.util.List;

public interface DepartamentoRepository {
    public List<Departamento> listarDepa();
    public Departamento getDepaById(int id_departamento);


}
