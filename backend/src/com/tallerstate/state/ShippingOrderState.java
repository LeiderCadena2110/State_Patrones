package com.tallerstate.state;

import com.tallerstate.model.OrderContext;

import java.util.List;

public class ShippingOrderState implements OrderState {
    @Override
    public String getName() {
        return "EN_CAMINO";
    }

    @Override
    public String getDescription() {
        return "El pedido va en camino hacia el cliente.";
    }

    @Override
    public List<String> getAvailableActions() {
        return List.of("deliver");
    }

    @Override
    public void deliver(OrderContext context) {
        context.addHistory("El cliente recibio el pedido.");
        context.setState(new DeliveredOrderState());
    }
}
