package com.example.turismopi.controller.PuntoVisita;

import com.example.turismopi.models.Ciudad;
import com.example.turismopi.models.Departamento;
import com.example.turismopi.models.PuntoVisita;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.repositories.ciudad.CiudadRepositoryImpl;
import com.example.turismopi.repositories.departamento.DepartamentoRepositoryImpl;
import com.example.turismopi.servicios.Ciudad.CiudadService;
import com.example.turismopi.servicios.Ciudad.CiudadServiceImpl;
import com.example.turismopi.servicios.Departamento.DepartamentoService;
import com.example.turismopi.servicios.Departamento.DepartamentoServiceImpl;
import com.example.turismopi.servicios.PuntoVisitaServicios.PuntoVisitaService;
import com.example.turismopi.servicios.PuntoVisitaServicios.PuntoVisitaServiceImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


@Named("puntovisitaBean")
@SessionScoped
public class PuntoDeVisitaBean implements Serializable{

    private int currentPage = 1;
    private int updateSize = 0;
    private int pageSize = 12; // Cantidad de registros por página


    private List<PuntoVisita> puntoVisitaList;
    private PuntoVisita punto;


    private List<Departamento> listaDepartamentos;
    private List<Ciudad> listaCiudades;

    private int idDepartamentoSeleccionado;
    private int idCiudadSeleccionada;



    //services
    private PuntoVisitaService puntoServicie;
    private CiudadService ciudadService;
    private DepartamentoService departamentoService;




    public PuntoDeVisitaBean(){

        puntoServicie = new PuntoVisitaServiceImpl();
        ciudadService = new CiudadServiceImpl();
        departamentoService = new DepartamentoServiceImpl();
        listaDepartamentos = new DepartamentoRepositoryImpl().listarDepa();
        puntoVisitaList = puntoServicie.listarPuntos();
        setPunto(new PuntoVisita());
        System.out.println(idDepartamentoSeleccionado + "Intdep" + idCiudadSeleccionada+ "intciud" );
    }

    public void cargarCiudades(){
        listaCiudades= new CiudadRepositoryImpl().ListarCiudadesByDepartamento(idDepartamentoSeleccionado);
    }


    public void SeleccionarTodaLaLista(){
        puntoVisitaList.clear();
        puntoVisitaList = puntoServicie.listarPuntos(pageSize, updateSize);
    }


    public String CambiarEstadodelpunto(int IDPunto, boolean estado) {

        boolean cambioDeEstado;
        if(estado){
            cambioDeEstado=false;
        }else{
            cambioDeEstado=true;
        }
        puntoServicie.CambiarEstadoDelPuntoDeVisita(IDPunto,cambioDeEstado);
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

    public String insertarPunto() {
        punto.setDepartamento(departamentoService.getDepaById(idDepartamentoSeleccionado));
        punto.setCiudad(ciudadService.getCiudadById(idCiudadSeleccionada));
        puntoServicie.crearPunto(punto);
        SeleccionarTodaLaLista();
        LimpiarTodo();
        return null;
    }

    public String IraCrearPunto(){
        LimpiarTodo();
        return "formularioPunto";
    }

    public String obtenerPuntoaModificar(int IDActividad){

        this.punto= puntoServicie.ObtenerPuntoVisitaoById(IDActividad);
        this.idCiudadSeleccionada=punto.getCiudad().getId_ciudad();
        this.idDepartamentoSeleccionado = punto.getDepartamento().getId_departamento();
        cargarCiudades();
        System.out.println(punto);
        return "formularioPunto";
    }

    public String ModificarPuntoDeVisita(){
        punto.setDepartamento(departamentoService.getDepaById(idDepartamentoSeleccionado));
        punto.setCiudad(ciudadService.getCiudadById(idCiudadSeleccionada));
        puntoServicie.updatePuntoVisita(punto);
        LimpiarTodo();
        SeleccionarTodaLaLista();
        return "InterfacePuntoDeVisita";
    }
    public String Regresar(){
        LimpiarTodo();
        return "InterfacePuntoDeVisita";
    }

    public void LimpiarTodo(){
        punto = new PuntoVisita();
        idDepartamentoSeleccionado=0;
        idCiudadSeleccionada=0;
    }



    public String fechaActual(){
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        String fechaConFormato = formato.format(fechaActualDato());
        punto.setFecha_modificacion(fechaActualDato());   //cuando se crea o se modifica el formulario se asigna la fecha actual del dia al punto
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

        if(punto.getNombre_actividad()== null){
            return fechaActual();

        }else{
            String fechaConFormato2 = formato.format(punto.getFecha_creacion());
            return fechaConFormato2;
        }
    }

    public int getTotalPages() {
        int totalItems = puntoServicie.cantPuntoDeVisita();
        return (int) Math.ceil((double) totalItems / pageSize);
    }

    public void nextPage() {
        puntoVisitaList.clear();
        if (currentPage < getTotalPages()) {
            updateSize+=pageSize;
            currentPage++;
            puntoVisitaList = puntoServicie.listarPuntos(pageSize, updateSize);
        }
    }

    public void previousPage() {

        puntoVisitaList.clear();
        if (currentPage > 1) {
            updateSize-=pageSize;
            currentPage--;
            puntoVisitaList = puntoServicie.listarPuntos(pageSize, updateSize);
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





    //Setters Getters


    public List<PuntoVisita> getPuntoVisitaList() {
        return puntoVisitaList;
    }

    public void setPuntoVisitaList(List<PuntoVisita> puntoVisitaList) {
        this.puntoVisitaList = puntoVisitaList;
    }

    public PuntoVisita getPunto() {
        return punto;
    }

    public void setPunto(PuntoVisita punto) {
        this.punto = punto;
    }

    public List<Departamento> getListaDepartamentos() {
        return listaDepartamentos;
    }

    public void setListaDepartamentos(List<Departamento> listaDepartamentos) {
        this.listaDepartamentos = listaDepartamentos;
    }

    public List<Ciudad> getListaCiudades() {
        return listaCiudades;
    }

    public void setListaCiudades(List<Ciudad> listaCiudades) {
        this.listaCiudades = listaCiudades;
    }

    public int getIdDepartamentoSeleccionado() {
        return idDepartamentoSeleccionado;
    }

    public void setIdDepartamentoSeleccionado(int idDepartamentoSeleccionado) {
        this.idDepartamentoSeleccionado = idDepartamentoSeleccionado;
    }

    public int getIdCiudadSeleccionada() {
        return idCiudadSeleccionada;
    }

    public void setIdCiudadSeleccionada(int idCiudadSeleccionada) {
        this.idCiudadSeleccionada = idCiudadSeleccionada;
    }
}