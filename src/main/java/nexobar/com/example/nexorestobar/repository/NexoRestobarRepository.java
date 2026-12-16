package nexobar.com.example.nexorestobar.repository;

import nexobar.com.example.nexorestobar.model.BebidaBarra;
import nexobar.com.example.nexorestobar.model.Comanda;
import nexobar.com.example.nexorestobar.model.ItemPedido;
import nexobar.com.example.nexorestobar.model.PlatoCocina;
import nexobar.com.example.nexorestobar.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class NexoRestobarRepository {

    public void guardarComanda(Comanda comanda) throws SQLException {
        String sql = "INSERT INTO comandas (numero_comanda, numero_mesa, nombre_garzon, hora_apertura, estado_comanda) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, comanda.getNumeroComanda());
            ps.setInt(2, comanda.getNumeroMesa());
            ps.setString(3, comanda.getNombreGarzon());
            ps.setTime(4, Time.valueOf(comanda.getHoraApertura() != null ? comanda.getHoraApertura() : LocalTime.now()));
            ps.setString(5, comanda.getEstadoComanda());
            ps.executeUpdate();
        }
    }

    public void insertarItem(ItemPedido item) throws SQLException {
        String sql = "INSERT INTO items_pedido (" +
                "id_pedido, numero_comanda, fecha, tipo_item, nombre, precio_base, cantidad, estado, " +
                "termino_coccion, es_para_compartir, grados_alcohol, nivel_hielo, es_soda, con_hielo" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getIdpedido());
            ps.setString(2, item.getNumeroComanda());
            ps.setDate(3, Date.valueOf(item.getFecha() != null ? item.getFecha() : LocalDate.now()));
            ps.setString(5, item.getNombre());
            ps.setInt(6, item.getPrecioBase());
            ps.setInt(7, item.getCantidad());
            ps.setString(8, item.getEstado());

            if (item instanceof PlatoCocina) {
                PlatoCocina plato = (PlatoCocina) item;
                ps.setString(4, "PLATO");
                ps.setString(9, plato.getTerminoCoccion());
                ps.setBoolean(10, plato.isEsParaCompartir());
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.BOOLEAN);
                ps.setNull(14, Types.BOOLEAN);
            } else if (item instanceof BebidaBarra) {
                BebidaBarra bebida = (BebidaBarra) item;
                ps.setString(4, "BEBIDA");
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
                ps.setDouble(11, bebida.getGradosAlcohol());
                ps.setString(12, bebida.getNivelHielo());
                ps.setBoolean(13, bebida.isEsSoda());
                ps.setBoolean(14, bebida.isConHielo());
            }
            ps.executeUpdate();
        }
    }

    public List<ItemPedido> listarItems() throws SQLException {
        List<ItemPedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM items_pedido ORDER BY fecha DESC, id_pedido ASC";

        try (Connection conn = Conexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String idPedido = rs.getString("id_pedido");
                String numeroComanda = rs.getString("numero_comanda");
                LocalDate fecha = rs.getDate("fecha").toLocalDate();
                String tipoItem = rs.getString("tipo_item");
                String nombre = rs.getString("nombre");
                int precioBase = rs.getInt("precio_base");
                int cantidad = rs.getInt("cantidad");
                String estado = rs.getString("estado");

                if ("PLATO".equalsIgnoreCase(tipoItem)) {
                    String terminoCoccion = rs.getString("termino_coccion");
                    boolean esParaCompartir = rs.getBoolean("es_para_compartir");
                    lista.add(new PlatoCocina(idPedido, numeroComanda, fecha, nombre, precioBase, cantidad, estado, terminoCoccion, esParaCompartir));
                } else {
                    double gradosAlcohol = rs.getDouble("grados_alcohol");
                    String nivelHielo = rs.getString("nivel_hielo");
                    boolean esSoda = rs.getBoolean("es_soda");
                    boolean conHielo = rs.getBoolean("con_hielo");
                    lista.add(new BebidaBarra(idPedido, numeroComanda, fecha, nombre, precioBase, cantidad, estado, gradosAlcohol, nivelHielo, esSoda, conHielo));
                }
            }
        }
        return lista;
    }

    public void actualizarEstadoItem(String idPedido, String nuevoEstado) throws SQLException {
        String sql = "UPDATE items_pedido SET estado = ? WHERE id_pedido = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setString(2, idPedido);
            ps.executeUpdate();
        }
    }

    public void eliminarItem(String idPedido) throws SQLException {
        String sql = "DELETE FROM items_pedido WHERE id_pedido = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idPedido);
            ps.executeUpdate();
        }
    }
}