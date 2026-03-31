package com.example.demo.model;

import java.io.Serializable;

public class CartItem implements Serializable {
    private Long productId;
    private String productName;
    private Double price;
    private int quantity;
    private String imageFileName;

    public CartItem() {}

    public CartItem(Long productId, String productName, Double price, int quantity, String imageFileName) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.imageFileName = imageFileName;
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }

    public Double getSubtotal() {
        return price * quantity;
    }
}
