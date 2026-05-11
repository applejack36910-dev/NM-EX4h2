package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.*;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product saveProduct(Product product) {

        return productRepository.save(product);

    }

    public List<Product> getProductsWithPaginationAndSorting
            (int page, int size, String sortField) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortField).ascending()
                );

        Page<Product> pageResult =
                productRepository.findAll(pageable);

        return pageResult.getContent();
    }
}
