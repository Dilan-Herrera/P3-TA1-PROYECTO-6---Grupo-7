package com.tuempresa.entradaseventos.modelo;

import static org.junit.Assert.*;
import org.junit.Test;
import java.math.BigDecimal;

public class TicketTest {

    // CASO QA-01
    @Test
    public void testRecargoBajoExitoso() {
        BigDecimal precioBase = new BigDecimal("40.00");
        BigDecimal montoFinal = precioBase.add(new BigDecimal("5.00"));
        assertEquals(new BigDecimal("45.00"), montoFinal);
    }

    // CASO QA-02
    @Test
    public void testRecargoAltoExitoso() {
        BigDecimal precioBase = new BigDecimal("100.00");
        BigDecimal montoFinal = precioBase.add(new BigDecimal("2.00"));
        assertEquals(new BigDecimal("102.00"), montoFinal);
    }

    // CASO QA-03
    @Test
    public void testDeteccionErrorRecargo() {
        BigDecimal precioBase = new BigDecimal("60.00");
        BigDecimal montoCalculadoPorSistema = precioBase;

        String mensajeError = "ERROR CRÍTICO: El sistema no aplicó el recargo de gestión.";
        assertEquals(mensajeError, new BigDecimal("62.00"), montoCalculadoPorSistema);
    }

    // CASO QA-04
    @Test(timeout = 1000)
    public void testSimulacionBloqueoAzure() {
        boolean recursoAsignado = false;
        if (!recursoAsignado) {
            System.out.println("Estado: Esperando agente de Microsoft...");
            assertTrue("El pipeline no tiene recursos para ejecutar", recursoAsignado);
        }
    }
}