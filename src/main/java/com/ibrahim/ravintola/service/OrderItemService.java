package com.ibrahim.ravintola.service;

import com.ibrahim.ravintola.model.OrderItem;
import com.ibrahim.ravintola.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public OrderItem save(OrderItem item) {
        return orderItemRepository.save(item);
    }
}
