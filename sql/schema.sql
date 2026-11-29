--
-- PostgreSQL database dump
--


-- Dumped from database version 17.11
-- Dumped by pg_dump version 17.11

-- Started on 2026-11-29 19:16:26

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- TOC entry 7 (class 2615 OID 16585)
-- Name: SwapCloset; Type: SCHEMA; Schema: -; Owner: postgres
--

CREATE SCHEMA "SwapCloset";


ALTER SCHEMA "SwapCloset" OWNER TO postgres;

--
-- TOC entry 2 (class 3079 OID 16779)
-- Name: pgcrypto; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS pgcrypto WITH SCHEMA public;


--
-- TOC entry 5074 (class 0 OID 0)
-- Dependencies: 2
-- Name: EXTENSION pgcrypto; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION pgcrypto IS 'cryptographic functions';


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 219 (class 1259 OID 16586)
-- Name: categoria; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".categoria (
    id_categoria integer NOT NULL,
    nombre character varying(100) NOT NULL
);


ALTER TABLE "SwapCloset".categoria OWNER TO postgres;

--
-- TOC entry 220 (class 1259 OID 16589)
-- Name: categoria_id_categoria_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".categoria_id_categoria_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".categoria_id_categoria_seq OWNER TO postgres;

--
-- TOC entry 5075 (class 0 OID 0)
-- Dependencies: 220
-- Name: categoria_id_categoria_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".categoria_id_categoria_seq OWNED BY "SwapCloset".categoria.id_categoria;


--
-- TOC entry 221 (class 1259 OID 16590)
-- Name: estilo; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".estilo (
    id_estilo integer NOT NULL,
    nombre character varying(100) NOT NULL
);


ALTER TABLE "SwapCloset".estilo OWNER TO postgres;

--
-- TOC entry 222 (class 1259 OID 16593)
-- Name: estilo_id_estilo_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".estilo_id_estilo_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".estilo_id_estilo_seq OWNER TO postgres;

--
-- TOC entry 5076 (class 0 OID 0)
-- Dependencies: 222
-- Name: estilo_id_estilo_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".estilo_id_estilo_seq OWNED BY "SwapCloset".estilo.id_estilo;


--
-- TOC entry 223 (class 1259 OID 16594)
-- Name: foto; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".foto (
    id_foto integer NOT NULL,
    id_prenda integer NOT NULL,
    url text NOT NULL,
    orden integer
);


ALTER TABLE "SwapCloset".foto OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 16599)
-- Name: foto_id_foto_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".foto_id_foto_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".foto_id_foto_seq OWNER TO postgres;

--
-- TOC entry 5077 (class 0 OID 0)
-- Dependencies: 224
-- Name: foto_id_foto_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".foto_id_foto_seq OWNED BY "SwapCloset".foto.id_foto;


--
-- TOC entry 225 (class 1259 OID 16600)
-- Name: mensaje; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".mensaje (
    id_mensaje integer NOT NULL,
    id_emisor integer NOT NULL,
    id_receptor integer NOT NULL,
    contenido text NOT NULL,
    fecha_envio date DEFAULT CURRENT_DATE,
    hora_envio time without time zone DEFAULT CURRENT_TIME,
    id_solicitud integer
);


ALTER TABLE "SwapCloset".mensaje OWNER TO postgres;

--
-- TOC entry 226 (class 1259 OID 16607)
-- Name: mensaje_id_mensaje_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".mensaje_id_mensaje_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".mensaje_id_mensaje_seq OWNER TO postgres;

--
-- TOC entry 5078 (class 0 OID 0)
-- Dependencies: 226
-- Name: mensaje_id_mensaje_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".mensaje_id_mensaje_seq OWNED BY "SwapCloset".mensaje.id_mensaje;


--
-- TOC entry 227 (class 1259 OID 16608)
-- Name: notificacion; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".notificacion (
    id_notificacion integer NOT NULL,
    id_perfil integer NOT NULL,
    tipo character varying(50),
    mensaje text,
    leida boolean DEFAULT false,
    fecha timestamp without time zone DEFAULT now(),
    id_recurso integer
);


ALTER TABLE "SwapCloset".notificacion OWNER TO postgres;

--
-- TOC entry 228 (class 1259 OID 16615)
-- Name: notificacion_id_notificacion_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".notificacion_id_notificacion_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".notificacion_id_notificacion_seq OWNER TO postgres;

--
-- TOC entry 5079 (class 0 OID 0)
-- Dependencies: 228
-- Name: notificacion_id_notificacion_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".notificacion_id_notificacion_seq OWNED BY "SwapCloset".notificacion.id_notificacion;


--
-- TOC entry 229 (class 1259 OID 16616)
-- Name: perfil; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".perfil (
    id_perfil integer NOT NULL,
    nombre character varying(100) NOT NULL,
    apellido1 character varying(100) NOT NULL,
    apellido2 character varying(100),
    email character varying(255) NOT NULL,
    ciudad character varying(100),
    fecha_nacimiento date,
    biografia text,
    talla_camiseta character varying(10),
    talla_pantalon character varying(10),
    talla_zapatos numeric(4,1)
);


ALTER TABLE "SwapCloset".perfil OWNER TO postgres;

--
-- TOC entry 230 (class 1259 OID 16621)
-- Name: perfil_estilo; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".perfil_estilo (
    id_perfil integer NOT NULL,
    id_estilo integer NOT NULL
);


ALTER TABLE "SwapCloset".perfil_estilo OWNER TO postgres;

--
-- TOC entry 231 (class 1259 OID 16624)
-- Name: perfil_id_perfil_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".perfil_id_perfil_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".perfil_id_perfil_seq OWNER TO postgres;

--
-- TOC entry 5080 (class 0 OID 0)
-- Dependencies: 231
-- Name: perfil_id_perfil_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".perfil_id_perfil_seq OWNED BY "SwapCloset".perfil.id_perfil;


--
-- TOC entry 232 (class 1259 OID 16625)
-- Name: prenda; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".prenda (
    id_prenda integer NOT NULL,
    id_perfil integer NOT NULL,
    id_categoria integer NOT NULL,
    titulo character varying(150) NOT NULL,
    descripcion text,
    marca character varying(100),
    talla character varying(10),
    estado character varying(20),
    disponibilidad boolean DEFAULT true,
    permite_prestamo boolean DEFAULT false,
    permite_intercambio boolean DEFAULT false,
    fecha_publicacion timestamp without time zone DEFAULT now()
);


ALTER TABLE "SwapCloset".prenda OWNER TO postgres;

--
-- TOC entry 233 (class 1259 OID 16634)
-- Name: prenda_id_prenda_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".prenda_id_prenda_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".prenda_id_prenda_seq OWNER TO postgres;

--
-- TOC entry 5081 (class 0 OID 0)
-- Dependencies: 233
-- Name: prenda_id_prenda_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".prenda_id_prenda_seq OWNED BY "SwapCloset".prenda.id_prenda;


--
-- TOC entry 234 (class 1259 OID 16635)
-- Name: solicitud; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".solicitud (
    id_solicitud integer NOT NULL,
    id_solicitante integer NOT NULL,
    tipo_solicitud character varying(20) NOT NULL,
    estado character varying(20) DEFAULT 'pendiente'::character varying,
    fecha_creacion timestamp without time zone DEFAULT now(),
    fecha_respuesta timestamp without time zone,
    fecha_inicio date,
    fecha_fin date
);


ALTER TABLE "SwapCloset".solicitud OWNER TO postgres;

--
-- TOC entry 235 (class 1259 OID 16640)
-- Name: solicitud_id_solicitud_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".solicitud_id_solicitud_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".solicitud_id_solicitud_seq OWNER TO postgres;

--
-- TOC entry 5082 (class 0 OID 0)
-- Dependencies: 235
-- Name: solicitud_id_solicitud_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".solicitud_id_solicitud_seq OWNED BY "SwapCloset".solicitud.id_solicitud;


--
-- TOC entry 236 (class 1259 OID 16641)
-- Name: solicitud_prenda; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".solicitud_prenda (
    id_solicitud integer NOT NULL,
    id_prenda integer NOT NULL
);


ALTER TABLE "SwapCloset".solicitud_prenda OWNER TO postgres;

--
-- TOC entry 237 (class 1259 OID 16644)
-- Name: usuario; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".usuario (
    id_usuario integer NOT NULL,
    id_perfil integer NOT NULL,
    username character varying(50) NOT NULL,
    contrasena character varying(255) NOT NULL,
    rol character varying(30) DEFAULT 'usuario'::character varying NOT NULL
);


ALTER TABLE "SwapCloset".usuario OWNER TO postgres;

--
-- TOC entry 238 (class 1259 OID 16648)
-- Name: usuario_id_usuario_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".usuario_id_usuario_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".usuario_id_usuario_seq OWNER TO postgres;

--
-- TOC entry 5083 (class 0 OID 0)
-- Dependencies: 238
-- Name: usuario_id_usuario_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".usuario_id_usuario_seq OWNED BY "SwapCloset".usuario.id_usuario;


--
-- TOC entry 239 (class 1259 OID 16649)
-- Name: valoracion; Type: TABLE; Schema: SwapCloset; Owner: postgres
--

CREATE TABLE "SwapCloset".valoracion (
    id_valoracion integer NOT NULL,
    id_autor integer NOT NULL,
    id_valorado integer NOT NULL,
    puntuacion integer NOT NULL,
    comentario text,
    fecha timestamp without time zone DEFAULT now(),
    id_solicitud integer
);


ALTER TABLE "SwapCloset".valoracion OWNER TO postgres;

--
-- TOC entry 240 (class 1259 OID 16655)
-- Name: valoracion_id_valoracion_seq; Type: SEQUENCE; Schema: SwapCloset; Owner: postgres
--

CREATE SEQUENCE "SwapCloset".valoracion_id_valoracion_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE "SwapCloset".valoracion_id_valoracion_seq OWNER TO postgres;

--
-- TOC entry 5084 (class 0 OID 0)
-- Dependencies: 240
-- Name: valoracion_id_valoracion_seq; Type: SEQUENCE OWNED BY; Schema: SwapCloset; Owner: postgres
--

ALTER SEQUENCE "SwapCloset".valoracion_id_valoracion_seq OWNED BY "SwapCloset".valoracion.id_valoracion;


--
-- TOC entry 4833 (class 2604 OID 16656)
-- Name: categoria id_categoria; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".categoria ALTER COLUMN id_categoria SET DEFAULT nextval('"SwapCloset".categoria_id_categoria_seq'::regclass);


--
-- TOC entry 4834 (class 2604 OID 16657)
-- Name: estilo id_estilo; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".estilo ALTER COLUMN id_estilo SET DEFAULT nextval('"SwapCloset".estilo_id_estilo_seq'::regclass);


--
-- TOC entry 4835 (class 2604 OID 16658)
-- Name: foto id_foto; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".foto ALTER COLUMN id_foto SET DEFAULT nextval('"SwapCloset".foto_id_foto_seq'::regclass);


--
-- TOC entry 4836 (class 2604 OID 16659)
-- Name: mensaje id_mensaje; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".mensaje ALTER COLUMN id_mensaje SET DEFAULT nextval('"SwapCloset".mensaje_id_mensaje_seq'::regclass);


--
-- TOC entry 4839 (class 2604 OID 16660)
-- Name: notificacion id_notificacion; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".notificacion ALTER COLUMN id_notificacion SET DEFAULT nextval('"SwapCloset".notificacion_id_notificacion_seq'::regclass);


--
-- TOC entry 4842 (class 2604 OID 16661)
-- Name: perfil id_perfil; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".perfil ALTER COLUMN id_perfil SET DEFAULT nextval('"SwapCloset".perfil_id_perfil_seq'::regclass);


--
-- TOC entry 4843 (class 2604 OID 16662)
-- Name: prenda id_prenda; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".prenda ALTER COLUMN id_prenda SET DEFAULT nextval('"SwapCloset".prenda_id_prenda_seq'::regclass);


--
-- TOC entry 4848 (class 2604 OID 16663)
-- Name: solicitud id_solicitud; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".solicitud ALTER COLUMN id_solicitud SET DEFAULT nextval('"SwapCloset".solicitud_id_solicitud_seq'::regclass);


--
-- TOC entry 4851 (class 2604 OID 16664)
-- Name: usuario id_usuario; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".usuario ALTER COLUMN id_usuario SET DEFAULT nextval('"SwapCloset".usuario_id_usuario_seq'::regclass);


--
-- TOC entry 4853 (class 2604 OID 16665)
-- Name: valoracion id_valoracion; Type: DEFAULT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".valoracion ALTER COLUMN id_valoracion SET DEFAULT nextval('"SwapCloset".valoracion_id_valoracion_seq'::regclass);


--
-- TOC entry 5047 (class 0 OID 16586)
-- Dependencies: 219
-- Data for Name: categoria; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5049 (class 0 OID 16590)
-- Dependencies: 221
-- Data for Name: estilo; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5051 (class 0 OID 16594)
-- Dependencies: 223
-- Data for Name: foto; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5053 (class 0 OID 16600)
-- Dependencies: 225
-- Data for Name: mensaje; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5055 (class 0 OID 16608)
-- Dependencies: 227
-- Data for Name: notificacion; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5057 (class 0 OID 16616)
-- Dependencies: 229
-- Data for Name: perfil; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5058 (class 0 OID 16621)
-- Dependencies: 230
-- Data for Name: perfil_estilo; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5060 (class 0 OID 16625)
-- Dependencies: 232
-- Data for Name: prenda; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5062 (class 0 OID 16635)
-- Dependencies: 234
-- Data for Name: solicitud; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5064 (class 0 OID 16641)
-- Dependencies: 236
-- Data for Name: solicitud_prenda; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5065 (class 0 OID 16644)
-- Dependencies: 237
-- Data for Name: usuario; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5067 (class 0 OID 16649)
-- Dependencies: 239
-- Data for Name: valoracion; Type: TABLE DATA; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5085 (class 0 OID 0)
-- Dependencies: 220
-- Name: categoria_id_categoria_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5086 (class 0 OID 0)
-- Dependencies: 222
-- Name: estilo_id_estilo_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5087 (class 0 OID 0)
-- Dependencies: 224
-- Name: foto_id_foto_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5088 (class 0 OID 0)
-- Dependencies: 226
-- Name: mensaje_id_mensaje_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5089 (class 0 OID 0)
-- Dependencies: 228
-- Name: notificacion_id_notificacion_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5090 (class 0 OID 0)
-- Dependencies: 231
-- Name: perfil_id_perfil_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5091 (class 0 OID 0)
-- Dependencies: 233
-- Name: prenda_id_prenda_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5092 (class 0 OID 0)
-- Dependencies: 235
-- Name: solicitud_id_solicitud_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5093 (class 0 OID 0)
-- Dependencies: 238
-- Name: usuario_id_usuario_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 5094 (class 0 OID 0)
-- Dependencies: 240
-- Name: valoracion_id_valoracion_seq; Type: SEQUENCE SET; Schema: SwapCloset; Owner: postgres
--


--
-- TOC entry 4856 (class 2606 OID 16667)
-- Name: categoria categoria_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".categoria
    ADD CONSTRAINT categoria_pkey PRIMARY KEY (id_categoria);


--
-- TOC entry 4858 (class 2606 OID 16669)
-- Name: estilo estilo_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".estilo
    ADD CONSTRAINT estilo_pkey PRIMARY KEY (id_estilo);


--
-- TOC entry 4860 (class 2606 OID 16671)
-- Name: foto foto_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".foto
    ADD CONSTRAINT foto_pkey PRIMARY KEY (id_foto);


--
-- TOC entry 4862 (class 2606 OID 16673)
-- Name: mensaje mensaje_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".mensaje
    ADD CONSTRAINT mensaje_pkey PRIMARY KEY (id_mensaje);


--
-- TOC entry 4865 (class 2606 OID 16675)
-- Name: notificacion notificacion_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".notificacion
    ADD CONSTRAINT notificacion_pkey PRIMARY KEY (id_notificacion);


--
-- TOC entry 4867 (class 2606 OID 16677)
-- Name: perfil perfil_email_key; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".perfil
    ADD CONSTRAINT perfil_email_key UNIQUE (email);


--
-- TOC entry 4871 (class 2606 OID 16679)
-- Name: perfil_estilo perfil_estilo_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".perfil_estilo
    ADD CONSTRAINT perfil_estilo_pkey PRIMARY KEY (id_perfil, id_estilo);


--
-- TOC entry 4869 (class 2606 OID 16681)
-- Name: perfil perfil_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".perfil
    ADD CONSTRAINT perfil_pkey PRIMARY KEY (id_perfil);


--
-- TOC entry 4873 (class 2606 OID 16683)
-- Name: prenda prenda_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".prenda
    ADD CONSTRAINT prenda_pkey PRIMARY KEY (id_prenda);


--
-- TOC entry 4875 (class 2606 OID 16685)
-- Name: solicitud solicitud_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".solicitud
    ADD CONSTRAINT solicitud_pkey PRIMARY KEY (id_solicitud);


--
-- TOC entry 4877 (class 2606 OID 16687)
-- Name: solicitud_prenda solicitud_prenda_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".solicitud_prenda
    ADD CONSTRAINT solicitud_prenda_pkey PRIMARY KEY (id_solicitud, id_prenda);


--
-- TOC entry 4879 (class 2606 OID 16689)
-- Name: usuario usuario_id_perfil_key; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".usuario
    ADD CONSTRAINT usuario_id_perfil_key UNIQUE (id_perfil);


--
-- TOC entry 4881 (class 2606 OID 16691)
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (id_usuario);


--
-- TOC entry 4883 (class 2606 OID 16693)
-- Name: usuario usuario_username_key; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".usuario
    ADD CONSTRAINT usuario_username_key UNIQUE (username);


--
-- TOC entry 4885 (class 2606 OID 16695)
-- Name: valoracion valoracion_pkey; Type: CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".valoracion
    ADD CONSTRAINT valoracion_pkey PRIMARY KEY (id_valoracion);


--
-- TOC entry 4863 (class 1259 OID 16776)
-- Name: idx_notificacion_perfil_leida; Type: INDEX; Schema: SwapCloset; Owner: postgres
--

CREATE INDEX idx_notificacion_perfil_leida ON "SwapCloset".notificacion USING btree (id_perfil, leida);


--
-- TOC entry 4886 (class 2606 OID 16696)
-- Name: foto foto_id_prenda_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".foto
    ADD CONSTRAINT foto_id_prenda_fkey FOREIGN KEY (id_prenda) REFERENCES "SwapCloset".prenda(id_prenda);


--
-- TOC entry 4887 (class 2606 OID 16701)
-- Name: mensaje mensaje_id_emisor_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".mensaje
    ADD CONSTRAINT mensaje_id_emisor_fkey FOREIGN KEY (id_emisor) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4888 (class 2606 OID 16706)
-- Name: mensaje mensaje_id_receptor_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".mensaje
    ADD CONSTRAINT mensaje_id_receptor_fkey FOREIGN KEY (id_receptor) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4889 (class 2606 OID 16766)
-- Name: mensaje mensaje_id_solicitud_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".mensaje
    ADD CONSTRAINT mensaje_id_solicitud_fkey FOREIGN KEY (id_solicitud) REFERENCES "SwapCloset".solicitud(id_solicitud);


--
-- TOC entry 4890 (class 2606 OID 16711)
-- Name: notificacion notificacion_id_perfil_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".notificacion
    ADD CONSTRAINT notificacion_id_perfil_fkey FOREIGN KEY (id_perfil) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4891 (class 2606 OID 16716)
-- Name: perfil_estilo perfil_estilo_id_estilo_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".perfil_estilo
    ADD CONSTRAINT perfil_estilo_id_estilo_fkey FOREIGN KEY (id_estilo) REFERENCES "SwapCloset".estilo(id_estilo);


--
-- TOC entry 4892 (class 2606 OID 16721)
-- Name: perfil_estilo perfil_estilo_id_perfil_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".perfil_estilo
    ADD CONSTRAINT perfil_estilo_id_perfil_fkey FOREIGN KEY (id_perfil) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4893 (class 2606 OID 16726)
-- Name: prenda prenda_id_categoria_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".prenda
    ADD CONSTRAINT prenda_id_categoria_fkey FOREIGN KEY (id_categoria) REFERENCES "SwapCloset".categoria(id_categoria);


--
-- TOC entry 4894 (class 2606 OID 16731)
-- Name: prenda prenda_id_perfil_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".prenda
    ADD CONSTRAINT prenda_id_perfil_fkey FOREIGN KEY (id_perfil) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4895 (class 2606 OID 16736)
-- Name: solicitud solicitud_id_solicitante_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".solicitud
    ADD CONSTRAINT solicitud_id_solicitante_fkey FOREIGN KEY (id_solicitante) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4896 (class 2606 OID 16741)
-- Name: solicitud_prenda solicitud_prenda_id_prenda_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".solicitud_prenda
    ADD CONSTRAINT solicitud_prenda_id_prenda_fkey FOREIGN KEY (id_prenda) REFERENCES "SwapCloset".prenda(id_prenda);


--
-- TOC entry 4897 (class 2606 OID 16746)
-- Name: solicitud_prenda solicitud_prenda_id_solicitud_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".solicitud_prenda
    ADD CONSTRAINT solicitud_prenda_id_solicitud_fkey FOREIGN KEY (id_solicitud) REFERENCES "SwapCloset".solicitud(id_solicitud);


--
-- TOC entry 4898 (class 2606 OID 16751)
-- Name: usuario usuario_id_perfil_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".usuario
    ADD CONSTRAINT usuario_id_perfil_fkey FOREIGN KEY (id_perfil) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4899 (class 2606 OID 16756)
-- Name: valoracion valoracion_id_autor_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".valoracion
    ADD CONSTRAINT valoracion_id_autor_fkey FOREIGN KEY (id_autor) REFERENCES "SwapCloset".perfil(id_perfil);


--
-- TOC entry 4900 (class 2606 OID 16771)
-- Name: valoracion valoracion_id_solicitud_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".valoracion
    ADD CONSTRAINT valoracion_id_solicitud_fkey FOREIGN KEY (id_solicitud) REFERENCES "SwapCloset".solicitud(id_solicitud);


--
-- TOC entry 4901 (class 2606 OID 16761)
-- Name: valoracion valoracion_id_valorado_fkey; Type: FK CONSTRAINT; Schema: SwapCloset; Owner: postgres
--

ALTER TABLE ONLY "SwapCloset".valoracion
    ADD CONSTRAINT valoracion_id_valorado_fkey FOREIGN KEY (id_valorado) REFERENCES "SwapCloset".perfil(id_perfil);


-- Completed on 2026-11-29 19:16:26

--
-- PostgreSQL database dump complete
--


