package com.akshay.StoreMaster.service;

import com.akshay.StoreMaster.Constants.OrderStatus;
import com.akshay.StoreMaster.dto.OrderResponseDTO;

import java.util.List;

public interface OrderService {
    OrderResponseDTO placeOrder(Long userId);

    OrderResponseDTO updateOrderStatus(Long uerId, OrderStatus orderStatus);

    List<OrderResponseDTO> getMyOrders(Long orderId);

    List<OrderResponseDTO> getAllOrders();
}
