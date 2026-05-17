package com.example.turismopi.repositories.Login;

import com.example.turismopi.models.Vendedor;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class loginRepositoryImpl implements loginRepository{



   /* public Optional<Vendedor> ValidarLogin(String correo, String password) {  // el opcioanl permite que la base de datos envie un null

        Vendedor vendedor = new Vendedor(); // Inicializa la instancia de Vendedor

        String query = "SELECT nombre, cedula, rol, estado FROM vendedor as u WHERE u.correo = ? and u.password=?";

        try(Connection conn = ConnetionDatabase.getConnection();

            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1,correo);
            stmt.setString(2,password);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    vendedor = new Vendedor(); // Inicializa la instancia de Vendedor

                    vendedor.setCedula(rs.getString("cedula"));
                    vendedor.setNombre(rs.getString("nombre"));
                    vendedor.setRol(rs.getString("rol"));
                    vendedor.setEstado(rs.getBoolean("estado"));
                }
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }

        return Optional.ofNullable(vendedor);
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
        vendedor.setRol(rs.getString("rol"));
        return vendedor;
    }


    public Optional<Vendedor> ValidarLogin(String correo, String password) {  // el opcioanl permite que la base de datos envie un null
        Vendedor vendedor = null;
        String query ="SELECT * FROM vendedor as u WHERE u.correo = ? and u.password=?";
        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1,correo);
            stmt.setString(2,password);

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


}



