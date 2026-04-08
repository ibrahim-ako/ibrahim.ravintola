package com.ibrahim.ravintola.controller;

import com.ibrahim.ravintola.service.MenuItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RavintolaController {

    private final MenuItemService menuItemService;

    public RavintolaController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @GetMapping("/")
    public String showMenu(Model model) {
        model.addAttribute("menuItems", menuItemService.findAll());
        return "index";
    }
}
