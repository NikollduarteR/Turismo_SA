package com.example.turismopi.repositories.Reportes;

import com.example.turismopi.models.Reportes;

import java.util.List;

public interface ReportesRepository {

     List<Reportes> ListaDeDatosNumerodeCompras(int mes);
     List<Reportes> ListPlanesMasVendidosxMes(int mes);

     List<Reportes> ListDeNumeroDeVentasDeUnVendedor(String cedula);

     List<Reportes> NumeroDeActividadesAsociadasConPlanes(int IDPlan);

    }
