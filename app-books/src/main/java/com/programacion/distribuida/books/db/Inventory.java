package com.programacion.distribuida.books.db;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "inventory", schema = "public")
@Getter
@Setter
@ToString
public class Inventory {
    @Id
    @OneToOne
    @JoinColumn(name = "book_isbn", referencedColumnName = "isbn", nullable = false)
    @ToString.Exclude
    @JsonbTransient
    private Books book;

    @Column(name = "sold", nullable = false)
    private Integer sold;

    @Column(name = "supplied", nullable = false)
    private Integer supplied;

    @Version
    @Column(name = "version", nullable = false)
    private Integer version;
}
