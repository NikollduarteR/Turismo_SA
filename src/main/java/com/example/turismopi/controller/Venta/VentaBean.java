package com.example.turismopi.controller.Venta;

import com.example.turismopi.models.*;
import com.example.turismopi.repositories.Venta.VentaRepository;
import com.example.turismopi.repositories.Venta.VentaRepositoryImpl;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Named("VentaBean")
@SessionScoped
public class VentaBean implements Serializable {

    private List<Venta> ventaList;

    private List<Venta> VentasDelCarrito;

    private String Alimentacion;


    private DetalleCompra detalleCompra;

    private List<DetalleCompra> detalleCompraList;


    private VentaRepository ventaRepository;

    public VentaBean(){
        ventaRepository = new VentaRepositoryImpl();
        ventaList = ventaRepository.ObtenerTodaLaEspecificacionDelPlan();
        VentasDelCarrito = new ArrayList<>();

        detalleCompra = new DetalleCompra();

        detalleCompraList= new ArrayList<>();
       // detalleCompraList.add(new DetalleCompra());

    }

    public String listaDeTodoElPlanTuristico(){
        ventaList = ventaRepository.ObtenerTodaLaEspecificacionDelPlan();
        return null;
    }

    public String AgregarPlanALCarrito(Venta venta1){
        Venta venta = new Venta();
        venta=venta1;
        VentasDelCarrito.add(venta);
        System.out.println(venta);
        System.out.println(VentasDelCarrito);
        venta = new Venta();
        return null;
    }

    public void SeRealizoLaCompra(Venta venta){
/*

        detalle compraDetalleCompra{id_detalle=0, cant_personas=23, valor_plan=200000.0, valor_alimentacion=0.0, total_detalle=0.0, IDcompra=0, plan=null, Fecha_inicioViaje=Wed Nov 08 19:00:00 COT 2023}alimentacion no
*/

        System.out.println("Venta realizada " + venta);
    }

        public String IrAComprar(){

      /*  for(int i = 0; i < 5; i++){
            DetalleCompra detalleCompra1 = new DetalleCompra();
            detalleCompraList.add(detalleCompra1);
        }*/
            return "MomentoDeLaVenta";
    }




   //SETTERS GETTERS
    public List<Venta> getVentaList() {
        return ventaList;
    }

    public void setVentaList(List<Venta> ventaList) {
        this.ventaList = ventaList;
    }

    public String getAlimentacion() {
        return Alimentacion;
    }

    public void setAlimentacion(String alimentacion) {
        Alimentacion = alimentacion;
    }

    public List<DetalleCompra> getDetalleCompraList() {
        return detalleCompraList;
    }

    public void setDetalleCompraList(List<DetalleCompra> detalleCompraList) {
        this.detalleCompraList = detalleCompraList;
    }

    public List<Venta> getVentasDelCarrito() {
        return VentasDelCarrito;
    }

    public void setVentasDelCarrito(List<Venta> ventasDelCarrito) {
        VentasDelCarrito = ventasDelCarrito;
    }

    public DetalleCompra getDetalleCompra() {
        return detalleCompra;
    }

    public void setDetalleCompra(DetalleCompra detalleCompra) {
        this.detalleCompra = detalleCompra;
    }
}
