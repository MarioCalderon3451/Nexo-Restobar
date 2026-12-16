package nexobar.com.example.nexorestobar.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import nexobar.com.example.nexorestobar.model.BebidaBarra;
import nexobar.com.example.nexorestobar.model.Comanda;
import nexobar.com.example.nexorestobar.model.ItemPedido;
import nexobar.com.example.nexorestobar.model.PlatoCocina;
import nexobar.com.example.nexorestobar.repository.NexoRestobarRepository;
import java.util.ArrayList;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MainController {

    @FXML private TextField txtNumeroComanda;
    @FXML private TextField txtNumeroMesa;
    @FXML private TextField txtNombreGarzon;

    @FXML private ComboBox<String> cmbTipoItem;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecioBase;
    @FXML private TextField txtCantidad;

    @FXML private VBox boxPlato;
    @FXML private ComboBox<String> cmbTerminoCoccion;
    @FXML private CheckBox chkParaCompartir;

    @FXML private VBox boxBebida;
    @FXML private TextField txtGradosAlcohol;
    @FXML private ComboBox<String> cmbNivelHielo;
    @FXML private CheckBox chkEsSoda;
    @FXML private HBox boxOpcionesSoda;
    @FXML private RadioButton rbConHielo;
    @FXML private RadioButton rbSinHielo;

    @FXML private Label lblMensaje;
    @FXML private Label lblTiempoTotal;
    @FXML private Label lblTotalComanda;

    @FXML private TableView<ItemPedido> tablaItems;
    @FXML private TableColumn<ItemPedido, String> colId;
    @FXML private TableColumn<ItemPedido, String> colComanda;
    @FXML private TableColumn<ItemPedido, String> colNombre;
    @FXML private TableColumn<ItemPedido, Integer> colCantidad;
    @FXML private TableColumn<ItemPedido, Integer> colSubtotal;
    @FXML private TableColumn<ItemPedido, Integer> colTiempo;
    @FXML private TableColumn<ItemPedido, String> colEstado;

    private final NexoRestobarRepository repository = new NexoRestobarRepository();
    private final ObservableList<ItemPedido> itemsObservable = FXCollections.observableArrayList();
    private int correlativoItem = 1;

    @FXML
    public void initialize() {
        cmbTipoItem.setItems(FXCollections.observableArrayList("Plato de Cocina", "Bebida de Barra"));
        cmbTipoItem.getSelectionModel().selectFirst();

        cmbTerminoCoccion.setItems(FXCollections.observableArrayList("A punto", "Tres cuartos", "Bien cocido"));
        cmbTerminoCoccion.getSelectionModel().selectFirst();

        cmbNivelHielo.setItems(FXCollections.observableArrayList("Sin hielo", "Poco hielo", "Normal", "Mucho hielo"));
        cmbNivelHielo.getSelectionModel().select("Normal");

        if (txtNumeroComanda.getText().isEmpty()) {
            String fechaCompacta = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            txtNumeroComanda.setText("CMD-" + fechaCompacta + "-001");
        }

        configurarColumnas();
        tablaItems.setItems(itemsObservable);
        onCambiarTipoItem();
        onCambiarSoda();
        cargarItemsDesdeBD();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIdpedido()));
        colComanda.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNumeroComanda()));
        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colCantidad.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getCantidad()).asObject());
        colSubtotal.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().calcularSubtotal()).asObject());
        colTiempo.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().calcularTiempoPreparacion()).asObject());
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));
    }

    @FXML
    private void onCambiarTipoItem() {
        boolean esPlato = "Plato de Cocina".equals(cmbTipoItem.getValue());
        boxPlato.setVisible(esPlato);
        boxPlato.setManaged(esPlato);
        boxBebida.setVisible(!esPlato);
        boxBebida.setManaged(!esPlato);
    }

    @FXML
    private void onCambiarSoda() {
        boolean esSoda = chkEsSoda.isSelected();
        boxOpcionesSoda.setDisable(!esSoda);
        if (esSoda) {
            txtGradosAlcohol.setText("0.0");
        }
    }

    @FXML
    private void onGuardarComanda() {
        try {
            String numComanda = txtNumeroComanda.getText().trim();
            int mesa = Integer.parseInt(txtNumeroMesa.getText().trim());
            String garzon = txtNombreGarzon.getText().trim();

            if (numComanda.isEmpty() || garzon.isEmpty()) {
                mostrarMensaje("Completa número de comanda y garzón.", true);
                return;
            }

            Comanda comanda = new Comanda(numComanda, mesa, garzon, LocalTime.now(), "Abierta", new ArrayList<>());
            repository.guardarComanda(comanda);
            mostrarMensaje("Comanda " + numComanda + " guardada.", false);
        } catch (NumberFormatException e) {
            mostrarMensaje("El número de mesa debe ser numérico.", true);
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar comanda: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onAgregarItem() {
        try {
            String numComanda = txtNumeroComanda.getText().trim();
            String nombre = txtNombre.getText().trim();
            int precioBase = Integer.parseInt(txtPrecioBase.getText().trim());
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());

            if (numComanda.isEmpty() || nombre.isEmpty() || precioBase <= 0 || cantidad <= 0) {
                mostrarMensaje("Revisa comanda, nombre, precio base y cantidad.", true);
                return;
            }

            String idPedido = "ITM-" + System.currentTimeMillis() + "-" + (correlativoItem++);
            LocalDate fechaHoy = LocalDate.now();
            String estadoInicial = "Pendiente";
            ItemPedido nuevoItem;

            if ("Plato de Cocina".equals(cmbTipoItem.getValue())) {
                String termino = cmbTerminoCoccion.getValue();
                boolean compartir = chkParaCompartir.isSelected();
                nuevoItem = new PlatoCocina(idPedido, numComanda, fechaHoy, nombre, precioBase, cantidad, estadoInicial, termino, compartir);
            } else {
                double grados = Double.parseDouble(txtGradosAlcohol.getText().trim().replace(",", "."));
                String nivelHielo = cmbNivelHielo.getValue();
                boolean esSoda = chkEsSoda.isSelected();
                boolean conHielo = esSoda && rbConHielo.isSelected();
                nuevoItem = new BebidaBarra(idPedido, numComanda, fechaHoy, nombre, precioBase, cantidad, estadoInicial, grados, nivelHielo, esSoda, conHielo);
            }

            repository.insertarItem(nuevoItem);
            cargarItemsDesdeBD();
            onLimpiarFormulario();
            mostrarMensaje("Ítem agregado correctamente.", false);
        } catch (NumberFormatException e) {
            mostrarMensaje("Revisa que precio, cantidad y grados sean números válidos.", true);
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar ítem: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onAvanzarEstado() {
        ItemPedido seleccionado = tablaItems.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un ítem de la tabla.", true);
            return;
        }
        seleccionado.avanzarEstado();
        try {
            repository.actualizarEstadoItem(seleccionado.getIdpedido(), seleccionado.getEstado());
            cargarItemsDesdeBD();
            mostrarMensaje("Estado actualizado a: " + seleccionado.getEstado(), false);
        } catch (SQLException e) {
            mostrarMensaje("Error al actualizar estado: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onEliminarItem() {
        ItemPedido seleccionado = tablaItems.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un ítem para eliminar.", true);
            return;
        }
        try {
            repository.eliminarItem(seleccionado.getIdpedido());
            cargarItemsDesdeBD();
            mostrarMensaje("Ítem eliminado.", false);
        } catch (SQLException e) {
            mostrarMensaje("Error al eliminar ítem: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onRefrescar() {
        cargarItemsDesdeBD();
    }

    @FXML
    private void onLimpiarFormulario() {
        txtNombre.clear();
        txtPrecioBase.clear();
        txtCantidad.clear();
        chkParaCompartir.setSelected(false);
        txtGradosAlcohol.clear();
        chkEsSoda.setSelected(false);
        rbConHielo.setSelected(true);
        onCambiarSoda();
    }

    @FXML
    private void onAbrirRecibo() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/nexobar/com/example/nexorestobar/recibo-view.fxml"));
            Parent root = loader.load();

            ReciboController reciboController = loader.getController();
            reciboController.cargarRecibo(txtNumeroComanda.getText().trim(), itemsObservable);

            Stage stage = new Stage();
            stage.setTitle("Recibo — " + txtNumeroComanda.getText().trim());
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            mostrarMensaje("No se pudo abrir la ventana de recibo: " + e.getMessage(), true);
        }
    }

    private void cargarItemsDesdeBD() {
        try {
            List<ItemPedido> lista = repository.listarItems();
            itemsObservable.setAll(lista);
            actualizarTotales();
        } catch (SQLException e) {
            mostrarMensaje("Error al cargar ítems: " + e.getMessage(), true);
        }
    }

    private void actualizarTotales() {
        int totalPesos = 0;
        int tiempoMaximo = 0;
        for (ItemPedido item : itemsObservable) {
            totalPesos += item.calcularSubtotal();
            int t = item.calcularTiempoPreparacion();
            if (t > tiempoMaximo) {
                tiempoMaximo = t;
            }
        }
        lblTotalComanda.setText("Total: $" + totalPesos);
        lblTiempoTotal.setText("Tiempo estimado: " + tiempoMaximo + " min");
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(esError ? "-fx-text-fill: #cf222e; -fx-font-weight: bold;" : "-fx-text-fill: #1a7f37; -fx-font-weight: bold;");
    }
}