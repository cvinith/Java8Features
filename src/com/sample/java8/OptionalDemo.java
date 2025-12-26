package com.sample.java8;

import java.util.Optional;

/**
 * Shows Java 8 Optional usage.
 *
 * Why Optional was introduced / what problem it solves:
 * - In older Java code, methods often returned null to mean "no result".
 * - Callers had to remember to write manual null checks, and forgetting them caused
 *   frequent NullPointerException (NPE) bugs.
 * - Optional is a container object that may or may not hold a non-null value.
 *   It makes the "value may be absent" case explicit in the type system and
 *   encourages safer, more expressive handling instead of raw nulls.
 */
public class OptionalDemo {

    public static void main(String[] args) {
        // In real code we often get a value that might be null
        String mayBeNull = null;

        // ofNullable(value) creates an Optional that can hold either a non-null value or be empty
        // If mayBeNull is null -> opt is Optional.empty()
        // If mayBeNull is non-null -> opt is Optional.of(mayBeNull)
        Optional<String> opt = Optional.ofNullable(mayBeNull);

        // orElse(defaultValue) returns the wrapped value if present,
        // otherwise returns the given default value instead of causing a NullPointerException
        String result = opt.orElse("Default value");
        System.out.println("orElse example: " + result);

        // map(Function) applies the function only if a value is present and wraps the result in a new Optional
        // Here: if string is present -> take its length, otherwise skip and keep it empty.
        // Then orElse(0) returns 0 if the Optional is empty.
        int length = opt.map(String::length).orElse(0);
        System.out.println("map + orElse example (length): " + length);

        // of(value) creates an Optional that MUST hold a non-null value; passing null would throw NullPointerException
        Optional<String> nonEmpty = Optional.of("Java 8");

        // ifPresent(Consumer) executes the lambda only when a value is present, otherwise it does nothing
        // This lets you avoid manual null checks like "if (value != null) {...}".
        nonEmpty.ifPresent(s -> System.out.println("ifPresent example: " + s.toUpperCase()));
    }
}