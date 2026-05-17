package com.example.turismopi.servicios.TarifaServicios;

import com.example.turismopi.models.Tarifa;
import com.example.turismopi.repositories.Tarifa.TarifaRepository;
import com.example.turismopi.repositories.Tarifa.TarifaRepositoryImpl;
import com.example.turismopi.repositories.cliente.ClienteRepository;
import com.example.turismopi.repositories.cliente.ClienteRepositoryImpl;

import java.util.List;

public class TarifaServiceImpl implements TarifaService{

    private TarifaRepository tarifaRepository;
    public TarifaServiceImpl() { tarifaRepository = new TarifaRepositoryImpl();}



    @Override
    public int cantTarifas() {
        return tarifaRepository.cantTarifas();
    }

    @Override
    public List<Tarifa> ListadeTarifas(int pageSize, int pageNumber) {
        return tarifaRepository.ListadeTarifas(pageSize,pageNumber);
    }

    @Override
    public void CambiarEstadoDeLaTarifa(int IDPlan, boolean cambioDeEstado, String temporada) {
        tarifaRepository.CambiarEstadoDeLaTarifa(IDPlan,cambioDeEstado,temporada);
    }
}
