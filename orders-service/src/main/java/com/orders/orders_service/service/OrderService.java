package com.orders.orders_service.service;

import com.orders.orders_service.dto.OrderRequest;
import org.springframework.stereotype.Service;
import com.orders.orders_service.entity.Order;
import com.orders.orders_service.exception.OrderNotFoundException;
import com.orders.orders_service.repository.OrderRepository;
import java.util.List;
import java.util.Optional;
import com.orders.orders_service.kafka.OrderProducer;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public OrderService(OrderRepository orderRepository,
                    OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.orderProducer = orderProducer;
    }

    public String createOrder(OrderRequest request) {

        Order order = new Order();

        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        order.setCustomerEmail(request.getCustomerEmail());

        orderRepository.save(order);
        
        // orderProducer.publishOrderCreated("Order created: " + order.getProductName() + ", qty: "+ order.getQuantity() +", email: " + order.getCustomerEmail());
        orderProducer.publishOrderCreated(
        "Order created: " +
        order.getProductName() +
        ", qty: " +
        order.getQuantity() +
        ", email: " +
        order.getCustomerEmail()
)       ;
        return "Order created successfully";
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {

    return orderRepository.findById(id)
            .orElseThrow(() ->
                    new OrderNotFoundException(
                            "Order not found with id " + id));
    }

    public void deleteOrder(Long id) {

    if (!orderRepository.existsById(id)) {
        throw new OrderNotFoundException(
                "Order not found with id " + id);
    }

    orderRepository.deleteById(id);
    }

    public Order updateOrder(Long id, OrderRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with id " + id));

        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());

        return orderRepository.save(order);
    }

}