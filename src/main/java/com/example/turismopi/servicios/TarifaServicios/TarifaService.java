package com.example.turismopi.servicios.TarifaServicios;

import com.example.turismopi.models.Tarifa;

import java.util.List;

public interface TarifaService {

    int cantTarifas();
    List<Tarifa> ListadeTarifas(int pageSize, int pageNumber);
    void CambiarEstadoDeLaTarifa(int IDPlan, boolean cambioDeEstado,String temporada);


}
