package com.intuit.buildchallenge.producerconsumer;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class SharedQueue {
    private final BlockingQueue<Integer> queue;

    public SharedQueue(int capacity) {
        this.queue = new ArrayBlockingQueue<>(capacity);
    }

    public void produce(int item) throws InterruptedException {
        queue.put(item); // blocks if queue is full
    }

    public int consume() throws InterruptedException {
        return queue.take(); // blocks if queue is empty
    }
}
