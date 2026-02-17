package com.example.bicicletas.repository;

import com.example.bicicletas.model.Bicicleta;
import com.example.bicicletas.model.Cliente;
import com.example.bicicletas.model.HistorialServicio;
import com.example.bicicletas.model.Mecanico;
import com.example.bicicletas.model.OrdenServicio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public final class DataStorePersistence {
    private static final Path DATA_DIR = Paths.get(System.getProperty("user.home"), ".bicicletas");
    private static final Path DATA_FILE = DATA_DIR.resolve("datastore.bin");

    private DataStorePersistence() {
    }

    public static void load() {
        if (!isEnabled()) {
            return;
        }

        if (!Files.exists(DATA_FILE)) {
            return;
        }

        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(DATA_FILE))) {
            Snapshot snapshot = (Snapshot) in.readObject();
            DataStore.clientes = new ArrayList<>(snapshot.clientes);
            DataStore.bicicletas = new ArrayList<>(snapshot.bicicletas);
            DataStore.mecanicos = new ArrayList<>(snapshot.mecanicos);
            DataStore.ordenes = new ArrayList<>(snapshot.ordenes);
            DataStore.historialServicios = new ArrayList<>(snapshot.historialServicios);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("No se pudo cargar la informacion persistida: " + e.getMessage());
        }
    }

    public static void save() {
        if (!isEnabled()) {
            return;
        }

        try {
            Files.createDirectories(DATA_DIR);
            Snapshot snapshot = new Snapshot(
                    DataStore.clientes,
                    DataStore.bicicletas,
                    DataStore.mecanicos,
                    DataStore.ordenes,
                    DataStore.historialServicios
            );
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(DATA_FILE))) {
                out.writeObject(snapshot);
            }
        } catch (IOException e) {
            System.err.println("No se pudo guardar la informacion persistida: " + e.getMessage());
        }
    }

    private static boolean isEnabled() {
        String value = System.getProperty("bicicletas.persistence.enabled", "true");
        return !"false".equalsIgnoreCase(value);
    }

    private static class Snapshot implements Serializable {
        private static final long serialVersionUID = 1L;

        private final List<Cliente> clientes;
        private final List<Bicicleta> bicicletas;
        private final List<Mecanico> mecanicos;
        private final List<OrdenServicio> ordenes;
        private final List<HistorialServicio> historialServicios;

        private Snapshot(
                List<Cliente> clientes,
                List<Bicicleta> bicicletas,
                List<Mecanico> mecanicos,
                List<OrdenServicio> ordenes,
                List<HistorialServicio> historialServicios
        ) {
            this.clientes = new ArrayList<>(clientes);
            this.bicicletas = new ArrayList<>(bicicletas);
            this.mecanicos = new ArrayList<>(mecanicos);
            this.ordenes = new ArrayList<>(ordenes);
            this.historialServicios = new ArrayList<>(historialServicios);
        }
    }
}
