package com.example.turismopi.controller.Tarifa;


import com.example.turismopi.models.Tarifa;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.TarifaServicios.TarifaService;
import com.example.turismopi.servicios.TarifaServicios.TarifaServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;


@Named("tarifaBean")
@SessionScoped
public class TarifaBean implements Serializable {


    private int currentPage = 1;
    private int updateSize = 0;
    private int pageSize = 12; // Cantidad de registros por página
    private List<Tarifa> tarifaList;
    private TarifaService tarifaService;
    private Tarifa tarifa;



    public TarifaBean() {
        tarifaService = new TarifaServiceImpl();
        tarifaList = tarifaService.ListadeTarifas(pageSize, updateSize);
        setTarifa(new Tarifa());
    }

    public void SeleccionarTodaLaLista(){
        tarifaList.clear();
        tarifaList = tarifaService.ListadeTarifas(pageSize, updateSize);
    }



    public String CambiarEstadoTarifa(int IDPlan, boolean estado, String temporada) {

        boolean cambioDeEstado;
        if(estado){
            cambioDeEstado=false;
        }else{
            cambioDeEstado=true;
        }
        System.out.println(IDPlan+" "+ estado +" "+ temporada);
        tarifaService.CambiarEstadoDeLaTarifa(IDPlan,cambioDeEstado,temporada);
        System.out.println("Se cambio el estado de la tarifa");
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

    public int getTotalPages() {
        int totalItems = tarifaService.cantTarifas();
        return (int) Math.ceil((double) totalItems / pageSize);
    }

    public void nextPage() {
        tarifaList.clear();
        if (currentPage < getTotalPages()) {
            updateSize+=pageSize;
            //getVendedoresPaginados();
            currentPage++;
            tarifaList = tarifaService.ListadeTarifas(pageSize, updateSize);
        }
    }

    public void previousPage() {

        tarifaList.clear();
        if (currentPage > 1) {
            updateSize-=pageSize;
            currentPage--;
            tarifaList = tarifaService.ListadeTarifas(pageSize, updateSize);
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





    //GETTERES SETTERS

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

    public List<Tarifa> getTarifaList() {
        return tarifaList;
    }

    public void setTarifaList(List<Tarifa> tarifaList) {
        this.tarifaList = tarifaList;
    }

    public Tarifa getTarifa() {
        return tarifa;
    }

    public void setTarifa(Tarifa tarifa) {
        this.tarifa = tarifa;
    }
}
