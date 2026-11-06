package com.programacion.distribuida.web03;


import io.helidon.config.Config;
import io.helidon.dbclient.DbClient;
import io.helidon.webserver.WebServer;

public class Web03Main {
    public static void main(String[] args){
        Config config = Config.create();

        var configHttp = config.get("server");
        var configDb = config.get("db");

        var dbClient = DbClient.builder()
                .config(configDb)
                .build();

        dbClient.execute()
                .createQuery("select * from books")
                .execute()
                .map(row->row.column("title").getString())
                .forEach(System.out::println);

        WebServer.builder()
                //.port(8080)
                .config(configHttp)
                .build()
                .start();
    }
}
