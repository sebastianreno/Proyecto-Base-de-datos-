package proyectobdd;

import javax.swing.*;
import java.sql.*;

public class EliminarNota extends JFrame {

    public EliminarNota() {

        setTitle("Eliminar Nota");
        setSize(350, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblId = new JLabel("ID Nota a eliminar:");
        lblId.setBounds(30, 40, 150, 25);

        JTextField txtId = new JTextField();
        txtId.setBounds(180, 40, 120, 25);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(100, 100, 140, 30);

        add(lblId);
        add(txtId);
        add(btnEliminar);

        btnEliminar.addActionListener(e -> {
            try {
                Connection cn = ConexionSQL.getConexion();

                PreparedStatement ps =
                    cn.prepareStatement(
                        "EXEC sp_eliminar_nota ?"
                    );

                ps.setInt(1, Integer.parseInt(txtId.getText()));
                int filas = ps.executeUpdate();

                if (filas > 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Nota eliminada correctamente"
                    );
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "No existe una nota con ese ID"
                    );
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Error al eliminar nota"
                );
            }
        });
    }
}
