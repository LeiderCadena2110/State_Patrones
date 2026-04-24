package com.tallerstate;

import com.sun.net.httpserver.HttpServer;
import com.tallerstate.http.FrontendHandler;
import com.tallerstate.http.OrderHandler;
import com.tallerstate.service.OrderService;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        OrderService orderService = new OrderService();

        server.createContext("/api/order", new OrderHandler(orderService));
        server.createContext("/", new FrontendHandler());
        server.setExecutor(null);
        server.start();

        System.out.println("Servidor iniciado en http://localhost:" + port);
        System.out.println("Frontend disponible en http://localhost:" + port + "/");
    }
}
