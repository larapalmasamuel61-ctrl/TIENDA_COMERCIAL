package com.tienda.ventanas;

import com.tienda.modelo.ElementoCarrito;
import com.tienda.modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

/**
 * Diálogo Emergente de Carrito de Compras y Proceso de Pago Seguro (V3.0)
 * Procesa la compra únicamente con el usuario autenticado.
 */
public class DlgCarrito extends JDialog {

    private Map<Integer, ElementoCarrito> carrito;
    private Usuario usuarioLogueado;
    private Runnable onCarritoModificado;

    private JTable tablaCarrito;
    private DefaultTableModel modelTabla;
    private JLabel lblTotal;
    private JLabel lblUsuarioInfo;
    private JButton btnEliminar;
    private JButton btnPagar;

    public DlgCarrito(Frame owner, Map<Integer, ElementoCarrito> carrito, Usuario usuarioLogueado, Runnable onCarritoModificado) {
        super(owner, "🛒 Carrito de Compras - Tienda Comercial", true);
        this.carrito = carrito;
        this.usuarioLogueado = usuarioLogueado;
        this.onCarritoModificado = onCarritoModificado;

        setSize(780, 520);
        setMinimumSize(new Dimension(650, 450));
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        initComponents();
        actualizarTablaYTotal();
    }

    private void initComponents() {
        // --- HEADER ---
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(0xF1, 0xF3, 0xF5));
        pnlHeader.setBorder(new EmptyBorder(18, 24, 18, 24));

        JLabel lblTitulo = new JLabel("Resumen de tu Carrito");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(0x21, 0x25, 0x29));

        pnlHeader.add(lblTitulo, BorderLayout.WEST);
        add(pnlHeader, BorderLayout.NORTH);

        // --- TABLA DE PRODUCTOS ---
        String[] columnas = {"Producto", "Precio Unitario", "Cantidad", "Subtotal"};
        modelTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaCarrito = new JTable(modelTabla);
        tablaCarrito.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaCarrito.setRowHeight(28);
        tablaCarrito.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tablaCarrito.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollTabla = new JScrollPane(tablaCarrito);
        scrollTabla.setBorder(new EmptyBorder(15, 24, 15, 24));
        add(scrollTabla, BorderLayout.CENTER);

        // --- PANEL INFERIOR (USUARIO AUTENTICADO + PAGAR) ---
        JPanel pnlFooter = new JPanel();
        pnlFooter.setLayout(new BoxLayout(pnlFooter, BoxLayout.Y_AXIS));
        pnlFooter.setBorder(new EmptyBorder(15, 24, 20, 24));
        pnlFooter.setBackground(Color.WHITE);

        // Fila 1: Botón Eliminar + Total
        JPanel pnlFilaTotal = new JPanel(new BorderLayout());
        pnlFilaTotal.setOpaque(false);

        btnEliminar = new JButton("🗑️ Eliminar Seleccionado");
        btnEliminar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnEliminar.addActionListener(e -> eliminarProductoSeleccionado());

        lblTotal = new JLabel("Total: $0.00 MXN");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotal.setForeground(new Color(0x2E, 0x7D, 0x32));

        pnlFilaTotal.add(btnEliminar, BorderLayout.WEST);
        pnlFilaTotal.add(lblTotal, BorderLayout.EAST);

        pnlFooter.add(pnlFilaTotal);
        pnlFooter.add(Box.createRigidArea(new Dimension(0, 12)));

        // Separador
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(0xDE, 0xE2, 0xE6));
        pnlFooter.add(sep);
        pnlFooter.add(Box.createRigidArea(new Dimension(0, 12)));

        // Fila 2: Información del Usuario Autenticado (Sin selector libre para corregir la vulnerabilidad)
        JPanel pnlPago = new JPanel(new BorderLayout());
        pnlPago.setOpaque(false);

        lblUsuarioInfo = new JLabel();
        lblUsuarioInfo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsuarioInfo.setForeground(new Color(0x21, 0x25, 0x29));

        if (usuarioLogueado != null) {
            lblUsuarioInfo.setText("👤 Comprador Autenticado: " + usuarioLogueado.getNombre()
                    + " (" + usuarioLogueado.getInfoTarjeta() + ")");
        } else {
            lblUsuarioInfo.setText("⚠️ Modo Invitado");
        }

        btnPagar = new JButton("💳  Pagar Ahora");
        btnPagar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnPagar.setForeground(Color.WHITE);
        btnPagar.setBackground(new Color(0xE5, 0x39, 0x35));
        btnPagar.setFocusPainted(false);
        btnPagar.setPreferredSize(new Dimension(160, 42));
        btnPagar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnPagar.addActionListener(e -> procesarPago());

        pnlPago.add(lblUsuarioInfo, BorderLayout.WEST);
        pnlPago.add(btnPagar, BorderLayout.EAST);

        pnlFooter.add(pnlPago);

        add(pnlFooter, BorderLayout.SOUTH);
    }

    private void actualizarTablaYTotal() {
        modelTabla.setRowCount(0);
        double total = 0.0;

        for (ElementoCarrito item : carrito.values()) {
            Object[] fila = {
                    item.getProducto().getNombre(),
                    item.getProducto().getPrecioFormateado(),
                    item.getCantidad(),
                    item.getSubtotalFormateado()
            };
            modelTabla.addRow(fila);
            total += item.getSubtotal();
        }

        lblTotal.setText(String.format("Total: $%,.2f MXN", total));
        btnPagar.setEnabled(total > 0 && usuarioLogueado != null);
    }

    private void eliminarProductoSeleccionado() {
        int fila = tablaCarrito.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Por favor selecciona un producto de la lista para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int i = 0;
        Integer keyAEliminar = null;
        for (Integer key : carrito.keySet()) {
            if (i == fila) {
                keyAEliminar = key;
                break;
            }
            i++;
        }

        if (keyAEliminar != null) {
            carrito.remove(keyAEliminar);
            actualizarTablaYTotal();
            if (onCarritoModificado != null) {
                onCarritoModificado.run();
            }
        }
    }

    private void procesarPago() {
        if (usuarioLogueado == null) {
            JOptionPane.showMessageDialog(this, "Debes iniciar sesión para realizar la compra.", "Sesión Requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double total = 0.0;
        for (ElementoCarrito item : carrito.values()) {
            total += item.getSubtotal();
        }

        if (total <= 0) {
            JOptionPane.showMessageDialog(this, "El carrito está vacío.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (usuarioLogueado.getSaldo() < total) {
            JOptionPane.showMessageDialog(this,
                    "Saldo insuficiente en la tarjeta de " + usuarioLogueado.getNombre() + ".\nSaldo disponible: " + usuarioLogueado.getSaldoFormateado(),
                    "Pago Rechazado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Descontar saldo y simular pago exitoso
        usuarioLogueado.setSaldo(usuarioLogueado.getSaldo() - total);

        StringBuilder recuadro = new StringBuilder();
        recuadro.append("=========================================\n");
        recuadro.append("          COMPROBANTE DE COMPRA          \n");
        recuadro.append("=========================================\n");
        recuadro.append("Cliente: ").append(usuarioLogueado.getNombre()).append("\n");
        recuadro.append("Tarjeta: ").append(usuarioLogueado.getInfoTarjeta()).append("\n");
        recuadro.append("Monto Total Pagado: ").append(String.format("$%,.2f MXN", total)).append("\n");
        recuadro.append("Saldo Restante: ").append(usuarioLogueado.getSaldoFormateado()).append("\n");
        recuadro.append("=========================================\n");
        recuadro.append("¡Gracias por tu compra en Tienda Comercial!\n");

        JOptionPane.showMessageDialog(this, recuadro.toString(), "¡Pago Exitoso!", JOptionPane.INFORMATION_MESSAGE);

        // Vaciar carrito
        carrito.clear();
        actualizarTablaYTotal();
        if (onCarritoModificado != null) {
            onCarritoModificado.run();
        }

        dispose();
    }
}
