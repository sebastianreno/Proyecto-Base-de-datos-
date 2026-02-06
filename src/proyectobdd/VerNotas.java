package proyectobdd;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class VerNotas extends JFrame {

    public VerNotas() {

        setTitle("Ver Notas");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTable tabla = new JTable();
        DefaultTableModel modelo = new DefaultTableModel();
        tabla.setModel(modelo);

        modelo.addColumn("ID Nota");
        modelo.addColumn("Alumno");
        modelo.addColumn("Materia");
        modelo.addColumn("Profesor");
        modelo.addColumn("N1");
        modelo.addColumn("N2");
        modelo.addColumn("N3");
        modelo.addColumn("Observaciones");

        try {
            Connection cn = ConexionSQL.getConexion();
            PreparedStatement ps =
                cn.prepareStatement("EXEC sp_ver_notas");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[] {
                    rs.getInt("id_not"),
                    rs.getString("id_alu"),
                    rs.getString("id_mat"),
                    rs.getString("id_pro"),
                    rs.getBigDecimal("n1_not"),
                    rs.getBigDecimal("n2_not"),
                    rs.getBigDecimal("n3_not"),
                    rs.getString("observaciones_not")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(tabla));
    }
}
