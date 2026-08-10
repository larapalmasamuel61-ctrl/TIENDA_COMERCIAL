package com.tienda.componentes;

import com.tienda.datos.ProductoDAO;
import com.tienda.modelo.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

/**
 * Panel de Resultados de Búsqueda (V5.0 - Tienda Comercial)
 * Muestra dinámicamente los productos que coinciden con la consulta ingresada en el buscador.
 */
public class PnlBusqueda extends JPanel {

    private static final Color COLOR_FONDO = new Color(0xF8, 0xF9, 0xFA);
    private static final Color COLOR_TEXTO_TITULO = new Color(0x21, 0x25, 0x29);
    private static final Color COLOR_TEXTO_SUBTITULO = new Color(0x6C, 0x75, 0x7D);

    private Consumer<Producto> onAgregarAlCarrito;
    private ProductoDAO productoDAO;

    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private JPanel pnlGrid;

    public PnlBusqueda(Consumer<Producto> onAgregarAlCarrito) {
        this.onAgregarAlCarrito = onAgregarAlCarrito;
        this.productoDAO = new ProductoDAO();

        setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(0, 15));
        setBorder(new EmptyBorder(25, 30, 25, 30));

        initHeader();
        initGrid();
    }

    private void initHeader() {
        JPanel pnlHeader = new JPanel();
        pnlHeader.setOpaque(false);
        pnlHeader.setLayout(new BoxLayout(pnlHeader, BoxLayout.Y_AXIS));

        lblTitulo = new JLabel("Resultados de Búsqueda");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(COLOR_TEXTO_TITULO);

        lblSubtitulo = new JLabel("Escribe en el buscador del menú lateral para consultar productos.");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(COLOR_TEXTO_SUBTITULO);

        pnlHeader.add(lblTitulo);
        pnlHeader.add(Box.createRigidArea(new Dimension(0, 4)));
        pnlHeader.add(lblSubtitulo);

        add(pnlHeader, BorderLayout.NORTH);
    }

    private void initGrid() {
        pnlGrid = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        pnlGrid.setOpaque(false);

        JScrollPane scroll = new JScrollPane(pnlGrid);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }

    public void buscar(String query) {
        if (pnlGrid == null) return;
        pnlGrid.removeAll();

        if (query == null || query.trim().isEmpty()) {
            lblTitulo.setText("Resultados de Búsqueda");
            lblSubtitulo.setText("Ingresa un término en el buscador.");
            pnlGrid.revalidate();
            pnlGrid.repaint();
            return;
        }

        List<Producto> coincidencias = productoDAO.buscarProductos(query);
        lblTitulo.setText("Resultados para: \"" + query + "\"");
        lblSubtitulo.setText("Se encontraron " + coincidencias.size() + " producto(s) en el catálogo global.");

        if (coincidencias.isEmpty()) {
            JLabel lblSinResultados = new JLabel("<html><center><h3>No se encontraron coincidencias</h3><p>Intenta buscando palabras como 'Nike', 'Lego', 'Jabón', 'Perfume', etc.</p></center></html>");
            lblSinResultados.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lblSinResultados.setForeground(COLOR_TEXTO_SUBTITULO);
            pnlGrid.add(lblSinResultados);
        } else {
            for (Producto p : coincidencias) {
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
}
