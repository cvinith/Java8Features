# Date and Time API in Java 8

## What's Wrong with Old Date API?

Before Java 8, we had `java.util.Date` and `java.util.Calendar`, which had many problems:

### Problems with Old API:
```java
// 1. Not Thread-Safe
Date date = new Date();  // Can cause issues in multi-threaded apps

// 2. Poor API Design - mutable objects
Date date = new Date();
date.setTime(System.currentTimeMillis());  // Can be modified!

// 3. Confusing Month Indexing (0-based!)
Calendar cal = Calendar.getInstance();
cal.set(2024, 0, 15);  // January is 0, not 1! Confusing!

// 4. Year confusion (1900-based!)
Date date = new Date(123, 0, 1);  // Year 2023 (123 + 1900)

// 5. No clear separation of Date, Time, and DateTime
Date date = new Date();  // Is this a date? Time? Both?

// 6. Limited functionality
// Want to add 3 months? Complex!
// Want to format? Need SimpleDateFormat
// Want timezone? Complex Calendar operations
```

## Java 8 Date/Time API (`java.time` package)

Java 8 introduced a **new, modern Date/Time API** that fixes all these problems!

### Key Principles:
- ✅ **Immutable** - objects cannot be changed
- ✅ **Thread-safe** - safe to use in concurrent applications
- ✅ **Clear API** - intuitive method names
- ✅ **Fluent interface** - chainable methods
- ✅ **ISO-8601 standard** - international standard for dates/times

## Core Classes

### 1. LocalDate - Date without Time

Represents a **date without time** (e.g., 2024-12-27)

```java
import java.time.LocalDate;

// Create LocalDate
LocalDate today = LocalDate.now();
System.out.println(today);  // 2024-12-27

// Specific date
LocalDate specificDate = LocalDate.of(2024, 12, 25);  // Christmas 2024
System.out.println(specificDate);  // 2024-12-25

// Parse from string
LocalDate parsed = LocalDate.parse("2024-12-25");
System.out.println(parsed);  // 2024-12-25

// Get components
LocalDate date = LocalDate.now();
int year = date.getYear();           // 2024
int month = date.getMonthValue();    // 12 (1-12, not 0-11!)
int day = date.getDayOfMonth();      // 27
String dayOfWeek = date.getDayOfWeek().toString();  // FRIDAY

System.out.println("Year: " + year);
System.out.println("Month: " + month);
System.out.println("Day: " + day);
System.out.println("Day of Week: " + dayOfWeek);
```

#### Common Operations with LocalDate
```java
LocalDate today = LocalDate.now();

// Add/Subtract days, weeks, months, years
LocalDate tomorrow = today.plusDays(1);
LocalDate nextWeek = today.plusWeeks(1);
LocalDate nextMonth = today.plusMonths(1);
LocalDate nextYear = today.plusYears(1);

LocalDate yesterday = today.minusDays(1);
LocalDate lastMonth = today.minusMonths(1);

System.out.println("Today: " + today);
System.out.println("Tomorrow: " + tomorrow);
System.out.println("Next Month: " + nextMonth);

// Check if leap year
boolean isLeap = today.isLeapYear();
System.out.println("Is leap year? " + isLeap);

// Length of month
int daysInMonth = today.lengthOfMonth();
System.out.println("Days in month: " + daysInMonth);

// Length of year
int daysInYear = today.lengthOfYear();
System.out.println("Days in year: " + daysInYear);
```

#### Comparing Dates
```java
LocalDate date1 = LocalDate.of(2024, 12, 25);
LocalDate date2 = LocalDate.of(2024, 12, 27);

// Compare
boolean isBefore = date1.isBefore(date2);     // true
boolean isAfter = date1.isAfter(date2);       // false
boolean isEqual = date1.isEqual(date2);       // false

System.out.println("date1 is before date2: " + isBefore);

// Compare with compareTo
int comparison = date1.compareTo(date2);  // negative if date1 < date2
System.out.println("Comparison: " + comparison);
```

### 2. LocalTime - Time without Date

Represents a **time without date** (e.g., 14:30:45)

```java
import java.time.LocalTime;

// Create LocalTime
LocalTime now = LocalTime.now();
System.out.println(now);  // 14:30:45.123

// Specific time
LocalTime lunchTime = LocalTime.of(12, 30);         // 12:30
LocalTime specificTime = LocalTime.of(14, 30, 45);  // 14:30:45
LocalTime withNanos = LocalTime.of(14, 30, 45, 123456789);

// Parse from string
LocalTime parsed = LocalTime.parse("10:15:30");
System.out.println(parsed);  // 10:15:30

// Get components
LocalTime time = LocalTime.now();
int hour = time.getHour();       // 14
int minute = time.getMinute();   // 30
int second = time.getSecond();   // 45
int nano = time.getNano();       // nanoseconds

System.out.println("Hour: " + hour);
System.out.println("Minute: " + minute);
System.out.println("Second: " + second);
```

#### Common Operations with LocalTime
```java
LocalTime time = LocalTime.of(10, 30);

// Add/Subtract
LocalTime oneHourLater = time.plusHours(1);      // 11:30
LocalTime thirtyMinLater = time.plusMinutes(30); // 11:00
LocalTime tenSecLater = time.plusSeconds(10);

LocalTime oneHourEarlier = time.minusHours(1);   // 09:30

System.out.println("Original: " + time);
System.out.println("One hour later: " + oneHourLater);

// Compare
LocalTime time1 = LocalTime.of(10, 30);
LocalTime time2 = LocalTime.of(14, 45);

boolean isBefore = time1.isBefore(time2);  // true
boolean isAfter = time1.isAfter(time2);    // false

// Special times
LocalTime midnight = LocalTime.MIDNIGHT;  // 00:00
LocalTime noon = LocalTime.NOON;          // 12:00
LocalTime max = LocalTime.MAX;            // 23:59:59.999999999
LocalTime min = LocalTime.MIN;            // 00:00
```

### 3. LocalDateTime - Date and Time Together

Represents **date and time without timezone** (e.g., 2024-12-27T14:30:45)

```java
import java.time.LocalDateTime;

// Create LocalDateTime
LocalDateTime now = LocalDateTime.now();
System.out.println(now);  // 2024-12-27T14:30:45.123

// Specific date and time
LocalDateTime specific = LocalDateTime.of(2024, 12, 25, 10, 30);
System.out.println(specific);  // 2024-12-25T10:30

// From LocalDate and LocalTime
LocalDate date = LocalDate.of(2024, 12, 25);
LocalTime time = LocalTime.of(10, 30);
LocalDateTime dateTime = LocalDateTime.of(date, time);

// Parse from string
LocalDateTime parsed = LocalDateTime.parse("2024-12-25T10:30:45");

// Get date or time part
LocalDateTime now = LocalDateTime.now();
LocalDate datePart = now.toLocalDate();
LocalTime timePart = now.toLocalTime();

System.out.println("Date part: " + datePart);
System.out.println("Time part: " + timePart);
```

#### Common Operations with LocalDateTime
```java
LocalDateTime now = LocalDateTime.now();

// Add/Subtract
LocalDateTime tomorrow = now.plusDays(1);
LocalDateTime nextHour = now.plusHours(1);
LocalDateTime nextWeek = now.plusWeeks(1);
LocalDateTime nextMonth = now.plusMonths(1);

LocalDateTime yesterday = now.minusDays(1);

// Modify specific fields
LocalDateTime modified = now
    .withYear(2025)
    .withMonth(1)
    .withDayOfMonth(1)
    .withHour(0)
    .withMinute(0)
    .withSecond(0);

System.out.println("Modified: " + modified);  // 2025-01-01T00:00:00
```

### 4. ZonedDateTime - Date, Time with Timezone

Represents **date, time, and timezone** (e.g., 2024-12-27T14:30:45+05:30[Asia/Kolkata])

```java
import java.time.ZonedDateTime;
import java.time.ZoneId;

// Current date-time with system timezone
ZonedDateTime now = ZonedDateTime.now();
System.out.println(now);

// Specific timezone
ZonedDateTime newYork = ZonedDateTime.now(ZoneId.of("America/New_York"));
ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
ZonedDateTime london = ZonedDateTime.now(ZoneId.of("Europe/London"));

System.out.println("New York: " + newYork);
System.out.println("Tokyo: " + tokyo);
System.out.println("London: " + london);

// Convert between timezones
ZonedDateTime india = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
ZonedDateTime inUSA = india.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));

System.out.println("India time: " + india);
System.out.println("USA time: " + inUSA);

// Get all available timezone IDs
Set<String> allZones = ZoneId.getAvailableZoneIds();
System.out.println("Total timezones: " + allZones.size());
```

### 5. Instant - Timestamp

Represents a **point in time** (timestamp in milliseconds from Unix epoch: 1970-01-01T00:00:00Z)

```java
import java.time.Instant;

// Current timestamp
Instant now = Instant.now();
System.out.println(now);  // 2024-12-27T09:00:45.123Z

// From epoch seconds
Instant fromEpoch = Instant.ofEpochSecond(1703675432);

// From epoch milliseconds
Instant fromMillis = Instant.ofEpochMilli(System.currentTimeMillis());

// Get epoch values
long epochSecond = now.getEpochSecond();
long epochMilli = now.toEpochMilli();

System.out.println("Epoch seconds: " + epochSecond);
System.out.println("Epoch millis: " + epochMilli);

// Add/Subtract
Instant oneHourLater = now.plusSeconds(3600);
Instant oneDayEarlier = now.minusSeconds(86400);

// Compare
Instant instant1 = Instant.now();
Instant instant2 = instant1.plusSeconds(60);

boolean isBefore = instant1.isBefore(instant2);  // true
```

### 6. Period - Date-based Duration

Represents a **period of time in years, months, and days**

```java
import java.time.Period;

// Create Period
Period oneWeek = Period.ofDays(7);
Period oneMonth = Period.ofMonths(1);
Period oneYear = Period.ofYears(1);
Period custom = Period.of(1, 2, 15);  // 1 year, 2 months, 15 days

System.out.println("One week: " + oneWeek);      // P7D
System.out.println("One month: " + oneMonth);    // P1M
System.out.println("Custom: " + custom);         // P1Y2M15D

// Calculate period between dates
LocalDate birth = LocalDate.of(1990, 5, 15);
LocalDate today = LocalDate.now();

Period age = Period.between(birth, today);
System.out.println("Age: " + age.getYears() + " years, " 
                   + age.getMonths() + " months, " 
                   + age.getDays() + " days");

// Add period to date
LocalDate date = LocalDate.of(2024, 1, 15);
LocalDate after = date.plus(Period.ofMonths(3));
System.out.println("After 3 months: " + after);  // 2024-04-15

// Check if zero
Period zero = Period.ZERO;
boolean isZero = zero.isZero();  // true
```

### 7. Duration - Time-based Duration

Represents a **duration of time in hours, minutes, seconds**

```java
import java.time.Duration;

// Create Duration
Duration oneHour = Duration.ofHours(1);
Duration oneMinute = Duration.ofMinutes(1);
Duration oneSecond = Duration.ofSeconds(1);
Duration custom = Duration.ofHours(2).plusMinutes(30);

System.out.println("One hour: " + oneHour);    // PT1H
System.out.println("Custom: " + custom);       // PT2H30M

// Calculate duration between times
LocalTime start = LocalTime.of(9, 0);
LocalTime end = LocalTime.of(17, 30);

Duration workDay = Duration.between(start, end);
System.out.println("Work hours: " + workDay.toHours());      // 8
System.out.println("Work minutes: " + workDay.toMinutes());  // 510

// Between date-times
LocalDateTime meeting1 = LocalDateTime.of(2024, 12, 27, 10, 0);
LocalDateTime meeting2 = LocalDateTime.of(2024, 12, 27, 11, 30);

Duration meetingGap = Duration.between(meeting1, meeting2);
System.out.println("Gap: " + meetingGap.toMinutes() + " minutes");  // 90

// Convert to different units
Duration duration = Duration.ofHours(5);
long seconds = duration.getSeconds();      // 18000
long minutes = duration.toMinutes();       // 300
long hours = duration.toHours();           // 5
long days = duration.toDays();             // 0

// Add duration to time
LocalTime time = LocalTime.of(10, 30);
LocalTime later = time.plus(Duration.ofMinutes(45));
System.out.println("Later: " + later);  // 11:15
```

## Formatting and Parsing

### DateTimeFormatter - Format and Parse Dates/Times

```java
import java.time.format.DateTimeFormatter;

LocalDateTime now = LocalDateTime.now();

// Predefined formatters
String iso = now.format(DateTimeFormatter.ISO_DATE_TIME);
System.out.println("ISO: " + iso);  // 2024-12-27T14:30:45.123

String basicIso = now.format(DateTimeFormatter.BASIC_ISO_DATE);
System.out.println("Basic ISO: " + basicIso);  // 20241227

// Custom patterns
DateTimeFormatter custom1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
String formatted1 = now.format(custom1);
System.out.println(formatted1);  // 27/12/2024

DateTimeFormatter custom2 = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");
String formatted2 = now.format(custom2);
System.out.println(formatted2);  // 27-Dec-2024 14:30:45

DateTimeFormatter custom3 = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
String formatted3 = now.format(custom3);
System.out.println(formatted3);  // Friday, December 27, 2024

// Parse from string
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
LocalDate date = LocalDate.parse("25/12/2024", formatter);
System.out.println("Parsed: " + date);  // 2024-12-25

// Time formatting
LocalTime time = LocalTime.now();
DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
String formattedTime = time.format(timeFormatter);
System.out.println(formattedTime);  // 02:30:45 PM
```

#### Common Pattern Letters
```
y - Year (yyyy: 2024, yy: 24)
M - Month (MM: 12, MMM: Dec, MMMM: December)
d - Day (dd: 27)
E - Day of week (E: Fri, EEEE: Friday)
H - Hour 0-23 (HH: 14)
h - Hour 1-12 (hh: 02)
m - Minute (mm: 30)
s - Second (ss: 45)
a - AM/PM
z - Timezone (z: PST, zzzz: Pacific Standard Time)
```

## Real-World Examples

### Example 1: Age Calculator
```java
public class AgeCalculator {
    public static int calculateAge(LocalDate birthDate) {
        LocalDate today = LocalDate.now();
        Period age = Period.between(birthDate, today);
        return age.getYears();
    }
    
    public static String getDetailedAge(LocalDate birthDate) {
        LocalDate today = LocalDate.now();
        Period age = Period.between(birthDate, today);
        return age.getYears() + " years, " 
             + age.getMonths() + " months, "
             + age.getDays() + " days";
    }
    
    public static void main(String[] args) {
        LocalDate birth = LocalDate.of(1990, 5, 15);
        
        System.out.println("Age: " + calculateAge(birth));
        System.out.println("Detailed: " + getDetailedAge(birth));
    }
}
```

### Example 2: Business Days Calculator
```java
public class BusinessDaysCalculator {
    public static long calculateBusinessDays(LocalDate start, LocalDate end) {
        long days = 0;
        LocalDate current = start;
        
        while (current.isBefore(end) || current.isEqual(end)) {
            // Check if it's a weekday (Monday to Friday)
            if (current.getDayOfWeek().getValue() <= 5) {
                days++;
            }
            current = current.plusDays(1);
        }
        
        return days;
    }
    
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2024, 12, 23);  // Monday
        LocalDate end = LocalDate.of(2024, 12, 29);    // Sunday
        
        long businessDays = calculateBusinessDays(start, end);
        System.out.println("Business days: " + businessDays);  // 5
    }
}
```

### Example 3: Meeting Scheduler
```java
public class MeetingScheduler {
    public static boolean isOverlapping(
            LocalDateTime meeting1Start, LocalDateTime meeting1End,
            LocalDateTime meeting2Start, LocalDateTime meeting2End) {
        
        return meeting1Start.isBefore(meeting2End) && 
               meeting2Start.isBefore(meeting1End);
    }
    
    public static Duration getMeetingDuration(
            LocalDateTime start, LocalDateTime end) {
        return Duration.between(start, end);
    }
    
    public static void main(String[] args) {
        LocalDateTime meeting1Start = LocalDateTime.of(2024, 12, 27, 10, 0);
        LocalDateTime meeting1End = LocalDateTime.of(2024, 12, 27, 11, 0);
        
        LocalDateTime meeting2Start = LocalDateTime.of(2024, 12, 27, 10, 30);
        LocalDateTime meeting2End = LocalDateTime.of(2024, 12, 27, 11, 30);
        
        boolean overlap = isOverlapping(
            meeting1Start, meeting1End,
            meeting2Start, meeting2End
        );
        
        System.out.println("Meetings overlap: " + overlap);  // true
        
        Duration duration = getMeetingDuration(meeting1Start, meeting1End);
        System.out.println("Meeting duration: " + duration.toMinutes() + " minutes");
    }
}
```

### Example 4: Birthday Reminder
```java
public class BirthdayReminder {
    public static long daysUntilBirthday(LocalDate birthDate) {
        LocalDate today = LocalDate.now();
        LocalDate nextBirthday = birthDate.withYear(today.getYear());
        
        // If birthday already passed this year, get next year's birthday
        if (nextBirthday.isBefore(today) || nextBirthday.isEqual(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }
        
        return ChronoUnit.DAYS.between(today, nextBirthday);
    }
    
    public static void main(String[] args) {
        LocalDate birthday = LocalDate.of(1990, 12, 25);
        long days = daysUntilBirthday(birthday);
        
        System.out.println("Days until next birthday: " + days);
    }
}
```

### Example 5: Timezone Converter
```java
public class TimezoneConverter {
    public static ZonedDateTime convertTimezone(
            LocalDateTime dateTime,
            String fromZone,
            String toZone) {
        
        ZonedDateTime fromZonedDateTime = dateTime.atZone(ZoneId.of(fromZone));
        return fromZonedDateTime.withZoneSameInstant(ZoneId.of(toZone));
    }
    
    public static void main(String[] args) {
        LocalDateTime meeting = LocalDateTime.of(2024, 12, 27, 14, 30);
        
        // Meeting scheduled in India time
        ZonedDateTime meetingUS = convertTimezone(
            meeting,
            "Asia/Kolkata",
            "America/New_York"
        );
        
        System.out.println("India time: " + meeting);
        System.out.println("US time: " + meetingUS);
    }
}
```

### Example 6: Date Range Checker
```java
public class DateRangeChecker {
    public static boolean isWithinRange(
            LocalDate date,
            LocalDate startDate,
            LocalDate endDate) {
        
        return (date.isEqual(startDate) || date.isAfter(startDate)) &&
               (date.isEqual(endDate) || date.isBefore(endDate));
    }
    
    public static List<LocalDate> getDatesBetween(
            LocalDate start,
            LocalDate end) {
        
        List<LocalDate> dates = new ArrayList<>();
        LocalDate current = start;
        
        while (!current.isAfter(end)) {
            dates.add(current);
            current = current.plusDays(1);
        }
        
        return dates;
    }
    
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2024, 12, 25);
        LocalDate end = LocalDate.of(2024, 12, 31);
        LocalDate check = LocalDate.of(2024, 12, 27);
        
        boolean inRange = isWithinRange(check, start, end);
        System.out.println("Is in range: " + inRange);  // true
        
        List<LocalDate> allDates = getDatesBetween(start, end);
        System.out.println("Total dates: " + allDates.size());  // 7
    }
}
```

## Best Practices

### ✅ DO's

**1. Use appropriate class for your needs**
```java
// ✅ Just date - use LocalDate
LocalDate date = LocalDate.now();

// ✅ Just time - use LocalTime
LocalTime time = LocalTime.now();

// ✅ Date and time - use LocalDateTime
LocalDateTime dateTime = LocalDateTime.now();

// ✅ With timezone - use ZonedDateTime
ZonedDateTime zonedDateTime = ZonedDateTime.now();
```

**2. Use Instant for timestamps**
```java
// ✅ Good for logging, database timestamps
Instant timestamp = Instant.now();
```

**3. Use DateTimeFormatter for formatting**
```java
// ✅ Reusable and thread-safe
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
String formatted = date.format(formatter);
```

### ❌ DON'Ts

**1. Don't use old Date/Calendar classes**
```java
// ❌ Old way
Date date = new Date();
Calendar cal = Calendar.getInstance();

// ✅ New way
LocalDate date = LocalDate.now();
LocalDateTime dateTime = LocalDateTime.now();
```

**2. Don't try to mutate date/time objects**
```java
// All operations return NEW objects
LocalDate date = LocalDate.now();
date.plusDays(1);  // This doesn't change 'date'!

// ✅ Correct
LocalDate tomorrow = date.plusDays(1);
```

**3. Don't ignore timezone for global applications**
```java
// ❌ Can cause issues in different timezones
LocalDateTime dateTime = LocalDateTime.now();

// ✅ Better for global apps
ZonedDateTime zonedDateTime = ZonedDateTime.now();
```

## Migration from Old API

```java
// Old java.util.Date to new API
Date oldDate = new Date();
Instant instant = oldDate.toInstant();
LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());

// New API to old java.util.Date
LocalDateTime now = LocalDateTime.now();
Instant instant2 = now.atZone(ZoneId.systemDefault()).toInstant();
Date oldDate2 = Date.from(instant2);
```

## Summary

**Java 8 Date/Time API** provides:
- **Immutable** and **thread-safe** classes
- **Clear separation** of date, time, and date-time
- **Better API** design with fluent methods
- **Timezone** support
- **Easy formatting** and parsing

**Key Classes:**
- **LocalDate** - date without time
- **LocalTime** - time without date
- **LocalDateTime** - date and time
- **ZonedDateTime** - date, time, and timezone
- **Instant** - timestamp
- **Period** - date-based duration
- **Duration** - time-based duration
- **DateTimeFormatter** - formatting and parsing

---

**Next Topics to Learn:**
- CompletableFuture
- Nashorn JavaScript Engine
- Base64 Encoding/Decoding
