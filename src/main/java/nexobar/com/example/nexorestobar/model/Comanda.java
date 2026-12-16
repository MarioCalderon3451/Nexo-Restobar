package nexobar.com.example.nexorestobar.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Comanda {
    private String numeroComanda;
    private int numeroMesa;
    private String nombreGarzon;
    private LocalTime horaApertura;
    private String estadoComanda;
    private List<ItemPedido> listaItems;

    public Comanda() {
        this.listaItems = new ArrayList<>();
    }

    public Comanda(String numeroComanda, int numeroMesa, String nombreGarzon, LocalTime horaApertura, String estadoComanda, List<ItemPedido> listaItems) {
        this.numeroComanda = numeroComanda;
        this.numeroMesa = numeroMesa;
        this.nombreGarzon = nombreGarzon;
        this.horaApertura = horaApertura;
        this.estadoComanda = estadoComanda;
        this.listaItems = listaItems;
    }

    public String getNumeroComanda() {
        return numeroComanda;
    }

    public void setNumeroComanda(String numeroComanda) {
        this.numeroComanda = numeroComanda;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public String getNombreGarzon() {
        return nombreGarzon;
    }

    public void setNombreGarzon(String nombreGarzon) {
        this.nombreGarzon = nombreGarzon;
    }

    public LocalTime getHoraApertura() {
        return horaApertura;
    }

    public void setHoraApertura(LocalTime horaApertura) {
        this.horaApertura = horaApertura;
    }

    public String getEstadoComanda() {
        return estadoComanda;
    }

    public void setEstadoComanda(String estadoComanda) {
        this.estadoComanda = estadoComanda;
    }

    public List<ItemPedido> getListaItems() {
        return listaItems;
    }

    public void setListaItems(List<ItemPedido> listaItems) {
        this.listaItems = listaItems;
    }

    @Override
    public String toString() {
        return "Comanda{" +
                "numeroComanda='" + numeroComanda + '\'' +
                ", numeroMesa=" + numeroMesa +
                ", estadoComanda='" + estadoComanda + '\'' +
                '}';
    }
}