package org.example.billingservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.billingservice.model.Product;

@Entity @NoArgsConstructor @AllArgsConstructor @Data @Builder
public class ProductItem  {
    @Id @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    Long id;
    String productID;
    @ManyToOne
    Bill bill;
    int quantity;
    double price;
    @Transient Product product;

}
