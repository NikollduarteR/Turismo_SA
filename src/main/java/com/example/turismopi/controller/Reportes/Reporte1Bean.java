package com.example.turismopi.controller.Reportes;

import com.example.turismopi.models.Reportes;
import com.example.turismopi.servicios.Reportes.ReportesService;
import com.example.turismopi.servicios.Reportes.ReportesServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;


@Named("Reporte1Bean")
@ViewScoped

public class Reporte1Bean implements Serializable{

    private List<Reportes> reportesListCompras;

    private ReportesService reportesService;
    int ValorMes;

    public Reporte1Bean(){
        reportesService = new ReportesServiceImpl();
        ValorMes= 11;
        reportesListCompras = reportesService.ListaDeDatosNumerodeCompras(ValorMes);
    }

    public List<Reportes> RecargarReporteCompras(){
        reportesListCompras.clear();
        reportesListCompras = reportesService.ListaDeDatosNumerodeCompras(ValorMes);
        return null;
    }


    public int getValorMes() {
        return ValorMes;
    }

    public void setValorMes(int valorMes) {
        ValorMes = valorMes;
    }

    public List<Reportes> getReportesListCompras() {
        return reportesListCompras;
    }

    public void setReportesListCompras(List<Reportes> reportesListCompras) {
        this.reportesListCompras = reportesListCompras;
    }

}
