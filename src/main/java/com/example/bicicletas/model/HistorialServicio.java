package com.example.bicicletas.model;

import java.time.LocalDate;

public class HistorialServicio {
    private LocalDate fecha;
    private String motivo;
    private String trabajo;
    private double costo;
    private Bicicleta bicicleta;

    // Constructor
    public HistorialServicio(LocalDate fecha, String motivo, String trabajo, double costo, Bicicleta bicicleta) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.trabajo = trabajo;
        this.costo = costo;
        this.bicicleta = bicicleta;
    }

    // Métodos getters
    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getTrabajo() {
        return trabajo;
    }

    public double getCosto() {
        return costo;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    // Otros métodos como toString(), equals(), hashCode() si es necesario
    @Override
    public String toString() {
        return "HistorialServicio{" +
                "fecha=" + fecha +
                ", motivo='" + motivo + '\'' +
                ", trabajo='" + trabajo + '\'' +
                ", costo=" + costo +
                ", bicicleta=" + bicicleta.getSerial() +
                '}';
    }
}
