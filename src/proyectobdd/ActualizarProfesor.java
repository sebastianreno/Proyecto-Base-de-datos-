package proyectobdd;

import javax.swing.*;
import java.sql.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ActualizarProfesor extends JFrame {

    public ActualizarProfesor() {

        setTitle("Actualizar Profesor");
        setSize(380, 260);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblId = new JLabel("ID Profesor:");
        JLabel lblNom = new JLabel("Nombre:");
        JLabel lblCor = new JLabel("Correo:");

        lblId.setBounds(30, 30, 120, 25);
        lblNom.setBounds(30, 70, 120, 25);
        lblCor.setBounds(30, 110, 120, 25);

        JTextField txtId = new JTextField();
        JTextField txtNom = new JTextField();
        JTextField txtCor = new JTextField();

        txtId.setBounds(160, 30, 180, 25);
        txtNom.setBounds(160, 70, 180, 25);
        txtCor.setBounds(160, 110, 180, 25);

        JButton btn = new JButton("Actualizar");
        btn.setBounds(160, 160, 180, 30);

        add(lblId); add(txtId);
        add(lblNom); add(txtNom);
        add(lblCor); add(txtCor);
        add(btn);

        btn.addActionListener(e -> {
            try {
                Connection cn = ConexionSQL.getConexion();
                PreparedStatement ps =
                        cn.prepareStatement("exec sp_actualizar_profesor ?,?,?");

                ps.setString(1, txtId.getText());
                ps.setString(2, txtNom.getText());
                ps.setString(3, txtCor.getText());

                ps.execute();
                JOptionPane.showMessageDialog(this, "Profesor actualizado");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al actualizar profesor");
            }
        });
    }
}
