# Default and Static Methods in Interfaces

## What are Default Methods?

Before Java 8, interfaces could **only have abstract methods** (methods without implementation). Java 8 introduced **default methods** - methods with actual implementation in interfaces!

### Why Were Default Methods Introduced?

**Problem:** How to add new methods to existing interfaces without breaking all classes that implement them?

#### Example Problem:
```java
// Java 7 interface
interface Vehicle {
    void start();
    void stop();
}

// Many classes implement this
class Car implements Vehicle {
    public void start() { System.out.println("Car starting"); }
    public void stop() { System.out.println("Car stopping"); }
}

class Bike implements Vehicle {
    public void start() { System.out.println("Bike starting"); }
    public void stop() { System.out.println("Bike stopping"); }
}

// Now you want to add a new method to Vehicle
// ❌ This breaks ALL existing implementations!
interface Vehicle {
    void start();
    void stop();
    void honk();  // NEW METHOD - breaks Car and Bike!
}
```

#### Solution with Default Methods:
```java
// Java 8 interface with default method
interface Vehicle {
    void start();
    void stop();
    
    // Default method - provides implementation
    default void honk() {
        System.out.println("Honk! Honk!");
    }
}

// Existing classes still work!
class Car implements Vehicle {
    public void start() { System.out.println("Car starting"); }
    public void stop() { System.out.println("Car stopping"); }
    // Can use default honk() or override it
}

// Usage
Car car = new Car();
car.honk();  // Uses default implementation: "Honk! Honk!"
```

## Default Methods Syntax

```java
interface MyInterface {
    // Abstract method (no implementation)
    void abstractMethod();
    
    // Default method (with implementation)
    default void defaultMethod() {
        System.out.println("This is a default method");
    }
}

class MyClass implements MyInterface {
    @Override
    public void abstractMethod() {
        System.out.println("Implementing abstract method");
    }
    
    // No need to implement defaultMethod()
    // But can override if needed
}

// Usage
MyClass obj = new MyClass();
obj.abstractMethod();   // Implementing abstract method
obj.defaultMethod();    // This is a default method
```

## Real-World Example: Collection Interface

Java 8 added many default methods to the `Collection` interface without breaking existing code:

```java
// Before Java 8: Had to iterate manually
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.add("C");

// Old way
for (String item : list) {
    System.out.println(item);
}

// Java 8: Added default forEach method
list.forEach(item -> System.out.println(item));

// Even simpler
list.forEach(System.out::println);
```

The `forEach` method is a **default method** in the `Iterable` interface:
```java
interface Iterable<T> {
    Iterator<T> iterator();  // Abstract method
    
    // Default method added in Java 8
    default void forEach(Consumer<? super T> action) {
        Objects.requireNonNull(action);
        for (T t : this) {
            action.accept(t);
        }
    }
}
```

## Overriding Default Methods

You can override default methods in implementing classes:

```java
interface Vehicle {
    default void start() {
        System.out.println("Vehicle starting");
    }
}

class Car implements Vehicle {
    // Use default implementation (no override needed)
}

class ElectricCar implements Vehicle {
    // Override with custom implementation
    @Override
    public void start() {
        System.out.println("Electric car starting silently...");
    }
}

// Usage
Vehicle car = new Car();
car.start();  // Vehicle starting

Vehicle tesla = new ElectricCar();
tesla.start();  // Electric car starting silently...
```

## Multiple Inheritance of Behavior

Default methods allow **multiple inheritance of behavior** (not just interfaces):

```java
interface Flyable {
    default void fly() {
        System.out.println("Flying in the sky");
    }
}

interface Swimmable {
    default void swim() {
        System.out.println("Swimming in water");
    }
}

// Class can inherit behavior from multiple interfaces
class Duck implements Flyable, Swimmable {
    // Automatically gets both fly() and swim() methods
}

// Usage
Duck duck = new Duck();
duck.fly();   // Flying in the sky
duck.swim();  // Swimming in water
```

## Diamond Problem Resolution

What if two interfaces have the same default method?

```java
interface Interface1 {
    default void show() {
        System.out.println("Interface1");
    }
}

interface Interface2 {
    default void show() {
        System.out.println("Interface2");
    }
}

// ❌ Compilation error: must override show()
class MyClass implements Interface1, Interface2 {
    // MUST override to resolve conflict
    @Override
    public void show() {
        // Option 1: Choose one interface
        Interface1.super.show();
        
        // Option 2: Provide custom implementation
        // System.out.println("MyClass");
        
        // Option 3: Call both
        // Interface1.super.show();
        // Interface2.super.show();
    }
}
```

### Calling Specific Interface's Default Method

```java
interface Left {
    default void print() {
        System.out.println("Left");
    }
}

interface Right {
    default void print() {
        System.out.println("Right");
    }
}

class MyClass implements Left, Right {
    @Override
    public void print() {
        // Call Left's implementation
        Left.super.print();
        
        // Call Right's implementation
        Right.super.print();
        
        // Custom logic
        System.out.println("MyClass");
    }
}

// Usage
MyClass obj = new MyClass();
obj.print();
// Output:
// Left
// Right
// MyClass
```

## Static Methods in Interfaces

Java 8 also allows **static methods** in interfaces!

### Syntax:
```java
interface Calculator {
    // Static method in interface
    static int add(int a, int b) {
        return a + b;
    }
    
    static int subtract(int a, int b) {
        return a - b;
    }
}

// Usage - call with interface name
int sum = Calculator.add(5, 3);           // 8
int difference = Calculator.subtract(5, 3); // 2
```

### Why Static Methods in Interfaces?

**Benefits:**
1. **Utility methods** related to the interface
2. **Helper methods** for default methods
3. **Factory methods** to create instances

### Example: Utility Methods
```java
interface StringUtils {
    static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }
    
    static String reverse(String str) {
        if (isNullOrEmpty(str)) {
            return str;
        }
        return new StringBuilder(str).reverse().toString();
    }
    
    static String capitalize(String str) {
        if (isNullOrEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}

// Usage
boolean empty = StringUtils.isNullOrEmpty("");      // true
String reversed = StringUtils.reverse("hello");     // "olleh"
String capital = StringUtils.capitalize("java");    // "Java"
```

### Example: Helper Methods for Default Methods
```java
interface Logger {
    // Abstract method
    void log(String message);
    
    // Static helper method
    static String formatMessage(String message) {
        return "[" + LocalDateTime.now() + "] " + message;
    }
    
    // Default method using static helper
    default void logWithTimestamp(String message) {
        log(formatMessage(message));
    }
}

class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println(message);
    }
}

// Usage
Logger logger = new ConsoleLogger();
logger.log("Simple message");
logger.logWithTimestamp("Message with timestamp");
```

### Example: Factory Methods
```java
interface Vehicle {
    void start();
    
    // Factory methods
    static Vehicle createCar() {
        return new Car();
    }
    
    static Vehicle createBike() {
        return new Bike();
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car starting");
    }
}

class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike starting");
    }
}

// Usage
Vehicle car = Vehicle.createCar();
Vehicle bike = Vehicle.createBike();
car.start();   // Car starting
bike.start();  // Bike starting
```

## Real-World Examples

### Example 1: Payment System
```java
interface Payment {
    void processPayment(double amount);
    
    // Default method for logging
    default void logPayment(double amount) {
        System.out.println("Processing payment: $" + amount);
    }
    
    // Default method for validation
    default boolean validateAmount(double amount) {
        return amount > 0;
    }
    
    // Static utility method
    static String formatCurrency(double amount) {
        return String.format("$%.2f", amount);
    }
}

class CreditCardPayment implements Payment {
    @Override
    public void processPayment(double amount) {
        if (validateAmount(amount)) {
            logPayment(amount);
            System.out.println("Charging credit card: " + 
                Payment.formatCurrency(amount));
        }
    }
}

class PayPalPayment implements Payment {
    @Override
    public void processPayment(double amount) {
        if (validateAmount(amount)) {
            logPayment(amount);
            System.out.println("Processing PayPal payment: " + 
                Payment.formatCurrency(amount));
        }
    }
}

// Usage
Payment creditCard = new CreditCardPayment();
creditCard.processPayment(99.99);

Payment paypal = new PayPalPayment();
paypal.processPayment(49.99);
```

### Example 2: Notification System
```java
interface Notifiable {
    void sendNotification(String message);
    
    // Default method for formatted messages
    default void sendFormattedNotification(String title, String body) {
        String formatted = formatNotification(title, body);
        sendNotification(formatted);
    }
    
    // Static helper for formatting
    static String formatNotification(String title, String body) {
        return "=== " + title + " ===\n" + body + "\n" + "=" .repeat(title.length() + 8);
    }
    
    // Default validation
    default boolean isValidMessage(String message) {
        return message != null && !message.trim().isEmpty();
    }
}

class EmailNotification implements Notifiable {
    @Override
    public void sendNotification(String message) {
        if (isValidMessage(message)) {
            System.out.println("Sending email: " + message);
        }
    }
}

class SMSNotification implements Notifiable {
    @Override
    public void sendNotification(String message) {
        if (isValidMessage(message)) {
            System.out.println("Sending SMS: " + message);
        }
    }
}

// Usage
Notifiable email = new EmailNotification();
email.sendFormattedNotification("Welcome", "Thanks for signing up!");

Notifiable sms = new SMSNotification();
sms.sendFormattedNotification("Alert", "Your order is ready!");
```

### Example 3: Data Validator
```java
interface Validator<T> {
    boolean validate(T value);
    
    // Default method for multiple validations
    default boolean validateAll(T... values) {
        for (T value : values) {
            if (!validate(value)) {
                return false;
            }
        }
        return true;
    }
    
    // Static factory methods for common validators
    static Validator<String> emailValidator() {
        return email -> email != null && 
                        email.contains("@") && 
                        email.contains(".");
    }
    
    static Validator<Integer> positiveNumberValidator() {
        return num -> num != null && num > 0;
    }
    
    static Validator<String> notEmptyValidator() {
        return str -> str != null && !str.trim().isEmpty();
    }
}

// Custom validator
class PasswordValidator implements Validator<String> {
    @Override
    public boolean validate(String password) {
        return password != null && 
               password.length() >= 8 && 
               password.matches(".*\\d.*");  // Contains at least one digit
    }
}

// Usage
Validator<String> emailVal = Validator.emailValidator();
System.out.println(emailVal.validate("test@example.com"));  // true
System.out.println(emailVal.validate("invalid"));           // false

Validator<Integer> positiveVal = Validator.positiveNumberValidator();
System.out.println(positiveVal.validate(10));   // true
System.out.println(positiveVal.validate(-5));   // false

Validator<String> passwordVal = new PasswordValidator();
System.out.println(passwordVal.validate("password123"));  // true
System.out.println(passwordVal.validate("short"));        // false
```

### Example 4: Comparator Enhancements
```java
class Person {
    private String name;
    private int age;
    private String city;
    
    // Constructor, getters, toString...
}

// Java 8 added many default methods to Comparator
List<Person> people = Arrays.asList(
    new Person("Alice", 30, "New York"),
    new Person("Bob", 25, "London"),
    new Person("Charlie", 30, "Paris")
);

// Using default methods in Comparator
Comparator<Person> byAge = Comparator.comparingInt(Person::getAge);

// Chain comparisons with default method thenComparing
Comparator<Person> byAgeThenName = Comparator
    .comparingInt(Person::getAge)
    .thenComparing(Person::getName);

// Reverse order with default method reversed
Comparator<Person> byAgeDesc = Comparator
    .comparingInt(Person::getAge)
    .reversed();

// Sort
people.sort(byAgeThenName);

// NullsFirst and NullsLast (static methods)
Comparator<Person> safeComparator = Comparator
    .nullsFirst(Comparator.comparing(Person::getName));
```

## Rules and Guidelines

### Rules for Default Methods:

1. **Must use `default` keyword**
```java
interface MyInterface {
    default void method() {  // Correct
        // implementation
    }
}
```

2. **Cannot override Object class methods**
```java
interface MyInterface {
    // ❌ Cannot have default toString, equals, hashCode
    // default String toString() { }  // Compilation error!
}
```

3. **Must resolve conflicts**
```java
interface A {
    default void test() { }
}

interface B {
    default void test() { }
}

// MUST override test()
class C implements A, B {
    @Override
    public void test() {
        A.super.test();
    }
}
```

4. **Class implementation wins over interface default**
```java
interface MyInterface {
    default void show() {
        System.out.println("Interface");
    }
}

class Parent {
    public void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent implements MyInterface {
    // No need to override - Parent's implementation is used
}

Child c = new Child();
c.show();  // Output: Parent
```

### Rules for Static Methods:

1. **Cannot be overridden**
```java
interface MyInterface {
    static void staticMethod() {
        System.out.println("Interface static method");
    }
}

class MyClass implements MyInterface {
    // ❌ Cannot override static method
    // Can define a new static method with same name (but it's a different method)
    public static void staticMethod() {
        System.out.println("Class static method");
    }
}
```

2. **Must be called with interface name**
```java
MyInterface.staticMethod();  // ✅ Correct
MyClass.staticMethod();      // ✅ Calls MyClass's static method (different)

MyClass obj = new MyClass();
obj.staticMethod();  // ❌ Compilation error!
```

## Best Practices

### ✅ DO's

**1. Use default methods to evolve interfaces**
```java
// ✅ Good - adding new functionality without breaking existing code
interface List<E> {
    // Existing methods...
    
    // Java 8 additions
    default void sort(Comparator<? super E> c) {
        // implementation
    }
}
```

**2. Use static methods for utilities**
```java
// ✅ Good - related utility methods
interface MathUtils {
    static int max(int a, int b) {
        return a > b ? a : b;
    }
    
    static int min(int a, int b) {
        return a < b ? a : b;
    }
}
```

**3. Provide meaningful default implementations**
```java
// ✅ Good - useful default behavior
interface Drawable {
    void draw();
    
    default void drawWithBorder() {
        System.out.println("--- Border Start ---");
        draw();
        System.out.println("--- Border End ---");
    }
}
```

### ❌ DON'Ts

**1. Don't make all methods default**
```java
// ❌ Bad - defeats the purpose of interface
interface MyInterface {
    default void method1() { }
    default void method2() { }
    default void method3() { }
    // No abstract methods! Why use interface?
}
```

**2. Don't put business logic in default methods**
```java
// ❌ Bad - complex business logic in interface
interface OrderProcessor {
    default void processOrder(Order order) {
        // 50 lines of complex business logic
        // This should be in a class!
    }
}

// ✅ Better - keep it simple
interface OrderProcessor {
    void processOrder(Order order);
    
    default void logOrder(Order order) {
        System.out.println("Processing: " + order.getId());
    }
}
```

**3. Don't create dependency on specific implementations**
```java
// ❌ Bad - default method knows about specific class
interface Vehicle {
    default void start() {
        if (this instanceof Car) {  // Bad!
            // Car-specific logic
        }
    }
}
```

## Summary

**Default Methods:**
- Methods with **implementation in interfaces**
- Marked with `default` keyword
- Allow **evolving interfaces** without breaking existing code
- Enable **multiple inheritance of behavior**
- Must resolve **conflicts** when multiple interfaces have same default method

**Static Methods:**
- **Static methods in interfaces** (like in classes)
- Provide **utility methods** related to the interface
- Cannot be **overridden**
- Must be called with **interface name**

**Key Benefits:**
- ✅ **Backward compatibility** - add methods without breaking code
- ✅ **Code reuse** - share implementation across implementations
- ✅ **Flexibility** - can override if needed
- ✅ **Cleaner code** - utility methods in logical place

---

**Next Topics to Learn:**
- CompletableFuture
- Collectors (Advanced)
- Nashorn JavaScript Engine
