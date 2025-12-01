--
-- PostgreSQL database dump
--

-- Dumped from database version 17.5
-- Dumped by pg_dump version 17.5

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: archivo; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.archivo (
    id bigint NOT NULL,
    historial_id bigint,
    nombre character varying(255),
    tipo character varying(255),
    url character varying(255)
);


ALTER TABLE public.archivo OWNER TO postgres;

--
-- Name: archivo_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.archivo_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.archivo_sequence OWNER TO postgres;

--
-- Name: area; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.area (
    id bigint NOT NULL,
    nombre character varying(255)
);


ALTER TABLE public.area OWNER TO postgres;

--
-- Name: area_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.area_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.area_sequence OWNER TO postgres;

--
-- Name: cita; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.cita (
    id bigint NOT NULL,
    fecha date,
    hora time(6) without time zone,
    area_id bigint,
    usuario_id bigint,
    paciente_id bigint NOT NULL,
    historial_id bigint,
    tratamiento_id bigint
);


ALTER TABLE public.cita OWNER TO postgres;

--
-- Name: cita_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.cita_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.cita_sequence OWNER TO postgres;

--
-- Name: especialidad_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.especialidad_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.especialidad_sequence OWNER TO postgres;

--
-- Name: grupo_sanguineo; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.grupo_sanguineo (
    id bigint NOT NULL,
    tipo character varying(255)
);


ALTER TABLE public.grupo_sanguineo OWNER TO postgres;

--
-- Name: gsanguineo_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.gsanguineo_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.gsanguineo_sequence OWNER TO postgres;

--
-- Name: historial; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.historial (
    id bigint NOT NULL,
    descripcion character varying(255),
    fecha date,
    area_id bigint,
    paciente_id bigint,
    usuario_id bigint,
    prescripcion character varying(255),
    tratamiento_id bigint
);


ALTER TABLE public.historial OWNER TO postgres;

--
-- Name: historial_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.historial_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.historial_sequence OWNER TO postgres;

--
-- Name: paciente; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.paciente (
    id bigint NOT NULL,
    alergias character varying(255),
    correo character varying(255),
    direccion character varying(255),
    dni character varying(255),
    fecha_nacimiento date,
    telefono character varying(255),
    grupo_sanguineo_id bigint,
    apellidos character varying(255),
    nombres character varying(255),
    activo boolean DEFAULT true
);


ALTER TABLE public.paciente OWNER TO postgres;

--
-- Name: paciente_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.paciente_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.paciente_sequence OWNER TO postgres;

--
-- Name: rol; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.rol (
    id bigint NOT NULL,
    tipo character varying(255)
);


ALTER TABLE public.rol OWNER TO postgres;

--
-- Name: rol_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.rol_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.rol_sequence OWNER TO postgres;

--
-- Name: tratamiento; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.tratamiento (
    id bigint NOT NULL,
    nombre character varying(255),
    precio numeric(38,2),
    area_id bigint,
    paciente_id bigint
);


ALTER TABLE public.tratamiento OWNER TO postgres;

--
-- Name: tratamiento_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.tratamiento_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.tratamiento_sequence OWNER TO postgres;

--
-- Name: usuario; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.usuario (
    id bigint NOT NULL,
    apellidos character varying(255),
    contrasena character varying(255),
    nombres character varying(255),
    telefono character varying(255),
    usuario character varying(255),
    rol_id bigint
);


ALTER TABLE public.usuario OWNER TO postgres;

--
-- Name: usuario_sequence; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.usuario_sequence
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.usuario_sequence OWNER TO postgres;

--
-- Data for Name: archivo; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.archivo (id, historial_id, nombre, tipo, url) FROM stdin;
2	2	img1.png	image/png	/uploads/e97333bc-3e32-4981-b90f-01ebad8968f4_img1.png
3	2	img2.png	image/png	/uploads/cddcea1c-bb08-4945-8fd0-768c2c8db851_img2.png
4	3	img3.png	image/png	/uploads/5afbe4ff-f0ca-409b-a1e6-ed09b4601f18_img3.png
5	4	img3.png	image/png	/uploads/ca7907b1-05d6-4362-9c45-e8438065b403_img3.png
7	8	Captura de pantalla 2025-06-01 222222.png	image/png	C:\\Users\\Asus\\archivos_clinica\\d58bc570-7b5a-4a6b-b007-69b2aa411204_Captura de pantalla 2025-06-01 222222.png
8	9	img2.png	image/png	C:\\Users\\Asus\\archivos_clinica\\a5f359af-5e55-4a33-9107-ca437e99b2a2_img2.png
9	10	img2.png	image/png	C:\\Users\\Asus\\archivos_clinica\\7e6a4b73-4d66-42d8-930c-a76246ca8a3e_img2.png
10	11	img3.png	image/png	C:\\Users\\Asus\\archivos_clinica\\d673b0ab-a775-4840-b719-0df8ddec4397_img3.png
11	12	img2.png	image/png	C:\\Users\\Asus\\archivos_clinica\\6bfc9321-7100-4b7a-8a51-75d75cbb12a0_img2.png
\.


--
-- Data for Name: area; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.area (id, nombre) FROM stdin;
1	Ortodoncia
2	Cirugía Oral
3	Endodoncia
4	Estética Dental
\.


--
-- Data for Name: cita; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.cita (id, fecha, hora, area_id, usuario_id, paciente_id, historial_id, tratamiento_id) FROM stdin;
9	2025-10-27	08:00:00	2	10	8	\N	4
8	2025-10-28	12:00:00	2	10	7	\N	4
7	2025-10-28	11:00:00	1	4	3	\N	2
13	2025-10-29	08:00:00	4	10	11	\N	5
14	2025-10-29	12:00:00	1	4	13	\N	3
15	2025-10-29	10:00:00	3	13	16	\N	6
16	2025-10-30	17:00:00	1	13	17	\N	1
17	2025-10-30	16:00:00	4	10	10	\N	5
18	2025-10-29	09:00:00	3	4	15	\N	2
19	2025-10-31	11:00:00	3	13	9	\N	6
12	2025-10-31	09:00:00	2	13	6	\N	4
11	2025-11-01	09:00:00	3	10	10	\N	6
10	2025-11-01	16:00:00	2	13	3	\N	4
20	2025-10-27	16:00:00	2	4	4	\N	4
\.


--
-- Data for Name: grupo_sanguineo; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.grupo_sanguineo (id, tipo) FROM stdin;
1	A+
2	A-
3	B+
4	B-
5	AB+
6	AB-
7	O+
8	O-
\.


--
-- Data for Name: historial; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.historial (id, descripcion, fecha, area_id, paciente_id, usuario_id, prescripcion, tratamiento_id) FROM stdin;
3	dos muelas 	2025-06-27	\N	\N	\N	tomar agua	\N
4	extracción molar inferior	2025-06-27	2	3	4	descanso 3 dias	4
2	reajustes	2025-06-27	1	4	4	paracetamol diario	1
9	Inserción	2025-07-13	4	3	10	Descanso por 2 días	5
10	Extracción del molar inferior 	2025-07-15	2	3	13	Tomar paracetamol cada 8 horas con descanso de 2 días 	4
11	Cambio de ligas 	2025-07-15	1	10	13	descanso de 2 dias 	2
12	molar superior	2025-07-15	3	15	4	descanso 2 dias	6
8	Extracción del molar superior	2025-10-20	2	10	13	paracetamol cada 8 horas	4
\.


--
-- Data for Name: paciente; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.paciente (id, alergias, correo, direccion, dni, fecha_nacimiento, telefono, grupo_sanguineo_id, apellidos, nombres, activo) FROM stdin;
10	Latex	marcos@gmail.com	Jr. Progreso	78965453	2000-06-28	986521473	3	Martínez Rojas	Marcos	t
18	amoxicilina	jose@gmail.com	Jr. real	98756423	2000-08-23	987456123	1	Lopez Urco	Jose Miguel	f
11	Penicilina	lucia@gmail.com	Av. Brasil 1254, Jesús María	74012345	1992-03-15	987654321	8	Gonzales Rios	Lucia 	t
12	Ninguna	luis@gmail.com	Jr. Cusco 324, Cercado de Lima 	70893456	1987-06-23	956321478	7	Ramirez Paredes	Luis 	t
13	Látex	karla@gmail.com	Av. San Martín 202, San Miguel	73256789	1995-04-12	941258963	6	Torres Salas	Karla	t
14	 Ibuprofeno	jose@gmail.com	 Calle Las Magnolias 87, Surco	72456987	1990-09-10	921478563	5	Castañeda Leon	Jose	t
15	Mariscos	ana@gmail.com	Av. Los Próceres 333, San Juan de Lurigancho	71987456	1985-02-19	964789321	4	Vargas Soto	Ana 	t
16	Ninguna	bruno@gmail.com	Av. Grau 205, Barranco	73564892	1993-07-21	999231456	3	Herrera Nuñez	Bruno	t
17	Antiinflamatorios	tatiana@gmail.com	Av. Túpac Amaru 654, Comas	73001245	1984-08-16	924581236	2	Oré Ruiz	Tatiana 	t
4	Gluten, Polvo	kiara@gmail.com	Jr. Primavera	75846923	2005-06-14	987564123	5	Rios Tamayo	Kiara	t
6	Latex	David@gmail.com	Jr. San Isidro	78459632	2000-03-15	985674123	7	Torres Obregón	David	t
9	Polvo	manuel@gmail.com	Av. Progreso	75623148	2015-07-10	985632147	6	Rosas Flores	Manuel	t
7	Moho, Sol	Deyci@gmail.com	Av. Cantuta	74123568	2002-05-20	963258741	3	Amaru Carranza	Deyci	t
8	Pescado, Mariscos	Carlos@gmail.com	Av. Lima	78965231	1999-03-30	986521473	5	Rosas Meza	Carlos 	t
3	Polvo, Caspa	Joel@gmail.com	Jr. real	70356252	2002-06-10	987456213	2	Rivera Zeballos	Joel	t
5	Mariscos, Latex	cristian@gmail.com	Av. Progreso y castilla	78541236	2000-06-25	987546321	5	Sánchez Delgado	Cristian	t
\.


--
-- Data for Name: rol; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.rol (id, tipo) FROM stdin;
1	Asistente
2	Odontólogo
3	Administrador
\.


--
-- Data for Name: tratamiento; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.tratamiento (id, nombre, precio, area_id, paciente_id) FROM stdin;
1	Brackets Metálicos	1200.00	1	\N
2	Brackets Cerámicos	1800.00	1	\N
6	Endodoncia Unirradicular	280.00	3	\N
4	Extracción Simple	80.00	2	\N
5	Implante Dental	1500.00	2	\N
3	Invisalign	8500.00	1	\N
\.


--
-- Data for Name: usuario; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.usuario (id, apellidos, contrasena, nombres, telefono, usuario, rol_id) FROM stdin;
8	Del Valle	654321	Juan	985476321	juan	3
10	Porras	987654	Joselin 	985476321	joselin	2
4	Casas	123456	Roberto	986647123	roberto	2
9	Manrique	985623	Valery	985647123	valery	1
13	Perez	987654	Maria	986521480	maria	2
\.


--
-- Name: archivo_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.archivo_sequence', 11, true);


--
-- Name: area_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.area_sequence', 5, true);


--
-- Name: cita_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.cita_sequence', 20, true);


--
-- Name: especialidad_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.especialidad_sequence', 1, false);


--
-- Name: gsanguineo_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.gsanguineo_sequence', 8, true);


--
-- Name: historial_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.historial_sequence', 12, true);


--
-- Name: paciente_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.paciente_sequence', 18, true);


--
-- Name: rol_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.rol_sequence', 3, true);


--
-- Name: tratamiento_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.tratamiento_sequence', 8, true);


--
-- Name: usuario_sequence; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.usuario_sequence', 14, true);


--
-- Name: archivo archivo_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.archivo
    ADD CONSTRAINT archivo_pkey PRIMARY KEY (id);


--
-- Name: area area_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.area
    ADD CONSTRAINT area_pkey PRIMARY KEY (id);


--
-- Name: cita cita_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT cita_pkey PRIMARY KEY (id);


--
-- Name: grupo_sanguineo grupo_sanguineo_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.grupo_sanguineo
    ADD CONSTRAINT grupo_sanguineo_pkey PRIMARY KEY (id);


--
-- Name: historial historial_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.historial
    ADD CONSTRAINT historial_pkey PRIMARY KEY (id);


--
-- Name: paciente paciente_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.paciente
    ADD CONSTRAINT paciente_pkey PRIMARY KEY (id);


--
-- Name: rol rol_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.rol
    ADD CONSTRAINT rol_pkey PRIMARY KEY (id);


--
-- Name: tratamiento tratamiento_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tratamiento
    ADD CONSTRAINT tratamiento_pkey PRIMARY KEY (id);


--
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (id);


--
-- Name: historial fk12tm2ip4toa2vxmdyl098xqdr; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.historial
    ADD CONSTRAINT fk12tm2ip4toa2vxmdyl098xqdr FOREIGN KEY (tratamiento_id) REFERENCES public.tratamiento(id);


--
-- Name: tratamiento fk5e0j1r188si2eolniha1rd8le; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tratamiento
    ADD CONSTRAINT fk5e0j1r188si2eolniha1rd8le FOREIGN KEY (area_id) REFERENCES public.area(id);


--
-- Name: historial fk6lgbujmowd55i9la6bwk45y3w; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.historial
    ADD CONSTRAINT fk6lgbujmowd55i9la6bwk45y3w FOREIGN KEY (area_id) REFERENCES public.area(id);


--
-- Name: archivo fk6xiduvvh0m6y8dyi3p887idtl; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.archivo
    ADD CONSTRAINT fk6xiduvvh0m6y8dyi3p887idtl FOREIGN KEY (historial_id) REFERENCES public.historial(id);


--
-- Name: cita fk9pvj7yr4ptv7xqvb98arnov2y; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT fk9pvj7yr4ptv7xqvb98arnov2y FOREIGN KEY (historial_id) REFERENCES public.historial(id);


--
-- Name: cita fkb3l8n6flyfg5uxsvimq1idnt8; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT fkb3l8n6flyfg5uxsvimq1idnt8 FOREIGN KEY (usuario_id) REFERENCES public.usuario(id);


--
-- Name: historial fkd2h8ntjxag3h26th5yy4is9h9; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.historial
    ADD CONSTRAINT fkd2h8ntjxag3h26th5yy4is9h9 FOREIGN KEY (paciente_id) REFERENCES public.paciente(id);


--
-- Name: cita fkdbtp2mwrvqktqu8954d3xaddv; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT fkdbtp2mwrvqktqu8954d3xaddv FOREIGN KEY (paciente_id) REFERENCES public.paciente(id);


--
-- Name: cita fkeb00nyeb7l8v2hb40w7d1d0u6; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT fkeb00nyeb7l8v2hb40w7d1d0u6 FOREIGN KEY (tratamiento_id) REFERENCES public.tratamiento(id);


--
-- Name: cita fkibcvtl09l3bqtrurfxb5vs7hm; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cita
    ADD CONSTRAINT fkibcvtl09l3bqtrurfxb5vs7hm FOREIGN KEY (area_id) REFERENCES public.area(id);


--
-- Name: paciente fkkb2h4osggwso3emr3r2nrhmco; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.paciente
    ADD CONSTRAINT fkkb2h4osggwso3emr3r2nrhmco FOREIGN KEY (grupo_sanguineo_id) REFERENCES public.grupo_sanguineo(id);


--
-- Name: historial fklokcpcj85w8sm6ye61wq2w2vn; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.historial
    ADD CONSTRAINT fklokcpcj85w8sm6ye61wq2w2vn FOREIGN KEY (usuario_id) REFERENCES public.usuario(id);


--
-- Name: tratamiento fkqpxfgoyjvx22q61lu8buddhqa; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tratamiento
    ADD CONSTRAINT fkqpxfgoyjvx22q61lu8buddhqa FOREIGN KEY (paciente_id) REFERENCES public.paciente(id);


--
-- Name: usuario fkshkwj12wg6vkm6iuwhvcfpct8; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT fkshkwj12wg6vkm6iuwhvcfpct8 FOREIGN KEY (rol_id) REFERENCES public.rol(id);


--
-- PostgreSQL database dump complete
--

