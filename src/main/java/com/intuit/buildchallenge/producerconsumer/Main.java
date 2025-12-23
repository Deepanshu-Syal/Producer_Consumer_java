package com.intuit.buildchallenge.producerconsumer;

public class Main {
    public static void main(String[] args) {

        SharedQueue queue = new SharedQueue(5);
        int[] sourceData = {1, 2, 3, 4, 5};

        Producer producer = new Producer(queue, sourceData);
        Consumer consumer = new Consumer(queue, sourceData.length);

        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);

        producerThread.start();
        consumerThread.start();
    }
}
