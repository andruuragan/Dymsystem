package com.example.dymsystem;

public class CartItem {

    private final Product product;
    private int quantity;

    // Индивидуальные изменения для этой позиции
    private String customName;
    private Double customPrice;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Эффективное название
    public String getName() {
        return customName != null
                ? customName
                : product.getName();
    }

    // Эффективная цена
    public double getPrice() {
        return customPrice != null
                ? customPrice
                : product.getPrice();
    }

    public void setCustomName(String name) {
        if (name == null || name.equals(product.getName())) {
            customName = null;
        } else {
            customName = name;
        }
    }

    public void setCustomPrice(Double price) {
        if (price == null || Double.compare(price, product.getPrice()) == 0) {
            customPrice = null;
        } else {
            customPrice = price;
        }
    }

    public boolean hasCustomOverrides() {
        return customName != null || customPrice != null;
    }

    public double getTotal() {
        return getPrice() * quantity;
    }
}
