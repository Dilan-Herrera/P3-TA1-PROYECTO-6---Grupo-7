package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import java.util.*;
import java.math.*;
import javax.persistence.*;
import org.openxava.annotations.*;
import javax.validation.constraints.*;
import lombok.*;

@Entity @Getter @Setter
public class Cupon extends Identificable {

    @Column(length=10) @Required
    String codigo;

    @Required
    @Min(value=1, message="El descuento mínimo es 1%")
    @Max(value=100, message="El descuento no puede superar el 100%")
    @Digits(integer=3, fraction=2)
    BigDecimal porcentajeDescuento;

    @Required
    @Temporal(TemporalType.DATE)
    Date fechaVigencia;

    @Required
    boolean activo;
}