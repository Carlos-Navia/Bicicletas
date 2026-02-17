package com.example.bicicletas.model;

import java.io.Serializable;

public class Bicicleta implements Serializable {
    private static final long serialVersionUID = 1L;

    private String serial;
    private String marca;
    private String tipo;
    private String color;
    private int anio;
    private Cliente cliente;

    public Bicicleta(String serial, String marca, String tipo, String color, int anio, Cliente cliente) {
        this.serial = serial;
        this.marca = marca;
        this.tipo = tipo;
        this.color = color;
        this.anio = anio;
        this.cliente = cliente;
    }

    public String getSerial() { return serial; }
    public Cliente getCliente() { return cliente; }
    public String getMarca() { return marca; }
    public String getTipo() { return tipo; }
    public String getColor() { return color; }
    public int getAnio() { return anio; }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "serial='" + serial + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", color='" + color + '\'' +
                ", anio=" + anio +
                ", cliente=" + cliente.getNombre() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bicicleta bicicleta = (Bicicleta) o;
        return serial.equals(bicicleta.serial);
    }

    @Override
    public int hashCode() {
        return serial.hashCode();
    }
}
