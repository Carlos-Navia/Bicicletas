package com.example.bicicletas.service;

import com.example.bicicletas.model.Bicicleta;
import com.example.bicicletas.model.Cliente;
import com.example.bicicletas.model.EstadoOrden;
import com.example.bicicletas.model.HistorialServicio;
import com.example.bicicletas.model.Mecanico;
import com.example.bicicletas.model.OrdenServicio;
import com.example.bicicletas.repository.DataStore;
import com.example.bicicletas.repository.DataStorePersistence;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

public class TallerService {
    private static final Pattern IDENTIFICACION_PATTERN = Pattern.compile("^[A-Za-z0-9-]{5,20}$");
    private static final Pattern TELEFONO_PATTERN = Pattern.compile("^\\+?[0-9]{7,15}$");

    public List<Cliente> listarClientes() {
        return List.copyOf(DataStore.clientes);
    }

    public List<Bicicleta> listarBicicletas() {
        return List.copyOf(DataStore.bicicletas);
    }

    public List<Mecanico> listarMecanicos() {
        return List.copyOf(DataStore.mecanicos);
    }

    public List<OrdenServicio> listarOrdenes() {
        return List.copyOf(DataStore.ordenes);
    }

    public Cliente registrarCliente(String nombre, String identificacion, String telefono, String direccion) {
        validarTexto(nombre, "nombre", 2, 120);
        validarIdentificacion(identificacion);
        validarTelefono(telefono);
        validarTexto(direccion, "direccion", 5, 200);

        boolean existe = DataStore.clientes.stream()
                .anyMatch(c -> c.getIdentificacion().equalsIgnoreCase(identificacion.trim()));
        if (existe) {
            throw new IllegalArgumentException("Ya existe un cliente con esa identificacion.");
        }

        Cliente cliente = new Cliente(
                nombre.trim(),
                identificacion.trim(),
                telefono.trim(),
                direccion.trim()
        );
        DataStore.clientes.add(cliente);
        DataStorePersistence.save();
        return cliente;
    }

    public Bicicleta registrarBicicleta(
            String serial,
            String marca,
            String tipo,
            String color,
            int anio,
            Cliente cliente
    ) {
        validarTexto(serial, "serial", 3, 50);
        validarTexto(marca, "marca", 2, 80);
        validarTexto(tipo, "tipo", 2, 40);
        validarTexto(color, "color", 2, 40);
        validarAnio(anio);
        Objects.requireNonNull(cliente, "Debe seleccionar un cliente.");

        boolean serialDuplicado = DataStore.bicicletas.stream()
                .anyMatch(b -> b.getSerial().equalsIgnoreCase(serial.trim()));
        if (serialDuplicado) {
            throw new IllegalArgumentException("Ya existe una bicicleta con ese serial.");
        }

        Bicicleta bicicleta = new Bicicleta(
                serial.trim(),
                marca.trim(),
                tipo.trim(),
                color.trim(),
                anio,
                cliente
        );
        DataStore.bicicletas.add(bicicleta);
        DataStorePersistence.save();
        return bicicleta;
    }

    public Mecanico registrarMecanico(String nombre, String especialidad, String codigo) {
        validarTexto(nombre, "nombre", 2, 120);
        validarTexto(especialidad, "especialidad", 3, 80);
        validarTexto(codigo, "codigo", 3, 40);

        boolean codigoDuplicado = DataStore.mecanicos.stream()
                .anyMatch(m -> m.getCodigo().equalsIgnoreCase(codigo.trim()));
        if (codigoDuplicado) {
            throw new IllegalArgumentException("Ya existe un mecanico con ese codigo.");
        }

        Mecanico mecanico = new Mecanico(nombre.trim(), especialidad.trim(), codigo.trim());
        DataStore.mecanicos.add(mecanico);
        DataStorePersistence.save();
        return mecanico;
    }

    public OrdenServicio crearOrden(
            LocalDate fechaIngreso,
            Bicicleta bicicleta,
            Mecanico mecanico,
            String motivo,
            String diagnostico,
            String trabajo,
            double costo
    ) {
        Objects.requireNonNull(fechaIngreso, "La fecha de ingreso es obligatoria.");
        Objects.requireNonNull(bicicleta, "Debe seleccionar una bicicleta.");
        Objects.requireNonNull(mecanico, "Debe seleccionar un mecanico.");
        validarTexto(motivo, "motivo", 3, 200);
        validarTexto(diagnostico, "diagnostico", 3, 3000);
        validarTexto(trabajo, "trabajo", 3, 3000);
        if (costo <= 0) {
            throw new IllegalArgumentException("El costo debe ser mayor a 0.");
        }

        OrdenServicio orden = new OrdenServicio(
                fechaIngreso,
                LocalTime.now(),
                bicicleta,
                mecanico,
                motivo.trim(),
                diagnostico.trim(),
                trabajo.trim(),
                costo
        );
        DataStore.ordenes.add(orden);
        DataStore.historialServicios.add(
                new HistorialServicio(
                        fechaIngreso,
                        motivo.trim(),
                        diagnostico.trim(),
                        trabajo.trim(),
                        costo,
                        bicicleta
                )
        );
        DataStorePersistence.save();
        return orden;
    }

    public void actualizarEstadoOrden(OrdenServicio orden, EstadoOrden nuevoEstado) {
        Objects.requireNonNull(orden, "Debe seleccionar una orden.");
        Objects.requireNonNull(nuevoEstado, "Debe seleccionar un estado.");
        orden.actualizarEstado(nuevoEstado);
        DataStorePersistence.save();
    }

    public List<HistorialServicio> historialPorSerial(String serial) {
        validarTexto(serial, "serial", 3, 50);
        return DataStore.historialServicios.stream()
                .filter(h -> h.getBicicleta().getSerial().equalsIgnoreCase(serial.trim()))
                .toList();
    }

    public List<OrdenServicio> ordenesPorFecha(LocalDate fecha) {
        Objects.requireNonNull(fecha, "Debe seleccionar una fecha.");
        return DataStore.ordenes.stream()
                .filter(o -> o.getFecha().equals(fecha))
                .toList();
    }

    public Optional<Bicicleta> buscarBicicletaPorSerial(String serial) {
        if (serial == null || serial.isBlank()) {
            return Optional.empty();
        }
        return DataStore.bicicletas.stream()
                .filter(b -> b.getSerial().equalsIgnoreCase(serial.trim()))
                .findFirst();
    }

    private void validarTexto(String valor, String campo, int min, int max) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
        }
        String normalizado = valor.trim();
        if (normalizado.length() < min || normalizado.length() > max) {
            throw new IllegalArgumentException("El campo " + campo + " debe tener entre " + min + " y " + max + " caracteres.");
        }
    }

    private void validarIdentificacion(String identificacion) {
        validarTexto(identificacion, "identificacion", 5, 20);
        if (!IDENTIFICACION_PATTERN.matcher(identificacion.trim()).matches()) {
            throw new IllegalArgumentException("La identificacion solo permite letras, numeros y guiones.");
        }
    }

    private void validarTelefono(String telefono) {
        validarTexto(telefono, "telefono", 7, 15);
        if (!TELEFONO_PATTERN.matcher(telefono.trim()).matches()) {
            throw new IllegalArgumentException("El telefono debe contener solo digitos y opcionalmente '+' al inicio.");
        }
    }

    private void validarAnio(int anio) {
        int actual = LocalDate.now().getYear();
        if (anio < 1900 || anio > actual + 1) {
            throw new IllegalArgumentException("El anio debe estar entre 1900 y " + (actual + 1) + ".");
        }
    }
}
