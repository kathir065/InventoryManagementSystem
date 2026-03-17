package com.inventory.model;

public class Transaction {

    private int id;
    private int productId;
    private String type;
    private int quantity;

    public Transaction(){}

    public Transaction(int productId,String type,int quantity){
        this.productId=productId;
        this.type=type;
        this.quantity=quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }
}