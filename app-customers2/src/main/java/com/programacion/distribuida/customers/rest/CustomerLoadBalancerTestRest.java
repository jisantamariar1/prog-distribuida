package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.clients.CustomerRestClient;
import com.programacion.distribuida.customers.db.Customer;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@Path("/customers-lb")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerLoadBalancerTestRest {

    @Inject
    @RestClient
    CustomerRestClient customerRestClient;

    @GET
    public List<Customer> getCustomersViaStork() {
        return customerRestClient.getCustomers();
    }
}