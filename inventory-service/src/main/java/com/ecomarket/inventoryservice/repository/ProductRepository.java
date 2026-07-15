package com.ecomarket.inventoryservice.repository;
import com.ecomarket.inventoryservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long> {}