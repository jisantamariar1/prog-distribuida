CREATE TABLE public.customers (
                                  email varchar(255),
                                  name varchar(255),
                                  version integer NOT NULL,
                                  id bigint NOT NULL
);

ALTER TABLE ONLY public.customers
    ADD CONSTRAINT customers_pk PRIMARY KEY (id);

INSERT INTO public.customers (email, name, version, id) OVERRIDING SYSTEM VALUE
VALUES ('ana.torres@example.com', 'Ana Torres', 1, 1);

INSERT INTO public.customers (email, name, version, id) OVERRIDING SYSTEM VALUE
VALUES ('carlos.mendoza@example.com', 'Carlos Mendoza', 1, 2);

INSERT INTO public.customers (email, name, version, id) OVERRIDING SYSTEM VALUE
VALUES ('lucia.ramirez@example.com', 'Lucía Ramírez', 1, 3);

INSERT INTO public.customers (email, name, version, id) OVERRIDING SYSTEM VALUE
VALUES ('diego.silva@example.com', 'Diego Silva', 1, 4);