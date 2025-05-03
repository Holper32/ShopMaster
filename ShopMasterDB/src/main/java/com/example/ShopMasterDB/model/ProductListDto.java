package com.example.ShopMasterDB.model;

import jakarta.validation.Valid;
import java.util.List;

import java.util.ArrayList;

public class ProductListDto {
    @Valid
    private List<ProductDto> productDtoList=new ArrayList<>();

    public @Valid List<ProductDto> getProducts() {
        return productDtoList;
    }
    public void setProducts(@Valid List<ProductDto> productDtoList) {
        this.productDtoList = productDtoList;
    }
}
