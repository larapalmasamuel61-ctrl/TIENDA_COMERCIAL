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
         * Catálogo de productos de la Sección Higiene (Edgar / V2.0)
         */
        public List<Producto> obtenerHigiene() {
                List<Producto> lista = new ArrayList<>();

                // --- SUB-CATEGORÍA: JABONES ---
                lista.add(new Producto(
                                201,
                                "Jabón Dove Humectante",
                                "Barra de jabón neutro con 1/4 de crema humectante para suavidad extrema.",
                                28.50,
                                40,
                                "Higiene",
                                "Jabones",
                                "/imagenes/jabon_dove.jpg"));

                lista.add(new Producto(
                                202,
                                "Jabón Palmolive Naturals Oliva",
                                "Jabón líquido para manos con extracto de oliva y glicerina.",
                                35.00,
                                30,
                                "Higiene",
                                "Jabones",
                                "/imagenes/jabon_palmolive.jpg"));

                lista.add(new Producto(
                                203,
                                "Jabón Zest Aqua Frescura",
                                "Jabón en barra con aroma marino revitalizante y frescura duradera.",
                                22.00,
                                50,
                                "Higiene",
                                "Jabones",
                                "/imagenes/jabon_zest.jpg"));

                lista.add(new Producto(
                                204,
                                "Jabón Líquido Dial Antibacterial",
                                "Jabón de manos con fórmula antibacterial y protección hidratante.",
                                42.00,
                                25,
                                "Higiene",
                                "Jabones",
                                "/imagenes/jabon_dial.jpg"));

                // --- SUB-CATEGORÍA: CUIDADO BUCAL ---
                lista.add(new Producto(
                                205,
                                "Pasta Dental Colgate Total 12",
                                "Crema dental con protección avanzada de 12 horas contra bacterias.",
                                45.00,
                                35,
                                "Higiene",
                                "Cuidado Bucal",
                                "/imagenes/pasta_colgate.jpg"));

                lista.add(new Producto(
                                206,
                                "Enjuague Bucal Listerine Cool Mint",
                                "Enjuague bucal antiséptico para aliento fresco y prevención de placa.",
                                89.00,
                                20,
                                "Higiene",
                                "Cuidado Bucal",
                                "/imagenes/listerine_coolmint.jpg"));

                lista.add(new Producto(
                                207,
                                "Cepillo Dental Oral-B Pro-Salud",
                                "Cepillo de cerdas cruzadas con limpiador de lengua y mejillas.",
                                55.00,
                                30,
                                "Higiene",
                                "Cuidado Bucal",
                                "/imagenes/cepillo_oralb.jpg"));

                lista.add(new Producto(
                                208,
                                "Hilo Dental Colgate Total",
                                "Hilo dental encerado resistente al deshilachado de 50 metros.",
                                32.00,
                                40,
                                "Higiene",
                                "Cuidado Bucal",
                                "/imagenes/hilo_colgate.jpg"));

                // --- SUB-CATEGORÍA: CUIDADO CAPILAR ---
                lista.add(new Producto(
                                209,
                                "Shampoo Pantene Restauración",
                                "Shampoo con fórmula Pro-V que repara el daño extremo desde el primer uso.",
                                78.00,
                                25,
                                "Higiene",
                                "Cuidado Capilar",
                                "/imagenes/shampoo_pantene.jpg"));

                lista.add(new Producto(
                                210,
                                "Acondicionador Sedal Co-Creations",
                                "Acondicionador para cabello sedoso, brillante y fácil de desenredar.",
                                65.00,
                                20,
                                "Higiene",
                                "Cuidado Capilar",
                                "/imagenes/acondicionador_sedal.jpg"));

                lista.add(new Producto(
                                211,
                                "Head & Shoulders Limpieza Renovadora",
                                "Shampoo control caspa con sensación helada de frescura y limpieza.",
                                85.00,
                                22,
                                "Higiene",
                                "Cuidado Capilar",
                                "/imagenes/shampoo_headshoulders.jpg"));

                // --- SUB-CATEGORÍA: DESODORANTES ---
                lista.add(new Producto(
                                212,
                                "Desodorante Rexona Clinical",
                                "Antitranspirante en crema con 3X más protección contra el sudor.",
                                69.00,
                                28,
                                "Higiene",
                                "Desodorantes",
                                "/imagenes/rexona_clinical.jpg"));

                lista.add(new Producto(
                                213,
                                "Desodorante Axe Dark Temptation",
                                "Desodorante en aerosol con fragancia a chocolate y especias.",
                                58.00,
                                35,
                                "Higiene",
                                "Desodorantes",
                                "/imagenes/axe_dark_temptation.jpg"));

                lista.add(new Producto(
                                214,
                                "Desodorante Nivea Aclarado Natural",
                                "Roll-on con extractos de perla que aclara la piel de las axilas.",
                                48.00,
                                30,
                                "Higiene",
                                "Desodorantes",
                                "/imagenes/nivea_aclarado_natural.jpg"));

                return lista;
        }

        /**
         * Catálogo de productos de la Sección Moda (Diego / V3.0)
         */
        public List<Producto> obtenerModa() {
                List<Producto> lista = new ArrayList<>();

                // --- SUB-CATEGORÍA: ROPA CABALLERO ---
                lista.add(new Producto(
                                301,
                                "Playera Nike Dri-FIT",
                                "Playera deportiva transpirable para entrenamiento de alta intensidad.",
                                599.00,
                                25,
                                "Moda",
                                "Ropa Caballero",
                                "/imagenes/playera_nike_drifit.jpg"));

                lista.add(new Producto(
                                302,
                                "Jeans Levi's 501 Original",
                                "Pantalón de mezclilla de corte recto clásico duradero y cómodo.",
                                1299.00,
                                18,
                                "Moda",
                                "Ropa Caballero",
                                "/imagenes/jeans_levis_501.jpg"));

                lista.add(new Producto(
                                303,
                                "Camisa Casual Manga Larga",
                                "Camisa de algodón 100% estilo formal-casual para caballero.",
                                749.00,
                                15,
                                "Moda",
                                "Ropa Caballero",
                                "/imagenes/camisa_casual_caballero.jpg"));

                lista.add(new Producto(
                                304,
                                "Sudadera Adidas Essentials",
                                "Sudadera con capucha y felpa suave para clima frío.",
                                1099.00,
                                20,
                                "Moda",
                                "Ropa Caballero",
                                "/imagenes/sudadera_adidas.jpg"));

                // --- SUB-CATEGORÍA: ROPA DAMA ---
                lista.add(new Producto(
                                305,
                                "Vestido Casual de Verano",
                                "Vestido fresco de tela ligera con estampado floral moderno.",
                                649.00,
                                22,
                                "Moda",
                                "Ropa Dama",
                                "/imagenes/vestido_verano_dama.jpg"));

                lista.add(new Producto(
                                306,
                                "Blusa de Lino Manga Corta",
                                "Blusa elegante y fresca de lino natural para dama.",
                                499.00,
                                30,
                                "Moda",
                                "Ropa Dama",
                                "/imagenes/blusa_lino_dama.jpg"));

                lista.add(new Producto(
                                307,
                                "Pantalón Jogger Deportivo",
                                "Jogger cómodo de tiro alto con cintura elástica e imitación ajuste.",
                                579.00,
                                25,
                                "Moda",
                                "Ropa Dama",
                                "/imagenes/jogger_deportivo_dama.jpg"));

                lista.add(new Producto(
                                308,
                                "Abrigo Elegante de Lana",
                                "Chaqueta larga de lana con solapa ancha y botones frontales.",
                                1899.00,
                                10,
                                "Moda",
                                "Ropa Dama",
                                "/imagenes/abrigo_lana_dama.jpg"));

                // --- SUB-CATEGORÍA: CALZADO ---
                lista.add(new Producto(
                                309,
                                "Tenis Adidas Superstar",
                                "Tenis clásicos de piel con punta de concha distintiva.",
                                1799.00,
                                16,
                                "Moda",
                                "Calzado",
                                "/imagenes/tenis_adidas_superstar.jpg"));

                lista.add(new Producto(
                                310,
                                "Tenis Nike Air Force 1",
                                "Tenis de diseño urbano con amortiguación Air cómoda.",
                                2199.00,
                                12,
                                "Moda",
                                "Calzado",
                                "/imagenes/tenis_nike_airforce1.jpg"));

                lista.add(new Producto(
                                311,
                                "Botas de Piel Casual",
                                "Botines de cuero vacuno con suela antiderrapante.",
                                1499.00,
                                14,
                                "Moda",
                                "Calzado",
                                "/imagenes/botas_piel_casual.jpg"));

                // --- SUB-CATEGORÍA: ACCESORIOS ---
                lista.add(new Producto(
                                312,
                                "Chamarra de Mezclilla Unisex",
                                "Chamarra clásica de mezclilla azul con bolsas frontales.",
                                999.00,
                                20,
                                "Moda",
                                "Accesorios",
                                "/imagenes/chamarra_mezclilla.jpg"));

                lista.add(new Producto(
                                313,
                                "Gorra New Era NY 9FIFTY",
                                "Gorra bordada plana ajustable edición oficial New York.",
                                699.00,
                                35,
                                "Moda",
                                "Accesorios",
                                "/imagenes/gorra_newera_ny.jpg"));

                lista.add(new Producto(
                                314,
                                "Lentes de Sol Ray-Ban Aviator",
                                "Gafas de sol con armazón metálico dorado y micas con filtro UV.",
                                2499.00,
                                8,
                                "Moda",
                                "Accesorios",
                                "/imagenes/lentes_rayban_aviator.jpg"));

                return lista;
        }

        /**
         * Catálogo de productos de la Sección Belleza (Mariel / V4.0)
         */
        public List<Producto> obtenerBelleza() {
                List<Producto> lista = new ArrayList<>();

                // --- SUB-CATEGORÍA: MAQUILLAJE ---
                lista.add(new Producto(
                                401,
                                "Labial Mate Maybelline SuperStay",
                                "Tinta de labios líquida mate de larga duración 16 horas sin transferir.",
                                219.00,
                                30,
                                "Belleza",
                                "Maquillaje",
                                "/imagenes/labial_maybelline.jpg"));

                lista.add(new Producto(
                                402,
                                "Base L'Oréal True Match",
                                "Base de maquillaje líquida adaptable al tono exacto de piel con ácido hialurónico.",
                                329.00,
                                20,
                                "Belleza",
                                "Maquillaje",
                                "/imagenes/base_loreal_truematch.jpg"));

                lista.add(new Producto(
                                403,
                                "Paleta Sombras Urban Decay Naked",
                                "Paleta de 12 tonos neutros altamente pigmentados de acabado mate y satinado.",
                                1150.00,
                                12,
                                "Belleza",
                                "Maquillaje",
                                "/imagenes/paleta_urban_decay.jpg"));

                lista.add(new Producto(
                                404,
                                "Máscara Pestañas Lash Sensational",
                                "Rímel con cepillo en abanico para pestañas definidas con volumen desplegado.",
                                189.00,
                                35,
                                "Belleza",
                                "Maquillaje",
                                "/imagenes/mascara_lash_sensational.jpg"));

                // --- SUB-CATEGORÍA: PERFUMES ---
                lista.add(new Producto(
                                405,
                                "Perfume Carolina Herrera Good Girl",
                                "Eau de Parfum de 80ml con fragancia sensual de jazmín y cacao.",
                                2899.00,
                                8,
                                "Belleza",
                                "Perfumes",
                                "/imagenes/perfume_good_girl.jpg"));

                lista.add(new Producto(
                                406,
                                "Perfume Dior Sauvage Eau de Parfum",
                                "Fragancia masculina de 100ml con notas amaderadas y bergamota de Calabria.",
                                3299.00,
                                10,
                                "Belleza",
                                "Perfumes",
                                "/imagenes/perfume_dior_sauvage.jpg"));

                lista.add(new Producto(
                                407,
                                "Perfume Chanel No. 5 Parfum",
                                "Fragancia icónica clásica floral aldehídica de 50ml.",
                                3750.00,
                                5,
                                "Belleza",
                                "Perfumes",
                                "/imagenes/perfume_chanel_no5.jpg"));

                // --- SUB-CATEGORÍA: CUIDADO FACIAL ---
                lista.add(new Producto(
                                408,
                                "Sérum Facial Ácido Hialurónico",
                                "Sérum concentrado rellenador de líneas de expresión e hidratación profunda.",
                                349.00,
                                25,
                                "Belleza",
                                "Cuidado Facial",
                                "/imagenes/serum_acido_hialuronico.jpg"));

                lista.add(new Producto(
                                409,
                                "Crema Hidratante CeraVe Facial",
                                "Loción hidratante facial diaria con 3 ceramidas esenciales y niacinamida.",
                                289.00,
                                30,
                                "Belleza",
                                "Cuidado Facial",
                                "/imagenes/crema_cerave_facial.jpg"));

                lista.add(new Producto(
                                410,
                                "Agua Micelar Bioderma Sensibio",
                                "Solución micelar desmaquillante limpiadora e hidratante para piel sensible.",
                                399.00,
                                22,
                                "Belleza",
                                "Cuidado Facial",
                                "/imagenes/agua_micelar_bioderma.jpg"));

                // --- SUB-CATEGORÍA: TRATAMIENTOS ---
                lista.add(new Producto(
                                411,
                                "Mascarilla Olaplex No. 3 Perfector",
                                "Tratamiento capilar reparador de enlaces para cabello dañado.",
                                720.00,
                                18,
                                "Belleza",
                                "Tratamientos",
                                "/imagenes/olaplex_no3.jpg"));

                lista.add(new Producto(
                                412,
                                "Gel Exfoliante Neutrogena Hydro Boost",
                                "Exfoliante facial suave que remueve impurezas aumentando la hidratación.",
                                199.00,
                                28,
                                "Belleza",
                                "Tratamientos",
                                "/imagenes/neutrogena_hydroboost.jpg"));

                lista.add(new Producto(
                                413,
                                "Protector Solar Eucerin Oil Control",
                                "Gel-crema facial toque seco SPF 50+ de efecto matificante anti-brillo.",
                                489.00,
                                24,
                                "Belleza",
                                "Tratamientos",
                                "/imagenes/eucerin_oil_control.jpg"));

                lista.add(new Producto(
                                414,
                                "Exfoliante Corporal Tree Hut Shea",
                                "Exfoliante de azúcar de karité con manteca natural y aromas frutales.",
                                279.00,
                                20,
                                "Belleza",
                                "Tratamientos",
                                "/imagenes/tree_hut_exfoliante.jpg"));

                return lista;
        }

        /**
         * Catálogo de productos de la Sección Tecnología y Electrónica (V6.0)
         */
        public List<Producto> obtenerTecnologia() {
                List<Producto> lista = new ArrayList<>();

                // --- SUB-CATEGORÍA: LAPTOPS ---
                lista.add(new Producto(
                                501,
                                "Laptop Gamer ASUS ROG Strix G16",
                                "Intel Core i9 13980HX, RTX 4070, 16GB RAM, 1TB SSD, Pantalla 165Hz.",
                                34999.00,
                                8,
                                "Tecnología",
                                "Laptops",
                                "/imagenes/laptop_asus_rog.jpg"));

                lista.add(new Producto(
                                502,
                                "MacBook Air M2 Apple 13.6\"",
                                "Chip M2 de Apple, 8GB RAM Unificada, 256GB SSD, pantalla Liquid Retina.",
                                22999.00,
                                12,
                                "Tecnología",
                                "Laptops",
                                "/imagenes/macbook_air_m2.jpg"));

                lista.add(new Producto(
                                503,
                                "Laptop HP Pavilion 15",
                                "AMD Ryzen 7 7730U, 16GB RAM, 512GB SSD, Windows 11 Home.",
                                14499.00,
                                15,
                                "Tecnología",
                                "Laptops",
                                "/imagenes/laptop_hp_pavilion.jpg"));

                // --- SUB-CATEGORÍA: CELULARES ---
                lista.add(new Producto(
                                504,
                                "iPhone 15 Pro Max 256GB",
                                "Titanio con chip A17 Pro, cámara principal de 48MP, USB-C.",
                                28999.00,
                                10,
                                "Tecnología",
                                "Celulares",
                                "/imagenes/iphone_15_pro_max.jpg"));

                lista.add(new Producto(
                                505,
                                "Samsung Galaxy S24 Ultra",
                                "256GB, S-Pen integrado, cámara 200MP con Galaxy AI y Snapdragon 8 Gen 3.",
                                26999.00,
                                9,
                                "Tecnología",
                                "Celulares",
                                "/imagenes/samsung_galaxy_s24.jpg"));

                lista.add(new Producto(
                                506,
                                "Xiaomi Redmi Note 13 Pro 5G",
                                "256GB, 8GB RAM, cámara de 200MP con OIS, carga rápida 67W.",
                                6899.00,
                                20,
                                "Tecnología",
                                "Celulares",
                                "/imagenes/xiaomi_redmi_note13.jpg"));

                // --- SUB-CATEGORÍA: AUDIO ---
                lista.add(new Producto(
                                507,
                                "Audífonos Sony WH-1000XM5",
                                "Cancelación de ruido líder en la industria, 30h de batería, sonido Hi-Res.",
                                6999.00,
                                14,
                                "Tecnología",
                                "Audio",
                                "/imagenes/audifonos_sony_xm5.jpg"));

                lista.add(new Producto(
                                508,
                                "Apple AirPods Pro 2da Gen",
                                "Cancelación activa de ruido, Audio Espacial personalizado y estuche MagSafe USB-C.",
                                4999.00,
                                18,
                                "Tecnología",
                                "Audio",
                                "/imagenes/airpods_pro_2.jpg"));

                lista.add(new Producto(
                                509,
                                "Bocina Bluetooth JBL Charge 5",
                                "Sonido Pro potente, resistencia al agua y polvo IP67, 20 horas de reproducción.",
                                3299.00,
                                22,
                                "Tecnología",
                                "Audio",
                                "/imagenes/bocina_jbl_charge5.jpg"));

                // --- SUB-CATEGORÍA: CONSOLAS ---
                lista.add(new Producto(
                                510,
                                "Consola PlayStation 5 Slim 1TB",
                                "Edición estándar con lector de discos Blu-Ray 4K y control DualSense.",
                                10499.00,
                                11,
                                "Tecnología",
                                "Consolas",
                                "/imagenes/playstation_5_slim.jpg"));

                lista.add(new Producto(
                                511,
                                "Nintendo Switch OLED Edition",
                                "Pantalla OLED de 7 pulgadas, 64GB de almacenamiento y soporte ajustable.",
                                6499.00,
                                15,
                                "Tecnología",
                                "Consolas",
                                "/imagenes/nintendo_switch_oled.jpg"));

                lista.add(new Producto(
                                512,
                                "Control Inalámbrico Xbox Series X/S",
                                "Control ergonomico con agarre texturizado y conexión Bluetooth en color Robot White.",
                                1299.00,
                                25,
                                "Tecnología",
                                "Consolas",
                                "/imagenes/control_xbox_series.jpg"));

                lista.add(new Producto(
                                513,
                                "Monitor Gamer LG UltraGear 27\"",
                                "Pantalla IPS Full HD, 144Hz, 1ms MBR, compatible con AMD FreeSync Premium.",
                                4599.00,
                                13,
                                "Tecnología",
                                "Consolas",
                                "/imagenes/monitor_lg_ultragear.jpg"));

                lista.add(new Producto(
                                514,
                                "Tablet Apple iPad Air M1 64GB",
                                "Pantalla Liquid Retina de 10.9\", chip M1 de Apple y compatibilidad con Apple Pencil 2.",
                                12499.00,
                                10,
                                "Tecnología",
                                "Consolas",
                                "/imagenes/ipad_air_m1.jpg"));

                return lista;
        }

        /**
         * Obtiene la lista completa consolidada de todas las categorías (V6.0).
         */
        public List<Producto> obtenerTodosLosProductos() {
                List<Producto> todos = new ArrayList<>();
                todos.addAll(obtenerJuguetes());
                todos.addAll(obtenerHigiene());
                todos.addAll(obtenerModa());
                todos.addAll(obtenerBelleza());
                todos.addAll(obtenerTecnologia());
                return todos;
        }

        /**
         * Genera ofertas exclusivas de 24h con descuentos aleatorios (10% a 35%) 
         * seleccionando 10 productos del catálogo global basándose en la fecha del día.
         */
        public List<Producto> obtenerOfertasDiarias() {
                List<Producto> todos = obtenerTodosLosProductos();
                List<Producto> ofertas = new ArrayList<>();
                if (todos.isEmpty()) {
                        return ofertas;
                }

                // Semilla basada en la fecha actual (cambia automáticamente cada 24h)
                long semillaDia = java.time.LocalDate.now().toEpochDay();
                java.util.Random rand = new java.util.Random(semillaDia);

                java.util.Collections.shuffle(todos, rand);
                int cantidadOfertas = Math.min(10, todos.size());

                for (int i = 0; i < cantidadOfertas; i++) {
                        Producto original = todos.get(i);
                        // Descuento del 15% al 35%
                        int pctDescuento = 15 + rand.nextInt(21);
                        double precioConDescuento = Math.round(original.getPrecio() * (1.0 - pctDescuento / 100.0) * 100.0) / 100.0;

                        Producto enOferta = new Producto(
                                        original.getId(),
                                        original.getNombre() + " (" + pctDescuento + "% OFF)",
                                        "🔥 ¡OFERTA DE 24H! Antes $" + String.format("%.2f", original.getPrecio()) + ". " + original.getDescripcion(),
                                        precioConDescuento,
                                        original.getStock(),
                                        original.getCategoria(),
                                        original.getSubcategoria(),
                                        original.getRutaImagen());
                        ofertas.add(enOferta);
                }

                return ofertas;
        }

        /**
         * Obtiene los productos más vendidos / populares del catálogo.
         */
        public List<Producto> obtenerMasVendidos() {
                List<Producto> todos = obtenerTodosLosProductos();
                List<Producto> masVendidos = new ArrayList<>();
                // Selecciona una muestra representativa destacada
                int[] idsDestacados = {101, 102, 103, 201, 205, 209, 301, 309, 401, 405};
                for (int id : idsDestacados) {
                        for (Producto p : todos) {
                                if (p.getId() == id) {
                                        masVendidos.add(p);
                                        break;
                                }
                        }
                }
                return masVendidos;
        }

        /**
         * Obtiene las novedades recién llegadas al catálogo.
         */
        public List<Producto> obtenerNovedades() {
                List<Producto> todos = obtenerTodosLosProductos();
                List<Producto> novedades = new ArrayList<>();
                // Selecciona los últimos agregados de cada categoría
                int[] idsNovedades = {113, 114, 115, 212, 213, 214, 312, 313, 314, 412, 413, 414};
                for (int id : idsNovedades) {
                        for (Producto p : todos) {
                                if (p.getId() == id) {
                                        novedades.add(p);
                                        break;
                                }
                        }
                }
                return novedades;
        }

        /**
         * Busca productos en todo el catálogo que coincidan con la consulta ingresada.
         */
        public List<Producto> buscarProductos(String query) {
                List<Producto> resultados = new ArrayList<>();
                if (query == null || query.trim().isEmpty()) {
                        return resultados;
                }

                String q = query.trim().toLowerCase();
                for (Producto p : obtenerTodosLosProductos()) {
                        if (p.getNombre().toLowerCase().contains(q)
                                        || p.getDescripcion().toLowerCase().contains(q)
                                        || p.getCategoria().toLowerCase().contains(q)
                                        || p.getSubcategoria().toLowerCase().contains(q)) {
                                resultados.add(p);
                        }
                }
                return resultados;
        }
}

