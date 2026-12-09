package com.example.pizzerialili;

import com.example.pizzerialili.entity.PizzaEntity;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ControllerPizzaFormulario {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private TextField txtPrecio;

    @FXML
    private ComboBox<String> cmbImagen;

    @FXML
    public void initialize() {

        // Añadir las imágenes al ComboBox
        cmbImagen.setItems(FXCollections.observableArrayList(
                "champis.png",
                "jamon.png",
                "peperoni.png",
                "pizzaRoja.png",
                "vegetal.png"
        ));

        // Mostrar las imágenes en la lista desplegable
        cmbImagen.setCellFactory(param -> new ListCell<>() {

            @Override
            protected void updateItem(String imagen, boolean empty) {
                super.updateItem(imagen, empty);

                if (empty || imagen == null) {

                    setText(null);
                    setGraphic(null);

                } else {

                    ImageView foto = crearImagen(imagen);

                    setText(imagen);
                    setGraphic(foto);
                }
            }
        });

        // Mostrar la imagen seleccionada
        cmbImagen.setButtonCell(new ListCell<>() {

            @Override
            protected void updateItem(String imagen, boolean empty) {
                super.updateItem(imagen, empty);

                if (empty || imagen == null) {
                    setText(null);
                    setGraphic(null);
                } else {

                    ImageView foto = crearImagen(imagen);

                    setText(imagen);
                    setGraphic(foto);
                }
            }
        });
    }

    // Cargar las imagenes
    private ImageView crearImagen(String nombreImagen) {

        Image imagen = new Image(getClass().getResourceAsStream("/Imagen/" + nombreImagen));

        ImageView foto = new ImageView(imagen);

        foto.setFitWidth(50);
        foto.setFitHeight(50);
        foto.setPreserveRatio(true);

        return foto;
    }

    // Recibir la pizza seleccionada
    public void recibirPizza(PizzaEntity pizza) {

        txtNombre.setText(pizza.getNombre());

        txtDescripcion.setText(pizza.getDescripcion());

        txtPrecio.setText(String.valueOf(pizza.getPrecio()));






    }

    public void cancelar(ActionEvent actionEvent) {
    }

    public void guardar(ActionEvent actionEvent) {
    }
}
