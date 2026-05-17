package com.example.turismopi.repositories.ciudad;

import com.example.turismopi.models.Ciudad;
import com.example.turismopi.repositories.departamento.DepartamentoRepository;
import com.example.turismopi.repositories.departamento.DepartamentoRepositoryImpl;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CiudadRepositoryImpl implements CiudadRepository{


    private Ciudad getCiudad(ResultSet rs) throws SQLException {
        DepartamentoRepository departamentoRepository = new DepartamentoRepositoryImpl();
        Ciudad ciudad = new Ciudad();
        ciudad.setId_ciudad(rs.getInt("id_ciudad"));
        ciudad.setNombre(rs.getString("nombre"));
        ciudad.setId_departamento(departamentoRepository.getDepaById(rs.getInt("id_departamento")));
        return ciudad;
    }

    public Ciudad getCiudadById(int id_ciudad){
        Ciudad ciudad = null;
        String query = "SELECT * FROM ciudad as u WHERE u.id_ciudad=?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id_ciudad);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    ciudad = getCiudad(rs);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return ciudad;
    }

    /*public List<Ciudad> ListarCiudadesByDepartamento(int IDDep){ //listadesplegable

        List<Ciudad> ciudadList = new ArrayList<>();
        DepartamentoRepository departamentoRepository = new DepartamentoRepositoryImpl();

        String query = "SELECT * FROM ciudad where id_departamento= ?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, IDDep);

            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()){
                    Ciudad ciudad = new Ciudad();
                    ciudad.setId_ciudad(rs.getInt("id_ciudad"));
                    ciudad.setNombre(rs.getString("nombre"));
                    //ciudad.setId_departamento(rs.getInt("id_departamento"));
                    ciudad.setId_departamento(departamentoRepository.getDepaById(rs.getInt("id_departamento")));
                    ciudadList.add(ciudad);

                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return ciudadList;
    }*/

    public List<Ciudad> ListarCiudadesByDepartamento(int IDDep) { // santiago
        List<Ciudad> ciudades = new ArrayList<>();
        String sql = "SELECT * FROM ciudad WHERE id_departamento = ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, IDDep);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Ciudad ciudad = new Ciudad();
                ciudad.setId_ciudad(rs.getInt("id_ciudad"));
                ciudad.setNombre(rs.getString("nombre"));
                //ciudad.setId_departamento(rs.getInt("id_departamento"));

                ciudades.add(ciudad);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ciudades;
    }

}
