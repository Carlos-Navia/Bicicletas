package com.example.bicicletas;

import com.example.bicicletas.repository.DataStorePersistence;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class TallerBicicletasApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DataStorePersistence.load();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/bicicletas/ui/MainView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Taller de Bicicletas");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        DataStorePersistence.save();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
