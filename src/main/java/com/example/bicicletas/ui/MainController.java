package com.example.bicicletas.ui;

import com.example.bicicletas.TallerBicicletasApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private void registrarCliente(ActionEvent event) {
        try {
            // Actualiza la ruta para apuntar correctamente al archivo FXML
            FXMLLoader loader = new FXMLLoader(TallerBicicletasApp.class.getResource("com.example.bicicletas/ui/ClienteView.fxml"));
            Scene scene = new Scene(loader.load(), 720, 450);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Registrar Cliente");

        } catch (Exception e) {
            mostrar("Error abriendo ClienteView: " + e.getMessage());
        }
    }


    @FXML
    private void registrarBicicleta(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(TallerBicicletasApp.class.getResource("com.example.bicicletas/ui/BicicletaView.fxml"));
            Scene scene = new Scene(loader.load(), 720, 450);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Registrar Bicicleta");

        } catch (Exception e) {
            mostrar("Error abriendo BicicletaView: " + e.getMessage());
        }
    }

    @FXML
    private void registrarMecanico(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(TallerBicicletasApp.class.getResource("com.example.bicicletas/ui/MecanicoView.fxml"));
            Scene scene = new Scene(loader.load(), 720, 450);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Registrar Mecánico");

        } catch (Exception e) {
            mostrar("Error abriendo MecanicoView: " + e.getMessage());
        }
    }

    @FXML
    private void nuevaOrden(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(TallerBicicletasApp.class.getResource("com.example.bicicletas/ui/NuevaOrdenView.fxml"));
            Scene scene = new Scene(loader.load(), 720, 450);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Nueva Orden");

        } catch (Exception e) {
            mostrar("Error abriendo NuevaOrdenView: " + e.getMessage());
        }
    }

    @FXML
    private void historial(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(TallerBicicletasApp.class.getResource("com.example.bicicletas/ui/HistoricoView.fxml"));
            Scene scene = new Scene(loader.load(), 720, 450);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Historial de Servicios");

        } catch (Exception e) {
            mostrar("Error abriendo HistoricoView: " + e.getMessage());
        }
    }

    @FXML
    private void ordenesPorFecha(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(TallerBicicletasApp.class.getResource("com.example.bicicletas/ui/OrdenesFechaView.fxml"));
            Scene scene = new Scene(loader.load(), 720, 450);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Órdenes por Fecha");

        } catch (Exception e) {
            mostrar("Error abriendo OrdenesFechaView: " + e.getMessage());
        }
    }

    private void mostrar(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
