package com.programacion.distribuida.books.rest;

import com.programacion.distribuida.books.db.Books;
import com.programacion.distribuida.books.dtos.BooksDto;
import com.programacion.distribuida.books.repo.BookRespository;
import com.programacion.distribuida.books.services.impl.BoockServiceImpl;
import com.programacion.distribuida.books.services.interfaces.BookService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookRest {
    final BookService bookRespository;

    @Inject
    public BookRest(BoockServiceImpl bookRespository) {
        this.bookRespository = bookRespository;
    }

    @GET
    public List<BooksDto> findAll() {
        System.out.println("Aqui");
        return bookRespository.findAll();
    }

    @GET
    @Path("/{isbn}")
    public BooksDto getById(@PathParam("isbn") String isbn) {
        return bookRespository.findByOptional(isbn);
    }
}