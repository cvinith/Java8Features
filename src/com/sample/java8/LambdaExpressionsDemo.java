package com.sample.java8;

import java.util.Arrays;
import java.util.List;

/**
 * Shows Java 8 lambda expressions in action.
 *
 * Why lambdas were introduced / what problem they solve:
 * - Before Java 8, passing behavior usually meant creating anonymous inner classes,
 *   which were verbose and hard to read.
 * - Lambdas provide a compact syntax to pass small pieces of behavior (functions)
 *   as values, making code more concise and more functional in style.
 * - This fits especially well with APIs that operate on collections (like streams)
 *   and event listeners, where we frequently pass short callbacks.
 */
public class LambdaExpressionsDemo {

    @FunctionalInterface
    interface MathOperation {
        // Single abstract method makes this a functional interface, so it can be implemented with a lambda.
        int operate(int a, int b);
    }

    public static void main(String[] args) {
        // 1. Lambdas with a custom functional interface
        // (a, b) -> a + b is a lambda expression implementing MathOperation. The body returns a + b.
        MathOperation add = (a, b) -> a + b;               // expression body (no braces, implicit return)

        // When we need multiple statements or explicit return, we can use a block body with { }.
        MathOperation multiply = (a, b) -> { return a * b; }; // block body (braces + explicit return)

        System.out.println("Lambda add: 2 + 3 = " + add.operate(2, 3));
        System.out.println("Lambda multiply: 4 * 5 = " + multiply.operate(4, 5));

        // 2. Lambdas with collections (forEach)
        // forEach takes a Consumer<T>. The lambda "name -> ..." is executed once for each list element.
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(name -> System.out.println("Hello " + name));
    }
}