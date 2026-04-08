package com.ibrahim.ravintola.controller;

import com.ibrahim.ravintola.model.Order;
import com.ibrahim.ravintola.model.OrderItem;
import com.ibrahim.ravintola.model.MenuItem;
import com.ibrahim.ravintola.service.OrderService;
import com.ibrahim.ravintola.service.MenuItemService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class OrderController {

    private final OrderService orderService;
    private final MenuItemService menuItemService;

    public OrderController(OrderService orderService, MenuItemService menuItemService) {
        this.orderService = orderService;
        this.menuItemService = menuItemService;
    }

    // 🔥 ADMIN – NÄYTÄ TILAUKSET
    @GetMapping("/admin/orders")
    public String showOrders(Model model) {
        model.addAttribute("orders", orderService.findAll());
        model.addAttribute("menuItems", menuItemService.findAll()); // TÄRKEÄ
        return "admin-orders";
    }

    // 🔥 ASIAKAS – LUO TILAUS
    @PostMapping("/orders/create")
    public String createOrder(
            @RequestParam("itemIds") List<Long> itemIds,
            @RequestParam("quantities") List<Integer> quantities,
            @RequestParam("customerName") String customerName,
            Model model
    ) {
        if (itemIds == null || itemIds.isEmpty()) {
            model.addAttribute("orderError", "Valitse vähintään yksi annos.");
            model.addAttribute("menuItems", menuItemService.findAll());
            return "index";
        }

        Order order = new Order();
        order.setCustomerName(customerName);

        List<OrderItem> orderItems = new ArrayList<>();

        for (int i = 0; i < itemIds.size(); i++) {
            Long itemId = itemIds.get(i);
            Integer qty = quantities.get(i);

            if (qty <= 0) continue;

            MenuItem menuItem = menuItemService.findById(itemId);

            OrderItem orderItem = new OrderItem();
            orderItem.setMenuItem(menuItem);
            orderItem.setQuantity(qty);
            orderItem.setOrder(order);

            orderItems.add(orderItem);
        }

        order.setItems(orderItems);
        orderService.save(order);

        model.addAttribute("orderSuccess", "Tilaus vastaanotettu!");
        model.addAttribute("menuItems", menuItemService.findAll());

        return "index";
    }

    // 🔥 ADMIN – PÄIVITÄ TILAUKSEN STATUS
    @GetMapping("/admin/orders/status/{id}/{status}")
    public String updateStatus(@PathVariable Long id, @PathVariable String status) {
        Order order = orderService.findById(id);
        order.setStatus(status);
        orderService.save(order);
        return "redirect:/admin/orders";
    }
}
