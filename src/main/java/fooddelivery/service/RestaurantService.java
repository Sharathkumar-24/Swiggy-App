package fooddelivery.service;

import fooddelivery.entity.Restaurant;
import fooddelivery.entity.User;

import fooddelivery.repository.RestaurantRepository;
import fooddelivery.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private UserRepository userRepository;

    public Restaurant addRestaurant(
            Restaurant restaurant) {

        User owner =

                userRepository.findById(

                        restaurant
                                .getOwner()
                                .getId()

                ).orElseThrow(() ->

                        new RuntimeException(
                                "Owner Not Found"
                        )
                );

        restaurant.setOwner(owner);

        restaurant.setActive(true);

        return restaurantRepository
                .save(restaurant);
    }

    public List<Restaurant> getRestaurants() {

        return restaurantRepository.findAll();
    }
}