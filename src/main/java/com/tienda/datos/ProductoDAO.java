package com.tienda.datos;

import com.tienda.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO / Servicio de simulación de catálogo de productos.
 */
public class ProductoDAO {

        public List<Producto> obtenerJuguetes() {
                List<Producto> lista = new ArrayList<>();

                // --- SUB-CATEGORÍA: NIÑOS ---
                lista.add(new Producto(
                                101,
                                "Max Steel Cytro Turbo",
                                "Figura articulada con armadura de combate y disparadores.",
                                499.00,
                                15,
                                "Juguetería",
                                "Niños",
                                "/imagenes/max_steel.jpg"));

                lista.add(new Producto(
                                103,
                                "Hot Wheels Pista Aceleración",
                                "Pista de carreras de alta velocidad con bucle y 2 vehículos.",
                                799.00,
                                20,
                                "Juguetería",
                                "Niños",
                                "/imagenes/hot_wheels.jpg"));

                lista.add(new Producto(
                                104,
                                "LEGO Star Wars Halcón Milenario",
                                "Set de construcción detallado con minifiguras de la saga.",
                                2899.00,
                                10,
                                "Juguetería",
                                "Niños",
                                "/imagenes/lego_starwars.jpg"));

                lista.add(new Producto(
                                105,
                                "Nerf Elite 2.0 Blaster",
                                "Lanzador motorizado con tambor giratorio de 20 dardos.",
                                649.00,
                                12,
                                "Juguetería",
                                "Niños",
                                "/imagenes/nerf.jpg"));

                lista.add(new Producto(
                                106,
                                "Funko Pop! Spider-Man",
                                "Figura coleccionable de vinilo edición especial Marvel.",
                                349.00,
                                25,
                                "Juguetería",
                                "Niños",
                                "/imagenes/funko_spiderman.jpg"));

                lista.add(new Producto(
                                107,
                                "Transformers Optimus Prime",
                                "Figura de acción convertible de robot a camión de carga.",
                                899.00,
                                14,
                                "Juguetería",
                                "Niños",
                                "/imagenes/transformers_optimus.jpg"));

                // --- SUB-CATEGORÍA: NIÑAS ---
                lista.add(new Producto(
                                102,
                                "Barbie Dreamhouse",
                                "Casa de ensueño de 3 pisos con luces, sonidos y accesorios.",
                                3499.00,
                                8,
                                "Juguetería",
                                "Niñas",
                                "/imagenes/barbie.jpg"));

                lista.add(new Producto(
                                108,
                                "Polly Pocket Set de Viaje",
                                "Estuche compacto interactivo con micro muñecas y accesorios.",
                                429.00,
                                18,
                                "Juguetería",
                                "Niñas",
                                "/imagenes/polly_pocket.jpg"));

                lista.add(new Producto(
                                109,
                                "My Little Pony Castillo Mágico",
                                "Castillo de ponis con tobogán, tirolina y accesorios iluminados.",
                                1199.00,
                                10,
                                "Juguetería",
                                "Niñas",
                                "/imagenes/my_little_pony_castillo_magico.jpg"));

                lista.add(new Producto(
                                110,
                                "Play-Doh Set Pastelería",
                                "Juego de plastilina para crear pasteles y postres coloridos.",
                                399.00,
                                22,
                                "Juguetería",
                                "Niñas",
                                "/imagenes/playdoh_pasteleria.jpg"));

                lista.add(new Producto(
                                111,
                                "Bebés Llorones Kristal",
                                "Muñeca interactiva que llora lágrimas de verdad y requiere cuidados.",
                                849.00,
                                12,
                                "Juguetería",
                                "Niñas",
                                "/imagenes/bebes_llorones.jpg"));

                lista.add(new Producto(
                                112,
                                "Muñeca Frozen Elsa Canta",
                                "Muñeca parlante de Elsa con vestido brillante que canta libre soy.",
                                699.00,
                                15,
                                "Juguetería",
                                "Niñas",
                                "/imagenes/frozen_elsa.jpg"));

                // --- SUB-CATEGORÍA: BEBÉS ---
                lista.add(new Producto(
                                113,
                                "Fisher-Price Gimnasio Piano",
                                "Manta de actividades con piano interactivo de pataditas y luces.",
                                1299.00,
                                9,
                                "Juguetería",
                                "Bebés",
                                "/imagenes/fisher_price_gimnasio.jpg"));

                lista.add(new Producto(
                                114,
                                "Fisher-Price Perrito Ríe y Aprende",
                                "Peluche interactivo con canciones, letras, números y colores.",
                                549.00,
                                16,
                                "Juguetería",
                                "Bebés",
                                "/imagenes/fisher_price_perrito.jpg"));

                lista.add(new Producto(
                                115,
                                "Torre de Aros Apilables Bebé",
                                "Juego de aros de colores de plástico seguro para estimulación táctil.",
                                249.00,
                                30,
                                "Juguetería",
                                "Bebés",
                                "/imagenes/torre_aros_bebe.jpg"));

                lista.add(new Producto(
                                116,
                                "Bloques Primeros Pasos Bebé",
                                "Cubo clasificador de formas con 10 bloques de colores pastel.",
                                329.00,
                                25,
                                "Juguetería",
                                "Bebés",
                                "/imagenes/bloques_bebe.jpg"));

                return lista;
        }

        /**
         * Catálogo de productos de la Sección Higiene (Edgar)
         */
        public List<Producto> obtenerHigiene() {
                List<Producto> lista = new ArrayList<>();
                // Edgar agregará aquí los productos de Higiene usando su prompt
                return lista;
        }

        /**
         * Catálogo de productos de la Sección Moda (Diego)
         */
        public List<Producto> obtenerModa() {
                List<Producto> lista = new ArrayList<>();
                // Diego agregará aquí los productos de Moda usando su prompt
                return lista;
        }

        /**
         * Catálogo de productos de la Sección Belleza (Mariel)
         */
        public List<Producto> obtenerBelleza() {
                List<Producto> lista = new ArrayList<>();
                // Mariel agregará aquí los productos de Belleza usando su prompt
                return lista;
        }
}

