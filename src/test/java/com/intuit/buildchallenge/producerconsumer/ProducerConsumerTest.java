package com.intuit.buildchallenge.producerconsumer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProducerConsumerTest {
    @Test
    void testProducerConsumerFlow() throws InterruptedException {
        SharedQueue queue = new SharedQueue(2);
        int[] data = {10, 20, 30};

        Producer producer = new Producer(queue, data);
        Consumer consumer = new Consumer(queue, data.length);

        Thread pt = new Thread(producer);
        Thread ct = new Thread(consumer);

        pt.start();
        ct.start();

        pt.join();
        ct.join();

        assertEquals(3, consumer.getConsumedItems().size());
        assertEquals(10, consumer.getConsumedItems().get(0));
    }
}
