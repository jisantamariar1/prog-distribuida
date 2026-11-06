package com.programacion.distribuida.web03;

import io.helidon.config.Config;
import io.helidon.dbclient.DbClient;
import io.helidon.http.media.jsonb.JsonbSupport;
import io.helidon.webserver.WebServer;
import io.helidon.webserver.http.ServerRequest;
import io.helidon.webserver.http.ServerResponse;
import jakarta.json.Json;
import jakarta.json.JsonBuilderFactory;
import jakarta.json.JsonObject;

import java.util.Map;

public class Web03Main {
    private static DbClient dbClient;
    static JsonBuilderFactory factory = Json.createBuilderFactory(Map.of());

    public static void handleBooks(ServerRequest req, ServerResponse res) {
        var books = dbClient.execute()
                .createQuery("select * from books")
                .execute()
                .map(row -> Book.builder()
                        .title(row.column("title").getString())
                        .isbn(row.column("isbn").getString())
                        .build()
                )
                .toList();
        res.send(books);

        //JSONP
        //JsonBuilderFactory factory = Json.createBuilderFactory(Map.of());
        JsonObject book = factory.createObjectBuilder()
                .add("title", "Quijote")
                .add("isbn","9898-898")
                .build();
        res.send(book);
        //JSONB
        var book1 = Book.builder()
                .title("El Quijote")
                .isbn("5654645")
                .build();

        res.send("ok");
    }

    public static void main(String[] args) {
        Config config = Config.create();

        var configHttp = config.get("server");
        var configDb = config.get("db");

        // Asignamos a la variable estática de la clase
        dbClient = DbClient.builder()
                .config(configDb)
                .build();

        WebServer.builder()
                .config(configHttp)
                .mediaContext(ctx->
                        ctx.addMediaSupport(JsonbSupport.create()))
                .routing(it -> it
                        .get("/books", Web03Main::handleBooks)
                )
                .build()
                .start();
    }
}