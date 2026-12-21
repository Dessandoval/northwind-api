package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
