package fooddelivery.controller;

import fooddelivery.entity.Restaurant;

import fooddelivery.service.RestaurantService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @PostMapping("/add")
    public Restaurant addRestaurant(
            @RequestBody Restaurant restaurant) {

        return restaurantService
                .addRestaurant(restaurant);
    }

    @GetMapping
    public List<Restaurant> getRestaurants() {

        return restaurantService
                .getRestaurants();
    }
}