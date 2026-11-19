package com.programacion.distribuida.books.dtos;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * DTO for {@link com.programacion.distribuida.books.db.Books}
 */
@Getter
@Setter
@ToString
@Builder
public class BooksDto  {
    String isbn;
    String title;
    BigDecimal price;

    Integer inventorySold;
    Integer inventorySupplier;

    private List<AuthorDto> authors;
}