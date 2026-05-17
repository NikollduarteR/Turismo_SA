package com.example.turismopi.repositories.planturistico;

import com.example.turismopi.models.*;
import com.example.turismopi.servicios.Ciudad.CiudadService;
import com.example.turismopi.servicios.Ciudad.CiudadServiceImpl;
import com.example.turismopi.servicios.Departamento.DepartamentoService;
import com.example.turismopi.servicios.Departamento.DepartamentoServiceImpl;
import com.example.turismopi.servicios.PuntoVisitaServicios.PuntoVisitaService;
import com.example.turismopi.servicios.PuntoVisitaServicios.PuntoVisitaServiceImpl;
import com.example.turismopi.servicios.VendedorServicios.VendedorService;
import com.example.turismopi.servicios.VendedorServicios.VendedorServiceImpl;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

public class PlanRepositoryImpl implements PlanRepository{



   /* @Override*/
   /* public List<PlanTuristico> listarPlanesTuristicos() {

        List<PlanTuristico> planTuristicoList = new ArrayList<>();
        try (Connection conn = ConnetionDatabase.getConnection()) {

          //  VendedorService vendedorService= new VendedorServiceImpl();

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM planTuristico");
            while (rs.next()) {

                PlanTuristico planTuristico = new PlanTuristico();
                planTuristico.setId_Planturistico(rs.getInt("Id_PlanTuristico"));
                planTuristico.setTitulo(rs.getString("titulo"));
                planTuristico.setDescripcion(rs.getString("descripcion"));
                planTuristico.setCantidadDias(rs.getInt("cant_dias"));
                planTuristico.setAlimentacion(rs.getString("alimentacion"));
                planTuristico.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                planTuristico.setFecha_creacion(rs.getDate("fecha_creacion"));
                planTuristico.setEstado(rs.getBoolean("estado"));

                planTuristicoList.add(planTuristico);


            }
            st.close();
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return planTuristicoList;
    }*/

    public int cantPlanTuristico() {
        int cant = 0;
        try (Connection conn = ConnetionDatabase.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM planTuristico");
            if (rs.next()) {
                cant = rs.getInt("total"); // Usando el alias "total"
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cant;
    }

    public List<PlanTuristico> listaPlanesPaginacion(int pageSize, int pageNumber) { // listado de paginacion

        List<PlanTuristico> planTuristicoList = new ArrayList<>();
        String query = "SELECT * FROM planTuristico ORDER BY Id_PlanTuristico LIMIT ? OFFSET ?";
        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, pageSize);
            st.setInt(2, pageNumber);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                PlanTuristico planTuristico = new PlanTuristico();
                planTuristico.setId_Planturistico(rs.getInt("Id_PlanTuristico"));
                planTuristico.setTitulo(rs.getString("titulo"));
                planTuristico.setDescripcion(rs.getString("descripcion"));
                planTuristico.setCantidadDias(rs.getInt("cant_dias"));
                planTuristico.setAlimentacion(rs.getString("alimentacion"));
                planTuristico.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                planTuristico.setFecha_creacion(rs.getDate("fecha_creacion"));
                planTuristico.setEstado(rs.getBoolean("estado"));

                planTuristicoList.add(planTuristico);

            }
            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return planTuristicoList;
    }

   /* public PlanTuristico InsertarPlanturistico(PlanTuristico planTuristico){ // este no esta en uso

        java.util.Date fechaActual = Calendar.getInstance().getTime();




        String query = "INSERT INTO planTuristico (titulo, descripcion, cant_dias, alimentacion, fecha_modificacion) values (?,?,?,?,?) RETURNING id_planturistico";


        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {


            stmt.setString(1, planTuristico.getTitulo());
            stmt.setString(2, planTuristico.getDescripcion());
            stmt.setInt(3, planTuristico.getCantidadDias());
            stmt.setString(4, planTuristico.getAlimentacion());
            stmt.setTimestamp(5, new Timestamp(fechaActual.getTime()));

            //planTuristico.setId_Planturistico(rs.getInt("Id_PlanTuristico"));

            stmt.executeUpdate();

            ResultSet rsKeys = stmt.getGeneratedKeys();
            if (rsKeys.next()) {
                planTuristico.setId_Planturistico( rsKeys.getInt(1));
            }

            System.out.println(planTuristico);


        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return planTuristico;
    }
*/

    public PlanTuristico insertarDatos(PlanTuristico planTuristico) { // metodo que guarda el plan turistico y obtiene su llave primaria para enviarla como fk en la tarifa y el plan-punto

        //con esta query de sql que  abajo esta comentada se hace directamente el proceso en la base de datos
       // String query = "INSERT INTO planTuristico (titulo, descripcion, cant_dias, alimentacion, fecha_modificacion) values (?,?,?,?,?) RETURNING id_planturistico";


        java.util.Date fechaActual = Calendar.getInstance().getTime();

        Connection conn = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {

            // Realizar la inserción
            conn = ConnetionDatabase.getConnection();

            String sql = "INSERT INTO planTuristico (titulo, descripcion, cant_dias, alimentacion, fecha_modificacion,urlImagen) values (?,?,?,?,?,?)";
            preparedStatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, planTuristico.getTitulo());
            preparedStatement.setString(2, planTuristico.getDescripcion());
            preparedStatement.setInt(3, planTuristico.getCantidadDias());
            preparedStatement.setString(4, planTuristico.getAlimentacion());
            preparedStatement.setTimestamp(5, new Timestamp(fechaActual.getTime()));
            preparedStatement.setString(6, planTuristico.getUrlImagen());

            int filasAfectadas = preparedStatement.executeUpdate();

            // Verificar si la inserción fue exitosa
            if (filasAfectadas > 0) {
                // Obtener el valor serial generado
                resultSet = preparedStatement.getGeneratedKeys();

                if (resultSet.next()) {
                    int valorSerial = resultSet.getInt(1);
                    // Hacer algo con el valorSerial, por ejemplo, almacenarlo en una propiedad de tu bean
                    planTuristico.setId_Planturistico(valorSerial);
                }
            }
            System.out.println(planTuristico);


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace(); // O manejo adecuado de la excepción
            }
        }
        return planTuristico;
    }


    public void savePlanturistico(PlanTuristico planTuristico, List<Tarifa> listaDeTarifas, List<PuntoVisita> ListaPuntosVisitas) {   // este metodo hace toda la inserccion de un plan turistico con sus tarifas y puntos asociados


        PlanTuristico planTuristicoInsertado;


            // Insertar plan turistico

        planTuristicoInsertado = insertarDatos(planTuristico);


            // Insertar Tarifa

            for (int i = 0; i < listaDeTarifas.size() ; i++) {
                saveTarifa(listaDeTarifas.get(i),planTuristicoInsertado);
                System.out.println(listaDeTarifas);

            }

            // Insertar PLan Punto

            for (int i = 0; i < ListaPuntosVisitas.size() ; i++) {

                saveRelacionPlanPuntoVisita( planTuristicoInsertado,ListaPuntosVisitas.get(i));
                System.out.println(ListaPuntosVisitas);

            }


    }

    public void saveRelacionPlanPuntoVisita(PlanTuristico planTuristico, PuntoVisita puntoVisita){


        String query = "INSERT INTO planPunto (Id_actividad,Id_plan) values (?,?)";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, puntoVisita.getId_actividad());
            stmt.setInt(2, planTuristico.getId_Planturistico() );

            stmt.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }
    public void saveTarifa(Tarifa tarifa, PlanTuristico planTuristico){

        java.util.Date fechaActual = Calendar.getInstance().getTime();


        String query = "INSERT INTO tarifa (Id_plan, temporada, costos, fecha_inicio, fecha_fin, fecha_modificacion) values (?,?,?,?,?,?)";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            System.out.println("entro al guardado de tarifa");
            stmt.setInt(1, planTuristico.getId_Planturistico());
            stmt.setString(2, tarifa.getId_temporada());
            stmt.setFloat(3, tarifa.getCosto());
            stmt.setDate(4, new Date(tarifa.getFecha_inicio().getTime()));
            stmt.setDate(5, new Date(tarifa.getFecha_fin().getTime()));
            stmt.setTimestamp(6, new Timestamp(fechaActual.getTime()));

            stmt.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public void CambiarEstadoPlanTuristico(int IDPlan, boolean cambioDeEstado) {

        System.out.println(IDPlan+" id del plan turistico");

        String cambioEstado = "UPDATE planturistico SET estado=? WHERE Id_PlanTuristico = ?";
        Connection conn = null;
        PreparedStatement PlanStmt = null;

        try {
            conn = ConnetionDatabase.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción

            // Cambiar estado
            PlanStmt = conn.prepareStatement(cambioEstado);
            PlanStmt.setBoolean(1, cambioDeEstado);
            PlanStmt.setInt(2, IDPlan);
            PlanStmt.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public PlanTuristico ObtenerPlanTuristicoById(int IDPlan){

        PlanTuristico planTuristico = new PlanTuristico();

        String query = "SELECT * FROM planturistico as u WHERE u.Id_PlanTuristico=?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1,IDPlan);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){

                    planTuristico.setId_Planturistico(rs.getInt("Id_PlanTuristico"));
                    planTuristico.setTitulo(rs.getString("titulo"));
                    planTuristico.setDescripcion(rs.getString("descripcion"));
                    planTuristico.setCantidadDias(rs.getInt("cant_dias"));
                    planTuristico.setAlimentacion(rs.getString("alimentacion"));
                    planTuristico.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                    planTuristico.setFecha_creacion(rs.getDate("fecha_creacion"));
                    planTuristico.setEstado(rs.getBoolean("estado"));
                    planTuristico.setUrlImagen(rs.getString("urlImagen"));
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return planTuristico;

    }

    public List<Tarifa> ObtenerTatifaById(int IDPlan){

        //Tarifa tarifa = new Tarifa();
        List<Tarifa> tarifaList = new ArrayList<>();


        String query = "SELECT * FROM tarifa as u WHERE u.id_plan=?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1,IDPlan);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {

                Tarifa tarifa = new Tarifa();
                tarifa.setId_plan(ObtenerPlanTuristicoById(IDPlan));
                tarifa.setId_temporada(rs.getString("temporada"));
                tarifa.setCosto(rs.getInt("costos"));
                tarifa.setFecha_inicio(rs.getDate("fecha_inicio"));
                tarifa.setFecha_fin(rs.getDate("fecha_fin"));
                tarifa.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                tarifa.setFecha_creacion(rs.getDate("fecha_creacion"));
                tarifa.setEstado(rs.getBoolean("estado"));

                tarifaList.add(tarifa);

            }
            rs.close();

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return tarifaList;
    }





    public List<Plan_Punto> ObtenerPlanPuntoById(int IDPlan){

        PuntoVisitaService puntoVisitaService = new PuntoVisitaServiceImpl();

        List<Plan_Punto> planPuntoList = new ArrayList<>();

        String query = "SELECT * FROM planpunto as u WHERE u.id_plan=?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1,IDPlan);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {

                Plan_Punto planPunto = new Plan_Punto();
                planPunto.setId_PlanPuntoVisita(rs.getInt("Id_planpunto"));
                planPunto.setPlanTuristico(ObtenerPlanTuristicoById(IDPlan));
                planPunto.setPuntoVisita( puntoVisitaService.ObtenerPuntoVisitaoById(rs.getInt("id_actividad"))); // esto es la fuccion que llamo de punto de visita
                planPuntoList.add(planPunto);

            }
            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return planPuntoList;
    }


    //Modificacion del plan turistico tarifa y planpunto


    public void updatePlanturistico(PlanTuristico planTuristico) {  //se debe modificar para dejar activar nuevamente el estado

        java.util.Date fechaActual = Calendar.getInstance().getTime();


        String query = "UPDATE planTuristico SET titulo = ?, descripcion = ?, cant_dias = ?,alimentacion = ?, fecha_modificacion= ?, urlImagen= ? WHERE Id_PlanTuristico = ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, planTuristico.getTitulo());
            stmt.setString(2, planTuristico.getDescripcion());
            stmt.setInt(3, planTuristico.getCantidadDias());
            stmt.setString(4, planTuristico.getAlimentacion());
            stmt.setTimestamp(5, new Timestamp(fechaActual.getTime()));
            stmt.setString(6, planTuristico.getUrlImagen());
            stmt.setInt(7, planTuristico.getId_Planturistico());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void updateTarifa(Tarifa tarifa){

        java.util.Date fechaActual = Calendar.getInstance().getTime();


        String query = "UPDATE tarifa SET costos = ?,fecha_inicio = ?, fecha_fin= ?, fecha_modificacion= ? WHERE Id_plan = ? AND temporada= ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            System.out.println("entro al modficar de tarifa");

            stmt.setFloat(1, tarifa.getCosto());
            stmt.setDate(2, new Date(tarifa.getFecha_inicio().getTime()));
            stmt.setDate(3, new Date(tarifa.getFecha_fin().getTime()));
            stmt.setTimestamp(4, new Timestamp(fechaActual.getTime()));
            stmt.setInt(5, tarifa.getId_plan().getId_Planturistico());
            stmt.setString(6, tarifa.getId_temporada());
            stmt.executeUpdate();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    public void ModificarPlanTrusticoYAsociados(List<Tarifa> listaDeTarifas, PlanTuristico planTuristico,List<PuntoVisita> ListaPuntosVisitas){


        for (int i = 0; i < listaDeTarifas.size() ; i++) {

            listaDeTarifas.get(i).setId_plan(planTuristico);
            Optional<Tarifa> resultado = ValidarTarifa(listaDeTarifas.get(i));
            System.out.println(resultado + "ispresent");

            if (resultado.isPresent()) {
                updateTarifa(listaDeTarifas.get(i));
                System.out.println(listaDeTarifas.get(i));
            }else{

                saveTarifa(listaDeTarifas.get(i),planTuristico);
            }
        }

        updatePlanturistico(planTuristico);

    }

    public Optional<Tarifa> ValidarTarifa(Tarifa tarifa){  // el opcioanl permite que la base de datos envie un null

        Tarifa tarifa1 = null;

        String query ="SELECT * FROM tarifa WHERE Id_plan = ? AND temporada= ?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1,tarifa.getId_plan().getId_Planturistico());
            stmt.setString(2,tarifa.getId_temporada());

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    tarifa1 = new Tarifa();

                    tarifa1.setId_temporada(rs.getString("temporada"));
                    tarifa1.setCosto(rs.getFloat("costos"));
                    tarifa1.setFecha_inicio(rs.getDate("fecha_inicio"));
                    tarifa1.setFecha_fin(rs.getDate("fecha_fin"));
                    tarifa1.setFecha_modificacion(rs.getDate("fecha_modificacion"));
                    tarifa1.setFecha_creacion(rs.getDate("fecha_creacion"));
                    tarifa1.setEstado(rs.getBoolean("estado"));
                }
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }

        return Optional.ofNullable(tarifa1);
    }





    //Venta Metodo de Lista de Puntos de Visitas x IDplan



    public List<PuntoVisita> ListaDePuntosXID(int IDPunto){

        DepartamentoService departamentoService = new DepartamentoServiceImpl();
        CiudadService ciudadService = new CiudadServiceImpl();

        List<PuntoVisita> puntoVisitaList = new ArrayList<>();

        String query = "SELECT * FROM puntovisita as u WHERE u.id_actividad= ?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1,IDPunto);

            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()){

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

            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return puntoVisitaList;

    }















    /*create table tarifa
            (Id_plan int not null,
             temporada varchar(20) not null,
    costos float not null,
    fecha_inicio date not null,
    fecha_fin date not null,
    fecha_modificacion date not null,
    fecha_creacion timestamp default localtimestamp,
    estado boolean DEFAULT true,
    check (temporada in('Baja', 'Media','Alta')),
    primary key (Id_plan, temporada),
    FOREIGN KEY (Id_plan) references planTuristico(Id_PlanTuristico));
*/



}
