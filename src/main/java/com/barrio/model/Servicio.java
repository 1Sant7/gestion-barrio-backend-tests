package com.barrio.model;

public class Servicio {
    private double costo;

    public Servicio() {
    }

    public Servicio(double costo) {
        this.costo = costo;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }
}
