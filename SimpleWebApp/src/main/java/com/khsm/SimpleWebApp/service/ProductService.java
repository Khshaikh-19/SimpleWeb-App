package com.khsm.SimpleWebApp.service;

import com.khsm.SimpleWebApp.model.Product;

import java.util.Arrays;
import java.util.List;

public class ProductService {
List<Product> products=Arrays.asList(
        new Product(),
        new Product()
);
    public List<Product> get(){
        return products;
    }
}
