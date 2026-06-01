package com.tuempresa.entradaseventos.EntradasEventos.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;
import lombok.*;

@Entity @Getter @Setter
public class Usuario extends Identificable {
    @Column(length=50) @Required
    String nombre;

    @Column(length=50) @Required
    String email;

    public enum Rol { ADMINISTRADOR, OPERADOR, PERSONAL_ACCESO, CLIENTE }
    @Required
    Rol rol;
}