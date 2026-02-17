package com.example.bicicletas.ui;

import com.example.bicicletas.model.EstadoOrden;
import com.example.bicicletas.model.OrdenServicio;
import com.example.bicicletas.service.AppContext;
import com.example.bicicletas.service.TallerService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class OrdenesFechaController {
    @FXML
    private DatePicker fechaPicker;

    @FXML
    private TableView<OrdenServicio> tblOrdenes;

    @FXML
    private TableColumn<OrdenServicio, String> colBicicleta;

    @FXML
    private TableColumn<OrdenServicio, String> colFecha;

    @FXML
    private TableColumn<OrdenServicio, String> colMecanico;

    @FXML
    private TableColumn<OrdenServicio, String> colCosto;

    @FXML
    private TableColumn<OrdenServicio, String> colEstado;

    @FXML
    private ComboBox<EstadoOrden> cmbEstado;

    @FXML
    private Label lblTotalOrdenes;

    @FXML
    private Label lblTotalIngresos;

    @FXML
    private Label lblCostoPromedio;

    @FXML
    private TextField txtUmbralAlerta;

    private final TallerService tallerService = AppContext.getTallerService();
    private final ObservableList<OrdenServicio> ordenesObs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colBicicleta.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getBicicleta().getSerial()));
        colFecha.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFecha().toString()));
        colMecanico.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getMecanico().getNombre()));
        colCosto.setCellValueFactory(cell -> new SimpleStringProperty(String.format("%.2f", cell.getValue().getCosto())));
        colEstado.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEstado().getEtiqueta()));

        tblOrdenes.setItems(ordenesObs);

        cmbEstado.setItems(FXCollections.observableArrayList(EstadoOrden.values()));
        cmbEstado.setConverter(new javafx.util.StringConverter<>() {
            @Override
            public String toString(EstadoOrden estado) {
                return estado == null ? "" : estado.getEtiqueta();
            }

            @Override
            public EstadoOrden fromString(String string) {
                for (EstadoOrden estado : EstadoOrden.values()) {
                    if (estado.getEtiqueta().equalsIgnoreCase(string)) {
                        return estado;
                    }
                }
                return null;
            }
        });
        cmbEstado.setValue(EstadoOrden.PENDIENTE);

        tblOrdenes.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> {
            if (sel != null) {
                cmbEstado.setValue(sel.getEstado());
            }
        });

        txtUmbralAlerta.setText("200.00");
        actualizarMetricas();
    }

    @FXML
    public void buscarOrdenesPorFecha() {
        LocalDate fecha = fechaPicker.getValue();
        if (fecha == null) {
            alerta(Alert.AlertType.WARNING, "Fecha requerida", "Seleccione una fecha para consultar.");
            return;
        }

        ordenesObs.setAll(tallerService.ordenesPorFecha(fecha));
        tblOrdenes.refresh();
        actualizarMetricas();

        if (ordenesObs.isEmpty()) {
            alerta(Alert.AlertType.INFORMATION, "Sin resultados", "No hay ordenes para la fecha seleccionada.");
        }
    }

    @FXML
    public void actualizarEstadoOrden() {
        OrdenServicio seleccionada = tblOrdenes.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            alerta(Alert.AlertType.WARNING, "Orden requerida", "Seleccione una orden para actualizar su estado.");
            return;
        }

        EstadoOrden nuevoEstado = cmbEstado.getValue();
        if (nuevoEstado == null) {
            alerta(Alert.AlertType.WARNING, "Estado requerido", "Seleccione un estado.");
            return;
        }

        try {
            tallerService.actualizarEstadoOrden(seleccionada, nuevoEstado);
            tblOrdenes.refresh();
            alerta(Alert.AlertType.INFORMATION, "Estado actualizado", "La orden ahora esta en estado: " + nuevoEstado.getEtiqueta());
        } catch (IllegalArgumentException | IllegalStateException e) {
            alerta(Alert.AlertType.WARNING, "Validacion", e.getMessage());
        } catch (Exception e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo actualizar el estado.\n" + e.getMessage());
        }
    }

    @FXML
    public void alertarCostosAltos() {
        if (ordenesObs.isEmpty()) {
            alerta(Alert.AlertType.INFORMATION, "Sin datos", "Primero consulte ordenes por fecha.");
            return;
        }

        final double umbral;
        try {
            umbral = Double.parseDouble(txtUmbralAlerta.getText().trim());
        } catch (NumberFormatException e) {
            alerta(Alert.AlertType.ERROR, "Umbral invalido", "Ingrese un valor numerico valido.");
            return;
        }

        var ordenesAltas = ordenesObs.stream()
                .filter(o -> o.getCosto() >= umbral)
                .collect(Collectors.toList());

        if (ordenesAltas.isEmpty()) {
            alerta(Alert.AlertType.INFORMATION, "Sin alertas", "No hay ordenes con costo mayor o igual al umbral.");
            return;
        }

        String resumen = ordenesAltas.stream()
                .map(o -> o.getBicicleta().getSerial() + " - " + String.format("%.2f", o.getCosto()))
                .collect(Collectors.joining("\n"));

        alerta(
                Alert.AlertType.WARNING,
                "Alertas de costos altos",
                "Se encontraron " + ordenesAltas.size() + " orden(es):\n" + resumen
        );
    }

    @FXML
    public void volverAlMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bicicletas/ui/MainView.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) fechaPicker.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Taller de Bicicletas");
        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo volver al menu.\n" + e.getMessage());
        }
    }

    private void actualizarMetricas() {
        int totalOrdenes = ordenesObs.size();
        double totalIngresos = ordenesObs.stream().mapToDouble(OrdenServicio::getCosto).sum();
        double promedio = totalOrdenes == 0 ? 0.0 : totalIngresos / totalOrdenes;

        lblTotalOrdenes.setText("Total ordenes: " + totalOrdenes);
        lblTotalIngresos.setText("Total ingresos: " + String.format("%.2f", totalIngresos));
        lblCostoPromedio.setText("Costo promedio: " + String.format("%.2f", promedio));
    }

    private void alerta(Alert.AlertType type, String titulo, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
