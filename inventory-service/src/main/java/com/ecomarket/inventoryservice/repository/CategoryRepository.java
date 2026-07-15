package com.ecomarket.inventoryservice.repository;
import com.ecomarket.inventoryservice.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoryRepository extends JpaRepository<Category, Long> {}