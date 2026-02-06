package proyectobdd;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class VerProfesores extends JFrame {

    public VerProfesores() {
        setTitle("Ver Profesores");
        setSize(600,300);
        setLocationRelativeTo(null);

        JTable tabla = new JTable();
        DefaultTableModel modelo = new DefaultTableModel();
        tabla.setModel(modelo);

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Correo");

        try {
            Connection cn = ConexionSQL.getConexion();
            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_ver_profesores");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("id_pro"),
                    rs.getString("nombre_pro"),
                    rs.getString("correo_pro")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(tabla));
    }
}
