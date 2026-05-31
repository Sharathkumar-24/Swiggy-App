package fooddelivery.thread;

import fooddelivery.entity.OrderStatus;
import fooddelivery.entity.Orders;
import fooddelivery.repository.OrderRepository;
import fooddelivery.service.OrderQueueService;
import org.springframework.beans.factory.annotation.Autowired;

public class RestaurantProcessor implements Runnable {

    private final OrderQueueService orderQueueService;
    @Autowired
    private OrderRepository orderRepository;

    public RestaurantProcessor(OrderQueueService orderQueueService) {
        this.orderQueueService = orderQueueService;
    }

    @Override
    public void run() {

        while(true) {

            try {

                Orders order = orderQueueService.takeOrder();

                order.setStatus(OrderStatus.PREPARING);

                System.out.println(
                    "Preparing Order : " + order.getId()
                );

                Thread.sleep(5000);

                order.setStatus(OrderStatus.OUT_FOR_DELIVERY);

                System.out.println(
                    "Out For Delivery : " + order.getId()
                );

                Thread.sleep(3000);

                order.setStatus(OrderStatus.DELIVERED);

                System.out.println(
                    "Delivered : " + order.getId()
                );

                orderRepository.save(order);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}