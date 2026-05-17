package com.example.turismopi.repositories.Venta;

import com.example.turismopi.models.Venta;
import com.example.turismopi.repositories.planturistico.PlanRepository;
import com.example.turismopi.repositories.planturistico.PlanRepositoryImpl;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaRepositoryImpl implements VentaRepository{


    public List<Venta> ObtenerTodaLaEspecificacionDelPlan() {

        PlanRepository  planRepository = new PlanRepositoryImpl();
        List<Venta> ventaList = new ArrayList<>();

        try (Connection conn = ConnetionDatabase.getConnection()) {


            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM planpunto");

            while (rs.next()) {

                Venta venta = new Venta();

                venta.setPlanTuristico(planRepository.ObtenerPlanTuristicoById(rs.getInt("id_plan")));
                venta.setListaDelaTarifas(planRepository.ObtenerTatifaById(rs.getInt("id_plan")));
                venta.setListaDePuntosDeVisitasAsociado(planRepository.ListaDePuntosXID(rs.getInt("id_actividad")));

                ventaList.add(venta);


            }
            st.close();
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ventaList;
    }


}
