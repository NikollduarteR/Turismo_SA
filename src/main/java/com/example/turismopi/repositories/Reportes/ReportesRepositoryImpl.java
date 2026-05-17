package com.example.turismopi.repositories.Reportes;


import com.example.turismopi.models.Reportes;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportesRepositoryImpl implements ReportesRepository{


    /*select pv.nom_actividad, COUNT(*) as cantidad_compras
    from compra as c
    join detalleCompra  as dc ON c.Id_compra = dc.Id_compra
    join planPunto as pp ON dc.Id_plan = pp.Id_plan
    join puntoVisita  as pv ON pp.Id_actividad = pv.Id_actividad
    where EXTRACT(MONTH FROM c.fecha_creacion) = 11
    GROUP BY pv.nom_actividad
    ORDER BY cantidad_compras DESC;*/

   /* AND EXTRACT(YEAR FROM c.fecha_creacion) = ?*/

    public List<Reportes> ListaDeDatosNumerodeCompras(int mes) {
        List<Reportes> ReportesLisst = new ArrayList<>();

        String query = "select pv.nom_actividad as nombre, COUNT(*) as cantidadCompras from compra as c join detalleCompra  as dc ON c.Id_compra = dc.Id_compra join planPunto as pp ON dc.Id_plan = pp.Id_plan " +
                "join puntoVisita  as pv ON pp.Id_actividad = pv.Id_actividad where EXTRACT(MONTH FROM c.fecha_creacion) = ? " +
                "GROUP BY pv.nom_actividad " +
                "ORDER BY cantidadCompras DESC;";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, mes);
          //  st.setInt(2, year);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Reportes reportes = new Reportes();
                reportes.setNombreActividad(rs.getString("nombre"));
                reportes.setNumeroDeCompras(rs.getInt("cantidadCompras"));

                ReportesLisst.add(reportes);


            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ReportesLisst;
    }

    public List<Reportes> ListPlanesMasVendidosxMes(int mes) {
        List<Reportes> ReportesLisst = new ArrayList<>();

        String query = "select pt.titulo as tituloPlan, COUNT(*) as ventas " +
                "from compra as c " +
                "join detalleCompra as dc on c.Id_compra = dc.Id_compra " +
                "join planTuristico pt on dc.Id_plan = pt.Id_PlanTuristico " +
                "where EXTRACT(MONTH FROM c.fecha_creacion) = ? " +
                "GROUP BY pt.id_planturistico " +
                "ORDER BY ventas DESC";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, mes);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {

                Reportes reportes = new Reportes();

                reportes.setNombrePlan(rs.getString("tituloPlan"));
                reportes.setVentas(rs.getInt("ventas"));

                ReportesLisst.add(reportes);


            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ReportesLisst;
    }



    public List<Reportes> ListDeNumeroDeVentasDeUnVendedor(String cedula) {

        List<Reportes> ReportesLisst = new ArrayList<>();

        String query = "select v.nombre as nombre_vendedor,v.cedula as cedulaVendedor, COUNT(*) as ventas " +
                "from vendedor as v " +
                "join compra as c on v.Cedula = c.Id_Vendedor " +
                "where v.Cedula = ? " +
                "GROUP BY v.nombre,v.cedula";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setString(1, cedula);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {

                Reportes reportes = new Reportes();

                reportes.setVentasVendedor(rs.getInt("ventas"));
                reportes.setCedulaVendedor(rs.getString("cedulaVendedor"));
                reportes.setNombreVendedor(rs.getString("nombre_vendedor"));

                ReportesLisst.add(reportes);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ReportesLisst;
    }


    public List<Reportes> NumeroDeActividadesAsociadasConPlanes(int IDPlan) {

        List<Reportes> ReportesLisst = new ArrayList<>();

        String query = "select pt.id_planturistico as idPlna, pt.titulo as nombrePlan, Count(*) as Asociados " +
                "    from planturistico as pt " +
                "    join planpunto as pp on pp.id_plan = pt.id_planturistico " +
                "    join puntovisita as pv on pv.id_actividad = pp.id_actividad " +
                "    where pt.id_planturistico = ? " +
                "    GROUP BY  pt.id_planturistico, pt.titulo";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, IDPlan);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {

                Reportes reportes = new Reportes();

                reportes.setPlanNombre(rs.getString("nombrePlan"));
                reportes.setIdPlan(rs.getInt("idPlna"));
                reportes.setAsociados(rs.getInt("Asociados"));

                ReportesLisst.add(reportes);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ReportesLisst;
    }



}
