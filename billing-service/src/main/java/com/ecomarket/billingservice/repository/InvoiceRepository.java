package com.ecomarket.billingservice.repository;
import com.ecomarket.billingservice.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InvoiceRepository extends JpaRepository<Invoice, Long> {}