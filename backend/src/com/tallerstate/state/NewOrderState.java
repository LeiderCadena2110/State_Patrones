package com.tallerstate.state;

import com.tallerstate.model.OrderContext;

import java.util.List;

public class NewOrderState implements OrderState {
    @Override
    public String getName() {
        return "NUEVO";
    }

    @Override
    public String getDescription() {
        return "Pedido registrado, pendiente de pago.";
    }

    @Override
    public List<String> getAvailableActions() {
        return List.of("pay", "cancel");
    }

    @Override
    public void pay(OrderContext context) {
        context.addHistory("El cliente realizo el pago.");
        context.setState(new PaidOrderState());
    }

    @Override
    public void cancel(OrderContext context) {
        context.addHistory("El cliente cancelo el pedido antes del pago.");
        context.setState(new CancelledOrderState());
    }
}
