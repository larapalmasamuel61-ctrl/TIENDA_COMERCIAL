package com.tienda.componentes;

import com.tienda.datos.ProductoDAO;
import com.tienda.modelo.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

/**
 * Panel Sección Juguetería (V2.0 - Tienda Comercial)
 * Muestra el catálogo de juguetes filtrable por subcategorías (Todos, Niños, Niñas, Bebés).
 */
public class PnlJugueteria extends JPanel {

    private static final Color COLOR_FONDO = new Color(0xF8, 0xF9, 0xFA);
    private static final Color COLOR_TEXTO_TITULO = new Color(0x21, 0x25, 0x29);
    private static final Color COLOR_TEXTO_SUBTITULO = new Color(0x6C, 0x75, 0x7D);

    private static final Color COLOR_TAB_BG = new Color(0xFF, 0xFF, 0xFF);
    private static final Color COLOR_TAB_ACTIVE = new Color(0xFF, 0xC1, 0x07);
    private static final Color COLOR_TAB_HOVER = new Color(0xFF, 0xD5, 0x4F);
    private static final Color COLOR_BORDE = new Color(0xDE, 0xE2, 0xE6);

    private Consumer<Producto> onAgregarAlCarrito;
    private List<Producto> todosLosJuguetes;
    private JPanel pnlGrid;
    private JButton tabActivoActual;

    public PnlJugueteria(Consumer<Producto> onAgregarAlCarrito) {
        this.onAgregarAlCarrito = onAgregarAlCarrito;

        ProductoDAO productoDAO = new ProductoDAO();
        this.todosLosJuguetes = productoDAO.obtenerJuguetes();

        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(0, 15));
        setBorder(new EmptyBorder(25, 30, 25, 30));

        // IMPORTANTE: Inicializar primero la cuadrícula (pnlGrid) antes de marcar el tab activo en initHeader
        initCatalogGrid();
        initHeader();
    }

    private void initHeader() {
        JPanel pnlTopWrapper = new JPanel();
        pnlTopWrapper.setOpaque(false);
        pnlTopWrapper.setLayout(new BoxLayout(pnlTopWrapper, BoxLayout.Y_AXIS));

        // Encabezado
        JLabel lblTitulo = new JLabel("Sección de Juguetería");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(COLOR_TEXTO_TITULO);

        JLabel lblSubtitulo = new JLabel("Selecciona una subcategoría para filtrar los juguetes disponibles.");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(COLOR_TEXTO_SUBTITULO);

        pnlTopWrapper.add(lblTitulo);
        pnlTopWrapper.add(Box.createRigidArea(new Dimension(0, 4)));
        pnlTopWrapper.add(lblSubtitulo);
        pnlTopWrapper.add(Box.createRigidArea(new Dimension(0, 15)));

        // Barra de Filtros por Subcategoría
        JPanel pnlFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pnlFiltros.setOpaque(false);

        JButton btnTodos = crearBotonFiltro("Todos", "TODOS");
        JButton btnNinos = crearBotonFiltro("Niños", "Niños");
        JButton btnNinas = crearBotonFiltro("Niñas", "Niñas");
        JButton btnBebes = crearBotonFiltro("Bebés", "Bebés");

        pnlFiltros.add(btnTodos);
        pnlFiltros.add(btnNinos);
        pnlFiltros.add(btnNinas);
        pnlFiltros.add(btnBebes);

        pnlTopWrapper.add(pnlFiltros);

        add(pnlTopWrapper, BorderLayout.NORTH);

        // Seleccionar "Todos" por defecto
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

        for (Producto p : todosLosJuguetes) {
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
        btn.setForeground(COLOR_TEXTO_TITULO);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(110, 36));

        btn.addActionListener(e -> marcarTabActivo(btn, subcatKey));

        return btn;
    }

    private void marcarTabActivo(JButton btn, String subcatKey) {
        this.tabActivoActual = btn;
        repaint();
        filtrarPorSubcategoria(subcatKey);
    }
}
