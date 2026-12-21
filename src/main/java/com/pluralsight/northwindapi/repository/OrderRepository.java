package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByCustomerId(String customerId);
    List<Order> findByEmployeeId(int employeeId);
}
