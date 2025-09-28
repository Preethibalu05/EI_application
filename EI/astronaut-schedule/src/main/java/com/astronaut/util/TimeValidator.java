package com.astronaut.util;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TimeValidator {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public static boolean isValid(String time) {
        try {
            LocalTime.parse(time, FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
