package fooddelivery.service;

import fooddelivery.entity.MenuItem;

import fooddelivery.repository.MenuRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    public MenuItem addMenuItem(
            MenuItem menuItem) {

        menuItem.setAvailable(true);

        return menuRepository.save(menuItem);
    }

    public MenuItem updateQuantity(
            Long id,
            int quantity) {

        MenuItem menuItem =

                menuRepository.findById(id)

                        .orElseThrow(() ->

                                new RuntimeException(
                                        "Menu Item Not Found"
                                )
                        );

        menuItem.setQuantity(quantity);

        if(quantity > 0) {

            menuItem.setAvailable(true);
        }

        else {

            menuItem.setAvailable(false);
        }

        return menuRepository.save(menuItem);
    }

    public List<MenuItem> getAllMenuItems() {

        return menuRepository.findAll();
    }
}