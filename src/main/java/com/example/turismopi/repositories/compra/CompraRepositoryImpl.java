package com.example.turismopi.repositories.compra;

import com.example.turismopi.models.Cliente;
import com.example.turismopi.models.Compra;
import com.example.turismopi.models.DetalleCompra;
import com.example.turismopi.models.PlanTuristico;
import com.example.turismopi.servicios.ClienteServicios.ClienteService;
import com.example.turismopi.servicios.ClienteServicios.ClienteServiceImpl;
import com.example.turismopi.servicios.PlanTuristicoServicios.PlanTuristicoService;
import com.example.turismopi.servicios.PlanTuristicoServicios.PlanTuristicoServiceImpl;
import com.example.turismopi.servicios.VendedorServicios.VendedorService;
import com.example.turismopi.servicios.VendedorServicios.VendedorServiceImpl;
import com.example.turismopi.util.ConnetionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraRepositoryImpl implements CompraRepository {


    public List<Compra> listaComprasPaginacion(int pageSize, int pageNumber) { // listado de paginacion


        VendedorService vendedorService= new VendedorServiceImpl();
        ClienteService clienteService = new ClienteServiceImpl();
        List<Compra> compraList = new ArrayList<>();

        String query = "SELECT * FROM compra ORDER BY Id_compra LIMIT ? OFFSET ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, pageSize);
            st.setInt(2, pageNumber);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {

                Compra compra = new Compra();
                compra.setId_compra(rs.getInt("Id_compra"));
                compra.setCosto_planes(rs.getInt("costo_total_plan"));
                compra.setTotal_cargos(rs.getFloat("total_otro_cargos"));
                compra.setTotal(rs.getFloat("total"));
                compra.setVendedor(vendedorService.getVendedorById(rs.getString("Id_Vendedor")));
                Cliente cliente = new Cliente();
                cliente= clienteService.getClienteById(rs.getString("Id_cliente"));
                compra.setCliente(cliente);
                compra.setFecha_creacion(rs.getDate("fecha_creacion"));

                compraList.add(compra);

            }
            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return compraList;
    }


    public List<DetalleCompra> listaDeDetalleCompra(int pageSize, int pageNumber, int IDCompra) { //listado de paginacion

        PlanTuristicoService planTuristicoService = new PlanTuristicoServiceImpl();

        List<DetalleCompra> detalleCompras = new ArrayList<>();

        String query = "SELECT * FROM detalleCompra WHERE Id_compra = ? ORDER BY Id_detalleCompra LIMIT ? OFFSET ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, IDCompra);
            st.setInt(2, pageSize);
            st.setInt(3, pageNumber);

            ResultSet rs = st.executeQuery();

            while (rs.next()) {

                DetalleCompra detalleCompra = new DetalleCompra();

                detalleCompra.setId_detalle(rs.getInt("Id_detalleCompra"));
                detalleCompra.setValor_plan(rs.getFloat("valor_plan"));
                detalleCompra.setValor_alimentacion(rs.getFloat("valor_alimentacion"));
                detalleCompra.setTotal_detalle(rs.getFloat("total_detalle"));
                detalleCompra.setIDcompra(rs.getInt("Id_compra"));
                detalleCompra.setPlan(planTuristicoService.ObtenerPlanTuristicoById(rs.getInt("Id_plan")));
                detalleCompra.setCant_personas(rs.getInt("cant_personas"));
                detalleCompra.setFecha_inicioViaje(rs.getDate("fecha_inicio"));

                detalleCompras.add(detalleCompra);

            }
            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return detalleCompras;
    }


    public int cantCompras(){
        int cant = 0;
        try (Connection conn = ConnetionDatabase.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM compra");
            if (rs.next()) {
                cant = rs.getInt("total"); // Usando el alias "total"
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cant;
    }


    public int cantDetalleCompra(int IDCompra){

        int cant = 0;

        String query = "SELECT COUNT(*) AS total FROM detalleCompra WHERE Id_compra = ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, IDCompra);

            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                cant = rs.getInt("total"); // Usando el alias "total"
            }
            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cant;
    }

    //SELECT * FROM Compra where id_cliente = '32134'

    public List<Compra> listaDeComprasByCliente(int pageSize, int pageNumber, String cedulaCliente) { //listado de paginacion

        VendedorService vendedorService= new VendedorServiceImpl();
        ClienteService clienteService = new ClienteServiceImpl();
        List<Compra> compraList = new ArrayList<>();

        String query = "SELECT * FROM compra WHERE Id_cliente = ? ORDER BY Id_compra LIMIT ? OFFSET ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setString(1,cedulaCliente);
            st.setInt(2, pageSize);
            st.setInt(3, pageNumber);

            ResultSet rs = st.executeQuery();

            while (rs.next()) {

                Compra compra = new Compra();
                compra.setId_compra(rs.getInt("Id_compra"));
                compra.setCosto_planes(rs.getInt("costo_total_plan"));
                compra.setTotal_cargos(rs.getFloat("total_otro_cargos"));
                compra.setTotal(rs.getFloat("total"));
                compra.setVendedor(vendedorService.getVendedorById(rs.getString("Id_Vendedor")));
                Cliente cliente = new Cliente();
                cliente= clienteService.getClienteById(rs.getString("Id_cliente"));
                compra.setCliente(cliente);
                compra.setFecha_creacion(rs.getDate("fecha_creacion"));

                compraList.add(compra);

            }
            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return compraList;
    }


}
