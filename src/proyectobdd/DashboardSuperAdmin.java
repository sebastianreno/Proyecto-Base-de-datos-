package proyectobdd;

import javax.swing.*;
import java.util.*;
import java.lang.reflect.Constructor;

public class DashboardSuperAdmin extends JFrame {

    private JComboBox<Usuario> cbUsuarios;
    private JPanel panelChecks;
    private JPanel panelBotones;
    private Map<JCheckBox, String> mapaFunciones;

    public DashboardSuperAdmin(Usuario admin) {

        setTitle("Sistema - Super Administrador");
        setSize(1000, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ===============================
        // INFO ADMIN
        // ===============================
        JLabel lblAdmin = new JLabel("Super Administrador: " + admin.getNombre());
        lblAdmin.setBounds(20, 10, 400, 30);
        add(lblAdmin);

        JButton btnSalir = new JButton("Cerrar sesión");
        btnSalir.setBounds(800, 10, 160, 30);
        add(btnSalir);

        btnSalir.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });

        // ===============================
        // COMBO USUARIOS
        // ===============================
        cbUsuarios = new JComboBox<>();
        cbUsuarios.setBounds(20, 60, 300, 30);
        add(cbUsuarios);

        cargarUsuarios();

        JButton btnAsignar = new JButton("Asignar funciones");
        btnAsignar.setBounds(20, 100, 300, 30);
        add(btnAsignar);

        JButton btnRol = new JButton("Cambiar rol");
        btnRol.setBounds(20, 140, 300, 30);
        add(btnRol);

        // ===============================
        // BOTONES GESTIÓN FUNCIONES
        // ===============================
        JButton btnNueva = new JButton("Crear función");
        btnNueva.setBounds(20, 180, 300, 30);
        add(btnNueva);

        JButton btnBorrar = new JButton("Borrar función");
        btnBorrar.setBounds(20, 220, 300, 30);
        add(btnBorrar);

        // ===============================
        // PANEL CHECKBOX
        // ===============================
        panelChecks = new JPanel();
        panelChecks.setLayout(null);
        panelChecks.setBounds(350, 60, 300, 450);
        add(panelChecks);

        // ===============================
        // PANEL BOTONES FUNCIONES
        // ===============================
        panelBotones = new JPanel();
        panelBotones.setLayout(null);
        panelBotones.setBounds(680, 60, 280, 450);
        add(panelBotones);

        // ===============================
        // EVENTOS
        // ===============================
        cargarFunciones(null);

        cbUsuarios.addActionListener(e -> {
            Usuario u = (Usuario) cbUsuarios.getSelectedItem();
            cargarFunciones(u);
        });

        btnAsignar.addActionListener(e -> asignarFunciones());
        btnRol.addActionListener(e -> cambiarRol());

        btnNueva.addActionListener(e -> crearFuncion());
        btnBorrar.addActionListener(e -> borrarFuncion());
    }

    // =========================================
    // CARGAR USUARIOS
    // =========================================
    private void cargarUsuarios() {
        cbUsuarios.removeAllItems();
        cbUsuarios.addItem(null);
        for (Usuario u : UsuarioDAO.listarUsuarios()) {
            cbUsuarios.addItem(u);
        }
    }

    // =========================================
    // CARGAR FUNCIONES
    // =========================================
    private void cargarFunciones(Usuario u) {

        panelChecks.removeAll();
        panelBotones.removeAll();
        mapaFunciones = new HashMap<>();

        List<Funcion> funciones = FuncionDAO.listarFunciones();
        List<String> asignadas =
                (u == null) ? new ArrayList<>()
                            : FuncionDAO.funcionesUsuario(u.getId());

        int yCheck = 20;
        int yBtn = 20;

        for (Funcion f : funciones) {

            JCheckBox chk = new JCheckBox(f.getNombre());
            chk.setBounds(20, yCheck, 260, 30);
            chk.setSelected(asignadas.contains(f.getIdFun()));
            panelChecks.add(chk);
            mapaFunciones.put(chk, f.getIdFun());
            yCheck += 35;

            JButton btn = new JButton(f.getNombre());
            btn.setBounds(20, yBtn, 240, 30);
            btn.addActionListener(e -> abrirFuncion(f.getSpFun()));
            panelBotones.add(btn);
            yBtn += 35;
        }

        panelChecks.repaint();
        panelChecks.revalidate();
        panelBotones.repaint();
        panelBotones.revalidate();
    }

    // =========================================
    // ASIGNAR FUNCIONES
    // =========================================
    private void asignarFunciones() {

        Usuario u = (Usuario) cbUsuarios.getSelectedItem();
        if (u == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            return;
        }

        FuncionDAO.quitarFuncionesUsuario(u.getId());

        for (JCheckBox chk : mapaFunciones.keySet()) {
            if (chk.isSelected()) {
                FuncionDAO.asignarFuncion(u.getId(), mapaFunciones.get(chk));
            }
        }

        JOptionPane.showMessageDialog(this, "Funciones asignadas correctamente");
    }

    // =========================================
    // CAMBIAR ROL (CORREGIDO)
    // =========================================
    private void cambiarRol() {

        Usuario u = (Usuario) cbUsuarios.getSelectedItem();
        if (u == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            return;
        }

        String[] roles = { "alumno", "profesor", "superadmin" };

        String rol = (String) JOptionPane.showInputDialog(
                this,
                "Seleccione el nuevo rol:",
                "Cambio de Rol",
                JOptionPane.QUESTION_MESSAGE,
                null,
                roles,
                roles[0]
        );

        if (rol == null) return;

        UsuarioDAO.asignarRol(u.getId(), rol);

        JOptionPane.showMessageDialog(this, "Rol actualizado correctamente");

        cargarUsuarios();
        cargarFunciones(u);
    }

    // =========================================
    // CREAR FUNCIÓN
    // =========================================
    private void crearFuncion() {

        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtClase = new JTextField();

        Object[] msg = {
                "ID función:", txtId,
                "Nombre visible:", txtNombre,
                "Clase Java:", txtClase
        };

        int op = JOptionPane.showConfirmDialog(
                this, msg, "Crear Función", JOptionPane.OK_CANCEL_OPTION);

        if (op == JOptionPane.OK_OPTION) {
            FuncionDAO.crearFuncion(
                    txtId.getText(),
                    txtNombre.getText(),
                    txtClase.getText()
            );
            cargarFunciones((Usuario) cbUsuarios.getSelectedItem());
        }
    }

    // =========================================
    // BORRAR FUNCIÓN
    // =========================================
    private void borrarFuncion() {

        String idFun = JOptionPane.showInputDialog(
                this, "Ingrese ID de la función");

        if (idFun != null && !idFun.isEmpty()) {
            FuncionDAO.borrarFuncion(idFun);
            cargarFunciones((Usuario) cbUsuarios.getSelectedItem());
        }
    }

    // =========================================
    // ABRIR FUNCIÓN
    // =========================================
    private void abrirFuncion(String clase) {
        try {
            Class<?> c = Class.forName("proyectobdd." + clase);
            Constructor<?> cons = c.getConstructor();
            JFrame v = (JFrame) cons.newInstance();
            v.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo abrir la función:\n" + clase
            );
        }
    }
}
