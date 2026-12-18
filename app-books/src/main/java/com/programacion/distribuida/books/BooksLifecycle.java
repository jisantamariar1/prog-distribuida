package com.programacion.distribuida.books;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.CheckOptions;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.net.InetAddress;
import java.util.List;

@ApplicationScoped
public class BooksLifecycle {

    @Inject
    @ConfigProperty(name = "consul.host", defaultValue = "127.0.0.1")
    String consulHost;

    @Inject
    @ConfigProperty(name = "consul.port", defaultValue = "8500")
    Integer consulPort;

    @Inject
    @ConfigProperty(name="quarkus.http.port", defaultValue = "8070")
    Integer appPort;

    @Inject
    @ConfigProperty(name="app.name")
    String appName;

    String serviceId;
    @PostConstruct
    public void construct() throws Exception {
        String ipAddress= InetAddress.getLocalHost().getHostName();
         serviceId = "%s:%s:%d".formatted(appName, ipAddress, appPort);

    }

    public void init(@Observes StartupEvent event, Vertx vertx) {
        System.out.println("AuthorsLifecycle.init() called");

        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            ConsulClient client = ConsulClient.create(vertx, options);

            String ipAddress = InetAddress.getLocalHost().getHostName();

            var checkUrl = "http://%s:%d/ping".formatted(ipAddress, appPort);
            var checkOptions = new CheckOptions()
                    .setHttp(checkUrl)
                    .setInterval("10s")
                    .setDeregisterAfter("10s");

            var tags = List.of(
                    "traefik.enable=true",
                    "traefik.http.routers.router-app-books.rule=PathPrefix(`/app-books`)",
                    "traefik.http.routers.router-app-books.middlewares=middleware-books-stipprefix",
                    "traefik.http.middlewares.middleware-books-stipprefix.stripprefix.prefixes=/app-books"
            );

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName(appName)
                    .setId(serviceId)
                    .setAddress(ipAddress)
                    .setPort(appPort)
                    .setTags(tags)
                    .setCheckOptions(checkOptions);

            client.registerService(serviceOptions)
                    .onSuccess(it ->
                            System.out.println("Service registered with Consul: " + serviceId)
                    )
                    .onFailure(it ->
                            System.err.println("Failed to register service with Consul: " + it.getMessage())
                    );

        }
        catch (Exception ex){
            ex.printStackTrace();
        }
    }
    public void destroy(@Observes ShutdownEvent event, Vertx vertx) {
        System.out.println("AuthorsLifecycle.destroy() called");
        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            ConsulClient client = ConsulClient.create(vertx, options);


            client.deregisterService(serviceId)
                    .onSuccess(it ->
                            System.out.println("Service registered with Consul: " + serviceId)
                    )
                    .onFailure(it ->
                            System.err.println("Failed to register service with Consul: " + it.getMessage())
                    );

        }
            catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
