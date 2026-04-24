package com.tallerstate.util;

import com.tallerstate.model.OrderContext;

import java.util.List;

public class JsonUtil {
    private JsonUtil() {
    }

    public static String orderToJson(OrderContext order) {
        return "{"
                + "\"orderId\":\"" + escape(order.getOrderId()) + "\","
                + "\"customerName\":\"" + escape(order.getCustomerName()) + "\","
                + "\"state\":\"" + escape(order.getState().getName()) + "\","
                + "\"description\":\"" + escape(order.getState().getDescription()) + "\","
                + "\"availableActions\":" + stringListToJson(order.getState().getAvailableActions()) + ","
                + "\"history\":" + stringListToJson(order.getHistory())
                + "}";
    }

    public static String error(String message, OrderContext order) {
        return "{"
                + "\"error\":\"" + escape(message) + "\","
                + "\"order\":" + orderToJson(order)
                + "}";
    }

    public static String message(String message) {
        return "{"
                + "\"message\":\"" + escape(message) + "\""
                + "}";
    }

    private static String stringListToJson(List<String> values) {
        StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < values.size(); i++) {
            builder.append("\"").append(escape(values.get(i))).append("\"");
            if (i < values.size() - 1) {
                builder.append(",");
            }
        }
        builder.append("]");
        return builder.toString();
    }

    private static String escape(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }
}
