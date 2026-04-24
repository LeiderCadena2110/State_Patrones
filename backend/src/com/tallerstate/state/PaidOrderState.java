package com.tallerstate.state;

import com.tallerstate.model.OrderContext;

import java.util.List;

public class PaidOrderState implements OrderState {
    @Override
    public String getName() {
        return "PAGADO";
    }

    @Override
    public String getDescription() {
        return "Pago confirmado, listo para preparacion.";
    }

    @Override
    public List<String> getAvailableActions() {
        return List.of("prepare", "cancel");
    }

    @Override
    public void prepare(OrderContext context) {
        context.addHistory("La cocina inicio la preparacion.");
        context.setState(new PreparingOrderState());
    }

    @Override
    public void cancel(OrderContext context) {
        context.addHistory("El pedido se cancelo despues del pago.");
        context.setState(new CancelledOrderState());
    }
}
