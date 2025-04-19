package com.example.ShopMasterDB.service;

import com.example.ShopMasterDB.model.NewProductDto;
import com.example.ShopMasterDB.model.ProductGuide;
import com.example.ShopMasterDB.repository.NewProductRepository;
import com.example.ShopMasterDB.repository.NewProductRepository;
import org.springframework.stereotype.Service;

@Service
public class NewProductService {
    private final NewProductRepository newProductRepository;
    public NewProductService(NewProductRepository newProductRepository){
        this.newProductRepository=newProductRepository;
    }
    public void createProduct(NewProductDto newProductDto) {
        if (newProductRepository.existsById(newProductDto.getId())) {
            throw new IllegalArgumentException("Продукт с ID " + newProductDto.getId() + " уже существует");
        }
        ProductGuide productGuide = new ProductGuide();
        productGuide.setId(newProductDto.getId());
        productGuide.setName(newProductDto.getName());
        productGuide.setPrice(newProductDto.getPrice());
        newProductRepository.save(productGuide);
    }
    public boolean exitsById(Integer id){
        return newProductRepository.existsById(id);
    }
}
