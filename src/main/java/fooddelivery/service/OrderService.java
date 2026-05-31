package fooddelivery.service;

import fooddelivery.entity.MenuItem;
import fooddelivery.entity.OrderStatus;
import fooddelivery.entity.Orders;

import fooddelivery.repository.MenuRepository;
import fooddelivery.repository.OrderRepository;

import jakarta.persistence.ManyToOne;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @ManyToOne
    private MenuItem menuItem;

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private DeliverySimulationService
            deliverySimulationService;


    public Orders placeOrder(Orders order)
            throws InterruptedException {

        MenuItem menuItem =

                menuRepository.findById(

                        order.getMenuItem().getId()

                ).orElseThrow(() ->

                        new RuntimeException(
                                "Menu Item Not Found"
                        )
                );

        if(menuItem.getQuantity()
                < order.getQuantity()) {

            throw new RuntimeException(
                    "Insufficient Quantity"
            );
        }

        menuItem.setQuantity(

                menuItem.getQuantity()
                        - order.getQuantity()
        );

        if(menuItem.getQuantity() == 0) {

            menuItem.setAvailable(false);
        }

        order.setStatus(OrderStatus.PLACED);

        order.setTotalPrice(

                menuItem.getPrice()
                        * order.getQuantity()
        );

        Orders savedOrder =
                orderRepository.save(order);

        deliverySimulationService
                .startDeliveryProcess(savedOrder);

        return savedOrder;
    }

    public List<Orders> getAllOrders() {

        return orderRepository.findAll();
    }

    public Orders cancelOrder(Long id) {

        Orders order =

                orderRepository.findById(id)

                        .orElseThrow(() ->

                                new RuntimeException(
                                        "Order Not Found"
                                )
                        );

        order.setStatus(
                OrderStatus.CANCELLED
        );

        return orderRepository.save(order);
    }
}