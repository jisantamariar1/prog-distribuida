package com.programacion.distribuida.books.services.impl;

import com.programacion.distribuida.books.clients.AuthorRestClient;
import com.programacion.distribuida.books.db.Books;
import com.programacion.distribuida.books.dtos.AuthorDto;
import com.programacion.distribuida.books.dtos.BooksDto;
import com.programacion.distribuida.books.repo.BookRespository;
import com.programacion.distribuida.books.services.interfaces.BookService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class BoockServiceImpl implements BookService {

    final BookRespository bookRespository;
    final AuthorRestClient authorRestClient;


    @Inject
    public BoockServiceImpl(BookRespository bookRespository, @RestClient AuthorRestClient authorRestClient) {
        this.bookRespository = bookRespository;
        this.authorRestClient = authorRestClient;
    }

    private BooksDto toDTo(Books book) {
        return BooksDto.builder()
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .price(book.getPrice())
                .inventorySold(book.getInventory() != null ? book.getInventory().getSold() : null)
                .inventorySupplied(book.getInventory() != null ? book.getInventory().getSupplied() : null)
                .build();
    }

    public List<BooksDto> findAll() {
        return bookRespository.streamAll().
                map(this::toDTo)
                .peek(it -> {
                    var authors = authorRestClient.findByBook(it.getIsbn());
                    it.setAuthors(authors);
                })
                .toList();
    }

    public BooksDto findByOptional(String isbn) {
        List<AuthorDto> authors = authorRestClient.findByBook(isbn);

        return bookRespository.findByIdOptional(isbn)
                .map(this::toDTo)
                .map(it->{
                    it.setAuthors(authors);
                    return it;

                }).orElse(null);
    }
}