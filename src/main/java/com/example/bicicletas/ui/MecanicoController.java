package com.example.bicicletas.ui;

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

public class MecanicoController {
    @FXML
    private TextField txtNombre;

    @FXML
    private ComboBox<String> cmbEspecialidad;

    @FXML
    private TextField txtCodigo;

    private final TallerService tallerService = AppContext.getTallerService();

    @FXML
    public void initialize() {
        cmbEspecialidad.setItems(FXCollections.observableArrayList(
                "Frenos y transmision",
                "Suspension",
                "Bicicletas electricas",
                "General"
        ));
    }

    @FXML
    public void registrarMecanico() {
        try {
            tallerService.registrarMecanico(
                    txtNombre.getText(),
                    cmbEspecialidad.getValue(),
                    txtCodigo.getText()
            );
            alerta(Alert.AlertType.INFORMATION, "Mecanico registrado", "El mecanico ha sido registrado correctamente.");
        } catch (IllegalArgumentException e) {
            alerta(Alert.AlertType.WARNING, "Validacion", e.getMessage());
        } catch (Exception e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo registrar el mecanico.\n" + e.getMessage());
        }
    }

    @FXML
    public void volverAlMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bicicletas/ui/MainView.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) txtNombre.getScene().getWindow();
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
