CREATE SEQUENCE public."seq-contatos"
    INCREMENT 1
    START 1
    MINVALUE 0
    MAXVALUE 9223372036854775807
    CACHE 1;
CREATE TABLE public.contato
(
    id bigint NOT NULL DEFAULT nextval('"seq-contatos"'::regclass),
    nome character varying(20) COLLATE pg_catalog."default",
    email character varying(30) COLLATE pg_catalog."default",
    endereco character varying(30) COLLATE pg_catalog."default",
    datanascimento date
)

TABLESPACE pg_default;

ALTER TABLE public.contato
    OWNER to postgres;