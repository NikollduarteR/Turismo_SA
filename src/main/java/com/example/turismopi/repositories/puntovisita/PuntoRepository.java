package com.example.turismopi.repositories.puntovisita;

import com.example.turismopi.models.PuntoVisita;

import java.util.List;

public interface PuntoRepository {

    void savePuntoDeVisita(PuntoVisita puntoVisita);

     void updatePuntoVisita(PuntoVisita puntoVisita);

    PuntoVisita ObtenerPuntoVisitaoById(int IDPunto);

    void crearPunto(PuntoVisita punto);

    void CambiarEstadoDelPuntoDeVisita(int IDpunto, boolean cambioDeEstado);

    int cantPuntoDeVisita();

    List<PuntoVisita> listarPuntos(int pageSize, int pageNumber);// listado de paginacion

     List<PuntoVisita> listarPuntos();// se llama en plan turistico est metodo




    }
