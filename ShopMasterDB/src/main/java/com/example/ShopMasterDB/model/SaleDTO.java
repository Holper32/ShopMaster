package com.example.ShopMasterDB.model;

public class SaleDTO {
    private String product;
    private int count;

    // Конструктор по умолчанию
    public SaleDTO() {
    }

    // Конструктор с параметрами
    public SaleDTO(String product, int count) {
        this.product = product;
        this.count = count;
    }

    // Геттеры и сеттеры
    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}