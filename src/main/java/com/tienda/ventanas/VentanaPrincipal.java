package com.tienda.ventanas;

import com.tienda.componentes.PnlBelleza;
import com.tienda.componentes.PnlHigiene;
import com.tienda.componentes.PnlInicio;
import com.tienda.componentes.PnlJugueteria;
import com.tienda.componentes.PnlMenuLateral;
import com.tienda.componentes.PnlModa;
import com.tienda.modelo.ElementoCarrito;
import com.tienda.modelo.Producto;
import com.tienda.modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Ventana Principal (V3.0 - Tienda Comercial)
 * Controla la autenticación de usuarios, modo invitado y notificaciones de seguridad.
 */
public class VentanaPrincipal extends JFrame {

    private PnlMenuLateral pnlMenuLateral;
    private PnlInicio pnlInicio;
    private PnlJugueteria pnlJugueteria;
    private PnlHigiene pnlHigiene;
    private PnlModa pnlModa;
    private PnlBelleza pnlBelleza;
    private com.tienda.componentes.PnlTecnologia pnlTecnologia;
    private com.tienda.componentes.PnlBusqueda pnlBusqueda;

    private JPanel pnlContenidoCentro;
    private CardLayout cardLayout;

    // Estado de la Sesión (null = Modo Invitado)
    private Usuario usuarioLogueado;

    // Carrito de Compras
    private Map<Integer, ElementoCarrito> carrito;

    public VentanaPrincipal() {
        super("Tienda Comercial - Sistema de Ventas V6.0");

        this.usuarioLogueado = null; // Modo invitado por defecto
        this.carrito = new HashMap<>();

        setSize(1100, 700);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initComponents();
        initEventosNavegacion();
    }

    private void initComponents() {
        // Menu Lateral
        pnlMenuLateral = new PnlMenuLateral();
        add(pnlMenuLateral, BorderLayout.WEST);

        // Panel Central Dinámico (CardLayout)
        cardLayout = new CardLayout();
        pnlContenidoCentro = new JPanel(cardLayout);

        pnlInicio = new PnlInicio(this::agregarProductoAlCarrito);
        pnlJugueteria = new PnlJugueteria(this::agregarProductoAlCarrito);
        pnlHigiene = new PnlHigiene(this::agregarProductoAlCarrito);
        pnlModa = new PnlModa(this::agregarProductoAlCarrito);
        pnlBelleza = new PnlBelleza(this::agregarProductoAlCarrito);
        pnlTecnologia = new com.tienda.componentes.PnlTecnologia(this::agregarProductoAlCarrito);
        pnlBusqueda = new com.tienda.componentes.PnlBusqueda(this::agregarProductoAlCarrito);

        pnlContenidoCentro.add(pnlInicio, "INICIO");
        pnlContenidoCentro.add(pnlJugueteria, "JUGUETERIA");
        pnlContenidoCentro.add(pnlHigiene, "HIGIENE");
        pnlContenidoCentro.add(pnlModa, "MODA");
        pnlContenidoCentro.add(pnlBelleza, "BELLEZA");
        pnlContenidoCentro.add(pnlTecnologia, "TECNOLOGIA");
        pnlContenidoCentro.add(pnlBusqueda, "BUSQUEDA");

        add(pnlContenidoCentro, BorderLayout.CENTER);

        // Vista inicial
        cardLayout.show(pnlContenidoCentro, "INICIO");
        actualizarEstadoSesionGeneral();
    }

    private void initEventosNavegacion() {
        // Evento de Búsqueda Global en Tiempo Real
        pnlMenuLateral.getTxtBuscador().getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { procesarBusqueda(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { procesarBusqueda(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { procesarBusqueda(); }
        });

        // Navegación Inicio
        pnlMenuLateral.getBtnInicio().addActionListener(e -> {
            cardLayout.show(pnlContenidoCentro, "INICIO");
            pnlMenuLateral.marcarBotonActivo(pnlMenuLateral.getBtnInicio());
        });

        // Navegación Juguetería
        pnlMenuLateral.getBtnJugueteria().addActionListener(e -> {
            cardLayout.show(pnlContenidoCentro, "JUGUETERIA");
            pnlMenuLateral.marcarBotonActivo(pnlMenuLateral.getBtnJugueteria());
        });

        // Navegación Higiene
        pnlMenuLateral.getBtnHigiene().addActionListener(e -> {
            cardLayout.show(pnlContenidoCentro, "HIGIENE");
            pnlMenuLateral.marcarBotonActivo(pnlMenuLateral.getBtnHigiene());
        });

        // Navegación Moda
        pnlMenuLateral.getBtnModa().addActionListener(e -> {
            cardLayout.show(pnlContenidoCentro, "MODA");
            pnlMenuLateral.marcarBotonActivo(pnlMenuLateral.getBtnModa());
        });

        // Navegación Belleza
        pnlMenuLateral.getBtnBelleza().addActionListener(e -> {
            cardLayout.show(pnlContenidoCentro, "BELLEZA");
            pnlMenuLateral.marcarBotonActivo(pnlMenuLateral.getBtnBelleza());
        });

        // Navegación Tecnología
        pnlMenuLateral.getBtnTecnologia().addActionListener(e -> {
            cardLayout.show(pnlContenidoCentro, "TECNOLOGIA");
            pnlMenuLateral.marcarBotonActivo(pnlMenuLateral.getBtnTecnologia());
        });

        // Evento Botón Sesión (Menu Lateral en la parte inferior)
        pnlMenuLateral.getBtnSesion().addActionListener(e -> {
            if (usuarioLogueado == null) {
                solicitarLogin();
            } else {
                cerrarSesion();
            }
        });

        // Abrir Modal de Carrito
        pnlMenuLateral.getBtnCarrito().addActionListener(e -> abrirModalCarrito());
    }

    private void procesarBusqueda() {
        String query = pnlMenuLateral.getTextoBusqueda();
        if (!query.isEmpty()) {
            pnlBusqueda.buscar(query);
            cardLayout.show(pnlContenidoCentro, "BUSQUEDA");
            pnlMenuLateral.marcarBotonActivo(null);
        } else {
            cardLayout.show(pnlContenidoCentro, "INICIO");
            pnlMenuLateral.marcarBotonActivo(pnlMenuLateral.getBtnInicio());
        }
    }

    public void agregarProductoAlCarrito(Producto producto) {
        // Verificar Autenticación antes de permitir comprar
        if (!verificarAutenticacionOAlertar("agregar productos al carrito")) {
            return;
        }

        if (carrito.containsKey(producto.getId())) {
            ElementoCarrito elem = carrito.get(producto.getId());
            elem.setCantidad(elem.getCantidad() + 1);
        } else {
            carrito.put(producto.getId(), new ElementoCarrito(producto, 1));
        }

        actualizarContadorCarritoUI();

        JOptionPane.showMessageDialog(this,
                "¡" + producto.getNombre() + " se añadió al carrito de " + usuarioLogueado.getNombre() + "!",
                "Producto Agregado", JOptionPane.INFORMATION_MESSAGE);
    }

    private void abrirModalCarrito() {
        if (!verificarAutenticacionOAlertar("ver el carrito de compras o pagar")) {
            return;
        }

        DlgCarrito dlg = new DlgCarrito(this, carrito, usuarioLogueado, this::actualizarContadorCarritoUI);
        dlg.setVisible(true);
    }

    /**
     * Notificación interactiva de seguridad cuando un usuario invitado intenta realizar acciones protegidas.
     */
    private boolean verificarAutenticacionOAlertar(String accionDeseada) {
        if (usuarioLogueado != null) {
            return true;
        }

        Object[] opciones = {"Iniciar Sesión Ahora", "Cancelar"};

        int seleccion = JOptionPane.showOptionDialog(
                this,
                "<html><body style='width: 320px; font-family: Segoe UI;'>"
                        + "<h3>Acceso Requerido</h3>"
                        + "Estás navegando en <b>Modo Invitado</b>. Para <b>" + accionDeseada + "</b> debes iniciar sesión previamente.<br><br>"
                        + "¿Deseas iniciar sesión ahora?"
                        + "</body></html>",
                "Acceso Requerido - Tienda Comercial",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == 0) { // Eligió "Iniciar Sesión Ahora"
            solicitarLogin();
            return usuarioLogueado != null;
        }

        return false;
    }

    public void solicitarLogin() {
        DlgLogin dlg = new DlgLogin(this, usuario -> {
            this.usuarioLogueado = usuario;
            actualizarEstadoSesionGeneral();
            JOptionPane.showMessageDialog(this,
                    "¡Bienvenido de nuevo, " + usuario.getNombre() + "!\nSesión iniciada correctamente.",
                    "Sesión Iniciada", JOptionPane.INFORMATION_MESSAGE);
        });
        dlg.setVisible(true);
    }

    public void cerrarSesion() {
        this.usuarioLogueado = null;
        this.carrito.clear();
        actualizarContadorCarritoUI();
        actualizarEstadoSesionGeneral();

        JOptionPane.showMessageDialog(this,
                "Has cerrado sesión. Ahora estás navegando en Modo Invitado.",
                "Sesión Finalizada", JOptionPane.INFORMATION_MESSAGE);
    }

    private void actualizarEstadoSesionGeneral() {
        pnlMenuLateral.actualizarEstadoSesionUI(usuarioLogueado);
    }

    private void actualizarContadorCarritoUI() {
        int totalItems = 0;
        for (ElementoCarrito item : carrito.values()) {
            totalItems += item.getCantidad();
        }
        pnlMenuLateral.actualizarContadorCarrito(totalItems);
    }

    public PnlMenuLateral getPnlMenuLateral() {
        return pnlMenuLateral;
    }
}
