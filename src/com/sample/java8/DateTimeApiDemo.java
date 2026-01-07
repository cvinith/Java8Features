package com.sample.java8;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Date and Time API Demo - Complete Guide
 * 
 * WHAT'S WRONG WITH OLD DATE API?
 * Before Java 8, we had java.util.Date and java.util.Calendar with problems:
 * - NOT thread-safe (could cause bugs in multi-threaded apps)
 * - MUTABLE (dates could be changed accidentally)
 * - CONFUSING (months start at 0, years start at 1900)
 * - POOR API design (hard to use, lots of deprecated methods)
 * 
 * JAVA 8 DATE/TIME API (java.time package):
 * - IMMUTABLE - objects cannot be changed (thread-safe!)
 * - CLEAR - separate classes for date, time, and date-time
 * - EASY TO USE - intuitive method names
 * - ISO-8601 STANDARD - international standard for dates
 * - TIMEZONE support built-in
 * 
 * KEY CLASSES:
 * - LocalDate: Date without time (e.g., 2025-12-27)
 * - LocalTime: Time without date (e.g., 14:30:45)
 * - LocalDateTime: Date and time without timezone
 * - ZonedDateTime: Date, time, and timezone
 * - Instant: Timestamp (milliseconds from Unix epoch)
 * - Period: Date-based duration (years, months, days)
 * - Duration: Time-based duration (hours, minutes, seconds)
 * - DateTimeFormatter: Formatting and parsing dates/times
 */
public class DateTimeApiDemo {

    public static void main(String[] args) {
        System.out.println("=== DATE AND TIME API DEMO ===\n");
        
        // ========================================
        // 1. LOCALDATE - Date without Time
        // ========================================
        System.out.println("--- 1. LocalDate (Date without Time) ---");
        
        // Get current date
        LocalDate today = LocalDate.now();
        System.out.println("  Today: " + today);
        
        // Create specific date
        LocalDate christmas = LocalDate.of(2025, 12, 25);
        LocalDate newYear = LocalDate.of(2026, Month.JANUARY, 1);
        System.out.println("  Christmas 2025: " + christmas);
        System.out.println("  New Year 2026: " + newYear);
        
        // Parse from string
        LocalDate parsed = LocalDate.parse("2025-06-15");
        System.out.println("  Parsed date: " + parsed);
        
        // Get components
        System.out.println("\n  Components of today:");
        System.out.println("    Year: " + today.getYear());
        System.out.println("    Month: " + today.getMonth() + " (" + today.getMonthValue() + ")");
        System.out.println("    Day: " + today.getDayOfMonth());
        System.out.println("    Day of Week: " + today.getDayOfWeek());
        System.out.println("    Day of Year: " + today.getDayOfYear());
        
        // Date arithmetic
        System.out.println("\n  Date arithmetic:");
        LocalDate tomorrow = today.plusDays(1);
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate nextMonth = today.plusMonths(1);
        LocalDate nextYear = today.plusYears(1);
        System.out.println("    Tomorrow: " + tomorrow);
        System.out.println("    Next week: " + nextWeek);
        System.out.println("    Next month: " + nextMonth);
        System.out.println("    Next year: " + nextYear);
        
        LocalDate yesterday = today.minusDays(1);
        LocalDate lastMonth = today.minusMonths(1);
        System.out.println("    Yesterday: " + yesterday);
        System.out.println("    Last month: " + lastMonth);
        
        // Date comparisons
        System.out.println("\n  Date comparisons:");
        System.out.println("    Today is before Christmas? " + today.isBefore(christmas));
        System.out.println("    Today is after Christmas? " + today.isAfter(christmas));
        
        // Leap year check
        System.out.println("    Is 2025 a leap year? " + today.isLeapYear());
        System.out.println("    Days in this month: " + today.lengthOfMonth());
        
        // ========================================
        // 2. LOCALTIME - Time without Date
        // ========================================
        System.out.println("\n--- 2. LocalTime (Time without Date) ---");
        
        // Get current time
        LocalTime now = LocalTime.now();
        System.out.println("  Current time: " + now);
        
        // Create specific time
        LocalTime lunchTime = LocalTime.of(12, 30);
        LocalTime meetingTime = LocalTime.of(14, 30, 45);
        System.out.println("  Lunch time: " + lunchTime);
        System.out.println("  Meeting time: " + meetingTime);
        
        // Parse from string
        LocalTime parsedTime = LocalTime.parse("10:15:30");
        System.out.println("  Parsed time: " + parsedTime);
        
        // Get components
        System.out.println("\n  Components of current time:");
        System.out.println("    Hour: " + now.getHour());
        System.out.println("    Minute: " + now.getMinute());
        System.out.println("    Second: " + now.getSecond());
        
        // Time arithmetic
        System.out.println("\n  Time arithmetic:");
        LocalTime oneHourLater = now.plusHours(1);
        LocalTime thirtyMinLater = now.plusMinutes(30);
        System.out.println("    One hour later: " + oneHourLater);
        System.out.println("    30 minutes later: " + thirtyMinLater);
        
        // Special times
        System.out.println("\n  Special times:");
        System.out.println("    Midnight: " + LocalTime.MIDNIGHT);
        System.out.println("    Noon: " + LocalTime.NOON);
        
        // ========================================
        // 3. LOCALDATETIME - Date and Time Together
        // ========================================
        System.out.println("\n--- 3. LocalDateTime (Date and Time) ---");
        
        // Get current date-time
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("  Current date-time: " + currentDateTime);
        
        // Create specific date-time
        LocalDateTime meeting = LocalDateTime.of(2025, 12, 27, 14, 30);
        LocalDateTime event = LocalDateTime.of(christmas, lunchTime);
        System.out.println("  Meeting: " + meeting);
        System.out.println("  Christmas lunch: " + event);
        
        // Parse from string
        LocalDateTime parsedDateTime = LocalDateTime.parse("2025-12-27T10:30:00");
        System.out.println("  Parsed: " + parsedDateTime);
        
        // Combine date and time
        LocalDateTime combined = LocalDateTime.of(today, now);
        System.out.println("  Combined: " + combined);
        
        // Extract date or time part
        LocalDate datePart = currentDateTime.toLocalDate();
        LocalTime timePart = currentDateTime.toLocalTime();
        System.out.println("  Date part: " + datePart);
        System.out.println("  Time part: " + timePart);
        
        // Date-time arithmetic
        System.out.println("\n  Date-time arithmetic:");
        LocalDateTime in3Hours = currentDateTime.plusHours(3);
        LocalDateTime in2Days = currentDateTime.plusDays(2);
        System.out.println("    In 3 hours: " + in3Hours);
        System.out.println("    In 2 days: " + in2Days);
        
        // Modify specific fields
        LocalDateTime modified = currentDateTime
            .withYear(2026)
            .withMonth(1)
            .withDayOfMonth(1)
            .withHour(0)
            .withMinute(0)
            .withSecond(0);
        System.out.println("  Modified to New Year midnight: " + modified);
        
        // ========================================
        // 4. FORMATTING AND PARSING
        // ========================================
        System.out.println("\n--- 4. Formatting and Parsing ---");
        
        // Predefined formatters
        System.out.println("  Predefined formatters:");
        System.out.println("    ISO_DATE: " + today.format(DateTimeFormatter.ISO_DATE));
        System.out.println("    ISO_TIME: " + now.format(DateTimeFormatter.ISO_TIME));
        System.out.println("    ISO_DATE_TIME: " + currentDateTime.format(DateTimeFormatter.ISO_DATE_TIME));
        
        // Custom formatters
        System.out.println("\n  Custom formatters:");
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
        DateTimeFormatter formatter4 = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        
        System.out.println("    dd/MM/yyyy: " + today.format(formatter1));
        System.out.println("    MMM dd, yyyy: " + today.format(formatter2));
        System.out.println("    EEEE, MMMM dd, yyyy: " + today.format(formatter3));
        System.out.println("    dd-MM-yyyy HH:mm:ss: " + currentDateTime.format(formatter4));
        
        // Parsing with custom formatter
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate customParsed = LocalDate.parse("25/12/2025", customFormatter);
        System.out.println("\n  Parsed with custom format: " + customParsed);
        
        // ========================================
        // 5. PERIOD - Date-based Duration
        // ========================================
        System.out.println("\n--- 5. Period (Years, Months, Days) ---");
        
        // Create periods
        Period oneMonth = Period.ofMonths(1);
        Period twoWeeks = Period.ofWeeks(2);
        Period custom = Period.of(1, 6, 15); // 1 year, 6 months, 15 days
        
        System.out.println("  One month period: " + oneMonth);
        System.out.println("  Two weeks period: " + twoWeeks);
        System.out.println("  Custom period: " + custom);
        
        // Calculate age
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        Period age = Period.between(birthDate, today);
        System.out.println("\n  Born on: " + birthDate);
        System.out.println("  Age: " + age.getYears() + " years, " 
                          + age.getMonths() + " months, " 
                          + age.getDays() + " days");
        
        // Add period to date
        LocalDate futureDate = today.plus(Period.ofMonths(6));
        System.out.println("  6 months from now: " + futureDate);
        
        // ========================================
        // 6. DURATION - Time-based Duration
        // ========================================
        System.out.println("\n--- 6. Duration (Hours, Minutes, Seconds) ---");
        
        // Create durations
        Duration oneHour = Duration.ofHours(1);
        Duration thirtyMinutes = Duration.ofMinutes(30);
        Duration customDuration = Duration.ofHours(2).plusMinutes(30);
        
        System.out.println("  One hour: " + oneHour);
        System.out.println("  30 minutes: " + thirtyMinutes);
        System.out.println("  2.5 hours: " + customDuration);
        
        // Calculate time difference
        LocalTime startWork = LocalTime.of(9, 0);
        LocalTime endWork = LocalTime.of(17, 30);
        Duration workDuration = Duration.between(startWork, endWork);
        
        System.out.println("\n  Work day:");
        System.out.println("    Start: " + startWork);
        System.out.println("    End: " + endWork);
        System.out.println("    Duration: " + workDuration.toHours() + " hours " 
                          + (workDuration.toMinutes() % 60) + " minutes");
        
        // Add duration to time
        LocalTime afterBreak = now.plus(Duration.ofMinutes(15));
        System.out.println("  After 15 minute break: " + afterBreak);
        
        // ========================================
        // 7. INSTANT - Timestamp
        // ========================================
        System.out.println("\n--- 7. Instant (Timestamp) ---");
        
        // Current timestamp
        Instant instant = Instant.now();
        System.out.println("  Current instant: " + instant);
        System.out.println("  Epoch seconds: " + instant.getEpochSecond());
        System.out.println("  Epoch millis: " + instant.toEpochMilli());
        
        // From epoch
        Instant fromEpoch = Instant.ofEpochSecond(1703675432);
        System.out.println("  From epoch: " + fromEpoch);
        
        // ========================================
        // 8. CHRONOUNIT - Calculate Between
        // ========================================
        System.out.println("\n--- 8. ChronoUnit (Calculate Differences) ---");
        
        LocalDate date1 = LocalDate.of(2025, 1, 1);
        LocalDate date2 = LocalDate.of(2025, 12, 31);
        
        long daysBetween = ChronoUnit.DAYS.between(date1, date2);
        long weeksBetween = ChronoUnit.WEEKS.between(date1, date2);
        long monthsBetween = ChronoUnit.MONTHS.between(date1, date2);
        
        System.out.println("  From " + date1 + " to " + date2 + ":");
        System.out.println("    Days: " + daysBetween);
        System.out.println("    Weeks: " + weeksBetween);
        System.out.println("    Months: " + monthsBetween);
        
        // ========================================
        // 9. REAL-WORLD PRACTICAL EXAMPLES
        // ========================================
        System.out.println("\n--- 9. Real-World Examples ---");
        
        // Example 1: Age Calculator
        System.out.println("  Example 1: Age Calculator");
        int years = calculateAge(LocalDate.of(1995, 7, 20));
        System.out.println("    Age: " + years + " years");
        
        // Example 2: Days until birthday
        System.out.println("\n  Example 2: Days Until Birthday");
        long daysUntil = daysUntilNextBirthday(LocalDate.of(1990, 12, 31));
        System.out.println("    Days until next birthday: " + daysUntil);
        
        // Example 3: Business days between dates
        System.out.println("\n  Example 3: Business Days");
        long businessDays = calculateBusinessDays(
            LocalDate.of(2025, 12, 22),
            LocalDate.of(2025, 12, 31)
        );
        System.out.println("    Business days: " + businessDays);
        
        // Example 4: Meeting scheduler
        System.out.println("\n  Example 4: Meeting Overlap Check");
        LocalDateTime meet1Start = LocalDateTime.of(2025, 12, 27, 10, 0);
        LocalDateTime meet1End = LocalDateTime.of(2025, 12, 27, 11, 0);
        LocalDateTime meet2Start = LocalDateTime.of(2025, 12, 27, 10, 30);
        LocalDateTime meet2End = LocalDateTime.of(2025, 12, 27, 11, 30);
        
        boolean overlap = isOverlapping(meet1Start, meet1End, meet2Start, meet2End);
        System.out.println("    Meetings overlap? " + overlap);
        
        System.out.println("\n=== DEMO COMPLETED ===");
    }
    
    // ========================================
    // HELPER METHODS
    // ========================================
    
    /**
     * Calculate age from birth date
     */
    private static int calculateAge(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
    
    /**
     * Calculate days until next birthday
     */
    private static long daysUntilNextBirthday(LocalDate birthDate) {
        LocalDate today = LocalDate.now();
        LocalDate nextBirthday = birthDate.withYear(today.getYear());
        
        if (nextBirthday.isBefore(today) || nextBirthday.isEqual(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }
        
        return ChronoUnit.DAYS.between(today, nextBirthday);
    }
    
    /**
     * Calculate business days (Monday-Friday) between two dates
     */
    private static long calculateBusinessDays(LocalDate start, LocalDate end) {
        long days = 0;
        LocalDate current = start;
        
        while (current.isBefore(end) || current.isEqual(end)) {
            if (current.getDayOfWeek().getValue() <= 5) { // Monday to Friday
                days++;
            }
            current = current.plusDays(1);
        }
        
        return days;
    }
    
    /**
     * Check if two meetings overlap
     */
    private static boolean isOverlapping(
            LocalDateTime start1, LocalDateTime end1,
            LocalDateTime start2, LocalDateTime end2) {
        return start1.isBefore(end2) && start2.isBefore(end1);
    }
}