package com.example.bicicletas.ui;

import com.example.bicicletas.model.HistorialServicio;
import com.example.bicicletas.model.Bicicleta;
import com.example.bicicletas.repository.DataStore;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class HistorialController {

    @FXML private TextField serialField;
    @FXML private TableView<HistorialServicio> tblHistorial;
    @FXML private TableColumn<HistorialServicio, String> colFecha;
    @FXML private TableColumn<HistorialServicio, String> colMotivo;
    @FXML private TableColumn<HistorialServicio, String> colTrabajo;
    @FXML private TableColumn<HistorialServicio, String> colCosto;

    private ObservableList<HistorialServicio> historialObs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colFecha.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFecha().toString()));
        colMotivo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getMotivo()));
        colTrabajo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTrabajo()));
        colCosto.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getCosto())));
    }

    @FXML
    public void buscarHistorial() {
        String serial = serialField.getText().trim();
        if (!serial.isEmpty()) {
            Bicicleta bicicleta = DataStore.bicicletas.stream()
                    .filter(b -> b.getSerial().equals(serial))
                    .findFirst()
                    .orElse(null);

            if (bicicleta != null) {
                historialObs.setAll(DataStore.historialServicios.stream()
                        .filter(h -> h.getBicicleta().equals(bicicleta))
                        .toList());
                tblHistorial.setItems(historialObs);
            } else {
                alerta(AlertType.ERROR, "Bicicleta no encontrada", "No se encontró la bicicleta con ese serial.");
            }
        } else {
            alerta(AlertType.WARNING, "Serial vacío", "Por favor ingrese el número de serial.");
        }
    }

    private void alerta(AlertType type, String titulo, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
