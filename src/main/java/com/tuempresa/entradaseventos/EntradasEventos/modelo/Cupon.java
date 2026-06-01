package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import java.time.*;
import java.math.*;
import javax.persistence.*;

import org.openxava.annotations.*;
import lombok.*;

@Entity @Getter @Setter
public class Cupon extends Identificable {
    @Column(length=10) @Required
    String codigo;

    @Required
    BigDecimal porcentajeDescuento;

    @Required
    LocalDate fechaVigencia;

    @Required
    boolean activo;
}