package com.sample.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Lambda Expressions Demo - Complete Guide
 * 
 * WHAT IS A LAMBDA?
 * A lambda expression is an anonymous function (a function without a name) that can be:
 * - Passed as an argument to methods
 * - Stored in variables
 * - Returned from methods
 * 
 * WHY LAMBDAS WERE INTRODUCED:
 * Before Java 8, passing behavior (like sorting logic or event handlers) required creating
 * anonymous inner classes, which were verbose and hard to read. Lambdas provide a compact,
 * readable syntax for passing behavior as values.
 * 
 * SYNTAX: (parameters) -> expression  OR  (parameters) -> { statements; }
 * 
 * BENEFITS:
 * - Less boilerplate code
 * - More readable and maintainable
 * - Enables functional programming style
 * - Better support for parallel processing
 */
public class LambdaExpressionsDemo {

    // Custom functional interface for mathematical operations
    @FunctionalInterface
    interface MathOperation {
        /**
         * Single abstract method - this makes it a functional interface
         * Can be implemented using a lambda expression
         */
        int operate(int a, int b);
    }
    
    // Custom functional interface for string processing
    @FunctionalInterface
    interface StringProcessor {
        String process(String input);
    }

    public static void main(String[] args) {
        System.out.println("=== LAMBDA EXPRESSIONS DEMO ===\n");
        
        // ========================================
        // 1. BASIC LAMBDA SYNTAX
        // ========================================
        System.out.println("--- 1. Basic Lambda Syntax ---");
        
        // Expression body (single line, implicit return)
        MathOperation add = (a, b) -> a + b;
        
        // Block body (multiple lines, explicit return)
        MathOperation multiply = (a, b) -> {
            System.out.println("  Multiplying " + a + " and " + b);
            return a * b;
        };
        
        // Using the lambda expressions
        System.out.println("Addition (2 + 3): " + add.operate(2, 3));
        System.out.println("Multiplication (4 * 5): " + multiply.operate(4, 5));
        
        // More operations
        MathOperation subtract = (a, b) -> a - b;
        MathOperation divide = (a, b) -> b != 0 ? a / b : 0;
        MathOperation max = (a, b) -> a > b ? a : b;
        
        System.out.println("Subtraction (10 - 3): " + subtract.operate(10, 3));
        System.out.println("Division (20 / 4): " + divide.operate(20, 4));
        System.out.println("Maximum (15, 25): " + max.operate(15, 25));
        
        // ========================================
        // 2. LAMBDA WITH NO PARAMETERS
        // ========================================
        System.out.println("\n--- 2. Lambda with No Parameters ---");
        
        // Runnable is a functional interface with no parameters
        Runnable task = () -> System.out.println("  Task is running!");
        task.run();
        
        // Supplier - generates random numbers
        java.util.function.Supplier<Double> randomSupplier = () -> Math.random();
        System.out.println("  Random number: " + randomSupplier.get());
        
        // ========================================
        // 3. LAMBDA WITH ONE PARAMETER
        // ========================================
        System.out.println("\n--- 3. Lambda with One Parameter ---");
        
        // Single parameter - parentheses are optional
        StringProcessor toUpperCase = s -> s.toUpperCase();
        StringProcessor reverse = s -> new StringBuilder(s).reverse().toString();
        StringProcessor addPrefix = s -> "PREFIX_" + s;
        
        String input = "hello";
        System.out.println("  Original: " + input);
        System.out.println("  Uppercase: " + toUpperCase.process(input));
        System.out.println("  Reversed: " + reverse.process(input));
        System.out.println("  With prefix: " + addPrefix.process(input));
        
        // ========================================
        // 4. LAMBDA WITH COLLECTIONS
        // ========================================
        System.out.println("\n--- 4. Lambda with Collections ---");
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        
        // forEach - process each element
        System.out.println("  Greeting everyone:");
        names.forEach(name -> System.out.println("    Hello, " + name + "!"));
        
        // removeIf - remove elements matching condition
        List<String> numbers = new java.util.ArrayList<>(Arrays.asList("One", "Two", "Three", "Four", "Five"));
        System.out.println("\n  Original list: " + numbers);
        numbers.removeIf(s -> s.length() <= 3); // Remove short strings
        System.out.println("  After removing short names: " + numbers);
        
        // replaceAll - transform each element
        List<String> fruits = new java.util.ArrayList<>(Arrays.asList("apple", "banana", "cherry"));
        System.out.println("\n  Original fruits: " + fruits);
        fruits.replaceAll(fruit -> fruit.toUpperCase());
        System.out.println("  Uppercase fruits: " + fruits);
        
        // ========================================
        // 5. LAMBDA WITH SORTING
        // ========================================
        System.out.println("\n--- 5. Lambda with Sorting ---");
        
        List<String> cities = Arrays.asList("New York", "Paris", "Tokyo", "London", "Mumbai");
        
        // Sort alphabetically
        System.out.println("  Original order: " + cities);
        cities.sort((c1, c2) -> c1.compareTo(c2));
        System.out.println("  Alphabetically: " + cities);
        
        // Sort by length
        cities.sort((c1, c2) -> Integer.compare(c1.length(), c2.length()));
        System.out.println("  By length: " + cities);
        
        // Sort in reverse order
        cities.sort((c1, c2) -> c2.compareTo(c1));
        System.out.println("  Reverse order: " + cities);
        
        // ========================================
        // 6. LAMBDA WITH STREAMS
        // ========================================
        System.out.println("\n--- 6. Lambda with Streams ---");
        
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filter even numbers and square them
        List<Integer> evenSquares = nums.stream()
            .filter(n -> n % 2 == 0)           // Keep only even numbers
            .map(n -> n * n)                    // Square each number
            .collect(Collectors.toList());
        System.out.println("  Even numbers squared: " + evenSquares);
        
        // Sum of all numbers greater than 5
        int sum = nums.stream()
            .filter(n -> n > 5)                 // Keep numbers > 5
            .reduce(0, (a, b) -> a + b);       // Sum them up
        System.out.println("  Sum of numbers > 5: " + sum);
        
        // Get names starting with 'C'
        List<String> namesStartingWithC = names.stream()
            .filter(name -> name.startsWith("C"))
            .collect(Collectors.toList());
        System.out.println("  Names starting with 'C': " + namesStartingWithC);
        
        // ========================================
        // 7. COMPARING: OLD WAY VS LAMBDA WAY
        // ========================================
        System.out.println("\n--- 7. Old Way vs Lambda Way ---");
        
        List<Integer> values = Arrays.asList(5, 2, 8, 1, 9);
        
        // OLD WAY (Before Java 8) - using anonymous inner class
        System.out.println("  OLD WAY - Anonymous Inner Class:");
        values.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a.compareTo(b);
            }
        });
        System.out.println("    Sorted: " + values);
        
        // NEW WAY (Java 8+) - using lambda
        System.out.println("\n  NEW WAY - Lambda Expression:");
        List<Integer> values2 = Arrays.asList(5, 2, 8, 1, 9);
        values2.sort((a, b) -> a.compareTo(b));
        System.out.println("    Sorted: " + values2);
        
        // ========================================
        // 8. PRACTICAL REAL-WORLD EXAMPLES
        // ========================================
        System.out.println("\n--- 8. Real-World Examples ---");
        
        // Example 1: User validation
        System.out.println("  Email Validation:");
        java.util.function.Predicate<String> isValidEmail = 
            email -> email != null && email.contains("@") && email.contains(".");
        
        System.out.println("    test@example.com is valid? " + isValidEmail.test("test@example.com"));
        System.out.println("    invalid-email is valid? " + isValidEmail.test("invalid-email"));
        
        // Example 2: Data transformation
        System.out.println("\n  Data Transformation:");
        List<String> rawData = Arrays.asList("  hello  ", "  WORLD  ", "  Java  ");
        System.out.println("    Raw data: " + rawData);
        
        List<String> cleanedData = rawData.stream()
            .map(s -> s.trim())                    // Remove whitespace
            .map(s -> s.toLowerCase())             // Convert to lowercase
            .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)) // Capitalize
            .collect(Collectors.toList());
        System.out.println("    Cleaned data: " + cleanedData);
        
        // Example 3: Filter and count
        System.out.println("\n  Filtering and Counting:");
        List<Integer> ages = Arrays.asList(15, 22, 17, 30, 25, 16, 40);
        long adults = ages.stream()
            .filter(age -> age >= 18)
            .count();
        System.out.println("    Ages: " + ages);
        System.out.println("    Number of adults (age >= 18): " + adults);
        
        System.out.println("\n=== DEMO COMPLETED ===");
    }
}