package com.ibrahim.ravintola.repository;

import com.ibrahim.ravintola.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}
