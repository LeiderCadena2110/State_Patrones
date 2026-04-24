package com.tallerstate.http;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.tallerstate.model.OrderContext;
import com.tallerstate.service.OrderService;
import com.tallerstate.util.JsonUtil;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class OrderHandler implements HttpHandler {
    private final OrderService orderService;

    public OrderHandler(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        addCorsHeaders(exchange);

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        try {
            if ("GET".equalsIgnoreCase(method) && "/api/order".equals(path)) {
                sendJson(exchange, 200, JsonUtil.orderToJson(orderService.getOrder()));
                return;
            }

            if ("POST".equalsIgnoreCase(method)) {
                OrderContext updatedOrder = processAction(path);
                sendJson(exchange, 200, JsonUtil.orderToJson(updatedOrder));
                return;
            }

            sendJson(exchange, 404, JsonUtil.message("Ruta no encontrada."));
        } catch (IllegalStateException ex) {
            sendJson(exchange, 400, JsonUtil.error(ex.getMessage(), orderService.getOrder()));
        } catch (IllegalArgumentException ex) {
            sendJson(exchange, 404, JsonUtil.message(ex.getMessage()));
        }
    }

    private OrderContext processAction(String path) {
        switch (path) {
            case "/api/order/pay":
                return orderService.pay();
            case "/api/order/prepare":
                return orderService.prepare();
            case "/api/order/ship":
                return orderService.ship();
            case "/api/order/deliver":
                return orderService.deliver();
            case "/api/order/cancel":
                return orderService.cancel();
            case "/api/order/reset":
                return orderService.reset();
            default:
                throw new IllegalArgumentException("Accion no disponible en la ruta " + path);
        }
    }

    private void sendJson(HttpExchange exchange, int statusCode, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(statusCode, bytes.length);

        try (OutputStream outputStream = exchange.getResponseBody()) {
            outputStream.write(bytes);
        }
    }

    private void addCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }
}
