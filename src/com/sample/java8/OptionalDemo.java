package com.sample.java8;

import java.util.Optional;
import java.util.Arrays;
import java.util.List;

/**
 * Optional Class Demo - Complete Guide
 * 
 * WHAT IS OPTIONAL?
 * Optional is a container object that may or may not contain a non-null value.
 * It's a way to represent "value is present" or "value is absent" without using null.
 * 
 * THE NULL PROBLEM (Before Java 8):
 * - Methods return null to indicate "no value"
 * - Forgetting null checks causes NullPointerException
 * - No way to know from method signature if null is possible
 * 
 * OPTIONAL SOLUTION:
 * - Makes "absence of value" explicit in the type system
 * - Forces you to handle the "no value" case
 * - Provides functional methods to work with values safely
 * - Reduces NullPointerException bugs
 * 
 * KEY METHODS:
 * - Optional.of(value) - Creates Optional, throws exception if value is null
 * - Optional.ofNullable(value) - Creates Optional, empty if value is null
 * - Optional.empty() - Creates empty Optional
 * - isPresent() - Check if value exists
 * - get() - Get value (unsafe, throws exception if empty)
 * - orElse(default) - Get value or default
 * - orElseGet(supplier) - Get value or compute default
 * - orElseThrow(exception) - Get value or throw exception
 * - map(function) - Transform value if present
 * - flatMap(function) - Transform and flatten
 * - filter(predicate) - Keep value only if it matches condition
 * - ifPresent(consumer) - Perform action if value present
 */
public class OptionalDemo {

    public static void main(String[] args) {
        System.out.println("=== OPTIONAL CLASS DEMO ===\n");
        
        // ========================================
        // 1. CREATING OPTIONAL OBJECTS
        // ========================================
        System.out.println("--- 1. Creating Optional Objects ---");
        
        // Optional.of() - value must NOT be null
        Optional<String> nonEmptyOpt = Optional.of("Hello");
        System.out.println("  Optional.of('Hello'): " + nonEmptyOpt);
        
        // Optional.of(null) throws NullPointerException
        try {
            Optional.of(null);
        } catch (NullPointerException e) {
            System.out.println("  Optional.of(null): Throws NullPointerException! ❌");
        }
        
        // Optional.ofNullable() - value can be null
        Optional<String> nullableOpt = Optional.ofNullable("World");
        Optional<String> nullOpt = Optional.ofNullable(null);
        System.out.println("  Optional.ofNullable('World'): " + nullableOpt);
        System.out.println("  Optional.ofNullable(null): " + nullOpt);
        
        // Optional.empty() - explicitly create empty Optional
        Optional<String> emptyOpt = Optional.empty();
        System.out.println("  Optional.empty(): " + emptyOpt);
        
        // ========================================
        // 2. CHECKING IF VALUE IS PRESENT
        // ========================================
        System.out.println("\n--- 2. Checking if Value is Present ---");
        
        Optional<String> presentOpt = Optional.of("Java");
        Optional<String> absentOpt = Optional.empty();
        
        System.out.println("  presentOpt.isPresent(): " + presentOpt.isPresent());  // true
        System.out.println("  absentOpt.isPresent(): " + absentOpt.isPresent());    // false
        
        // Java 11+: isEmpty()
        System.out.println("  absentOpt.isEmpty(): " + absentOpt.isEmpty());        // true
        
        // ========================================
        // 3. GETTING THE VALUE SAFELY
        // ========================================
        System.out.println("\n--- 3. Getting the Value Safely ---");
        
        // ❌ UNSAFE: get() - throws NoSuchElementException if empty
        System.out.println("  Using get() (UNSAFE):");
        System.out.println("    presentOpt.get(): " + presentOpt.get());
        try {
            absentOpt.get();
        } catch (Exception e) {
            System.out.println("    absentOpt.get(): Throws exception! ❌");
        }
        
        // ✅ SAFE: orElse() - returns default value if empty
        System.out.println("\n  Using orElse() (SAFE):");
        String value1 = presentOpt.orElse("Default");
        String value2 = absentOpt.orElse("Default");
        System.out.println("    presentOpt.orElse('Default'): " + value1);
        System.out.println("    absentOpt.orElse('Default'): " + value2);
        
        // ✅ SAFE: orElseGet() - computes default only if needed
        System.out.println("\n  Using orElseGet() (SAFE + LAZY):");
        String value3 = presentOpt.orElseGet(() -> {
            System.out.println("      Computing default value...");
            return "Computed Default";
        });
        System.out.println("    Result: " + value3);  // Default is NOT computed!
        
        String value4 = absentOpt.orElseGet(() -> {
            System.out.println("      Computing default value...");
            return "Computed Default";
        });
        System.out.println("    Result: " + value4);  // Default IS computed
        
        // ✅ SAFE: orElseThrow() - throws custom exception
        System.out.println("\n  Using orElseThrow() (SAFE with custom exception):");
        try {
            String value5 = absentOpt.orElseThrow(() -> 
                new IllegalArgumentException("Value is required!"));
        } catch (IllegalArgumentException e) {
            System.out.println("    Exception: " + e.getMessage());
        }
        
        // ========================================
        // 4. TRANSFORMING VALUES WITH MAP
        // ========================================
        System.out.println("\n--- 4. Transforming Values with map() ---");
        
        Optional<String> name = Optional.of("john");
        
        // Transform to uppercase
        Optional<String> upperName = name.map(String::toUpperCase);
        System.out.println("  Original: " + name.get());
        System.out.println("  Uppercase: " + upperName.get());
        
        // Get string length
        Optional<Integer> length = name.map(String::length);
        System.out.println("  Length: " + length.get());
        
        // Chain multiple transformations
        String result = Optional.of("  hello  ")
            .map(String::trim)
            .map(String::toUpperCase)
            .orElse("UNKNOWN");
        System.out.println("  Chained transformations: " + result);
        
        // map on empty Optional does nothing
        Optional<Integer> emptyLength = Optional.<String>empty()
            .map(String::length);
        System.out.println("  Map on empty Optional: " + emptyLength.orElse(-1));
        
        // ========================================
        // 5. FILTERING VALUES
        // ========================================
        System.out.println("\n--- 5. Filtering Values with filter() ---");
        
        Optional<Integer> number = Optional.of(42);
        
        // Keep only if even
        Optional<Integer> evenNumber = number.filter(n -> n % 2 == 0);
        System.out.println("  42 is even? " + evenNumber.isPresent());  // true
        
        // Keep only if greater than 50
        Optional<Integer> bigNumber = number.filter(n -> n > 50);
        System.out.println("  42 > 50? " + bigNumber.isPresent());      // false
        
        // Real-world example: Validate email
        Optional<String> email = Optional.of("user@example.com");
        Optional<String> validEmail = email
            .filter(e -> e.contains("@"))
            .filter(e -> e.contains("."));
        System.out.println("  Valid email: " + validEmail.orElse("Invalid"));
        
        // ========================================
        // 6. FLATMAP FOR NESTED OPTIONALS
        // ========================================
        System.out.println("\n--- 6. FlatMap for Nested Optionals ---");
        
        // Problem: map returns Optional<Optional<T>>
        Optional<String> str = Optional.of("123");
        
        // map returns Optional<Optional<Integer>> - nested!
        Optional<Optional<Integer>> nested = str.map(s -> Optional.of(Integer.parseInt(s)));
        System.out.println("  Nested Optional (map): " + nested);
        
        // flatMap returns Optional<Integer> - flattened!
        Optional<Integer> flattened = str.flatMap(s -> Optional.of(Integer.parseInt(s)));
        System.out.println("  Flattened Optional (flatMap): " + flattened);
        
        // Real-world example: Safe navigation
        Person person = new Person("Alice", new Address("New York"));
        String city = getCity(person);
        System.out.println("  City: " + city);
        
        // ========================================
        // 7. PERFORMING ACTIONS WITH IFPRESENT
        // ========================================
        System.out.println("\n--- 7. Performing Actions with ifPresent() ---");
        
        Optional<String> greeting = Optional.of("Hello");
        Optional<String> empty = Optional.empty();
        
        // Old way with isPresent() and get()
        System.out.println("  Old way (isPresent + get):");
        if (greeting.isPresent()) {
            System.out.println("    " + greeting.get());
        }
        
        // Better way with ifPresent()
        System.out.println("\n  Better way (ifPresent):");
        greeting.ifPresent(g -> System.out.println("    " + g));
        empty.ifPresent(g -> System.out.println("    " + g));  // Does nothing
        
        // Java 9+: ifPresentOrElse()
        System.out.println("\n  Java 9+ ifPresentOrElse():");
        greeting.ifPresentOrElse(
            g -> System.out.println("    Present: " + g),
            () -> System.out.println("    Not present")
        );
        
        // ========================================
        // 8. REAL-WORLD PRACTICAL EXAMPLES
        // ========================================
        System.out.println("\n--- 8. Real-World Examples ---");
        
        // Example 1: User repository
        System.out.println("  Example 1: User Repository");
        Optional<User> user = findUserById(123);
        String userName = user
            .map(User::getName)
            .map(String::toUpperCase)
            .orElse("GUEST");
        System.out.println("    User name: " + userName);
        
        // Example 2: Configuration management
        System.out.println("\n  Example 2: Configuration Management");
        String dbUrl = getConfig("db.url")
            .filter(url -> !url.isEmpty())
            .orElse("localhost:5432");
        System.out.println("    Database URL: " + dbUrl);
        
        // Example 3: Safe division
        System.out.println("\n  Example 3: Safe Division");
        Optional<Integer> result1 = safeDivide(10, 2);
        Optional<Integer> result2 = safeDivide(10, 0);
        System.out.println("    10 / 2 = " + result1.orElse(-1));
        System.out.println("    10 / 0 = " + result2.orElse(-1));
        
        // Example 4: Processing list of optionals
        System.out.println("\n  Example 4: Processing List of Optionals");
        List<Optional<String>> optionals = Arrays.asList(
            Optional.of("Apple"),
            Optional.empty(),
            Optional.of("Banana"),
            Optional.empty(),
            Optional.of("Cherry")
        );
        
        List<String> values = optionals.stream()
            .filter(Optional::isPresent)
            .map(Optional::get)
            .collect(java.util.stream.Collectors.toList());
        System.out.println("    Values: " + values);
        
        // ========================================
        // 9. BEST PRACTICES AND ANTI-PATTERNS
        // ========================================
        System.out.println("\n--- 9. Best Practices ---");
        
        System.out.println("  ✅ DO:");
        System.out.println("    - Use Optional as return type");
        System.out.println("    - Use orElse/orElseGet instead of get()");
        System.out.println("    - Chain operations for clarity");
        System.out.println("    - Use ifPresent for side effects");
        
        System.out.println("\n  ❌ DON'T:");
        System.out.println("    - Don't use Optional for fields");
        System.out.println("    - Don't use Optional for method parameters");
        System.out.println("    - Don't call get() without checking");
        System.out.println("    - Don't return null instead of Optional.empty()");
        
        System.out.println("\n=== DEMO COMPLETED ===");
    }
    
    // ========================================
    // HELPER METHODS AND CLASSES
    // ========================================
    
    /**
     * Example: Safe navigation through nested objects
     */
    private static String getCity(Person person) {
        return Optional.ofNullable(person)
            .flatMap(p -> Optional.ofNullable(p.getAddress()))
            .map(Address::getCity)
            .orElse("Unknown");
    }
    
    /**
     * Example: Repository method returning Optional
     */
    private static Optional<User> findUserById(int id) {
        // Simulate database lookup
        if (id == 123) {
            return Optional.of(new User("Alice", "alice@example.com"));
        }
        return Optional.empty();
    }
    
    /**
     * Example: Configuration method returning Optional
     */
    private static Optional<String> getConfig(String key) {
        // Simulate config lookup
        if (key.equals("db.url")) {
            return Optional.of("postgresql://localhost:5432/mydb");
        }
        return Optional.empty();
    }
    
    /**
     * Example: Safe division that returns Optional
     */
    private static Optional<Integer> safeDivide(int a, int b) {
        return b == 0 ? Optional.empty() : Optional.of(a / b);
    }
    
    /**
     * Person class for demonstration
     */
    static class Person {
        private String name;
        private Address address;
        
        public Person(String name, Address address) {
            this.name = name;
            this.address = address;
        }
        
        public String getName() { return name; }
        public Address getAddress() { return address; }
    }
    
    /**
     * Address class for demonstration
     */
    static class Address {
        private String city;
        
        public Address(String city) {
            this.city = city;
        }
        
        public String getCity() { return city; }
    }
    
    /**
     * User class for demonstration
     */
    static class User {
        private String name;
        private String email;
        
        public User(String name, String email) {
            this.name = name;
            this.email = email;
        }
        
        public String getName() { return name; }
        public String getEmail() { return email; }
    }
}