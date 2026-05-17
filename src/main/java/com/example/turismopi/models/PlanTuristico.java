package com.example.turismopi.models;

import java.sql.Date;

public class PlanTuristico {

    private Date fecha_creacion, fecha_modificacion;
    private int id_Planturistico, cantidadDias;
    private String titulo, descripcion, alimentacion, urlImagen;
    boolean estadoDelete,estado;


    public PlanTuristico(){

    }

    public PlanTuristico(Date fecha_creacion, Date fecha_modificacion, int id_Planturistico, int cantidadDias, String titulo, String descripcion, String alimentacion, String urlImagen, boolean estadoDelete, boolean estado) {
        this.fecha_creacion = fecha_creacion;
        this.fecha_modificacion = fecha_modificacion;
        this.id_Planturistico = id_Planturistico;
        this.cantidadDias = cantidadDias;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.alimentacion = alimentacion;
        this.urlImagen = urlImagen;
        this.estadoDelete = estadoDelete;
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

    public int getId_Planturistico() {
        return id_Planturistico;
    }

    public void setId_Planturistico(int id_Planturistico) {
        this.id_Planturistico = id_Planturistico;
    }

    public int getCantidadDias() {
        return cantidadDias;
    }

    public void setCantidadDias(int cantidadDias) {
        this.cantidadDias = cantidadDias;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAlimentacion() {
        return alimentacion;
    }

    public void setAlimentacion(String alimentacion) {
        this.alimentacion = alimentacion;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }

    public boolean isEstadoDelete() {
        return estadoDelete;
    }

    public void setEstadoDelete(boolean estadoDelete) {
        this.estadoDelete = estadoDelete;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "PlanTuristico{" +
                "fecha_creacion=" + fecha_creacion +
                ", fecha_modificacion=" + fecha_modificacion +
                ", id_Planturistico=" + id_Planturistico +
                ", cantidadDias=" + cantidadDias +
                ", titulo='" + titulo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", alimentacion='" + alimentacion + '\'' +
                ", urlImagen='" + urlImagen + '\'' +
                ", estadoDelete=" + estadoDelete +
                ", estado=" + estado +
                '}';
    }
}