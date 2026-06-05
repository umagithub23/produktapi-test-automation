package com.example.produktapi.service;

import com.example.produktapi.exception.EntityNotFoundException;
import com.example.produktapi.model.Product;
import com.example.produktapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ProductServiceTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductService productService;

    @Test
    void updateProduct_shouldResaveExistingProduct_whenProductExists() {
        // Arrange
        Product existingProduct = saveProductInDb();
        Product updatedProduct = new Product("Updated Laptop", 5000.0, "Computers", "New description", null);

        // Act
        Product result = productService.updateProduct(updatedProduct, existingProduct.getId());

        // Assert
        assertNotNull(result);
        assertEquals(existingProduct.getId(), result.getId());

        assertEquals("Laptop", result.getTitle());
        assertEquals(1000.0, result.getPrice());
        assertEquals("Electronics", result.getCategory());
        assertEquals("Old description", result.getDescription());

        System.out.println("Product re-saved without applying updates!");
    }

    @Test
    void updateProduct_shouldThrowException_whenProductDoesNotExist() {
        // Arrange
        Product updatedProduct = new Product();
        int nonExistingProductId = 88;

        // Act & Assert
        assertThrows(EntityNotFoundException.class,
                () -> productService.updateProduct(updatedProduct, nonExistingProductId));

        System.out.println("EntityNotFoundException - Product does not exist!");
    }

    @Test
    void updateProduct_shouldThrowException_whenProductIdIsInvalid() {
        // Arrange
        Product updatedProduct = new Product();

        // Act & Assert
        assertThrows(EntityNotFoundException.class,
                () -> productService.updateProduct(updatedProduct, 0));
        assertThrows(EntityNotFoundException.class,
                () -> productService.updateProduct(updatedProduct, -1));

        System.out.println("EntityNotFoundException - Product Id is invalid!");
    }

    private Product saveProductInDb() {
        Product newProduct = new Product("Laptop", 1000.0, "Electronics", "Old description", null);
        return productRepository.save(newProduct);
    }
}
