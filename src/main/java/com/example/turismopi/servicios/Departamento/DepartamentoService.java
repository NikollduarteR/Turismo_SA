package com.example.turismopi.servicios.Departamento;

import com.example.turismopi.models.Departamento;

import java.util.List;

public interface DepartamentoService {
     Departamento getDepaById(int id_departamento);
     List<Departamento> listarDepa();
}
