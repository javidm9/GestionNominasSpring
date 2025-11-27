package com.company.webappgestion.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "empleados")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Empleado {

    @Id
    @Column(name = "dni", length = 9)
    private String dni;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "sexo")
    private char sexo;

    @Column(name = "categoria")
    private int categoria;

    @Column(name = "anyos")
    private int anyos;

    //Lombok se hace cargo de los getters, setters y constructores
}