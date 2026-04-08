package com.courierconnect.util;

import com.courierconnect.model.DeliveryTask;

import java.util.ArrayList;
import java.util.List;

public class TaskSubject {

    private final List<TaskObserver> observers = new ArrayList<>();

    public void addObserver(TaskObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(TaskObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(DeliveryTask task) {
        for (TaskObserver observer : observers) {
            observer.onTaskUpdated(task);
        }
    }
}