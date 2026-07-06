package com.example.productsapp.repositories;

import com.example.productsapp.entities.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    public void testSaveAndFindProduct() {
        Product product = new Product(null, "Computer HP", 800.0, 10);
        Product savedProduct = productRepository.save(product);

        assertThat(savedProduct.getId()).isNotNull();
        assertThat(savedProduct.getName()).isEqualTo("Computer HP");

        Optional<Product> foundProduct = productRepository.findById(savedProduct.getId());
        assertThat(foundProduct.isPresent()).isTrue();
        assertThat(foundProduct.get().getName()).isEqualTo("Computer HP");
    }

    @Test
    public void testSearchProducts() {
        productRepository.save(new Product(null, "Computer HP", 800.0, 10));
        productRepository.save(new Product(null, "Computer Dell", 900.0, 5));
        productRepository.save(new Product(null, "Printer Canon", 150.0, 20));

        Page<Product> hpProducts = productRepository.findByNameContains("Computer", PageRequest.of(0, 10));
        assertThat(hpProducts.getContent()).hasSize(2);
        assertThat(hpProducts.getContent().get(0).getName()).contains("Computer");
    }

    @Test
    public void testDeleteProduct() {
        Product product = productRepository.save(new Product(null, "Smartphone Samsung", 500.0, 15));
        Long id = product.getId();

        productRepository.deleteById(id);
        Optional<Product> foundProduct = productRepository.findById(id);
        assertThat(foundProduct.isPresent()).isFalse();
    }
}
