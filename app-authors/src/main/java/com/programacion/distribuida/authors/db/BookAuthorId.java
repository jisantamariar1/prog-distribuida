package com.programacion.distribuida.authors.db;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode
public class BookAuthorId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "books_isbn", nullable = false, length = 255)
    private String booksIsbn;

    @Column(name = "authors_id", nullable = false)
    private Long authorId;

}
