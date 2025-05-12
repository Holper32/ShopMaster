package com.example.ShopMasterDB.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;


@Entity
@Table(name = "sale")
public class Sales {
    @Id
    private Long id;
    private String name;
    private int count;
    private int price;
    private LocalDateTime date;

    public Sales(){

    }

    public Sales(Long id, String name, int count, int price, LocalDateTime date) {
        this.id = id;
        this.name = name;
        this.count = count;
        this.price = price;
        this.date = date;
    }




    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }


    @Override
    public String toString() {
        return "Sales{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", count=" + count +
                ", price=" + price +
                ", date=" + date +
                '}';
    }
}
