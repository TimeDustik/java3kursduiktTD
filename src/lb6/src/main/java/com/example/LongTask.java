package com.example;

public class LongTask implements Runnable {
    private final int taskId;

    public LongTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println("Завдання " + taskId + " виконується потоком: " + Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Завдання " + taskId + " перервано!");
        }
        System.out.println("Завдання " + taskId + " завершено потоком: " + Thread.currentThread().getName());
    }
}
