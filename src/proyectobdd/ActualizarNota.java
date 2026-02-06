package proyectobdd;

import javax.swing.*;
import java.sql.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ActualizarNota extends JFrame {

    public ActualizarNota() {

        setTitle("Actualizar Nota");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // ===== LABELS =====
        JLabel lblId = new JLabel("ID Nota:");
        JLabel lblN1 = new JLabel("Nota 1:");
        JLabel lblN2 = new JLabel("Nota 2:");
        JLabel lblN3 = new JLabel("Nota 3:");
        JLabel lblObs = new JLabel("Observaciones:");

        lblId.setBounds(30, 30, 120, 25);
        lblN1.setBounds(30, 70, 120, 25);
        lblN2.setBounds(30, 110, 120, 25);
        lblN3.setBounds(30, 150, 120, 25);
        lblObs.setBounds(30, 190, 120, 25);

        // ===== CAMPOS =====
        JTextField txtId = new JTextField();
        JTextField txtN1 = new JTextField();
        JTextField txtN2 = new JTextField();
        JTextField txtN3 = new JTextField();
        JTextField txtObs = new JTextField();

        txtId.setBounds(160, 30, 180, 25);
        txtN1.setBounds(160, 70, 180, 25);
        txtN2.setBounds(160, 110, 180, 25);
        txtN3.setBounds(160, 150, 180, 25);
        txtObs.setBounds(160, 190, 180, 25);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(160, 240, 180, 30);

        add(lblId); add(txtId);
        add(lblN1); add(txtN1);
        add(lblN2); add(txtN2);
        add(lblN3); add(txtN3);
        add(lblObs); add(txtObs);
        add(btnActualizar);

        btnActualizar.addActionListener(e -> {
            try {
                Connection cn = ConexionSQL.getConexion();
                PreparedStatement ps =
                        cn.prepareStatement("exec sp_actualizar_nota ?,?,?,?,?");

                ps.setInt(1, Integer.parseInt(txtId.getText()));
                ps.setBigDecimal(2, new java.math.BigDecimal(txtN1.getText()));
                ps.setBigDecimal(3, new java.math.BigDecimal(txtN2.getText()));
                ps.setBigDecimal(4, new java.math.BigDecimal(txtN3.getText()));
                ps.setString(5, txtObs.getText());

                ps.execute();
                JOptionPane.showMessageDialog(this, "Nota actualizada correctamente");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al actualizar nota");
            }
        });
    }
}
