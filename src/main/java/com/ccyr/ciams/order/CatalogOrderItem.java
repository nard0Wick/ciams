package com.ccyr.ciams.order;

import com.ccyr.ciams.product.Product;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name = "catalog_order_items")
public class CatalogOrderItem extends OrderItem{
    // @OneToOne(optional = false)
    // @Id
    // private OrderItem orderItem;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false) 
    private Product product;

    protected CatalogOrderItem() {}

    public CatalogOrderItem(Order order, int quantity, ItemStatus itemStatus, Product product) {
        super(order, quantity, itemStatus);
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public ItemType getItemType() {
        return ItemType.CATALOG;
    }


}
