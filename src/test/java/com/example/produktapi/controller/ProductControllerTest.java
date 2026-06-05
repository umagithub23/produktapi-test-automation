package com.example.produktapi.controller;

import com.example.produktapi.ProduktapiApplication;
import com.example.produktapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest(classes = ProduktapiApplication.class)
class ProductControllerTest {

    @Autowired
    private ProductController productController;

    @Test
    void shouldGetAllCategories(){
        // Arrange

        // Act
        ResponseEntity<List<String>> response = productController.getAllCategories();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());

        List<String> categories = response.getBody();
        assertNotNull(categories);
        assertEquals(4, categories.size());

        assertTrue(categories.contains("men's clothing"));
        assertTrue(categories.contains("women's clothing"));
        assertTrue(categories.contains("electronics"));
        assertTrue(categories.contains("jewelery"));
    }

    @Test
    void shouldGetProductsByCategoryJewelery() {
        // Arrange
        String category = "jewelery";

        // Act
        ResponseEntity<List<Product>> response = productController.getProductsByCategory(category);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());

        List<Product> products = response.getBody();
        assertNotNull(products);
        assertEquals(4, products.size());

        for (Product product : products) {
            assertEquals("jewelery", product.getCategory());
        }
    }
}