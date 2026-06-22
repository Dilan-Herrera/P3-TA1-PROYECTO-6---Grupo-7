package com.tuempresa.entradaseventos.modelo;

import static org.junit.Assert.*;
import org.junit.Test;
import java.math.BigDecimal;

public class TicketTest {

    @Test
    public void testCalcularPrecioBajoSinCupon() {
        // Simulación manual del algoritmo (Unit Test)
        BigDecimal precioBase = new BigDecimal("40.00");
        BigDecimal montoFinal;

        // Lógica: < 50 suma 5.00
        if (precioBase.compareTo(new BigDecimal("50")) < 0) {
            montoFinal = precioBase.add(new BigDecimal("5.00"));
        } else {
            montoFinal = precioBase.add(new BigDecimal("2.00"));
        }

        assertEquals(new BigDecimal("45.00"), montoFinal);
    }
}