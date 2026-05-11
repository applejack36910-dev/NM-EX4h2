package com.example.demo.controller;

import com.example.demo.entity.Product;

import com.example.demo.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/products")

public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product addProduct(@RequestBody Product product) {

        return productService.saveProduct(product);

    }

    @GetMapping
    public List<Product> getProducts(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "id") String sort

    ) {

        return productService.getProductsWithPaginationAndSorting(
                page,
                size,
                sort
        );

    }

}