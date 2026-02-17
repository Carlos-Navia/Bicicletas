package com.example.bicicletas.repository;

import com.example.bicicletas.model.*;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Cliente> clientes = new ArrayList<>();
    public static List<Bicicleta> bicicletas = new ArrayList<>();
    public static List<Mecanico> mecanicos = new ArrayList<>();
    public static List<OrdenServicio> ordenes = new ArrayList<>();
    public static List<HistorialServicio> historialServicios = new ArrayList<>();

    private DataStore() {
    }

    public static void reset() {
        clientes.clear();
        bicicletas.clear();
        mecanicos.clear();
        ordenes.clear();
        historialServicios.clear();
    }
}
