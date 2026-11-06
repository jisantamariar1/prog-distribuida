package com.programacion.distribuida.web03;


import io.helidon.config.Config;
import io.helidon.webserver.WebServer;

public class Web03Main {
    public static void main(String[] args){
        Config config = Config.create();
        var configHttp = config.get("server");

        WebServer.builder()
                //.port(8080)
                .config(configHttp)
                .build()
                .start();
    }
}
