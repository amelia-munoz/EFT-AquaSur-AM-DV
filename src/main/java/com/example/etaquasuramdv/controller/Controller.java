package com.example.etaquasuramdv.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import com.example.etaquasuramdv.model.*;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import static java.time.format.DateTimeFormatter.ofPattern;

public class Controller {

    //ComboBox
    @FXML
    private ComboBox<Cliente> cbCliente;
    @FXML
    private ComboBox<ETipoServicio> cbTpServicio;
    @FXML
    private ComboBox<EModalidad> cbModalidad;
    @FXML
    private ComboBox<ECategoria> cbCategoria;

    //TextField
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtFechaIngreso;
    @FXML
    private TextField txtEstado;
    @FXML
    private TextField txtPeso;
    @FXML
    private TextField txtCantidad;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtNombres;
    @FXML
    private TextField txtApellidos;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtCorreo;

    //Label
    @FXML
    private Label lblDescuento;
    @FXML
    private Label lblRecargo;
    @FXML
    private Label lblValorBase;
    @FXML
    private Label lblValorFinal;

    //Vbox
    @FXML
    private VBox vbLavadoPeso;
    @FXML
    private VBox vbLavadoSeco;
    @FXML
    private VBox vbOrden;
    @FXML
    private VBox vbCliente;

    //Button
    @FXML
    private Button btnOrden;
    @FXML
    private Button btnCliente;
    @FXML
    private Button btnRegistrar;
    @FXML
    private Button btnModificar;

    //Tableview y column
    @FXML
    private TableView<Orden> tableViewOrdenes;
    @FXML
    private TableColumn<Orden, String> columnCodigo;
    @FXML
    private TableColumn<Orden, String> columnCliente;
    @FXML
    private TableColumn<Orden, String> columnFecha;
    @FXML
    private TableColumn<Orden, String> columnServicio;
    @FXML
    private TableColumn<Orden, String> columnModalidad;
    @FXML
    private TableColumn<Orden, String> columnEstado;
    @FXML
    private TableColumn<Orden, Double> columnValorFinal;

    private ObservableList<Orden> ordenes = FXCollections.observableArrayList();
    private ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private Orden ordenEditable;
    private Cliente clienteEditable;
    private Cliente amelia = new Cliente("19107331-2", "Amelia", "MunozFernandez", "+56952350320", "amelia.mzfz@gmail.com");

    //Initialize
    @FXML
    public void initialize() {

        //Initialize órdenes
        this.txtCodigo.setPromptText("AQ-001");
        this.cbCliente.setItems(clientes);
        this.txtFechaIngreso.setText(LocalDate.now().format(ofPattern("dd/MM/yyyy")));
        this.txtFechaIngreso.setEditable(false);
        this.cbTpServicio.valueProperty().addListener((obs, anterior, nuevo) -> mostrarTpServicio(nuevo));
        this.cbTpServicio.getItems().setAll(ETipoServicio.values());
        this.cbTpServicio.getSelectionModel().select(ETipoServicio.LAVADO_PESO);
        this.cbModalidad.getItems().setAll(EModalidad.values());
        this.cbModalidad.getSelectionModel().selectFirst();
        this.cbCategoria.getItems().setAll(ECategoria.values());
        this.cbCategoria.getSelectionModel().selectFirst();
        this.txtEstado.setText("Pendiente");
        this.txtEstado.setEditable(false);
        this.txtPeso.setPromptText("Mínimo 1kg");
        this.txtCantidad.setPromptText("Mayor que 0");
        this.txtPeso.textProperty().addListener((obs, a, n) -> actualizarDetalle());
        this.txtCantidad.textProperty().addListener((obs, a, n) -> actualizarDetalle());
        this.cbTpServicio.valueProperty().addListener((obs, a, n) -> actualizarDetalle());
        this.cbModalidad.valueProperty().addListener((obs, a, n) -> actualizarDetalle());
        this.cbCategoria.valueProperty().addListener((obs, a, n) -> actualizarDetalle());

        //Asociar columnas de tableview de órdenes
        this.columnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        this.columnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        this.columnFecha.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        this.columnServicio.setCellValueFactory(new PropertyValueFactory<>("servicio"));
        this.columnModalidad.setCellValueFactory(new PropertyValueFactory<>("modalidad"));
        this.columnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        this.columnValorFinal.setCellValueFactory(new PropertyValueFactory<>("valorFinal"));
        this.tableViewOrdenes.setItems(ordenes);

        actualizarDetalle();
        mostrarOrdenes();
        cargarOrden();
        clientes.add(amelia);

    }

    //Mostrar información según tipo de servicio
    private void mostrarTpServicio(ETipoServicio tipo) {
        mostrar(vbLavadoPeso, tipo == ETipoServicio.LAVADO_PESO);
        mostrar(vbLavadoSeco, tipo == ETipoServicio.LAVADO_SECO);
    }

    //Cambiar elementos visibles
    private void mostrar(VBox vbox, boolean visible) {
        vbox.setVisible(visible);
        vbox.setManaged(visible);
    }

    //Pestañas de órdenes y clientes
    @FXML
    private void mostrarOrdenes() {
        mostrar(vbOrden, true);
        mostrar(vbCliente, false);
    }

    @FXML
    private void mostrarClientes() {
        mostrar(vbCliente, true);
        mostrar(vbOrden, false);
    }

    //Crear orden
    private Orden crearOrden(String codigo) {
        LocalDate fechaIngreso = LocalDate.now();
        EModalidad modalidad = this.cbModalidad.getValue();
        if (cbTpServicio.getValue() == ETipoServicio.LAVADO_PESO) {
            double peso = 0;
            try {
                peso = Double.parseDouble(this.txtPeso.getText());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Ingrese un peso");
            }
            return new LavadoPeso(codigo, fechaIngreso, modalidad, peso, clienteEditable);
        } else {
            ECategoria categoria = this.cbCategoria.getValue();
            int cantidad = 0;
            try {
                cantidad = Integer.parseInt(this.txtCantidad.getText());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Ingrese una cantidad");
            }
            return new LavadoSeco(codigo, fechaIngreso, modalidad, clienteEditable, categoria, cantidad);
        }
    }

    //Limpiar
    @FXML
    void handleLimpiar() {
        this.txtCodigo.setText("");
        this.txtPeso.setText("");
        this.txtCantidad.setText("");
        this.ordenEditable = null;
        this.txtRut.setText("");
        this.txtNombres.setText("");
        this.txtApellidos.setText("");
        this.txtTelefono.setText("");
        this.txtCorreo.setText("");
    }

    //Actualización de detalle en tiempo real
    private void actualizarDetalle() {
        try {
            Orden o = crearOrden("temp");
            mostrarMontos(o.getValorBase(), o.calculoDescuento(),
                    o.calculoRecargo(), o.getValorFinal());
        } catch (IllegalArgumentException e) {
            mostrarMontos(0, 0, 0, 0);
        }
    }

    private void mostrarMontos(double base, double descuento, double recargo, double total) {
        lblValorBase.setText(String.format("$%.0f", base));
        lblDescuento.setText(String.format("$%.0f", descuento));
        lblRecargo.setText(String.format("$%.0f", recargo));
        lblValorFinal.setText(String.format("$%.0f", total));
    }

    //Registrar
    @FXML
    void handleRegistrar() {
        try {
            ordenes.add(crearOrden(txtCodigo.getText().trim()));
            actualizarDetalle();
            handleLimpiar();
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    //Eliminar
    @FXML
    void handleEliminar() {
        this.ordenEditable = this.tableViewOrdenes.getSelectionModel().getSelectedItem();
        this.tableViewOrdenes.getItems().remove(this.ordenEditable);
        handleLimpiar();
    }

    //Marcar entregada
    @FXML
    void marcarEntregada() {
        this.ordenEditable = this.tableViewOrdenes.getSelectionModel().getSelectedItem();
        ordenEditable.cambiarEstado();
        tableViewOrdenes.refresh();
        txtEstado.setText(String.valueOf(ordenEditable.getEstado()));
    }

    //Cargar orden
    @FXML
    void cargarOrden() {
        tableViewOrdenes.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, orden) -> {
                    if (orden == null) {
                        btnModificar.setDisable(true);
                        return;
                    }
                    txtCodigo.setText(orden.getCodigo());
                    txtFechaIngreso.setText(orden.getFechaIngreso().format(ofPattern("dd/MM/yyyy")));
                    cbTpServicio.setValue(orden.getServicio());
                    cbModalidad.setValue(orden.getModalidad());
                    txtEstado.setText(String.valueOf(orden.getEstado()));
                    if (orden instanceof LavadoPeso lp) {
                        txtPeso.setText(String.valueOf(lp.getPeso()));
                    } else if (orden instanceof LavadoSeco ls) {
                        cbCategoria.setValue(ls.getCategoria());
                        txtCantidad.setText(String.valueOf(ls.getCantidadCategoria()));
                    }
                    btnModificar.setDisable(orden.getEstado() == EEstado.ENTREGADA);
                });
    }

    @FXML
    void handleEditar() {
        Orden seleccionada = tableViewOrdenes.getSelectionModel().getSelectedItem();
        if (seleccionada == null || seleccionada.getEstado() != EEstado.PENDIENTE) {
            return;
        }
        ordenEditable = seleccionada;
        btnRegistrar.setText("Guardar cambios");
    }
}