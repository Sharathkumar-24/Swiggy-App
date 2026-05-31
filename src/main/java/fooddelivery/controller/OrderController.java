package fooddelivery.controller;

import fooddelivery.entity.Orders;

import fooddelivery.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public String placeOrder(
            @RequestBody Orders order)
            throws InterruptedException {

        Orders savedOrder =
                orderService.placeOrder(order);

        return "Order Placed Successfully with Order Id : "
                + savedOrder.getId();
    }

    @GetMapping
    public List<Orders> getAllOrders() {

        return orderService.getAllOrders();
    }

    @PutMapping("/cancel/{id}")
    public Orders cancelOrder(
            @PathVariable Long id) {

        return orderService.cancelOrder(id);
    }
}