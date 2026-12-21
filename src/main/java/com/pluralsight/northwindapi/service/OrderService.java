package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public boolean orderExists(int id) {
        return orderRepository.existsById(id);
    }

    public Order updateOrder(int id, Order order) {
        order.setOrderId(id);
        return orderRepository.save(order);
    }

    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    public List<Order> searchByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> searchByEmployee(int employeeId) {
        return orderRepository.findByEmployeeId(employeeId);
    }

    public List<Order> getCustomerId(String customerId) {
    }
}
