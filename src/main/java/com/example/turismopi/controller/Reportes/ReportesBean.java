package com.example.turismopi.controller.Reportes;

import com.example.turismopi.models.Reportes;
import com.example.turismopi.repositories.Reportes.ReportesRepositoryImpl;
import com.example.turismopi.servicios.Reportes.ReportesService;
import com.example.turismopi.servicios.Reportes.ReportesServiceImpl;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.pie.PieChartDataSet;
import org.primefaces.model.charts.pie.PieChartModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("reportesBean")
@RequestScoped
public class ReportesBean implements Serializable {
    private PieChartModel pieModel;

    private List<Reportes> ReportesLisst;

    private ReportesService reportesService;

    private int mes;

    public ReportesBean(){
        reportesService = new ReportesServiceImpl();
        ReportesLisst = new ArrayList<>();
        mes = 11;
        CargarListado();
    }

    @PostConstruct
    public void init() {
        createPieModel();
    }


    private void createPieModel() {
        pieModel = new PieChartModel();
        ChartData data = new ChartData();
        PieChartDataSet dataSet = new PieChartDataSet();
        List<Number> values = new ArrayList<>();
        values.add(ReportesLisst.get(0).getNumeroDeCompras());
        values.add(ReportesLisst.get(1).getNumeroDeCompras());
        values.add(ReportesLisst.get(2).getNumeroDeCompras());
        dataSet.setData(values);

        List<String> bgColors = new ArrayList<>();
        bgColors.add("rgb(255, 99, 132)");
        bgColors.add("rgb(54, 162, 235)");
        bgColors.add("rgb(255, 205, 86)");
        dataSet.setBackgroundColor(bgColors);

        data.addChartDataSet(dataSet);
        List<String> labels = new ArrayList<>();
        labels.add(ReportesLisst.get(0).getNombreActividad());
        labels.add(ReportesLisst.get(1).getNombreActividad());
        labels.add(ReportesLisst.get(2).getNombreActividad());
        data.setLabels(labels);

        pieModel.setData(data);
    }

    public void CargarListado(){
        //ReportesLisst.clear();
       // ReportesLisst = reportesService.ListaDeDatosNumerodeCompras(mes);
        ReportesLisst = new ReportesRepositoryImpl().ListaDeDatosNumerodeCompras(mes);
      /*  System.out.println(ReportesLisst);
        System.out.println(mes);
*/
    }

    public PieChartModel getPieModel() {
        return pieModel;
    }

    public void setPieModel(PieChartModel pieModel) {
        this.pieModel = pieModel;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

}

