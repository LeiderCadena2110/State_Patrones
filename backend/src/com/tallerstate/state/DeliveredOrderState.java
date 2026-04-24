package com.tallerstate.state;

import java.util.List;

public class DeliveredOrderState implements OrderState {
    @Override
    public String getName() {
        return "ENTREGADO";
    }

    @Override
    public String getDescription() {
        return "Pedido finalizado y entregado al cliente.";
    }

    @Override
    public List<String> getAvailableActions() {
        return List.of();
    }
}
