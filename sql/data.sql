COPY "SwapCloset".categoria (id_categoria, nombre) FROM stdin;
1	Camisetas y Tops
2	Pantalones y Jeans
3	Chaquetas y Abrigos
4	Calzado
5	Accesorios
6	Camisetas y Tops
7	Pantalones y Jeans
8	Chaquetas y Abrigos
9	Calzado
10	Accesorios
11	Camisetas
12	Pantalones
13	Chaquetas y abrigos
14	Vestidos
15	Calzado
16	Accesorios
19	Ropa de invierno
20	Ropa de verano
18	Ropa deportiva y gimnasio
\.




COPY "SwapCloset".estilo (id_estilo, nombre) FROM stdin;
1	Casual
2	Vintage
3	Formal
4	Sportwear
5	Boho
6	Casual
7	Vintage
8	Formal
9	Sportwear
10	Boho
11	Casual
12	Vintage
13	Urbano / Streetwear
14	Elegante
15	Deportivo
16	Bohemio
\.




COPY "SwapCloset".perfil (id_perfil, nombre, apellido1, apellido2, email, ciudad, fecha_nacimiento, biografia, talla_camiseta, talla_pantalon, talla_zapatos) FROM stdin;
2	Carlos	Pérez	Gómez	demo2@example.com	Barcelona	1990-08-23	Buscando renovar mi armario de forma responsable.	L	42	43.0
3	Lucía	Martínez	Sánchez	demo3@example.com	Valencia	1998-11-05	Estudiante de diseño. Me encanta intercambiar ropa.	S	36	37.0
4	David	Fernández	Ruiz	demo4@example.com	Sevilla	1988-02-17	Coleccionista de zapatillas y chaquetas retro.	XL	44	44.5
6	Lucía	García	López	demo6@example.com	Sevilla	1995-03-14	Amante de la moda vintage y el reciclaje.	M	38	38.0
7	Carlos	Martínez	Ruiz	demo7@example.com	Madrid	1990-07-22	Me gusta el estilo urbano y las zapatillas.	L	42	42.0
8	Ana	Fernández	\N	demo8@example.com	Barcelona	1998-11-05	Estudiante de diseño de moda.	S	36	37.5
9	Javier	Sánchez	Gómez	demo9@example.com	Valencia	1987-01-30	Coleccionista de abrigos clásicos.	L	44	43.0
10	María	Rodríguez	Díaz	demo10@example.com	Sevilla	1993-09-18	Me encanta intercambiar ropa con amigas.	M	40	39.0
11	Pablo	Navarro	Torres	demo11@example.com	Málaga	2000-05-09	Skater y fan del streetwear.	XL	46	44.0
12	Elena	Romero	Vega	demo12@example.com	Granada	1996-12-27	Moda sostenible y segunda mano.	S	38	39.5
13	David	Jiménez	Castro	demo13@example.com	Bilbao	1992-04-02	Estilo casual y deportivo.	XL	48	45.0
1	Ana	García	López	demo1@example.com	Madrid	1995-04-12	Me encanta intercambiar ropa	M	38	39.0
\.




COPY "SwapCloset".usuario (id_usuario, id_perfil, username, contrasena, rol) FROM stdin;
1	1	anagarcia	DEMO_RESET	usuario
2	2	carlosp	DEMO_RESET	usuario
3	3	luciam_art	DEMO_RESET	usuario
4	4	david_admin	DEMO_RESET	admin
\.




COPY "SwapCloset".perfil_estilo (id_perfil, id_estilo) FROM stdin;
1	1
1	2
2	1
2	4
3	2
3	5
4	1
4	3
\.




COPY "SwapCloset".prenda (id_prenda, id_perfil, id_categoria, titulo, descripcion, marca, talla, estado, disponibilidad, permite_prestamo, permite_intercambio, fecha_publicacion) FROM stdin;
1	1	3	Chaqueta vaquera oversize	Chaqueta vaquera estilo 90s en perfecto estado.	Levi's	M	Usado - Como nuevo	t	t	t	2026-09-19 12:19:06.214175
2	1	1	Camiseta algodón orgánico	Camiseta básica blanca de manga corta.	Patagonia	M	Nuevo	t	f	t	2026-09-24 12:19:06.214175
4	3	4	Botines de cuero	Botines negros de piel con poco uso.	Dr. Martens	37	Usado - Como nuevo	f	t	t	2026-09-09 12:19:06.214175
5	4	4	Zapatillas Retro Running	Edición especial de coleccionista.	Nike	44.5	Nuevo	t	f	t	2026-09-27 12:19:06.214175
6	1	3	Chaqueta vaquera oversize	Chaqueta vaquera estilo 90s en perfecto estado.	Levi's	M	Usado - Como nuevo	t	t	t	2026-09-19 12:20:13.184028
7	1	1	Camiseta algodón orgánico	Camiseta básica blanca de manga corta.	Patagonia	M	Nuevo	t	f	t	2026-09-24 12:20:13.184028
8	2	2	Vaqueros Slim Fit	Pantalones tejanos azul oscuro.	Zara	42	Buen estado	t	t	f	2026-09-17 12:20:13.184028
9	3	4	Botines de cuero	Botines negros de piel con poco uso.	Dr. Martens	37	Usado - Como nuevo	f	t	t	2026-09-09 12:20:13.184028
10	4	4	Zapatillas Retro Running	Edición especial de coleccionista.	Nike	44.5	Nuevo	t	f	t	2026-09-27 12:20:13.184028
3	2	2	Vaqueros Slim Fit	Pantalones tejanos azul oscuro.	Zara	42	Buen estado	t	t	f	2026-09-17 12:19:06.214175
\.




COPY "SwapCloset".foto (id_foto, id_prenda, url, orden) FROM stdin;
1	1	https://example.com/fotos/chaqueta1_front.jpg	1
2	1	https://example.com/fotos/chaqueta1_back.jpg	2
3	2	https://example.com/fotos/camiseta_org.jpg	1
4	3	https://example.com/fotos/vaqueros1.jpg	1
5	4	https://example.com/fotos/botines_drmartens.jpg	1
6	5	https://example.com/fotos/nike_retro_1.jpg	1
7	5	https://example.com/fotos/nike_retro_2.jpg	2
8	1	https://example.com/fotos/chaqueta1_front.jpg	1
9	1	https://example.com/fotos/chaqueta1_back.jpg	2
10	2	https://example.com/fotos/camiseta_org.jpg	1
11	3	https://example.com/fotos/vaqueros1.jpg	1
12	4	https://example.com/fotos/botines_drmartens.jpg	1
13	5	https://example.com/fotos/nike_retro_1.jpg	1
14	5	https://example.com/fotos/nike_retro_2.jpg	2
31	1	56d2d3bb-d56b-4642-a055-b97b4c5c4872.png	5
32	6	3d6ecc1e-7813-431f-bc6c-87dfd5f733ad.png	1
\.




COPY "SwapCloset".solicitud (id_solicitud, id_solicitante, tipo_solicitud, estado, fecha_creacion, fecha_respuesta, fecha_inicio, fecha_fin) FROM stdin;
1	2	prestamo	aceptada	2026-09-21 12:19:06.222017	2026-09-22 12:19:06.222017	2026-10-01	2026-10-15
2	3	intercambio	pendiente	2026-09-28 12:19:06.222017	\N	\N	\N
3	1	prestamo	rechazada	2026-09-14 12:19:06.222017	2026-09-15 12:19:06.222017	2026-09-10	2026-09-20
4	2	prestamo	aceptada	2026-09-21 12:20:13.191252	2026-09-22 12:20:13.191252	2026-10-01	2026-10-15
5	3	intercambio	pendiente	2026-09-28 12:20:13.191252	\N	\N	\N
6	1	prestamo	rechazada	2026-09-14 12:20:13.191252	2026-09-15 12:20:13.191252	2026-09-10	2026-09-20
14	1	prestamo	finalizada	2026-11-29 17:15:59.444731	2026-11-29 17:29:33.247923	2026-11-30	2026-12-10
\.




COPY "SwapCloset".solicitud_prenda (id_solicitud, id_prenda) FROM stdin;
1	1
2	5
3	3
14	3
\.




COPY "SwapCloset".mensaje (id_mensaje, id_emisor, id_receptor, contenido, fecha_envio, hora_envio, id_solicitud) FROM stdin;
1	2	1	¡Hola Ana! ¿Sigue disponible la chaqueta vaquera?	2026-09-21	10:30:00	\N
2	1	2	Hola Carlos, sí, totalmente disponible. ¿Te interesa un préstamo?	2026-09-21	11:15:00	\N
3	2	1	¡Genial! Ya te he enviado la solicitud por la plataforma.	2026-09-21	11:20:00	\N
4	3	4	Hola David, ¿te interesaría cambiar tus Nike por alguna prenda de mi perfil?	2026-09-28	18:45:00	\N
5	2	1	¡Hola Ana! ¿Sigue disponible la chaqueta vaquera?	2026-09-21	10:30:00	\N
6	1	2	Hola Carlos, sí, totalmente disponible. ¿Te interesa un préstamo?	2026-09-21	11:15:00	\N
7	2	1	¡Genial! Ya te he enviado la solicitud por la plataforma.	2026-09-21	11:20:00	\N
8	3	4	Hola David, ¿te interesaría cambiar tus Nike por alguna prenda de mi perfil?	2026-09-28	18:45:00	\N
\.




COPY "SwapCloset".valoracion (id_valoracion, id_autor, id_valorado, puntuacion, comentario, fecha, id_solicitud) FROM stdin;
1	2	1	5	Ana fue muy amable y la chaqueta estaba en perfectas condiciones. Repetiré.	2026-09-26 12:19:06.229587	\N
2	1	2	5	Carlos devolvió la prenda a tiempo y súper bien cuidada. Usuario 100% recomendable.	2026-09-27 12:19:06.229587	\N
3	2	1	5	Ana fue muy amable y la chaqueta estaba en perfectas condiciones. Repetiré.	2026-09-26 12:20:15.674325	\N
4	1	2	5	Carlos devolvió la prenda a tiempo y súper bien cuidada. Usuario 100% recomendable.	2026-09-27 12:20:15.674325	\N
12	1	2	5	Muy buena experiencia con el prestamo.	2026-11-29 17:30:14.517678	14
\.




COPY "SwapCloset".notificacion (id_notificacion, id_perfil, tipo, mensaje, leida, fecha, id_recurso) FROM stdin;
1	1	solicitud_nueva	Carlos te ha enviado una solicitud de préstamo para "Chaqueta vaquera oversize".	t	2026-09-21 12:19:06.232078	\N
2	4	solicitud_nueva	Lucía te ha enviado una solicitud de intercambio para "Zapatillas Retro Running".	f	2026-09-28 12:19:06.232078	\N
3	2	solicitud_aceptada	Ana ha aceptado tu solicitud de préstamo.	t	2026-09-22 12:19:06.232078	\N
4	1	solicitud_nueva	Carlos te ha enviado una solicitud de préstamo para "Chaqueta vaquera oversize".	t	2026-09-21 12:20:15.676055	\N
5	4	solicitud_nueva	Lucía te ha enviado una solicitud de intercambio para "Zapatillas Retro Running".	f	2026-09-28 12:20:15.676055	\N
6	2	solicitud_aceptada	Ana ha aceptado tu solicitud de préstamo.	t	2026-09-22 12:20:15.676055	\N
7	1	solicitud_recibida	Carlos ha solicitado el préstamo de tu vestido floral.	t	2026-09-05 10:01:00	\N
8	2	solicitud_aceptada	Lucía ha aceptado tu solicitud de préstamo.	t	2026-09-06 09:31:00	\N
9	2	solicitud_rechazada	Tu solicitud de préstamo de zapatillas ha sido rechazada.	f	2026-09-09 08:16:00	\N
10	1	solicitud_recibida	María ha propuesto un intercambio por tu chaqueta vaquera.	f	2026-09-20 15:21:00	\N
11	4	solicitud_recibida	Elena ha solicitado el préstamo de tu abrigo de lana.	f	2026-09-27 09:11:00	\N
12	7	mensaje_nuevo	Tienes un mensaje nuevo de David.	t	2026-09-23 12:51:00	\N
13	8	solicitud_aceptada	Elena ha aceptado tu solicitud de préstamo de botines.	t	2026-09-23 12:46:00	\N
14	3	valoracion_nueva	David te ha valorado con 5 estrellas.	t	2026-08-09 12:01:00	\N
15	2	valoracion_nueva	Javier te ha valorado con 4 estrellas.	f	2026-09-05 17:46:00	\N
16	6	sistema	¡Bienvenido a la plataforma! Sube tu primera prenda.	f	2026-08-20 09:00:00	\N
\.



SELECT pg_catalog.setval('"SwapCloset".categoria_id_categoria_seq', 20, true);


SELECT pg_catalog.setval('"SwapCloset".estilo_id_estilo_seq', 16, true);


SELECT pg_catalog.setval('"SwapCloset".foto_id_foto_seq', 32, true);


SELECT pg_catalog.setval('"SwapCloset".mensaje_id_mensaje_seq', 18, true);


SELECT pg_catalog.setval('"SwapCloset".notificacion_id_notificacion_seq', 16, true);


SELECT pg_catalog.setval('"SwapCloset".perfil_id_perfil_seq', 13, true);


SELECT pg_catalog.setval('"SwapCloset".prenda_id_prenda_seq', 22, true);


SELECT pg_catalog.setval('"SwapCloset".solicitud_id_solicitud_seq', 14, true);


SELECT pg_catalog.setval('"SwapCloset".usuario_id_usuario_seq', 6, true);


SELECT pg_catalog.setval('"SwapCloset".valoracion_id_valoracion_seq', 12, true);


UPDATE "SwapCloset".usuario SET contrasena = public.crypt('DemoSwap2026!', public.gen_salt('bf', 10));

-- Cuenta de demostracion utilizada en Postman.
UPDATE "SwapCloset".usuario SET contrasena = public.crypt('SwapCloset2026!', public.gen_salt('bf', 10)) WHERE username = 'anagarcia';
