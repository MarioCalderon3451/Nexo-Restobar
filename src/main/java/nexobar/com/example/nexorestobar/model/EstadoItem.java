package nexobar.com.example.nexorestobar.model;

import java.time.LocalDate;

public abstract class EstadoItem implements IGestion {
    protected String idpedido;
    protected String NumeroComanda;
    protected LocalDate Fecha;
    protected String nombre;
    protected int precioBase;
    protected int cantidad;
    protected String estado;

    public ItemPedido() {
    }

    public ItemPedido(String idpedido, String numeroComanda, LocalDate fecha, String nombre, int precioBase, int cantidad, String estado) {
        this.idpedido = idpedido;
        this.numeroComanda = numeroComanda;
        this.fecha = fecha;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.cantidad = cantidad;
        this.estado = estado;
    }

    public String getIdpedido(){
        return idpedido;
    }

    public void setIdpedido(String idpedido){
        this.idpedido = idpedido;
    }

    public String getNumeroComanda(){
        return numeroComanda;
    }

    public void setNumeroComanda(String numeroComanda){
        this.numeroComanda = numeroComanda;
    }

    public LocalDate getFecha(){
        return fecha;
    }

    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public int getPrecioBase(){
        return precioBase;
    }

    public void setPrecioBase(int precioBase){
        this.precioBase = precioBase;
    }

    public int getCantidad(){
        return cantidad;
    }

    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }

    public String getEstado(){
        return estado;

    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    @Override
    public String toString(){
        return "Itempedido{" +
                "idpedido='" + idpedido + '\'' +
                ", nombre='" + nombre + '\'' +
                ", cantidad='" + cantidad + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
    public abstract int calcularsubtotal();
}
