package com.ibrahim.ravintola.repository;

import com.ibrahim.ravintola.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
