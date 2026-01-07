# Optional Class in Java 8

## What is Optional?

**Optional** is a container object that may or may not contain a non-null value. It's a way to represent the **presence or absence** of a value without using `null`.

### Simple Analogy:
Think of Optional as a **box** that:
- Might contain something (a value)
- Might be empty (no value)
- But the box itself is never null!

### The Problem with null

Before Java 8:
```java
public String getUserEmail(int userId) {
    User user = database.getUser(userId);
    if (user != null) {
        String email = user.getEmail();
        if (email != null) {
            return email.toLowerCase();
        }
    }
    return "default@email.com";
}
```

**Problems:**
- ❌ Lots of null checks
- ❌ Easy to forget null checks → `NullPointerException`
- ❌ Code becomes messy and hard to read

With Optional:
```java
public String getUserEmail(int userId) {
    return database.getUser(userId)
        .map(User::getEmail)
        .map(String::toLowerCase)
        .orElse("default@email.com");
}
```

**Benefits:**
- ✅ Clear intent - value might be absent
- ✅ No null checks needed
- ✅ Cleaner, more functional code
- ✅ Compiler helps catch potential issues

## Creating Optional Objects

### 1. Optional.empty() - Empty Optional
```java
Optional<String> empty = Optional.empty();
System.out.println(empty.isPresent());  // false
```

### 2. Optional.of() - Non-null value
```java
String name = "John";
Optional<String> optName = Optional.of(name);
System.out.println(optName.isPresent());  // true

// ❌ Throws NullPointerException if value is null
Optional<String> optNull = Optional.of(null);  // ERROR!
```

### 3. Optional.ofNullable() - Value that might be null
```java
String name = getName();  // might return null
Optional<String> optName = Optional.ofNullable(name);

// Safe - creates empty Optional if null
Optional<String> opt1 = Optional.ofNullable(null);  // empty Optional
Optional<String> opt2 = Optional.ofNullable("Value");  // Optional with value
```

**Which one to use?**
- Use `Optional.of()` when you're **sure** the value is not null
- Use `Optional.ofNullable()` when the value **might be null**
- Use `Optional.empty()` to create an explicitly empty Optional

## Checking if Value is Present

### 1. isPresent() - Returns boolean
```java
Optional<String> opt = Optional.of("Hello");

if (opt.isPresent()) {
    System.out.println("Value is present: " + opt.get());
}

// Example with method
public void processUser(Optional<User> optUser) {
    if (optUser.isPresent()) {
        User user = optUser.get();
        System.out.println("Processing user: " + user.getName());
    } else {
        System.out.println("No user to process");
    }
}
```

### 2. isEmpty() - Returns boolean (Java 11+)
```java
Optional<String> opt = Optional.empty();

if (opt.isEmpty()) {
    System.out.println("No value present");
}
```

## Getting the Value

### 1. get() - Get value (throws exception if empty)
```java
Optional<String> opt = Optional.of("Hello");
String value = opt.get();  // "Hello"

Optional<String> empty = Optional.empty();
String value2 = empty.get();  // ❌ Throws NoSuchElementException!
```

**⚠️ Warning:** Only use `get()` if you're absolutely sure the value is present!

### 2. orElse() - Get value or default
```java
Optional<String> opt1 = Optional.of("Hello");
String value1 = opt1.orElse("Default");  // "Hello"

Optional<String> opt2 = Optional.empty();
String value2 = opt2.orElse("Default");  // "Default"

// Example: Get user name or "Guest"
String userName = getUserById(userId)
    .map(User::getName)
    .orElse("Guest");
```

### 3. orElseGet() - Get value or compute default
```java
Optional<String> opt = Optional.empty();

// orElse - default value is ALWAYS computed
String value1 = opt.orElse(generateDefaultValue());  // Called even if value present

// orElseGet - default value computed ONLY if needed
String value2 = opt.orElseGet(() -> generateDefaultValue());  // Called only if empty

// Example: Expensive operation
String config = getConfiguration()
    .orElseGet(() -> loadDefaultConfiguration());  // Load only if needed
```

**Difference between orElse() and orElseGet():**
```java
public String expensiveOperation() {
    System.out.println("Computing expensive value...");
    return "Default";
}

Optional<String> opt = Optional.of("Value");

// orElse - ALWAYS calls expensiveOperation()
String v1 = opt.orElse(expensiveOperation());
// Output: "Computing expensive value..."
// Result: "Value"

// orElseGet - Only calls if empty
String v2 = opt.orElseGet(() -> expensiveOperation());
// No output
// Result: "Value"
```

### 4. orElseThrow() - Get value or throw exception
```java
Optional<String> opt1 = Optional.of("Hello");
String value1 = opt1.orElseThrow();  // "Hello"

Optional<String> opt2 = Optional.empty();
String value2 = opt2.orElseThrow();  // ❌ Throws NoSuchElementException

// With custom exception
User user = getUserById(userId)
    .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));

// With custom exception (Java 10+)
String email = getEmail()
    .orElseThrow(() -> new IllegalStateException("Email is required"));
```

## Transforming Values

### 1. map() - Transform the value if present
```java
Optional<String> name = Optional.of("john");

// Convert to uppercase
Optional<String> upperName = name.map(String::toUpperCase);
System.out.println(upperName.get());  // "JOHN"

// Get string length
Optional<Integer> length = name.map(String::length);
System.out.println(length.get());  // 4

// Chain multiple transformations
Optional<String> result = Optional.of("  hello  ")
    .map(String::trim)
    .map(String::toUpperCase);
System.out.println(result.get());  // "HELLO"

// Example with objects
class Person {
    private String name;
    private Address address;
    // getters...
}

class Address {
    private String city;
    // getters...
}

Optional<Person> optPerson = Optional.of(new Person());

// Get city name if person exists
Optional<String> city = optPerson
    .map(Person::getAddress)      // Optional<Address> (might be null!)
    .map(Address::getCity);       // Won't work properly if address is null
```

### 2. flatMap() - Transform and flatten
```java
// Problem: map returns Optional<Optional<T>>
class Person {
    public Optional<Address> getAddress() {
        return Optional.ofNullable(address);
    }
}

class Address {
    public Optional<String> getCity() {
        return Optional.ofNullable(city);
    }
}

Optional<Person> optPerson = Optional.of(new Person());

// ❌ Using map - returns Optional<Optional<String>>
Optional<Optional<String>> nestedCity = optPerson
    .map(Person::getAddress);  // Optional<Optional<Address>>

// ✅ Using flatMap - returns Optional<String>
Optional<String> city = optPerson
    .flatMap(Person::getAddress)  // Optional<Address>
    .flatMap(Address::getCity);   // Optional<String>

System.out.println(city.orElse("Unknown"));

// Example: Database query
public Optional<User> findUserById(int id) {
    // Returns Optional<User>
    return Optional.ofNullable(database.getUser(id));
}

public Optional<String> getUserEmail(int id) {
    return findUserById(id)
        .flatMap(user -> Optional.ofNullable(user.getEmail()));
}
```

**map() vs flatMap():**
- Use `map()` when transformation returns a regular value
- Use `flatMap()` when transformation returns an Optional

```java
// map - returns Optional<Integer>
Optional<String> str = Optional.of("123");
Optional<Integer> num = str.map(Integer::parseInt);

// flatMap - when method returns Optional
Optional<String> str = Optional.of("123");
Optional<Integer> num = str.flatMap(s -> Optional.of(Integer.parseInt(s)));
```

## Filtering Values

### filter() - Keep value only if it matches condition
```java
Optional<Integer> number = Optional.of(42);

// Keep only if even
Optional<Integer> evenNumber = number.filter(n -> n % 2 == 0);
System.out.println(evenNumber.isPresent());  // true

// Keep only if greater than 50
Optional<Integer> bigNumber = number.filter(n -> n > 50);
System.out.println(bigNumber.isPresent());  // false

// Example: Validate email
Optional<String> email = Optional.of("user@example.com");

Optional<String> validEmail = email
    .filter(e -> e.contains("@"))
    .filter(e -> e.contains("."));

// Example: Filter user by age
Optional<User> user = getUser(userId);

Optional<User> adult = user
    .filter(u -> u.getAge() >= 18);

if (adult.isPresent()) {
    System.out.println("User is an adult");
} else {
    System.out.println("User is a minor or not found");
}
```

## Performing Actions

### 1. ifPresent() - Perform action if value is present
```java
Optional<String> name = Optional.of("John");

// Old way
if (name.isPresent()) {
    System.out.println(name.get());
}

// Better way
name.ifPresent(value -> System.out.println(value));

// With method reference
name.ifPresent(System.out::println);

// Example: Send email if user exists
getUserByEmail(email)
    .ifPresent(user -> emailService.sendWelcomeEmail(user));

// Example: Update database if value present
getUpdatedValue()
    .ifPresent(value -> database.update(value));
```

### 2. ifPresentOrElse() - Perform action or else (Java 9+)
```java
Optional<String> name = Optional.of("John");

name.ifPresentOrElse(
    value -> System.out.println("Found: " + value),
    () -> System.out.println("Not found")
);

// Example: Process user or create default
getUser(userId).ifPresentOrElse(
    user -> processUser(user),
    () -> createDefaultUser()
);
```

## Real-World Examples

### Example 1: Safe Navigation
```java
// Without Optional - NullPointerException risk
public String getCityName(Person person) {
    if (person != null) {
        Address address = person.getAddress();
        if (address != null) {
            City city = address.getCity();
            if (city != null) {
                return city.getName();
            }
        }
    }
    return "Unknown";
}

// With Optional - clean and safe
public String getCityName(Optional<Person> person) {
    return person
        .flatMap(Person::getAddress)
        .flatMap(Address::getCity)
        .map(City::getName)
        .orElse("Unknown");
}
```

### Example 2: Repository Pattern
```java
public interface UserRepository {
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
}

public class UserService {
    private UserRepository repository;
    
    public String getUserDisplayName(Long userId) {
        return repository.findById(userId)
            .map(User::getName)
            .orElse("Anonymous");
    }
    
    public void updateUserEmail(Long userId, String newEmail) {
        repository.findById(userId)
            .ifPresent(user -> {
                user.setEmail(newEmail);
                repository.save(user);
            });
    }
    
    public User getUserOrThrow(Long userId) {
        return repository.findById(userId)
            .orElseThrow(() -> 
                new UserNotFoundException("User not found: " + userId));
    }
}
```

### Example 3: Configuration Management
```java
public class ConfigManager {
    private Map<String, String> config = new HashMap<>();
    
    public Optional<String> getProperty(String key) {
        return Optional.ofNullable(config.get(key));
    }
    
    public String getPropertyOrDefault(String key, String defaultValue) {
        return getProperty(key).orElse(defaultValue);
    }
    
    public int getIntProperty(String key, int defaultValue) {
        return getProperty(key)
            .map(Integer::parseInt)
            .orElse(defaultValue);
    }
    
    public boolean getBooleanProperty(String key) {
        return getProperty(key)
            .map(Boolean::parseBoolean)
            .orElse(false);
    }
}

// Usage
ConfigManager config = new ConfigManager();
String dbUrl = config.getPropertyOrDefault("db.url", "localhost:5432");
int maxConnections = config.getIntProperty("db.maxConnections", 10);
boolean enableCache = config.getBooleanProperty("cache.enabled");
```

### Example 4: REST API Response
```java
@RestController
public class UserController {
    private UserService userService;
    
    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/users/{id}/email")
    public ResponseEntity<String> getUserEmail(@PathVariable Long id) {
        return userService.findById(id)
            .map(User::getEmail)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}
```

### Example 5: Validation Chain
```java
public class UserValidator {
    public Optional<String> validateUser(User user) {
        return validateName(user)
            .or(() -> validateEmail(user))
            .or(() -> validateAge(user));
    }
    
    private Optional<String> validateName(User user) {
        return Optional.of(user.getName())
            .filter(name -> !name.isEmpty())
            .map(name -> null)  // No error
            .or(() -> Optional.of("Name is required"));
    }
    
    private Optional<String> validateEmail(User user) {
        return Optional.of(user.getEmail())
            .filter(email -> email.contains("@"))
            .map(email -> null)
            .or(() -> Optional.of("Invalid email"));
    }
    
    private Optional<String> validateAge(User user) {
        return Optional.of(user.getAge())
            .filter(age -> age >= 18)
            .map(age -> null)
            .or(() -> Optional.of("Must be 18 or older"));
    }
}
```

### Example 6: Data Processing Pipeline
```java
public class DataProcessor {
    public Optional<ProcessedData> processInput(String input) {
        return Optional.ofNullable(input)
            .filter(s -> !s.isEmpty())
            .map(String::trim)
            .map(String::toLowerCase)
            .filter(this::isValid)
            .map(this::transform)
            .flatMap(this::enrich);
    }
    
    private boolean isValid(String data) {
        return data.length() > 5;
    }
    
    private String transform(String data) {
        return data.toUpperCase();
    }
    
    private Optional<ProcessedData> enrich(String data) {
        return Optional.of(new ProcessedData(data));
    }
}
```

## Combining Optionals (Java 9+)

### or() - Provide alternative Optional
```java
Optional<String> opt1 = Optional.empty();
Optional<String> opt2 = Optional.of("Alternative");

Optional<String> result = opt1.or(() -> opt2);
System.out.println(result.get());  // "Alternative"

// Example: Try multiple sources
public Optional<User> findUser(String identifier) {
    return findByEmail(identifier)
        .or(() -> findByUsername(identifier))
        .or(() -> findByPhoneNumber(identifier));
}
```

### stream() - Convert Optional to Stream (Java 9+)
```java
Optional<String> opt = Optional.of("Hello");

// Convert to Stream
Stream<String> stream = opt.stream();
stream.forEach(System.out::println);  // Prints "Hello"

// Example: Filter and collect from multiple Optionals
List<Optional<String>> optionals = Arrays.asList(
    Optional.of("A"),
    Optional.empty(),
    Optional.of("B"),
    Optional.empty(),
    Optional.of("C")
);

List<String> values = optionals.stream()
    .flatMap(Optional::stream)
    .collect(Collectors.toList());
// Result: [A, B, C]
```

## Best Practices

### ✅ DO's

**1. Use Optional as return type**
```java
// ✅ Good - makes absence of value explicit
public Optional<User> findUserById(Long id) {
    return Optional.ofNullable(database.get(id));
}
```

**2. Use orElseGet for expensive defaults**
```java
// ✅ Good - computed only if needed
String value = optional.orElseGet(() -> computeExpensiveDefault());
```

**3. Chain operations for clarity**
```java
// ✅ Good - clear and functional
String result = getUser(id)
    .map(User::getAddress)
    .map(Address::getCity)
    .orElse("Unknown");
```

**4. Use ifPresent for side effects**
```java
// ✅ Good - clear intent
getUserById(id).ifPresent(user -> sendEmail(user));
```

### ❌ DON'Ts

**1. Don't use Optional for fields**
```java
// ❌ Bad - adds unnecessary complexity
public class User {
    private Optional<String> email;  // Don't do this!
}

// ✅ Good - use nullable field
public class User {
    private String email;  // Can be null
    
    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}
```

**2. Don't use Optional for method parameters**
```java
// ❌ Bad - caller has to wrap value
public void processUser(Optional<User> user) { }

// ✅ Good - method handles null
public void processUser(User user) {
    Optional.ofNullable(user).ifPresent(this::process);
}
```

**3. Don't use Optional for collections**
```java
// ❌ Bad - empty collection is better than empty Optional
public Optional<List<User>> getUsers() { }

// ✅ Good - return empty list
public List<User> getUsers() {
    return users != null ? users : Collections.emptyList();
}
```

**4. Don't call get() without checking**
```java
// ❌ Bad - might throw exception
String value = optional.get();

// ✅ Good - safe with default
String value = optional.orElse("default");

// ✅ Good - safe with check
if (optional.isPresent()) {
    String value = optional.get();
}
```

**5. Don't use isPresent() + get() instead of other methods**
```java
// ❌ Bad - verbose
if (optional.isPresent()) {
    String value = optional.get();
    System.out.println(value);
}

// ✅ Good - more idiomatic
optional.ifPresent(System.out::println);

// ❌ Bad
String value;
if (optional.isPresent()) {
    value = optional.get();
} else {
    value = "default";
}

// ✅ Good
String value = optional.orElse("default");
```

**6. Don't return null from methods returning Optional**
```java
// ❌ Very bad - defeats the purpose!
public Optional<User> findUser(Long id) {
    return null;  // Don't do this!
}

// ✅ Good - return empty Optional
public Optional<User> findUser(Long id) {
    return Optional.empty();
}
```

## Common Patterns

### Pattern 1: Default Value
```java
String name = getOptionalName().orElse("Unknown");
```

### Pattern 2: Throw Exception
```java
User user = findUser(id)
    .orElseThrow(() -> new UserNotFoundException());
```

### Pattern 3: Conditional Action
```java
findUser(id).ifPresent(this::processUser);
```

### Pattern 4: Transform and Default
```java
String upperName = getName()
    .map(String::toUpperCase)
    .orElse("UNKNOWN");
```

### Pattern 5: Filter and Process
```java
getUser(id)
    .filter(user -> user.isActive())
    .ifPresent(this::sendNotification);
```

### Pattern 6: Nested Optionals
```java
String city = getPerson()
    .flatMap(Person::getAddress)
    .flatMap(Address::getCity)
    .orElse("Unknown");
```

## Summary

**Optional** is:
- A **container** for values that might be absent
- A way to **avoid NullPointerException**
- Makes **absence explicit** in API
- Supports **functional programming** style

**Key Methods:**
- **Creating**: `of()`, `ofNullable()`, `empty()`
- **Checking**: `isPresent()`, `isEmpty()`
- **Getting**: `get()`, `orElse()`, `orElseGet()`, `orElseThrow()`
- **Transforming**: `map()`, `flatMap()`, `filter()`
- **Actions**: `ifPresent()`, `ifPresentOrElse()`

**Remember:**
- Use Optional for **return types**, not fields or parameters
- Don't call `get()` without checking
- Use `orElseGet()` for expensive defaults
- Chain operations for cleaner code

---

**Next Topics to Learn:**
- Date and Time API
- Default and Static Methods in Interfaces
- CompletableFuture
