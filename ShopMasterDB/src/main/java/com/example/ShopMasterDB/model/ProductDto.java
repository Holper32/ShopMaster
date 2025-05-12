package com.example.ShopMasterDB.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProductDto {

    @NotBlank(message = "Имя не может быть пустым")
    private String name;

    @NotNull(message = "количество должно быть написано")
    @Positive(message = "только положительные числа")
    private int count;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount( int count) {
        this.count = count;
    }
}
