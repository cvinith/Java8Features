package com.sample.java8;

import java.util.Arrays;
import java.util.List;

/**
 * Shows Java 8 method references.
 *
 * Why method references were introduced / what problem they solve:
 * - Often a lambda expression does nothing more than call an existing method.
 *   Example: n -> MethodReferencesDemo.printSquare(n)
 * - Method references provide a shorter, more readable way to express this:
 *   MethodReferencesDemo::printSquare.
 * - They make the intent clearer ("just call this method") and reduce duplication.
 */
public class MethodReferencesDemo {

    public static void main(String[] args) {
        // 1. Reference to a static method
        // MethodReferencesDemo::printSquare is a method reference that replaces a lambda like
        // n -> MethodReferencesDemo.printSquare(n)
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.forEach(MethodReferencesDemo::printSquare);

        // 2. Reference to an instance method of a particular object
        // demo::printNumber is equivalent to n -> demo.printNumber(n)
        MethodReferencesDemo demo = new MethodReferencesDemo();
        numbers.forEach(demo::printNumber);

        // 3. Reference to an instance method of an arbitrary object of a particular type
        // String::toUpperCase stands for s -> s.toUpperCase()
        // System.out::println stands for s -> System.out.println(s)
        List<String> names = Arrays.asList("bob", "alice", "charlie");
        names.replaceAll(String::toUpperCase);
        names.forEach(System.out::println);

        // 4. Reference to a constructor
        // Person::new is a constructor reference. It is equivalent to name -> new Person(name).
        names.stream()
             .map(Person::new) // calls Person(String name)
             .forEach(System.out::println);
    }

    // Static method used by a static method reference above.
    private static void printSquare(Integer n) {
        System.out.println("Square: " + n * n);
    }

    // Instance method used by an instance method reference above.
    private void printNumber(Integer n) {
        System.out.println("Number: " + n);
    }

    /** Simple class to demo constructor reference */
    static class Person {
        private final String name;

        Person(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "name='" + name + '\'' +
                    '}';
        }
    }
}