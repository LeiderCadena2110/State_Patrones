package com.tallerstate.model;

import com.tallerstate.state.NewOrderState;
import com.tallerstate.state.OrderState;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderContext {
    private final String orderId;
    private final String customerName;
    private OrderState state;
    private final List<String> history;

    public OrderContext(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.state = new NewOrderState();
        this.history = new ArrayList<>();
        addHistory("Pedido creado en estado NUEVO.");
    }

    public void pay() {
        state.pay(this);
    }

    public void prepare() {
        state.prepare(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public void setState(OrderState state) {
        this.state = state;
        addHistory("Cambio de estado a " + state.getName() + ".");
    }

    public void addHistory(String event) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        history.add(timestamp + " - " + event);
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public OrderState getState() {
        return state;
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }
}
