package com.example.turismopi.repositories.departamento;

import com.example.turismopi.models.Ciudad;
import com.example.turismopi.models.Departamento;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoRepositoryImpl implements DepartamentoRepository{

    public List<Departamento> listarDepa() {
        List<Departamento> depaList = new ArrayList<>();
        try (Connection conn = ConnetionDatabase.getConnection()) {

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM departamento ORDER BY id_departamento");
            while (rs.next()) {

                Departamento depa = new Departamento();
                depa.setId_departamento(rs.getInt("id_departamento"));
                depa.setNombre(rs.getString("nombre"));

                depaList.add(depa);
            }
            st.close();
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return depaList;
    }

    private Departamento getDepartamento(ResultSet rs) throws SQLException {
        Departamento depa = new Departamento();
        depa.setId_departamento(rs.getInt("id_departamento"));
        depa.setNombre(rs.getString("nombre"));
        //ciudad.setId_departamento(departamentoService.getDepaById(Integer.valueOf("id_departamento")));
        return depa;
    }

    public Departamento getDepaById(int id_departamento){
        Departamento depa = null;
        String query = "SELECT * FROM departamento as u WHERE u.id_departamento=?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id_departamento);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    depa = getDepartamento(rs);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return depa;
    }
}
