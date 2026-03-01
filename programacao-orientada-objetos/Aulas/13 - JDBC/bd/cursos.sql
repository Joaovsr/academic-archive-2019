--
-- PostgreSQL database dump
--

-- Dumped from database version 9.6.20
-- Dumped by pg_dump version 9.6.20

-- Started on 2020-11-28 22:31:23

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
-- TOC entry 2 (class 3079 OID 12387)
-- Name: plpgsql; Type: EXTENSION; Schema: -; Owner: 
--

CREATE EXTENSION IF NOT EXISTS plpgsql WITH SCHEMA pg_catalog;


--
-- TOC entry 2157 (class 0 OID 0)
-- Dependencies: 2
-- Name: EXTENSION plpgsql; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION plpgsql IS 'PL/pgSQL procedural language';


--
-- TOC entry 1 (class 3079 OID 17016)
-- Name: adminpack; Type: EXTENSION; Schema: -; Owner: 
--

CREATE EXTENSION IF NOT EXISTS adminpack WITH SCHEMA pg_catalog;


--
-- TOC entry 2158 (class 0 OID 0)
-- Dependencies: 1
-- Name: EXTENSION adminpack; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION adminpack IS 'administrative functions for PostgreSQL';


SET default_tablespace = '';

SET default_with_oids = false;

--
-- TOC entry 186 (class 1259 OID 17025)
-- Name: aluno; Type: TABLE; Schema: public; Owner: aluno
--

CREATE TABLE public.aluno (
    matricula integer NOT NULL,
    nome character varying(60) NOT NULL
);


ALTER TABLE public.aluno OWNER TO aluno;

--
-- TOC entry 187 (class 1259 OID 17028)
-- Name: curso; Type: TABLE; Schema: public; Owner: aluno
--

CREATE TABLE public.curso (
    codigo integer NOT NULL,
    nome character varying(60)
);


ALTER TABLE public.curso OWNER TO aluno;

--
-- TOC entry 188 (class 1259 OID 17031)
-- Name: frequencia; Type: TABLE; Schema: public; Owner: aluno
--

CREATE TABLE public.frequencia (
    data date NOT NULL,
    situacao boolean,
    matricula_aluno integer NOT NULL
);


ALTER TABLE public.frequencia OWNER TO aluno;

--
-- TOC entry 189 (class 1259 OID 17034)
-- Name: gerar_codigo_curso; Type: SEQUENCE; Schema: public; Owner: aluno
--

CREATE SEQUENCE public.gerar_codigo_curso
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.gerar_codigo_curso OWNER TO aluno;

--
-- TOC entry 190 (class 1259 OID 17036)
-- Name: gerar_matricula; Type: SEQUENCE; Schema: public; Owner: aluno
--

CREATE SEQUENCE public.gerar_matricula
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.gerar_matricula OWNER TO aluno;

--
-- TOC entry 191 (class 1259 OID 17038)
-- Name: nota; Type: TABLE; Schema: public; Owner: aluno
--

CREATE TABLE public.nota (
    codigo_curso integer NOT NULL,
    matricula_aluno integer NOT NULL,
    nota real
);


ALTER TABLE public.nota OWNER TO aluno;

--
-- TOC entry 2144 (class 0 OID 17025)
-- Dependencies: 186
-- Data for Name: aluno; Type: TABLE DATA; Schema: public; Owner: aluno
--

INSERT INTO public.aluno VALUES (1, 'Ana ');
INSERT INTO public.aluno VALUES (2, 'Aline');
INSERT INTO public.aluno VALUES (3, 'João Carlos');
INSERT INTO public.aluno VALUES (4, 'Paulo');
INSERT INTO public.aluno VALUES (5, 'Vânia');
INSERT INTO public.aluno VALUES (6, 'Renato');
INSERT INTO public.aluno VALUES (7, 'Suelen');
INSERT INTO public.aluno VALUES (8, 'Marcelo');


--
-- TOC entry 2145 (class 0 OID 17028)
-- Dependencies: 187
-- Data for Name: curso; Type: TABLE DATA; Schema: public; Owner: aluno
--

INSERT INTO public.curso VALUES (1, 'Biologia Marinha');
INSERT INTO public.curso VALUES (2, 'Ciência da Computação');
INSERT INTO public.curso VALUES (3, 'Matemática');
INSERT INTO public.curso VALUES (4, 'Física');
INSERT INTO public.curso VALUES (5, 'Nutrição');
INSERT INTO public.curso VALUES (6, 'Engenharia de Produção');
INSERT INTO public.curso VALUES (7, 'Educação Física');
INSERT INTO public.curso VALUES (8, 'Filosofia');
INSERT INTO public.curso VALUES (9, 'Psicologia');
INSERT INTO public.curso VALUES (10, 'Astronomia');


--
-- TOC entry 2146 (class 0 OID 17031)
-- Dependencies: 188
-- Data for Name: frequencia; Type: TABLE DATA; Schema: public; Owner: aluno
--



--
-- TOC entry 2159 (class 0 OID 0)
-- Dependencies: 189
-- Name: gerar_codigo_curso; Type: SEQUENCE SET; Schema: public; Owner: aluno
--

SELECT pg_catalog.setval('public.gerar_codigo_curso', 10, true);


--
-- TOC entry 2160 (class 0 OID 0)
-- Dependencies: 190
-- Name: gerar_matricula; Type: SEQUENCE SET; Schema: public; Owner: aluno
--

SELECT pg_catalog.setval('public.gerar_matricula', 8, true);


--
-- TOC entry 2149 (class 0 OID 17038)
-- Dependencies: 191
-- Data for Name: nota; Type: TABLE DATA; Schema: public; Owner: aluno
--



--
-- TOC entry 2017 (class 2606 OID 17042)
-- Name: aluno aluno_pkey; Type: CONSTRAINT; Schema: public; Owner: aluno
--

ALTER TABLE ONLY public.aluno
    ADD CONSTRAINT aluno_pkey PRIMARY KEY (matricula);


--
-- TOC entry 2019 (class 2606 OID 17044)
-- Name: curso curso_pkey; Type: CONSTRAINT; Schema: public; Owner: aluno
--

ALTER TABLE ONLY public.curso
    ADD CONSTRAINT curso_pkey PRIMARY KEY (codigo);


--
-- TOC entry 2021 (class 2606 OID 17046)
-- Name: frequencia frequencia_pkey; Type: CONSTRAINT; Schema: public; Owner: aluno
--

ALTER TABLE ONLY public.frequencia
    ADD CONSTRAINT frequencia_pkey PRIMARY KEY (matricula_aluno, data);


--
-- TOC entry 2023 (class 2606 OID 17048)
-- Name: nota nota_pkey; Type: CONSTRAINT; Schema: public; Owner: aluno
--

ALTER TABLE ONLY public.nota
    ADD CONSTRAINT nota_pkey PRIMARY KEY (codigo_curso, matricula_aluno);


--
-- TOC entry 2024 (class 2606 OID 17049)
-- Name: frequencia frequencia_matricula_aluno_fkey; Type: FK CONSTRAINT; Schema: public; Owner: aluno
--

ALTER TABLE ONLY public.frequencia
    ADD CONSTRAINT frequencia_matricula_aluno_fkey FOREIGN KEY (matricula_aluno) REFERENCES public.aluno(matricula);


--
-- TOC entry 2025 (class 2606 OID 17054)
-- Name: nota nota_codigo_curso_fkey; Type: FK CONSTRAINT; Schema: public; Owner: aluno
--

ALTER TABLE ONLY public.nota
    ADD CONSTRAINT nota_codigo_curso_fkey FOREIGN KEY (codigo_curso) REFERENCES public.curso(codigo);


--
-- TOC entry 2026 (class 2606 OID 17059)
-- Name: nota nota_matricula_aluno_fkey; Type: FK CONSTRAINT; Schema: public; Owner: aluno
--

ALTER TABLE ONLY public.nota
    ADD CONSTRAINT nota_matricula_aluno_fkey FOREIGN KEY (matricula_aluno) REFERENCES public.aluno(matricula);


-- Completed on 2020-11-28 22:31:23

--
-- PostgreSQL database dump complete
--

