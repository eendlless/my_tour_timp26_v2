package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("main.fxml"));
        DB.initDatabase();
        Scene scene = new Scene(fxmlLoader.load(), 1920, 1000);
        stage.getIcons().add(new Image(getClass().getResourceAsStream("logo.png")));
        stage.setTitle("Мой Тур v1.0");
        stage.setScene(scene);
        stage.show();
    }
}
