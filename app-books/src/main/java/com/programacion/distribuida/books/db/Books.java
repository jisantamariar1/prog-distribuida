package com.programacion.distribuida.books.db;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
@Entity
@Table(name = "books", schema = "public")
@ToString
@Getter
@Setter
public class Books {
    @Id
    @Column(name = "isbn", nullable = false, length = 255)
    private String isbn;

    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "price", nullable = false, precision = 8, scale = 2)
    private BigDecimal price;

    @Version
    @Column(name = "version", nullable = false)
    private Integer version;

    @OneToOne(mappedBy = "book")
    private Inventory inventory;
}
