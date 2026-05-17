package com.example.turismopi.models;

import java.util.List;

public class Venta {

    private PlanTuristico planTuristico;
    private List<PuntoVisita> listaDePuntosDeVisitasAsociado;
    private List<Tarifa> ListaDelaTarifas;
    private DetalleCompra detalleCompra;




    public Venta(){


    }

    public Venta(PlanTuristico planTuristico, List<PuntoVisita> listaDePuntosDeVisitasAsociado, List<Tarifa> listaDelaTarifas, DetalleCompra detalleCompra) {
        this.planTuristico = planTuristico;
        this.listaDePuntosDeVisitasAsociado = listaDePuntosDeVisitasAsociado;
        ListaDelaTarifas = listaDelaTarifas;
        this.detalleCompra = detalleCompra;
    }

    public DetalleCompra getDetalleCompra() {
        return detalleCompra;
    }

    public void setDetalleCompra(DetalleCompra detalleCompra) {
        this.detalleCompra = detalleCompra;
    }

    public PlanTuristico getPlanTuristico() {
        return planTuristico;
    }

    public void setPlanTuristico(PlanTuristico planTuristico) {
        this.planTuristico = planTuristico;
    }

    public List<PuntoVisita> getListaDePuntosDeVisitasAsociado() {
        return listaDePuntosDeVisitasAsociado;
    }

    public void setListaDePuntosDeVisitasAsociado(List<PuntoVisita> listaDePuntosDeVisitasAsociado) {
        this.listaDePuntosDeVisitasAsociado = listaDePuntosDeVisitasAsociado;
    }

    public List<Tarifa> getListaDelaTarifas() {
        return ListaDelaTarifas;
    }

    public void setListaDelaTarifas(List<Tarifa> listaDelaTarifas) {
        ListaDelaTarifas = listaDelaTarifas;
    }

    @Override
    public String toString() {
        return "Venta{" +
                "planTuristico=" + planTuristico +
                ", listaDePuntosDeVisitasAsociado=" + listaDePuntosDeVisitasAsociado +
                ", ListaDelaTarifas=" + ListaDelaTarifas +
                ", detalleCompra=" + detalleCompra +
                '}';
    }
}
