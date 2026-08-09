package com.tienda.componentes;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Panel de Inicio / Pantalla Principal (V3.0 - Tienda Comercial)
 * Diseño limpio y minimalista enfocado en la bienvenida y banners destacados.
 */
public class PnlInicio extends JPanel {

    private static final Color COLOR_FONDO = new Color(0xF8, 0xF9, 0xFA);
    private static final Color COLOR_TEXTO_TITULO = new Color(0x21, 0x25, 0x29);
    private static final Color COLOR_TEXTO_SUBTITULO = new Color(0x6C, 0x75, 0x7D);
    private static final Color COLOR_BORDE_TARJETA = new Color(0xDE, 0xE2, 0xE6);

    public PnlInicio() {
        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(0, 20));
        setBorder(new EmptyBorder(35, 40, 35, 40));

        initHeader();
        initBannersSection();
    }

    private void initHeader() {
        JPanel pnlHeader = new JPanel();
        pnlHeader.setOpaque(false);
        pnlHeader.setLayout(new BoxLayout(pnlHeader, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Bienvenido a la Tienda Comercial");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(COLOR_TEXTO_TITULO);

        JLabel lblSubtitulo = new JLabel("Explora el catálogo libremente. Inicia sesión cuando desees realizar compras.");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblSubtitulo.setForeground(COLOR_TEXTO_SUBTITULO);

        pnlHeader.add(lblTitulo);
        pnlHeader.add(Box.createRigidArea(new Dimension(0, 8)));
        pnlHeader.add(lblSubtitulo);

        add(pnlHeader, BorderLayout.NORTH);
    }

    private void initBannersSection() {
        JPanel pnlBanners = new JPanel(new GridLayout(1, 3, 20, 0));
        pnlBanners.setOpaque(false);

        pnlBanners.add(crearBannerInfo(
                "Ofertas de la Semana",
                "Descuentos exclusivos de hasta 30% en categorías seleccionadas.",
                new Color(0xFF, 0xF8, 0xE1),
                new Color(0xFF, 0x8F, 0x00)
        ));

        pnlBanners.add(crearBannerInfo(
                "Lo más Vendido",
                "Descubre los productos preferidos por nuestros clientes.",
                new Color(0xE3, 0xF2, 0xFD),
                new Color(0x15, 0x65, 0xC0)
        ));

        pnlBanners.add(crearBannerInfo(
                "Nuevos Ingresos",
                "Explora las últimas novedades recién llegadas al inventario.",
                new Color(0xE8, 0xF5, 0xE9),
                new Color(0x2E, 0x7D, 0x32)
        ));

        JPanel pnlContenedor = new JPanel(new BorderLayout());
        pnlContenedor.setOpaque(false);
        pnlContenedor.add(pnlBanners, BorderLayout.NORTH);

        add(pnlContenedor, BorderLayout.CENTER);
    }

    private JPanel crearBannerInfo(String titulo, String descripcion, Color colorFondo, Color colorAcento) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 10));
        tarjeta.setBackground(colorFondo);
        tarjeta.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDE_TARJETA, 1, true),
                new EmptyBorder(22, 20, 22, 20)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblTitulo.setForeground(colorAcento);

        JTextArea txtDesc = new JTextArea(descripcion);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtDesc.setForeground(COLOR_TEXTO_TITULO);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setEditable(false);
        txtDesc.setFocusable(false);
        txtDesc.setOpaque(false);

        tarjeta.add(lblTitulo, BorderLayout.NORTH);
        tarjeta.add(txtDesc, BorderLayout.CENTER);

        tarjeta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                tarjeta.setBorder(new CompoundBorder(
                        new LineBorder(colorAcento, 1, true),
                        new EmptyBorder(22, 20, 22, 20)
                ));
                tarjeta.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                tarjeta.setBorder(new CompoundBorder(
                        new LineBorder(COLOR_BORDE_TARJETA, 1, true),
                        new EmptyBorder(22, 20, 22, 20)
                ));
            }
        });

        return tarjeta;
    }
}
