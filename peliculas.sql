--
-- PostgreSQL database dump
--

\restrict s1CAB85mP6PHn5KbbszYHuaSkKC8jQWwepVeorRCMM3wbXsKwmkQtAgDPYW5KOF

-- Dumped from database version 17.12 (Debian 17.12-1.pgdg13+1)
-- Dumped by pg_dump version 17.12 (Debian 17.12-1.pgdg13+1)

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
-- Name: peliculas; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.peliculas (
    id integer NOT NULL,
    titulo character varying(150) NOT NULL,
    director character varying(100) NOT NULL,
    anio_estreno integer NOT NULL,
    genero character varying(50) NOT NULL,
    formato character varying(50) NOT NULL
);


--
-- Name: peliculas_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.peliculas_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: peliculas_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.peliculas_id_seq OWNED BY public.peliculas.id;


--
-- Name: peliculas id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.peliculas ALTER COLUMN id SET DEFAULT nextval('public.peliculas_id_seq'::regclass);


--
-- Data for Name: peliculas; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.peliculas (id, titulo, director, anio_estreno, genero, formato) FROM stdin;
1	Machuca	Andres Wood	2004	Drama	DVD
2	31 Minutos: La pelicula	Alvaro Diaz y Pedro Peirano	2008	Comedia	DVD
3	Avengers: Doomsday	Anthony Russo y Joe Russo	2026	Accion	Blu-ray
4	La Liga de la Justicia de Zack Snyder	Zack Snyder	2021	Accion	Blu-ray
5	Your Name	Makoto Shinkai	2016	Animacion	Blu-ray
6	Maze Runner: Correr o morir	Wes Ball	2014	Ciencia ficcion	DVD
7	La casa del lago	Alejandro Agresti	2006	Romance	DVD
8	Proyecto Hail Mary	Phil Lord y Christopher Miller	2026	Ciencia ficcion	Blu-ray
9	Spider-Man: Beyond the Spider-Verse	Bob Persichetti y Justin K. Thompson	2027	Animacion	Blu-ray
10	Coyote vs. Acme	Dave Green	2026	Comedia	Blu-ray
11	Madame Web	S. J. Clarkson	2024	Accion	Blu-ray
12	Enredados	Nathan Greno y Byron Howard	2010	Animacion	DVD
\.


--
-- Name: peliculas_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.peliculas_id_seq', 12, true);


--
-- Name: peliculas peliculas_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.peliculas
    ADD CONSTRAINT peliculas_pkey PRIMARY KEY (id);


--
-- PostgreSQL database dump complete
--

\unrestrict s1CAB85mP6PHn5KbbszYHuaSkKC8jQWwepVeorRCMM3wbXsKwmkQtAgDPYW5KOF

