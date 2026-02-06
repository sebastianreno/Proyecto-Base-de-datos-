package proyectobdd;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegistrarMateria extends JFrame {

    public RegistrarMateria() {

        setTitle("Registrar Materia");
        setSize(400, 280);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblId = new JLabel("ID Materia:");
        JLabel lblNom = new JLabel("Nombre:");
        JLabel lblDes = new JLabel("Descripción:");

        lblId.setBounds(30, 30, 120, 25);
        lblNom.setBounds(30, 70, 120, 25);
        lblDes.setBounds(30, 110, 120, 25);

        JTextField txtId = new JTextField();
        JTextField txtNom = new JTextField();
        JTextField txtDes = new JTextField();

        txtId.setBounds(160, 30, 200, 25);
        txtNom.setBounds(160, 70, 200, 25);
        txtDes.setBounds(160, 110, 200, 25);

        JButton btn = new JButton("Registrar");
        btn.setBounds(160, 170, 200, 30);

        add(lblId); add(txtId);
        add(lblNom); add(txtNom);
        add(lblDes); add(txtDes);
        add(btn);

        btn.addActionListener(e -> {
            try {
                Connection cn = ConexionSQL.getConexion();
                PreparedStatement ps =
                        cn.prepareStatement(
                                "EXEC sp_registrar_materia ?, ?, ?"
                        );

                ps.setString(1, txtId.getText());
                ps.setString(2, txtNom.getText());
                ps.setString(3, txtDes.getText());

                ps.execute();

                JOptionPane.showMessageDialog(
                        this, "Materia registrada correctamente");

                txtId.setText("");
                txtNom.setText("");
                txtDes.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this, "Error al registrar materia");
            }
        });
    }
}
