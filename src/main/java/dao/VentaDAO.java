package dao;

import modelo.DetalleVenta;
import modelo.Venta;

import java.sql.*;
import java.util.List;

public class VentaDAO {

    private String url = "jdbc:postgresql://localhost:5432/minimarket_db";
    private String usuario = "postgres";
    private String contrasena = "futbolmivida22"; // <-- ¡Pon tu clave!

    public void registrarVenta(Venta venta, List<DetalleVenta> listaDetalles) {
        // Consultas SQL
        String sqlVenta = "INSERT INTO venta (total) VALUES (?)";
        String sqlDetalle = "INSERT INTO detalle_venta (id_venta, id_producto, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, usuario, contrasena)) {

            // 1. ¡INICIAMOS LA TRANSACCIÓN! Pausamos el guardado automático
            con.setAutoCommit(false);

            // Statement.RETURN_GENERATED_KEYS nos permite recuperar el ID que Postgres le dará a la venta
            try (PreparedStatement psVenta = con.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {

                // 2. Guardamos la Cabecera (Venta)
                psVenta.setInt(1, venta.getTotal());
                psVenta.executeUpdate();

                // 3. Rescatamos el ID generado
                ResultSet rsId = psVenta.getGeneratedKeys();
                int idVentaGenerado = 0;
                if (rsId.next()) {
                    idVentaGenerado = rsId.getInt(1);
                }

                // 4. Guardamos los Detalles
                try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle)) {
                    for (DetalleVenta detalle : listaDetalles) {
                        // Al detalle le asignamos el ID de la factura que acabamos de crear
                        psDetalle.setInt(1, idVentaGenerado);
                        psDetalle.setInt(2, detalle.getIdProducto());
                        psDetalle.setInt(3, detalle.getCantidad());
                        psDetalle.setInt(4, detalle.getPrecioUnitario());
                        psDetalle.executeUpdate();
                    }
                }

                // 5. ¡EL MOMENTO DE LA VERDAD! Si llegamos hasta aquí sin errores, confirmamos todo.
                con.commit();
                System.out.println("¡Venta registrada con éxito! Factura N°: " + idVentaGenerado);

            } catch (SQLException e) {
                // Si algo falla dentro del proceso, deshacemos todo.
                con.rollback();
                System.out.println("Error en el registro. Se canceló la venta: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}
