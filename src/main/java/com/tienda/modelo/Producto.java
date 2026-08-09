package com.tienda.modelo;

/**
 * Modelo de Dominio: Producto
 */
public class Producto {

    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private String categoria;
    private String subcategoria;
    private String rutaImagen;

    public Producto(int id, String nombre, String descripcion, double precio, int stock, String categoria, String subcategoria, String rutaImagen) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.rutaImagen = rutaImagen;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getSubcategoria() {
        return subcategoria;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getPrecioFormateado() {
        return String.format("$%,.2f MXN", precio);
    }

    @Override
    public String toString() {
        return nombre + " - " + getPrecioFormateado();
    }
}
