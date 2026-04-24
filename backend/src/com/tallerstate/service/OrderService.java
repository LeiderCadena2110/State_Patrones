package com.tallerstate.service;

import com.tallerstate.model.OrderContext;

public class OrderService {
    private OrderContext order;

    public OrderService() {
        this.order = new OrderContext("PED-1001", "Ana Torres");
    }

    public OrderContext getOrder() {
        return order;
    }

    public OrderContext pay() {
        order.pay();
        return order;
    }

    public OrderContext prepare() {
        order.prepare();
        return order;
    }

    public OrderContext ship() {
        order.ship();
        return order;
    }

    public OrderContext deliver() {
        order.deliver();
        return order;
    }

    public OrderContext cancel() {
        order.cancel();
        return order;
    }

    public OrderContext reset() {
        this.order = new OrderContext("PED-1001", "Ana Torres");
        order.addHistory("Pedido reiniciado para una nueva simulacion.");
        return order;
    }
}
