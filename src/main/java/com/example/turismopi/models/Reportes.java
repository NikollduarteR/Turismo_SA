package com.example.turismopi.models;

public class Reportes {

 //------------------------consulta 7: reporte plan turistico que los clientes mas compraron-----------------------

    // atributos consulta 7
    private String NombreActividad;
    private int NumeroDeCompras;

    // atributos consulta 8

   // -----consulta 8: Un consolidado de la cantidad de planes turísticos que más se vendieron en un mes específico.----------

    private String NombrePlan;
    private int Ventas;


 // Atributos consulta 9

    private String nombreVendedor, cedulaVendedor;

    private int VentasVendedor;


    //Atributos consulta 10

    private int idPlan, asociados;

    private String PlanNombre;






    //Top numeros
    private int top;

    public String getNombreActividad() {
        return NombreActividad;
    }

    public void setNombreActividad(String nombreActividad) {
        NombreActividad = nombreActividad;
    }

    public int getNumeroDeCompras() {
        return NumeroDeCompras;
    }

    public void setNumeroDeCompras(int numeroDeCompras) {
        NumeroDeCompras = numeroDeCompras;
    }


    //atributo consulta 8
    public String getNombrePlan() {
        return NombrePlan;
    }

    public void setNombrePlan(String nombrePlan) {
        NombrePlan = nombrePlan;
    }

    public int getVentas() {
        return Ventas;
    }

    public void setVentas(int ventas) {
        Ventas = ventas;
    }

    public int getTop() {
        return top;
    }

    public void setTop(int top) {
        this.top = top;
    }

    public String getNombreVendedor() {
        return nombreVendedor;
    }

    public void setNombreVendedor(String nombreVendedor) {
        this.nombreVendedor = nombreVendedor;
    }

    public String getCedulaVendedor() {
        return cedulaVendedor;
    }

    public void setCedulaVendedor(String cedulaVendedor) {
        this.cedulaVendedor = cedulaVendedor;
    }

    public int getVentasVendedor() {
        return VentasVendedor;
    }

    public int getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(int idPlan) {
        this.idPlan = idPlan;
    }

    public int getAsociados() {
        return asociados;
    }

    public void setAsociados(int asociados) {
        this.asociados = asociados;
    }

    public void setVentasVendedor(int ventasVendedor) {
        VentasVendedor = ventasVendedor;
    }

    public String getPlanNombre() {
        return PlanNombre;
    }

    public void setPlanNombre(String planNombre) {
        PlanNombre = planNombre;
    }

    @Override
    public String toString() {
        return "Reportes{" +
                "NombreActividad='" + NombreActividad + '\'' +
                ", NumeroDeCompras=" + NumeroDeCompras +
                ", NombrePlan='" + NombrePlan + '\'' +
                ", Ventas=" + Ventas +
                ", top=" + top +
                '}';
    }
}
