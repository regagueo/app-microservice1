package org.example.inventoryservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<org.example.inventoryservice.entite.Product, Long> {
}
