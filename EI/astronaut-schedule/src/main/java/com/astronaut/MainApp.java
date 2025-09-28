package com.astronaut;

import com.astronaut.factory.TaskFactory;
import com.astronaut.model.Task;
import com.astronaut.model.PriorityLevel;
import com.astronaut.service.ScheduleManager;
import com.astronaut.util.TimeValidator;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainApp {
    private static final Logger logger = Logger.getLogger(MainApp.class.getName());

    public static void main(String[] args) {
        Logger.getLogger("").setLevel(java.util.logging.Level.INFO);
        ScheduleManager manager = ScheduleManager.getInstance();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("🚀 Astronaut Daily Schedule Organizer 🚀");

        while (running) {
            System.out.println("\n1. Add Task\n2. Remove Task\n3. View Tasks\n4. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Enter description: ");
                        String desc = sc.nextLine().trim();
                        System.out.print("Enter start time (HH:mm): ");
                        String start = sc.nextLine().trim();
                        System.out.print("Enter end time (HH:mm): ");
                        String end = sc.nextLine().trim();
                        System.out.print("Enter priority (HIGH/MEDIUM/LOW): ");
                        String priorityStr = sc.nextLine().trim().toUpperCase();

                        if (!TimeValidator.isValid(start) || !TimeValidator.isValid(end)) {
                            System.out.println("❌ Error: Invalid time format.");
                            break;
                        }

                        PriorityLevel priority = PriorityLevel.valueOf(priorityStr);
                        Task newTask = TaskFactory.createTask(desc, start, end, priority);
                        manager.addTask(newTask);
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Error: Invalid input. " + e.getMessage());
                    }
                    break;

                case "2":
                    System.out.print("Enter task description to remove: ");
                    String removeDesc = sc.nextLine().trim();
                    manager.removeTask(removeDesc);
                    break;

                case "3":
                    manager.viewTasks();
                    break;

                case "4":
                    running = false;
                    System.out.println("👋 Exiting... Safe travels!");
                    break;

                default:
                    System.out.println("❌ Invalid option.");
            }
        }
        sc.close();
    }
}
