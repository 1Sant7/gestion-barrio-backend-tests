package com.barrio.service;

import com.barrio.model.CuentaServicio;
import com.barrio.model.Gasto;
import com.barrio.model.Liquidacion;
import java.time.LocalDate;
import java.util.List;

public class LiquidacionService {
    public Liquidacion calcular(LocalDate inicio, LocalDate fin, List<CuentaServicio> cuentas, List<Gasto> gastos) {
        if (inicio == null || fin == null || inicio.isAfter(fin)) {
            throw new IllegalArgumentException("Fechas inválidas");
        }
        double totalServicios = cuentas.stream()
                .filter(CuentaServicio::isActiva)
                .mapToDouble(c -> c.getServicio().getCosto())
                .sum();
        double totalGastos = gastos.stream()
                .filter(Gasto::isCompensable)
                .mapToDouble(Gasto::getImporte)
                .sum();
        return new Liquidacion(inicio, fin, totalServicios + totalGastos);
    }
}
