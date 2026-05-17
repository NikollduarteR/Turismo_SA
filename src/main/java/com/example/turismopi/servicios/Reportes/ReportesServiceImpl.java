package com.example.turismopi.servicios.Reportes;

import com.example.turismopi.models.Reportes;
import com.example.turismopi.repositories.Reportes.ReportesRepository;
import com.example.turismopi.repositories.Reportes.ReportesRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

public class ReportesServiceImpl implements ReportesService {


    private ReportesRepository reportesRepository;

    public ReportesServiceImpl(){
        reportesRepository = new ReportesRepositoryImpl();
    }

    @Override
    // reporte 1
    public List<Reportes> ListaDeDatosNumerodeCompras(int mes) {
        List<Reportes> listaTemporal;
        List<Reportes> reportesListCompras = new ArrayList<>();

        int numero = 1;
        listaTemporal = reportesRepository.ListaDeDatosNumerodeCompras(mes);

        if(!listaTemporal.isEmpty()){

            for (int i = 0; i < 3; i++) {
                Reportes reportes;
                reportes = listaTemporal.get(i);
                reportes.setTop(numero);
                reportesListCompras.add(reportes);
                numero ++;
            }
        }
        return reportesListCompras;
    }

    // reporte 2
    @Override
    public List<Reportes> ListPlanesMasVendidosxMes(int mes) {
        List<Reportes> listaTemporal;
        List<Reportes> reportes2List = new ArrayList<>();

        int numero = 1;
        listaTemporal = reportesRepository.ListPlanesMasVendidosxMes(mes);

        if(!listaTemporal.isEmpty()){

            for (int i = 0; i < 3; i++) {
                Reportes reportes;
                reportes = listaTemporal.get(i);
                reportes.setTop(numero);
                reportes2List.add(reportes);
                numero ++;
            }
            System.out.println(reportes2List);
        }
        return reportes2List;
    }

    @Override
    public List<Reportes> ListDeNumeroDeVentasDeUnVendedor(String cedula) {
        return reportesRepository.ListDeNumeroDeVentasDeUnVendedor(cedula);
    }

    @Override
    public List<Reportes> NumeroDeActividadesAsociadasConPlanes(int IDPlan) {
        return reportesRepository.NumeroDeActividadesAsociadasConPlanes(IDPlan);
    }
}
