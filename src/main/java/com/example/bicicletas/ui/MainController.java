package com.example.bicicletas.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private void registrarCliente(ActionEvent event) {
        try {
            cambiarVista(event, "/com/example/bicicletas/ui/ClienteView.fxml", "Registrar Cliente");
        } catch (IOException e) {
            mostrar("Error abriendo ClienteView: " + e.getMessage());
        }
    }

    @FXML
    private void registrarBicicleta(ActionEvent event) {
        try {
            cambiarVista(event, "/com/example/bicicletas/ui/BicicletaView.fxml", "Registrar Bicicleta");
        } catch (IOException e) {
            mostrar("Error abriendo BicicletaView: " + e.getMessage());
        }
    }

    @FXML
    private void registrarMecanico(ActionEvent event) {
        try {
            cambiarVista(event, "/com/example/bicicletas/ui/MecanicoView.fxml", "Registrar Mecanico");
        } catch (IOException e) {
            mostrar("Error abriendo MecanicoView: " + e.getMessage());
        }
    }

    @FXML
    private void nuevaOrden(ActionEvent event) {
        try {
            cambiarVista(event, "/com/example/bicicletas/ui/NuevaOrdenView.fxml", "Nueva Orden");
        } catch (IOException e) {
            mostrar("Error abriendo NuevaOrdenView: " + e.getMessage());
        }
    }

    @FXML
    private void historial(ActionEvent event) {
        try {
            cambiarVista(event, "/com/example/bicicletas/ui/HistorialView.fxml", "Historial de Servicios");
        } catch (IOException e) {
            mostrar("Error abriendo HistorialView: " + e.getMessage());
        }
    }

    @FXML
    private void ordenesPorFecha(ActionEvent event) {
        try {
            cambiarVista(event, "/com/example/bicicletas/ui/OrdenesFechaView.fxml", "Ordenes por Fecha");
        } catch (IOException e) {
            mostrar("Error abriendo OrdenesFechaView: " + e.getMessage());
        }
    }

    private void cambiarVista(ActionEvent event, String rutaFxml, String titulo) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFxml));
        Scene scene = new Scene(loader.load(), 720, 450);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle(titulo);
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
