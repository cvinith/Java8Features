package com.sample.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * Functional Interfaces Demo - Complete Guide
 * 
 * WHAT IS A FUNCTIONAL INTERFACE?
 * A functional interface is an interface with exactly ONE abstract method.
 * It can have multiple default or static methods, but only one abstract method.
 * 
 * WHY FUNCTIONAL INTERFACES MATTER:
 * - Lambda expressions need a "target type" - this is always a functional interface
 * - Java 8 provides built-in functional interfaces in java.util.function package
 * - These cover most common use cases: testing, consuming, supplying, transforming
 * 
 * KEY BUILT-IN INTERFACES:
 * - Predicate<T>: Takes T, returns boolean (for testing/filtering)
 * - Consumer<T>: Takes T, returns nothing (for side effects)
 * - Supplier<T>: Takes nothing, returns T (for providing values)
 * - Function<T,R>: Takes T, returns R (for transformation)
 * - UnaryOperator<T>: Takes T, returns T (special case of Function)
 * - BinaryOperator<T>: Takes two T's, returns T (for combining)
 * - BiFunction<T,U,R>: Takes T and U, returns R (two-parameter function)
 * 
 * @FunctionalInterface annotation is optional but recommended for clarity
 */
public class FunctionalInterfacesDemo {

    public static void main(String[] args) {
        System.out.println("=== FUNCTIONAL INTERFACES DEMO ===\n");
        
        // ========================================
        // 1. PREDICATE<T> - Test a Condition
        // ========================================
        System.out.println("--- 1. Predicate<T> - Testing Conditions ---");
        
        // Predicate takes one argument and returns boolean
        Predicate<String> isLongerThan3 = s -> s != null && s.length() > 3;
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        
        System.out.println("  'Java' longer than 3? " + isLongerThan3.test("Java"));
        System.out.println("  'Hi' longer than 3? " + isLongerThan3.test("Hi"));
        System.out.println("  4 is even? " + isEven.test(4));
        System.out.println("  5 is even? " + isEven.test(5));
        System.out.println("  -5 is positive? " + isPositive.test(-5));
        
        // Combining predicates with AND, OR, NEGATE
        Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);
        Predicate<Integer> isPositiveOrEven = isPositive.or(isEven);
        Predicate<Integer> isNotPositive = isPositive.negate();
        
        System.out.println("\n  Combining Predicates:");
        System.out.println("    4 is positive AND even? " + isPositiveAndEven.test(4));
        System.out.println("    -2 is positive OR even? " + isPositiveOrEven.test(-2));
        System.out.println("    -5 is NOT positive? " + isNotPositive.test(-5));
        
        // Real-world use: Filtering collections
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenPositiveNumbers = numbers.stream()
            .filter(isPositiveAndEven)
            .collect(Collectors.toList());
        System.out.println("\n  Even positive numbers: " + evenPositiveNumbers);
        
        // ========================================
        // 2. CONSUMER<T> - Accept and Process
        // ========================================
        System.out.println("\n--- 2. Consumer<T> - Processing Data ---");
        
        // Consumer takes one argument and returns nothing (void)
        Consumer<String> printer = msg -> System.out.println("  Message: " + msg);
        Consumer<String> upperCasePrinter = msg -> System.out.println("  UPPERCASE: " + msg.toUpperCase());
        Consumer<Integer> squarePrinter = n -> System.out.println("  Square of " + n + " = " + (n * n));
        
        printer.accept("Hello from Consumer");
        upperCasePrinter.accept("java 8");
        squarePrinter.accept(5);
        
        // Chaining consumers with andThen
        Consumer<String> combined = printer.andThen(upperCasePrinter);
        System.out.println("\n  Chained consumers:");
        combined.accept("Lambda");
        
        // Real-world use: Processing list items
        System.out.println("\n  Processing list items:");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(name -> System.out.println("    Hello, " + name));
        
        // ========================================
        // 3. SUPPLIER<T> - Supply a Value
        // ========================================
        System.out.println("\n--- 3. Supplier<T> - Providing Values ---");
        
        // Supplier takes no arguments and returns a value
        Supplier<Double> randomSupplier = () -> Math.random();
        Supplier<String> greetingSupplier = () -> "Hello, World!";
        Supplier<Integer> constantSupplier = () -> 42;
        Supplier<Long> timestampSupplier = () -> System.currentTimeMillis();
        
        System.out.println("  Random number: " + randomSupplier.get());
        System.out.println("  Greeting: " + greetingSupplier.get());
        System.out.println("  Constant: " + constantSupplier.get());
        System.out.println("  Timestamp: " + timestampSupplier.get());
        
        // Real-world use: Lazy initialization, factory pattern
        System.out.println("\n  Lazy initialization example:");
        Supplier<List<String>> listFactory = () -> {
            System.out.println("    Creating new list...");
            return Arrays.asList("Item1", "Item2", "Item3");
        };
        // List is only created when get() is called
        List<String> myList = listFactory.get();
        System.out.println("    List: " + myList);
        
        // ========================================
        // 4. FUNCTION<T, R> - Transform Input
        // ========================================
        System.out.println("\n--- 4. Function<T, R> - Transforming Data ---");
        
        // Function takes one argument of type T and returns result of type R
        Function<String, Integer> stringLength = s -> s == null ? 0 : s.length();
        Function<Integer, Integer> square = n -> n * n;
        Function<String, String> toUpperCase = s -> s.toUpperCase();
        Function<Integer, String> intToString = n -> "Number: " + n;
        
        System.out.println("  Length of 'Lambda': " + stringLength.apply("Lambda"));
        System.out.println("  Square of 5: " + square.apply(5));
        System.out.println("  Uppercase 'hello': " + toUpperCase.apply("hello"));
        System.out.println("  Convert 42 to string: " + intToString.apply(42));
        
        // Composing functions with compose and andThen
        Function<Integer, Integer> addOne = n -> n + 1;
        Function<Integer, Integer> multiplyByTwo = n -> n * 2;
        
        // andThen: first this function, then the next
        Function<Integer, Integer> addThenMultiply = addOne.andThen(multiplyByTwo);
        System.out.println("\n  (5 + 1) * 2 = " + addThenMultiply.apply(5)); // (5+1)*2 = 12
        
        // compose: first the parameter function, then this function
        Function<Integer, Integer> multiplyThenAdd = addOne.compose(multiplyByTwo);
        System.out.println("  (5 * 2) + 1 = " + multiplyThenAdd.apply(5)); // (5*2)+1 = 11
        
        // Real-world use: Data transformation pipeline
        System.out.println("\n  Data transformation pipeline:");
        List<String> rawData = Arrays.asList("  java  ", "  python  ", "  javascript  ");
        List<Integer> lengths = rawData.stream()
            .map(s -> s.trim())           // Function<String, String>
            .map(s -> s.toUpperCase())    // Function<String, String>
            .map(s -> s.length())         // Function<String, Integer>
            .collect(Collectors.toList());
        System.out.println("    Lengths: " + lengths);
        
        // ========================================
        // 5. UNARYOPERATOR<T> - Same Type Transform
        // ========================================
        System.out.println("\n--- 5. UnaryOperator<T> - Same Type Transformation ---");
        
        // UnaryOperator is a special Function where input and output are same type
        UnaryOperator<Integer> increment = n -> n + 1;
        UnaryOperator<Integer> doubleIt = n -> n * 2;
        UnaryOperator<String> reverse = s -> new StringBuilder(s).reverse().toString();
        
        System.out.println("  Increment 5: " + increment.apply(5));
        System.out.println("  Double 7: " + doubleIt.apply(7));
        System.out.println("  Reverse 'hello': " + reverse.apply("hello"));
        
        // Real-world use: In-place transformations
        List<String> words = Arrays.asList("apple", "banana", "cherry");
        System.out.println("\n  Original words: " + words);
        words.replaceAll(String::toUpperCase); // UnaryOperator<String>
        System.out.println("  Uppercase words: " + words);
        
        // ========================================
        // 6. BINARYOPERATOR<T> - Combine Two Values
        // ========================================
        System.out.println("\n--- 6. BinaryOperator<T> - Combining Values ---");
        
        // BinaryOperator takes two arguments of same type and returns same type
        BinaryOperator<Integer> add = (a, b) -> a + b;
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
        BinaryOperator<String> concat = (s1, s2) -> s1 + s2;
        
        System.out.println("  5 + 3 = " + add.apply(5, 3));
        System.out.println("  4 * 6 = " + multiply.apply(4, 6));
        System.out.println("  Max(10, 25) = " + max.apply(10, 25));
        System.out.println("  Concat 'Hello' + 'World' = " + concat.apply("Hello", "World"));
        
        // Real-world use: Reducing collections
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        Integer sum = nums.stream().reduce(0, add);
        Integer product = nums.stream().reduce(1, multiply);
        System.out.println("\n  Sum of [1,2,3,4,5]: " + sum);
        System.out.println("  Product of [1,2,3,4,5]: " + product);
        
        // ========================================
        // 7. BIFUNCTION<T, U, R> - Two Different Inputs
        // ========================================
        System.out.println("\n--- 7. BiFunction<T, U, R> - Two Parameter Function ---");
        
        // BiFunction takes two arguments (can be different types) and returns a result
        BiFunction<String, Integer, String> repeatString = (s, n) -> s.repeat(n);
        BiFunction<Integer, Integer, Double> divide = (a, b) -> b != 0 ? (double) a / b : 0.0;
        BiFunction<String, String, Integer> compareLength = (s1, s2) -> 
            Integer.compare(s1.length(), s2.length());
        
        System.out.println("  Repeat 'Hi' 3 times: " + repeatString.apply("Hi", 3));
        System.out.println("  Divide 10 by 3: " + divide.apply(10, 3));
        System.out.println("  Compare length 'Java' vs 'Python': " + compareLength.apply("Java", "Python"));
        
        // Real-world use: Combining data from two sources
        BiFunction<String, Integer, String> createUser = (name, age) -> 
            "User{name='" + name + "', age=" + age + "}";
        System.out.println("\n  Creating user: " + createUser.apply("Alice", 25));
        
        // ========================================
        // 8. BIPREDICATE<T, U> - Test Two Values
        // ========================================
        System.out.println("\n--- 8. BiPredicate<T, U> - Testing Two Values ---");
        
        // BiPredicate takes two arguments and returns boolean
        BiPredicate<String, String> startsWith = (str, prefix) -> str.startsWith(prefix);
        BiPredicate<Integer, Integer> isGreaterThan = (a, b) -> a > b;
        BiPredicate<String, Integer> lengthEquals = (str, len) -> str.length() == len;
        
        System.out.println("  'Hello' starts with 'He'? " + startsWith.test("Hello", "He"));
        System.out.println("  10 > 5? " + isGreaterThan.test(10, 5));
        System.out.println("  'Java' length equals 4? " + lengthEquals.test("Java", 4));
        
        // ========================================
        // 9. BICONSUMER<T, U> - Process Two Values
        // ========================================
        System.out.println("\n--- 9. BiConsumer<T, U> - Processing Two Values ---");
        
        // BiConsumer takes two arguments and returns nothing
        BiConsumer<String, Integer> printInfo = (name, age) -> 
            System.out.println("  Name: " + name + ", Age: " + age);
        
        printInfo.accept("Bob", 30);
        printInfo.accept("Alice", 25);
        
        // ========================================
        // 10. REAL-WORLD PRACTICAL EXAMPLES
        // ========================================
        System.out.println("\n--- 10. Real-World Use Cases ---");
        
        // Example 1: Email Validator
        System.out.println("  Email Validator:");
        Predicate<String> isValidEmail = email -> 
            email != null && email.contains("@") && email.contains(".");
        
        List<String> emails = Arrays.asList("test@example.com", "invalid", "user@domain.org");
        List<String> validEmails = emails.stream()
            .filter(isValidEmail)
            .collect(Collectors.toList());
        System.out.println("    Valid emails: " + validEmails);
        
        // Example 2: Data Cleaner
        System.out.println("\n  Data Cleaner:");
        Function<String, String> dataCleaner = s -> {
            if (s == null) return "";
            return s.trim().toUpperCase();
        };
        
        List<String> dirtyData = Arrays.asList("  hello  ", null, "  WORLD  ");
        List<String> cleanData = dirtyData.stream()
            .map(dataCleaner)
            .filter(s -> !s.isEmpty())
            .collect(Collectors.toList());
        System.out.println("    Clean data: " + cleanData);
        
        // Example 3: Price Calculator
        System.out.println("\n  Price Calculator:");
        BiFunction<Double, Double, Double> applyDiscount = (price, discount) -> 
            price - (price * discount / 100);
        
        double originalPrice = 100.0;
        double discountPercent = 20.0;
        double finalPrice = applyDiscount.apply(originalPrice, discountPercent);
        System.out.println("    Original: $" + originalPrice + 
                          ", Discount: " + discountPercent + "%" +
                          ", Final: $" + finalPrice);
        
        System.out.println("\n=== DEMO COMPLETED ===");
    }
}