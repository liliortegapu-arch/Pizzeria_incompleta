package com.example.pizzerialili;

import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.fxml.FXML;

import java.awt.*;

public class ControllerEditarCliente {


    @FXML
    private TextField txtNombre, txtUsuario, txtEmail,txtPassword;

    private Button btnGuardar;


    public void recibirCliente(UsuarioEntity cliente) {

        txtNombre.setText(cliente.getNombre());
        txtUsuario.setText(cliente.getUsuario());
        txtEmail.setText(cliente.getEmail());
        txtPassword.setText(cliente.getPassword());


    }
}
