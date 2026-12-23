package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.exception.InvalidOrderException;
import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.repository.OrderDetailRepository;
import com.pluralsight.northwindapi.repository.OrderRepository;
import com.pluralsight.northwindapi.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, OrderDetailRepository orderDetailRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.productRepository = productRepository;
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

    public List<OrderDetail> getOrderDetails(int orderId) {
        return orderDetailRepository.findByOrderId(orderId);
    }

    @Transactional
    public Order addOrderWithDetails(OrderRequest orderRequest) {
        Order order = new Order();
        order.setCustomerId(orderRequest.getCustomerId());
        order.setEmployeeId(orderRequest.getEmployeeId());
        order.setOrderDate(LocalDate.now());
        Order savedOrder = addOrder(order);

        for (OrderItem item : orderRequest.getItems()) {
            Optional<Product> product = productRepository.findById(item.getProductId());
            if (product.isEmpty()){
               throw new InvalidOrderException("Product not Found");
            }

            OrderDetail detail = new OrderDetail();
            detail.setOrderId(savedOrder.getOrderId());
            detail.setProductId(item.getProductId());
            detail.setQuantity(item.getQuantity());
            detail.setUnitPrice(product.get().getUnitPrice());
            orderDetailRepository.save(detail);
        }
        return savedOrder;
    }
}
