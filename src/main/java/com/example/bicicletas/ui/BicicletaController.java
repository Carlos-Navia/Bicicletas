package com.example.bicicletas.ui;

import com.example.bicicletas.model.Bicicleta;
import com.example.bicicletas.model.Cliente;
import com.example.bicicletas.repository.DataStore;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class BicicletaController {

    @FXML private TextField txtSerial;
    @FXML private TextField txtMarca;
    @FXML private TextField txtTipo;
    @FXML private TextField txtColor;
    @FXML private TextField txtAnio;
    @FXML private ComboBox<Cliente> cmbClientes;

    @FXML
    public void initialize() {
        // Rellenar el ComboBox con los clientes disponibles
        cmbClientes.setItems(FXCollections.observableArrayList(DataStore.clientes));
    }

    @FXML
    public void registrarBicicleta() {
        // Obtener los valores de los campos
        String serial = txtSerial.getText().trim();
        String marca = txtMarca.getText().trim();
        String tipo = txtTipo.getText().trim();
        String color = txtColor.getText().trim();
        String anioStr = txtAnio.getText().trim();
        Cliente cliente = cmbClientes.getValue();

        if (!serial.isEmpty() && !marca.isEmpty() && !tipo.isEmpty() && !color.isEmpty() && !anioStr.isEmpty() && cliente != null) {
            int anio = Integer.parseInt(anioStr);
            // Crear la bicicleta
            Bicicleta bicicleta = new Bicicleta(serial, marca, tipo, color, anio, cliente);
            // Añadir la bicicleta a la lista de bicicletas
            DataStore.bicicletas.add(bicicleta);
            // Mostrar mensaje de éxito
            alerta(AlertType.INFORMATION, "Bicicleta Registrada", "La bicicleta ha sido registrada correctamente.");
        } else {
            // Mostrar alerta de campos incompletos
            alerta(AlertType.WARNING, "Campos incompletos", "Por favor, complete todos los campos.");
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
