package com.programacion.distribuida.books.services.impl;

import com.programacion.distribuida.books.db.Books;
import com.programacion.distribuida.books.dtos.BooksDto;
import com.programacion.distribuida.books.repo.BookRespository;
import com.programacion.distribuida.books.services.interfaces.BookService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class BoockServiceImpl implements BookService {
    final BookRespository bookRespository;

    @Inject
    public BoockServiceImpl(BookRespository bookRespository) {
        this.bookRespository = bookRespository;
    }

    private BooksDto toDTo(Books book) {
        return BooksDto.builder()
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .price(book.getPrice())
                .inventorySold(book.getInventory() != null ? book.getInventory().getSold() : null)
                .inventorySupplier(book.getInventory() != null ? book.getInventory().getSupplier() : null)
                .build();
    }

    public List<BooksDto> findAll() {
        return bookRespository.streamAll().map(this::toDTo).toList();
    }

    public BooksDto findByOptional(String isbn) {
        return bookRespository.findByIdOptional(isbn).map(this::toDTo).orElse(null);
    }
}