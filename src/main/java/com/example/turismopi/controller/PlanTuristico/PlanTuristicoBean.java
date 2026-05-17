package com.example.turismopi.controller.PlanTuristico;


import com.example.turismopi.models.*;
import com.example.turismopi.servicios.PlanTuristicoServicios.PlanTuristicoService;
import com.example.turismopi.servicios.PlanTuristicoServicios.PlanTuristicoServiceImpl;
import com.example.turismopi.servicios.PuntoVisitaServicios.PuntoVisitaService;
import com.example.turismopi.servicios.PuntoVisitaServicios.PuntoVisitaServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Named("planTuristicoBean")
@SessionScoped

public class PlanTuristicoBean implements Serializable {

    private int currentPage = 1;
    private int updateSize = 0;
    private int pageSize = 12; // Cantidad de registros por página

    private Tarifa tarifa;

    private PlanTuristico planTuristico;

    private List<PlanTuristico> planTuristicoList;

    private List<PuntoVisita> puntoVisitaList;

    private List<PuntoVisita> puntoVisitaListSelect;

    private List<Tarifa> tarifaList;

    private List<Boolean> booleanList;

    private boolean alerta = false;


    // Servicios
    private PuntoVisitaService puntoVisitaService;

    private PlanTuristicoService planTuristicoService;




    public PlanTuristicoBean() {
        System.out.println("public bean");

        tarifaList = new ArrayList<>(); // Inicializa la lista de tarifas
        planTuristico= new PlanTuristico();
        booleanList = new ArrayList<>();
        puntoVisitaListSelect = new ArrayList<>();
        tarifa=new Tarifa();

        puntoVisitaService = new PuntoVisitaServiceImpl();
        planTuristicoService = new PlanTuristicoServiceImpl();
        planTuristicoList = planTuristicoService.listaPlanesPaginacion(pageSize, updateSize);
        puntoVisitaList = puntoVisitaService.listarPuntos();
    }

    public void SeleccionarTodaLaLista(){
        planTuristicoList.clear();
        puntoVisitaList.clear();
        planTuristicoList = planTuristicoService.listaPlanesPaginacion(pageSize, updateSize);
        puntoVisitaList = puntoVisitaService.listarPuntos();
    }

    public void ClearBean(){ //analaizar este
        alerta =false;
        tarifa = new Tarifa();
        planTuristico = new PlanTuristico();
        puntoVisitaListSelect.clear();
        tarifaList.clear();

    }
    public String SavePLanTuristico(){

        if(ValidarTarifa()){
            planTuristicoService.savePlanturistico(planTuristico,tarifaList,puntoVisitaListSelect);
            System.out.println("Se guardo el paquete turistico");
            SeleccionarTodaLaLista();
            ClearBean();
            System.out.println("tarifa es? =" + ValidarTarifa());
        }else{
            System.out.println("tarifa es? =" + ValidarTarifa());
            alerta = true;
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "La Temporada de la tarifa no se puede repetir","La Temporada de la tarifa no se puede repetir"));
        }
        return null;
    }


    public String NewTemporada(){
        tarifaList.add(new Tarifa());
        return null;
    }

        public Boolean ValidarTarifa(){

            boolean valido = true; // Suponemos que inicialmente es válido

            for (int i = 0; i < tarifaList.size(); i++) {

                for (int j = i + 1; j < tarifaList.size(); j++) {
                    if (tarifaList.get(i).getId_temporada().equals(tarifaList.get(j).getId_temporada())) {
                        // Si se encuentra un par de elementos con el mismo id_temporada, retorna falso.
                        valido = false;
                    }
                }
            }
            return valido;

        }


        public String CambiarEstadodelPlan(int IDPlan, boolean estado){

        boolean cambioDeEstado;
        if(estado){
            cambioDeEstado=false;
        }else{
            cambioDeEstado=true;
        }
        planTuristicoService.CambiarEstadoPlanTuristico(IDPlan,cambioDeEstado);
        System.out.println("Se cambio el estado del plan");
        SeleccionarTodaLaLista();
        return null;
        }


    public String CambiodeColorPorEstado(boolean estado){

        if(estado){
            return "#198754";
        }else{
            return "#6f42c1";
        }

    }

    public String obtenerPlanTaModificar(int IDPlan){
        ClearBean();
        planTuristico= planTuristicoService.ObtenerPlanTuristicoById(IDPlan);
        tarifaList = planTuristicoService.ObtenerTatifaById(IDPlan);
        DisableTarifa();
        puntoVisitaList =puntoVisitaService.listarPuntos(); //quitar los puntos que ya habia elegido antes

        List<PuntoVisita> listaTemporal = new ArrayList<>();
        List<Plan_Punto> planPuntoList = planTuristicoService.ObtenerPlanPuntoById(IDPlan);

        for (int i=0; i< planPuntoList.size(); i++){
            listaTemporal.add(planPuntoList.get(i).getPuntoVisita());
        }
        puntoVisitaListSelect = listaTemporal;
        System.out.println(tarifaList);
        System.out.println(puntoVisitaListSelect);

        // falta organizal el modificar y hacer la limpieza del bean al hundir el boton modificar;
        return "FormularioDePlanT";
    }


    public String actualizarPlanTuristico(){

            planTuristicoService.ModificarPlanTrusticoYAsociados(tarifaList,planTuristico,puntoVisitaListSelect);
            SeleccionarTodaLaLista();
            ClearBean();
            booleanList.clear();
            return "InterfaPlanTuristico2";
    }


    public void DisableTarifa(){

        if(planTuristico.getId_Planturistico() != 0){

            for (int i = 0; i<3; i++){

                if(tarifaList.size()>i){
                    booleanList.add(true);
                }else{
                    booleanList.add(false);
                }
            }
        }
    }



    public boolean Disable(){
        if(tarifaList.size() == 3){
            return true;
        }else{
            return false;
        }
    }

    public int getTotalPages() {
        int totalItems = planTuristicoService.cantPlanTuristico();
        return (int) Math.ceil((double) totalItems / pageSize);
    }

    public void nextPage() {
        planTuristicoList.clear();
        if (currentPage < getTotalPages()) {
            updateSize+=pageSize;
            currentPage++;
            planTuristicoList = planTuristicoService.listaPlanesPaginacion(pageSize, updateSize);
        }
    }

    public void previousPage() {

        planTuristicoList.clear();
        if (currentPage > 1) {
            updateSize-=pageSize;
            currentPage--;
            planTuristicoList = planTuristicoService.listaPlanesPaginacion(pageSize, updateSize);
        }

    }

    public boolean isPreviousPageRendered() {
        System.out.println(getTotalPages());
        System.out.println(currentPage);
        return currentPage > 1;
    }


    public boolean isNextPageRendered() {
        System.out.println(getTotalPages());
        System.out.println(currentPage);
        return currentPage < getTotalPages();
    }

    public boolean DisableCampo() {
        if (planTuristico.getId_Planturistico() == 0){
            return false;  // para modificar y crear
        } else {
            return true; //
        }
    }
    public String IraCrearPlanT(){
        ClearBean();
        System.out.println(planTuristico);
        return "FormularioDePlanT";
    }
    public String RegresarAlaListadePlanes(){
        ClearBean();
        return "InterfaPlanTuristico2";
    }

    //Getters Setters


    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public int getUpdateSize() {
        return updateSize;
    }

    public void setUpdateSize(int updateSize) {
        this.updateSize = updateSize;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public Tarifa getTarifa() {
        return tarifa;
    }

    public void setTarifa(Tarifa tarifa) {
        this.tarifa = tarifa;
    }

    public PlanTuristico getPlanTuristico() {
        return planTuristico;
    }

    public void setPlanTuristico(PlanTuristico planTuristico) {
        this.planTuristico = planTuristico;
    }

    public List<PlanTuristico> getPlanTuristicoList() {
        return planTuristicoList;
    }

    public void setPlanTuristicoList(List<PlanTuristico> planTuristicoList) {
        this.planTuristicoList = planTuristicoList;
    }

    public List<PuntoVisita> getPuntoVisitaList() {
        return puntoVisitaList;
    }

    public void setPuntoVisitaList(List<PuntoVisita> puntoVisitaList) {
        this.puntoVisitaList = puntoVisitaList;
    }

    public List<PuntoVisita> getPuntoVisitaListSelect() {
        return puntoVisitaListSelect;
    }

    public void setPuntoVisitaListSelect(List<PuntoVisita> puntoVisitaListSelect) {
        this.puntoVisitaListSelect = puntoVisitaListSelect;
    }

    public List<Tarifa> getTarifaList() {
        return tarifaList;
    }

    public void setTarifaList(List<Tarifa> tarifaList) {
        this.tarifaList = tarifaList;
    }

    public boolean isAlerta() {
        return alerta;
    }

    public void setAlerta(boolean alerta) {
        this.alerta = alerta;
    }

    public List<Boolean> getBooleanList() {
        return booleanList;
    }

    public void setBooleanList(List<Boolean> booleanList) {
        this.booleanList = booleanList;
    }
}
