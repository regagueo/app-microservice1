package org.example.billingservice.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Product {
    String id;
    String name;
    double price;
    int quantity;
}
