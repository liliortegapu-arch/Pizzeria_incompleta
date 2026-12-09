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

public class ControllerInicio {

    @FXML
    private VBox drawer;

    FontIcon iconoInicio = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon iconoCarta = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon iconoPedidos = new FontIcon(FontAwesomeSolid.CLIPBOARD_LIST);
    FontIcon iconoPerfil = new FontIcon(FontAwesomeSolid.USER);
    FontIcon iconoCerrar = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);

    FontIcon iconoPizzas = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon iconoClientes = new FontIcon(FontAwesomeSolid.USERS);
    FontIcon iconoTopPedidos = new FontIcon(FontAwesomeSolid.TROPHY);

    @FXML
    Button btnInicio, btonPizzas, btnClientes, btnTopClientes, btnPedidos, btnCerrar;

    @FXML
    private StackPane contenedorContenido;

    @FXML
    public void initialize() {

        drawer.setVisible(false);

        iconoInicio.setIconSize(18);
        iconoInicio.setIconColor(Color.WHITE);

        iconoCarta.setIconSize(18);
        iconoCarta.setIconColor(Color.WHITE);

        iconoPizzas.setIconSize(18);
        iconoPizzas.setIconColor(Color.WHITE);

        iconoClientes.setIconSize(18);
        iconoClientes.setIconColor(Color.WHITE);

        iconoTopPedidos.setIconSize(18);
        iconoTopPedidos.setIconColor(Color.WHITE);

        iconoPedidos.setIconSize(18);
        iconoPedidos.setIconColor(Color.WHITE);

        iconoPerfil.setIconSize(18);
        iconoPerfil.setIconColor(Color.WHITE);

        iconoCerrar.setIconSize(18);
        iconoCerrar.setIconColor(Color.WHITE);

        btnInicio.setGraphic(iconoInicio);
        btonPizzas.setGraphic(iconoPizzas);
        btnPedidos.setGraphic(iconoPedidos);
        btnCerrar.setGraphic(iconoCerrar);

        btnClientes.setGraphic(iconoClientes);
        btnTopClientes.setGraphic(iconoTopPedidos);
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
            e.printStackTrace();
        }

    }

    @FXML
    private void mostrarInicio(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/usuario-inicio.fxml");
    }

    @FXML
    private void mostrarClientes(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/usuario-listadoClientes.fxml");
    }

    @FXML
    private void mostrarTopCliente(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/usuario-topClientes.fxml");
    }

    @FXML
    private void mostrarPedidos(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/usuario-pedidos.fxml");
    }

    @FXML
    private void mostrarPizzas(ActionEvent actionEvent) {

        cargarVista("/com/example/pizzerialili/usuario-pizzas.fxml");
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
}
