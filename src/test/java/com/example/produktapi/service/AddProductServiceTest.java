package com.example.produktapi.service;

import com.example.produktapi.exception.BadRequestException;
import com.example.produktapi.model.Product;
import com.example.produktapi.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest                               //uses real DB(H2)
@Import(ProductService.class)

public class AddProductServiceTest {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductService productService;

    @BeforeEach
    void cleanDatabase(){
        productRepository.deleteAll();
    }

    @Test
    void addProduct_shouldSaveProduct_whenTitleDoesNotExist() {

        Product product = new Product();
        product.setTitle("Samsung Galaxy A16 5G smartphone 4/128GB");
        product.setCategory("Electronics");
        product.setPrice(50.0);


        Product savedProduct = productService.addProduct(product);


        assertNotNull(savedProduct.getId());
        assertEquals("Samsung Galaxy A16 5G smartphone 4/128GB", savedProduct.getTitle());
        assertEquals(1, productRepository.count());
    }

    @Test
    void addProduct_shouldThrowExpection_whenTitleAlreadyExists(){

        Product existingProduct = new Product();
        existingProduct.setTitle("Iphone 8");
        existingProduct.setCategory("Electronics");
        existingProduct.setPrice(15.0);

        productRepository.save(existingProduct);

        Product newProduct = new Product();
        newProduct.setTitle("Iphone 8");
        newProduct.setCategory("Electronics");
        newProduct.setPrice(15.0);


        BadRequestException exception = assertThrows(
                BadRequestException.class,
                () -> productService.addProduct(newProduct)
        );

        assertTrue(exception.getMessage().contains("Iphone 8"));
        assertEquals(1, productRepository.count());
    }
}
