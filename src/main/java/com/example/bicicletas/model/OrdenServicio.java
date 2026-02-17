package com.example.bicicletas.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.UUID;

public class OrdenServicio implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private LocalDate fecha;
    private LocalTime hora;
    private Bicicleta bicicleta;
    private Mecanico mecanico;
    private String motivo;
    private String diagnostico;
    private String trabajo;
    private double costo;
    private EstadoOrden estado;

    public OrdenServicio(
            LocalDate fecha,
            LocalTime hora,
            Bicicleta bicicleta,
            Mecanico mecanico,
            String motivo,
            String diagnostico,
            String trabajo,
            double costo
    ) {
        this(UUID.randomUUID().toString(), fecha, hora, bicicleta, mecanico, motivo, diagnostico, trabajo, costo, EstadoOrden.PENDIENTE);
    }

    public OrdenServicio(
            LocalDate fecha,
            LocalTime hora,
            Bicicleta bicicleta,
            Mecanico mecanico,
            String motivo,
            String diagnostico,
            String trabajo,
            double costo,
            EstadoOrden estado
    ) {
        this(UUID.randomUUID().toString(), fecha, hora, bicicleta, mecanico, motivo, diagnostico, trabajo, costo, estado);
    }

    public OrdenServicio(
            String id,
            LocalDate fecha,
            LocalTime hora,
            Bicicleta bicicleta,
            Mecanico mecanico,
            String motivo,
            String diagnostico,
            String trabajo,
            double costo,
            EstadoOrden estado
    ) {
        this.id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        this.fecha = fecha;
        this.hora = hora;
        this.bicicleta = bicicleta;
        this.mecanico = mecanico;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.trabajo = trabajo;
        this.costo = costo;
        this.estado = estado == null ? EstadoOrden.PENDIENTE : estado;
    }

    public String getId() {
        if (id == null || id.isBlank()) {
            id = UUID.randomUUID().toString();
        }
        return id;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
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

    public EstadoOrden getEstado() {
        if (estado == null) {
            estado = EstadoOrden.PENDIENTE;
        }
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado == null ? EstadoOrden.PENDIENTE : estado;
    }

    public boolean puedeCambiarA(EstadoOrden nuevoEstado) {
        EstadoOrden actual = getEstado();
        if (nuevoEstado == null || actual == nuevoEstado) {
            return false;
        }

        return switch (actual) {
            case PENDIENTE -> nuevoEstado == EstadoOrden.EN_PROCESO;
            case EN_PROCESO -> nuevoEstado == EstadoOrden.FINALIZADO;
            case FINALIZADO -> false;
        };
    }

    public void actualizarEstado(EstadoOrden nuevoEstado) {
        if (!puedeCambiarA(nuevoEstado)) {
            throw new IllegalStateException(
                    "Transicion de estado invalida: " + getEstado().name() + " -> " + (nuevoEstado == null ? "null" : nuevoEstado.name())
            );
        }
        this.estado = nuevoEstado;
    }

    @Override
    public String toString() {
        return "OrdenServicio{" +
                "id='" + getId() + '\'' +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", bicicleta=" + bicicleta.getSerial() +
                ", mecanico=" + mecanico.getNombre() +
                ", motivo='" + motivo + '\'' +
                ", diagnostico='" + diagnostico + '\'' +
                ", trabajo='" + trabajo + '\'' +
                ", costo=" + costo +
                ", estado=" + getEstado().getEtiqueta() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrdenServicio that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
