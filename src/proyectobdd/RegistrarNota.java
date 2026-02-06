package proyectobdd;

import javax.swing.*;
import java.sql.*;

public class RegistrarNota extends JFrame {

    public RegistrarNota() {

        setTitle("Registrar Nota");
        setSize(420, 420);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblId  = new JLabel("ID Nota:");
        JLabel lblAlu = new JLabel("ID Alumno:");
        JLabel lblMat = new JLabel("ID Materia:");
        JLabel lblPro = new JLabel("ID Profesor:");
        JLabel lblN1  = new JLabel("Nota 1:");
        JLabel lblN2  = new JLabel("Nota 2:");
        JLabel lblN3  = new JLabel("Nota 3:");
        JLabel lblObs = new JLabel("Observaciones:");

        lblId.setBounds(30, 20, 120, 25);
        lblAlu.setBounds(30, 60, 120, 25);
        lblMat.setBounds(30, 100, 120, 25);
        lblPro.setBounds(30, 140, 120, 25);
        lblN1.setBounds(30, 180, 120, 25);
        lblN2.setBounds(30, 220, 120, 25);
        lblN3.setBounds(30, 260, 120, 25);
        lblObs.setBounds(30, 300, 120, 25);

        JTextField txtId  = new JTextField();
        JTextField txtAlu = new JTextField();
        JTextField txtMat = new JTextField();
        JTextField txtPro = new JTextField();
        JTextField txtN1  = new JTextField();
        JTextField txtN2  = new JTextField();
        JTextField txtN3  = new JTextField();
        JTextField txtObs = new JTextField();

        txtId.setBounds(160, 20, 200, 25);
        txtAlu.setBounds(160, 60, 200, 25);
        txtMat.setBounds(160, 100, 200, 25);
        txtPro.setBounds(160, 140, 200, 25);
        txtN1.setBounds(160, 180, 200, 25);
        txtN2.setBounds(160, 220, 200, 25);
        txtN3.setBounds(160, 260, 200, 25);
        txtObs.setBounds(160, 300, 200, 25);

        JButton btn = new JButton("Registrar");
        btn.setBounds(160, 340, 200, 30);

        add(lblId);  add(txtId);
        add(lblAlu); add(txtAlu);
        add(lblMat); add(txtMat);
        add(lblPro); add(txtPro);
        add(lblN1);  add(txtN1);
        add(lblN2);  add(txtN2);
        add(lblN3);  add(txtN3);
        add(lblObs); add(txtObs);
        add(btn);

        btn.addActionListener(e -> {
            try {
                Connection cn = ConexionSQL.getConexion();
                PreparedStatement ps =
                    cn.prepareStatement(
                        "exec sp_registrar_nota ?,?,?,?,?,?,?,?"
                    );

                ps.setInt(1, Integer.parseInt(txtId.getText()));
                ps.setString(2, txtAlu.getText());
                ps.setString(3, txtMat.getText());
                ps.setString(4, txtPro.getText());
                ps.setBigDecimal(5, new java.math.BigDecimal(txtN1.getText()));
                ps.setBigDecimal(6, new java.math.BigDecimal(txtN2.getText()));
                ps.setBigDecimal(7, new java.math.BigDecimal(txtN3.getText()));
                ps.setString(8, txtObs.getText());

                ps.execute();
                JOptionPane.showMessageDialog(this, "Nota registrada correctamente");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al registrar nota");
            }
        });
    }
}
