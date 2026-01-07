package com.sample.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Default and Static Methods in Interfaces Demo - Complete Guide
 * 
 * WHAT ARE DEFAULT METHODS?
 * Default methods are methods in interfaces that have an implementation.
 * They are marked with the 'default' keyword and have a method body.
 * 
 * WHAT ARE STATIC METHODS IN INTERFACES?
 * Static methods in interfaces work like static methods in classes.
 * They belong to the interface itself, not to instances.
 * 
 * WHY WERE THEY INTRODUCED?
 * 1. BACKWARD COMPATIBILITY: Add new methods to interfaces without breaking existing code
 * 2. INTERFACE EVOLUTION: Evolve APIs over time
 * 3. MULTIPLE INHERITANCE OF BEHAVIOR: Classes can inherit behavior from multiple interfaces
 * 4. UTILITY METHODS: Keep helper methods with the interface they belong to
 * 
 * THE PROBLEM BEFORE JAVA 8:
 * - Adding a method to an interface broke ALL implementations
 * - Had to create separate utility classes (e.g., Collections vs Collection interface)
 * - No way to provide common functionality across implementations
 * 
 * KEY RULES:
 * - Default methods can be overridden by implementing classes
 * - Static methods cannot be overridden (they belong to the interface)
 * - If multiple interfaces have same default method, implementing class MUST override it
 * - Class implementation takes priority over interface default method
 */
public class DefaultStaticMethodsDemo {

    // ========================================
    // 1. BASIC DEFAULT METHOD EXAMPLE
    // ========================================
    
    /**
     * Simple interface with default method
     */
    interface Vehicle {
        // Abstract method - MUST be implemented
        void start();
        
        // Default method - has implementation, CAN be overridden
        default void stop() {
            System.out.println("  Vehicle is stopping...");
        }
        
        // Another default method
        default void honk() {
            System.out.println("  Beep! Beep!");
        }
        
        // Static method - belongs to the interface
        static void displayInfo() {
            System.out.println("  This is a Vehicle interface");
        }
    }
    
    /**
     * Class using default implementation
     */
    static class Car implements Vehicle {
        @Override
        public void start() {
            System.out.println("  Car engine starting...");
        }
        // Uses default stop() and honk() methods
    }
    
    /**
     * Class overriding default method
     */
    static class ElectricCar implements Vehicle {
        @Override
        public void start() {
            System.out.println("  Electric car powering on silently...");
        }
        
        @Override
        public void stop() {
            System.out.println("  Electric car regenerating energy while stopping...");
        }
        // Uses default honk() method
    }
    
    // ========================================
    // 2. MULTIPLE INHERITANCE EXAMPLE
    // ========================================
    
    interface Flyable {
        default void fly() {
            System.out.println("  Flying in the sky!");
        }
        
        default void move() {
            System.out.println("  Moving by flying");
        }
    }
    
    interface Swimmable {
        default void swim() {
            System.out.println("  Swimming in water!");
        }
        
        default void move() {
            System.out.println("  Moving by swimming");
        }
    }
    
    /**
     * Class inheriting behavior from multiple interfaces
     */
    static class Duck implements Flyable, Swimmable {
        // MUST override move() because both interfaces have it
        @Override
        public void move() {
            System.out.println("  Duck can fly AND swim!");
            Flyable.super.move();      // Call Flyable's move()
            Swimmable.super.move();    // Call Swimmable's move()
        }
    }
    
    // ========================================
    // 3. INTERFACE WITH STATIC METHODS
    // ========================================
    
    interface Calculator {
        // Static utility methods
        static int add(int a, int b) {
            return a + b;
        }
        
        static int subtract(int a, int b) {
            return a - b;
        }
        
        static int multiply(int a, int b) {
            return a * b;
        }
        
        static double divide(int a, int b) {
            if (b == 0) {
                throw new ArithmeticException("Cannot divide by zero");
            }
            return (double) a / b;
        }
        
        // Static method calling other static methods
        static String calculate(String operation, int a, int b) {
            switch (operation) {
                case "+": return a + " + " + b + " = " + add(a, b);
                case "-": return a + " - " + b + " = " + subtract(a, b);
                case "*": return a + " * " + b + " = " + multiply(a, b);
                case "/": return a + " / " + b + " = " + divide(a, b);
                default: return "Unknown operation";
            }
        }
    }
    
    // ========================================
    // 4. PRACTICAL LOGGER EXAMPLE
    // ========================================
    
    interface Logger {
        // Abstract method
        void log(String message);
        
        // Default method using the abstract method
        default void logError(String message) {
            log("[ERROR] " + message);
        }
        
        default void logWarning(String message) {
            log("[WARNING] " + message);
        }
        
        default void logInfo(String message) {
            log("[INFO] " + message);
        }
        
        // Static helper method
        static String formatMessage(String level, String message) {
            return String.format("[%s] %s - %s", 
                java.time.LocalDateTime.now(), level, message);
        }
    }
    
    static class ConsoleLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println("  " + message);
        }
    }
    
    // ========================================
    // 5. REAL-WORLD PAYMENT EXAMPLE
    // ========================================
    
    interface Payment {
        // Abstract method
        void processPayment(double amount);
        
        // Default validation
        default boolean validateAmount(double amount) {
            return amount > 0 && amount < 1000000;
        }
        
        // Default logging
        default void logTransaction(double amount, String status) {
            System.out.println(String.format("  Transaction: $%.2f - Status: %s", 
                amount, status));
        }
        
        // Static utility
        static String formatCurrency(double amount) {
            return String.format("$%.2f", amount);
        }
        
        // Static factory method
        static Payment createCreditCardPayment() {
            return amount -> System.out.println("  Processing credit card: " + 
                formatCurrency(amount));
        }
        
        static Payment createPayPalPayment() {
            return amount -> System.out.println("  Processing PayPal: " + 
                formatCurrency(amount));
        }
    }
    
    static class CreditCardPayment implements Payment {
        @Override
        public void processPayment(double amount) {
            if (validateAmount(amount)) {
                System.out.println("  Charging credit card: " + 
                    Payment.formatCurrency(amount));
                logTransaction(amount, "SUCCESS");
            } else {
                logTransaction(amount, "FAILED");
            }
        }
    }
    
    // ========================================
    // 6. COMPARATOR EXAMPLE (REAL JAVA 8 API)
    // ========================================
    
    static class Person {
        private String name;
        private int age;
        private String city;
        
        public Person(String name, int age, String city) {
            this.name = name;
            this.age = age;
            this.city = city;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getCity() { return city; }
        
        @Override
        public String toString() {
            return String.format("  Person{name='%s', age=%d, city='%s'}", 
                name, age, city);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== DEFAULT AND STATIC METHODS DEMO ===\n");
        
        // ========================================
        // DEMO 1: BASIC DEFAULT METHODS
        // ========================================
        System.out.println("--- 1. Basic Default Methods ---");
        
        System.out.println("Car (using default methods):");
        Vehicle car = new Car();
        car.start();
        car.stop();    // Uses default implementation
        car.honk();    // Uses default implementation
        
        System.out.println("\nElectric Car (overriding default method):");
        Vehicle tesla = new ElectricCar();
        tesla.start();
        tesla.stop();   // Uses overridden implementation
        tesla.honk();   // Uses default implementation
        
        System.out.println("\nCalling static method:");
        Vehicle.displayInfo();  // Static method called on interface
        
        // ========================================
        // DEMO 2: MULTIPLE INHERITANCE
        // ========================================
        System.out.println("\n--- 2. Multiple Inheritance of Behavior ---");
        
        Duck duck = new Duck();
        System.out.println("Duck can:");
        duck.fly();     // From Flyable interface
        duck.swim();    // From Swimmable interface
        duck.move();    // Resolved diamond problem
        
        // ========================================
        // DEMO 3: STATIC METHODS IN INTERFACES
        // ========================================
        System.out.println("\n--- 3. Static Methods in Interfaces ---");
        
        System.out.println("Calculator utility methods:");
        System.out.println("  " + Calculator.calculate("+", 10, 5));
        System.out.println("  " + Calculator.calculate("-", 10, 5));
        System.out.println("  " + Calculator.calculate("*", 10, 5));
        System.out.println("  " + Calculator.calculate("/", 10, 5));
        
        // Direct calls to static methods
        System.out.println("\nDirect static method calls:");
        System.out.println("  Add: " + Calculator.add(20, 15));
        System.out.println("  Multiply: " + Calculator.multiply(7, 8));
        
        // ========================================
        // DEMO 4: LOGGER EXAMPLE
        // ========================================
        System.out.println("\n--- 4. Logger with Default Methods ---");
        
        Logger logger = new ConsoleLogger();
        logger.logInfo("Application started");
        logger.logWarning("Low memory");
        logger.logError("Connection failed");
        
        // Using static helper
        System.out.println("  Formatted: " + 
            Logger.formatMessage("DEBUG", "Test message"));
        
        // ========================================
        // DEMO 5: PAYMENT PROCESSING
        // ========================================
        System.out.println("\n--- 5. Payment Processing ---");
        
        System.out.println("Credit Card Payment:");
        Payment creditCard = new CreditCardPayment();
        creditCard.processPayment(99.99);
        creditCard.processPayment(1500000); // Will fail validation
        
        System.out.println("\nUsing factory methods:");
        Payment paypal = Payment.createPayPalPayment();
        paypal.processPayment(49.99);
        
        // ========================================
        // DEMO 6: COMPARATOR (REAL JAVA 8 EXAMPLE)
        // ========================================
        System.out.println("\n--- 6. Comparator Default Methods (Real Java 8) ---");
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 30, "New York"),
            new Person("Bob", 25, "London"),
            new Person("Charlie", 30, "Paris"),
            new Person("David", 25, "Tokyo")
        );
        
        System.out.println("Original order:");
        people.forEach(System.out::println);
        
        // Using Comparator's default method: thenComparing
        System.out.println("\nSorted by age, then by name:");
        people.sort(Comparator.comparingInt(Person::getAge)
                              .thenComparing(Person::getName));
        people.forEach(System.out::println);
        
        // Using Comparator's default method: reversed
        System.out.println("\nSorted by age (descending):");
        people.sort(Comparator.comparingInt(Person::getAge).reversed());
        people.forEach(System.out::println);
        
        // ========================================
        // DEMO 7: PRIORITY RULES
        // ========================================
        System.out.println("\n--- 7. Method Resolution Priority ---");
        System.out.println("Priority Rules:");
        System.out.println("  1. Class implementation wins over interface default");
        System.out.println("  2. More specific interface wins over less specific");
        System.out.println("  3. If conflict, implementing class MUST override");
        System.out.println("  4. Can call specific interface method with: InterfaceName.super.method()");
        
        // ========================================
        // DEMO 8: BENEFITS SUMMARY
        // ========================================
        System.out.println("\n--- 8. Benefits of Default & Static Methods ---");
        System.out.println("✅ Benefits:");
        System.out.println("  1. Backward Compatibility - Add methods without breaking code");
        System.out.println("  2. Interface Evolution - Evolve APIs over time");
        System.out.println("  3. Code Reuse - Share implementation across implementations");
        System.out.println("  4. Multiple Inheritance - Inherit behavior from multiple interfaces");
        System.out.println("  5. Utility Methods - Keep helpers with their interface");
        System.out.println("  6. Factory Methods - Create instances in the interface");
        
        System.out.println("\n❌ Avoid:");
        System.out.println("  1. Don't put complex business logic in default methods");
        System.out.println("  2. Don't make all methods default (defeats interface purpose)");
        System.out.println("  3. Don't create tight coupling between default methods");
        
        System.out.println("\n=== DEMO COMPLETED ===");
    }
}