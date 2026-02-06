package proyectobdd;

import javax.swing.*;
import java.sql.*;

public class ActualizarMateria extends JFrame {

    public ActualizarMateria() {

        setTitle("Actualizar Materia");
        setSize(400, 260);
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

        JButton btn = new JButton("Actualizar");
        btn.setBounds(160, 160, 200, 30);

        add(lblId); add(txtId);
        add(lblNom); add(txtNom);
        add(lblDes); add(txtDes);
        add(btn);

        btn.addActionListener(e -> {
            try {
                Connection cn = ConexionSQL.getConexion();
                PreparedStatement ps =
                        cn.prepareStatement("exec sp_actualizar_materia ?,?,?");

                ps.setString(1, txtId.getText());
                ps.setString(2, txtNom.getText());
                ps.setString(3, txtDes.getText());

                ps.execute();
                JOptionPane.showMessageDialog(this, "Materia actualizada");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al actualizar materia");
            }
        });
    }
}
