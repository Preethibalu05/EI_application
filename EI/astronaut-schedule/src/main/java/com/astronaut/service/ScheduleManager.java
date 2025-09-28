package com.astronaut.service;

import com.astronaut.model.Task;
import com.astronaut.observer.Observer;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.logging.Logger;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks;
    private List<Observer> observers;
    private static final Logger logger = Logger.getLogger(ScheduleManager.class.getName());
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private ScheduleManager() {
        tasks = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public static ScheduleManager getInstance() {
        if (instance == null) instance = new ScheduleManager();
        return instance;
    }

    public void addObserver(Observer observer) { observers.add(observer); }

    private void notifyObservers(String message) {
        for (Observer o : observers) {
            o.notify(message);
        }
    }

    public void addTask(Task task) {
        if (isConflict(task)) {
            notifyObservers("Task conflicts with an existing one.");
            System.out.println("❌ Error: Task conflicts with existing schedule.");
            logger.warning("Conflict while adding task: " + task.getDescription());
            return;
        }
        tasks.add(task);
        logger.info("Added task: " + task.getDescription());
        System.out.println("✅ Task added successfully. No conflicts.");
    }

    public void removeTask(String description) {
        Optional<Task> taskOpt = tasks.stream()
                .filter(t -> t.getDescription().equalsIgnoreCase(description))
                .findFirst();
        if (taskOpt.isPresent()) {
            tasks.remove(taskOpt.get());
            logger.info("Removed task: " + description);
            System.out.println("🗑 Task removed successfully.");
        } else {
            System.out.println("❌ Error: Task not found.");
        }
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("📅 No tasks scheduled for the day.");
            return;
        }
        tasks.sort(Comparator.comparing(t -> LocalTime.parse(t.getStartTime(), FORMATTER)));
        tasks.forEach(System.out::println);
    }

    private boolean isConflict(Task newTask) {
        LocalTime newStart = LocalTime.parse(newTask.getStartTime(), FORMATTER);
        LocalTime newEnd = LocalTime.parse(newTask.getEndTime(), FORMATTER);

        for (Task existing : tasks) {
            LocalTime exStart = LocalTime.parse(existing.getStartTime(), FORMATTER);
            LocalTime exEnd = LocalTime.parse(existing.getEndTime(), FORMATTER);

            boolean overlap = newStart.isBefore(exEnd) && newEnd.isAfter(exStart);
            if (overlap) {
                notifyObservers("Conflict with task: " + existing.getDescription());
                return true;
            }
        }
        return false;
    }
}
