package com.example.bicicletas.model;

import java.io.Serializable;

public class Mecanico implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String especialidad;
    private String codigo;

    public Mecanico(String nombre, String especialidad, String codigo) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.codigo = codigo;
    }

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public String getCodigo() { return codigo; }

    @Override
    public String toString() {
        return "Mecanico{" +
                "nombre='" + nombre + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", codigo='" + codigo + '\'' +
                '}';
    }
}
