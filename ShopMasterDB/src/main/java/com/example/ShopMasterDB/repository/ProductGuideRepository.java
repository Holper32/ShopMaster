package com.example.ShopMasterDB.repository;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.model.ProductDto;
import com.example.ShopMasterDB.model.ProductGuide;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductGuideRepository extends JpaRepository<ProductGuide, Long> {
    Optional<ProductGuide> findByName(String name);
    boolean existsByName(String name);
}
