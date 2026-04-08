package com.ibrahim.ravintola.controller;

import com.ibrahim.ravintola.model.MenuItem;
import com.ibrahim.ravintola.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final MenuItemService menuItemService;

    public AdminController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @GetMapping("/menu")
    public String showAdminMenu(Model model,
                                @ModelAttribute("successMessage") String successMessage,
                                @ModelAttribute("errorMessage") String errorMessage) {

        model.addAttribute("menuItems", menuItemService.findAll());

        if (!model.containsAttribute("menuItem")) {
            model.addAttribute("menuItem", new MenuItem());
        }

        return "admin";
    }

    @PostMapping("/menu")
    public String addMenuItem(
            @Valid @ModelAttribute("menuItem") MenuItem menuItem,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("menuItems", menuItemService.findAll());
            return "admin";
        }

        menuItemService.save(menuItem);
        redirectAttributes.addFlashAttribute("successMessage", "Annos lisätty onnistuneesti!");
        return "redirect:/admin/menu";
    }

    @GetMapping("/menu/delete/{id}")
    public String deleteMenuItem(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {

        menuItemService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Annos poistettu onnistuneesti!");
        return "redirect:/admin/menu";
    }

    @GetMapping("/menu/edit/{id}")
    public String editMenuItem(@PathVariable Long id, Model model) {
        MenuItem item = menuItemService.findById(id);
        model.addAttribute("menuItem", item);
        return "edit-menu-item";
    }

    @PostMapping("/menu/update/{id}")
    public String updateMenuItem(
            @PathVariable Long id,
            @Valid @ModelAttribute("menuItem") MenuItem menuItem,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "edit-menu-item";
        }

        menuItem.setId(id);
        menuItemService.save(menuItem);

        redirectAttributes.addFlashAttribute("successMessage", "Annos päivitetty onnistuneesti!");
        return "redirect:/admin/menu";
    }
}
