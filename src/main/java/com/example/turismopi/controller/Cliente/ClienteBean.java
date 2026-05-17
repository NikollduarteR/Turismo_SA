package com.example.turismopi.controller.Cliente;


import com.example.turismopi.models.Cliente;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.ClienteServicios.ClienteService;
import com.example.turismopi.servicios.ClienteServicios.ClienteServiceImpl;
import com.example.turismopi.servicios.VendedorServicios.VendedorService;
import com.example.turismopi.servicios.VendedorServicios.VendedorServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Named;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Named("clienteBean")
@SessionScoped
public class ClienteBean implements Serializable {

    private int currentPage = 1;
    private int updateSize = 0;
    private int pageSize = 10; // Cantidad de registros por página

    private List<Cliente> clienteList;
    private ClienteService clienteService;
    private Cliente cliente;

    private boolean alerta;


    public ClienteBean() {

        clienteService = new ClienteServiceImpl();
        clienteList = clienteService.listaDeClientes(pageSize,updateSize);
        setCliente(new Cliente());
    }

    public void SeleccionarTodaLaLista(){
        clienteList.clear();
        clienteList = clienteService.listaDeClientes(pageSize, updateSize);
    }

    public String insertarCliente(Vendedor vendedor) {

        clienteService.saveCliente(cliente,vendedor);
        SeleccionarTodaLaLista();
        cliente = new Cliente();
        return null;
    }

    public String obtenerClienteModificar(String cedula){
        this.cliente= clienteService.getClienteById(cedula);
        System.out.println(cliente);
        return "FormularioCliente";
    }

    public String actualizarCliente(){
        clienteService.ModificarCliente(cliente);
        cliente = new Cliente();
        SeleccionarTodaLaLista();
        return "InterfaceCliente";
    }

    public String IraCrearCliente(){
        cliente = new Cliente();
        return "FormularioCliente";
    }

    public String Regresar(){
        cliente = new Cliente();
        SeleccionarTodaLaLista();
        return "InterfaceCliente";
    }

    public String CambiarEstadodelCliente(String cedula, boolean estado) {

        boolean cambioDeEstado;
        if(estado){
            cambioDeEstado=false;
        }else{
            cambioDeEstado=true;
        }
        clienteService.CambiarEStadoDelCliente(cedula,cambioDeEstado);
        SeleccionarTodaLaLista();
        return null;
    }

    public String CambiodeColorPorEstado(boolean estado){

        if(estado){
            return "#198754";
        }else{
            return "#6f42c1";
        }

    }


    public String fechaActual(){
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        String fechaConFormato = formato.format(fechaActualDato());
        cliente.setFechModificacion(fechaActualDato());   //cuando se crea o se modifica el formulario se asigna la fecha actual del dia al vendedor
        // Imprime la fecha formateada
        System.out.println(fechaConFormato);
        return fechaConFormato;
    }

    public Date fechaActualDato(){
        Date fecha = new Date();
        return fecha;
    }



    public String fechaActualCreacion() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        if (cliente.getCedula() == null || cliente.getCedula().isEmpty()) {
            return fechaActual();
        } else {
            Date fechaCreacion = cliente.getFechCreacion();
            if (fechaCreacion != null) {
                String fechaConFormato = formato.format(fechaCreacion);
                return fechaConFormato;
            } else {
                // Manejar el caso cuando la fecha de creación es null
                return "Fecha de creación no disponible";
            }
        }
    }



    public int getTotalPages() {
        int totalItems = clienteService.cantClientes();
        return (int) Math.ceil((double) totalItems / pageSize);
    }

    public void nextPage() {
        clienteList.clear();
        if (currentPage < getTotalPages()) {
            updateSize+=pageSize;
            currentPage++;
            clienteList = clienteService.listaDeClientes(pageSize, updateSize);
        }
    }

    public void previousPage() {

        clienteList.clear();
        if (currentPage > 1) {
            updateSize-=pageSize;
            currentPage--;
            clienteList = clienteService.listaDeClientes(pageSize, updateSize);
        }

    }

    public boolean isPreviousPageRendered() {
        System.out.println(getTotalPages());
        System.out.println(currentPage);
        return currentPage > 1;
    }


    public boolean isNextPageRendered() {
        System.out.println(getTotalPages());
        System.out.println(currentPage);
        return currentPage < getTotalPages();
    }














    //GETTERS Y SETTER
    public List<Cliente> getClienteList() {
        return clienteList;
    }

    public void setClienteList(List<Cliente> clienteList) {
        this.clienteList = clienteList;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public boolean isAlerta() {
        return alerta;
    }

    public void setAlerta(boolean alerta) {
        this.alerta = alerta;
    }
}
