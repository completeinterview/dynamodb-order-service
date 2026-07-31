package com.completeinterview.orders.controller;

import com.completeinterview.orders.model.Order;
import com.completeinterview.orders.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST endpoints that expose CRUD over HTTP:
 *   POST   /orders           -> create
 *   GET    /orders/{orderId} -> read one
 *   PUT    /orders/{orderId} -> update
 *   DELETE /orders/{orderId} -> delete
 *   GET    /orders           -> list all
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        return orderService.create(order);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> get(@PathVariable String orderId) {
        Order order = orderService.get(orderId);
        return order == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(order);
    }

    @PutMapping("/{orderId}")
    public Order update(@PathVariable String orderId, @RequestBody Order order) {
        order.setOrderId(orderId); // the URL is the source of truth for the id
        return orderService.update(order);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> delete(@PathVariable String orderId) {
        orderService.delete(orderId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<Order> list() {
        return orderService.list();
    }
}
