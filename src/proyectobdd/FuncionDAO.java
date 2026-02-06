package proyectobdd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionDAO {

    // =================================================
    // FUNCIONES DEL USUARIO (DETALLE PARA DASHBOARD USUARIO)
    // =================================================
    public static List<Funcion> funcionesUsuarioDetalle(int idUsuario) {

        List<Funcion> lista = new ArrayList<>();

        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_funciones_usuario ?");

            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Funcion(
                    rs.getString("id_fun"),
                    rs.getString("nombre_fun"),
                    rs.getString("sp_fun")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =================================================
    // LISTAR TODAS LAS FUNCIONES (SUPER ADMIN)
    // =================================================
    public static List<Funcion> listarFunciones() {

        List<Funcion> lista = new ArrayList<>();

        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_listar_funciones");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Funcion(
                    rs.getString("id_fun"),
                    rs.getString("nombre_fun"),
                    rs.getString("sp_fun")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =================================================
    // IDS DE FUNCIONES DE UN USUARIO (CHECKBOX)
    // =================================================
    public static List<String> funcionesUsuario(int idUsuario) {

        List<String> lista = new ArrayList<>();

        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_funciones_usuario ?");

            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(rs.getString("id_fun"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =================================================
    // ASIGNAR FUNCIÓN A USUARIO
    // =================================================
    public static void asignarFuncion(int idUsuario, String idFuncion) {

        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_asignar_funcion_usuario ?, ?");

            ps.setInt(1, idUsuario);
            ps.setString(2, idFuncion);
            ps.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =================================================
    // QUITAR TODAS LAS FUNCIONES DE UN USUARIO
    // =================================================
    public static void quitarFuncionesUsuario(int idUsuario) {

        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_quitar_funciones_usuario ?");

            ps.setInt(1, idUsuario);
            ps.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =================================================
    // CREAR FUNCIÓN (SUPER ADMIN)
    // =================================================
    public static void crearFuncion(String idFun, String nombre, String spFun) {

        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_crear_funcion ?, ?, ?");

            ps.setString(1, idFun);
            ps.setString(2, nombre);
            ps.setString(3, spFun);
            ps.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =================================================
    // BORRAR FUNCIÓN
    // =================================================
    public static void borrarFuncion(String idFun) {

        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_borrar_funcion ?");

            ps.setString(1, idFun);
            ps.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
