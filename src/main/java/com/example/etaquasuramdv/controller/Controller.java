package com.example.etaquasuramdv.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import com.example.etaquasuramdv.model.*;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class Controller {

    @FXML
    private ComboBox<?> cbCliente;

    @FXML
    private ComboBox<EModalidad> cbModalidad;

    @FXML
    private ComboBox<ETipoServicio> cbTpServicio;

    @FXML
    private ComboBox<ECategoria> cbCategoria;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtEstado;

    @FXML
    private TextField txtFechaIngreso;

    @FXML
    private VBox vbLavadoPeso;

    @FXML
    private VBox vbLavadoSeco;

    @FXML
    private VBox vbOrden;

    @FXML
    private VBox vbCliente;

    @FXML
    private Button btnCliente;

    @FXML
    private Button btnOrden;


    private ObservableList<Orden> ordenes;
    private ObservableList<Cliente> clientes;

    @FXML
    public void initialize() {
        this.cbTpServicio.valueProperty().addListener((obs, anterior, nuevo) -> mostrarTpServicio(nuevo));
        this.cbTpServicio.getItems().setAll(ETipoServicio.values());
        this.cbTpServicio.getSelectionModel().select(ETipoServicio.LAVADO_PESO);
        this.cbModalidad.getItems().setAll(EModalidad.values());
        this.cbModalidad.getSelectionModel().selectFirst();
        this.cbCategoria.getItems().setAll(ECategoria.values());
        this.cbCategoria.getSelectionModel().selectFirst();
        mostrarOrdenes();
    }

    private void mostrarTpServicio(ETipoServicio tipo) {
        mostrar(vbLavadoPeso, tipo == ETipoServicio.LAVADO_PESO);
        mostrar(vbLavadoSeco, tipo == ETipoServicio.LAVADO_SECO);
    }

    private void mostrar(VBox vbox, boolean visible) {
        vbox.setVisible(visible);
        vbox.setManaged(visible);
    }

    @FXML
    private void mostrarOrdenes(){
        mostrar(vbOrden, true);
        mostrar(vbCliente,false);
    }

    @FXML
    private void mostrarClientes(){
        mostrar(vbCliente,true);
        mostrar(vbOrden, false);
    }
}