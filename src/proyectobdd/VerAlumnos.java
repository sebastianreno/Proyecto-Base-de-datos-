package proyectobdd;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class VerAlumnos extends JFrame {

    public VerAlumnos() {
        setTitle("Ver Alumnos");
        setSize(600,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTable tabla = new JTable();
        DefaultTableModel modelo = new DefaultTableModel();
        tabla.setModel(modelo);

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Correo");

        try {
            Connection cn = ConexionSQL.getConexion();
            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_ver_alumnos");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("id_alu"),
                    rs.getString("nombre_alu"),
                    rs.getString("correo_alu")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(tabla));
    }
}
