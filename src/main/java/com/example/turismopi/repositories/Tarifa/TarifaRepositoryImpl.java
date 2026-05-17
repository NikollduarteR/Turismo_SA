package com.example.turismopi.repositories.Tarifa;

import com.example.turismopi.models.Tarifa;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.PlanTuristicoServicios.PlanTuristicoService;
import com.example.turismopi.servicios.PlanTuristicoServicios.PlanTuristicoServiceImpl;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarifaRepositoryImpl implements TarifaRepository{



    public int cantTarifas() {
        int cant = 0;
        try (Connection conn = ConnetionDatabase.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM tarifa");
            if (rs.next()) {
                cant = rs.getInt("total"); // Usando el alias "total"
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cant;
    }

    public List<Tarifa> ListadeTarifas(int pageSize, int pageNumber) {

        PlanTuristicoService planTuristicoService = new PlanTuristicoServiceImpl();
        List<Tarifa> tarifaList = new ArrayList<>();

        String query = "SELECT * FROM tarifa ORDER BY id_plan,temporada LIMIT ? OFFSET ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {
            st.setInt(1, pageSize);
            st.setInt(2, pageNumber);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {

                Tarifa tarifa = new Tarifa();
                tarifa.setId_plan(planTuristicoService.ObtenerPlanTuristicoById(rs.getInt("Id_plan")));
                tarifa.setId_temporada(rs.getString("temporada"));
                tarifa.setCosto(rs.getFloat("costos"));
                tarifa.setFecha_inicio(rs.getDate("fecha_inicio"));
                tarifa.setFecha_fin(rs.getDate("fecha_fin"));
                tarifa.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                tarifa.setFecha_creacion(rs.getDate("fecha_creacion"));
                tarifa.setEstado(rs.getBoolean("estado"));

                tarifaList.add(tarifa);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tarifaList;
    }


    public void CambiarEstadoDeLaTarifa(int IDPlan, boolean cambioDeEstado,String temporada) {

        System.out.println(IDPlan+" id del plan turistico");

        String deleteVendedor = "UPDATE tarifa SET estado=? WHERE id_plan = ? AND temporada = ?";
        Connection conn = null;
        PreparedStatement PlanStmt = null;

        try {
            conn = ConnetionDatabase.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción

            // Cambiar estado
            PlanStmt = conn.prepareStatement(deleteVendedor);
            PlanStmt.setBoolean(1, cambioDeEstado);
            PlanStmt.setInt(2, IDPlan);
            PlanStmt.setString(3, temporada);
            PlanStmt.executeUpdate();
            conn.commit();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
