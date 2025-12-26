package com.sample.java8;

/**
 * Shows default and static methods in interfaces (Java 8).
 *
 * Why this feature was introduced (default + static methods in interfaces)?
 * - Before Java 8, interfaces could only contain abstract methods.
 * - If we wanted to add a new method to an existing interface that many classes implemented,
 *   all those classes had to be modified, otherwise they would not compile.
 * - Default methods allow library designers to evolve interfaces by adding new methods
 *   with a default implementation, without breaking existing implementations.
 *   In simple words: we can add new behavior to an interface without breaking old code.
 * - Static methods in interfaces are for helper methods that belong to the interface.
 *   Before Java 8 we usually put such helpers in a separate "XxxUtils" class.
 *   Now we can put them directly inside the interface and call them like
 *   MyInterface.staticMethod(). In simple words: instead of "MyInterfaceUtils.helper()"
 *   we can write "MyInterface.helper()" and keep everything in one place.
 */
public class DefaultStaticMethodsDemo {

    interface MyInterface {
        // abstract method: must be implemented by concrete classes
        void abstractMethod();

        // default method with implementation
        // Simple idea: provide a normal method body inside the interface so that
        // existing classes get this behavior automatically, without changing them.
        // Implementing classes can still override it if they need a different behavior.
        default void defaultMethod() {
            System.out.println("Default method in interface");
        }

        // static method in interface
        // Simple idea: this is a helper method that logically belongs to MyInterface.
        // Before Java 8 we would write something like MyInterfaceUtils.helper().
        // Now we can keep the helper here and call it as MyInterface.staticMethod().
        static void staticMethod() {
            System.out.println("Static method in interface");
        }
    }

    static class MyInterfaceImpl implements MyInterface {
        @Override
        public void abstractMethod() {
            System.out.println("Implemented abstract method");
        }

        // Optionally override defaultMethod() to change the default behavior.
    }

    public static void main(String[] args) {
        MyInterfaceImpl impl = new MyInterfaceImpl();
        impl.abstractMethod();      // calls implementation of abstract method
        impl.defaultMethod();       // calls default implementation from interface
        MyInterface.staticMethod(); // calls static method defined in interface
    }
}