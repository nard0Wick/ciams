package com.ccyr.ciams.order.dtos;

import java.util.List;

import com.ccyr.ciams.order.ItemStatus;
import com.ccyr.ciams.order.ItemType;
import com.ccyr.ciams.order.OrderStatus;

public record OrderResponse (
    Long id,
    String description,
    OrderStatus orderStatus,
    Long userId,
    Long buildingId,
    List<OrderItemResponse> items
){
    public record OrderItemResponse(
        Long id,
        int quantity,
        ItemStatus itemStatus,
        ItemType itemType,
        Long productId,
        String productName,
        String productModel
    ){}
}
