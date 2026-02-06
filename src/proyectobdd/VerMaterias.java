package proyectobdd;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class VerMaterias extends JFrame {

    public VerMaterias() {
        setTitle("Ver Materias");
        setSize(500,300);
        setLocationRelativeTo(null);

        JTable tabla = new JTable();
        DefaultTableModel modelo = new DefaultTableModel();
        tabla.setModel(modelo);

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Descripción");

        try {
            Connection cn = ConexionSQL.getConexion();
            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_ver_materias");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("id_mat"),
                    rs.getString("nombre_mat"),
                    rs.getString("descripcion_mat")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(tabla));
    }
}
