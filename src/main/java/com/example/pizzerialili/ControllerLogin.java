package com.example.pizzerialili;

import com.example.pizzerialili.dao.UsuarioDAO;
import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class ControllerLogin {

    @FXML
    public TextField nombre;

    @FXML
    public PasswordField password;

    @FXML
    public void botonEntrar(ActionEvent actionEvent) throws IOException, SQLException {

        String nom = nombre.getText().trim();
        String pass = password.getText().trim();

        if (nom.isEmpty() || pass.isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Los campos no pueden estar vacíos.");
            alert.showAndWait();

            return;
        }

        ConexionBD conexionBD = new ConexionBD();

        UsuarioDAO usuarioDAO = new UsuarioDAO(conexionBD);

        UsuarioEntity usuario = usuarioDAO.consultarUsuario(nom, pass);

        if (usuario == null) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Usuario no encontrado");
            alert.setHeaderText(null);
            alert.setContentText("El usuario o la contraseña son incorrectos.");
            alert.showAndWait();

            return;

        } else if (usuario.getTipo().equalsIgnoreCase("Propietario")) {

            System.out.println("Bienvenido Propietario");

            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/pizzerialili/menu-usuario.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load(), 650, 500);

            Stage stage = (Stage) ((Node) actionEvent.getSource())
                    .getScene().getWindow();

            stage.setTitle("Bella Pizza");
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.setScene(scene);
            stage.show();

        } else if (usuario.getTipo().equalsIgnoreCase("Usuario")) {

            System.out.println("Bienvenido Usuario");

            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/pizzerialili/menu-cliente.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load(), 650, 500);

            Stage stage = (Stage) ((Node) actionEvent.getSource())
                    .getScene().getWindow();

            stage.setTitle("Bella Pizza");
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.setScene(scene);
            stage.show();
        }
    }

    @FXML
    public void botonRegistrarse(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/com/example/pizzerialili/usuario-registro.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 650, 500);

        Stage stage = (Stage) ((Node) actionEvent.getSource())
                .getScene().getWindow();

        stage.setTitle("Registro de usuarios");
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();
    }
}
