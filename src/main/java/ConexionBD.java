import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    public static void main(String[] args) {
        // 1. Definimos las credenciales de tu base de datos
        String url = "jdbc:postgresql://localhost:5432/minimarket_db";
        String usuario = "postgres"; // Tu usuario de PostgreSQL
        String contrasena = "futbolmivida22"; // <-- ¡REEMPLAZA ESTO CON TU CLAVE REAL!

        // 2. Intentamos realizar la conexión (JDBC)
        try {
            // El Driver Manager usa las credenciales para abrir la puerta
            Connection conexion = DriverManager.getConnection(url, usuario, contrasena);

            System.out.println("¡BINGO! Conexión exitosa a la base de datos minimarket_db.");

            // Buenas prácticas: cerrar la puerta al salir
            conexion.close();

        } catch (SQLException e) {
            // Si algo falla (contraseña incorrecta, BD apagada), caeremos aquí
            System.out.println("¡Oh no! Hubo un error al conectar:");
            e.printStackTrace();
        }
    }

}