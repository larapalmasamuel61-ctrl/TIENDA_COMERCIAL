package com.tienda.componentes;

import com.tienda.datos.ProductoDAO;
import com.tienda.modelo.Producto;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.function.Consumer;

/**
 * Panel de Inicio / Pantalla Principal (V5.0 - Tienda Comercial)
 * Incluye anuncios interactivos con cambio de foco, catálogo en oferta 24h,
 * estadísticas de lo más vendido y novedades recién llegadas.
 */
public class PnlInicio extends JPanel {

    private static final Color COLOR_FONDO = new Color(0xF8, 0xF9, 0xFA);
    private static final Color COLOR_TEXTO_TITULO = new Color(0x21, 0x25, 0x29);
    private static final Color COLOR_TEXTO_SUBTITULO = new Color(0x6C, 0x75, 0x7D);
    private static final Color COLOR_BORDE_TARJETA = new Color(0xDE, 0xE2, 0xE6);

    private Consumer<Producto> onAgregarAlCarrito;
    private ProductoDAO productoDAO;

    private JPanel bannerSeleccionadoActual;
    private JLabel lblTituloDinamico;
    private JPanel pnlGridDinamico;

    public PnlInicio() {
        this(null);
    }

    public PnlInicio(Consumer<Producto> onAgregarAlCarrito) {
        this.onAgregarAlCarrito = onAgregarAlCarrito;
        this.productoDAO = new ProductoDAO();

        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(0, 15));
        setBorder(new EmptyBorder(25, 30, 25, 30));

        initHeader();
        initContenidoDinamico();
    }

    private void initHeader() {
        JPanel pnlHeader = new JPanel();
        pnlHeader.setOpaque(false);
        pnlHeader.setLayout(new BoxLayout(pnlHeader, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Bienvenido a la Tienda Comercial");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(COLOR_TEXTO_TITULO);

        JLabel lblSubtitulo = new JLabel("Explora las ofertas diarias, tendencias y novedades. Haz clic en las tarjetas para filtrar.");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(COLOR_TEXTO_SUBTITULO);

        pnlHeader.add(lblTitulo);
        pnlHeader.add(Box.createRigidArea(new Dimension(0, 4)));
        pnlHeader.add(lblSubtitulo);

        add(pnlHeader, BorderLayout.NORTH);
    }

    private void initContenidoDinamico() {
        JPanel pnlCentro = new JPanel(new BorderLayout(0, 15));
        pnlCentro.setOpaque(false);

        // Banners Superiores Interactivos
        JPanel pnlBanners = new JPanel(new GridLayout(1, 3, 18, 0));
        pnlBanners.setOpaque(false);

        JPanel bannerOfertas = crearBannerInteractivo(
                "Ofertas de la Semana",
                "Descuentos de 24h (15% al 35%) en 10 productos seleccionados.",
                new Color(0xFF, 0xF8, 0xE1),
                new Color(0xFF, 0x8F, 0x00),
                "OFERTAS"
        );

        JPanel bannerMasVendidos = crearBannerInteractivo(
                "Lo más Vendido",
                "Productos estrella preferidos por nuestros clientes.",
                new Color(0xE3, 0xF2, 0xFD),
                new Color(0x15, 0x65, 0xC0),
                "VENDIDOS"
        );

        JPanel bannerNovedades = crearBannerInteractivo(
                "Nuevos Ingresos",
                "Explora las últimas novedades recién llegadas al inventario.",
                new Color(0xE8, 0xF5, 0xE9),
                new Color(0x2E, 0x7D, 0x32),
                "NOVEDADES"
        );

        pnlBanners.add(bannerOfertas);
        pnlBanners.add(bannerMasVendidos);
        pnlBanners.add(bannerNovedades);

        pnlCentro.add(pnlBanners, BorderLayout.NORTH);

        // Sección Inferior Dinámica de Productos
        JPanel pnlSeccionProductos = new JPanel(new BorderLayout(0, 10));
        pnlSeccionProductos.setOpaque(false);

        lblTituloDinamico = new JLabel("🔥 Ofertas de la Semana (Descuentos de 24 Horas)");
        lblTituloDinamico.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTituloDinamico.setForeground(COLOR_TEXTO_TITULO);
        lblTituloDinamico.setBorder(new EmptyBorder(5, 5, 5, 5));

        pnlGridDinamico = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 18));
        pnlGridDinamico.setOpaque(false);

        JScrollPane scrollGrid = new JScrollPane(pnlGridDinamico);
        scrollGrid.setOpaque(false);
        scrollGrid.getViewport().setOpaque(false);
        scrollGrid.setBorder(null);
        scrollGrid.getVerticalScrollBar().setUnitIncrement(16);

        pnlSeccionProductos.add(lblTituloDinamico, BorderLayout.NORTH);
        pnlSeccionProductos.add(scrollGrid, BorderLayout.CENTER);

        pnlCentro.add(pnlSeccionProductos, BorderLayout.CENTER);
        add(pnlCentro, BorderLayout.CENTER);

        // Seleccionar "Ofertas" por defecto al abrir la pantalla de inicio
        marcarBannerFoco(bannerOfertas, "OFERTAS", new Color(0xFF, 0x8F, 0x00));
    }

    private JPanel crearBannerInteractivo(String titulo, String descripcion, Color colorFondo, Color colorAcento, String tipoAccion) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 8));
        tarjeta.setBackground(colorFondo);
        tarjeta.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDE_TARJETA, 1, true),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(colorAcento);

        JTextArea txtDesc = new JTextArea(descripcion);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtDesc.setForeground(COLOR_TEXTO_TITULO);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setEditable(false);
        txtDesc.setFocusable(false);
        txtDesc.setOpaque(false);

        tarjeta.add(lblTitulo, BorderLayout.NORTH);
        tarjeta.add(txtDesc, BorderLayout.CENTER);

        MouseAdapter mouseListener = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                marcarBannerFoco(tarjeta, tipoAccion, colorAcento);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                tarjeta.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                if (tarjeta != bannerSeleccionadoActual) {
                    tarjeta.setBorder(new CompoundBorder(
                            new LineBorder(colorAcento, 2, true),
                            new EmptyBorder(17, 17, 17, 17)
                    ));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (tarjeta != bannerSeleccionadoActual) {
                    tarjeta.setBorder(new CompoundBorder(
                            new LineBorder(COLOR_BORDE_TARJETA, 1, true),
                            new EmptyBorder(18, 18, 18, 18)
                    ));
                }
            }
        };

        tarjeta.addMouseListener(mouseListener);
        txtDesc.addMouseListener(mouseListener);
        lblTitulo.addMouseListener(mouseListener);

        return tarjeta;
    }

    private void marcarBannerFoco(JPanel bannerTarget, String tipoAccion, Color colorAcento) {
        this.bannerSeleccionadoActual = bannerTarget;

        bannerTarget.setBorder(new CompoundBorder(
                new LineBorder(colorAcento, 3, true),
                new EmptyBorder(16, 16, 16, 16)
        ));

        cargarProductosPorAccion(tipoAccion);
        repaint();
    }

    public void cargarProductosPorAccion(String tipoAccion) {
        if (pnlGridDinamico == null) return;
        pnlGridDinamico.removeAll();

        List<Producto> productosAMostrar;

        switch (tipoAccion) {
            case "OFERTAS":
                lblTituloDinamico.setText("🔥 Ofertas de la Semana (Descuentos Diarios de 24 Horas)");
                productosAMostrar = productoDAO.obtenerOfertasDiarias();
                break;

            case "VENDIDOS":
                lblTituloDinamico.setText("⭐ Lo más Vendido (Productos Estrella de las 4 Secciones)");
                productosAMostrar = productoDAO.obtenerMasVendidos();
                break;

            case "NOVEDADES":
                lblTituloDinamico.setText("✨ Nuevos Ingresos (Últimas Novedades en Inventario)");
                productosAMostrar = productoDAO.obtenerNovedades();
                break;

            default:
                productosAMostrar = productoDAO.obtenerTodosLosProductos();
                break;
        }

        for (Producto p : productosAMostrar) {
            TarjetaProducto tarjeta = new TarjetaProducto(p, e -> {
                if (onAgregarAlCarrito != null) {
                    onAgregarAlCarrito.accept(p);
                }
            });
            pnlGridDinamico.add(tarjeta);
        }

        pnlGridDinamico.revalidate();
        pnlGridDinamico.repaint();
    }
}
