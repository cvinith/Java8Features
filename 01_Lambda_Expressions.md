# Lambda Expressions in Java 8

## What are Lambda Expressions?

Lambda expressions are a way to write **anonymous functions** (functions without a name) in a short and readable way. Think of them as a shortcut for writing simple methods.

## Why Do We Need Lambda Expressions?

### Before Java 8 (The Old Way):
```java
// To sort a list, we had to write a lot of code
List<String> names = Arrays.asList("John", "Alice", "Bob");
Collections.sort(names, new Comparator<String>() {
    @Override
    public int compare(String s1, String s2) {
        return s1.compareTo(s2);
    }
});
```

### With Java 8 Lambda (The New Way):
```java
// Much shorter and clearer!
List<String> names = Arrays.asList("John", "Alice", "Bob");
Collections.sort(names, (s1, s2) -> s1.compareTo(s2));
```

## Lambda Expression Syntax

### Basic Structure:
```
(parameters) -> expression
```
or
```
(parameters) -> { statements; }
```

### Parts of Lambda Expression:
1. **Parameters**: Input to the lambda (can be empty)
2. **Arrow Token**: `->` (separates parameters from body)
3. **Body**: The code to execute

## Lambda Expression Examples

### 1. No Parameters
```java
// Old way
Runnable r1 = new Runnable() {
    @Override
    public void run() {
        System.out.println("Hello World");
    }
};

// Lambda way
Runnable r2 = () -> System.out.println("Hello World");
```

### 2. One Parameter
```java
// You can skip parentheses for single parameter
Consumer<String> printer = message -> System.out.println(message);
printer.accept("Hello"); // Prints: Hello

// With parentheses (also valid)
Consumer<String> printer2 = (message) -> System.out.println(message);
```

### 3. Multiple Parameters
```java
// Two parameters
BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
System.out.println(add.apply(5, 3)); // Output: 8

// Multiple statements need curly braces
BiFunction<Integer, Integer, Integer> multiply = (a, b) -> {
    System.out.println("Multiplying " + a + " and " + b);
    return a * b;
};
```

### 4. With Type Declarations
```java
// Usually type inference works
Comparator<String> c1 = (s1, s2) -> s1.compareTo(s2);

// But you can specify types explicitly
Comparator<String> c2 = (String s1, String s2) -> s1.compareTo(s2);
```

## Real-World Examples

### Example 1: Filtering a List
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Get only even numbers
List<Integer> evenNumbers = numbers.stream()
    .filter(n -> n % 2 == 0)  // Lambda: check if number is even
    .collect(Collectors.toList());
// Result: [2, 4, 6, 8, 10]
```

### Example 2: Transforming Data
```java
List<String> names = Arrays.asList("alice", "bob", "charlie");

// Convert all names to uppercase
List<String> upperNames = names.stream()
    .map(name -> name.toUpperCase())  // Lambda: convert to uppercase
    .collect(Collectors.toList());
// Result: [ALICE, BOB, CHARLIE]
```

### Example 3: Event Handling
```java
// Old way
button.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Button clicked!");
    }
});

// Lambda way
button.addActionListener(e -> System.out.println("Button clicked!"));
```

### Example 4: Thread Creation
```java
// Old way
Thread t1 = new Thread(new Runnable() {
    @Override
    public void run() {
        System.out.println("Running in thread");
    }
});

// Lambda way
Thread t2 = new Thread(() -> System.out.println("Running in thread"));
t2.start();
```

## Lambda with Different Functional Interfaces

### Predicate (Test a condition)
```java
Predicate<Integer> isPositive = n -> n > 0;
System.out.println(isPositive.test(5));   // true
System.out.println(isPositive.test(-3));  // false
```

### Consumer (Accept input, no return)
```java
Consumer<String> printer = s -> System.out.println(s);
printer.accept("Hello World");  // Prints: Hello World
```

### Supplier (No input, returns value)
```java
Supplier<Double> randomValue = () -> Math.random();
System.out.println(randomValue.get());  // Random number like 0.543
```

### Function (Transform input to output)
```java
Function<String, Integer> stringLength = s -> s.length();
System.out.println(stringLength.apply("Hello"));  // 5
```

## Important Rules and Tips

### 1. Functional Interface Requirement
Lambda expressions only work with **functional interfaces** (interfaces with exactly one abstract method).

```java
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

Calculator add = (a, b) -> a + b;
Calculator subtract = (a, b) -> a - b;
```

### 2. Variable Scope
Lambda can access:
- Instance variables
- Static variables
- **Effectively final** local variables (variables that don't change)

```java
int multiplier = 3;  // Effectively final
Function<Integer, Integer> multiply = n -> n * multiplier;
System.out.println(multiply.apply(5));  // 15

// multiplier = 5;  // ERROR! Can't modify variables used in lambda
```

### 3. Return Statement
```java
// Single expression - no need for return keyword
Function<Integer, Integer> square = n -> n * n;

// Multiple statements - need return keyword
Function<Integer, Integer> squareWithLog = n -> {
    System.out.println("Calculating square of " + n);
    return n * n;
};
```

## Common Use Cases

### 1. Sorting
```java
List<String> names = Arrays.asList("Charlie", "Alice", "Bob");

// Sort alphabetically
names.sort((a, b) -> a.compareTo(b));

// Sort by length
names.sort((a, b) -> Integer.compare(a.length(), b.length()));

// Reverse order
names.sort((a, b) -> b.compareTo(a));
```

### 2. forEach Loop
```java
List<String> items = Arrays.asList("Apple", "Banana", "Cherry");

// Print each item
items.forEach(item -> System.out.println(item));

// Even simpler with method reference
items.forEach(System.out::println);
```

### 3. Removing Elements
```java
List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));

// Remove all even numbers
numbers.removeIf(n -> n % 2 == 0);
// Result: [1, 3, 5]
```

### 4. Map Operations
```java
Map<String, Integer> scores = new HashMap<>();
scores.put("Alice", 85);
scores.put("Bob", 92);

// Process each entry
scores.forEach((name, score) -> 
    System.out.println(name + " scored " + score)
);

// Update values
scores.replaceAll((name, score) -> score + 5);  // Add 5 to all scores
```

## Benefits of Lambda Expressions

1. **Less Code**: Write less boilerplate code
2. **More Readable**: Clear and concise syntax
3. **Better Performance**: Enable parallel processing easily
4. **Functional Programming**: Support functional programming style
5. **Code Reusability**: Easy to pass behavior as parameters

## Common Mistakes to Avoid

### 1. Modifying External Variables
```java
// ❌ Wrong - trying to modify external variable
int counter = 0;
list.forEach(item -> counter++);  // ERROR!

// ✅ Correct - use proper approach
AtomicInteger counter = new AtomicInteger(0);
list.forEach(item -> counter.incrementAndGet());
```

### 2. Complex Logic in Lambda
```java
// ❌ Too complex for lambda
list.stream().filter(item -> {
    // 20 lines of complex logic
    // ...
    return someCondition;
});

// ✅ Better - extract to a method
list.stream().filter(this::isValidItem);

private boolean isValidItem(Item item) {
    // Complex logic here
}
```

### 3. Not Using Method References
```java
// ❌ Verbose
list.forEach(item -> System.out.println(item));

// ✅ Better - use method reference
list.forEach(System.out::println);
```

## Practice Exercises

### Exercise 1: Basic Lambda
```java
// Create a lambda that checks if a string is empty
Predicate<String> isEmpty = s -> s.isEmpty();
```

### Exercise 2: List Processing
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Square each number
List<Integer> squared = numbers.stream()
    .map(n -> n * n)
    .collect(Collectors.toList());
```

### Exercise 3: Custom Interface
```java
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

MathOperation add = (a, b) -> a + b;
MathOperation multiply = (a, b) -> a * b;
MathOperation divide = (a, b) -> b != 0 ? a / b : 0;
```

## Summary

Lambda expressions are a powerful feature that makes Java code:
- **Shorter** - Less boilerplate code
- **Clearer** - More readable and maintainable
- **More functional** - Supports functional programming paradigm
- **More flexible** - Easy to pass behavior as parameters

They are essential for working with Streams API and modern Java development!

---

**Next Topics to Learn:**
- Functional Interfaces
- Method References
- Streams API
