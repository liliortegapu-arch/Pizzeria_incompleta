package com.example.pizzerialili;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerClienteCarta {

    public void comprarPizza(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/pizzerialili/confirmar-pedido.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 300, 200);

        Stage stage = new Stage();

        stage.setTitle("Menú de pizzas");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        stage.toFront();

    }
}
