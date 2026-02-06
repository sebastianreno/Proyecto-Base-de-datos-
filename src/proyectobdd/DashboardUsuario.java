package proyectobdd;

import javax.swing.*;
import java.util.List;
import java.lang.reflect.Constructor;

public class DashboardUsuario extends JFrame {

    private Usuario usuario;

    public DashboardUsuario(Usuario u) {
        this.usuario = u;

        setTitle("Sistema - Usuario");
        setSize(600, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // =========================
        // USUARIO LOGUEADO
        // =========================
        JLabel lblUsuario = new JLabel("Usuario: " + usuario.getNombre());
        lblUsuario.setBounds(20, 10, 300, 30);
        add(lblUsuario);

        // =========================
        // CERRAR SESIÓN
        // =========================
        JButton btnSalir = new JButton("Cerrar sesión");
        btnSalir.setBounds(430, 10, 140, 30);
        add(btnSalir);

        btnSalir.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });

        // =========================
        // PANEL DE FUNCIONES
        // =========================
        JPanel panelFunciones = new JPanel();
        panelFunciones.setLayout(null);
        panelFunciones.setBounds(100, 60, 400, 350);
        add(panelFunciones);

        // =========================
        // CARGA DINÁMICA DE FUNCIONES
        // =========================
        List<Funcion> funciones =
                FuncionDAO.funcionesUsuarioDetalle(usuario.getId());

        int y = 20;

        for (Funcion f : funciones) {

            JButton btn = new JButton(f.getNombre());
            btn.setBounds(50, y, 300, 40);

            btn.addActionListener(e -> abrirFuncion(f.getSpFun()));

            panelFunciones.add(btn);
            y += 50;
        }
    }

    // =========================
    // ABRIR FUNCIÓN DINÁMICAMENTE
    // =========================
    private void abrirFuncion(String clase) {
        try {
            Class<?> c = Class.forName("proyectobdd." + clase);
            Constructor<?> cons = c.getConstructor();
            JFrame v = (JFrame) cons.newInstance();
            v.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "PROXIMAMENTE LA FUNCIÓN:\n" + clase
            );
        }
    }
}
