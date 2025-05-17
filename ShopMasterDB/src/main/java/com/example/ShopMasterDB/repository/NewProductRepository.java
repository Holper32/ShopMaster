package com.example.ShopMasterDB.repository;

import com.example.ShopMasterDB.model.ProductGuide;
import com.example.ShopMasterDB.model.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NewProductRepository extends JpaRepository<ProductGuide,Long> {
    Optional<ProductGuide> findById(Long id);
    Optional<ProductGuide> findByName(String name);



    @Override
    boolean existsById(@NotBlank(message = "Username is required") Long id);
}
