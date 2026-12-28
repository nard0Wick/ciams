package com.ccyr.ciams.product.mapper;

import com.ccyr.ciams.product.Product;
import com.ccyr.ciams.product.dtos.CreateProductRequest;
import com.ccyr.ciams.product.dtos.ProductResponse;

public class ProductMapper {
    public static Product createProductRequestToProduct(CreateProductRequest createProductRequest) {
        return new Product(
                createProductRequest.name(),
                createProductRequest.description(),
                createProductRequest.model(),
                (createProductRequest.assets() != null) ? createProductRequest.assets().size() : 0,
                createProductRequest.isActive());

    }

    public static ProductResponse productToProductResponse(Product product){
        return new ProductResponse(
            product.getId(), 
            product.getName(), 
            product.getDescription(), 
            product.getModel(), 
            product.getAvailableQuantity(), 
            product.isActive(), product.getCreatedAt(), 
            product.getUpdatedAt());
    }

}
