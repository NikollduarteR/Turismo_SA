package com.example.turismopi.controller.Compra;

import com.example.turismopi.models.Compra;
import com.example.turismopi.models.DetalleCompra;
import com.example.turismopi.models.Reportes;
import com.example.turismopi.servicios.Compra.CompraService;
import com.example.turismopi.servicios.Compra.CompraServiceImpl;
import com.example.turismopi.servicios.TarifaServicios.TarifaService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Named("CompraBean")
@SessionScoped
public class CompraBean implements Serializable {


    private int currentPage = 1;
    private int updateSize = 0;
    private int pageSize = 10; // Cantidad de registros por página

    private List<Compra> compraList;

    private List<DetalleCompra> detalleCompras;

    private CompraService compraService;

    private int IDCompraSeleccionada = 0;

    private int currentPage2 = 1;
    private int updateSize2 = 0;
    private int pageSize2 = 8;

    private String CedulaaBuscar = "";

    public CompraBean(){
        compraService = new CompraServiceImpl();
        detalleCompras = new ArrayList<>(); // Inicialización con una lista vacía
        compraList= compraService.listaComprasPaginacion(pageSize, updateSize);
    }

    public void SeleccionarTodaLaLista(){
        compraList.clear();
        limpiarPaginacionCompra();
        compraList = compraService.listaComprasPaginacion(pageSize, updateSize);
    }


    public String ObtenerIDcompraParaVerDetalle(int IDCompra){
        IDCompraSeleccionada = IDCompra;
        detalleCompras.addAll(compraService.listaDeDetalleCompra(pageSize2,updateSize2,IDCompra));
        return "TablaDetalleCompra";
    }

    public String Regresar(){
        detalleCompras.clear();
        SeleccionarTodaLaLista();
        limpiarPaginacionDetalleCompra();
        return "TablaDeLasCompras";
    }
    public void limpiarPaginacionDetalleCompra(){
        currentPage2 = 1;
        updateSize2 = 0;
        pageSize2 = 8;
    }

    public void limpiarPaginacionCompra(){
        currentPage = 1;
        updateSize = 0;
        pageSize = 10;
    }

    public String BuscarCompraDelCliente(){
        compraList.clear();
        limpiarPaginacionCompra();
        compraList = compraService.listaDeComprasByCliente(pageSize,updateSize,CedulaaBuscar);
        return null;
    }

    public int getTotalPages() {
        int totalItems = compraService.cantCompras();
        return (int) Math.ceil((double) totalItems / pageSize);
    }

    public void nextPage() {
        compraList.clear();
        if (currentPage < getTotalPages()) {
            updateSize+=pageSize;
            currentPage++;
            compraList = compraService.listaComprasPaginacion(pageSize, updateSize);
        }
    }

    public void previousPage() {

        compraList.clear();
        if (currentPage > 1) {
            updateSize-=pageSize;
            currentPage--;
            compraList = compraService.listaComprasPaginacion(pageSize, updateSize);
        }
    }

    public boolean isPreviousPageRendered() {
        return currentPage > 1;
    }

    public boolean isNextPageRendered() {
        return currentPage < getTotalPages();
    }



    public int getTotalPagesDetalleCompra() {
        int totalItems = compraService.cantDetalleCompra(IDCompraSeleccionada);
        return (int) Math.ceil((double) totalItems / pageSize2);
    }


    public void nextPageDetalleCompra() {
        detalleCompras.clear();
        if (currentPage2 < getTotalPagesDetalleCompra()) {
            updateSize2+=pageSize2;
            currentPage2++;
            detalleCompras = compraService.listaDeDetalleCompra(pageSize2, updateSize2,IDCompraSeleccionada);
        }
    }

    public void previousPageDetalleCompra() {

        detalleCompras.clear();
        if (currentPage2 > 1) {
            updateSize2-=pageSize2;
            currentPage2--;
            detalleCompras = compraService.listaDeDetalleCompra(pageSize2, updateSize2,IDCompraSeleccionada);
        }

    }

    public boolean isPreviousPageRenderedDetalleCompra() {
        return currentPage2 > 1;
    }

    public boolean isNextPageRenderedDetalleCompra() {
        return currentPage2 < getTotalPagesDetalleCompra();
    }


    //GETTERES SETTERS


    public List<Compra> getCompraList() {
        return compraList;
    }

    public void setCompraList(List<Compra> compraList) {
        this.compraList = compraList;
    }

    public List<DetalleCompra> getDetalleCompras() {
        return detalleCompras;
    }

    public void setDetalleCompras(List<DetalleCompra> detalleCompras) {
        this.detalleCompras = detalleCompras;
    }

    public int getIDCompraSeleccionada() {
        return IDCompraSeleccionada;
    }

    public void setIDCompraSeleccionada(int IDCompraSeleccionada) {
        this.IDCompraSeleccionada = IDCompraSeleccionada;
    }

    public String getCedulaaBuscar() {
        return CedulaaBuscar;
    }

    public void setCedulaaBuscar(String cedulaaBuscar) {
        CedulaaBuscar = cedulaaBuscar;
    }
}
