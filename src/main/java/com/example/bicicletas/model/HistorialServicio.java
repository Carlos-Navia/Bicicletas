package com.example.bicicletas.model;

import java.io.Serializable;
import java.time.LocalDate;

public class HistorialServicio implements Serializable {
    private static final long serialVersionUID = 1L;

    private LocalDate fecha;
    private String motivo;
    private String diagnostico;
    private String trabajo;
    private double costo;
    private Bicicleta bicicleta;

    public HistorialServicio(LocalDate fecha, String motivo, String diagnostico, String trabajo, double costo, Bicicleta bicicleta) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.trabajo = trabajo;
        this.costo = costo;
        this.bicicleta = bicicleta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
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

    @Override
    public String toString() {
        return "HistorialServicio{" +
                "fecha=" + fecha +
                ", motivo='" + motivo + '\'' +
                ", diagnostico='" + diagnostico + '\'' +
                ", trabajo='" + trabajo + '\'' +
                ", costo=" + costo +
                ", bicicleta=" + bicicleta.getSerial() +
                '}';
    }
}
