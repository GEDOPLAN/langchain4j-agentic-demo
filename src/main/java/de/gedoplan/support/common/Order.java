package de.gedoplan.support.common;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Order(String id, String customer, String item, BigDecimal total, OrderStatus status, LocalDate orderedAt) {

    public enum OrderStatus {
        PROCESSING, SHIPPED, DELIVERED, CANCELLED
    }

    public String describe() {
        return "Order %s (%s) for %s: %s, total %s EUR, ordered on %s"
                .formatted(id, item, customer, status, total, orderedAt);
    }
}
