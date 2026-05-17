package com.example.turismopi.models;

import java.util.Date;

public class Tarifa {
    private float costo;
    private String id_temporada;

    boolean estado;
    private Date fecha_creacion, fecha_modificacion, fecha_inicio, fecha_fin;
    private PlanTuristico id_plan;

    public Tarifa(){

    }

    public Tarifa(float costo, String id_temporada, boolean estado, Date fecha_creacion, Date fecha_modificacion, Date fecha_inicio, Date fecha_fin, PlanTuristico id_plan) {
        this.costo = costo;
        this.id_temporada = id_temporada;
        this.estado = estado;
        this.fecha_creacion = fecha_creacion;
        this.fecha_modificacion = fecha_modificacion;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.id_plan = id_plan;
    }

    public float getCosto() {
        return costo;
    }

    public void setCosto(float costo) {
        this.costo = costo;
    }

    public String getId_temporada() {
        return id_temporada;
    }

    public void setId_temporada(String id_temporada) {
        this.id_temporada = id_temporada;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Date getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(Date fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public Date getFecha_modificacion() {
        return fecha_modificacion;
    }

    public void setFecha_modificacion(Date fecha_modificacion) {
        this.fecha_modificacion = fecha_modificacion;
    }

    public Date getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(Date fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public Date getFecha_fin() {
        return fecha_fin;
    }

    public void setFecha_fin(Date fecha_fin) {
        this.fecha_fin = fecha_fin;
    }

    public PlanTuristico getId_plan() {
        return id_plan;
    }

    public void setId_plan(PlanTuristico id_plan) {
        this.id_plan = id_plan;
    }

    @Override
    public String toString() {
        return "Tarifa{" +
                "costo=" + costo +
                ", id_temporada='" + id_temporada + '\'' +
                ", estado=" + estado +
                ", fecha_creacion=" + fecha_creacion +
                ", fecha_modificacion=" + fecha_modificacion +
                ", fecha_inicio=" + fecha_inicio +
                ", fecha_fin=" + fecha_fin +
                ", id_plan=" + id_plan +
                '}';
    }
}
