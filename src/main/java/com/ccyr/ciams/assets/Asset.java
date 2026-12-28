package com.ccyr.ciams.assets;

import com.ccyr.ciams.department.Department;
import com.ccyr.ciams.product.Product;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "assets")
public class Asset {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "product_id", nullable = false)
    private Product product;
    @Column (nullable = false, length = 40, unique = true)
    private String sn;
    @Enumerated(EnumType.STRING)
    @Column (nullable = false, length = 20)
    private AssetStatus assetStatus = AssetStatus.AVAILABLE;
    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "department_id", nullable = false)
    private Department department;
    
    protected Asset(){}

    public Asset(Product product, String sn, AssetStatus assetStatus, Department department) {
        this.product = product;
        this.sn = sn;
        this.assetStatus = assetStatus;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public AssetStatus getAssetStatus() {
        return assetStatus;
    }

    public void setAssetStatus(AssetStatus assetStatus) {
        this.assetStatus = assetStatus;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Asset [id=" + id + ", sn=" + sn + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((sn == null) ? 0 : sn.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Asset other = (Asset) obj;
        if (sn == null) {
            if (other.sn != null)
                return false;
        } else if (!sn.equals(other.sn))
            return false;
        return true;
    }

    
}
