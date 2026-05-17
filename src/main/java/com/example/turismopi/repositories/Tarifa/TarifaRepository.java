package com.example.turismopi.repositories.Tarifa;

import com.example.turismopi.models.Tarifa;

import java.util.List;

public interface TarifaRepository {

     int cantTarifas();
     List<Tarifa> ListadeTarifas(int pageSize, int pageNumber);
     void CambiarEstadoDeLaTarifa(int IDPlan, boolean cambioDeEstado,String temporada);

    }
