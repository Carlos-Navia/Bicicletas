package com.example.bicicletas.ui;

import com.example.bicicletas.model.Mecanico;
import com.example.bicicletas.repository.DataStore;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class MecanicoController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtEspecialidad;
    @FXML private TextField txtCodigo;

    @FXML
    public void registrarMecanico() {
        String nombre = txtNombre.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        String codigo = txtCodigo.getText().trim();

        if (!nombre.isEmpty() && !especialidad.isEmpty() && !codigo.isEmpty()) {
            Mecanico mecanico = new Mecanico(nombre, especialidad, codigo);
            DataStore.mecanicos.add(mecanico);
            alerta(AlertType.INFORMATION, "Mecánico Registrado", "El mecánico ha sido registrado correctamente.");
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

