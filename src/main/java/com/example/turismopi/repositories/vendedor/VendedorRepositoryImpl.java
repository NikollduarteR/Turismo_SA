package com.example.turismopi.repositories.vendedor;

import com.example.turismopi.models.Vendedor;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class VendedorRepositoryImpl implements VendedorRepository{


    /*public List<Vendedor> list() {
        List<Vendedor> vendedorList = new ArrayList<>();
        try (Connection conn = ConnetionDatabase.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM vendedor");
            while (rs.next()) {
                Vendedor vendedor = new Vendedor();
                vendedor.setCedula(rs.getString("cedula"));
                vendedor.setNombre(rs.getString("nombre"));
                vendedor.setCorreo(rs.getString("correo"));
                vendedor.setUsername(rs.getString("username"));
                vendedor.setTele1(rs.getString("telefono1"));
                vendedor.setTele2(rs.getString("telefono2"));
                vendedor.setFecha_nacimiento(rs.getDate("fecha_nacimiento"));
                vendedor.setFecha_creacion(rs.getDate("fecha_creacion"));
                vendedor.setFecha_modificacion(rs.getDate("fecha_modificacion"));

                vendedorList.add(vendedor);
            }
            st.close();
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vendedorList;
    }*/

    public int cantVendedores() {
        int cant = 0;
        try (Connection conn = ConnetionDatabase.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM vendedor WHERE estado= true");
            if (rs.next()) {
                cant = rs.getInt("total"); // Usando el alias "total"
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cant;
    }

    public List<Vendedor> list(int pageSize, int pageNumber) {
        List<Vendedor> vendedorList = new ArrayList<>();
        String query = "SELECT * FROM vendedor WHERE estado= true AND rol= 'vendedor' LIMIT ? OFFSET ?";
        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {
            st.setInt(1, pageSize);
            st.setInt(2, pageNumber);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Vendedor vendedor = new Vendedor();
                vendedor.setCedula(rs.getString("cedula"));
                vendedor.setNombre(rs.getString("nombre"));
                vendedor.setCorreo(rs.getString("correo"));
                vendedor.setUsername(rs.getString("username"));
                vendedor.setTele1(rs.getString("telefono1"));
                vendedor.setTele2(rs.getString("telefono2"));
                vendedor.setFecha_nacimiento(rs.getDate("fecha_nacimiento"));
                vendedor.setFecha_creacion(rs.getDate("fecha_creacion"));
                vendedor.setFecha_modificacion(rs.getDate("fecha_modificacion"));

                vendedorList.add(vendedor);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vendedorList;
    }

    public Vendedor getVendedorById(String cedula){
        Vendedor vendedor = null;
        String query = "SELECT * FROM vendedor as u WHERE u.cedula=?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1,cedula);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    vendedor = getVendedor(rs);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return vendedor;
    }


    //  <!--nombre, String correo, String username, String password,// String telefono1, String telefono2, Date fecha_nacimiento-->

    public void updateVendedor(Vendedor v) {  //se debe modificar para dejar activar nuevamente el estado

        java.util.Date fechaActual = Calendar.getInstance().getTime();

        String query = "UPDATE vendedor SET nombre = ?, correo = ?, username = ?,password = ?, telefono1= ?, telefono2= ?, fecha_nacimiento= ?, fecha_modificacion= ? WHERE cedula = ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, v.getNombre());
            stmt.setString(2, v.getCorreo());
            stmt.setString(3, v.getUsername());
            stmt.setString(4, v.getPassword());
            stmt.setString(5, v.getTele1());
            stmt.setString(6, v.getTele2());

            stmt.setDate(7, new Date(v.getFecha_nacimiento().getTime()));
            stmt.setTimestamp(8, new Timestamp(fechaActual.getTime()));

            stmt.setString(9, v.getCedula());


            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void saveVendedor(Vendedor vendedor){

        java.util.Date fechaActual = Calendar.getInstance().getTime();



        String query = "INSERT INTO vendedor (cedula, nombre, correo, username, password, telefono1, telefono2, fecha_nacimiento,fecha_modificacion,rol) values (?,?,?,?,?,?,?,?,?,?)";


        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {


            stmt.setString(1, vendedor.getCedula());
            stmt.setString(2, vendedor.getNombre());
            stmt.setString(3, vendedor.getCorreo());
            stmt.setString(4, vendedor.getUsername());
            stmt.setString(5, vendedor.getPassword());
            stmt.setString(6, vendedor.getTele1());
            stmt.setString(7, vendedor.getTele2());
            stmt.setDate(8, new Date(vendedor.getFecha_nacimiento().getTime()));
            stmt.setTimestamp(9, new Timestamp(fechaActual.getTime()));
            stmt.setString(10, "vendedor");

            // colocar aqui el metodo que trae la fecha del momento o hora

            stmt.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public void deleteVendedor(String cedula) {

        String deleteVendedor = "UPDATE vendedor SET estado= false WHERE cedula = ?";

        Connection conn = null;
        PreparedStatement deleteVendedorStmt = null;

        try {
            conn = ConnetionDatabase.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción

            // Eliminar vendedor por estado
            deleteVendedorStmt = conn.prepareStatement(deleteVendedor);
            deleteVendedorStmt.setString(1, cedula);
            deleteVendedorStmt.executeUpdate();

            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
   /* public void deleteVendedor(String cedula) {

        String updateClientes = "UPDATE cliente SET cedulavendedor = vistatemporal.cedula FROM (SELECT cedula FROM vendedor WHERE cedula != ? ORDER BY RANDOM()  LIMIT 1) vistatemporal WHERE cedulavendedor = ?;";
        String updateCompras = "UPDATE compra SET id_vendedor = vistatemporal.cedula FROM (SELECT cedula FROM vendedor WHERE cedula != ? ORDER BY RANDOM()  LIMIT 1) vistatemporal WHERE id_vendedor = ?;";
        String deleteVendedor = "DELETE FROM vendedor where cedula= ?; ";



        Connection conn = null;
        PreparedStatement updateClientesStmt = null;
        PreparedStatement updateComprasStmt = null;
        PreparedStatement deleteVendedorStmt = null;

        try {
            conn = ConnetionDatabase.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción

            // Actualizar clientes
            updateClientesStmt = conn.prepareStatement(updateClientes);
            updateClientesStmt.setString(1, cedula);
            updateClientesStmt.setString(2, cedula);
            updateClientesStmt.executeUpdate();

            // Actualizar compras
            updateComprasStmt = conn.prepareStatement(updateCompras);
            updateComprasStmt.setString(1, cedula);
            updateComprasStmt.setString(2, cedula);
            updateComprasStmt.executeUpdate();

            // Eliminar vendedor
            deleteVendedorStmt = conn.prepareStatement(deleteVendedor);
            deleteVendedorStmt.setString(1, cedula);
            deleteVendedorStmt.executeUpdate();

            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }*/

    private Vendedor getVendedor(ResultSet rs) throws SQLException{
        Vendedor vendedor = new Vendedor();
        vendedor.setCedula(rs.getString("cedula"));
        vendedor.setNombre(rs.getString("nombre"));
        vendedor.setCorreo(rs.getString("correo"));
        vendedor.setUsername(rs.getString("username"));
        vendedor.setPassword(rs.getString("password"));
        vendedor.setTele1(rs.getString("telefono1"));
        vendedor.setTele2(rs.getString("telefono2"));
        vendedor.setFecha_nacimiento(rs.getDate("fecha_nacimiento"));
        vendedor.setFecha_creacion(rs.getDate("fecha_creacion"));
        vendedor.setEstado(rs.getBoolean("estado"));
        vendedor.setFecha_modificacion(rs.getDate("fecha_modificacion"));
        return vendedor;
    }


    public Optional<Vendedor> ValidarCedula(String cedula) {  // el opcioanl permite que la base de datos envie un null
        Vendedor vendedor = null;
        String query = "SELECT * FROM vendedor as u WHERE u.cedula=?";
        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1,cedula);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    vendedor = getVendedor(rs);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }

        return Optional.ofNullable(vendedor);
    }

    public Optional<Vendedor> validarCorreo(String correo) {
        Vendedor vendedor = null;
        String query = "SELECT * FROM vendedor as u WHERE u.correo=?";
        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, correo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    vendedor = getVendedor(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.ofNullable(vendedor);
    }


}