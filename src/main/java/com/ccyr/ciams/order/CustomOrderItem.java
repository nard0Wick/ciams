package com.ccyr.ciams.order;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity 
@Table(name = "custom_order_items")
public class CustomOrderItem extends OrderItem{
    @Column(nullable = false, length = 100)
    private String productName;
    @Column(length = 400)
    private String specifications;
    @Column(nullable = false, length = 100)
    private String model;

    protected CustomOrderItem() {}

    public CustomOrderItem(Order order, int quantity, ItemStatus itemStatus, String productName, String specifications, String model){
        super(order, quantity, itemStatus);
        this.productName = productName;
        this.specifications = specifications;
        this.model = model;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getSpecifications() {
        return specifications;
    }

    public void setSpecifications(String specifications) {
        this.specifications = specifications;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public ItemType getItemType() {
       return ItemType.CUSTOM;
    }

    
}
