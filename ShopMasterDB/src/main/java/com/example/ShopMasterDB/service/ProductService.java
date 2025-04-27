package com.example.ShopMasterDB.service;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.repository.ProductRepository;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll(String sortBy, String direction) {
        Sort sort = Sort.by(
                Sort.Direction.fromString(direction), // Направление (asc/desc)
                sortBy // Поле для сортировки (id, name, count, price)
        );
        return productRepository.findAll(sort);
    }

    }