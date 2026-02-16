package com.example.bicicletas.ui;

import com.example.bicicletas.model.OrdenServicio;
import com.example.bicicletas.model.Bicicleta;
import com.example.bicicletas.model.Mecanico;
import com.example.bicicletas.repository.DataStore;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.collections.FXCollections;
import java.time.LocalDate;
import java.time.LocalTime;

public class NuevaOrdenController {

    @FXML private ComboBox<Bicicleta> bicicletaComboBox;
    @FXML private ComboBox<Mecanico> mecanicoComboBox;
    @FXML private TextArea diagnosticoTextArea;
    @FXML private TextArea trabajoTextArea;
    @FXML private TextField costoTextField;

    @FXML
    public void initialize() {
        bicicletaComboBox.setItems(FXCollections.observableArrayList(DataStore.bicicletas));
        mecanicoComboBox.setItems(FXCollections.observableArrayList(DataStore.mecanicos));
    }

    @FXML
    public void registrarOrden() {
        Bicicleta bicicleta = bicicletaComboBox.getValue();
        Mecanico mecanico = mecanicoComboBox.getValue();
        String diagnostico = diagnosticoTextArea.getText().trim();
        String trabajo = trabajoTextArea.getText().trim();
        String costoStr = costoTextField.getText().trim();

        if (bicicleta != null && mecanico != null && !diagnostico.isEmpty() && !trabajo.isEmpty() && !costoStr.isEmpty()) {
            double costo = Double.parseDouble(costoStr);
            OrdenServicio orden = new OrdenServicio(LocalDate.now(), LocalTime.now(), bicicleta, mecanico, "Mantenimiento", diagnostico, trabajo, costo);
            DataStore.ordenes.add(orden);
            alerta(AlertType.INFORMATION, "Orden Registrada", "La orden de servicio ha sido registrada correctamente.");
        } else {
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
