package com.tallerstate.state;

import com.tallerstate.model.OrderContext;

import java.util.List;

public class PreparingOrderState implements OrderState {
    @Override
    public String getName() {
        return "EN_PREPARACION";
    }

    @Override
    public String getDescription() {
        return "El pedido se esta preparando en cocina.";
    }

    @Override
    public List<String> getAvailableActions() {
        return List.of("ship", "cancel");
    }

    @Override
    public void ship(OrderContext context) {
        context.addHistory("El domiciliario recibio el pedido.");
        context.setState(new ShippingOrderState());
    }

    @Override
    public void cancel(OrderContext context) {
        context.addHistory("El negocio cancelo el pedido durante la preparacion.");
        context.setState(new CancelledOrderState());
    }
}
