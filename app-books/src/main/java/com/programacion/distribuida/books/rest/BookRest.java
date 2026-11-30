package com.programacion.distribuida.books.rest;

import com.programacion.distribuida.books.db.Books;
import com.programacion.distribuida.books.dtos.BooksDto;
import com.programacion.distribuida.books.repo.BookRespository;
import com.programacion.distribuida.books.services.impl.BoockServiceImpl;
import com.programacion.distribuida.books.services.interfaces.BookService;
import io.smallrye.stork.Stork;
import io.smallrye.stork.api.Service;
import io.smallrye.stork.api.ServiceInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Map;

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

    @GET
    @Path("/test")
    public String test() {
        Stork stork = Stork.getInstance();
        //imprimir el contenido del registro de servicios
//        Map<String, Service> services = stork.getServices();
//
//        services.forEach((name, service) -> {
//            System.out.println("----------------------");
//            System.out.println("Service name:"+name);
//
//            service.getInstances()
//                    .subscribe()
//                    .with(list->{
//                        for(var it:list){
//                            System.out.println("Instance "+it.getHost()+":"+it.getPort());
//                        }
//                    });
//
//        });

        //buscar un servicio: authors-api
        Service service = stork.getService("authors-api");

        List<ServiceInstance> instancias = service.getInstances().await().indefinitely();

        ServiceInstance serviceInstance = service.getLoadBalancer()
                .selectServiceInstance(instancias);

        var ser = "Selected instance: %s:%d"
                .formatted(serviceInstance.getHost(),serviceInstance.getPort());

        System.out.println(ser);

        return ser;
    }
}