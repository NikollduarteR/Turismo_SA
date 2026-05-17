package com.example.turismopi.models;

public class Ciudad {
    private int id_ciudad;
    private String nombre;
    private Departamento id_departamento;

    public Ciudad(){

    }

    public Ciudad(int id_ciudad, String nombre,  Departamento id_departamento) {
        this.id_ciudad = id_ciudad;
        this.nombre = nombre;
        this.id_departamento = id_departamento;
    }


    public int getId_ciudad() {
        return id_ciudad;
    }

    public void setId_ciudad(int id_ciudad) {
        this.id_ciudad = id_ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Departamento getId_departamento() {
        return id_departamento;
    }

    public void setId_departamento(Departamento id_departamento) {
        this.id_departamento = id_departamento;
    }

    @Override
    public String toString() {
        return "Ciudad{" +
                "id_ciudad=" + id_ciudad +
                ", nombre='" + nombre + '\'' +
                ", id_departamento=" + id_departamento +
                '}';
    }
}
