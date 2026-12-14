package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.db.Customer;
import com.programacion.distribuida.customers.repo.CustomerRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperties;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerRest {

    @Inject
    @ConfigProperty(name="quarkus.http.port")
    Integer serverPort;

    final CustomerRepository customerRepository;
    @Inject
    public CustomerRest(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @GET
    public List<Customer> getCustomers() {
        return customerRepository.listAll()
                .stream()
                .peek(customer -> {
                    var newName = "%s (%d)".formatted(customer.getName(), serverPort);
                    customer.setName(newName);
                })
                .toList();
    }
}
