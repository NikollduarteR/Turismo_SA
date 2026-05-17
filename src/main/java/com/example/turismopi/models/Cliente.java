package com.example.turismopi.models;

import java.util.Date;

public class Cliente {

    private String cedula, nombre, correo, telPersonContact, nombrePersonContact, quienCreo, telefono1, telefono2;
    private Vendedor vendedor;
    private boolean estado;
    private Date fechNacimiento, fechModificacion, fechCreacion;

    public Cliente(){}

    public Cliente(String cedula, String nombre, String correo, String telPersonContact, String nombrePersonContact, String quienCreo, String telefono1, String telefono2, Vendedor vendedor, boolean estado, Date fechNacimiento, Date fechModificacion, Date fechCreacion) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.telPersonContact = telPersonContact;
        this.nombrePersonContact = nombrePersonContact;
        this.quienCreo = quienCreo;
        this.telefono1 = telefono1;
        this.telefono2 = telefono2;
        this.vendedor = vendedor;
        this.estado = estado;
        this.fechNacimiento = fechNacimiento;
        this.fechModificacion = fechModificacion;
        this.fechCreacion = fechCreacion;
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

    public String getTelPersonContact() {
        return telPersonContact;
    }

    public void setTelPersonContact(String telPersonContact) {
        this.telPersonContact = telPersonContact;
    }

    public String getNombrePersonContact() {
        return nombrePersonContact;
    }

    public void setNombrePersonContact(String nombrePersonContact) {
        this.nombrePersonContact = nombrePersonContact;
    }

    public String getQuienCreo() {
        return quienCreo;
    }

    public void setQuienCreo(String quienCreo) {
        this.quienCreo = quienCreo;
    }

    public String getTelefono1() {
        return telefono1;
    }

    public void setTelefono1(String telefono1) {
        this.telefono1 = telefono1;
    }

    public String getTelefono2() {
        return telefono2;
    }

    public void setTelefono2(String telefono2) {
        this.telefono2 = telefono2;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Date getFechNacimiento() {
        return fechNacimiento;
    }

    public void setFechNacimiento(Date fechNacimiento) {
        this.fechNacimiento = fechNacimiento;
    }

    public Date getFechModificacion() {
        return fechModificacion;
    }

    public void setFechModificacion(Date fechModificacion) {
        this.fechModificacion = fechModificacion;
    }

    public Date getFechCreacion() {
        return fechCreacion;
    }

    public void setFechCreacion(Date fechCreacion) {
        this.fechCreacion = fechCreacion;
    }
}
