package com.orders.orders_service.controller;
import com.orders.orders_service.dto.OrderRequest;
import com.orders.orders_service.service.OrderService;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import com.orders.orders_service.entity.Order;


@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @PostMapping
    public String createOrder(@Valid @RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }
    
    @GetMapping
    public List<Order> getOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
public Order getOrder(@PathVariable Long id) {
    return orderService.getOrderById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return "Order deleted successfully";
    }

    @PutMapping("/{id}")
    public Order updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequest request) {

        return orderService.updateOrder(id, request);
    }
}
