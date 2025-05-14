package com.example.ShopMasterDB.service;

import com.example.ShopMasterDB.model.Product;
import com.example.ShopMasterDB.model.Sales;
import com.example.ShopMasterDB.repository.SalesRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class SalesService {

    private final SalesRepository salesRepository;
    public SalesService(SalesRepository salesRepository){
        this.salesRepository = salesRepository;
    }
    //функция поиска по названию товоара
    public List<Sales> findByName(String name) {
        return salesRepository.findAllByName(name);
    }
    //поиск с игнором регистра
    public List<Sales> findByNameContaining(String name){
        return salesRepository.findByNameContainingIgnoreCase(name);
    }
    //поиск по айди
    public Optional<Sales> findById(Long id){
        return salesRepository.findById(id);
    }
    //поиск по дате
    public List<Sales> findByDate(LocalDateTime dateTime) {
        return salesRepository.findByDate(dateTime);
    }
}

