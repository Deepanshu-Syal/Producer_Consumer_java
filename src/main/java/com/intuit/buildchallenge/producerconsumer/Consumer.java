package com.intuit.buildchallenge.producerconsumer;

import java.util.ArrayList;
import java.util.List;

public class Consumer implements Runnable {
    private final SharedQueue sharedQueue;
    private final List<Integer> destination = new ArrayList<>();
    private final int itemCount;

    public Consumer(SharedQueue sharedQueue, int itemCount) {
        this.sharedQueue = sharedQueue;
        this.itemCount = itemCount;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < itemCount; i++) {
                int item = sharedQueue.consume();
                destination.add(item);
                System.out.println("Consumed: " + item);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public List<Integer> getConsumedItems() {
        return destination;
    }
}
