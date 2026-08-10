package com.tienda.componentes;

import com.tienda.datos.ProductoDAO;
import com.tienda.modelo.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

/**
 * Panel Sección Tecnología y Electrónica (V6.0 - Tienda Comercial)
 * Muestra el catálogo de productos de tecnología filtrable por subcategorías.
 */
public class PnlTecnologia extends JPanel {

    private static final Color COLOR_FONDO = new Color(0xF8, 0xF9, 0xFA);
    private static final Color COLOR_TEXTO_TITULO = new Color(0x21, 0x25, 0x29);
    private static final Color COLOR_TEXTO_SUBTITULO = new Color(0x6C, 0x75, 0x7D);

    private static final Color COLOR_TAB_BG = new Color(0xFF, 0xFF, 0xFF);
    private static final Color COLOR_TAB_ACTIVE = new Color(0x6F, 0x42, 0xC1); // Púrpura Tech
    private static final Color COLOR_TAB_HOVER = new Color(0x9A, 0x70, 0xE5);
    private static final Color COLOR_BORDE = new Color(0xDE, 0xE2, 0xE6);

    private Consumer<Producto> onAgregarAlCarrito;
    private List<Producto> listaProductos;
    private JPanel pnlGrid;
    private JButton tabActivoActual;

    public PnlTecnologia(Consumer<Producto> onAgregarAlCarrito) {
        this.onAgregarAlCarrito = onAgregarAlCarrito;

        ProductoDAO productoDAO = new ProductoDAO();
        this.listaProductos = productoDAO.obtenerTecnologia();

        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(0, 15));
        setBorder(new EmptyBorder(25, 30, 25, 30));

        initCatalogGrid();
        initHeader();
    }

    private void initHeader() {
        JPanel pnlTopWrapper = new JPanel();
        pnlTopWrapper.setOpaque(false);
        pnlTopWrapper.setLayout(new BoxLayout(pnlTopWrapper, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Sección de Tecnología y Electrónica");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(COLOR_TEXTO_TITULO);

        JLabel lblSubtitulo = new JLabel("Descubre lo último en laptops, smartphones, sistemas de audio y consolas.");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(COLOR_TEXTO_SUBTITULO);

        pnlTopWrapper.add(lblTitulo);
        pnlTopWrapper.add(Box.createRigidArea(new Dimension(0, 4)));
        pnlTopWrapper.add(lblSubtitulo);
        pnlTopWrapper.add(Box.createRigidArea(new Dimension(0, 15)));

        JPanel pnlFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlFiltros.setOpaque(false);

        JButton btnTodos = crearBotonFiltro("Todos", "TODOS");
        JButton btnLaptops = crearBotonFiltro("Laptops", "Laptops");
        JButton btnCelulares = crearBotonFiltro("Celulares", "Celulares");
        JButton btnAudio = crearBotonFiltro("Audio", "Audio");
        JButton btnConsolas = crearBotonFiltro("Consolas", "Consolas");

        pnlFiltros.add(btnTodos);
        pnlFiltros.add(btnLaptops);
        pnlFiltros.add(btnCelulares);
        pnlFiltros.add(btnAudio);
        pnlFiltros.add(btnConsolas);

        pnlTopWrapper.add(pnlFiltros);
        add(pnlTopWrapper, BorderLayout.NORTH);

        marcarTabActivo(btnTodos, "TODOS");
    }

    private void initCatalogGrid() {
        pnlGrid = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        pnlGrid.setOpaque(false);

        JScrollPane scroll = new JScrollPane(pnlGrid);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }

    private void filtrarPorSubcategoria(String subcatKey) {
        if (pnlGrid == null) {
            return;
        }

        pnlGrid.removeAll();

        for (Producto p : listaProductos) {
            if (subcatKey.equals("TODOS") || p.getSubcategoria().equalsIgnoreCase(subcatKey)) {
                TarjetaProducto tarjeta = new TarjetaProducto(p, e -> {
                    if (onAgregarAlCarrito != null) {
                        onAgregarAlCarrito.accept(p);
                    }
                });
                pnlGrid.add(tarjeta);
            }
        }

        pnlGrid.revalidate();
        pnlGrid.repaint();
    }

    private JButton crearBotonFiltro(String texto, String subcatKey) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                boolean esActivo = (this == tabActivoActual);
                Color bg = esActivo ? COLOR_TAB_ACTIVE : (getModel().isRollover() ? COLOR_TAB_HOVER : COLOR_TAB_BG);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                g2.setColor(COLOR_BORDE);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(esActivo(btn) ? Color.WHITE : COLOR_TEXTO_TITULO);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        int anchoCalculado = Math.max(100, btn.getPreferredSize().width + 24);
        btn.setPreferredSize(new Dimension(anchoCalculado, 36));

        btn.addActionListener(e -> marcarTabActivo(btn, subcatKey));

        return btn;
    }

    private boolean esActivo(JButton btn) {
        return btn == tabActivoActual;
    }

    private void marcarTabActivo(JButton btn, String subcatKey) {
        this.tabActivoActual = btn;
        repaint();
        filtrarPorSubcategoria(subcatKey);
    }
}
