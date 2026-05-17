package com.example.turismopi.models;

import java.util.Date;

public class Compra {
    private int id_compra;
    private float costo_planes, total_cargos, total;
    private Date fecha_creacion;
    private Vendedor vendedor;
    private Cliente cliente;

    public int getId_compra() {
        return id_compra;
    }

    public void setId_compra(int id_compra) {
        this.id_compra = id_compra;
    }

    public float getCosto_planes() {
        return costo_planes;
    }

    public void setCosto_planes(float costo_planes) {
        this.costo_planes = costo_planes;
    }

    public float getTotal_cargos() {
        return total_cargos;
    }

    public void setTotal_cargos(float total_cargos) {
        this.total_cargos = total_cargos;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public Date getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(Date fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
