package com.example.bicicletas.ui;

import com.example.bicicletas.TallerBicicletasApp;
import com.example.bicicletas.model.Cliente;
import com.example.bicicletas.service.AppContext;
import com.example.bicicletas.service.TallerService;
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

public class ClienteController {
    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtIdentificacion;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtDireccion;

    @FXML
    private TableView<Cliente> tblClientes;

    @FXML
    private TableColumn<Cliente, String> colNombre;

    @FXML
    private TableColumn<Cliente, String> colIdentificacion;

    @FXML
    private TableColumn<Cliente, String> colTelefono;

    @FXML
    private TableColumn<Cliente, String> colDireccion;

    private final TallerService tallerService = AppContext.getTallerService();
    private final ObservableList<Cliente> clientesObs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNombre()));
        colIdentificacion.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getIdentificacion()));
        colTelefono.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getTelefono()));
        colDireccion.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getDireccion()));

        refrescarClientes();
        tblClientes.setItems(clientesObs);
    }

    @FXML
    private void guardarCliente() {
        try {
            tallerService.registrarCliente(
                    txtNombre.getText(),
                    txtIdentificacion.getText(),
                    txtTelefono.getText(),
                    txtDireccion.getText()
            );
            refrescarClientes();
            limpiarFormulario();
            alerta(Alert.AlertType.INFORMATION, "Guardado", "Cliente registrado correctamente.");
        } catch (IllegalArgumentException e) {
            alerta(Alert.AlertType.WARNING, "Validacion", e.getMessage());
        } catch (Exception e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo registrar el cliente.\n" + e.getMessage());
        }
    }

    @FXML
    private void limpiarFormulario() {
        txtNombre.clear();
        txtIdentificacion.clear();
        txtTelefono.clear();
        txtDireccion.clear();
        txtNombre.requestFocus();
    }

    @FXML
    private void volverAlMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(TallerBicicletasApp.class.getResource("/com/example/bicicletas/ui/MainView.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) txtNombre.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Taller de Bicicletas");
        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Error", "No se pudo volver al menu.\n" + e.getMessage());
        }
    }

    private void refrescarClientes() {
        clientesObs.setAll(tallerService.listarClientes());
    }

    private void alerta(Alert.AlertType type, String titulo, String msg) {
        Alert a = new Alert(type);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
