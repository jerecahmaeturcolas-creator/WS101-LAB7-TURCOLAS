package com.TURCOLAS.LAB07;

public class Product {

    private Long id;
    private String name;
    private Double price;

    public Product() {
        super();
    }

    public Product(Long prodId, String prodName, Double prodPrice) {
        this.id = prodId;
        this.name = prodName;
        this.price = prodPrice;
    }

    // --- GETTERS ---
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    // --- SETTERS ---
    public void setId(Long prodId) {
        this.id = prodId;
    }

    public void setName(String prodName) {
        this.name = prodName;
    }

    public void setPrice(Double prodPrice) {
        this.price = prodPrice;
    }
}
