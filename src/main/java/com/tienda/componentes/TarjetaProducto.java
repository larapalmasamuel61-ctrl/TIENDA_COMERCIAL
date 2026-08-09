package com.tienda.componentes;

import com.tienda.modelo.Producto;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.net.URL;

/**
 * Tarjeta de Producto (V2.0 - Tienda Comercial)
 * Recuadro visual modular con imagen autorregulable, información y botón de añadir al carrito.
 */
public class TarjetaProducto extends JPanel {

    private static final Color COLOR_BG = Color.WHITE;
    private static final Color COLOR_BORDE = new Color(0xDE, 0xE2, 0xE6);
    private static final Color COLOR_BORDE_HOVER = new Color(0xFF, 0xC1, 0x07);
    private static final Color COLOR_TEXTO = new Color(0x21, 0x25, 0x29);
    private static final Color COLOR_PRECIO = new Color(0x2E, 0x7D, 0x32);
    private static final Color COLOR_BTN_BG = new Color(0xFF, 0xC1, 0x07);
    private static final Color COLOR_BTN_HOVER = new Color(0xFF, 0xB3, 0x00);

    private Producto producto;
    private JButton btnAgregar;

    public TarjetaProducto(Producto producto, ActionListener onAgregarCarrito) {
        this.producto = producto;

        setBackground(COLOR_BG);
        setLayout(new BorderLayout(0, 10));
        setPreferredSize(new Dimension(240, 320));
        setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDE, 1, true),
                new EmptyBorder(12, 12, 12, 12)
        ));

        // 1. Imagen Autorregulable
        JLabel lblImagen = crearLabelImagen(producto.getRutaImagen(), 216, 140);
        add(lblImagen, BorderLayout.NORTH);

        // 2. Información del Producto (Nombre, Descripción, Precio)
        JPanel pnlInfo = new JPanel();
        pnlInfo.setOpaque(false);
        pnlInfo.setLayout(new BoxLayout(pnlInfo, BoxLayout.Y_AXIS));

        JLabel lblNombre = new JLabel(producto.getNombre());
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblNombre.setForeground(COLOR_TEXTO);
        lblNombre.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea txtDesc = new JTextArea(producto.getDescripcion());
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtDesc.setForeground(new Color(0x6C, 0x75, 0x7D));
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setEditable(false);
        txtDesc.setFocusable(false);
        txtDesc.setOpaque(false);
        txtDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPrecio = new JLabel(producto.getPrecioFormateado());
        lblPrecio.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblPrecio.setForeground(COLOR_PRECIO);
        lblPrecio.setAlignmentX(Component.LEFT_ALIGNMENT);

        pnlInfo.add(lblNombre);
        pnlInfo.add(Box.createRigidArea(new Dimension(0, 4)));
        pnlInfo.add(txtDesc);
        pnlInfo.add(Box.createRigidArea(new Dimension(0, 6)));
        pnlInfo.add(lblPrecio);

        add(pnlInfo, BorderLayout.CENTER);

        // 3. Botón Añadir al Carrito
        btnAgregar = crearBotonAgregar("Añadir al Carrito");
        if (onAgregarCarrito != null) {
            btnAgregar.addActionListener(onAgregarCarrito);
        }
        add(btnAgregar, BorderLayout.SOUTH);

        // Efecto Hover de la Tarjeta
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBorder(new CompoundBorder(
                        new LineBorder(COLOR_BORDE_HOVER, 2, true),
                        new EmptyBorder(11, 11, 11, 11)
                ));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBorder(new CompoundBorder(
                        new LineBorder(COLOR_BORDE, 1, true),
                        new EmptyBorder(12, 12, 12, 12)
                ));
            }
        });
    }

    /**
     * Carga y escala automáticamente cualquier imagen de producto para encajar en el recuadro.
     */
    private JLabel crearLabelImagen(String rutaRelativa, int anchoTarget, int altoTarget) {
        JLabel lbl = new JLabel();
        lbl.setPreferredSize(new Dimension(anchoTarget, altoTarget));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        lbl.setVerticalAlignment(SwingConstants.CENTER);
        lbl.setOpaque(true);
        lbl.setBackground(new Color(0xF8, 0xF9, 0xFA));
        lbl.setBorder(new LineBorder(new Color(0xE9, 0xEC, 0xEF), 1, true));

        ImageIcon icon = intentarCargarImagen(rutaRelativa, anchoTarget, altoTarget);
        if (icon != null) {
            lbl.setIcon(icon);
        } else {
            // Placeholder estilizado si la imagen aún no existe en el disco
            lbl.setText("<html><center><font color='#8C98A4' size='3'><b>[ Sin Imagen ]</b><br><size='2'>"
                    + rutaRelativa.substring(rutaRelativa.lastIndexOf('/') + 1) + "</font></center></html>");
        }

        return lbl;
    }

    private ImageIcon intentarCargarImagen(String rutaRelativa, int anchoTarget, int altoTarget) {
        try {
            // 1. Intentar desde classpath (src/main/resources)
            URL imgUrl = getClass().getResource(rutaRelativa);
            Image img = null;

            if (imgUrl != null) {
                img = new ImageIcon(imgUrl).getImage();
            } else {
                // 2. Intentar desde ruta del sistema de archivos local
                File file = new File("src/main/resources" + rutaRelativa);
                if (file.exists()) {
                    img = new ImageIcon(file.getAbsolutePath()).getImage();
                }
            }

            if (img != null) {
                // Escalar con suavizado de alta calidad
                Image scaled = img.getScaledInstance(anchoTarget, altoTarget, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private JButton crearBotonAgregar(String texto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color bg = getModel().isPressed() ? COLOR_BTN_HOVER.darker() : (getModel().isRollover() ? COLOR_BTN_HOVER : COLOR_BTN_BG);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(COLOR_TEXTO);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 36));

        return btn;
    }

    public Producto getProducto() {
        return producto;
    }
}
