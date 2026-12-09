package com.example.pizzerialili;

import com.example.pizzerialili.dao.UsuarioDAO;
import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;
import java.sql.SQLException;

public class ControllerRegistro {

    @FXML
    private FontIcon iconoN = new FontIcon(FontAwesomeSolid.ID_CARD);

    @FXML
    private FontIcon iconoU = new FontIcon(FontAwesomeSolid.USER);

    @FXML
    private FontIcon iconoC = new FontIcon(FontAwesomeSolid.ENVELOPE);

    @FXML
    private FontIcon iconoP = new FontIcon(FontAwesomeSolid.LOCK);

    @FXML
    private FontIcon iconoV = new FontIcon(FontAwesomeSolid.LOCK);

    @FXML
    private Button iconoNomApe, iconoUsuario, iconoCorreo,
            iconoContrasenia, iconoConValidar;

    @FXML
    private TextField nombre, usuario, correo;

    @FXML
    private PasswordField password, passwordConfirm;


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


    //Registro
    @FXML
    public void botonRegistrarse(ActionEvent actionEvent) throws SQLException {

        UsuarioDAO userDAO = new UsuarioDAO(new ConexionBD());

        String nom = nombre.getText().trim();
        String usu = usuario.getText().trim();
        String mail = correo.getText().trim();
        String pass = password.getText().trim();
        String passConfi = passwordConfirm.getText().trim();


        // Validación del nombre
        if (nom.isBlank() || nom.length() < 5) {

            mostrarAlerta("Error", "El nombre debe tener al menos 5 caracteres.");
            nombre.requestFocus();
            return;

        }


        // Validación del usuario
        if (usu.isBlank() || usu.length() < 3) {

            mostrarAlerta("Error", "El usuario debe tener al menos 3 caracteres.");
            usuario.requestFocus();
            return;

        }

        if (userDAO.consultarPorUsuario(usu)) {

            System.out.println("Ese usuario ya existe.");
            return;
        }


        // Validación del correo
        if (mail.isBlank()) {

            mostrarAlerta("Error", "El correo no puede estar en blanco.");
            correo.requestFocus();
            return;

        }

        if (!mail.contains("@") || !mail.contains(".")) {

            mostrarAlerta("Error", "Introduce una dirección de correo válida.");
            correo.requestFocus();
            return;

        }


        // Validación de la contraseña
        if (pass.isBlank() || pass.length() < 6) {

            mostrarAlerta("Error", "La contraseña debe tener al menos 6 caracteres.");
            password.requestFocus();
            return;

        }


        // Confirmación de la contraseña
        if (!passConfi.equals(pass)) {

            mostrarAlerta("Error", "Las contraseñas no coinciden.");
            passwordConfirm.requestFocus();
            return;

        }


        // Creación del usuario
        UsuarioEntity ue = new UsuarioEntity(0, nom, usu, mail, pass, "cliente", true);



        // Registro en la base de datos
        try {

            boolean resultado = userDAO.registrarUsuario(ue);

            if (resultado) {

                mostrarAlerta("Registro correcto", "Usuario registrado correctamente.");

                limpiarCampos();

            } else {

                mostrarAlerta("Error", "No se ha podido registrar el usuario.");

            }

        } catch (SQLException e) {

            mostrarAlerta("Error", "Error al registrar el usuario. Comprueba los datos.");

        }

    }


    // metodo para mostrar las alertas
    private void mostrarAlerta(String titulo, String mensaje) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);

        alert.showAndWait();

    }


    // Limpiar los campos del formulario
    private void limpiarCampos() {

        nombre.clear();
        usuario.clear();
        correo.clear();
        password.clear();
        passwordConfirm.clear();

    }


    // Volver a la pantalla de inicio de sesión
    @FXML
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
