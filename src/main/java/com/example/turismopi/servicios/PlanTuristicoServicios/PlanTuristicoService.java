package com.example.turismopi.servicios.PlanTuristicoServicios;

import com.example.turismopi.models.PlanTuristico;
import com.example.turismopi.models.Plan_Punto;
import com.example.turismopi.models.PuntoVisita;
import com.example.turismopi.models.Tarifa;

import java.util.List;

public interface PlanTuristicoService {


    int cantPlanTuristico();

    List<PlanTuristico> listaPlanesPaginacion(int pageSize, int pageNumber);

    //List<PlanTuristico> listarPlanesTuristicos();
    void savePlanturistico(PlanTuristico planTuristico, List<Tarifa> listaDeTarifas, List<PuntoVisita> ListaPuntosVisitas);

    void saveRelacionPlanPuntoVisita(PlanTuristico planTuristico, PuntoVisita puntoVisita);

    void saveTarifa(Tarifa tarifa, PlanTuristico planTuristico);

    void CambiarEstadoPlanTuristico(int IDPlan,boolean cambioDeEstado);

    public PlanTuristico ObtenerPlanTuristicoById(int IDPlan);

    public List<Tarifa> ObtenerTatifaById(int IDPlan);
    public List<Plan_Punto> ObtenerPlanPuntoById(int IDPlan);

    void ModificarPlanTrusticoYAsociados(List<Tarifa> listaDeTarifas, PlanTuristico planTuristico,List<PuntoVisita> ListaPuntosVisitas);

    List<PuntoVisita> ListaDePuntosXID(int IDPunto); // Metodo llamado por la Venta para obtener la lista de puntos de visitas asociados a un plan



}
