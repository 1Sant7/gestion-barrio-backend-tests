package com.barrio.service;

import com.barrio.model.CuentaServicio;
import com.barrio.model.Gasto;
import com.barrio.model.Servicio;
import com.barrio.model.Liquidacion;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LiquidacionServiceTest {

    private final LiquidacionService service = new LiquidacionService();

    @Test
    void deberiaCalcularLiquidacionConServiciosActivosYGastosCompensables() {
        LocalDate inicio = LocalDate.of(2025, 1, 1);
        LocalDate fin = LocalDate.of(2025, 1, 31);

        List<CuentaServicio> cuentas = List.of(
                new CuentaServicio(new Servicio(100.0), true),
                new CuentaServicio(new Servicio(50.0), false),
                new CuentaServicio(new Servicio(25.0), true)
        );

        List<Gasto> gastos = List.of(
                new Gasto(20.0, true),
                new Gasto(10.0, false),
                new Gasto(5.0, true)
        );

        Liquidacion liquidacion = service.calcular(inicio, fin, cuentas, gastos);

        assertNotNull(liquidacion);
        assertEquals(inicio, liquidacion.getInicio());
        assertEquals(fin, liquidacion.getFin());
        assertEquals(150.0, liquidacion.getTotal(), 0.0001);
    }

    @Test
    void deberiaLanzarErrorCuandoLaFechaEsInvalida() {
        LocalDate inicio = LocalDate.of(2025, 2, 1);
        LocalDate fin = LocalDate.of(2025, 1, 31);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.calcular(inicio, fin, List.of(), List.of()));

        assertEquals("Fechas inválidas", ex.getMessage());
    }
}
