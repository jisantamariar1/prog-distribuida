CREATE TABLE public.authors (
                                version integer NOT NULL,
                                id bigint NOT NULL,
                                name varchar(255)
);

CREATE TABLE public.books (
                              price numeric(8,2) NOT NULL,
                              version integer NOT NULL,
                              isbn varchar(255) NOT NULL,
                              title varchar(255)
);

CREATE TABLE public.books_authors (
                                      authors_id bigint NOT NULL,
                                      books_isbn varchar(255) NOT NULL
);

CREATE TABLE public.inventory (
                                  sold integer NOT NULL,
                                  supplied integer NOT NULL,
                                  version integer NOT NULL,
                                  book_isbn varchar(255) NOT NULL
);

INSERT INTO public.books (price, version, isbn, title) OVERRIDING SYSTEM VALUE
VALUES (55.00, 1, '978-0321349606', 'Java Concurrency in Practice');

INSERT INTO public.books (price, version, isbn, title) OVERRIDING SYSTEM VALUE
VALUES (50.00, 1, '978-0136083238', 'Clean Code: A Handbook of Agile Software Craftsmanship');

INSERT INTO public.books (price, version, isbn, title) OVERRIDING SYSTEM VALUE
VALUES (45.00, 1, '978-0134686097', 'Effective Java');

INSERT INTO public.books (price, version, isbn, title) OVERRIDING SYSTEM VALUE
VALUES (50.00, 1, '978-1260440232', 'Java: The Complete Reference');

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

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (1, '978-0134686097');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (2, '978-1260440232');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (3, '978-0596009205');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (4, '978-0321349606');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (5, '978-0136083238');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (5, '978-0134686097');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (1, '978-1260440232');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (2, '978-0596009205');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (3, '978-0321349606');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (4, '978-0136083238');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (1, '978-0136083238');

INSERT INTO public.books_authors (authors_id, books_isbn) OVERRIDING SYSTEM VALUE
VALUES (2, '978-0136083238');

INSERT INTO public.books (price, version, isbn, title) OVERRIDING SYSTEM VALUE
VALUES (40.00, 1, '978-0596009205', 'Head First Java');

INSERT INTO public.inventory (sold, supplied, version, book_isbn) OVERRIDING SYSTEM VALUE
VALUES (10, 50, 1, '978-0134686097');

ALTER TABLE ONLY public.authors
    ADD CONSTRAINT authors_pk PRIMARY KEY (id);

ALTER TABLE ONLY public.books
    ADD CONSTRAINT books_pk PRIMARY KEY (isbn);

ALTER TABLE ONLY public.inventory
    ADD CONSTRAINT inventory_books_isbn_fk FOREIGN KEY (book_isbn)
        REFERENCES public.books (isbn);

ALTER TABLE ONLY public.books_authors
    ADD CONSTRAINT books_authors_authors_id_fk FOREIGN KEY (authors_id)
        REFERENCES public.authors (id);

ALTER TABLE ONLY public.books_authors
    ADD CONSTRAINT books_authors_books_isbn_fk FOREIGN KEY (books_isbn)
        REFERENCES public.books (isbn);