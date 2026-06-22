package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import java.util.*;
import javax.persistence.*;

import org.openxava.annotations.*;
import lombok.*;

@Entity @Getter @Setter
public class Evento extends Identificable {

    @Column(length=100) @Required
    String nombre;

    @TextArea
    String descripcion;

    @Required
    @DefaultValueCalculator(org.openxava.calculators.CurrentDateCalculator.class)
    @Temporal(TemporalType.DATE)
    Date fecha;

    @Required
    @Stereotype("HORA")
    @Column(length=5)
    String hora;

    @Column(length=100) @Required
    String lugar;

    @OneToMany(mappedBy="evento", cascade=CascadeType.ALL)
    @ListProperties("nombre, capacidad, precio, stock")
    Collection<Localidad> localidades;
}