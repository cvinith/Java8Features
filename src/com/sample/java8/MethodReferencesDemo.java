package com.sample.java8;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * Method References Demo - Complete Guide
 * 
 * WHAT IS A METHOD REFERENCE?
 * A method reference is a shorthand for a lambda expression that only calls an existing method.
 * Instead of: (args) -> ClassName.method(args)
 * You write: ClassName::method
 * 
 * WHY METHOD REFERENCES?
 * - More concise and readable than lambda expressions
 * - Clear intent: "just call this method"
 * - Reduce code duplication
 * - Better performance (compiler can optimize better)
 * 
 * FOUR TYPES OF METHOD REFERENCES:
 * 1. Static Method Reference:        ClassName::staticMethod
 * 2. Instance Method Reference:      object::instanceMethod
 * 3. Arbitrary Object Method Ref:    ClassName::instanceMethod
 * 4. Constructor Reference:          ClassName::new
 * 
 * USE :: (double colon) operator to create method references
 */
public class MethodReferencesDemo {

    public static void main(String[] args) {
        System.out.println("=== METHOD REFERENCES DEMO ===\n");
        
        // ========================================
        // 1. STATIC METHOD REFERENCE
        // ========================================
        System.out.println("--- 1. Static Method Reference: ClassName::staticMethod ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        
        // Lambda way
        System.out.println("  Lambda way:");
        numbers.forEach(n -> MethodReferencesDemo.printSquare(n));
        
        // Method reference way (cleaner!)
        System.out.println("\n  Method reference way:");
        numbers.forEach(MethodReferencesDemo::printSquare);
        
        // More examples of static method references
        System.out.println("\n  More static method references:");
        
        // Integer.parseInt - converts String to Integer
        List<String> stringNumbers = Arrays.asList("1", "2", "3", "4", "5");
        List<Integer> integers = stringNumbers.stream()
            .map(Integer::parseInt)  // Same as: s -> Integer.parseInt(s)
            .collect(Collectors.toList());
        System.out.println("    Parsed integers: " + integers);
        
        // Math.abs - absolute value
        List<Integer> values = Arrays.asList(-5, 10, -3, 7, -1);
        List<Integer> absoluteValues = values.stream()
            .map(Math::abs)  // Same as: n -> Math.abs(n)
            .collect(Collectors.toList());
        System.out.println("    Absolute values: " + absoluteValues);
        
        // ========================================
        // 2. INSTANCE METHOD OF PARTICULAR OBJECT
        // ========================================
        System.out.println("\n--- 2. Instance Method of Particular Object: object::method ---");
        
        MethodReferencesDemo demo = new MethodReferencesDemo();
        
        // Lambda way
        System.out.println("  Lambda way:");
        numbers.forEach(n -> demo.printNumber(n));
        
        // Method reference way
        System.out.println("\n  Method reference way:");
        numbers.forEach(demo::printNumber);
        
        // System.out.println is also an instance method reference!
        System.out.println("\n  Printing with System.out::println:");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(System.out::println);  // Same as: name -> System.out.println(name)
        
        // Custom printer example
        System.out.println("\n  Custom printer:");
        MessagePrinter printer = new MessagePrinter("[INFO]");
        names.forEach(printer::printMessage);  // Same as: name -> printer.printMessage(name)
        
        // ========================================
        // 3. INSTANCE METHOD OF ARBITRARY OBJECT
        // ========================================
        System.out.println("\n--- 3. Instance Method of Arbitrary Object: ClassName::method ---");
        
        // This looks like static method reference but it's different!
        // The first parameter becomes the object on which method is called
        
        List<String> words = Arrays.asList("apple", "banana", "cherry");
        
        // Lambda way: s -> s.toUpperCase()
        // Method reference way: String::toUpperCase
        System.out.println("  Converting to uppercase:");
        List<String> upperWords = words.stream()
            .map(String::toUpperCase)  // Each string calls its own toUpperCase()
            .collect(Collectors.toList());
        System.out.println("    " + upperWords);
        
        // String.length() example
        System.out.println("\n  Getting string lengths:");
        List<Integer> lengths = words.stream()
            .map(String::length)  // Same as: s -> s.length()
            .collect(Collectors.toList());
        System.out.println("    " + lengths);
        
        // Sorting with String::compareToIgnoreCase
        System.out.println("\n  Sorting case-insensitive:");
        List<String> mixed = Arrays.asList("Zebra", "apple", "Banana");
        mixed.sort(String::compareToIgnoreCase);  // Same as: (s1, s2) -> s1.compareToIgnoreCase(s2)
        System.out.println("    " + mixed);
        
        // String.startsWith example with custom objects
        System.out.println("\n  Filtering strings starting with 'a':");
        List<String> startsWithA = words.stream()
            .filter(s -> s.startsWith("a"))
            .collect(Collectors.toList());
        System.out.println("    " + startsWithA);
        
        // ========================================
        // 4. CONSTRUCTOR REFERENCE
        // ========================================
        System.out.println("\n--- 4. Constructor Reference: ClassName::new ---");
        
        // Creating Person objects from names
        System.out.println("  Creating Person objects:");
        List<Person> people = names.stream()
            .map(Person::new)  // Same as: name -> new Person(name)
            .collect(Collectors.toList());
        people.forEach(System.out::println);
        
        // ArrayList::new - creating a new list
        System.out.println("\n  Using Supplier with constructor reference:");
        Supplier<List<String>> listSupplier = ArrayList::new;  // Same as: () -> new ArrayList<>()
        List<String> newList = listSupplier.get();
        newList.add("Item 1");
        newList.add("Item 2");
        System.out.println("    New list: " + newList);
        
        // Creating array with constructor reference
        System.out.println("\n  Creating array:");
        String[] array = words.stream()
            .toArray(String[]::new);  // Same as: size -> new String[size]
        System.out.println("    Array: " + Arrays.toString(array));
        
        // Employee constructor reference with multiple parameters
        System.out.println("\n  Creating Employee objects:");
        BiFunction<String, Integer, Employee> employeeCreator = Employee::new;
        Employee emp1 = employeeCreator.apply("John Doe", 50000);
        Employee emp2 = employeeCreator.apply("Jane Smith", 60000);
        System.out.println("    " + emp1);
        System.out.println("    " + emp2);
        
        // ========================================
        // 5. LAMBDA VS METHOD REFERENCE COMPARISON
        // ========================================
        System.out.println("\n--- 5. Lambda vs Method Reference Comparison ---");
        
        System.out.println("  Example 1: Printing numbers");
        System.out.println("    Lambda:           numbers.forEach(n -> System.out.println(n))");
        System.out.println("    Method Reference: numbers.forEach(System.out::println)");
        
        System.out.println("\n  Example 2: Converting to uppercase");
        System.out.println("    Lambda:           words.stream().map(s -> s.toUpperCase())");
        System.out.println("    Method Reference: words.stream().map(String::toUpperCase)");
        
        System.out.println("\n  Example 3: Parsing integers");
        System.out.println("    Lambda:           strings.stream().map(s -> Integer.parseInt(s))");
        System.out.println("    Method Reference: strings.stream().map(Integer::parseInt)");
        
        System.out.println("\n  Example 4: Creating objects");
        System.out.println("    Lambda:           names.stream().map(name -> new Person(name))");
        System.out.println("    Method Reference: names.stream().map(Person::new)");
        
        // ========================================
        // 6. WHEN TO USE METHOD REFERENCES
        // ========================================
        System.out.println("\n--- 6. When to Use Method References ---");
        
        System.out.println("  ✅ USE Method Reference when:");
        System.out.println("    - Lambda just calls one method");
        System.out.println("    - Parameters match exactly");
        System.out.println("    - Improves readability");
        
        System.out.println("\n  ❌ USE Lambda when:");
        System.out.println("    - Need to transform parameters");
        System.out.println("    - Multiple operations");
        System.out.println("    - Complex logic");
        
        // Good use of method reference
        List<String> items = Arrays.asList("a", "b", "c");
        items.forEach(System.out::println);  // ✅ Clear and concise
        
        // Lambda is better here
        items.forEach(item -> System.out.println("Item: " + item));  // ✅ Transformation needed
        
        // ========================================
        // 7. REAL-WORLD PRACTICAL EXAMPLES
        // ========================================
        System.out.println("\n--- 7. Real-World Examples ---");
        
        // Example 1: Data Processing Pipeline
        System.out.println("  Data Processing Pipeline:");
        List<String> rawData = Arrays.asList("  hello  ", "  WORLD  ", "  Java  ");
        List<String> processedData = rawData.stream()
            .map(String::trim)           // Remove whitespace
            .map(String::toLowerCase)    // Convert to lowercase
            .filter(s -> !s.isEmpty())   // Filter empty (lambda needed for logic)
            .collect(Collectors.toList());
        System.out.println("    Processed: " + processedData);
        
        // Example 2: Sorting with Comparator
        System.out.println("\n  Sorting employees by salary:");
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 60000),
            new Employee("Bob", 50000),
            new Employee("Charlie", 70000)
        );
        employees.sort(Comparator.comparingInt(Employee::getSalary));
        employees.forEach(System.out::println);
        
        // Example 3: Grouping and Collecting
        System.out.println("\n  Grouping people by name length:");
        Map<Integer, List<Person>> groupedByLength = people.stream()
            .collect(Collectors.groupingBy(p -> p.getName().length()));  // Lambda needed
        System.out.println("    " + groupedByLength);
        
        System.out.println("\n=== DEMO COMPLETED ===");
    }

    // ========================================
    // HELPER METHODS AND CLASSES
    // ========================================
    
    /**
     * Static method for printing square of a number
     * Used in static method reference example
     */
    private static void printSquare(Integer n) {
        System.out.println("    Square of " + n + " = " + (n * n));
    }

    /**
     * Instance method for printing a number
     * Used in instance method reference example
     */
    private void printNumber(Integer n) {
        System.out.println("    Number: " + n);
    }

    /**
     * Custom printer class to demonstrate instance method references
     */
    static class MessagePrinter {
        private String prefix;
        
        public MessagePrinter(String prefix) {
            this.prefix = prefix;
        }
        
        public void printMessage(String message) {
            System.out.println("    " + prefix + " " + message);
        }
    }

    /**
     * Person class for constructor reference examples
     */
    static class Person {
        private final String name;

        public Person(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return "    Person{name='" + name + "'}";
        }
    }
    
    /**
     * Employee class for constructor reference with multiple parameters
     */
    static class Employee {
        private final String name;
        private final int salary;
        
        public Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }
        
        public String getName() {
            return name;
        }
        
        public int getSalary() {
            return salary;
        }
        
        @Override
        public String toString() {
            return "    Employee{name='" + name + "', salary=" + salary + "}";
        }
    }
}