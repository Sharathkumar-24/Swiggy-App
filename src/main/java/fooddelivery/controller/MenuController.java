package fooddelivery.controller;

import fooddelivery.entity.MenuItem;

import fooddelivery.service.MenuService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @PostMapping("/add")
    public String addMenuItem(
            @RequestBody MenuItem menuItem) {

        menuService.addMenuItem(menuItem);

        return "Item Added Successfully";
    }

    @PutMapping("/updateQuantity/{id}")
    public MenuItem updateQuantity(
            @PathVariable Long id,
            @RequestParam int quantity) {

        return menuService
                .updateQuantity(id, quantity);
    }

    @GetMapping
    public List<MenuItem> getAllMenuItems() {

        return menuService.getAllMenuItems();
    }
}