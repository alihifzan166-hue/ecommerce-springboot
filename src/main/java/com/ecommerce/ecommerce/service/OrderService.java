package com.ecommerce.ecommerce.service;

import com.ecommerce.ecommerce.entity.Order;
import java.util.List;

public interface OrderService {

    Order placeOrder(Order order);

    List<Order> getAllOrders();

    Order getOrderById(Long id);
}