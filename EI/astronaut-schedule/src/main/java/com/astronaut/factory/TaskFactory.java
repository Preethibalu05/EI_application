package com.astronaut.factory;

import com.astronaut.model.Task;
import com.astronaut.model.PriorityLevel;

public class TaskFactory {
    public static Task createTask(String description, String startTime, String endTime, PriorityLevel priority) {
        return new Task(description, startTime, endTime, priority);
    }
}
