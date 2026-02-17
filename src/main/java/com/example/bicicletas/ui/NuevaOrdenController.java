package com.example.bicicletas.ui;

import com.example.bicicletas.model.Bicicleta;
import com.example.bicicletas.model.Mecanico;
import com.example.bicicletas.service.AppContext;
import com.example.bicicletas.service.TallerService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class NuevaOrdenController {
    @FXML
    private ComboBox<Bicicleta> bicicletaComboBox;

    @FXML
    private ComboBox<Mecanico> mecanicoComboBox;

    @FXML
    private DatePicker fechaIngresoPicker;

    @FXML
    private TextField motivoTextField;

    @FXML
    private TextArea diagnosticoTextArea;

    @FXML
    private TextArea trabajoTextArea;

    @FXML
    private TextField costoTextField;

    private final TallerService tallerService = AppContext.getTallerService();

    @FXML
    public void initialize() {
        bicicletaComboBox.setItems(FXCollections.observableArrayList(tallerService.listarBicicletas()));
        mecanicoComboBox.setItems(FXCollections.observableArrayList(tallerService.listarMecanicos()));
        fechaIngresoPicker.setValue(LocalDate.now());
    }

    @FXML
    public void registrarOrden() {
        final double costo;
        try {
            costo = Double.parseDouble(costoTextField.getText().trim());
        } catch (NumberFormatException e) {
            alerta(Alert.AlertType.ERROR, "Costo invalido", "Ingrese un valor numerico valido para el costo.");
            return;
        }

        try {
            tallerService.crearOrden(
                    fechaIngresoPicker.getValue(),
                    bicicletaComboBox.getValue(),
                    mecanicoComboBox.getValue(),
                    motivoTextField.getText(),
                    diagnosticoTextArea.getText(),
                    trabajoTextArea.getText(),
                    costo
            );
            alerta(Alert.AlertType.INFORMATION, "Orden registrada", "La orden de servicio ha sido registrada correctamente.");
            limpiarFormulario();
        } catch (IllegalArgumentException e) {
            alerta(Alert.AlertType.WARNING, "Validacion", e.getMessage());
        } catch (Exception e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo registrar la orden.\n" + e.getMessage());
        }
    }

    @FXML
    public void volverAlMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bicicletas/ui/MainView.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) costoTextField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Taller de Bicicletas");
        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo volver al menu.\n" + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        fechaIngresoPicker.setValue(LocalDate.now());
        motivoTextField.clear();
        diagnosticoTextArea.clear();
        trabajoTextArea.clear();
        costoTextField.clear();
    }

    private void alerta(Alert.AlertType type, String titulo, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
