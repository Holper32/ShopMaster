package com.example.ShopMasterDB.repository;

import com.example.ShopMasterDB.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query(value = "select * from product where name = :name", nativeQuery = true)
    Optional <Product> findByProduct(@Param(value = "name") String product);

    @Query("Select p From Product p ORDER BY p.popularity DESC")
    List<Product> findTopPopularProducts();
}
