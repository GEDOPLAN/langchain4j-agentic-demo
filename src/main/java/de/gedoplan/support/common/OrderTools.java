package de.gedoplan.support.common;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OrderTools {

    private final OrderRepository orderRepository;

    OrderTools(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Tool("Returns the details and current status of an order")
    public String getOrder(String orderId) {
        return orderRepository.findById(orderId)
                .map(Order::describe)
                .orElse("Order " + orderId + " does not exist.");
    }
}
