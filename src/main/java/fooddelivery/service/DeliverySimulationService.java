package fooddelivery.service;

import fooddelivery.entity.OrderStatus;
import fooddelivery.entity.Orders;

import fooddelivery.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

@Service
public class DeliverySimulationService {

    @Autowired
    private OrderRepository orderRepository;

    public void startDeliveryProcess(
            Orders order) {

        Thread deliveryThread = new Thread(() -> {

            try {

                Thread.sleep(5000);

                order.setStatus(
                        OrderStatus.ACCEPTED
                );

                orderRepository.save(order);

                Thread.sleep(5000);

                order.setStatus(
                        OrderStatus.PREPARING
                );

                orderRepository.save(order);

                Thread.sleep(5000);

                order.setStatus(
                        OrderStatus.OUT_FOR_DELIVERY
                );

                orderRepository.save(order);

                Thread.sleep(5000);

                order.setStatus(
                        OrderStatus.DELIVERED
                );

                orderRepository.save(order);

            }

            catch (Exception e) {

                e.printStackTrace();
            }
        });

        deliveryThread.start();
    }
}