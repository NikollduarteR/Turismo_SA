package com.example.turismopi.repositories.puntovisita;

import com.example.turismopi.models.PlanTuristico;
import com.example.turismopi.models.PuntoVisita;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.Ciudad.CiudadService;
import com.example.turismopi.servicios.Ciudad.CiudadServiceImpl;
import com.example.turismopi.servicios.Departamento.DepartamentoService;
import com.example.turismopi.servicios.Departamento.DepartamentoServiceImpl;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class PuntoRepositoryImpl implements PuntoRepository{


    DepartamentoService departamentoService = new DepartamentoServiceImpl();
    CiudadService ciudadService = new CiudadServiceImpl();


    public List<PuntoVisita> listarPuntos() { // se llama en plan turistico est metodo

        List<PuntoVisita> puntoVisitaList = new ArrayList<>();
        try (Connection conn = ConnetionDatabase.getConnection()) {

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM puntovisita ORDER BY id_actividad");
            while (rs.next()) {

                PuntoVisita punto = new PuntoVisita();
                punto.setId_actividad(rs.getInt("id_actividad"));
                punto.setNombre_actividad(rs.getString("nom_actividad"));
                punto.setDescripcion(rs.getString("descripcion"));
                punto.setEstado(rs.getBoolean("estado"));
                punto.setDepartamento(departamentoService.getDepaById(rs.getInt("id_departamento")));
                punto.setCiudad(ciudadService.getCiudadById(rs.getInt("id_ciudad")));
                punto.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                punto.setFecha_creacion(rs.getDate("fecha_creacion"));

                puntoVisitaList.add(punto);
            }
            st.close();
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return puntoVisitaList;
    }

    public void CambiarEstadoDelPuntoDeVisita(int IDpunto, boolean cambioDeEstado) {


        String cambioEstado = "UPDATE puntovisita SET estado=? WHERE id_actividad = ?";
        Connection conn = null;
        PreparedStatement PlanStmt = null;

        try {
            conn = ConnetionDatabase.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción

            // Cambiar estado
            PlanStmt = conn.prepareStatement(cambioEstado);
            PlanStmt.setBoolean(1, cambioDeEstado);
            PlanStmt.setInt(2, IDpunto);
            PlanStmt.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public int cantPuntoDeVisita() {
        int cant = 0;
        try (Connection conn = ConnetionDatabase.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM puntovisita");
            if (rs.next()) {
                cant = rs.getInt("total"); // Usando el alias "total"
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cant;
    }

    public List<PuntoVisita> listarPuntos(int pageSize, int pageNumber) { // listado de paginacion

        List<PuntoVisita> puntoVisitaList = new ArrayList<>();
        String query = "SELECT * FROM puntovisita ORDER BY id_actividad LIMIT ? OFFSET ?";
        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, pageSize);
            st.setInt(2, pageNumber);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {


                PuntoVisita punto = new PuntoVisita();
                punto.setId_actividad(rs.getInt("id_actividad"));
                punto.setNombre_actividad(rs.getString("nom_actividad"));
                punto.setDescripcion(rs.getString("descripcion"));
                punto.setEstado(rs.getBoolean("estado"));
                punto.setDepartamento(departamentoService.getDepaById(rs.getInt("id_departamento")));
                punto.setCiudad(ciudadService.getCiudadById(rs.getInt("id_ciudad")));
                punto.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                punto.setFecha_creacion(rs.getDate("fecha_creacion"));

                puntoVisitaList.add(punto);

            }
            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return puntoVisitaList;
    }

    public void crearPunto(PuntoVisita punto){

        java.util.Date fechaActual = Calendar.getInstance().getTime();


        String query = "INSERT INTO puntovisita (nom_actividad, descripcion, Id_departamento, Id_ciudad, fecha_modificacion) values (?,?,?,?,?)";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, punto.getNombre_actividad());
            stmt.setString(2, punto.getDescripcion());
            stmt.setInt(3, punto.getDepartamento().getId_departamento());
            stmt.setInt(4, punto.getCiudad().getId_ciudad());
            stmt.setTimestamp(5, new Timestamp(fechaActual.getTime()));

            stmt.executeUpdate();

            // Obtiene el ID generado para el nuevo punto turístico ya que id punto de visita es serial
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) { //generatedkey ayuda a generar automaticamente el ID
                if (generatedKeys.next()) {
                    int nuevoId = generatedKeys.getInt(1);
                    punto.setId_actividad(nuevoId);
                } else {
                    throw new SQLException("Fallo al obtener el ID del nuevo punto turístico.");
                }
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }


    public void savePuntoDeVisita(PuntoVisita puntoVisita) {

    }

    public void updatePuntoVisita(PuntoVisita puntoVisita) {  //se debe modificar para dejar activar nuevamente el estado

        java.util.Date fechaActual = Calendar.getInstance().getTime();


        String query = "UPDATE puntovisita SET nom_actividad = ?, descripcion = ?, Id_departamento = ?,Id_ciudad = ?, fecha_modificacion= ? WHERE id_actividad = ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, puntoVisita.getNombre_actividad());
            stmt.setString(2, puntoVisita.getDescripcion());
            stmt.setInt(3, puntoVisita.getDepartamento().getId_departamento());
            stmt.setInt(4, puntoVisita.getCiudad().getId_ciudad());
            stmt.setTimestamp(5, new Timestamp(fechaActual.getTime()));

            stmt.setInt(6, puntoVisita.getId_actividad());


            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }







    public PuntoVisita ObtenerPuntoVisitaoById(int IDPunto){ // este metodo es llamado en plan turistico para saber las relaciones que tiene el plan turistico con los punntos de visita

        PuntoVisita punto = new PuntoVisita();

        String query = "SELECT * FROM puntovisita as u WHERE u.id_actividad= ?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1,IDPunto);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){

                    punto.setId_actividad(rs.getInt("id_actividad"));
                    punto.setNombre_actividad(rs.getString("nom_actividad"));
                    punto.setDescripcion(rs.getString("descripcion"));
                    punto.setEstado(rs.getBoolean("estado"));
                    punto.setDepartamento(departamentoService.getDepaById(rs.getInt("id_departamento")));
                    punto.setCiudad(ciudadService.getCiudadById(rs.getInt("id_ciudad")));
                    punto.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                    punto.setFecha_creacion(rs.getDate("fecha_creacion"));

                }

            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return punto;

    }



}

