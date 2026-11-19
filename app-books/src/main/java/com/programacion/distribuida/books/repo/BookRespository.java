package com.programacion.distribuida.books.repo;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import com.programacion.distribuida.books.db.Books;

import java.awt.print.Book;
@ApplicationScoped
@Transactional
public class BookRespository implements PanacheRepositoryBase<Books, String> {
}
