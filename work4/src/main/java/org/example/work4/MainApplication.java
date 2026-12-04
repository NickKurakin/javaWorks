package org.example.work4;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("MainFrame.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 714, 403);
        stage.setTitle("CPU");
        stage.setScene(scene);
        stage.show();
    }
}
