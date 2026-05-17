package com.example.turismopi.models;

public class Departamento {
    private int id_departamento;
    private String nombre;


    public Departamento(){

    }
    public Departamento(String nombre, int id_departamento){
        this.nombre = nombre;
        this.id_departamento = id_departamento;
    }

    public int getId_departamento() {
        return id_departamento;
    }

    public void setId_departamento(int id_departamento) {
        this.id_departamento = id_departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String toString() {
        return "Departamento{" +
                "id_departamento=" + id_departamento +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
