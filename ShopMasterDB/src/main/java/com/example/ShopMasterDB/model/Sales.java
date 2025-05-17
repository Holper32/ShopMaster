package com.example.ShopMasterDB.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sale")
public class Sales {

    @Column(name = "id") // соответствует столбцу id в БД
    private Long productId;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_s") // соответствует столбцу id_S в БД
    private Long id_S;

    @Column(name = "name") // соответствует столбцу name в БД
    private String name;

    @Column(name = "count") // соответствует столбцу count в БД
    private int count;

    @Column(name = "price") // соответствует столбцу price в БД
    private int price;

    @Column(name = "date") // соответствует столбцу date в БД
    private LocalDateTime date;

    public Sales() {
    }

    public Sales(Long productId, Long id_S, String name, int count, int price, LocalDateTime date) {
        this.productId = productId;
        this.id_S = id_S;
        this.name = name;
        this.count = count;
        this.price = price;
        this.date = date;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getId_S() {
        return id_S;
    }

    public void setId_S(Long id_S) {
        this.id_S = id_S;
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

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}