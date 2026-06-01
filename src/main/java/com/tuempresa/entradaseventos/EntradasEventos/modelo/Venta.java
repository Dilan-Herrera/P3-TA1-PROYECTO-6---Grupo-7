package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import java.time.*;
import java.util.*;
import java.math.*;
import javax.persistence.*;

import org.openxava.annotations.*;
import lombok.*;

@Entity @Getter @Setter
@View(members="fecha, usuario, cupon; tickets; total")
public class Venta extends Identificable {

    @Required
    @DefaultValueCalculator(org.openxava.calculators.CurrentLocalDateCalculator.class)
    LocalDate fecha;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @DescriptionsList(descriptionProperties="nombre")
    Usuario usuario;

    @ManyToOne(fetch=FetchType.LAZY)
    @DescriptionsList(descriptionProperties="codigo")
    Cupon cupon;

    @OneToMany(mappedBy="venta", cascade=CascadeType.ALL)
    @ListProperties("localidad.evento.nombre, localidad.nombre, estado")
    Collection<Ticket> tickets;

    @ReadOnly
    @Money
    @Calculation("sum(tickets.localidad.precio)") // Suma el precio de la localidad de cada ticket
    BigDecimal total;
}