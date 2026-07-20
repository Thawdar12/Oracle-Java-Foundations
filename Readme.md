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

*To be updated.*
