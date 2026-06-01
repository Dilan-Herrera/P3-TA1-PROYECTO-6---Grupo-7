package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;
import java.math.*;

@Entity @Getter @Setter
public class Localidad extends Identificable {
    @Column(length=50) @Required
    String nombre;

    @Required
    int capacidad;

    @Required @Money
    BigDecimal precio;

    @Required
    int stock; // Entradas disponibles

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @DescriptionsList
    Evento evento;
}