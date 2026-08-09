package com.tienda.modelo;

/**
 * Representa un producto en el carrito de compras junto con su cantidad.
 */
public class ElementoCarrito {

    private Producto producto;
    private int cantidad;

    public ElementoCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public String getSubtotalFormateado() {
        return String.format("$%,.2f MXN", getSubtotal());
    }
}
