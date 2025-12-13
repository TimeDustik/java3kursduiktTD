package com.example;

// Загальний лічильник
public class SharedCounter {
    private int counter = 0;

    public void increment() {
        counter++;
    }

    public synchronized void safeIncrement() {
        counter++;
    }

    public int getValue() {
        return counter;
    }
}
