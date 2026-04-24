package com.tallerstate.state;

import java.util.List;

public class CancelledOrderState implements OrderState {
    @Override
    public String getName() {
        return "CANCELADO";
    }

    @Override
    public String getDescription() {
        return "Pedido cancelado. El flujo termina en este estado.";
    }

    @Override
    public List<String> getAvailableActions() {
        return List.of();
    }
}
