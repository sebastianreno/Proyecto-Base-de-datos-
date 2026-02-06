/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobdd;

import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class Login extends JFrame {

    private JTextField txtCorreo;
    private JPasswordField txtClave;

    public Login() {
        setTitle("Login");
        setSize(300,260);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(20,20,80,25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(100,20,150,25);
        add(txtCorreo);

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setBounds(20,60,80,25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(100,60,150,25);
        add(txtClave);

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(80,110,120,30);
        add(btnLogin);

        JButton btnRegistro = new JButton("Registrarse");
        btnRegistro.setBounds(80,150,120,30);
        add(btnRegistro);

        btnLogin.addActionListener(e -> {
            Usuario u = UsuarioDAO.login(
                txtCorreo.getText(),
                new String(txtClave.getPassword())
            );

            if (u != null) {
                dispose();

                if (u.getEstado().equals("superadmin")) {
                    new DashboardSuperAdmin(u).setVisible(true);
                } else if (u.getEstado().equals("sin_rol")) {
                    JOptionPane.showMessageDialog(this,
                        "Espere que el Super Administrador asigne su rol");
                    new Login().setVisible(true);
                } else {
                    new DashboardUsuario(u).setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this,
                    "Correo o clave incorrectos");
            }
        });

        btnRegistro.addActionListener(e -> {
            dispose();
            new Registro().setVisible(true);
        });
    }
}