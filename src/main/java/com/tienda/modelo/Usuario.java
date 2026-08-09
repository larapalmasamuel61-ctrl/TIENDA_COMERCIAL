package com.tienda.modelo;

/**
 * Modelo de Dominio: Usuario / Cliente para Simulación de Pagos
 */
public class Usuario {

    private int id;
    private String nombre;
    private String tipoTarjeta;
    private String numeroTarjeta;
    private double saldo;

    public Usuario(int id, String nombre, String tipoTarjeta, String numeroTarjeta, double saldo) {
        this.id = id;
        this.nombre = nombre;
        this.tipoTarjeta = tipoTarjeta;
        this.numeroTarjeta = numeroTarjeta;
        this.saldo = saldo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoTarjeta() {
        return tipoTarjeta;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getSaldoFormateado() {
        return String.format("$%,.2f MXN", saldo);
    }

    public String getInfoTarjeta() {
        return tipoTarjeta + " (" + numeroTarjeta + ")";
    }

    @Override
    public String toString() {
        // Privacidad: No exponer el saldo de crédito en listas o combos
        return nombre + " - " + getInfoTarjeta();
    }
}
