package com.astronaut.observer;

public class ConflictObserver implements Observer {
    @Override
    public void notify(String message) {
        System.out.println("⚠️ ALERT: " + message);
    }
}
