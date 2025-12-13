package com.example;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ThreadExample thread1 = new ThreadExample();
        RunnableExample runnableTask = new RunnableExample();
        Thread thread2 = new Thread(runnableTask);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        SharedCounter counter = new SharedCounter();

        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.increment();
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Результат без synchronized (очікувалось 5000): " + counter.getValue());

        SharedCounter safeCounter = new SharedCounter();

        Thread[] safeThreads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            safeThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    safeCounter.safeIncrement();
                }
            });
            safeThreads[i].start();
        }

        for (Thread t : safeThreads) {
            t.join();
        }

        System.out.println("Результат з synchronized (очікувалось 5000): " + safeCounter.getValue());
    }
}
