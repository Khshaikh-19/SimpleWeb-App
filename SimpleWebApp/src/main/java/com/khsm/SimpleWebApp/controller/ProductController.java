package com.khsm.SimpleWebApp.controller;

import com.khsm.SimpleWebApp.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    // In-memory product list for demonstration
    private List<Product> productList = new ArrayList<>();

    // GET all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productList;
    }

    // POST - Add a new product
    @PostMapping
    public String addProduct(@RequestBody Product product) {
        productList.add(product);
        return "Product added successfully.";
    }

    // PUT - Update a product by ID
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
        for (Product product : productList) {
            if (product.getId() == id) {
                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());
                return "Product updated successfully.";
            }
        }
        return "Product not found.";
    }

    // DELETE - Remove product by ID
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        for (Product product : productList) {
            if (product.getId() == id) {
                productList.remove(product);
                return "Product deleted successfully.";
            }
        }
        return "Product not found.";
    }
}
