package com.example.turismopi.servicios.PlanTuristicoServicios;

import com.example.turismopi.models.PlanTuristico;
import com.example.turismopi.models.Plan_Punto;
import com.example.turismopi.models.PuntoVisita;
import com.example.turismopi.models.Tarifa;
import com.example.turismopi.repositories.cliente.ClienteRepositoryImpl;
import com.example.turismopi.repositories.planturistico.PlanRepository;
import com.example.turismopi.repositories.planturistico.PlanRepositoryImpl;

import java.util.List;

public class PlanTuristicoServiceImpl implements PlanTuristicoService{

    private PlanRepository planRepository;
    public PlanTuristicoServiceImpl() { planRepository = new PlanRepositoryImpl();}


   /* @Override
    public List<PlanTuristico> listarPlanesTuristicos() {

        return planRepository.listarPlanesTuristicos();
    }*/

    @Override
    public int cantPlanTuristico() {
        return planRepository.cantPlanTuristico();
    }

    @Override
    public List<PlanTuristico> listaPlanesPaginacion(int pageSize, int pageNumber) {
        return planRepository.listaPlanesPaginacion(pageSize,pageNumber);
    }

    @Override
    public void savePlanturistico(PlanTuristico planTuristico, List<Tarifa> listaDeTarifas, List<PuntoVisita> ListaPuntosVisitas) {

        planRepository.savePlanturistico(planTuristico,listaDeTarifas,ListaPuntosVisitas);
    }

    @Override
    public void saveRelacionPlanPuntoVisita(PlanTuristico planTuristico, PuntoVisita puntoVisita) {

        planRepository.saveRelacionPlanPuntoVisita(planTuristico,puntoVisita);
    }

    @Override
    public void saveTarifa(Tarifa tarifa, PlanTuristico planTuristico) {

        planRepository.saveTarifa(tarifa,planTuristico);
    }

    @Override
    public void CambiarEstadoPlanTuristico(int IDPlan, boolean cambioDeEstado) {
        planRepository.CambiarEstadoPlanTuristico(IDPlan,cambioDeEstado);
    }

    @Override
    public PlanTuristico ObtenerPlanTuristicoById(int IDPlan) {
        return planRepository.ObtenerPlanTuristicoById(IDPlan);
    }

    @Override
    public List<Tarifa> ObtenerTatifaById(int IDPlan) {
        return planRepository.ObtenerTatifaById(IDPlan);
    }

    @Override
    public List<Plan_Punto> ObtenerPlanPuntoById(int IDPlan) {
        return planRepository.ObtenerPlanPuntoById(IDPlan);
    }

    @Override
    public void ModificarPlanTrusticoYAsociados(List<Tarifa> listaDeTarifas, PlanTuristico planTuristico, List<PuntoVisita> ListaPuntosVisitas) {
        planRepository.ModificarPlanTrusticoYAsociados(listaDeTarifas,planTuristico,ListaPuntosVisitas);
    }

    @Override
    public List<PuntoVisita> ListaDePuntosXID(int IDPunto) {
        return planRepository.ListaDePuntosXID(IDPunto);
    }


}
