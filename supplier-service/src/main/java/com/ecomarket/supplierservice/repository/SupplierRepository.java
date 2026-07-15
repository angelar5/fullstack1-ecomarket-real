package com.ecomarket.supplierservice.repository;
import com.ecomarket.supplierservice.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SupplierRepository extends JpaRepository<Supplier, Long> {}