package com.ecomarket.storeservice.repository;
import com.ecomarket.storeservice.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StoreRepository extends JpaRepository<Store, Long> {}