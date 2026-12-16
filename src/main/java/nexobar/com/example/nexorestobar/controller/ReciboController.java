package nexobar.com.example.nexorestobar.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import nexobar.com.example.nexorestobar.model.BebidaBarra;
import nexobar.com.example.nexorestobar.model.ItemPedido;
import nexobar.com.example.nexorestobar.model.PlatoCocina;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReciboController {

    @FXML private Label lblFechaHoy;
    @FXML private Label lblComandaRecibo;
    @FXML private TableView<ItemPedido> tablaRecibo;
    @FXML private TableColumn<ItemPedido, String> colReciboItem;
    @FXML private TableColumn<ItemPedido, Integer> colReciboCant;
    @FXML private TableColumn<ItemPedido, Integer> colReciboSubtotal;
    @FXML private TableColumn<ItemPedido, String> colReciboDetalle;
    @FXML private Label lblTotalRecibo;

    private final ObservableList<ItemPedido> datosRecibo = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        LocalDate hoy = LocalDate.now();
        lblFechaHoy.setText("Fecha: " + hoy.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        colReciboItem.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colReciboCant.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getCantidad()).asObject());
        colReciboSubtotal.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().calcularSubtotal()).asObject());
        colReciboDetalle.setCellValueFactory(data -> new SimpleStringProperty(describirDetalle(data.getValue())));

        tablaRecibo.setItems(datosRecibo);
    }

    public void cargarRecibo(String numeroComanda, List<ItemPedido> items) {
        lblComandaRecibo.setText("Comanda: " + (numeroComanda == null || numeroComanda.isEmpty() ? "-" : numeroComanda));
        datosRecibo.clear();

        int total = 0;
        if (items != null) {
            for (ItemPedido item : items) {
                if (numeroComanda == null || numeroComanda.isEmpty() || numeroComanda.equalsIgnoreCase(item.getNumeroComanda())) {
                    datosRecibo.add(item);
                    total += item.calcularSubtotal();
                }
            }
        }
        lblTotalRecibo.setText("Total a pagar: $" + total);
    }

    private String describirDetalle(ItemPedido item) {
        if (item instanceof PlatoCocina) {
            PlatoCocina plato = (PlatoCocina) item;
            return plato.getTerminoCoccion() + (plato.isEsParaCompartir() ? " (Compartir)" : "");
        }
        if (item instanceof BebidaBarra) {
            BebidaBarra bebida = (BebidaBarra) item;
            if (bebida.isEsSoda()) {
                return bebida.isConHielo() ? "Soda con hielo" : "Soda sin hielo";
            }
            return "Hielo: " + bebida.getNivelHielo();
        }
        return "";
    }

    @FXML
    private void onCerrar() {
        Stage stage = (Stage) lblTotalRecibo.getScene().getWindow();
        stage.close();
    }
}