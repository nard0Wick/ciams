package com.ccyr.ciams.product;

import com.ccyr.ciams.utils.base.BaseAuditEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "products")
public class Product extends BaseAuditEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;
    @Column(nullable = false, length = 400)
    private String description;
    @Column(nullable = false, length = 100, unique = true)
    private String model;
    // @Column(nullable = false, length = 40, unique = true)
    // private String sn;
    @Column(columnDefinition = "INTEGER NOT NULL DEFAULT 0 CHECK(available_quantity >= 0)")
    private int availableQuantity;
    @Column(nullable = false)
    private boolean isActive = true;


    // @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // @JoinColumn(name = "department_id", nullable = false)
    // private Department department;

    @Version 
    private Long version;

    protected Product() {
    }

    public Product(String name, String description, String model, int availableQuantity,
            boolean isActive) {
        this.name = name;
        this.description = description;
        this.model = model;
        this.availableQuantity = availableQuantity;
        this.isActive = isActive;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
    

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", model=" + model + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        return id != null && id.equals(((Product)obj).id);
    }

    
}
