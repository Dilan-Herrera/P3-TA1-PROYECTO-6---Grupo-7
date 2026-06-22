package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;
import java.math.*;

@Entity @Getter @Setter
public class Ticket extends Identificable {

    @Column(length=100)
    String codigoQR;

    public enum Estado { ACTIVO, UTILIZADO }
    @Required
    private Estado estado = Estado.ACTIVO;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @DescriptionsList(descriptionProperties="fecha")
    Venta venta;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @DescriptionsList(descriptionProperties="nombre")
    Localidad localidad;

    @Money
    @ReadOnly
    @Depends("localidad, venta.cupon")
    BigDecimal precioFinal;


    public BigDecimal getPrecioFinal() {

        if (localidad == null || localidad.getPrecio() == null)

            return BigDecimal.ZERO;

        BigDecimal precioBase = localidad.getPrecio();
        BigDecimal montoConDescuento = precioBase;

        if (venta != null && venta.getCupon() != null && venta.getCupon().isActivo()) {

            BigDecimal porc = venta.getCupon().getPorcentajeDescuento();

            if (porc != null && porc.compareTo(BigDecimal.ZERO) > 0) {

                BigDecimal descuento = precioBase.multiply(porc).divide(new BigDecimal("100"));
                montoConDescuento = precioBase.subtract(descuento);
            }
        }

        BigDecimal precioFinalCalculado;

        if (montoConDescuento.compareTo(new BigDecimal("50")) < 0) {

            precioFinalCalculado = montoConDescuento.add(new BigDecimal("5.00"));

        } else {

            precioFinalCalculado = montoConDescuento.add(new BigDecimal("2.00"));
        }

        return precioFinalCalculado;
    }
}