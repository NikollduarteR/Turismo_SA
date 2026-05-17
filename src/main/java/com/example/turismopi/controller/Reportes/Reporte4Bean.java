package com.example.turismopi.controller.Reportes;

import com.example.turismopi.models.Reportes;
import com.example.turismopi.servicios.Reportes.ReportesService;
import com.example.turismopi.servicios.Reportes.ReportesServiceImpl;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Named("Reporte4Bean")
@ViewScoped

public class Reporte4Bean implements Serializable {

    private List<Reportes> reportesListdePuntosAsociados;

    private ReportesService reportesService;

    int IDPlan;

    public Reporte4Bean(){
        reportesService = new ReportesServiceImpl();
        IDPlan = 0;
        reportesListdePuntosAsociados= reportesService.NumeroDeActividadesAsociadasConPlanes(IDPlan);
    }
    public List<Reportes> RecargarReporte(){
        reportesListdePuntosAsociados.clear();
        reportesListdePuntosAsociados = reportesService.NumeroDeActividadesAsociadasConPlanes(IDPlan);
        return null;
    }
    public List<Reportes> getReportesListdePuntosAsociados() {
        return reportesListdePuntosAsociados;
    }

    public void setReportesListdePuntosAsociados(List<Reportes> reportesListdePuntosAsociados) {
        this.reportesListdePuntosAsociados = reportesListdePuntosAsociados;
    }

    public int getIDPlan() {
        return IDPlan;
    }

    public void setIDPlan(int IDPlan) {
        this.IDPlan = IDPlan;
    }
}
