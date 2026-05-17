package com.example.turismopi.models;

import java.util.Date;

public class DetalleCompra {
    private int id_detalle, cant_personas;
    private float valor_plan, valor_alimentacion, total_detalle;
    private int IDcompra;
    private PlanTuristico plan;
    private Date Fecha_inicioViaje;


    public int getId_detalle() {
        return id_detalle;
    }

    public void setId_detalle(int id_detalle) {
        this.id_detalle = id_detalle;
    }

    public int getCant_personas() {
        return cant_personas;
    }

    public void setCant_personas(int cant_personas) {
        this.cant_personas = cant_personas;
    }

    public float getValor_plan() {
        return valor_plan;
    }

    public void setValor_plan(float valor_plan) {
        this.valor_plan = valor_plan;
    }

    public float getValor_alimentacion() {
        return valor_alimentacion;
    }

    public void setValor_alimentacion(float valor_alimentacion) {
        this.valor_alimentacion = valor_alimentacion;
    }

    public float getTotal_detalle() {
        return total_detalle;
    }

    public void setTotal_detalle(float total_detalle) {
        this.total_detalle = total_detalle;
    }

    public int getIDcompra() {
        return IDcompra;
    }

    public void setIDcompra(int IDcompra) {
        this.IDcompra = IDcompra;
    }

    public PlanTuristico getPlan() {
        return plan;
    }

    public void setPlan(PlanTuristico plan) {
        this.plan = plan;
    }

    public Date getFecha_inicioViaje() {
        return Fecha_inicioViaje;
    }

    public void setFecha_inicioViaje(Date fecha_inicioViaje) {
        Fecha_inicioViaje = fecha_inicioViaje;
    }


    @Override
    public String toString() {
        return "DetalleCompra{" +
                "id_detalle=" + id_detalle +
                ", cant_personas=" + cant_personas +
                ", valor_plan=" + valor_plan +
                ", valor_alimentacion=" + valor_alimentacion +
                ", total_detalle=" + total_detalle +
                ", IDcompra=" + IDcompra +
                ", plan=" + plan +
                ", Fecha_inicioViaje=" + Fecha_inicioViaje +
                '}';
    }
}
