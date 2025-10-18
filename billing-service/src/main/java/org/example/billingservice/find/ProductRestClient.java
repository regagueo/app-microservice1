package org.example.billingservice.find;

import org.example.billingservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface ProductRestClient {
    @GetMapping("/api/product/{id}")
    Product getProductById(@PathVariable Long id);

    @GetMapping("/api/product")
    PagedModel<Product> getAllProducts();
}
