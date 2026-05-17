package com.example.turismopi.models;

public class Plan_Punto {

    private int id_PlanPuntoVisita;
    private PlanTuristico planTuristico;
    private PuntoVisita puntoVisita;

    public int getId_PlanPuntoVisita() {
        return id_PlanPuntoVisita;
    }

    public void setId_PlanPuntoVisita(int id_PlanPuntoVisita) {
        this.id_PlanPuntoVisita = id_PlanPuntoVisita;
    }

    public PlanTuristico getPlanTuristico() {
        return planTuristico;
    }

    public void setPlanTuristico(PlanTuristico planTuristico) {
        this.planTuristico = planTuristico;
    }

    public PuntoVisita getPuntoVisita() {
        return puntoVisita;
    }

    public void setPuntoVisita(PuntoVisita puntoVisita) {
        this.puntoVisita = puntoVisita;
    }


    @Override
    public String toString() {
        return "Plan_Punto{" +
                "id_PlanPuntoVisita=" + id_PlanPuntoVisita +
                ", planTuristico=" + planTuristico +
                ", puntoVisita=" + puntoVisita +
                '}';
    }

}
