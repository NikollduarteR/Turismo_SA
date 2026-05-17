package com.example.turismopi.repositories.cliente;

import com.example.turismopi.controller.Login.LoginBean;
import com.example.turismopi.models.Cliente;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.VendedorServicios.VendedorService;
import com.example.turismopi.servicios.VendedorServicios.VendedorServiceImpl;
import com.example.turismopi.util.ConnetionDatabase;
import jakarta.faces.context.FacesContext;

import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

public class ClienteRepositoryImpl implements ClienteRepository{



    public int cantClientes() {
        int cant = 0;
        try (Connection conn = ConnetionDatabase.getConnection()) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM cliente WHERE estado= true");
            if (rs.next()) {
                cant = rs.getInt("total"); // Usando el alias "total"
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cant;
    }

    public List<Cliente> listaDeClientes(int pageSize, int pageNumber) {

        VendedorService vendedorService= new VendedorServiceImpl();

        List<Cliente> clienteList = new ArrayList<>();

        String query = "SELECT * FROM cliente ORDER BY cedula LIMIT ? OFFSET ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement st = conn.prepareStatement(query)) {

            st.setInt(1, pageSize);
            st.setInt(2, pageNumber);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setCedula(rs.getString("cedula"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelPersonContact(rs.getString("tele_person_contac"));
                cliente.setNombrePersonContact(rs.getString("nom_pers_contac"));
                cliente.setQuienCreo(rs.getString("quien_creo"));
                cliente.setTelefono1(rs.getString("telefono1"));
                cliente.setTelefono2(rs.getString("telefono2"));
                Vendedor vendedor = new Vendedor();
                vendedor=vendedorService.getVendedorById(rs.getString("cedulaVendedor"));
                cliente.setVendedor(vendedor);
                cliente.setFechNacimiento(rs.getDate("fecha_nacimiento"));
                cliente.setFechCreacion(rs.getDate("fecha_creacion"));
                cliente.setFechModificacion(rs.getDate("fecha_modificacion"));
                cliente.setEstado(rs.getBoolean("estado"));

                clienteList.add(cliente);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clienteList;
    }


    public void CambiarEStadoDelCliente(String cedula,boolean cambioDeEstado) {

        String deleteVendedor = "UPDATE cliente SET estado= ? WHERE cedula = ?";

        Connection conn = null;
        PreparedStatement deleteClienteStmt = null;

        try {
            conn = ConnetionDatabase.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción

            // Eliminar cliente por estado
            deleteClienteStmt = conn.prepareStatement(deleteVendedor);
            deleteClienteStmt.setBoolean(1, cambioDeEstado);
            deleteClienteStmt.setString(2, cedula);

            deleteClienteStmt.executeUpdate();

            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    private Cliente getCliente(ResultSet rs) throws SQLException{

        VendedorService vendedorService = new VendedorServiceImpl();

        Cliente cliente = new Cliente();
        cliente.setCedula(rs.getString("cedula"));
        cliente.setNombre(rs.getString("nombre"));
        cliente.setCorreo(rs.getString("correo"));
        cliente.setTelPersonContact(rs.getString("tele_person_contac"));
        cliente.setNombrePersonContact(rs.getString("nom_pers_contac"));
        cliente.setTelefono1(rs.getString("telefono1"));
        cliente.setTelefono2(rs.getString("telefono2"));
        cliente.setQuienCreo(rs.getString("quien_creo"));
        cliente.setVendedor(vendedorService.getVendedorById(rs.getString("cedulaVendedor")));
        cliente.setFechNacimiento(rs.getDate("fecha_nacimiento"));
        cliente.setFechCreacion(rs.getDate("fecha_creacion"));
        cliente.setFechModificacion(rs.getDate("fecha_modificacion"));
        cliente.setEstado(rs.getBoolean("estado"));

        return cliente;
    }


    public Cliente getClienteById(String cedula){  // este metodo se llama en el buscar por id cliente en la lista de compras
        Cliente cliente = null;
        String query = "SELECT * FROM cliente as u WHERE u.cedula=?";

        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1,cedula);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    cliente = getCliente(rs);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return cliente;
    }



    public void saveCliente(Cliente cliente, Vendedor vendedor){

        java.util.Date fechaActual = Calendar.getInstance().getTime();

        // Obtiene el vendedor actualmente autenticado desde la sesión
        /*LoginBean loginBean = (LoginBean) FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("loginBean");
        Vendedor vendedorActual = loginBean.getVendedor();
*/

        String query = "INSERT INTO cliente (cedula, nombre, correo, tele_person_contac,nom_pers_contac, quien_creo, telefono1, telefono2, cedulaVendedor,fecha_nacimiento,fecha_modificacion) values (?,?,?,?,?,?,?,?,?,?,?)";


        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {


            stmt.setString(1, cliente.getCedula());
            stmt.setString(2, cliente.getNombre());
            stmt.setString(3, cliente.getCorreo());
            stmt.setString(4, cliente.getTelPersonContact());
            stmt.setString(5, cliente.getNombrePersonContact());

            // Establece valores de "quien_creo" y "cedulaVendedor"
            stmt.setString(6, vendedor.getNombre());
            stmt.setString(7, cliente.getTelefono1());

            stmt.setString(8, cliente.getTelefono2());

            stmt.setString(9, vendedor.getCedula());
            stmt.setDate(10, new Date(cliente.getFechNacimiento().getTime()));
            stmt.setTimestamp(11, new Timestamp(fechaActual.getTime()));

            stmt.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void ModificarCliente(Cliente c) {
        java.util.Date fechaActual = Calendar.getInstance().getTime();

        String query = "UPDATE cliente SET nombre = ?, correo = ?, tele_person_contac = ?,nom_pers_contac = ?, telefono1= ?, telefono2= ?, fecha_nacimiento= ?, fecha_modificacion= ? WHERE cedula = ?";

        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, c.getNombre());
            stmt.setString(2, c.getCorreo());
            stmt.setString(3, c.getTelPersonContact());
            stmt.setString(4, c.getNombrePersonContact());
            stmt.setString(5, c.getTelefono1());
            stmt.setString(6, c.getTelefono2());
            stmt.setDate(7, new Date(c.getFechNacimiento().getTime()));
            stmt.setTimestamp(8, new Timestamp(fechaActual.getTime()));

            stmt.setString(9, c.getCedula());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Optional<Cliente> ValidarCedula(String cedula) {
        Cliente cliente = null;
        String query = "SELECT * FROM cliente as u WHERE u.cedula=?";
        try(Connection conn = ConnetionDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1,cedula);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    cliente = getCliente(rs);
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }

        return Optional.ofNullable(cliente);
    }

    public Optional<Cliente> validarCorreo(String correo) {
        Cliente cliente = null;
        String query = "SELECT * FROM cliente as u WHERE u.correo=?";
        try (Connection conn = ConnetionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, correo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    cliente = getCliente(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.ofNullable(cliente);
    }


}
