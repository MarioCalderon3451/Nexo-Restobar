package nexobar.com.example.nexorestobar.model;

import java.time.LocalDate;

public class BebidaBarra extends ItemPedido {
    private double gradosAlcohol;
    private String nivelHielo;
    private boolean esSoda;
    private boolean conHielo;

    public BebidaBarra() {
    }

    public BebidaBarra(String idPedido, String numeroComanda, LocalDate fecha, String nombre, int precioBase, int cantidad, String estado, double gradosAlcohol, String nivelHielo, boolean esSoda, boolean conHielo) {
        super(idPedido, numeroComanda, fecha, nombre, precioBase, cantidad, estado);
        this.gradosAlcohol = gradosAlcohol;
        this.nivelHielo = nivelHielo;
        this.esSoda = esSoda;
        this.conHielo = conHielo;
    }

    public double getGradosAlcohol() {
        return gradosAlcohol;
    }

    public void setGradosAlcohol(double gradosAlcohol) {
        this.gradosAlcohol = gradosAlcohol;
    }

    public String getNivelHielo() {
        return nivelHielo;
    }

    public void setNivelHielo(String nivelHielo) {
        this.nivelHielo = nivelHielo;
    }

    public boolean isEsSoda() {
        return esSoda;
    }

    public void setEsSoda(boolean esSoda) {
        this.esSoda = esSoda;
    }

    public boolean isConHielo() {
        return conHielo;
    }

    public void setConHielo(boolean conHielo) {
        this.conHielo = conHielo;
    }

    @Override
    public String toString() {
        return super.toString() + "BebidaBarra{" +
                "gradosAlcohol=" + gradosAlcohol +
                ", nivelHielo='" + nivelHielo + '\'' +
                ", esSoda=" + esSoda +
                ", conHielo=" + conHielo +
                '}';
    }

    @Override
    public int calcularSubtotal() {
        return precioBase * cantidad;
    }

    @Override
    public int calcularTiempoPreparacion() {
        if (esSoda) {
            return 3;
        }
        if (gradosAlcohol >= 15.0) {
            return 7;
        }
        if (gradosAlcohol > 0.0) {
            return 5;
        }
        return 4;
    }

    @Override
    public void avanzarEstado() {
        if ("Pendiente".equalsIgnoreCase(estado)) {
            estado = "En preparación";
        } else if ("En preparación".equalsIgnoreCase(estado)) {
            estado = "Listo";
        } else if ("Listo".equalsIgnoreCase(estado)) {
            estado = "Entregado";
        }
    }
}