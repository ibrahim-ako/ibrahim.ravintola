package com.ibrahim.ravintola.repository;

import com.ibrahim.ravintola.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
