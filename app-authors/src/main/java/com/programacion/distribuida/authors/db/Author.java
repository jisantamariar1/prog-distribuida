package com.programacion.distribuida.authors.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "authors", schema = "public")
@Getter
@Setter
@ToString
public class Author {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "name", length = 255)
    private String name;

    @Version
    @Column(name = "version", nullable = false)
    private Integer version;
}
