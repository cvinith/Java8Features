# Functional Interfaces in Java 8

## What is a Functional Interface?

A **Functional Interface** is an interface that has **exactly ONE abstract method**. It's also called a **SAM (Single Abstract Method) interface**.

### Simple Analogy:
Think of a functional interface like a **contract for a single task**. For example:
- A "Calculator" contract that says "you must be able to calculate"
- A "Printer" contract that says "you must be able to print"
- A "Validator" contract that says "you must be able to validate"

## Why Are They Important?

Functional interfaces are the **foundation for lambda expressions**. Lambda expressions can only be used with functional interfaces!

```java
// This is a functional interface (one abstract method)
interface Calculator {
    int calculate(int a, int b);
}

// Now we can use lambda with it
Calculator add = (a, b) -> a + b;
Calculator subtract = (a, b) -> a - b;
```

## Creating a Functional Interface

### Basic Functional Interface
```java
@FunctionalInterface  // Optional but recommended annotation
interface Greeting {
    void sayHello(String name);
}

// Using it with lambda
Greeting greeting = name -> System.out.println("Hello, " + name);
greeting.sayHello("John");  // Output: Hello, John
```

### The @FunctionalInterface Annotation

The `@FunctionalInterface` annotation is **optional** but highly recommended because:
1. It tells other developers this is a functional interface
2. The compiler will give an error if you accidentally add more abstract methods
3. It makes your intention clear

```java
@FunctionalInterface
interface MyInterface {
    void doSomething();  // ✅ OK - one abstract method
    
    // void doAnotherThing();  // ❌ Compiler error! Can't have 2 abstract methods
}
```

## Rules for Functional Interfaces

### ✅ Allowed in Functional Interfaces:
1. **Exactly ONE abstract method** (required)
2. **Multiple default methods** (allowed)
3. **Multiple static methods** (allowed)
4. **Methods from Object class** (don't count as abstract)

### Example with All Allowed Elements:
```java
@FunctionalInterface
interface Calculator {
    // 1. ONE abstract method (required)
    int calculate(int a, int b);
    
    // 2. Default methods (allowed - any number)
    default int add(int a, int b) {
        return a + b;
    }
    
    default int subtract(int a, int b) {
        return a - b;
    }
    
    // 3. Static methods (allowed - any number)
    static void printInfo() {
        System.out.println("This is a calculator");
    }
    
    // 4. Methods from Object class (allowed - don't count)
    @Override
    boolean equals(Object obj);
    
    @Override
    String toString();
}
```

## Built-in Functional Interfaces in Java 8

Java 8 provides many ready-to-use functional interfaces in the `java.util.function` package. You don't need to create your own for common scenarios!

### 1. Predicate\<T> - Test a Condition

**Purpose**: Takes an input and returns `true` or `false`

**Method**: `boolean test(T t)`

```java
import java.util.function.Predicate;

// Check if number is positive
Predicate<Integer> isPositive = n -> n > 0;
System.out.println(isPositive.test(5));    // true
System.out.println(isPositive.test(-3));   // false

// Check if string is empty
Predicate<String> isEmpty = s -> s.isEmpty();
System.out.println(isEmpty.test(""));      // true
System.out.println(isEmpty.test("Hello")); // false

// Check if person is adult
Predicate<Person> isAdult = p -> p.getAge() >= 18;
```

**Combining Predicates**:
```java
Predicate<Integer> isPositive = n -> n > 0;
Predicate<Integer> isEven = n -> n % 2 == 0;

// AND: both conditions must be true
Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);
System.out.println(isPositiveAndEven.test(4));  // true
System.out.println(isPositiveAndEven.test(3));  // false

// OR: at least one condition must be true
Predicate<Integer> isPositiveOrEven = isPositive.or(isEven);
System.out.println(isPositiveOrEven.test(-2));  // true (even)

// NEGATE: opposite
Predicate<Integer> isNotPositive = isPositive.negate();
System.out.println(isNotPositive.test(-5));     // true
```

### 2. Consumer\<T> - Accept and Process

**Purpose**: Takes an input and performs an action (no return value)

**Method**: `void accept(T t)`

```java
import java.util.function.Consumer;

// Print a message
Consumer<String> printer = message -> System.out.println(message);
printer.accept("Hello World");  // Output: Hello World

// Process a number
Consumer<Integer> doubler = n -> System.out.println(n * 2);
doubler.accept(5);  // Output: 10

// Update an object
Consumer<List<String>> addItem = list -> list.add("New Item");

// Process a person
Consumer<Person> printPerson = p -> 
    System.out.println("Name: " + p.getName() + ", Age: " + p.getAge());
```

**Chaining Consumers**:
```java
Consumer<String> c1 = s -> System.out.println("First: " + s);
Consumer<String> c2 = s -> System.out.println("Second: " + s);

Consumer<String> combined = c1.andThen(c2);
combined.accept("Hello");
// Output:
// First: Hello
// Second: Hello
```

### 3. Supplier\<T> - Supply a Value

**Purpose**: Provides a value without taking any input

**Method**: `T get()`

```java
import java.util.function.Supplier;

// Supply a random number
Supplier<Double> randomValue = () -> Math.random();
System.out.println(randomValue.get());  // 0.743...

// Supply current time
Supplier<Long> timestamp = () -> System.currentTimeMillis();
System.out.println(timestamp.get());    // 1703675432123

// Supply a default value
Supplier<String> defaultName = () -> "Unknown";
System.out.println(defaultName.get());  // Unknown

// Supply a new object
Supplier<List<String>> listSupplier = () -> new ArrayList<>();
List<String> list = listSupplier.get();
```

**Real-world use case**:
```java
// Lazy initialization
public class Config {
    private Supplier<Database> dbSupplier = () -> new Database();
    
    public Database getDatabase() {
        return dbSupplier.get();  // Database created only when needed
    }
}
```

### 4. Function<T, R> - Transform Input to Output

**Purpose**: Takes input of type T and returns output of type R

**Method**: `R apply(T t)`

```java
import java.util.function.Function;

// Convert string to integer
Function<String, Integer> stringToInt = s -> Integer.parseInt(s);
System.out.println(stringToInt.apply("123"));  // 123

// Get string length
Function<String, Integer> stringLength = s -> s.length();
System.out.println(stringLength.apply("Hello"));  // 5

// Convert to uppercase
Function<String, String> toUpperCase = s -> s.toUpperCase();
System.out.println(toUpperCase.apply("hello"));  // HELLO

// Extract property from object
Function<Person, String> getName = p -> p.getName();
```

**Chaining Functions**:
```java
Function<String, String> trim = s -> s.trim();
Function<String, String> toUpper = s -> s.toUpperCase();

// Compose: execute in reverse order (toUpper first, then trim)
Function<String, String> composed = trim.compose(toUpper);

// AndThen: execute in order (trim first, then toUpper)
Function<String, String> chained = trim.andThen(toUpper);
System.out.println(chained.apply("  hello  "));  // "HELLO"
```

### 5. BiFunction<T, U, R> - Two Inputs, One Output

**Purpose**: Takes two inputs and returns one output

**Method**: `R apply(T t, U u)`

```java
import java.util.function.BiFunction;

// Add two integers
BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
System.out.println(add.apply(5, 3));  // 8

// Concatenate strings with separator
BiFunction<String, String, String> concat = (s1, s2) -> s1 + " " + s2;
System.out.println(concat.apply("Hello", "World"));  // "Hello World"

// Calculate power
BiFunction<Double, Double, Double> power = (base, exp) -> Math.pow(base, exp);
System.out.println(power.apply(2.0, 3.0));  // 8.0

// Create a person from name and age
BiFunction<String, Integer, Person> createPerson = 
    (name, age) -> new Person(name, age);
```

### 6. UnaryOperator\<T> - Transform Same Type

**Purpose**: Special case of Function where input and output are the same type

**Method**: `T apply(T t)`

```java
import java.util.function.UnaryOperator;

// Square a number
UnaryOperator<Integer> square = n -> n * n;
System.out.println(square.apply(5));  // 25

// Reverse a string
UnaryOperator<String> reverse = s -> new StringBuilder(s).reverse().toString();
System.out.println(reverse.apply("Hello"));  // "olleH"

// Increment by 1
UnaryOperator<Integer> increment = n -> n + 1;
System.out.println(increment.apply(10));  // 11
```

### 7. BinaryOperator\<T> - Two Inputs of Same Type

**Purpose**: Special case of BiFunction where both inputs and output are the same type

**Method**: `T apply(T t1, T t2)`

```java
import java.util.function.BinaryOperator;

// Add two integers
BinaryOperator<Integer> add = (a, b) -> a + b;
System.out.println(add.apply(5, 3));  // 8

// Find maximum
BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
System.out.println(max.apply(5, 3));  // 5

// Concatenate strings
BinaryOperator<String> concat = (s1, s2) -> s1 + s2;
System.out.println(concat.apply("Hello", "World"));  // "HelloWorld"

// Using with reduce
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int sum = numbers.stream().reduce(0, (a, b) -> a + b);
System.out.println(sum);  // 15
```

## Summary of Built-in Functional Interfaces

| Interface | Input | Output | Method | Use Case |
|-----------|-------|--------|--------|----------|
| **Predicate\<T>** | T | boolean | test(T t) | Test a condition |
| **Consumer\<T>** | T | void | accept(T t) | Process input |
| **Supplier\<T>** | none | T | get() | Provide a value |
| **Function<T,R>** | T | R | apply(T t) | Transform data |
| **BiFunction<T,U,R>** | T, U | R | apply(T t, U u) | Two inputs transform |
| **UnaryOperator\<T>** | T | T | apply(T t) | Transform same type |
| **BinaryOperator\<T>** | T, T | T | apply(T t1, T t2) | Combine two same types |
| **BiPredicate<T,U>** | T, U | boolean | test(T t, U u) | Test with two inputs |
| **BiConsumer<T,U>** | T, U | void | accept(T t, U u) | Process two inputs |

## Primitive Specializations

To avoid boxing/unboxing overhead, Java provides primitive versions:

### IntPredicate, LongPredicate, DoublePredicate
```java
IntPredicate isEven = n -> n % 2 == 0;
System.out.println(isEven.test(4));  // true
```

### IntConsumer, LongConsumer, DoubleConsumer
```java
IntConsumer printer = n -> System.out.println(n);
printer.accept(42);
```

### IntSupplier, LongSupplier, DoubleSupplier, BooleanSupplier
```java
IntSupplier randomInt = () -> (int)(Math.random() * 100);
System.out.println(randomInt.getAsInt());
```

### IntFunction\<R>, LongFunction\<R>, DoubleFunction\<R>
```java
IntFunction<String> intToString = n -> "Number: " + n;
System.out.println(intToString.apply(42));
```

### IntUnaryOperator, LongUnaryOperator, DoubleUnaryOperator
```java
IntUnaryOperator square = n -> n * n;
System.out.println(square.applyAsInt(5));  // 25
```

### IntBinaryOperator, LongBinaryOperator, DoubleBinaryOperator
```java
IntBinaryOperator multiply = (a, b) -> a * b;
System.out.println(multiply.applyAsInt(5, 3));  // 15
```

## Real-World Examples

### Example 1: Data Validation
```java
public class UserValidator {
    private Predicate<String> isValidEmail = 
        email -> email.contains("@") && email.contains(".");
    
    private Predicate<String> isValidPassword = 
        pwd -> pwd.length() >= 8;
    
    private Predicate<Integer> isValidAge = 
        age -> age >= 18 && age <= 100;
    
    public boolean validateUser(String email, String password, int age) {
        return isValidEmail.test(email) && 
               isValidPassword.test(password) && 
               isValidAge.test(age);
    }
}
```

### Example 2: Data Processing Pipeline
```java
public class DataProcessor {
    private Function<String, String> trimmer = String::trim;
    private Function<String, String> upperCaser = String::toUpperCase;
    private Function<String, String> cleaner = 
        s -> s.replaceAll("[^A-Za-z0-9]", "");
    
    public String process(String input) {
        return trimmer
            .andThen(upperCaser)
            .andThen(cleaner)
            .apply(input);
    }
}
```

### Example 3: Event Handler
```java
public class Button {
    private Consumer<String> clickHandler;
    
    public void setOnClick(Consumer<String> handler) {
        this.clickHandler = handler;
    }
    
    public void click() {
        if (clickHandler != null) {
            clickHandler.accept("Button clicked!");
        }
    }
}

// Usage
Button button = new Button();
button.setOnClick(message -> System.out.println(message));
button.click();  // Output: Button clicked!
```

### Example 4: Factory Pattern
```java
public class ObjectFactory {
    private Map<String, Supplier<?>> suppliers = new HashMap<>();
    
    public void register(String key, Supplier<?> supplier) {
        suppliers.put(key, supplier);
    }
    
    public Object create(String key) {
        Supplier<?> supplier = suppliers.get(key);
        return supplier != null ? supplier.get() : null;
    }
}

// Usage
ObjectFactory factory = new ObjectFactory();
factory.register("list", ArrayList::new);
factory.register("set", HashSet::new);

List list = (List) factory.create("list");
```

## Creating Your Own Functional Interface

### When to Create Custom Functional Interfaces:
- When built-in interfaces don't match your needs
- When you want meaningful names for your domain
- When you need custom default or static methods

```java
@FunctionalInterface
public interface OrderProcessor {
    void process(Order order);
    
    // Default method for logging
    default void processWithLog(Order order) {
        System.out.println("Processing order: " + order.getId());
        process(order);
        System.out.println("Order processed successfully");
    }
    
    // Static factory method
    static OrderProcessor getDefaultProcessor() {
        return order -> System.out.println("Default processing for " + order);
    }
}

// Usage
OrderProcessor processor = order -> {
    // Custom processing logic
    order.setStatus("PROCESSED");
};
processor.processWithLog(myOrder);
```

## Best Practices

### 1. Use Built-in Interfaces When Possible
```java
// ❌ Don't create custom interface for simple cases
@FunctionalInterface
interface StringValidator {
    boolean validate(String s);
}

// ✅ Use Predicate instead
Predicate<String> validator = s -> s.length() > 5;
```

### 2. Use @FunctionalInterface Annotation
```java
// ✅ Good - compiler will check
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}
```

### 3. Meaningful Names for Custom Interfaces
```java
// ❌ Generic name
@FunctionalInterface
interface Processor {
    void process(Object obj);
}

// ✅ Specific, meaningful name
@FunctionalInterface
interface PaymentProcessor {
    void processPayment(Payment payment);
}
```

### 4. Keep It Simple
```java
// ❌ Too complex for functional interface
@FunctionalInterface
interface ComplexProcessor {
    Result process(Input input) throws Exception;
    
    default void validate(Input input) throws ValidationException {
        // 50 lines of validation logic
    }
}

// ✅ Simple and focused
@FunctionalInterface
interface Validator {
    boolean isValid(Input input);
}
```

## Common Mistakes to Avoid

### 1. Multiple Abstract Methods
```java
// ❌ Wrong - more than one abstract method
@FunctionalInterface  // Compiler error!
interface MyInterface {
    void method1();
    void method2();  // Second abstract method - not allowed!
}
```

### 2. Forgetting Generic Types
```java
// ❌ Raw type - not recommended
Predicate predicate = obj -> obj != null;

// ✅ With proper type
Predicate<String> predicate = str -> str != null;
```

### 3. Overcomplicating Lambdas
```java
// ❌ Too complex
Function<String, String> processor = s -> {
    // 30 lines of complex logic
    return result;
};

// ✅ Extract to method
Function<String, String> processor = this::processString;

private String processString(String s) {
    // 30 lines of logic here
}
```

## Summary

**Functional Interfaces** are:
- Interfaces with **exactly ONE abstract method**
- The foundation for **lambda expressions**
- Can have multiple **default and static methods**
- Available as **built-in interfaces** in `java.util.function`
- Used to write **cleaner, more functional code**

**Key Built-in Interfaces to Remember:**
- **Predicate\<T>** - for testing conditions
- **Consumer\<T>** - for processing data
- **Supplier\<T>** - for providing values
- **Function<T,R>** - for transforming data
- **BinaryOperator\<T>** - for combining values

---

**Next Topics to Learn:**
- Method References
- Streams API
- Optional Class
