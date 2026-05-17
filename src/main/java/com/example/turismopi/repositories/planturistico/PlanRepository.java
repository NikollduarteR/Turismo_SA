package com.example.turismopi.repositories.planturistico;

import com.example.turismopi.models.*;

import java.util.List;
import java.util.Optional;

public interface PlanRepository{


     int cantPlanTuristico();
     List<PlanTuristico> listaPlanesPaginacion(int pageSize, int pageNumber);

        //List<PlanTuristico> listarPlanesTuristicos();
     void savePlanturistico(PlanTuristico planTuristico, List<Tarifa> listaDeTarifas, List<PuntoVisita> ListaPuntosVisitas);

     void saveRelacionPlanPuntoVisita(PlanTuristico planTuristico, PuntoVisita puntoVisita);

     void saveTarifa(Tarifa tarifa, PlanTuristico planTuristico);

     void CambiarEstadoPlanTuristico(int IDPlan, boolean cambioDeEstado);

     PlanTuristico ObtenerPlanTuristicoById(int IDPlan);

     List<Tarifa> ObtenerTatifaById(int IDPlan);
     List<Plan_Punto> ObtenerPlanPuntoById(int IDPlan);

     void ModificarPlanTrusticoYAsociados(List<Tarifa> listaDeTarifas, PlanTuristico planTuristico,List<PuntoVisita> ListaPuntosVisitas);
     List<PuntoVisita> ListaDePuntosXID(int IDPunto); // Metodo llamado por la Venta para obtener la lista de puntos de visitas asociados a un plan









    }
