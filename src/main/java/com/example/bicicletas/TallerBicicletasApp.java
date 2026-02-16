package com.example.bicicletas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class TallerBicicletasApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Ruta absoluta desde la carpeta 'resources'
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("C:/ActividadRepositorio1/Bicicletas/src/main/resources/MainView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Taller de Bicicletas");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
