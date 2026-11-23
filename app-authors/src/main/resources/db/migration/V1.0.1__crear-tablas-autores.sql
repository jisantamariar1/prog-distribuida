CREATE TABLE public.authors (
                                version integer NOT NULL,
                                id bigint NOT NULL,
                                name varchar(255)
);

INSERT INTO public.authors (version, id, name) OVERRIDING SYSTEM VALUE
VALUES (1, 2, 'Herbert Schildt');

INSERT INTO public.authors (version, id, name) OVERRIDING SYSTEM VALUE
VALUES (1, 3, 'Kathy Sierra');

INSERT INTO public.authors (version, id, name) OVERRIDING SYSTEM VALUE
VALUES (1, 4, 'Brian Goetz');

INSERT INTO public.authors (version, id, name) OVERRIDING SYSTEM VALUE
VALUES (1, 5, 'Robert C. Martin');

INSERT INTO public.authors (version, id, name) OVERRIDING SYSTEM VALUE
VALUES (3, 1, 'Joshua Bloch');

ALTER TABLE ONLY public.authors
    ADD CONSTRAINT authors_pk PRIMARY KEY (id);