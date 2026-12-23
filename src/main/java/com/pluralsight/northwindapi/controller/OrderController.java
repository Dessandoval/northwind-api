package com.pluralsight.northwindapi.controller;


import com.pluralsight.northwindapi.exception.InvalidOrderException;
import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.model.OrderDetail;
import com.pluralsight.northwindapi.model.OrderRequest;
import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<List<OrderDetail>> getOrderDetails(@PathVariable int id) {
        List<OrderDetail> details = orderService.getOrderDetails(id);

        if (orderService.orderExists(id)) {
            return ResponseEntity.ok(details);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable int id) {
        Optional<Order> order = orderService.getOrderById(id);

        if (order.isPresent()) {
            return ResponseEntity.ok(order.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> searchByCustomer(@PathVariable String customerId) {
        return orderService.searchByCustomer(customerId);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Order> searchByEmployee(@PathVariable int employeeId) {
        return orderService.searchByEmployee(employeeId);
    }

    @PostMapping
    public ResponseEntity<Order> addOrder(@RequestBody Order order) {
        Order savedOrder = orderService.addOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }
    @PostMapping("/with-details")
    public ResponseEntity<Order> addOrderWithDetails(@RequestBody OrderRequest orderRequest) {
        try {
            Order savedOrder = orderService.addOrderWithDetails(orderRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
        } catch (InvalidOrderException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable int id) {
        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable int id, @RequestBody Order order) {
        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Order updatedOrder = orderService.updateOrder(id, order);
        return ResponseEntity.ok(updatedOrder);
    }

}
