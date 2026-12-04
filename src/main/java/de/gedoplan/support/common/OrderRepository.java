package de.gedoplan.support.common;

import de.gedoplan.support.common.Order.OrderStatus;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory repository mock for a shop's order system.
 */
@ApplicationScoped
public class OrderRepository {

    private final Map<String, Order> orders = Map.of(
            "4711", new Order("4711", "Erika Mustermann", "Espresso machine", new BigDecimal("349.00"),
                    OrderStatus.DELIVERED, LocalDate.now().minusDays(10)),
            "4712", new Order("4712", "Max Mustermann", "Coffee grinder", new BigDecimal("59.90"),
                    OrderStatus.SHIPPED, LocalDate.now().minusDays(3)),
            "4713", new Order("4713", "Erika Mustermann", "Milk frother", new BigDecimal("29.99"),
                    OrderStatus.DELIVERED, LocalDate.now().minusDays(45)),
            "4714", new Order("4714", "John Doe", "Descaler (3 pack)", new BigDecimal("14.50"),
                    OrderStatus.PROCESSING, LocalDate.now().minusDays(1)));

    public Optional<Order> findById(String id) {
        return Optional.ofNullable(id).map(orders::get);
    }
}
