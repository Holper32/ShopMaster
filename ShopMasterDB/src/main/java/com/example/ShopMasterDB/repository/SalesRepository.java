package com.example.ShopMasterDB.repository;

import com.example.ShopMasterDB.model.Sales;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SalesRepository extends JpaRepository<Sales, Long> {

    List<Sales> findAllByName(String name);
    List<Sales> findByNameContainingIgnoreCase(String name);
    Optional<Sales> findById(Long id);
    List<Sales> findByDate(LocalDateTime dateTime);
}
