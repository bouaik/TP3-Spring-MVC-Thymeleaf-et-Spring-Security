package com.example.productsapp;

import com.example.productsapp.entities.Product;
import com.example.productsapp.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductsAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductsAppApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository) {
		return args -> {
			productRepository.save(new Product(null, "Ordinateur Portable Dell", 8500.0, 12));
			productRepository.save(new Product(null, "Imprimante HP Laser", 2300.0, 4));
			productRepository.save(new Product(null, "Smartphone Samsung S24", 9500.0, 8));
			productRepository.save(new Product(null, "Clavier Mécanique Corsair", 1200.0, 0));
			productRepository.save(new Product(null, "Écran Gaming ASUS 27\"", 3500.0, 15));
			productRepository.save(new Product(null, "Souris Logitech MX Master", 900.0, 3));
			productRepository.save(new Product(null, "Casque Sony WH-1000XM5", 4000.0, 6));

			productRepository.findAll().forEach(p -> {
				System.out.println(p.getName() + " saved successfully.");
			});
		};
	}
}
