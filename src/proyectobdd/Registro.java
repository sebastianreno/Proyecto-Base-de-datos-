package proyectobdd;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Registro extends JFrame {

    private JTextField txtCodigo, txtNombre, txtCorreo;
    private JPasswordField txtClave;

    public Registro() {
        setTitle("Registro");
        setSize(320,340);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(20,20,100,25);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(120,20,160,25);
        add(txtCodigo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20,60,100,25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120,60,160,25);
        add(txtNombre);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(20,100,100,25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(120,100,160,25);
        add(txtCorreo);

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setBounds(20,140,100,25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(120,140,160,25);
        add(txtClave);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(40,200,110,30);
        add(btnRegistrar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(160,200,110,30);
        add(btnCancelar);

        btnRegistrar.addActionListener(e -> registrar());

        btnCancelar.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });
    }

    private void registrar() {
        try {
            Connection cn = ConexionSQL.getConexion();

            PreparedStatement ps =
                cn.prepareStatement(
                    "EXEC sp_registrar_usuario ?, ?, ?, ?"
                );

            ps.setString(1, txtCodigo.getText());
            ps.setString(2, txtNombre.getText());
            ps.setString(3, txtCorreo.getText());
            ps.setString(4, new String(txtClave.getPassword()));

            ps.execute();

            JOptionPane.showMessageDialog(this,
                "Registro exitoso. Inicie sesión.");

            dispose();
            new Login().setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al registrar usuario");
            ex.printStackTrace();
        }
    }
}
