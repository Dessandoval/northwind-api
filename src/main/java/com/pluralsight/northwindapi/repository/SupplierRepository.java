package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
}