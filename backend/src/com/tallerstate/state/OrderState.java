package com.tallerstate.state;

import com.tallerstate.model.OrderContext;

import java.util.List;

public interface OrderState {
    String getName();
    String getDescription();
    List<String> getAvailableActions();

    default void pay(OrderContext context) {
        throw new IllegalStateException("No se puede pagar el pedido cuando esta en estado " + getName() + ".");
    }

    default void prepare(OrderContext context) {
        throw new IllegalStateException("No se puede preparar el pedido cuando esta en estado " + getName() + ".");
    }

    default void ship(OrderContext context) {
        throw new IllegalStateException("No se puede enviar el pedido cuando esta en estado " + getName() + ".");
    }

    default void deliver(OrderContext context) {
        throw new IllegalStateException("No se puede entregar el pedido cuando esta en estado " + getName() + ".");
    }

    default void cancel(OrderContext context) {
        throw new IllegalStateException("No se puede cancelar el pedido cuando esta en estado " + getName() + ".");
    }
}
