package com.sample.java8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Shows Java 8 Date and Time API (java.time).
 *
 * Why the new Date/Time API was introduced / what problem it solves:
 * - The old java.util.Date and java.util.Calendar APIs were mutable, confusing,
 *   and had many design issues (months starting at 0, thread-safety problems, etc.).
 * - The java.time package provides an immutable, more readable and consistent API
 *   inspired by the popular Joda-Time library.
 * - It makes working with dates, times and time zones easier, safer, and less error-prone.
 */
public class DateTimeApiDemo {

    public static void main(String[] args) {
        // LocalDate represents a date without time (year-month-day)
        LocalDate today = LocalDate.now();

        // LocalTime represents a time without date (hours-minutes-seconds)
        LocalTime now = LocalTime.now();

        // LocalDateTime combines date and time without time zone information
        LocalDateTime dateTime = LocalDateTime.of(2025, 1, 1, 10, 30);

        System.out.println("Today: " + today);
        System.out.println("Now: " + now);
        System.out.println("Specific dateTime: " + dateTime);

        // DateTimeFormatter is used to format or parse date-time objects
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("Formatted dateTime: " + dateTime.format(formatter));

        // Plus / minus operations create new adjusted date/time instances (immutability)
        LocalDate nextWeek = today.plusWeeks(1);
        System.out.println("Next week: " + nextWeek);
    }
}