package com.example.ShopMasterDB.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProductGuide {
    private int id;
    private  String name;
    private int price;
    public ProductGuide(int id, String name, int price){
        this.id=id;
        this.name=name;
        this.price=price;
    }
    public ProductGuide(){
    };
    @Id
    public int getId() {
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
    public void setId(int id) {
        this.id = id;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
