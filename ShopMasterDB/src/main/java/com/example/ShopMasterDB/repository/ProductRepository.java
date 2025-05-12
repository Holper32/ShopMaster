package com.example.ShopMasterDB.repository;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.model.ProductGuide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByName(String name);
    
    List<Product> findAll(Sort sort);
    //Поиск по навзанию товара
    List<Product> findAllByName(String name);
    //Поиск по названию при совпадении без регистра
    List<Product> findByNameContainingIgnoreCase(String name);
    //Поиск по ID
    Optional<Product> findById(Long id);
}

