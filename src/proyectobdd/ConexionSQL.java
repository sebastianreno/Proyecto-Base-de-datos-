package proyectobdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConexionSQL {

    // 🔹 DATOS QUE YA SABEMOS QUE FUNCIONAN
    private static final String SERVIDOR = "localhost\\SQLEXPRESS";
    private static final String BD = "proyectobdd"; // cambia si tu BD se llama distinto
    private static final String USUARIO = "sa";
    private static final String CLAVE = "bastidas12345";

    private static final String URL =
        "jdbc:sqlserver://" + SERVIDOR + ":1433;" +
        "databaseName=" + BD + ";" +
        "encrypt=false;" +
        "trustServerCertificate=true;";

    // 🔹 CONEXIÓN ÚNICA
    private static Connection conexion;

    public static Connection getConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
                System.out.println("Conexión exitosa");
            }
            return conexion;
        } catch (SQLException e) {
            System.err.println("Error conexión: " + e.getMessage());
            return null;
        }
    }

    // 🔹 USUARIO EN SESIÓN (AUDITORÍA)
    public static void setUsuarioSesion(String usuario) {
        try {
            PreparedStatement ps = getConexion().prepareStatement(
                "EXEC sys.sp_set_session_context @key=N'usuario', @value=?"
            );
            ps.setString(1, usuario);
            ps.execute();
        } catch (Exception e) {
            System.err.println("Error set usuario sesión: " + e.getMessage());
        }
    }
}
