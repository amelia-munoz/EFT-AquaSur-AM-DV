package com.example.etaquasuramdv.controller;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.VBox;
import javafx.util.converter.FormatStringConverter;
import javafx.util.converter.LocalDateStringConverter;
import com.example.etaquasuramdv.model.*;
import com.example.etaquasuramdv.dao.ClienteDAO;
import com.example.etaquasuramdv.dao.OrdenDAO;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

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
    @FXML
    private ComboBox<String> cbFiltro;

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
    private TextField txtBuscarOrden;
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
    @FXML
    private TextField txtBuscarCliente;

    //Label
    @FXML
    private Label lblDescuento;
    @FXML
    private Label lblRecargo;
    @FXML
    private Label lblValorBase;
    @FXML
    private Label lblValorFinal;
    @FXML
    private Label lblCantidadOrdenes;
    @FXML
    private Label lblCantidadClientes;
    @FXML
    private Label lblTotal;

    //Vbox
    @FXML
    private VBox vbLavadoPeso;
    @FXML
    private VBox vbLavadoSeco;
    @FXML
    private VBox vbOrden;
    @FXML
    private VBox vbCliente;
    @FXML
    private VBox vbOrdenesRegistradas;
    @FXML
    private VBox vbClientesRegistrados;

    //Button
    @FXML
    private Button btnOrden;
    @FXML
    private Button btnRegistrarOrden;
    @FXML
    private Button btnModificarOrden;
    @FXML
    private Button btnEliminarOrden;
    @FXML
    private Button btnEntregada;
    @FXML
    private Button btnLimpiarOrden;
    @FXML
    private Button btnLimpiarFiltrosOrdenes;
    @FXML
    private Button btnCliente;
    @FXML
    private Button btnRegistrarCliente;
    @FXML
    private Button btnModificarCliente;
    @FXML
    private Button btnEliminarCliente;
    @FXML
    private Button btnLimpiarCliente;
    @FXML
    private Button btnLimpiarFiltrosClientes;

    //Tableview y column órdenes
    @FXML
    private TableView<Orden> tableViewOrdenes;
    @FXML
    private TableColumn<Orden, String> columnCodigo;
    @FXML
    private TableColumn<Orden, String> columnCliente;
    @FXML
    private TableColumn<Orden, LocalDate> columnFecha;
    @FXML
    private TableColumn<Orden, String> columnServicio;
    @FXML
    private TableColumn<Orden, String> columnModalidad;
    @FXML
    private TableColumn<Orden, String> columnEstado;
    @FXML
    private TableColumn<Orden, Double> columnValorFinal;

    //Tableview y column clientes
    @FXML
    private TableView<Cliente> tableViewClientes;
    @FXML
    private TableColumn<Cliente, String> columnRUT;
    @FXML
    private TableColumn<Cliente, String> columnNombres;
    @FXML
    private TableColumn<Cliente, String> columnApellidos;
    @FXML
    private TableColumn<Cliente, String> columnTelefono;
    @FXML
    private TableColumn<Cliente, String> columnCorreo;

    private final ObservableList<Orden> ordenes = FXCollections.observableArrayList();
    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private final NumberFormat formato = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"));
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final OrdenDAO ordenDAO = new OrdenDAO();
    private Orden ordenEditable;
    private Cliente clienteEditable;

    private void cargarDB() {
        try {
            clientes.setAll(clienteDAO.read());
            ordenes.setAll(ordenDAO.read());
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "No se pudieron cargar los datos").showAndWait();
        }
    }

    //Initialize
    @FXML
    public void initialize() {

        //Cargar base de datos
        cargarDB();

        //Prompts orden
        this.txtCodigo.setPromptText("AQ-001");
        this.cbCliente.setItems(clientes);
        this.cbCliente.setPromptText("Seleccione un cliente");
        this.txtFechaIngreso.setText(LocalDate.now().format(ofPattern("dd/MM/yyyy")));
        this.txtFechaIngreso.setEditable(false);
        this.cbTpServicio.getItems().setAll(ETipoServicio.values());
        this.cbTpServicio.getSelectionModel().select(ETipoServicio.LAVADO_PESO);
        this.cbModalidad.getItems().setAll(EModalidad.values());
        this.cbModalidad.getSelectionModel().selectFirst();
        this.cbCategoria.getItems().setAll(ECategoria.values());
        this.cbCategoria.getSelectionModel().selectFirst();
        this.txtEstado.setText(EEstado.PENDIENTE.toString());
        this.txtEstado.setEditable(false);
        this.txtPeso.setPromptText("Mínimo 1kg");
        this.txtCantidad.setPromptText("Mayor que 0");

        //Prompts cliente
        this.txtRut.setPromptText("12345678-K");
        this.txtNombres.setPromptText("John");
        this.txtApellidos.setPromptText("Doe");
        this.txtTelefono.setPromptText("+56912345678");
        this.txtCorreo.setPromptText("correo@example.com");

        //Prompts filtros
        this.cbFiltro.getItems().setAll("Todos", "Pendiente", "Entregada");
        this.cbFiltro.getSelectionModel().selectFirst();

        //Asociar columnas de tableview de órdenes
        this.tableViewOrdenes.setItems(ordenes);
        this.columnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        this.columnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        this.columnFecha.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        this.columnFecha.setCellFactory(TextFieldTableCell.forTableColumn(new LocalDateStringConverter(ofPattern("dd/MM/yyyy"), null)));
        this.columnServicio.setCellValueFactory(new PropertyValueFactory<>("servicio"));
        this.columnModalidad.setCellValueFactory(new PropertyValueFactory<>("modalidad"));
        this.columnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        this.columnValorFinal.setCellValueFactory(new PropertyValueFactory<>("valorFinal"));
        this.columnValorFinal.setCellFactory(TextFieldTableCell.forTableColumn(new FormatStringConverter<>(formato)));

        //Asociar columnas de tableview clientes
        this.tableViewClientes.setItems(clientes);
        this.columnRUT.setCellValueFactory(new PropertyValueFactory<>("rut"));
        this.columnNombres.setCellValueFactory(new PropertyValueFactory<>("nombres"));
        this.columnApellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
        this.columnTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        this.columnCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));

        //Deshabilitar botones sin selección
        this.btnRegistrarOrden.setDisable(false);
        this.btnModificarOrden.setDisable(true);
        this.btnEntregada.setDisable(true);
        this.btnEliminarOrden.setDisable(true);
        this.btnRegistrarCliente.setDisable(false);
        this.btnModificarCliente.setDisable(true);
        this.btnEliminarCliente.setDisable(true);

        //Establecer defaults
        mostrarOrdenes();
        mostrarTpServicio(ETipoServicio.LAVADO_PESO);
        actualizarDetalle();
    }

    //Cambiar elementos visibles
    private void mostrar(VBox vbox, boolean visible) {
        vbox.setVisible(visible);
        vbox.setManaged(visible);
    }

    // Pestaña de órdenes
    @FXML
    private void mostrarOrdenes() {
        mostrar(vbOrden, true);
        mostrar(vbOrdenesRegistradas, true);
        mostrar(vbCliente, false);
        mostrar(vbClientesRegistrados, false);
    }

    // Pestaña de clientes
    @FXML
    private void mostrarClientes() {
        mostrar(vbCliente, true);
        mostrar(vbClientesRegistrados, true);
        mostrar(vbOrden, false);
        mostrar(vbOrdenesRegistradas, false);
    }

    //Mostrar información según tipo de servicio
    private void mostrarTpServicio(ETipoServicio tipo) {
        if (tipo == null) {
            return;
        }
        mostrar(vbLavadoPeso, tipo == ETipoServicio.LAVADO_PESO);
        mostrar(vbLavadoSeco, tipo == ETipoServicio.LAVADO_SECO);
    }

    //Actualización de detalle en tiempo real
    @FXML
    private void actualizarDetalle() {
        int totalOrdenes = tableViewOrdenes.getItems().size();
        int totalClientes = tableViewClientes.getItems().size();
        double sumaTotal = 0;
        for (Orden o : tableViewOrdenes.getItems()) {
            sumaTotal += o.getValorFinal();
        }
        this.lblCantidadOrdenes.setText(totalOrdenes + " órden(es) visualizada(s)");
        this.lblCantidadClientes.setText(totalClientes + " cliente(s) visualizado(s)");
        this.lblTotal.setText(formato.format(sumaTotal));
        try {
            Orden o = crearOrden("temp");
            mostrarMontos(o.getValorBase(), o.calculoDescuento(),
                    o.calculoRecargo(), o.getValorFinal());
        } catch (IllegalArgumentException e) {
            mostrarMontos(0, 0, 0, 0);
        }
    }

    private void mostrarMontos(double base, double descuento, double recargo, double total) {
        this.lblValorBase.setText(formato.format(base));
        this.lblDescuento.setText(formato.format(descuento));
        this.lblRecargo.setText(formato.format(recargo));
        this.lblValorFinal.setText(formato.format(total));
    }

    @FXML
    void handleTipoServicio() {
        mostrarTpServicio(cbTpServicio.getValue());
        actualizarDetalle();
    }

    // Limpiar
    @FXML
    void handleLimpiar() {
        this.clienteEditable = null;
        this.ordenEditable = null;

        this.btnRegistrarOrden.setText("Registrar orden");
        this.btnLimpiarOrden.setText("Limpiar");
        this.btnRegistrarCliente.setText("Registrar cliente");
        this.btnLimpiarCliente.setText("Limpiar");

        this.txtCodigo.setText("");
        this.txtFechaIngreso.setText(LocalDate.now().format(ofPattern("dd/MM/yyyy")));
        this.txtEstado.setText(EEstado.PENDIENTE.toString());
        this.txtPeso.setText("");
        this.txtCantidad.setText("");
        this.txtRut.setText("");
        this.txtNombres.setText("");
        this.txtApellidos.setText("");
        this.txtTelefono.setText("");
        this.txtCorreo.setText("");

        this.cbCliente.getSelectionModel().clearSelection();
        this.cbCliente.setValue(null);
        this.cbTpServicio.getSelectionModel().select(ETipoServicio.LAVADO_PESO);
        this.cbModalidad.getSelectionModel().selectFirst();
        this.cbCategoria.getSelectionModel().selectFirst();
        this.tableViewOrdenes.getSelectionModel().clearSelection();
        this.tableViewClientes.getSelectionModel().clearSelection();

        this.txtCodigo.setEditable(true);
        this.cbCliente.setDisable(false);
        this.txtFechaIngreso.setEditable(false);
        this.cbTpServicio.setDisable(false);
        this.cbModalidad.setDisable(false);
        this.txtEstado.setEditable(false);
        this.txtPeso.setEditable(true);
        this.cbCategoria.setDisable(false);
        this.txtCantidad.setEditable(true);

        this.txtRut.setEditable(true);
        this.txtNombres.setEditable(true);
        this.txtApellidos.setEditable(true);
        this.txtTelefono.setEditable(true);
        this.txtCorreo.setEditable(true);

        this.btnRegistrarOrden.setDisable(false);
        this.btnModificarOrden.setDisable(true);
        this.btnEntregada.setDisable(true);
        this.btnEliminarOrden.setDisable(true);

        this.btnRegistrarCliente.setDisable(false);
        this.btnModificarCliente.setDisable(true);
        this.btnEliminarCliente.setDisable(true);

        handleFiltrarOrdenes();
        handleBuscarClientes();
        actualizarDetalle();
    }

    //Limpiar filtros
    @FXML
    void handleLimpiarFiltros() {
        txtBuscarOrden.setText("");
        txtBuscarCliente.setText("");
        cbFiltro.getSelectionModel().selectFirst();
        tableViewOrdenes.setItems(ordenes);
        tableViewClientes.setItems(clientes);
        actualizarDetalle();
    }

    //Confirmaciones
    private boolean confirmar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje);
        return alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    //Orden
    //Crear orden
    private Orden crearOrden(String codigo) {
        LocalDate fechaIngreso = LocalDate.now();
        EModalidad modalidad = this.cbModalidad.getValue();
        if (cbTpServicio.getValue() == ETipoServicio.LAVADO_PESO) {
            double peso = 0;
            try {
                peso = Double.parseDouble(this.txtPeso.getText());
            } catch (IllegalArgumentException e) {
                e.getMessage();
            }
            return new LavadoPeso(codigo, fechaIngreso, modalidad, peso, cbCliente.getSelectionModel().getSelectedItem());
        } else {
            ECategoria categoria = this.cbCategoria.getValue();
            int cantidad = 0;
            try {
                cantidad = Integer.parseInt(this.txtCantidad.getText());
            } catch (IllegalArgumentException e) {
                e.getMessage();
            }
            return new LavadoSeco(codigo, fechaIngreso, modalidad, cbCliente.getSelectionModel().getSelectedItem(), categoria, cantidad);
        }
    }

    //Validar código
    private boolean existeCodigo(String codigo) {
        for (Orden o : ordenes) {
            if (o.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    //Registrar orden
    @FXML
    void handleRegistrarOrden() {
        try {
            if (ordenEditable == null) {
                if (existeCodigo(txtCodigo.getText())) {
                    throw new IllegalArgumentException("Ya existe una orden con ese código");
                }
                ordenDAO.create(crearOrden(txtCodigo.getText()));
            } else {
                if (!ordenEditable.consultaEstado()) {
                    throw new IllegalArgumentException("No se puede modificar una orden entregada");
                }
                Orden temporal = crearOrden(ordenEditable.getCodigo());
                if (!confirmar("¿Guardar los cambios de la orden?")) {
                    return;
                }
                ordenEditable.setCliente(temporal.getCliente());
                ordenEditable.setModalidad(temporal.getModalidad());
                if (ordenEditable instanceof LavadoPeso lp && temporal instanceof LavadoPeso tp) {
                    lp.setPeso(tp.getPeso());
                } else if (ordenEditable instanceof LavadoSeco ls && temporal instanceof LavadoSeco ts) {
                    ls.setCategoria(ts.getCategoria());
                    ls.setCantidadCategoria(ts.getCantidadCategoria());
                }
                ordenDAO.update(ordenEditable);
            }
            cargarDB();
            handleLimpiar();
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        } catch (SQLException e) {
            cargarDB();
            handleLimpiar();
            new Alert(Alert.AlertType.ERROR, "No se pudo registrar la orden").showAndWait();
        }
    }

    //Marcar orden entregada
    @FXML
    void marcarEntregada() {
        Orden orden = tableViewOrdenes.getSelectionModel().getSelectedItem();
        if (orden == null) return;
        if (!orden.consultaEstado()) {
            new Alert(Alert.AlertType.ERROR, "La orden ya fue entregada").showAndWait();
            return;
        }
        try {
            if (!confirmar("¿Cambiar estado de la orden?")) {
                return;
            }
            orden.cambiarEstado();
            ordenDAO.update(orden);
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
            return;
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "No se pudo marcar como entregada").showAndWait();
        }
        cargarDB();
        handleLimpiar();
    }

    //Cargar orden
    @FXML
    void cargarOrden() {
        Orden orden = tableViewOrdenes.getSelectionModel().getSelectedItem();
        if (orden == null) return;

        this.btnRegistrarOrden.setText("Registrar orden");
        this.btnLimpiarOrden.setText("Limpiar");

        this.ordenEditable = orden;
        this.btnRegistrarOrden.setDisable(true);
        this.btnModificarOrden.setDisable(!orden.consultaEstado());
        this.btnEntregada.setDisable(!orden.consultaEstado());
        this.btnEliminarOrden.setDisable(!orden.consultaEstado());

        this.txtCodigo.setText(orden.getCodigo());
        this.cbCliente.setValue(orden.getCliente());
        this.txtFechaIngreso.setText(orden.getFechaIngreso().format(ofPattern("dd/MM/yyyy")));
        this.cbTpServicio.setValue(orden.getServicio());
        this.cbModalidad.setValue(orden.getModalidad());
        this.txtEstado.setText(String.valueOf(orden.getEstado()));

        if (orden instanceof LavadoPeso lp) {
            this.txtPeso.setText(String.valueOf(lp.getPeso()));
        } else if (orden instanceof LavadoSeco ls) {
            this.cbCategoria.setValue(ls.getCategoria());
            this.txtCantidad.setText(String.valueOf(ls.getCantidadCategoria()));
        }

        this.txtCodigo.setEditable(false);
        this.cbCliente.setDisable(true);
        this.txtFechaIngreso.setEditable(false);
        this.cbTpServicio.setDisable(true);
        this.cbModalidad.setDisable(true);
        this.txtEstado.setEditable(false);
        this.txtPeso.setEditable(false);
        this.cbCategoria.setDisable(true);
        this.txtCantidad.setEditable(false);

        actualizarDetalle();
    }

    //Editar orden
    @FXML
    void handleEditarOrden() {
        Orden orden = tableViewOrdenes.getSelectionModel().getSelectedItem();
        if (orden == null) return;
        if (!orden.consultaEstado()) {
            new Alert(Alert.AlertType.ERROR, "No se puede modificar una orden entregada").showAndWait();
            return;
        }
        this.cbCliente.setDisable(false);
        this.cbModalidad.setDisable(false);
        this.txtPeso.setEditable(true);
        this.cbCategoria.setDisable(false);
        this.txtCantidad.setEditable(true);
        this.cbTpServicio.setDisable(true);
        this.btnRegistrarOrden.setText("Guardar cambios");
        this.btnLimpiarOrden.setText("Cancelar");
        this.btnRegistrarOrden.setDisable(false);
    }

    //Eliminar orden
    @FXML
    void handleEliminarOrden() {
        Orden orden = tableViewOrdenes.getSelectionModel().getSelectedItem();
        if (orden == null) return;
        if (!orden.consultaEstado()) {
            new Alert(Alert.AlertType.ERROR, "No se puede eliminar una orden entregada").showAndWait();
            return;
        }
        if (!confirmar("¿Eliminar la orden " + orden.getCodigo() + "?")) {
            return;
        }
        try {
            ordenDAO.delete(orden);
            cargarDB();
            handleLimpiar();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "No se pudo eliminar la orden").showAndWait();
        }
    }

    //Filtro ordenes
    @FXML
    void handleBuscarOrdenes() {
        aplicarFiltros();
    }

    @FXML
    void handleFiltrarOrdenes() {
        aplicarFiltros();
    }

    private void aplicarFiltros() {
        ObservableList<Orden> filtradas = FXCollections.observableArrayList();
        String buscado = txtBuscarOrden.getText().toLowerCase();
        String estado = cbFiltro.getValue();
        for (Orden o : ordenes) {
            if (coincideTexto(o, buscado) && coincideEstado(o, estado)) {
                filtradas.add(o);
            }
        }
        tableViewOrdenes.setItems(filtradas);
        actualizarDetalle();
    }

    private boolean coincideTexto(Orden o, String buscado) {
        return o.getCodigo().toLowerCase().startsWith(buscado) || o.getCliente().getNombres().toLowerCase().contains(buscado) || o.getCliente().getApellidos().toLowerCase().contains(buscado);
    }

    private boolean coincideEstado(Orden o, String estado) {
        if (estado == null || estado.equals("Todos")) {
            return true;
        }
        if (estado.equals("Pendiente")) {
            return o.getEstado() == EEstado.PENDIENTE;
        }
        return o.getEstado() == EEstado.ENTREGADA;
    }

    //Cliente
    //Validar RUT
    private boolean existeRut(String rut) {
        for (Cliente c : clientes) {
            if (c.getRut().equalsIgnoreCase(rut)) {
                return true;
            }
        }
        return false;
    }

    //Registrar cliente
    @FXML
    void handleRegistrarCliente() {
        try {
            String rut = txtRut.getText();
            String nombres = txtNombres.getText();
            String apellidos = txtApellidos.getText();
            String telefono = txtTelefono.getText();
            String correo = txtCorreo.getText();

            if (clienteEditable == null) {
                if (existeRut(rut)) {
                    throw new IllegalArgumentException("Ya existe un cliente con ese RUT");
                }
                clienteDAO.create(new Cliente(rut, nombres, apellidos, telefono, correo));
            } else {
                new Cliente(rut, nombres, apellidos, telefono, correo);
                if (!confirmar("¿Guardar los cambios del cliente?")) {
                    return;
                }
                clienteEditable.setNombres(nombres);
                clienteEditable.setApellidos(apellidos);
                clienteEditable.setTelefono(telefono);
                clienteEditable.setCorreo(correo);
                clienteDAO.update(clienteEditable);
            }
            cargarDB();
            handleLimpiar();
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        } catch (SQLException e) {
            cargarDB();
            handleLimpiar();
            new Alert(Alert.AlertType.ERROR, "No se pudo guardar el cliente").showAndWait();
        }
    }

    //Cargar cliente
    @FXML
    void cargarCliente() {
        Cliente cliente = tableViewClientes.getSelectionModel().getSelectedItem();
        if (cliente == null) return;

        clienteEditable = cliente;
        txtRut.setText(cliente.getRut());
        txtNombres.setText(cliente.getNombres());
        txtApellidos.setText(cliente.getApellidos());
        txtTelefono.setText(cliente.getTelefono());
        txtCorreo.setText(cliente.getCorreo());

        txtRut.setEditable(false);
        txtNombres.setEditable(false);
        txtApellidos.setEditable(false);
        txtTelefono.setEditable(false);
        txtCorreo.setEditable(false);

        btnRegistrarCliente.setText("Registrar cliente");
        btnLimpiarCliente.setText("Limpiar");
        btnRegistrarCliente.setDisable(true);
        btnModificarCliente.setDisable(false);
        btnEliminarCliente.setDisable(false);
    }

    //Editar cliente
    @FXML
    void handleEditarCliente() {
        this.txtNombres.setEditable(true);
        this.txtApellidos.setEditable(true);
        this.txtTelefono.setEditable(true);
        this.txtCorreo.setEditable(true);
        this.btnRegistrarCliente.setText("Guardar cambios");
        this.btnLimpiarCliente.setText("Cancelar");
        this.btnRegistrarCliente.setDisable(false);
    }

    //Eliminar cliente
    @FXML
    void handleEliminarCliente() {
        Cliente cliente = tableViewClientes.getSelectionModel().getSelectedItem();
        if (cliente == null) return;
        for (Orden o : ordenes) {
            if (o.getCliente().getRut().equalsIgnoreCase(cliente.getRut())) {
                new Alert(Alert.AlertType.ERROR, "El cliente tiene órdenes registradas").showAndWait();
                return;
            }
        }
        if (!confirmar("¿Eliminar al cliente " + cliente.getNombres() + " " + cliente.getApellidos() + "?")) {
            return;
        }
        try {
            clienteDAO.delete(cliente);
            cargarDB();
            handleLimpiar();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "No se pudo eliminar el cliente").showAndWait();
        }
    }

    //Buscar cliente
    @FXML
    void handleBuscarClientes() {
        ObservableList<Cliente> buscados = FXCollections.observableArrayList();
        String buscado = txtBuscarCliente.getText().toLowerCase();
        for (Cliente c : clientes) {
            if (c.getNombres().toLowerCase().contains(buscado) || c.getApellidos().toLowerCase().contains(buscado) || c.getRut().toLowerCase().startsWith(buscado)) {
                buscados.add(c);
            }
        }
        tableViewClientes.setItems(buscados);
        actualizarDetalle();
    }
}
