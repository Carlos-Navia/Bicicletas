package com.example.bicicletas.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class OrdenServicio {

    private LocalDate fecha;
    private LocalTime hora;
    private Bicicleta bicicleta;
    private Mecanico mecanico;
    private String motivo;
    private String diagnostico;
    private String trabajo;
    private double costo;

    public OrdenServicio(LocalDate fecha, LocalTime hora, Bicicleta bicicleta, Mecanico mecanico,
                         String motivo, String diagnostico, String trabajo, double costo) {
        this.fecha = fecha;
        this.hora = hora;
        this.bicicleta = bicicleta;
        this.mecanico = mecanico;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.trabajo = trabajo;
        this.costo = costo;
    }

    public Bicicleta getBicicleta() { return bicicleta; }
    public LocalDate getFecha() { return fecha; }
    public Mecanico getMecanico() { return mecanico; }
    public double getCosto() { return costo; }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getMotivo() { return motivo; }
    public String getDiagnostico() { return diagnostico; }
    public String getTrabajo() { return trabajo; }

    @Override
    public String toString() {
        return "OrdenServicio{" +
                "fecha=" + fecha +
                ", hora=" + hora +
                ", bicicleta=" + bicicleta.getSerial() +
                ", mecanico=" + mecanico.getNombre() +
                ", motivo='" + motivo + '\'' +
                ", diagnostico='" + diagnostico + '\'' +
                ", trabajo='" + trabajo + '\'' +
                ", costo=" + costo +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrdenServicio that = (OrdenServicio) o;
        return bicicleta.equals(that.bicicleta) && fecha.equals(that.fecha);
    }

    @Override
    public int hashCode() {
        return bicicleta.hashCode() + fecha.hashCode();
    }
}
