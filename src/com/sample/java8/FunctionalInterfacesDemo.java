package com.sample.java8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Shows core Java 8 functional interfaces with simple examples.
 *
 * Simple explanation:
 * - A "functional interface" is just an interface with exactly one abstract method.
 * - A lambda like (x) -> x * 2 cannot stand alone; it must be stored in a variable
 *   or passed as a parameter. That variable/parameter has a type. This type is the
 *   "target type" of the lambda.
 * - In Java, the target type for a lambda must always be a functional interface.
 *   The lambda becomes the implementation of that single abstract method.
 * - Java 8 added ready-made functional interfaces (Predicate, Function, Supplier,
 *   Consumer, etc.) so we do not have to create our own tiny interfaces every time
 *   we want to pass a small piece of behavior (a lambda).
 */
public class FunctionalInterfacesDemo {

    public static void main(String[] args) {
        // Predicate<T> represents a boolean-valued function of one argument.
        // Here it checks if a String is not null and has length greater than 3.
        Predicate<String> isLongerThan3 = s -> s != null && s.length() > 3;
        System.out.println("Predicate example: 'Java' longer than 3? " + isLongerThan3.test("Java"));

        // Function<T,R> represents a function that accepts one argument and produces a result.
        // Here it converts a String to its length, returning 0 when the input is null.
        Function<String, Integer> stringLength = s -> s == null ? 0 : s.length();
        System.out.println("Function example: length of 'Lambda' = " + stringLength.apply("Lambda"));

        // Supplier<T> represents a supplier of results with no input arguments.
        // It is used to lazily provide or generate a value when get() is called.
        Supplier<Double> randomSupplier = () -> Math.random();
        System.out.println("Supplier example: random = " + randomSupplier.get());

        // Consumer<T> represents an operation that takes a single argument and returns no result (void).
        // It is typically used for operations that have side effects, like printing.
        Consumer<String> printer = msg -> System.out.println("Consumer example: " + msg);
        printer.accept("Hello from Java 8 functional interfaces");
    }
}