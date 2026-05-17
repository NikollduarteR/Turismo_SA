package com.example.turismopi.controller.Reportes;

import com.example.turismopi.models.Reportes;
import com.example.turismopi.servicios.Reportes.ReportesService;
import com.example.turismopi.servicios.Reportes.ReportesServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;


@Named("Reporte3Bean")
@ViewScoped

public class Reporte3Bean implements Serializable {


    private List<Reportes> reportesListVentasxVendedor;

    private ReportesService reportesService;

    private String cedula;

    public Reporte3Bean(){
        reportesService = new ReportesServiceImpl();
        cedula = "98665";
        reportesListVentasxVendedor = reportesService.ListDeNumeroDeVentasDeUnVendedor(cedula);
    }

    public List<Reportes> RecargarReporteDeVentasxVendedor(){
        reportesListVentasxVendedor.clear();
        reportesListVentasxVendedor = reportesService.ListDeNumeroDeVentasDeUnVendedor(cedula);
        System.out.println(reportesListVentasxVendedor);
        return null;
    }

    public List<Reportes> getReportesListVentasxVendedor() {
        return reportesListVentasxVendedor;
    }

    public void setReportesListVentasxVendedor(List<Reportes> reportesListVentasxVendedor) {
        this.reportesListVentasxVendedor = reportesListVentasxVendedor;
    }


    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
}
