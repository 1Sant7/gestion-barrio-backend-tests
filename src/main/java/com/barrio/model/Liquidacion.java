package com.barrio.model;

import java.time.LocalDate;

public class Liquidacion {
    private LocalDate inicio;
    private LocalDate fin;
    private double total;

    public Liquidacion() {
    }

    public Liquidacion(LocalDate inicio, LocalDate fin, double total) {
        this.inicio = inicio;
        this.fin = fin;
        this.total = total;
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public void setInicio(LocalDate inicio) {
        this.inicio = inicio;
    }

    public LocalDate getFin() {
        return fin;
    }

    public void setFin(LocalDate fin) {
        this.fin = fin;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
