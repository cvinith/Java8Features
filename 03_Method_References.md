# Method References in Java 8

## What are Method References?

Method references are **shortcuts for lambda expressions** that only call an existing method. They make your code even more concise and readable!

### Simple Analogy:
Instead of saying "take this input and pass it to that method", you simply point to the method directly.

### Before (Lambda Expression):
```java
// Lambda that calls println
list.forEach(s -> System.out.println(s));
```

### After (Method Reference):
```java
// Method reference - much cleaner!
list.forEach(System.out::println);
```

## Why Use Method References?

1. **More Concise**: Less code to write
2. **More Readable**: Clear what method is being called
3. **Less Redundant**: No need to specify parameters explicitly
4. **Better Performance**: Can be more optimized by the compiler

## Syntax

Method references use the **double colon (::)** operator:

```
ClassName::methodName
```

## Types of Method References

There are **4 types** of method references in Java 8:

### 1. Reference to a Static Method

**Format**: `ClassName::staticMethodName`

**Lambda Equivalent**: `(args) -> ClassName.staticMethodName(args)`

#### Examples:

```java
// Example 1: Integer.parseInt
// Lambda version
Function<String, Integer> parser1 = s -> Integer.parseInt(s);

// Method reference version
Function<String, Integer> parser2 = Integer::parseInt;

System.out.println(parser2.apply("123"));  // 123
```

```java
// Example 2: Math.max
// Lambda version
BiFunction<Integer, Integer, Integer> max1 = (a, b) -> Math.max(a, b);

// Method reference version
BiFunction<Integer, Integer, Integer> max2 = Math::max;

System.out.println(max2.apply(5, 10));  // 10
```

```java
// Example 3: Collections.sort
List<String> names = Arrays.asList("Charlie", "Alice", "Bob");

// Lambda version
Comparator<String> comparator1 = (s1, s2) -> String.CASE_INSENSITIVE_ORDER.compare(s1, s2);

// Method reference version
Collections.sort(names, String.CASE_INSENSITIVE_ORDER::compare);
```

```java
// Example 4: Custom static method
class StringUtils {
    public static boolean isNotEmpty(String s) {
        return s != null && !s.isEmpty();
    }
}

// Lambda version
Predicate<String> checker1 = s -> StringUtils.isNotEmpty(s);

// Method reference version
Predicate<String> checker2 = StringUtils::isNotEmpty;

System.out.println(checker2.test("Hello"));  // true
System.out.println(checker2.test(""));       // false
```

### 2. Reference to an Instance Method of a Particular Object

**Format**: `objectReference::instanceMethodName`

**Lambda Equivalent**: `(args) -> objectReference.instanceMethodName(args)`

#### Examples:

```java
// Example 1: System.out.println
List<String> items = Arrays.asList("Apple", "Banana", "Cherry");

// Lambda version
items.forEach(item -> System.out.println(item));

// Method reference version
items.forEach(System.out::println);
```

```java
// Example 2: Custom object method
class Printer {
    public void print(String message) {
        System.out.println("Printing: " + message);
    }
}

Printer printer = new Printer();
List<String> messages = Arrays.asList("Hello", "World");

// Lambda version
messages.forEach(msg -> printer.print(msg));

// Method reference version
messages.forEach(printer::print);
```

```java
// Example 3: String length on specific instance
String str = "Hello";

// Lambda version
Supplier<Integer> lengthGetter1 = () -> str.length();

// Method reference version
Supplier<Integer> lengthGetter2 = str::length;

System.out.println(lengthGetter2.get());  // 5
```

```java
// Example 4: Comparator
class Person {
    private String name;
    private int age;
    
    // Constructor, getters, setters...
}

Person john = new Person("John", 25);
Comparator<Person> ageComparator = Comparator.comparingInt(Person::getAge);

List<Person> people = Arrays.asList(
    new Person("Alice", 30),
    new Person("Bob", 25),
    new Person("Charlie", 35)
);

// Lambda version
people.sort((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()));

// Method reference version (cleaner!)
people.sort(Comparator.comparingInt(Person::getAge));
```

### 3. Reference to an Instance Method of an Arbitrary Object of a Particular Type

**Format**: `ClassName::instanceMethodName`

**Lambda Equivalent**: `(obj, args) -> obj.instanceMethodName(args)`

This looks similar to static method reference, but it's different! The first parameter becomes the object on which the method is called.

#### Examples:

```java
// Example 1: String.toUpperCase
List<String> names = Arrays.asList("alice", "bob", "charlie");

// Lambda version
names.replaceAll(name -> name.toUpperCase());

// Method reference version
names.replaceAll(String::toUpperCase);

System.out.println(names);  // [ALICE, BOB, CHARLIE]
```

```java
// Example 2: String.compareToIgnoreCase
List<String> words = Arrays.asList("Zebra", "apple", "Banana");

// Lambda version
words.sort((s1, s2) -> s1.compareToIgnoreCase(s2));

// Method reference version
words.sort(String::compareToIgnoreCase);

System.out.println(words);  // [apple, Banana, Zebra]
```

```java
// Example 3: String.length
List<String> items = Arrays.asList("a", "abc", "ab");

// Lambda version
items.stream()
     .map(s -> s.length())
     .forEach(System.out::println);

// Method reference version
items.stream()
     .map(String::length)
     .forEach(System.out::println);
// Output: 1, 3, 2
```

```java
// Example 4: Custom class method
class Person {
    private String name;
    
    public String getName() {
        return name;
    }
}

List<Person> people = Arrays.asList(
    new Person("Alice"),
    new Person("Bob")
);

// Lambda version
List<String> namesList1 = people.stream()
    .map(person -> person.getName())
    .collect(Collectors.toList());

// Method reference version
List<String> namesList2 = people.stream()
    .map(Person::getName)
    .collect(Collectors.toList());
```

**Understanding the difference**:
```java
// Instance method of ARBITRARY object
// The lambda parameter BECOMES the object
BiPredicate<String, String> startsWith1 = (s1, s2) -> s1.startsWith(s2);
BiPredicate<String, String> startsWith2 = String::startsWith;
// s1 is the object, s2 is the parameter

// Instance method of PARTICULAR object
String prefix = "Hello";
Predicate<String> startsWithHello1 = s -> prefix.startsWith(s);
Predicate<String> startsWithHello2 = prefix::startsWith;
// prefix is always the object, s is the parameter
```

### 4. Reference to a Constructor

**Format**: `ClassName::new`

**Lambda Equivalent**: `(args) -> new ClassName(args)`

#### Examples:

```java
// Example 1: Default constructor
// Lambda version
Supplier<List<String>> listMaker1 = () -> new ArrayList<>();

// Constructor reference version
Supplier<List<String>> listMaker2 = ArrayList::new;

List<String> list = listMaker2.get();
```

```java
// Example 2: Constructor with parameter
// Lambda version
Function<String, Person> personCreator1 = name -> new Person(name);

// Constructor reference version
Function<String, Person> personCreator2 = Person::new;

Person person = personCreator2.apply("John");
```

```java
// Example 3: Constructor with multiple parameters
class Person {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

// Lambda version
BiFunction<String, Integer, Person> personMaker1 = 
    (name, age) -> new Person(name, age);

// Constructor reference version
BiFunction<String, Integer, Person> personMaker2 = Person::new;

Person person = personMaker2.apply("Alice", 25);
```

```java
// Example 4: Creating arrays
// Lambda version
Function<Integer, String[]> arrayCreator1 = size -> new String[size];

// Constructor reference version
Function<Integer, String[]> arrayCreator2 = String[]::new;

String[] array = arrayCreator2.apply(5);
System.out.println(array.length);  // 5
```

```java
// Example 5: Stream with constructor reference
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

// Create Person objects from names
List<Person> people = names.stream()
    .map(Person::new)  // Constructor reference
    .collect(Collectors.toList());
```

## Real-World Examples

### Example 1: Data Processing Pipeline

```java
class Employee {
    private String name;
    private double salary;
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public void giveRaise(double amount) { this.salary += amount; }
}

List<Employee> employees = Arrays.asList(
    new Employee("Alice", 50000),
    new Employee("Bob", 60000),
    new Employee("Charlie", 55000)
);

// Get all employee names - using method reference
List<String> names = employees.stream()
    .map(Employee::getName)
    .collect(Collectors.toList());

// Sort by salary - using method reference
employees.sort(Comparator.comparingDouble(Employee::getSalary));

// Print all employees - using method reference
employees.forEach(System.out::println);

// Give everyone a raise - using method reference
employees.forEach(emp -> emp.giveRaise(5000));
// OR with method reference (if method matches)
```

### Example 2: Filtering and Validation

```java
class StringValidator {
    public static boolean isNotEmpty(String s) {
        return s != null && !s.isEmpty();
    }
    
    public static boolean isEmail(String s) {
        return s.contains("@");
    }
}

List<String> inputs = Arrays.asList("", "test@email.com", "invalid", "user@domain.com");

// Filter valid emails
List<String> validEmails = inputs.stream()
    .filter(StringValidator::isNotEmpty)
    .filter(StringValidator::isEmail)
    .collect(Collectors.toList());

System.out.println(validEmails);  // [test@email.com, user@domain.com]
```

### Example 3: Object Creation Factory

```java
class Product {
    private String name;
    private double price;
    
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class ProductFactory {
    private BiFunction<String, Double, Product> creator = Product::new;
    
    public Product createProduct(String name, double price) {
        return creator.apply(name, price);
    }
    
    public List<Product> createBatch(Map<String, Double> products) {
        return products.entrySet().stream()
            .map(entry -> creator.apply(entry.getKey(), entry.getValue()))
            .collect(Collectors.toList());
    }
}

// Usage
ProductFactory factory = new ProductFactory();
Product laptop = factory.createProduct("Laptop", 999.99);
```

### Example 4: Comparator Combinations

```java
class Person {
    private String firstName;
    private String lastName;
    private int age;
    
    // Constructor, getters...
}

List<Person> people = Arrays.asList(
    new Person("John", "Doe", 30),
    new Person("Jane", "Smith", 25),
    new Person("John", "Smith", 35)
);

// Sort by last name, then first name, then age
people.sort(Comparator
    .comparing(Person::getLastName)
    .thenComparing(Person::getFirstName)
    .thenComparingInt(Person::getAge));

// Reverse order by age
people.sort(Comparator.comparingInt(Person::getAge).reversed());
```

## Method Reference vs Lambda - When to Use What?

### Use Method Reference When:

✅ **The lambda only calls one method**
```java
// ✅ Good - just calling one method
list.forEach(System.out::println);
```

✅ **The method signature matches exactly**
```java
// ✅ Good - parameters match perfectly
Function<String, Integer> parser = Integer::parseInt;
```

✅ **It improves readability**
```java
// ✅ More readable
employees.stream()
    .map(Employee::getName)
    .collect(Collectors.toList());
```

### Use Lambda Expression When:

✅ **You need to do more than call one method**
```java
// ✅ Lambda is better - multiple operations
list.forEach(item -> {
    System.out.println("Processing: " + item);
    process(item);
    System.out.println("Done");
});
```

✅ **You need to transform parameters**
```java
// ✅ Lambda is better - modifying the parameter
list.stream()
    .map(s -> s.trim().toUpperCase())
    .collect(Collectors.toList());
```

✅ **You need to use different arguments**
```java
// ✅ Lambda is better - not passing all parameters
BiFunction<Integer, Integer, Integer> divideBy10 = (a, b) -> a / 10;
```

## Common Patterns with Method References

### Pattern 1: Mapping Collections
```java
List<String> names = Arrays.asList("alice", "bob", "charlie");

// Convert to uppercase
List<String> upper = names.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());

// Get lengths
List<Integer> lengths = names.stream()
    .map(String::length)
    .collect(Collectors.toList());
```

### Pattern 2: Filtering Collections
```java
List<String> items = Arrays.asList("", "apple", "", "banana", "");

// Remove empty strings
List<String> nonEmpty = items.stream()
    .filter(Predicate.not(String::isEmpty))
    .collect(Collectors.toList());
```

### Pattern 3: Reducing Collections
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Sum using method reference
int sum = numbers.stream()
    .reduce(0, Integer::sum);

// Max using method reference
Optional<Integer> max = numbers.stream()
    .reduce(Integer::max);
```

### Pattern 4: Grouping and Collecting
```java
class Person {
    private String city;
    private String name;
    // getters...
}

List<Person> people = // ... list of people

// Group by city
Map<String, List<Person>> byCity = people.stream()
    .collect(Collectors.groupingBy(Person::getCity));

// Get names only
List<String> names = people.stream()
    .map(Person::getName)
    .collect(Collectors.toList());
```

## Advanced Examples

### Example 1: Chaining Method References
```java
class Calculator {
    public static int add(int a, int b) { return a + b; }
    public static int multiply(int a, int b) { return a * b; }
}

BinaryOperator<Integer> adder = Calculator::add;
BinaryOperator<Integer> multiplier = Calculator::multiply;

// Use in streams
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int sum = numbers.stream().reduce(0, Calculator::add);
int product = numbers.stream().reduce(1, Calculator::multiply);
```

### Example 2: Custom Functional Interface
```java
@FunctionalInterface
interface Transformer<T> {
    T transform(T input);
}

class StringTransformers {
    public static String upperCase(String s) {
        return s.toUpperCase();
    }
    
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }
}

Transformer<String> upper = StringTransformers::upperCase;
Transformer<String> reverser = StringTransformers::reverse;

System.out.println(upper.transform("hello"));    // HELLO
System.out.println(reverser.transform("hello")); // olleh
```

### Example 3: Method References with Generics
```java
class Box<T> {
    private T content;
    
    public Box(T content) {
        this.content = content;
    }
    
    public T getContent() {
        return content;
    }
}

List<Box<String>> boxes = Arrays.asList(
    new Box<>("Apple"),
    new Box<>("Banana"),
    new Box<>("Cherry")
);

// Extract content from all boxes
List<String> contents = boxes.stream()
    .map(Box::getContent)
    .collect(Collectors.toList());
```

## Common Mistakes to Avoid

### Mistake 1: Wrong Method Reference Type
```java
// ❌ Wrong - trying to use instance method as static
List<String> list = Arrays.asList("a", "b", "c");
// list.forEach(String::println);  // ERROR! No such static method

// ✅ Correct
list.forEach(System.out::println);
```

### Mistake 2: Parameter Mismatch
```java
// ❌ Wrong - parameter count doesn't match
// BiFunction needs 2 parameters, parseInt needs 1
// BiFunction<String, String, Integer> parser = Integer::parseInt;  // ERROR!

// ✅ Correct
Function<String, Integer> parser = Integer::parseInt;
```

### Mistake 3: Overusing Method References
```java
// ❌ Harder to read
data.stream()
    .map(String::trim)
    .filter(Predicate.not(String::isEmpty))
    .map(String::toLowerCase)
    .map(s -> s.substring(0, 1))  // Lambda is clearer here
    .collect(Collectors.toList());

// ✅ Better balance
data.stream()
    .map(String::trim)
    .filter(s -> !s.isEmpty())  // Lambda can be clearer
    .map(s -> s.toLowerCase().substring(0, 1))
    .collect(Collectors.toList());
```

## Summary

**Method References** are:
- **Shortcuts for lambdas** that only call existing methods
- **More concise and readable** than equivalent lambdas
- **Four types**: Static, Instance (particular object), Instance (arbitrary object), Constructor
- **Use the `::` operator** (double colon)

**Quick Reference:**
1. **Static Method**: `ClassName::staticMethod`
2. **Instance Method (particular)**: `object::instanceMethod`
3. **Instance Method (arbitrary)**: `ClassName::instanceMethod`
4. **Constructor**: `ClassName::new`

**When to use:**
- Use method references when the lambda **only calls one method**
- Use lambdas when you need **multiple operations** or **parameter transformation**

---

**Next Topics to Learn:**
- Streams API
- Optional Class
- Default and Static Methods in Interfaces
