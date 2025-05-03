package com.example.ShopMasterDB.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "product_guide")
public class ProductGuide {
    private Long id;
    private String name;
    @NotNull(message = "Price cannot be null")
    private int price;;
    public ProductGuide(Long id, String name, int price){
        this.id=id;
        this.name=name;
        this.price=price;
    }
    public ProductGuide(){
    };
    @Id
    public Long getId() {
        return id;
    }
    public int getPrice() {
        return price;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setId(Long id) {
        this.id = id;
    }



    public void setPrice(int price) {
        this.price = price;
    }
}
