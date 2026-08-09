package com.tienda.ventanas;

import com.tienda.datos.UsuarioDAO;
import com.tienda.modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

/**
 * Diálogo Emergente para Iniciar Sesión (V3.0 - Tienda Comercial)
 */
public class DlgLogin extends JDialog {

    private JComboBox<Usuario> cbUsuarios;
    private Consumer<Usuario> onLoginExitoso;
    private List<Usuario> listaUsuarios;

    public DlgLogin(Frame owner, Consumer<Usuario> onLoginExitoso) {
        super(owner, "🔐 Iniciar Sesión - Tienda Comercial", true);
        this.onLoginExitoso = onLoginExitoso;

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        this.listaUsuarios = usuarioDAO.obtenerUsuariosSimulados();

        setSize(460, 320);
        setResizable(false);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        initComponents();
    }

    private void initComponents() {
        // Encabezado
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(0xF1, 0xF3, 0xF5));
        pnlHeader.setBorder(new EmptyBorder(20, 24, 18, 24));

        JLabel lblTitulo = new JLabel("Selecciona tu Usuario");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(0x21, 0x25, 0x29));

        JLabel lblSub = new JLabel("Elige una cuenta registrada para habilitar las compras.");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(0x6C, 0x75, 0x7D));

        JPanel pnlTitleWrapper = new JPanel();
        pnlTitleWrapper.setOpaque(false);
        pnlTitleWrapper.setLayout(new BoxLayout(pnlTitleWrapper, BoxLayout.Y_AXIS));
        pnlTitleWrapper.add(lblTitulo);
        pnlTitleWrapper.add(Box.createRigidArea(new Dimension(0, 4)));
        pnlTitleWrapper.add(lblSub);

        pnlHeader.add(pnlTitleWrapper, BorderLayout.CENTER);
        add(pnlHeader, BorderLayout.NORTH);

        // Centro: Selector de Usuario
        JPanel pnlBody = new JPanel();
        pnlBody.setLayout(new BoxLayout(pnlBody, BoxLayout.Y_AXIS));
        pnlBody.setBorder(new EmptyBorder(25, 24, 20, 24));

        JLabel lblCombo = new JLabel("Cuenta de usuario:");
        lblCombo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        cbUsuarios = new JComboBox<>(listaUsuarios.toArray(new Usuario[0]));
        cbUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbUsuarios.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        cbUsuarios.setAlignmentX(Component.LEFT_ALIGNMENT);

        pnlBody.add(lblCombo);
        pnlBody.add(Box.createRigidArea(new Dimension(0, 8)));
        pnlBody.add(cbUsuarios);

        add(pnlBody, BorderLayout.CENTER);

        // Footer: Botones de Acción
        JPanel pnlFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 16));
        pnlFooter.setBackground(Color.WHITE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.addActionListener(e -> dispose());

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setBackground(new Color(0x2E, 0x7D, 0x32));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnIngresar.setPreferredSize(new Dimension(110, 38));
        btnIngresar.addActionListener(e -> procesarLogin());

        pnlFooter.add(btnCancelar);
        pnlFooter.add(btnIngresar);

        add(pnlFooter, BorderLayout.SOUTH);
    }

    private void procesarLogin() {
        Usuario usuarioSeleccionado = (Usuario) cbUsuarios.getSelectedItem();
        if (usuarioSeleccionado != null && onLoginExitoso != null) {
            onLoginExitoso.accept(usuarioSeleccionado);
        }
        dispose();
    }
}
