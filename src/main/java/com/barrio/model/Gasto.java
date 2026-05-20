package com.barrio.model;

public class Gasto {
    private double importe;
    private boolean compensable;

    public Gasto() {
    }

    public Gasto(double importe, boolean compensable) {
        this.importe = importe;
        this.compensable = compensable;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public boolean isCompensable() {
        return compensable;
    }

    public void setCompensable(boolean compensable) {
        this.compensable = compensable;
    }
}
