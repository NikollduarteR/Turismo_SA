package com.example.turismopi.controller.Vendedor;

import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.VendedorServicios.VendedorService;
import com.example.turismopi.servicios.VendedorServicios.VendedorServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Named;
import java.util.Date;
import java.text.SimpleDateFormat;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

@Named("vendedorBean")
@SessionScoped
public class VendedorBean implements Serializable {


    private int currentPage = 1;
    private int updateSize = 0;
    private int pageSize = 10; // Cantidad de registros por página
    private List<Vendedor> vendedorList;
    private VendedorService vendedorService;
    private Vendedor vendedor;
    private boolean alerta;



    public VendedorBean() {
        vendedorService = new VendedorServiceImpl();
        vendedorList = vendedorService.list(pageSize, updateSize);
        setVendedor(new Vendedor());
    }

    public void SeleccionarTodaLaLista(){
        vendedorList.clear();
        vendedorList = vendedorService.list(pageSize, updateSize);
    }

    public String deleteVendedor(String cedula) {
        vendedorService.deleteVendedor(cedula);
        SeleccionarTodaLaLista();
        System.out.println("cliente eliminado " + cedula);
        return null;
    }

    public String IraCrearVendedor(){
        vendedor = new Vendedor();
        return "modificar";
    }

    public String insertarVendedor() {
            vendedorService.saveVendedor(vendedor);
            SeleccionarTodaLaLista();
            vendedor = new Vendedor();
        return null;

    }

    public String obtenerVendedoraModificar(String cedula){
        this.vendedor= vendedorService.getVendedorById(cedula);
        System.out.println(vendedor);
        return "modificar";
    }

    public String actualizarVendedor(){
        vendedorService.updateVendedor(vendedor);
        vendedor = new Vendedor();
        SeleccionarTodaLaLista();
        return "listaVendedor";
    }


    public String fechaActual(){
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        String fechaConFormato = formato.format(fechaActualDato());
        vendedor.setFecha_modificacion(fechaActualDato());   //cuando se crea o se modifica el formulario se asigna la fecha actual del dia al vendedor
        // Imprime la fecha formateada
        System.out.println(fechaConFormato);
        return fechaConFormato;
    }

    public Date fechaActualDato(){
        Date fecha = new Date();
        return fecha;
    }


    public String fechaActualCreacion(){

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        if(vendedor.getCedula() == null || vendedor.getCedula().isEmpty()){
            return fechaActual();

        }else{

            String fechaConFormato2 = formato.format(vendedor.getFecha_creacion());
            return fechaConFormato2;

        }
    }

    public boolean DisableCampo() {
        if (vendedor.getCedula() == null || vendedor.getCedula().isEmpty()){
            return false;  // El campo se habilitará si la cédula está vacía o nula.
        } else {
            return true; // El campo se deshabilitará si la cédula tiene un valor.
        }
    }

    public int getTotalPages() {
        int totalItems = vendedorService.cantVendedores();
        return (int) Math.ceil((double) totalItems / pageSize);
    }

    public void nextPage() {
        vendedorList.clear();
        if (currentPage < getTotalPages()) {
            updateSize+=pageSize;
            //getVendedoresPaginados();
            currentPage++;
            vendedorList = vendedorService.list(pageSize, updateSize);
        }
    }

    public void previousPage() {

        vendedorList.clear();
        if (currentPage > 1) {
            updateSize-=pageSize;
            currentPage--;
            vendedorList = vendedorService.list(pageSize, updateSize);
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

    //GETTERS Y SETTERS


    public boolean isAlerta() {
        return alerta;
    }

    public void setAlerta(boolean alerta) {
        this.alerta = alerta;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public List<Vendedor> getVendedorList() {
        return vendedorList;
    }

    public void setVendedorList(List<Vendedor> vendedorList) {
        this.vendedorList = vendedorList;
    }



}
