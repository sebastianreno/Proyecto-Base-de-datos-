package proyectobdd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public static Usuario login(String correo, String clave) {
        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_login ?, ?");

            ps.setString(1, correo);
            ps.setString(2, clave);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("estado")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_listar_usuarios");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("estado")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static void asignarRol(int idUsuario, String rol) {

        String sql = "{call sp_asignar_rol(?,?)}";

        try (Connection con = ConexionSQL.getConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idUsuario);
            cs.setString(2, rol);

            cs.execute();

        } catch (SQLException e) {
            System.err.println("Error al asignar rol: " + e.getMessage());
        }
    }
}
