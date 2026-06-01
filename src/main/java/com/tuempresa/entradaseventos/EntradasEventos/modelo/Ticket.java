package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;
import lombok.*;

@Entity @Getter @Setter
public class Ticket extends Identificable {

    @Column(length=100) @ReadOnly
    String codigoQR;

    public enum Estado { ACTIVO, UTILIZADO }

    @Required
    private Estado estado = Estado.ACTIVO; // Forma correcta de poner valor por defecto en Enums

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @ReadOnly // El ticket se crea desde la venta, no se debería cambiar manualmente la venta
    Venta venta;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @DescriptionsList(descriptionProperties="nombre")
    Localidad localidad;
}