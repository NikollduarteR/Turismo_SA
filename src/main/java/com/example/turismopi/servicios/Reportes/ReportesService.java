package com.example.turismopi.servicios.Reportes;

import com.example.turismopi.models.Reportes;

import java.util.List;

public interface ReportesService {

    List<Reportes> ListaDeDatosNumerodeCompras(int mes);

     List<Reportes> ListPlanesMasVendidosxMes(int mes);

    List<Reportes> ListDeNumeroDeVentasDeUnVendedor(String cedula);
    List<Reportes> NumeroDeActividadesAsociadasConPlanes(int IDPlan);


}
