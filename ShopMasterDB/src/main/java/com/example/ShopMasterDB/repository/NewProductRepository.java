package com.example.ShopMasterDB.repository;

import com.example.ShopMasterDB.model.ProductGuide;
import com.example.ShopMasterDB.model.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NewProductRepository extends JpaRepository<ProductGuide,Integer> {
    Optional<ProductGuide> findById(int id);
    @Override
    boolean existsById(@NotBlank(message = "Username is required") Integer id);
}
