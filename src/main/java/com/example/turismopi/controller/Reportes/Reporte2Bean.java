package com.example.turismopi.controller.Reportes;

import com.example.turismopi.models.PuntoVisita;
import com.example.turismopi.models.Reportes;
import com.example.turismopi.servicios.Reportes.ReportesService;
import com.example.turismopi.servicios.Reportes.ReportesServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Named("Reporte2Bean")
@ViewScoped

public class Reporte2Bean implements Serializable{

    private List<Reportes> reportes2List;

    private ReportesService reportesService;
    int ValorMes;

    public Reporte2Bean(){
        reportesService = new ReportesServiceImpl();
        ValorMes= 11;
        reportes2List = reportesService.ListPlanesMasVendidosxMes(ValorMes);
    }

    public List<Reportes> RecargarReporte(){
        reportes2List.clear();
        reportes2List = reportesService.ListPlanesMasVendidosxMes(ValorMes);
        return null;
    }






    public List<Reportes> getReportes2List() {
        return reportes2List;
    }

    public void setReportes2List(List<Reportes> reportes2List) {
        this.reportes2List = reportes2List;
    }

    public int getValorMes() {
        return ValorMes;
    }

    public void setValorMes(int valorMes) {
        ValorMes = valorMes;
    }


}

