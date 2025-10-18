package org.example.inventoryservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}
    @Bean
	CommandLineRunner start(org.example.inventoryservice.repository.ProductRepo productRepo) {
		return args -> {
			productRepo.save(org.example.inventoryservice.entite.Product.builder()
					.name("Computer")
					.price(6500)
	 				.quantity(12).build());
			productRepo.save(org.example.inventoryservice.entite.Product.builder()
					.name("Printer")
					.price(1200)
					.quantity(15).build());
			productRepo.save(org.example.inventoryservice.entite.Product.builder()
					.name("Smart Phone")
					.price(1400)
					.quantity(20).build());
			productRepo.findAll().forEach(p->{
				System.out.println(p.getName());
			});
		};
	}
}
