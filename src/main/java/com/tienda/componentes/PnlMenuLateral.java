package com.tienda.componentes;

import com.tienda.modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Panel de Menú Lateral (V3.0 - Tienda Comercial)
 * Ubica la sesión de usuario de forma limpia en la parte inferior.
 */
public class PnlMenuLateral extends JPanel {

    // Paleta de Colores
    private static final Color COLOR_FONDO = new Color(0xF1, 0xF3, 0xF5);
    private static final Color COLOR_BORDE = new Color(0xDE, 0xE2, 0xE6);
    private static final Color COLOR_TEXTO = new Color(0x21, 0x25, 0x29);
    private static final Color COLOR_TEXTO_MUTED = new Color(0x6C, 0x75, 0x7D);

    private static final Color COLOR_BTN_NORMAL = new Color(0xFF, 0xFF, 0xFF);
    private static final Color COLOR_BTN_HOVER = new Color(0xE9, 0xEC, 0xEF);
    private static final Color COLOR_BTN_ACTIVO = new Color(0xFF, 0xD5, 0x4F);

    private static final Color COLOR_CARRITO_BG = new Color(0xE5, 0x39, 0x35);
    private static final Color COLOR_CARRITO_HOVER = new Color(0xC6, 0x28, 0x28);

    // Botones de Navegación
    private JButton btnInicio;
    private JTextField txtBuscador;
    private JButton btnJugueteria;
    private JButton btnHigiene;
    private JButton btnModa;
    private JButton btnBelleza;
    private JButton btnTecnologia;
    private JButton btnCarrito;
    private JButton btnSesion;

    private JLabel lblUsuarioEstado;

    private JButton botonSeleccionadoActual;

    public PnlMenuLateral() {
        setPreferredSize(new Dimension(220, 0));
        setBackground(COLOR_FONDO);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, COLOR_BORDE));
        setLayout(new BorderLayout());

        initHeader();
        initNavCenter();
        initFooter();

        marcarBotonActivo(btnInicio);
    }

    private void initHeader() {
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setOpaque(false);
        pnlHeader.setBorder(new EmptyBorder(25, 18, 18, 18));

        JLabel lblLogo = new JLabel("TIENDA STORE");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblLogo.setForeground(COLOR_TEXTO);

        pnlHeader.add(lblLogo, BorderLayout.CENTER);

        JSeparator sep = new JSeparator();
        sep.setForeground(COLOR_BORDE);
        sep.setBackground(COLOR_BORDE);

        JPanel headerWrapper = new JPanel(new BorderLayout());
        headerWrapper.setOpaque(false);
        headerWrapper.add(pnlHeader, BorderLayout.CENTER);
        headerWrapper.add(sep, BorderLayout.SOUTH);

        add(headerWrapper, BorderLayout.NORTH);
    }

    private void initNavCenter() {
        JPanel pnlNav = new JPanel();
        pnlNav.setOpaque(false);
        pnlNav.setLayout(new BoxLayout(pnlNav, BoxLayout.Y_AXIS));
        pnlNav.setBorder(new EmptyBorder(15, 12, 15, 12));

        // 1. Botón Inicio
        btnInicio = crearBotonMenu("Inicio");
        pnlNav.add(btnInicio);

        pnlNav.add(Box.createRigidArea(new Dimension(0, 10)));

        // Buscador Global en Panel Izquierdo
        txtBuscador = new JTextField("🔍 Buscar...");
        txtBuscador.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        txtBuscador.setForeground(COLOR_TEXTO_MUTED);
        txtBuscador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        txtBuscador.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtBuscador.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE, 1, true),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));

        txtBuscador.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (txtBuscador.getText().equals("🔍 Buscar...")) {
                    txtBuscador.setText("");
                    txtBuscador.setForeground(COLOR_TEXTO);
                    txtBuscador.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (txtBuscador.getText().trim().isEmpty()) {
                    txtBuscador.setText("🔍 Buscar...");
                    txtBuscador.setForeground(COLOR_TEXTO_MUTED);
                    txtBuscador.setFont(new Font("Segoe UI", Font.ITALIC, 12));
                }
            }
        });
        pnlNav.add(txtBuscador);

        // Línea Divisora entre Buscador y las Secciones
        pnlNav.add(Box.createRigidArea(new Dimension(0, 12)));

        JSeparator sepSecciones = new JSeparator();
        sepSecciones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sepSecciones.setForeground(COLOR_BORDE);
        sepSecciones.setBackground(COLOR_BORDE);
        pnlNav.add(sepSecciones);

        pnlNav.add(Box.createRigidArea(new Dimension(0, 12)));

        // Etiqueta de Subtítulo para las Secciones
        JLabel lblSecciones = new JLabel("SECCIONES");
        lblSecciones.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblSecciones.setForeground(COLOR_TEXTO_MUTED);
        lblSecciones.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblSecciones.setBorder(new EmptyBorder(0, 4, 8, 0));
        pnlNav.add(lblSecciones);

        // 2. Botones de Secciones
        btnJugueteria = crearBotonMenu("Juguetería");
        btnHigiene = crearBotonMenu("Higiene");
        btnModa = crearBotonMenu("Moda");
        btnBelleza = crearBotonMenu("Belleza");
        btnTecnologia = crearBotonMenu("Tecnología");

        pnlNav.add(btnJugueteria);
        pnlNav.add(Box.createRigidArea(new Dimension(0, 8)));
        pnlNav.add(btnHigiene);
        pnlNav.add(Box.createRigidArea(new Dimension(0, 8)));
        pnlNav.add(btnModa);
        pnlNav.add(Box.createRigidArea(new Dimension(0, 8)));
        pnlNav.add(btnBelleza);
        pnlNav.add(Box.createRigidArea(new Dimension(0, 8)));
        pnlNav.add(btnTecnologia);

        add(pnlNav, BorderLayout.CENTER);
    }

    private void initFooter() {
        JPanel pnlFooter = new JPanel();
        pnlFooter.setOpaque(false);
        pnlFooter.setLayout(new BoxLayout(pnlFooter, BoxLayout.Y_AXIS));
        pnlFooter.setBorder(new EmptyBorder(15, 12, 20, 12));

        // Etiqueta de estado del usuario en la parte inferior
        lblUsuarioEstado = new JLabel("Usuario: Invitado");
        lblUsuarioEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblUsuarioEstado.setForeground(COLOR_TEXTO_MUTED);
        lblUsuarioEstado.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Botón Sesión (Iniciar / Cerrar)
        btnSesion = crearBotonMenu("Iniciar Sesión");

        // Botón Carrito Destacado en Rojo Coral
        btnCarrito = crearBotonAccion("Ver Carrito (0)", COLOR_CARRITO_BG, COLOR_CARRITO_HOVER, Color.WHITE);

        pnlFooter.add(lblUsuarioEstado);
        pnlFooter.add(Box.createRigidArea(new Dimension(0, 6)));
        pnlFooter.add(btnSesion);
        pnlFooter.add(Box.createRigidArea(new Dimension(0, 8)));
        pnlFooter.add(btnCarrito);

        add(pnlFooter, BorderLayout.SOUTH);
    }

    public void actualizarEstadoSesionUI(Usuario usuario) {
        if (usuario != null) {
            lblUsuarioEstado.setText("Usuario: " + usuario.getNombre());
            btnSesion.setText("Cerrar Sesión");
        } else {
            lblUsuarioEstado.setText("Usuario: Invitado");
            btnSesion.setText("Iniciar Sesión");
        }
    }

    public void marcarBotonActivo(JButton btn) {
        this.botonSeleccionadoActual = btn;
        repaint();
    }

    public void actualizarContadorCarrito(int cantidadItems) {
        btnCarrito.setText("Ver Carrito (" + cantidadItems + ")");
    }

    private JButton crearBotonMenu(String texto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                boolean esActivo = (this == botonSeleccionadoActual);
                Color bg = esActivo ? COLOR_BTN_ACTIVO : (getModel().isRollover() ? COLOR_BTN_HOVER : COLOR_BTN_NORMAL);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);

                g2.setColor(COLOR_BORDE);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 6, 6);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setForeground(COLOR_TEXTO);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        return btn;
    }

    private JButton crearBotonAccion(String texto, Color bgNormal, Color bgHover, Color fg) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color bg = getModel().isPressed() ? bgHover.darker() : (getModel().isRollover() ? bgHover : bgNormal);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(fg);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        return btn;
    }

    // --- GETTERS ---
    public JButton getBtnInicio() {
        return btnInicio;
    }

    public JTextField getTxtBuscador() {
        return txtBuscador;
    }

    public String getTextoBusqueda() {
        if (txtBuscador == null) return "";
        String t = txtBuscador.getText();
        if ("🔍 Buscar...".equals(t)) return "";
        return t.trim();
    }

    public JButton getBtnJugueteria() {
        return btnJugueteria;
    }

    public JButton getBtnHigiene() {
        return btnHigiene;
    }

    public JButton getBtnModa() {
        return btnModa;
    }

    public JButton getBtnBelleza() {
        return btnBelleza;
    }

    public JButton getBtnTecnologia() {
        return btnTecnologia;
    }

    public JButton getBtnCarrito() {
        return btnCarrito;
    }

    public JButton getBtnSesion() {
        return btnSesion;
    }
}
