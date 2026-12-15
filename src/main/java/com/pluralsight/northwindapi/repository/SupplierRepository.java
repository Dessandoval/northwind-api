package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
    List<Supplier> findByCompanyNameContainingIgnoreCase(String productName);
}