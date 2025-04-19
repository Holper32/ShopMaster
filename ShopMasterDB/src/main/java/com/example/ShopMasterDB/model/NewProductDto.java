package com.example.ShopMasterDB.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class NewProductDto {
    @NotNull(message = "Id не может быть пустым")
    @Positive(message = "это должно быть положительное число")
    private int id;

    @NotBlank(message = "Имя не может быть пустым")
    @Size(max = 20, message = "слишком длинное имя сократи")
    private String name;

    @NotNull(message = "цена должна быть написана")
    @Positive(message = "цена должна быть положительным числом")
    private int price;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
