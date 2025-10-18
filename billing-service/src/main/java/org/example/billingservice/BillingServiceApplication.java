package org.example.billingservice;

import org.example.billingservice.entities.Bill;
import org.example.billingservice.find.CustomerRestClient;
import org.example.billingservice.find.ProductRestClient;
import org.example.billingservice.model.Customer;
import org.example.billingservice.model.Product;
import org.example.billingservice.repository.BillRepository;
import org.example.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import java.util.Collection;

@SpringBootApplication
@EnableDiscoveryClient
public class BillingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingServiceApplication.class, args);
	}


	@Bean
	CommandLineRunner commandLineRunner(BillRepository billRepository,
										ProductItemRepository productItemRepository,
										CustomerRestClient customerRestClient,
										ProductRestClient productRestClient) {
		Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
		Collection<Product> products = productRestClient.getAllProducts().getContent();
		customers.forEach(c -> {
			Bill bill = Bill.builder()
					.customerID(c.getId())
					.build();
			billRepository.save(bill);
			products.forEach(product -> productItemRepository.save());
		});

	}
}
