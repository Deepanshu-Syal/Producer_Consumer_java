package com.intuit.buildchallenge.producerconsumer;

public class Producer implements Runnable {
    private final SharedQueue sharedQueue;
    private final int[] sourceData;

    public Producer(SharedQueue sharedQueue, int[] sourceData) {
        this.sharedQueue = sharedQueue;
        this.sourceData = sourceData;
    }

    @Override
    public void run() {
        try {
            for (int item : sourceData) {
                System.out.println("Produced: " + item);
                sharedQueue.produce(item);
                Thread.sleep(1000); // simulate delay
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
