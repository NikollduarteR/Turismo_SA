package com.example.turismopi.servicios.PuntoVisitaServicios;

import com.example.turismopi.models.PuntoVisita;
import com.example.turismopi.repositories.planturistico.PlanRepository;
import com.example.turismopi.repositories.planturistico.PlanRepositoryImpl;
import com.example.turismopi.repositories.puntovisita.PuntoRepository;
import com.example.turismopi.repositories.puntovisita.PuntoRepositoryImpl;

import java.util.List;

public class PuntoVisitaServiceImpl implements PuntoVisitaService{

    private PuntoRepository PuntoRepository;
    public PuntoVisitaServiceImpl() { PuntoRepository = new PuntoRepositoryImpl();}


    @Override
    public void savePuntoDeVisita(PuntoVisita puntoVisita) {
        PuntoRepository.savePuntoDeVisita(puntoVisita);
    }

    @Override
    public void updatePuntoVisita(PuntoVisita puntoVisita) {
        PuntoRepository.updatePuntoVisita(puntoVisita);
    }

    @Override
    public PuntoVisita ObtenerPuntoVisitaoById(int IDPunto) {
        return PuntoRepository.ObtenerPuntoVisitaoById(IDPunto);
    }

    @Override
    public void crearPunto(PuntoVisita punto) {
        PuntoRepository.crearPunto(punto);
    }

    @Override
    public void CambiarEstadoDelPuntoDeVisita(int IDpunto, boolean cambioDeEstado) {
        PuntoRepository.CambiarEstadoDelPuntoDeVisita(IDpunto,cambioDeEstado);
    }

    @Override
    public int cantPuntoDeVisita() {
        return PuntoRepository.cantPuntoDeVisita();
    }

    @Override
    public List<PuntoVisita> listarPuntos(int pageSize, int pageNumber) {
        return PuntoRepository.listarPuntos(pageSize,pageNumber);
    }

    @Override
    public List<PuntoVisita> listarPuntos() {
        return PuntoRepository.listarPuntos();
    }
}
