package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import java.util.*;
import java.math.*;
import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;

@Entity @Getter @Setter
@View(members="fecha, usuario, cupon; tickets; total")
public class Venta extends Identificable {

    @Required
    @DefaultValueCalculator(org.openxava.calculators.CurrentDateCalculator.class)
    Date fecha;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @DescriptionsList(descriptionProperties="nombre")
    Usuario usuario;

    @ManyToOne(fetch=FetchType.LAZY)
    @DescriptionsList(descriptionProperties="codigo")
    Cupon cupon;

    @OneToMany(mappedBy="venta", cascade=CascadeType.ALL)
    @ListProperties("localidad.nombre, precioFinal, estado")
    Collection<Ticket> tickets;

    @ReadOnly
    @Money
    @Calculation("sum(tickets.precioFinal)")
    BigDecimal total;
}