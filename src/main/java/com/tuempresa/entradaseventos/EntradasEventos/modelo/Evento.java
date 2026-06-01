package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import java.time.*;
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
    LocalDate fecha;

    @Required
    LocalTime hora;

    @Column(length=100) @Required
    String lugar;

    @OneToMany(mappedBy="evento", cascade=CascadeType.ALL)
    @ListProperties("nombre, capacidad, precio, stock")
    Collection<Localidad> localidades;
}