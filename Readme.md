# Java Practice – Oracle Java Foundations

This repository contains my practice exercises and notes while studying the **Oracle Java Foundations** course.

## Environment Setup

### Install OpenJDK 21

```bash
sudo apt install openjdk-21-jdk
```

Verify the installation:

```bash
java -version
javac -version
```

## Compile and Run

Compile a Java source file:

```bash
javac FileName.java
```

Run the compiled program:

```bash
java FileName
```

> **Note:** Use the class name without the `.class` extension when running the program.

---

## Practice 0 – JShell

**File:** `p1.jsh`

Used **JShell** to execute Java code interactively without compiling a `.java` file.

```java
int x = 1;
int y = 1;
int z = x + y;
```

### Useful JShell Commands

| Command          | Description                                 |
| ---------------- | ------------------------------------------- |
| `/list`          | List all entered snippets.                  |
| `/save file.jsh` | Save the current session to a file.         |
| `/open file.jsh` | Load and execute a saved JShell script.     |
| `/vars`          | Display all variables.                      |
| `/methods`       | Display all defined methods.                |
| `/types`         | Display all defined classes and interfaces. |
| `/reset`         | Clear the current session.                  |
| `/exit`          | Exit JShell.                                |

## Practice 1 – Java Basics

### Topics Covered

* Introduction to Java
* Installing the Java Development Kit (JDK)
* Compiling Java programs using `javac`
* Running Java programs using `java`
* Understanding the structure of a Java program
* Writing a `public class`
* Using the `public static void main(String[] args)` entry point
* Passing and accessing command-line arguments using `args`

### Key Takeaways

* Every Java application starts execution from the `main()` method.
* Java source files (`.java`) are compiled into bytecode (`.class`) using `javac`.
* The Java Virtual Machine (JVM) executes the compiled `.class` files.
* Command-line arguments are available through the `String[] args` parameter.

---

## Practice 2

### Topics Covered
- Variables, Constants, and Data Types
- Java data types: `int`, `double`, `boolean`, `char`, `String`
- Data type casting
- Java as a **strongly typed** language
- Escape characters (`\n`, `\t`, `\"`, `\\`, etc.)
- Working with text values (`char` and `String`)
  - `char` stores a single character.
  - `String` stores a sequence of characters.
  - **String objects are immutable** (cannot be modified after creation).

### Type Classification

#### Primitive Types
- `int`, `double`, `char`, `boolean`
- Store the actual value.
- Built into Java.

#### Object Types
- `String`, `Scanner`, `ArrayList`, custom classes
- Store a reference to an object.
- Created from classes.
- Can have methods and fields.
- Can be `null`.

### Using JShell
- Practiced arithmetic expressions, `final` variables, and boolean values.
- Learned that JShell is more flexible than normal Java source files.
- Used `{}` to make JShell behave more like standard Java blocks.

---

## Practice 3

### String Practice in JShell
- Practiced creating and manipulating `String` objects.
- Explored common `String` methods:
  - `toUpperCase()`
  - `toLowerCase()`
  - `length()`
  - `charAt()`
  - `substring()`
- Practiced escape characters:
  - `\n` (new line)
  - `\t` (tab)
  - `\"` (double quote)
  - `\\` (backslash)
- Reinforced that **String objects are immutable**.

---

## Practice 4

### Arrays
- Declared arrays using the `new` keyword.
- Initialized arrays with specific values.
- Accessed array elements using indexes.
- Learned about `ArrayIndexOutOfBoundsException`.
- Used JShell to practice array operations.

---

## Practice 5

### Flow Control
- Practiced `if`/`else` statements.
- Used `while`, `do-while`, and `for` loops.
- Learned loop control statements: `break` and `continue`.
- Explored `switch` statements:
  - Traditional syntax: `case value:`
  - Enhanced syntax: `case value ->`
- Learned that `switch` expressions can assign values to variables.
- Used JShell to practice flow control constructs.

---

## Practice 6

### Methods, Classes, and Objects
- Learned how to define and call methods.
- Created classes and objects.
- Understood the relationship between classes and objects.
- Used JShell to practice methods, classes, and objects.

---

## Practice 7

### Classes and Objects
- Learned Java naming conventions for classes and objects.
- Created objects using the `new` keyword.
- Learned about the default constructor and object initialization.
- Accessed class fields and methods using the dot (`.`) operator.
- Understood the `null` reference.
- Used getters and setters to access private attributes (encapsulation).
- Avoided variable shadowing using the `this` keyword.
- Overloaded methods (same method name, different parameters).
- Used VScode instead of Jshell in this practice.

---

## Practice 8
- Design Encapsulation and Constructors
- Java code Aggregations


## Practice 9
- Use Class Context
- Using Class methods and variables

## Practice 10
- java Inheritance
- Extend the object class
- Reusing code through inheritance

## Practice 11
- Error Handling
- Handle Exceptions
- Throw Exceptions
