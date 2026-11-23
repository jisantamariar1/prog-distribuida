package com.programacion.distribuida.authors.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "books_authors", schema = "public")
@Getter
@Setter
@ToString
public class BookAuthor {
    @EmbeddedId
    private BookAuthorId id;

    @ManyToOne
    @JoinColumn(name = "authors_id", referencedColumnName = "id", nullable = false, insertable = false, updatable = false)
    @ToString.Exclude
    private Author author;
}
