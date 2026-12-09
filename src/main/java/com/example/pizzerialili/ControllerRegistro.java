package com.example.pizzerialili;

import com.example.pizzerialili.dao.UsuarioDAO;
import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;
import java.sql.SQLException;

public class ControllerRegistro {

    @FXML
    FontIcon iconoN = new FontIcon(FontAwesomeSolid.ID_CARD);

    @FXML
    FontIcon iconoU = new FontIcon(FontAwesomeSolid.USER);

    @FXML
    FontIcon iconoC = new FontIcon(FontAwesomeSolid.ENVELOPE);

    @FXML
    FontIcon iconoP = new FontIcon(FontAwesomeSolid.LOCK);

    @FXML
    FontIcon iconoV = new FontIcon(FontAwesomeSolid.LOCK);

    @FXML
    Button iconoNomApe, iconoUsuario, iconoCorreo, iconoContrasenia, iconoConValidar;

    @FXML
    TextField nombre, usuario, correo;

    @FXML
    PasswordField password, passwordConfirm;


    @FXML
    public void initialize() {

        iconoN.setIconSize(18);
        iconoN.setIconColor(Color.RED);

        iconoU.setIconSize(18);
        iconoU.setIconColor(Color.RED);

        iconoC.setIconSize(18);
        iconoC.setIconColor(Color.RED);

        iconoP.setIconSize(18);
        iconoP.setIconColor(Color.RED);

        iconoV.setIconSize(18);
        iconoV.setIconColor(Color.RED);

        iconoNomApe.setGraphic(iconoN);
        iconoUsuario.setGraphic(iconoU);
        iconoCorreo.setGraphic(iconoC);
        iconoContrasenia.setGraphic(iconoP);
        iconoConValidar.setGraphic(iconoV);

    }


    public void botonRegistrarse(ActionEvent actionEvent) throws SQLException {

        String nom = nombre.getText().trim();
        String usu = usuario.getText().trim();
        String mail = correo.getText().trim();
        String pass = password.getText().trim();
        String passConfi = passwordConfirm.getText().trim();


        if (nom.isBlank() || nom.length() < 5) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("El nombre debe tener al menos 5 caracteres");
            alert.showAndWait();

            return;
        }


        if (usu.isBlank() || usu.length() < 3) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("El usuario debe tener al menos 3 caracteres");
            alert.showAndWait();

            return;
        }


        if (mail.isBlank()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("El correo no puede estar en blanco");
            alert.showAndWait();
            return;
        }

        if (!mail.contains("@") || !mail.contains(".")) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("El campo tiene que ser un correo válido");
            alert.showAndWait();

            return;
        }


        if (pass.isBlank() || pass.length() < 6) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("La contraseña debe tener al menos 6 caracteres");
            alert.showAndWait();

            return;
        }


        if (!passConfi.equals(pass)) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Las contraseñas no coinciden");
            alert.showAndWait();

            return;
        }

        try{
            UsuarioEntity ue = new UsuarioEntity();

            ue.setNombre(nom);
            ue.setUsuario(usu);
            ue.setEmail(mail);
            ue.setPassword(pass);
            
            boolean resultado = false;

            resultado = UsuarioDAO.registrarUsuario(ue);

            if (resultado) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Registro correcto");
                alert.setHeaderText(null);
                alert.setContentText("Usuario registrado correctamente");
                alert.showAndWait();

                nombre.clear();
                usuario.clear();
                correo.clear();
                password.clear();
                passwordConfirm.clear();

            } else {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("No se ha podido registrar el usuario");
                alert.showAndWait();

            }

        } catch (SQLException e) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Error al registrar el usuario. Comprueba los datos.");
            alert.showAndWait();

            e.printStackTrace();
        }

    }


    public void botonVolver(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/pizzerialili/inicio-sesion.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 650, 500);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();

    }
}
