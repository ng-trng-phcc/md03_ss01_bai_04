package com.example.productmanagement.service;

import com.example.productmanagement.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    List<Product> productList = new ArrayList<>();

    public ProductService() {
        productList.add(new Product(1L, "Laptop", 15000000.0));
        productList.add(new Product(2L, "Chuột không dây", 500000.0));
        productList.add(new Product(3L, "Bàn phím cơ", 1200000.0));
    }

    public List<Product> getAllProducts() {
        return productList;
    }

}
