package com.programacion.distribuida.books.services.interfaces;

import com.programacion.distribuida.books.dtos.BooksDto;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<BooksDto> findAll();
    Optional<BooksDto> findByIdOptional(String isbn);


}
