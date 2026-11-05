package com.programacion.distribuida.web02;

import java.net.URI;
import jakarta.ws.rs.SeBootstrap;

public class Web02Main {
    public static void main(String[] args) {
        SeBootstrap.Configuration config = SeBootstrap.Configuration.builder()
                .host("0.0.0.0")
                .port(8080)
                .protocol("http")
                .build();

        SeBootstrap.start(MiAplicacionRest.class, config)
                .thenAccept(instance -> {
                    System.out.println(instance);
                    URI uri = instance.configuration().baseUri();
                    System.out.println("Servidor iniciado en: " + uri);
                })
                .exceptionally(t -> {
                    t.printStackTrace();
                    return null;
                });

        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}