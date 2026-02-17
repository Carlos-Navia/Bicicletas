package com.example.bicicletas.ui;

import com.example.bicicletas.model.HistorialServicio;
import com.example.bicicletas.service.AppContext;
import com.example.bicicletas.service.TallerService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class HistorialController {
    @FXML
    private TextField serialField;

    @FXML
    private TableView<HistorialServicio> tblHistorial;

    @FXML
    private TableColumn<HistorialServicio, String> colFecha;

    @FXML
    private TableColumn<HistorialServicio, String> colMotivo;

    @FXML
    private TableColumn<HistorialServicio, String> colDiagnostico;

    @FXML
    private TableColumn<HistorialServicio, String> colTrabajo;

    @FXML
    private TableColumn<HistorialServicio, String> colCosto;

    private final TallerService tallerService = AppContext.getTallerService();
    private final ObservableList<HistorialServicio> historialObs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colFecha.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFecha().toString()));
        colMotivo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getMotivo()));
        colDiagnostico.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getDiagnostico()));
        colTrabajo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTrabajo()));
        colCosto.setCellValueFactory(cell -> new SimpleStringProperty(String.format("%.2f", cell.getValue().getCosto())));
        tblHistorial.setItems(historialObs);
    }

    @FXML
    public void buscarHistorial() {
        String serial = serialField.getText();
        if (serial == null || serial.isBlank()) {
            alerta(Alert.AlertType.WARNING, "Serial vacio", "Por favor ingrese el numero de serial.");
            return;
        }

        if (tallerService.buscarBicicletaPorSerial(serial).isEmpty()) {
            alerta(Alert.AlertType.ERROR, "Bicicleta no encontrada", "No se encontro la bicicleta con ese serial.");
            historialObs.clear();
            return;
        }

        historialObs.setAll(tallerService.historialPorSerial(serial));
        if (historialObs.isEmpty()) {
            alerta(Alert.AlertType.INFORMATION, "Sin historial", "La bicicleta no tiene servicios registrados.");
        }
    }

    @FXML
    public void volverAlMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bicicletas/ui/MainView.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) serialField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Taller de Bicicletas");
        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo volver al menu.\n" + e.getMessage());
        }
    }

    private void alerta(Alert.AlertType type, String titulo, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
