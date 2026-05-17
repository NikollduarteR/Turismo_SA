package com.example.turismopi.models;

import java.util.Date;

public class Vendedor {
    private String cedula,nombre,correo,username,password, tele1, tele2, rol;
    private Date fecha_nacimiento, fecha_modificacion, fecha_creacion;


    private boolean estado;

    public Vendedor() {}

    public Vendedor(String cedula, String nombre, String correo, String username, String password, String tele1, String tele2, Date fecha_nacimiento, Date fecha_modificacion, Date fecha_creacion,  boolean estado) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.username = username;
        this.password = password;
        this.tele1 = tele1;
        this.tele2 = tele2;
        this.fecha_nacimiento = fecha_nacimiento;
        this.fecha_modificacion = fecha_modificacion;
        this.fecha_creacion = fecha_creacion;
        this.estado= estado;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTele1() {
        return tele1;
    }

    public void setTele1(String tele1) {
        this.tele1 = tele1;
    }

    public String getTele2() {
        return tele2;
    }

    public void setTele2(String tele2) {
        this.tele2 = tele2;
    }

    public Date getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(Date fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public Date getFecha_modificacion() {
        return fecha_modificacion;
    }

    public void setFecha_modificacion(Date fecha_modificacion) {
        this.fecha_modificacion = fecha_modificacion;
    }

    public Date getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(Date fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }


    @Override
    public String toString() {
        return "Vendedor{" +
                "cedula='" + cedula + '\'' +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", tele1='" + tele1 + '\'' +
                ", tele2='" + tele2 + '\'' +
                ", rol='" + rol + '\'' +
                ", fecha_nacimiento=" + fecha_nacimiento +
                ", fecha_modificacion=" + fecha_modificacion +
                ", fecha_creacion=" + fecha_creacion +
                ", estado=" + estado +
                '}';
    }
}
