package org.example.billingservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.billingservice.model.Customer;

import java.util.ArrayList;
import java.util.List;

@Entity @NoArgsConstructor @AllArgsConstructor @Data @Builder
public class Bill {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String billingDate;
    Long customerID;
    @OneToMany(mappedBy = "bill")
    List<ProductItem> productItems = new ArrayList<>();
    @Transient Customer customer;
}
