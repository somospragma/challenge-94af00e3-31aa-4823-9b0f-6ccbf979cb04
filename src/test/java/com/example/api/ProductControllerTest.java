package com.example.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ProductControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testCreateProduct() {
        Product product = new Product(null, "Test Product", 10.0, 100, "Test Category");
        ResponseEntity<Product> response = restTemplate.postForEntity("/products", product, Product.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody().getId());
    }

    @Test
    public void testGetProduct() {
        Product product = new Product(null, "Test Product", 10.0, 100, "Test Category");
        ResponseEntity<Product> createResponse = restTemplate.postForEntity("/products", product, Product.class);
        Long productId = createResponse.getBody().getId();
        ResponseEntity<Product> getResponse = restTemplate.getForEntity("/products/" + productId, Product.class);
        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertEquals(productId, getResponse.getBody().getId());
    }

    @Test
    public void testUpdateProduct() {
        Product product = new Product(null, "Test Product", 10.0, 100, "Test Category");
        ResponseEntity<Product> createResponse = restTemplate.postForEntity("/products", product, Product.class);
        Long productId = createResponse.getBody().getId();
        Product updatedProduct = new Product(productId, "Updated Product", 20.0, 200, "Updated Category");
        ResponseEntity<Product> updateResponse = restTemplate.put("/products/" + productId, updatedProduct, Product.class);
        assertEquals(HttpStatus.OK, updateResponse.getStatusCode());
        assertEquals(updatedProduct.getName(), updateResponse.getBody().getName());
    }

    @Test
    public void testDeleteProduct() {
        Product product = new Product(null, "Test Product", 10.0, 100, "Test Category");
        ResponseEntity<Product> createResponse = restTemplate.postForEntity("/products", product, Product.class);
        Long productId = createResponse.getBody().getId();
        ResponseEntity<Void> deleteResponse = restTemplate.delete("/products/" + productId);
        assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());
        ResponseEntity<Product> getResponse = restTemplate.getForEntity("/products/" + productId, Product.class);
        assertEquals(HttpStatus.NOT_FOUND, getResponse.getStatusCode());
    }
}