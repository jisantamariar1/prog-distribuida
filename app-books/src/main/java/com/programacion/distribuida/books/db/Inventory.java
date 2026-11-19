package com.programacion.distribuida.books.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "inventory")
@Getter
@Setter
@ToString
public class Inventory {
    @Id
    @OneToOne
    @JoinColumn(name = "books_isbn")
    @ToString.Exclude
    private Books book;

    private Integer sold;

    private Integer supplier;
}
