package com.ccyr.ciams.order.dtos;

import java.util.List;

import com.ccyr.ciams.order.ItemType;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateOrderRequest(
    @NotBlank(message = "Order description is required.")
    String description,
    @NotNull(message = "User id cannot be null.")
    Long userId,
    @NotNull(message = "Building id cannot be null.")
    Long buildingId,
    @NotEmpty (message = "Order must contain at least one item.")
    @Valid 
    List<OrderItem> items
) {
    public record OrderItem(
        @NotNull (message = "Item type is required.")
        ItemType itemType,
        @Positive(message = "Item quantity must be greater than zero.")
        int quantity,
        RequestCatalogOrderItem catalogItem,
        @Valid 
        RequestCustomOrderItem customItem
    ){
        public record RequestCatalogOrderItem(
            Long productId
        ){}

        public record RequestCustomOrderItem(
            @NotBlank(message = "Product name is required.")
            String productName,
            @NotBlank(message = "Product specs are required.")
            String specifications,
            @NotBlank(message = "Product model is required.")
            String model
        ){}
    }
} 
