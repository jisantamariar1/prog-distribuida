package com.programacion.distribuida.books.rest;

import com.programacion.distribuida.books.dtos.BooksDto;
import com.programacion.distribuida.books.repo.BookRespository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.awt.print.Book;
import java.util.List;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class BookRest {
    final BookRespository bookRespository;

    @Inject
    public BookRest(BookRespository bookRespository) {
        this.bookRespository = bookRespository;
    }

    @GET
    public List<BooksDto> findAll() {

        return bookRespository.findAll();
    }

    @GET
    @Path("/{isbn}")
    public Response getById(@PathParam("isbn") String isbn) {
        return bookRespository.findByIdOptional(isbn)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();

    }
}
