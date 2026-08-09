package com.tienda.datos;

import com.tienda.modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO / Servicio de simulación de usuarios con tarjetas de crédito.
 */
public class UsuarioDAO {

    public List<Usuario> obtenerUsuariosSimulados() {
        List<Usuario> lista = new ArrayList<>();

        lista.add(new Usuario(
                1,
                "Carlos Gómez",
                "Visa",
                "**** 4532",
                50000.00
        ));

        lista.add(new Usuario(
                2,
                "Ana Martínez",
                "Mastercard",
                "**** 8821",
                75000.00
        ));

        lista.add(new Usuario(
                3,
                "Luis Rodríguez",
                "Amex",
                "**** 3019",
                100000.00
        ));

        return lista;
    }
}
