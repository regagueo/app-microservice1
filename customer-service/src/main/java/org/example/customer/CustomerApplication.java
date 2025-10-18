package org.example.customer;

import org.example.customer.entite.Customer;
import org.example.customer.repository.CustomerRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import static com.fasterxml.jackson.databind.util.ClassUtil.name;

@SpringBootApplication
public class CustomerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerApplication.class, args);
    }


    @Bean
    CommandLineRunner start( CustomerRepo customerRepo) {
        return args -> {
            customerRepo.save(Customer.builder()
                    .name("John")
                    .email("john@gmail.com").build());
        };
    }
}