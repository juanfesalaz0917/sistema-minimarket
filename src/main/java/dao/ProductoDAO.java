package dao;

import modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private String url = "jdbc:postgresql://localhost:5432/minimarket_db";
    private String usuario = "postgres";
    private String contrasena = "futbolmivida22"; // <-- ¡No olvides poner tu clave!

    // MÉTODO 1: GUARDAR
    public void guardarProducto(Producto p) {
        // Solo enviamos los 3 datos que llenamos en Java
        String sql = "INSERT INTO producto (nombre, codigo_barras, precio_venta) VALUES (?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCodigoBarras());
            ps.setInt(3, p.getPrecioVenta());

            ps.executeUpdate();
            System.out.println("¡Producto '" + p.getNombre() + "' guardado con éxito!");

        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // MÉTODO 2: LISTAR
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto";

        try (Connection con = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                // Aquí sí leemos el ID que nos manda la base de datos
                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setCodigoBarras(rs.getString("codigo_barras"));
                p.setPrecioVenta(rs.getInt("precio_venta"));

                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println(STR."Error al listar: \{e.getMessage()}");
        }
        return lista;
    }

    public Producto buscarPorId(int id) {
        Producto p = null; // Empezamos con null por si no encontramos nada
        String sql = "SELECT * FROM producto WHERE id_producto = ?";

        try (Connection con = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Sustituimos el ? por el ID que recibimos como parámetro
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Si hubo un resultado, "llenamos" el objeto Producto
                    p = new Producto();
                    p.setIdProducto(rs.getInt("id_producto"));
                    p.setNombre(rs.getString("nombre"));
                    p.setCodigoBarras(rs.getString("codigo_barras"));
                    p.setPrecioVenta(rs.getInt("precio_venta"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar producto: " + e.getMessage());
        }
        return p; // Si no lo encontró, devolverá null
    }

    public void eliminarProducto(int id) {
        // Usamos el ID como nuestro objetivo preciso
        String sql = "DELETE FROM producto WHERE id_producto = ?";

        try (Connection con = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Le decimos al mensajero a qué ID le toca
            ps.setInt(1, id);

            // Ejecutamos la orden de eliminación
            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("¡Producto con ID " + id + " eliminado para siempre!");
            } else {
                System.out.println("No se hizo nada. No existe un producto con el ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}