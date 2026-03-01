--
-- PostgreSQL database dump
--

-- Dumped from database version 13.4
-- Dumped by pg_dump version 13.4

-- Started on 2022-01-31 23:39:43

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

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 206 (class 1259 OID 41407)
-- Name: despesa; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.despesa (
    id_despesa bigint NOT NULL,
    id_orcamento integer NOT NULL,
    id_financamensal integer NOT NULL,
    data character varying(5),
    index integer NOT NULL,
    descricao character varying(20),
    valor real,
    situacao character varying(50)
);


ALTER TABLE public.despesa OWNER TO admin;

--
-- TOC entry 205 (class 1259 OID 41397)
-- Name: financamensal; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.financamensal (
    id_financamensal bigint NOT NULL,
    id_orcamento integer NOT NULL,
    mes character varying(20),
    saldo real,
    totalapagar real,
    totaldespesas real,
    totalpago real,
    totalreceita real
);


ALTER TABLE public.financamensal OWNER TO admin;

--
-- TOC entry 204 (class 1259 OID 41392)
-- Name: orcamento; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.orcamento (
    id_orcamento bigint NOT NULL,
    titulo character varying(50)
);


ALTER TABLE public.orcamento OWNER TO admin;

--
-- TOC entry 207 (class 1259 OID 41422)
-- Name: receita; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.receita (
    id_receita bigint NOT NULL,
    id_orcamento integer NOT NULL,
    id_financamensal integer NOT NULL,
    tipo character varying(40),
    valor real
);


ALTER TABLE public.receita OWNER TO admin;

--
-- TOC entry 200 (class 1259 OID 41384)
-- Name: seq_despesa; Type: SEQUENCE; Schema: public; Owner: admin
--

CREATE SEQUENCE public.seq_despesa
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.seq_despesa OWNER TO admin;

--
-- TOC entry 203 (class 1259 OID 41390)
-- Name: seq_financamensal; Type: SEQUENCE; Schema: public; Owner: admin
--

CREATE SEQUENCE public.seq_financamensal
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.seq_financamensal OWNER TO admin;

--
-- TOC entry 202 (class 1259 OID 41388)
-- Name: seq_orcamento; Type: SEQUENCE; Schema: public; Owner: admin
--

CREATE SEQUENCE public.seq_orcamento
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.seq_orcamento OWNER TO admin;

--
-- TOC entry 201 (class 1259 OID 41386)
-- Name: seq_receita; Type: SEQUENCE; Schema: public; Owner: admin
--

CREATE SEQUENCE public.seq_receita
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.seq_receita OWNER TO admin;

--
-- TOC entry 3017 (class 0 OID 41407)
-- Dependencies: 206
-- Data for Name: despesa; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.despesa (id_despesa, id_orcamento, id_financamensal, data, index, descricao, valor, situacao) FROM stdin;
12	7	11	10	0	100	200	pago
13	7	11	10	0	100	200	pago
14	7	11	10	0	100	200	pago
15	9	13		0		20	pago
16	9	13		1		22	pago
17	9	13		3		222	pago
18	9	13		5		222	pago
19	9	13		2		0	
20	9	13		0		20	pago
21	9	13		1		22	pago
22	9	13		3		222	pago
23	9	13		5		222	pago
24	9	13		2		0	
25	9	13		0		20	pago
26	9	13		1		22	pago
27	9	13		3		222	pago
28	9	13		5		222	pago
29	9	13		2		0	
30	9	13		0		20	pago
31	9	13		1		22	pago
32	9	13		3		222	pago
33	9	13		5		222	pago
34	9	13		2		0	
35	9	13		0		20	pago
36	9	13		1		22	pago
37	9	13		3		222	pago
38	9	13		5		222	pago
39	9	13		2		0	
40	9	13		0		20	pago
41	9	13		1		22	pago
42	9	13		3		222	pago
43	9	13		5		222	pago
44	9	13		2		0	
45	9	13		0		20	pago
46	9	13		1		22	pago
47	9	13		3		222	pago
48	9	13		5		222	pago
49	9	13		2		0	
50	9	13		0		20	pago
51	9	13		1		22	pago
52	9	13		3		222	pago
53	9	13		5		222	pago
54	9	13		2		0	
55	9	13		0		20	pago
56	9	13		1		22	pago
57	9	13		3		222	pago
58	9	13		5		222	pago
59	9	13		2		0	
60	9	13		0		20	pago
61	9	13		1		22	pago
62	9	13		3		222	pago
63	9	13		5		222	pago
64	9	13		2		0	
65	9	13		0		20	pago
66	9	13		1		22	pago
67	9	13		3		222	pago
68	9	13		5		222	pago
69	9	13		2		0	
70	9	13		0		20	pago
71	9	13		1		22	pago
72	9	13		3		222	pago
73	9	13		5		222	pago
74	9	13		2		0	
75	9	13		0		20	pago
76	9	13		1		22	pago
77	9	13		3		222	pago
78	9	13		5		222	pago
79	9	13		2		0	
80	9	13		0		20	pago
81	9	13		1		22	pago
82	9	13		3		222	pago
83	9	13		5		222	pago
84	9	13		2		0	
85	9	13		0		20	pago
86	9	13		1		22	pago
87	9	13		3		222	pago
88	9	13		5		222	pago
89	9	13		2		0	
90	9	13		0		20	pago
91	9	13		1		22	pago
92	9	13		3		222	pago
93	9	13		5		222	pago
94	9	13		2		0	
\.


--
-- TOC entry 3016 (class 0 OID 41397)
-- Dependencies: 205
-- Data for Name: financamensal; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.financamensal (id_financamensal, id_orcamento, mes, saldo, totalapagar, totaldespesas, totalpago, totalreceita) FROM stdin;
12	8	Janeiro	0	0	0	0	0
13	9	Janeiro	-466	0	486	486	20
11	7	Janeiro	-200	0	200	200	0
\.


--
-- TOC entry 3015 (class 0 OID 41392)
-- Dependencies: 204
-- Data for Name: orcamento; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.orcamento (id_orcamento, titulo) FROM stdin;
7	Financas 2021
8	fla
9	s
\.


--
-- TOC entry 3018 (class 0 OID 41422)
-- Dependencies: 207
-- Data for Name: receita; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.receita (id_receita, id_orcamento, id_financamensal, tipo, valor) FROM stdin;
7	9	13	Salario	20
8	9	13	Salario	20
9	9	13	Salario	20
10	9	13	Salario	20
11	9	13	Salario	20
12	9	13	Salario	20
13	9	13	Salario	20
14	9	13	Salario	20
15	9	13	Salario	20
16	9	13	Salario	20
17	9	13	Salario	20
18	9	13	Salario	20
19	9	13	Salario	20
20	9	13	Salario	20
21	9	13	Salario	20
22	9	13	Salario	20
\.


--
-- TOC entry 3024 (class 0 OID 0)
-- Dependencies: 200
-- Name: seq_despesa; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.seq_despesa', 94, true);


--
-- TOC entry 3025 (class 0 OID 0)
-- Dependencies: 203
-- Name: seq_financamensal; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.seq_financamensal', 13, true);


--
-- TOC entry 3026 (class 0 OID 0)
-- Dependencies: 202
-- Name: seq_orcamento; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.seq_orcamento', 9, true);


--
-- TOC entry 3027 (class 0 OID 0)
-- Dependencies: 201
-- Name: seq_receita; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.seq_receita', 22, true);


--
-- TOC entry 2873 (class 2606 OID 41411)
-- Name: despesa pk_despesa; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.despesa
    ADD CONSTRAINT pk_despesa PRIMARY KEY (id_despesa);


--
-- TOC entry 2871 (class 2606 OID 41401)
-- Name: financamensal pk_financamensal; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.financamensal
    ADD CONSTRAINT pk_financamensal PRIMARY KEY (id_financamensal);


--
-- TOC entry 2869 (class 2606 OID 41396)
-- Name: orcamento pk_orcamento; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.orcamento
    ADD CONSTRAINT pk_orcamento PRIMARY KEY (id_orcamento);


--
-- TOC entry 2875 (class 2606 OID 41426)
-- Name: receita pk_receita; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.receita
    ADD CONSTRAINT pk_receita PRIMARY KEY (id_receita);


--
-- TOC entry 2877 (class 2606 OID 41412)
-- Name: despesa fk_financamensal; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.despesa
    ADD CONSTRAINT fk_financamensal FOREIGN KEY (id_financamensal) REFERENCES public.financamensal(id_financamensal) ON UPDATE CASCADE ON DELETE CASCADE;


--
-- TOC entry 2879 (class 2606 OID 41427)
-- Name: receita fk_financamensal; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.receita
    ADD CONSTRAINT fk_financamensal FOREIGN KEY (id_financamensal) REFERENCES public.financamensal(id_financamensal) ON UPDATE CASCADE ON DELETE CASCADE;


--
-- TOC entry 2876 (class 2606 OID 41402)
-- Name: financamensal fk_orcamento; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.financamensal
    ADD CONSTRAINT fk_orcamento FOREIGN KEY (id_orcamento) REFERENCES public.orcamento(id_orcamento) ON UPDATE CASCADE ON DELETE CASCADE;


--
-- TOC entry 2878 (class 2606 OID 41417)
-- Name: despesa fk_orcamento; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.despesa
    ADD CONSTRAINT fk_orcamento FOREIGN KEY (id_orcamento) REFERENCES public.orcamento(id_orcamento) ON UPDATE CASCADE ON DELETE CASCADE;


--
-- TOC entry 2880 (class 2606 OID 41432)
-- Name: receita fk_orcamento; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.receita
    ADD CONSTRAINT fk_orcamento FOREIGN KEY (id_orcamento) REFERENCES public.orcamento(id_orcamento) ON UPDATE CASCADE ON DELETE CASCADE;


-- Completed on 2022-01-31 23:39:44

--
-- PostgreSQL database dump complete
--

