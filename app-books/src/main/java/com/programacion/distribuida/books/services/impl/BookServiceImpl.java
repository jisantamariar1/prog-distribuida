package com.programacion.distribuida.books.services.impl;

import com.programacion.distribuida.books.db.Books;
import com.programacion.distribuida.books.dtos.BooksDto;
import com.programacion.distribuida.books.repo.BookRespository;
import com.programacion.distribuida.books.services.interfaces.BookService;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

public class BookServiceImpl implements BookService {

    final BookRespository bookRespository;

    @Inject
    public BookServiceImpl(BookRespository bookRespository) {
        this.bookRespository = bookRespository;
    }

    private BooksDto toDto(Books book) {
        return BooksDto.builder()
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .price(book.getPrice())
                .inventorySold(book.getInventory()!=null ? book.getInventory().getSold() : null)
                .inventorySupplied(book.getInventory()!=null ? book.getInventory().getSupplied() : null)
                .build();
    }

    public List<BooksDto> findAll() {
        return bookRespository.streamAll()
                .map(this::toDto)
                .toList();
    }

    public Optional<BooksDto> findByIdOptional(String isbn) {
        return bookRespository.findById(isbn)
                .map(this::toDto);
    }
}
