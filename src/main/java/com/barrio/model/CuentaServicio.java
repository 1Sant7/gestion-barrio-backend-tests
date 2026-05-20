package com.barrio.model;

public class CuentaServicio {
    private Servicio servicio;
    private boolean activa;

    public CuentaServicio() {
    }

    public CuentaServicio(Servicio servicio, boolean activa) {
        this.servicio = servicio;
        this.activa = activa;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}
