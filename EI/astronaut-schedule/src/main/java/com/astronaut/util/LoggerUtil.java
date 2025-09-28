package com.astronaut.util;

import java.io.IOException;
import java.util.logging.*;

public class LoggerUtil {
    public static void setupLogger(Logger logger) {
        try {
            FileHandler handler = new FileHandler("schedule.log", true);
            handler.setFormatter(new SimpleFormatter());
            logger.addHandler(handler);
        } catch (IOException e) {
            System.err.println("Failed to setup logger: " + e.getMessage());
        }
    }
}
