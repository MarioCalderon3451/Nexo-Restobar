package nexobar.com.example.nexorestobar.model;

import java.time.LocalDate;

public class PlatoCocina extends ItemPedido {
    private String terminoCoccion;
    private boolean esParaCompartir;

    public PlatoCocina() {
    }

    public PlatoCocina(String idPedido, String numeroComanda, LocalDate fecha, String nombre, int precioBase, int cantidad, String estado, String terminoCoccion, boolean esParaCompartir) {
        super(idPedido, numeroComanda, fecha, nombre, precioBase, cantidad, estado);
        this.terminoCoccion = terminoCoccion;
        this.esParaCompartir = esParaCompartir;
    }

    public String getTerminoCoccion() {
        return terminoCoccion;
    }

    public void setTerminoCoccion(String terminoCoccion) {
        this.terminoCoccion = terminoCoccion;
    }

    public boolean isEsParaCompartir() {
        return esParaCompartir;
    }

    public void setEsParaCompartir(boolean esParaCompartir) {
        this.esParaCompartir = esParaCompartir;
    }

    @Override
    public String toString() {
        return super.toString() + "PlatoCocina{" +
                "terminoCoccion='" + terminoCoccion + '\'' +
                ", esParaCompartir=" + esParaCompartir +
                '}';
    }

    @Override
    public int calcularSubtotal() {
        int total = precioBase * cantidad;
        if (esParaCompartir) {
            total = (int) Math.round(total * 1.10);
        }
        return total;
    }

    @Override
    public int calcularTiempoPreparacion() {
        if ("A punto".equalsIgnoreCase(terminoCoccion)) {
            return 15;
        }
        if ("Tres cuartos".equalsIgnoreCase(terminoCoccion)) {
            return 20;
        }
        if ("Bien cocido".equalsIgnoreCase(terminoCoccion)) {
            return 30;
        }
        return 18;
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