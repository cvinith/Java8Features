# Streams API in Java 8

## What is a Stream?

A **Stream** is a sequence of elements that supports various methods to perform operations on those elements. Think of it as a **pipeline** that processes data.

### Simple Analogy:
Imagine a factory assembly line:
- **Raw materials** (source data) enter at one end
- They go through **various stations** (intermediate operations like filter, map)
- **Final product** comes out at the other end (terminal operation like collect)

### Important: Stream is NOT a Data Structure!
- A Stream doesn't store data
- It **processes data** from a source (collections, arrays, I/O channels)
- Operations on streams don't modify the original data source

## Why Use Streams?

### Before Java 8 (Imperative Style):
```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");
List<String> result = new ArrayList<>();

// Get names starting with "C", convert to uppercase, and sort
for (String name : names) {
    if (name.startsWith("C")) {
        result.add(name.toUpperCase());
    }
}
Collections.sort(result);

System.out.println(result);  // [CHARLIE]
```

### With Java 8 Streams (Declarative Style):
```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

List<String> result = names.stream()
    .filter(name -> name.startsWith("C"))
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());

System.out.println(result);  // [CHARLIE]
```

**Benefits:**
- ✅ More **readable** - focus on WHAT, not HOW
- ✅ More **concise** - less boilerplate code
- ✅ **Parallel processing** support
- ✅ **Lazy evaluation** - operations are executed only when needed
- ✅ **Functional programming** style

## Stream Operations Flow

```
Source → Intermediate Operations → Terminal Operation → Result
         (filter, map, sorted)     (collect, forEach)
```

### Example:
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

int sum = numbers.stream()              // Source
         .filter(n -> n % 2 == 0)       // Intermediate: keep even numbers
         .map(n -> n * n)               // Intermediate: square each number
         .limit(3)                      // Intermediate: take first 3
         .reduce(0, Integer::sum);      // Terminal: sum them up

System.out.println(sum);  // 56 (4 + 16 + 36)
```

## Creating Streams

### 1. From Collections
```java
List<String> list = Arrays.asList("a", "b", "c");
Stream<String> stream1 = list.stream();

Set<String> set = new HashSet<>(Arrays.asList("x", "y", "z"));
Stream<String> stream2 = set.stream();

Map<String, Integer> map = new HashMap<>();
Stream<String> keyStream = map.keySet().stream();
Stream<Integer> valueStream = map.values().stream();
Stream<Map.Entry<String, Integer>> entryStream = map.entrySet().stream();
```

### 2. From Arrays
```java
String[] array = {"A", "B", "C"};
Stream<String> stream1 = Arrays.stream(array);
Stream<String> stream2 = Stream.of(array);

int[] numbers = {1, 2, 3, 4, 5};
IntStream intStream = Arrays.stream(numbers);
```

### 3. Using Stream.of()
```java
Stream<String> stream1 = Stream.of("a", "b", "c");
Stream<Integer> stream2 = Stream.of(1, 2, 3, 4, 5);
Stream<String> emptyStream = Stream.empty();
```

### 4. Using Stream.builder()
```java
Stream<String> stream = Stream.<String>builder()
    .add("a")
    .add("b")
    .add("c")
    .build();
```

### 5. Using Stream.generate() (Infinite Stream)
```java
// Generate infinite stream of random numbers
Stream<Double> randomStream = Stream.generate(Math::random);

// Take only first 5
randomStream.limit(5).forEach(System.out::println);

// Generate infinite stream of same value
Stream<String> constantStream = Stream.generate(() -> "Hello");
```

### 6. Using Stream.iterate() (Infinite Stream)
```java
// Generate infinite sequence: 0, 1, 2, 3, 4...
Stream<Integer> numbers = Stream.iterate(0, n -> n + 1);
numbers.limit(10).forEach(System.out::println);

// Generate even numbers: 0, 2, 4, 6...
Stream<Integer> evenNumbers = Stream.iterate(0, n -> n + 2);
evenNumbers.limit(5).forEach(System.out::println);

// Fibonacci sequence
Stream.iterate(new int[]{0, 1}, arr -> new int[]{arr[1], arr[0] + arr[1]})
      .limit(10)
      .map(arr -> arr[0])
      .forEach(System.out::println);
```

### 7. From Files
```java
try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {
    lines.forEach(System.out::println);
} catch (IOException e) {
    e.printStackTrace();
}
```

### 8. Parallel Streams
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Sequential stream (default)
Stream<Integer> sequentialStream = numbers.stream();

// Parallel stream (uses multiple threads)
Stream<Integer> parallelStream = numbers.parallelStream();
```

## Intermediate Operations

Intermediate operations return a **new Stream** and are **lazy** (not executed until terminal operation is called).

### 1. filter() - Keep elements that match a condition

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Keep only even numbers
List<Integer> evenNumbers = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
// Result: [2, 4, 6, 8, 10]

// Multiple filters
List<Integer> result = numbers.stream()
    .filter(n -> n > 3)
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
// Result: [4, 6, 8, 10]
```

### 2. map() - Transform each element

```java
List<String> names = Arrays.asList("alice", "bob", "charlie");

// Convert to uppercase
List<String> upperNames = names.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());
// Result: [ALICE, BOB, CHARLIE]

// Get string lengths
List<Integer> lengths = names.stream()
    .map(String::length)
    .collect(Collectors.toList());
// Result: [5, 3, 7]

// Transform objects
class Person {
    String name;
    int age;
    // constructor, getters...
}

List<Person> people = Arrays.asList(
    new Person("Alice", 25),
    new Person("Bob", 30)
);

List<String> names = people.stream()
    .map(Person::getName)
    .collect(Collectors.toList());
```

### 3. flatMap() - Flatten nested structures

```java
// Example 1: List of lists
List<List<Integer>> nestedList = Arrays.asList(
    Arrays.asList(1, 2),
    Arrays.asList(3, 4),
    Arrays.asList(5, 6)
);

List<Integer> flatList = nestedList.stream()
    .flatMap(List::stream)
    .collect(Collectors.toList());
// Result: [1, 2, 3, 4, 5, 6]

// Example 2: Split strings into words
List<String> sentences = Arrays.asList(
    "Hello World",
    "Java Streams",
    "Are Awesome"
);

List<String> words = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
    .collect(Collectors.toList());
// Result: [Hello, World, Java, Streams, Are, Awesome]

// Example 3: Get all phone numbers from all persons
class Person {
    String name;
    List<String> phoneNumbers;
    // constructor, getters...
}

List<Person> people = Arrays.asList(
    new Person("Alice", Arrays.asList("123", "456")),
    new Person("Bob", Arrays.asList("789"))
);

List<String> allPhones = people.stream()
    .flatMap(person -> person.getPhoneNumbers().stream())
    .collect(Collectors.toList());
// Result: [123, 456, 789]
```

### 4. distinct() - Remove duplicates

```java
List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);

List<Integer> unique = numbers.stream()
    .distinct()
    .collect(Collectors.toList());
// Result: [1, 2, 3, 4]

List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana");
List<String> uniqueWords = words.stream()
    .distinct()
    .collect(Collectors.toList());
// Result: [apple, banana, cherry]
```

### 5. sorted() - Sort elements

```java
List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);

// Natural order (ascending)
List<Integer> sorted = numbers.stream()
    .sorted()
    .collect(Collectors.toList());
// Result: [1, 2, 3, 5, 8, 9]

// Reverse order (descending)
List<Integer> reverseSorted = numbers.stream()
    .sorted(Comparator.reverseOrder())
    .collect(Collectors.toList());
// Result: [9, 8, 5, 3, 2, 1]

// Custom comparator
List<String> names = Arrays.asList("Charlie", "Alice", "Bob");
List<String> sortedNames = names.stream()
    .sorted(Comparator.comparing(String::length))
    .collect(Collectors.toList());
// Result: [Bob, Alice, Charlie]

// Sort objects
class Person {
    String name;
    int age;
    // constructor, getters...
}

List<Person> people = Arrays.asList(
    new Person("Charlie", 30),
    new Person("Alice", 25),
    new Person("Bob", 35)
);

// Sort by age
List<Person> sortedByAge = people.stream()
    .sorted(Comparator.comparingInt(Person::getAge))
    .collect(Collectors.toList());

// Sort by name then age
List<Person> sorted = people.stream()
    .sorted(Comparator.comparing(Person::getName)
                      .thenComparingInt(Person::getAge))
    .collect(Collectors.toList());
```

### 6. peek() - Perform action without changing stream

```java
// Useful for debugging
List<Integer> result = numbers.stream()
    .peek(n -> System.out.println("Original: " + n))
    .filter(n -> n % 2 == 0)
    .peek(n -> System.out.println("After filter: " + n))
    .map(n -> n * 2)
    .peek(n -> System.out.println("After map: " + n))
    .collect(Collectors.toList());
```

### 7. limit() - Take first N elements

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

List<Integer> first5 = numbers.stream()
    .limit(5)
    .collect(Collectors.toList());
// Result: [1, 2, 3, 4, 5]

// Useful with infinite streams
Stream.iterate(1, n -> n + 1)
      .limit(10)
      .forEach(System.out::println);  // Print 1 to 10
```

### 8. skip() - Skip first N elements

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

List<Integer> afterSkip = numbers.stream()
    .skip(5)
    .collect(Collectors.toList());
// Result: [6, 7, 8, 9, 10]

// Pagination: skip 10, take 5
List<Integer> page = numbers.stream()
    .skip(10)
    .limit(5)
    .collect(Collectors.toList());
```

## Terminal Operations

Terminal operations **produce a result** or side-effect and **trigger the execution** of the stream pipeline.

### 1. forEach() - Perform action on each element

```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

names.stream().forEach(System.out::println);

names.stream().forEach(name -> {
    System.out.println("Hello, " + name);
});

// forEachOrdered - maintains order in parallel streams
names.parallelStream().forEachOrdered(System.out::println);
```

### 2. collect() - Collect elements into a collection

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// To List
List<Integer> list = numbers.stream().collect(Collectors.toList());

// To Set
Set<Integer> set = numbers.stream().collect(Collectors.toSet());

// To specific collection
ArrayList<Integer> arrayList = numbers.stream()
    .collect(Collectors.toCollection(ArrayList::new));

// To Map
class Person {
    String name;
    int age;
    // constructor, getters...
}

List<Person> people = Arrays.asList(
    new Person("Alice", 25),
    new Person("Bob", 30)
);

Map<String, Integer> nameToAge = people.stream()
    .collect(Collectors.toMap(Person::getName, Person::getAge));

// Joining strings
List<String> words = Arrays.asList("Hello", "World", "Java");
String joined = words.stream().collect(Collectors.joining());
// Result: "HelloWorldJava"

String joinedWithDelimiter = words.stream().collect(Collectors.joining(", "));
// Result: "Hello, World, Java"

String joinedWithPrefixSuffix = words.stream()
    .collect(Collectors.joining(", ", "[", "]"));
// Result: "[Hello, World, Java]"
```

### 3. reduce() - Reduce stream to a single value

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Sum
int sum = numbers.stream()
    .reduce(0, (a, b) -> a + b);
// Result: 15

int sum2 = numbers.stream()
    .reduce(0, Integer::sum);

// Product
int product = numbers.stream()
    .reduce(1, (a, b) -> a * b);
// Result: 120

// Max
Optional<Integer> max = numbers.stream()
    .reduce((a, b) -> a > b ? a : b);

Optional<Integer> max2 = numbers.stream()
    .reduce(Integer::max);

// Min
Optional<Integer> min = numbers.stream()
    .reduce(Integer::min);

// Concatenate strings
List<String> words = Arrays.asList("Hello", "World", "Java");
String concatenated = words.stream()
    .reduce("", (s1, s2) -> s1 + s2);
// Result: "HelloWorldJava"
```

### 4. count() - Count elements

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

long count = numbers.stream().count();
// Result: 5

long evenCount = numbers.stream()
    .filter(n -> n % 2 == 0)
    .count();
// Result: 2
```

### 5. findFirst() - Get first element

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

Optional<Integer> first = numbers.stream()
    .filter(n -> n > 3)
    .findFirst();
// Result: Optional[4]

if (first.isPresent()) {
    System.out.println(first.get());
}

// Or use orElse
int value = first.orElse(-1);
```

### 6. findAny() - Get any element

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// In sequential stream, usually returns first
Optional<Integer> any = numbers.stream()
    .filter(n -> n > 3)
    .findAny();

// In parallel stream, can return any matching element
Optional<Integer> anyParallel = numbers.parallelStream()
    .filter(n -> n > 3)
    .findAny();
```

### 7. anyMatch() - Check if any element matches

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

boolean hasEven = numbers.stream()
    .anyMatch(n -> n % 2 == 0);
// Result: true

boolean hasNegative = numbers.stream()
    .anyMatch(n -> n < 0);
// Result: false
```

### 8. allMatch() - Check if all elements match

```java
List<Integer> numbers = Arrays.asList(2, 4, 6, 8);

boolean allEven = numbers.stream()
    .allMatch(n -> n % 2 == 0);
// Result: true

boolean allPositive = numbers.stream()
    .allMatch(n -> n > 0);
// Result: true
```

### 9. noneMatch() - Check if no elements match

```java
List<Integer> numbers = Arrays.asList(1, 3, 5, 7);

boolean noEven = numbers.stream()
    .noneMatch(n -> n % 2 == 0);
// Result: true

boolean noNegative = numbers.stream()
    .noneMatch(n -> n < 0);
// Result: true
```

### 10. min() and max() - Find minimum and maximum

```java
List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);

Optional<Integer> min = numbers.stream()
    .min(Integer::compare);
// Result: Optional[1]

Optional<Integer> max = numbers.stream()
    .max(Integer::compare);
// Result: Optional[9]

// With custom objects
class Person {
    String name;
    int age;
    // constructor, getters...
}

List<Person> people = Arrays.asList(
    new Person("Alice", 25),
    new Person("Bob", 30),
    new Person("Charlie", 20)
);

Optional<Person> youngest = people.stream()
    .min(Comparator.comparingInt(Person::getAge));
// Result: Charlie (age 20)

Optional<Person> oldest = people.stream()
    .max(Comparator.comparingInt(Person::getAge));
// Result: Bob (age 30)
```

### 11. toArray() - Convert to array

```java
List<String> list = Arrays.asList("a", "b", "c");

Object[] array1 = list.stream().toArray();

String[] array2 = list.stream().toArray(String[]::new);

Integer[] numbers = list.stream()
    .map(String::length)
    .toArray(Integer[]::new);
```

## Real-World Examples

### Example 1: Employee Data Processing

```java
class Employee {
    private String name;
    private String department;
    private double salary;
    private int age;
    
    // Constructor, getters, toString...
}

List<Employee> employees = Arrays.asList(
    new Employee("Alice", "IT", 75000, 28),
    new Employee("Bob", "HR", 55000, 35),
    new Employee("Charlie", "IT", 85000, 30),
    new Employee("David", "Finance", 65000, 45),
    new Employee("Eve", "IT", 70000, 26)
);

// 1. Get all IT department employees with salary > 70000
List<Employee> itHighSalary = employees.stream()
    .filter(e -> e.getDepartment().equals("IT"))
    .filter(e -> e.getSalary() > 70000)
    .collect(Collectors.toList());

// 2. Average salary by department
Map<String, Double> avgSalaryByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingDouble(Employee::getSalary)
    ));

// 3. Highest paid employee
Optional<Employee> highestPaid = employees.stream()
    .max(Comparator.comparingDouble(Employee::getSalary));

// 4. Names of all employees, sorted
List<String> sortedNames = employees.stream()
    .map(Employee::getName)
    .sorted()
    .collect(Collectors.toList());

// 5. Total salary expense
double totalSalary = employees.stream()
    .mapToDouble(Employee::getSalary)
    .sum();

// 6. Group employees by age range
Map<String, List<Employee>> byAgeGroup = employees.stream()
    .collect(Collectors.groupingBy(e -> {
        if (e.getAge() < 30) return "Young";
        else if (e.getAge() < 40) return "Middle";
        else return "Senior";
    }));
```

### Example 2: String Processing

```java
List<String> sentences = Arrays.asList(
    "Java Streams are powerful",
    "Functional programming is fun",
    "Java 8 features rock"
);

// 1. Get all unique words
Set<String> allWords = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
    .map(String::toLowerCase)
    .collect(Collectors.toSet());

// 2. Count words starting with specific letter
long count = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
    .filter(word -> word.toLowerCase().startsWith("f"))
    .count();

// 3. Longest word
Optional<String> longestWord = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
    .max(Comparator.comparingInt(String::length));

// 4. Create a summary
String summary = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
    .distinct()
    .sorted()
    .collect(Collectors.joining(", ", "Words: [", "]"));
```

### Example 3: Number Statistics

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Using IntStream for better performance
IntSummaryStatistics stats = numbers.stream()
    .mapToInt(Integer::intValue)
    .summaryStatistics();

System.out.println("Count: " + stats.getCount());
System.out.println("Sum: " + stats.getSum());
System.out.println("Min: " + stats.getMin());
System.out.println("Max: " + stats.getMax());
System.out.println("Average: " + stats.getAverage());
```

## Parallel Streams

Parallel streams use **multiple threads** to process data concurrently.

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

// Sequential stream
long count1 = numbers.stream()
    .filter(n -> n % 2 == 0)
    .count();

// Parallel stream
long count2 = numbers.parallelStream()
    .filter(n -> n % 2 == 0)
    .count();

// Convert sequential to parallel
Stream<Integer> parallelStream = numbers.stream().parallel();

// Convert parallel to sequential
Stream<Integer> sequentialStream = numbers.parallelStream().sequential();
```

### When to Use Parallel Streams:
✅ Large datasets
✅ CPU-intensive operations
✅ Independent operations (no shared state)

### When NOT to Use Parallel Streams:
❌ Small datasets (overhead > benefit)
❌ I/O operations
❌ Operations with side effects
❌ When order matters

## Best Practices

### 1. Don't Reuse Streams
```java
// ❌ Wrong - can't reuse stream
Stream<String> stream = list.stream();
stream.forEach(System.out::println);
stream.forEach(System.out::println);  // ERROR!

// ✅ Correct - create new stream
list.stream().forEach(System.out::println);
list.stream().forEach(System.out::println);
```

### 2. Avoid Modifying Source While Streaming
```java
// ❌ Wrong - modifying source during stream
List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
numbers.stream().forEach(n -> numbers.add(n + 10));  // ConcurrentModificationException

// ✅ Correct - create new collection
List<Integer> newNumbers = numbers.stream()
    .map(n -> n + 10)
    .collect(Collectors.toList());
```

### 3. Use Appropriate Terminal Operations
```java
// ❌ Less efficient
boolean hasEven = list.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList())
    .size() > 0;

// ✅ More efficient
boolean hasEven = list.stream()
    .anyMatch(n -> n % 2 == 0);
```

### 4. Be Careful with Parallel Streams
```java
// ❌ Wrong - shared mutable state
List<Integer> results = new ArrayList<>();  // Not thread-safe!
list.parallelStream().forEach(results::add);

// ✅ Correct - use collect
List<Integer> results = list.parallelStream()
    .collect(Collectors.toList());
```

## Summary

**Streams API** provides:
- **Declarative programming** style
- **Functional operations** on collections
- **Lazy evaluation** for efficiency
- **Parallel processing** capabilities
- **Clean and readable code**

**Key Concepts:**
- **Source** → **Intermediate Operations** → **Terminal Operation**
- Intermediate operations are **lazy**
- Terminal operations **trigger execution**
- Streams are **not reusable**

---

**Next Topics to Learn:**
- Optional Class
- Collectors (Advanced)
- Parallel Streams (Deep Dive)
