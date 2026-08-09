package com.tienda.app;

import com.tienda.ventanas.VentanaPrincipal;

import javax.swing.*;

/**
 * Clase Principal de la Aplicación Tienda Comercial (V1.0)
 */
public class Main {

    public static void main(String[] args) {
        // Garantiza la ejecución segura de Swing en el Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            // Aplicar el LookAndFeel del sistema si está disponible
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Fallback silencioso al LookAndFeel por defecto
            }

            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
