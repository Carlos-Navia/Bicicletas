package com.example.bicicletas.ui;

import com.example.bicicletas.model.Cliente;
import com.example.bicicletas.service.AppContext;
import com.example.bicicletas.service.TallerService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class BicicletaController {
    @FXML
    private TextField txtSerial;

    @FXML
    private TextField txtMarca;

    @FXML
    private ComboBox<String> cmbTipo;

    @FXML
    private TextField txtColor;

    @FXML
    private TextField txtAnio;

    @FXML
    private ComboBox<Cliente> cmbClientes;

    private final TallerService tallerService = AppContext.getTallerService();

    @FXML
    public void initialize() {
        cmbClientes.setItems(FXCollections.observableArrayList(tallerService.listarClientes()));
        cmbTipo.setItems(FXCollections.observableArrayList(
                "Ruta",
                "MTB",
                "Urbana",
                "Electrica",
                "Ciclomotor",
                "Manual"
        ));
    }

    @FXML
    public void registrarBicicleta() {
        final int anio;
        try {
            anio = Integer.parseInt(txtAnio.getText().trim());
        } catch (NumberFormatException e) {
            alerta(Alert.AlertType.ERROR, "Anio invalido", "Ingrese un valor numerico valido en el campo de anio.");
            return;
        }

        try {
            tallerService.registrarBicicleta(
                    txtSerial.getText(),
                    txtMarca.getText(),
                    cmbTipo.getValue(),
                    txtColor.getText(),
                    anio,
                    cmbClientes.getValue()
            );
            alerta(Alert.AlertType.INFORMATION, "Bicicleta registrada", "La bicicleta ha sido registrada correctamente.");
        } catch (IllegalArgumentException e) {
            alerta(Alert.AlertType.WARNING, "Validacion", e.getMessage());
        } catch (Exception e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo registrar la bicicleta.\n" + e.getMessage());
        }
    }

    @FXML
    public void volverAlMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bicicletas/ui/MainView.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) txtSerial.getScene().getWindow();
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
