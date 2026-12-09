package com.example.pizzerialili;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;

public class ControllerInicioUsuario {



    @FXML
    private VBox drawer;

    @FXML
    private Button btnInicio, btnCarta, btnPedidos, btnPerfil, btnCerrar;

    @FXML
    private StackPane contenedorContenido;

    FontIcon iconoInicio = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon iconoCarta = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon iconoPedidos = new FontIcon(FontAwesomeSolid.CLIPBOARD_LIST);
    FontIcon iconoPerfil = new FontIcon(FontAwesomeSolid.USER);
    FontIcon iconoCerrar = new FontIcon(FontAwesomeSolid.TIMES);

    @FXML
    public void initialize() {


        FontIcon[] iconos = {iconoInicio, iconoCarta, iconoPedidos, iconoPerfil, iconoCerrar};

        for (FontIcon icono : iconos) {
            icono.setIconSize(18);
            icono.setIconColor(Color.WHITE);
        }

        btnInicio.setGraphic(iconoInicio);
        btnCarta.setGraphic(iconoCarta);
        btnPedidos.setGraphic(iconoPedidos);
        btnPerfil.setGraphic(iconoPerfil);
        btnCerrar.setGraphic(iconoCerrar);

        cargarVista("/com/example/pizzerialili/cliente-inicio.fxml");
    }

    @FXML
    public void mostrarDrawer() {

        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);

    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            contenedorContenido.getChildren().clear();

            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
        }


    }

    @FXML
    private void mostrarInicio(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/cliente-inicio.fxml");
    }

    @FXML
    private void mostrarCarta(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/cliente-carta.fxml");
    }
    @FXML
    private void mostrarPedidos(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/usuario-pedidos.fxml");
    }

    public void cerrarSesion(ActionEvent actionEvent) throws IOException {


        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/pizzerialili/inicio-sesion.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 650, 500);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setTitle("Registro de usuarios");
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();

    }

    //Propiedad: onMouseClicked en el StackPane principal
    public void cerrarDrawer(MouseEvent mouseEvent) {

        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }

    public void mostrarPerfil(ActionEvent actionEvent) {
    }
}


