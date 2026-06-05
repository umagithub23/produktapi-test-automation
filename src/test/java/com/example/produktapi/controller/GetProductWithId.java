package com.example.produktapi.controller;

import com.example.produktapi.model.Product;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;


@SpringBootTest
@Transactional
@Sql("classpath:data.sql")
public class GetProductWithId {

    @Autowired
    private ProductController controller;

    @Test
    void getProductById1() {
        ResponseEntity<Product> response = controller.getProductById(1);
        assertNotNull(response.getBody());
        assertEquals("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
                response.getBody().getTitle());
    }

    @Test
    void getProductById7() {
        ResponseEntity<Product> response = controller.getProductById(7);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(7, response.getBody().getId());


    }


}


