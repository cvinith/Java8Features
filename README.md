# Java 8 Features - Complete Guide

## Overview

This project contains comprehensive, in-depth yet simple explanations of all major Java 8 features. Each feature is explained with real-world examples, best practices, and common pitfalls to avoid.

## Table of Contents

### Core Features

1. **[Lambda Expressions](01_Lambda_Expressions.md)**
   - What are Lambda Expressions?
   - Syntax and Structure
   - Real-world Examples
   - Common Use Cases
   - Best Practices

2. **[Functional Interfaces](02_Functional_Interfaces.md)**
   - Understanding Functional Interfaces
   - Built-in Functional Interfaces (Predicate, Consumer, Supplier, Function, etc.)
   - Creating Custom Functional Interfaces
   - Primitive Specializations
   - Best Practices

3. **[Method References](03_Method_References.md)**
   - What are Method References?
   - Types of Method References (Static, Instance, Arbitrary Object, Constructor)
   - When to Use Method References vs Lambda
   - Real-world Examples
   - Common Patterns

4. **[Streams API](04_Streams_API.md)**
   - What is a Stream?
   - Creating Streams
   - Intermediate Operations (filter, map, flatMap, sorted, distinct, etc.)
   - Terminal Operations (collect, reduce, forEach, etc.)
   - Parallel Streams
   - Real-world Examples

5. **[Optional Class](05_Optional_Class.md)**
   - The Problem with null
   - Creating Optional Objects
   - Getting Values Safely
   - Transforming Values (map, flatMap, filter)
   - Real-world Examples
   - Best Practices

6. **[Date and Time API](06_Date_Time_API.md)**
   - Problems with Old Date API
   - LocalDate, LocalTime, LocalDateTime
   - ZonedDateTime and Instant
   - Period and Duration
   - Formatting and Parsing
   - Real-world Examples

7. **[Default and Static Methods in Interfaces](07_Default_Static_Methods.md)**
   - What are Default Methods?
   - Why Were They Introduced?
   - Static Methods in Interfaces
   - Resolving Diamond Problem
   - Real-world Examples
   - Best Practices

## Quick Start Examples

### Lambda Expression
```java
// Before Java 8
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
Collections.sort(names, new Comparator<String>() {
    @Override
    public int compare(String s1, String s2) {
        return s1.compareTo(s2);
    }
});

// With Java 8 Lambda
names.sort((s1, s2) -> s1.compareTo(s2));
```

### Streams API
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Get even numbers, square them, and collect
List<Integer> result = numbers.stream()
    .filter(n -> n % 2 == 0)
    .map(n -> n * n)
    .collect(Collectors.toList());
// Result: [4, 16, 36, 64, 100]
```

### Optional
```java
// Safe navigation without null checks
Optional<String> name = Optional.ofNullable(getName());
String result = name
    .map(String::toUpperCase)
    .orElse("UNKNOWN");
```

### Date and Time API
```java
// Modern date handling
LocalDate today = LocalDate.now();
LocalDate tomorrow = today.plusDays(1);
Period age = Period.between(birthDate, today);
```

### Method Reference
```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Lambda
names.forEach(name -> System.out.println(name));

// Method Reference (cleaner)
names.forEach(System.out::println);
```

## Why Java 8?

Java 8 was a **major release** that transformed Java programming:

### Key Improvements:
1. **Functional Programming Support** - Lambda expressions and functional interfaces
2. **Better API Design** - Streams API for data processing
3. **Safer Code** - Optional to handle null values
4. **Modern Date/Time** - Complete rewrite of date/time handling
5. **Interface Evolution** - Default methods for backward compatibility
6. **Performance** - Parallel streams and better JVM optimizations

### Benefits:
- ✅ **Less Boilerplate Code** - Write less, do more
- ✅ **More Readable** - Declarative style is easier to understand
- ✅ **Better Performance** - Parallel processing made easy
- ✅ **Fewer Bugs** - Null-safe with Optional, immutable Date/Time
- ✅ **Modern Programming** - Functional programming paradigm

## Project Structure

```
Java8Features/
├── src/
│   └── com/sample/java8/
│       ├── LambdaExpressionsDemo.java
│       ├── FunctionalInterfacesDemo.java
│       ├── MethodReferencesDemo.java
│       ├── OptionalDemo.java
│       ├── DateTimeApiDemo.java
│       └── DefaultStaticMethodsDemo.java
├── bin/
│   └── (compiled classes)
├── 01_Lambda_Expressions.md
├── 02_Functional_Interfaces.md
├── 03_Method_References.md
├── 04_Streams_API.md
├── 05_Optional_Class.md
├── 06_Date_Time_API.md
├── 07_Default_Static_Methods.md
└── README.md (this file)
```

## How to Use This Guide

### For Beginners:
1. Start with **Lambda Expressions** - foundation for everything else
2. Move to **Functional Interfaces** - understand what lambdas work with
3. Learn **Streams API** - powerful data processing
4. Study **Optional** - write safer code
5. Explore other features as needed

### For Experienced Developers:
- Use as a reference guide
- Focus on **Best Practices** sections
- Check **Real-world Examples** for practical applications
- Review **Common Mistakes** to avoid pitfalls

### Learning Path:
```
Lambda Expressions
    ↓
Functional Interfaces
    ↓
Method References
    ↓
Streams API ← (Uses all above concepts)
    ↓
Optional (for safer code)
    ↓
Date/Time API (independent feature)
    ↓
Default/Static Methods (interface evolution)
```

## Code Examples

All code examples in this project are:
- ✅ **Tested and Working** - Copy-paste ready
- ✅ **Well-Commented** - Easy to understand
- ✅ **Real-world Scenarios** - Practical applications
- ✅ **Best Practices** - Following industry standards

## Running the Examples

### Compile:
```bash
javac -d bin src/com/sample/java8/*.java
```

### Run:
```bash
java -cp bin com.sample.java8.LambdaExpressionsDemo
java -cp bin com.sample.java8.FunctionalInterfacesDemo
java -cp bin com.sample.java8.MethodReferencesDemo
java -cp bin com.sample.java8.OptionalDemo
java -cp bin com.sample.java8.DateTimeApiDemo
java -cp bin com.sample.java8.DefaultStaticMethodsDemo
```

## Key Concepts Summary

### Lambda Expressions
```java
// No parameters
() -> System.out.println("Hello")

// One parameter
x -> x * 2

// Multiple parameters
(a, b) -> a + b

// Multiple statements
(a, b) -> {
    int sum = a + b;
    return sum;
}
```

### Functional Interfaces
```java
Predicate<Integer> isEven = n -> n % 2 == 0;
Consumer<String> printer = s -> System.out.println(s);
Supplier<Double> random = () -> Math.random();
Function<String, Integer> length = s -> s.length();
```

### Method References
```java
// Static method: ClassName::staticMethod
Integer::parseInt

// Instance method of particular object: object::instanceMethod
System.out::println

// Instance method of arbitrary object: ClassName::instanceMethod
String::toUpperCase

// Constructor: ClassName::new
ArrayList::new
```

### Streams Operations
```java
list.stream()
    .filter(...)      // Keep elements matching condition
    .map(...)         // Transform elements
    .sorted(...)      // Sort elements
    .distinct()       // Remove duplicates
    .limit(n)         // Take first n elements
    .skip(n)          // Skip first n elements
    .collect(...)     // Collect to collection
    .forEach(...)     // Perform action on each
    .reduce(...)      // Reduce to single value
```

### Optional Methods
```java
Optional.of(value)              // Non-null value
Optional.ofNullable(value)      // Nullable value
optional.isPresent()            // Check if present
optional.get()                  // Get value (unsafe)
optional.orElse(default)        // Get or default
optional.orElseGet(supplier)    // Get or compute default
optional.orElseThrow(exception) // Get or throw
optional.map(function)          // Transform value
optional.flatMap(function)      // Transform and flatten
optional.filter(predicate)      // Filter value
optional.ifPresent(consumer)    // Action if present
```

### Date/Time Classes
```java
LocalDate.now()              // Current date
LocalTime.now()              // Current time
LocalDateTime.now()          // Current date-time
ZonedDateTime.now()          // Date-time with timezone
Instant.now()                // Current timestamp
Period.between(d1, d2)       // Date-based duration
Duration.between(t1, t2)     // Time-based duration
```

## Common Patterns

### Pattern 1: Data Filtering and Transformation
```java
List<Employee> highPaidEmployees = employees.stream()
    .filter(e -> e.getSalary() > 50000)
    .map(Employee::getName)
    .sorted()
    .collect(Collectors.toList());
```

### Pattern 2: Grouping Data
```java
Map<String, List<Employee>> byDepartment = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));
```

### Pattern 3: Safe Navigation
```java
String city = Optional.ofNullable(person)
    .map(Person::getAddress)
    .map(Address::getCity)
    .orElse("Unknown");
```

### Pattern 4: Date Calculations
```java
LocalDate birthday = LocalDate.of(1990, 5, 15);
long age = ChronoUnit.YEARS.between(birthday, LocalDate.now());
```

## Best Practices Summary

### Lambda Expressions
- ✅ Keep lambdas short (1-3 lines)
- ✅ Use method references when possible
- ✅ Don't modify external variables
- ❌ Avoid complex logic in lambdas

### Streams
- ✅ Use appropriate terminal operation
- ✅ Avoid side effects in stream operations
- ✅ Use parallel streams for large datasets
- ❌ Don't reuse streams

### Optional
- ✅ Use Optional for return types
- ✅ Use orElse/orElseGet instead of get()
- ❌ Don't use Optional for fields
- ❌ Don't use Optional for parameters

### Date/Time
- ✅ Use appropriate class (LocalDate/Time/DateTime)
- ✅ Remember objects are immutable
- ✅ Use ZonedDateTime for global apps
- ❌ Don't use old Date/Calendar

## Additional Resources

### Official Documentation
- [Java 8 Documentation](https://docs.oracle.com/javase/8/docs/)
- [Java Tutorials](https://docs.oracle.com/javase/tutorial/)

### Further Reading
- Java 8 in Action
- Effective Java (3rd Edition)
- Modern Java in Action

## Contributing

Feel free to:
- Report issues or errors
- Suggest improvements
- Add more examples
- Share your use cases

## Version History

- **v1.0** - Initial comprehensive guide covering all major Java 8 features
- Includes 7 detailed markdown files with examples
- Real-world scenarios and best practices
- Common pitfalls and how to avoid them

## Author

Created as a comprehensive learning resource for Java 8 features.

## License

This educational content is free to use for learning purposes.

---

**Happy Learning! 🚀**

Remember: Java 8 transformed Java programming. Master these features to write modern, efficient, and maintainable code!
