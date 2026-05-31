package fooddelivery.service;

import fooddelivery.entity.Orders;
import org.springframework.stereotype.Service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class OrderQueueService {

    private final BlockingQueue<Orders> queue =
            new LinkedBlockingQueue<>();

    public void addOrder(Orders order)
            throws InterruptedException {

        queue.put(order);
    }

    public Orders takeOrder()
            throws InterruptedException {

        return queue.take();
    }
}