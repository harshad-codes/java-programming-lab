# Java Programming Lab

A collection of Java lab programs, assignments and mini-exercises written during my Java Programming course at **MIT Chennai (Anna University)**, covering core Java through OOP, collections, JDBC and a basic Spring Boot app.

**Author:** Harshadraam D
**Language:** Java

## Contents

| Folder | Topic |
|---|---|
| `week1` | Java basics, input and conditions |
| `week2` | Data types, type casting, overflow, pattern printing (pyramids, Floyd's triangle) |
| `week3` | Classes and objects |
| `week4` | Constructors and object-oriented basics |
| `week5` | Inheritance and polymorphism (Employee payroll) |
| `week6` | Abstract classes and inheritance (Hotel room booking) |
| `week6.5`, `EX8` | `Object` class: `equals()`, `hashCode()`, string comparison, reference copy |
| `week7` | Packages, interfaces and policy-based design (Fare management) |
| `week8` | Validation and attendance programs |
| `week9` | Custom exceptions (Rainwater trapping) |
| `week10` | JDBC with MySQL (Employee payroll) |
| `week11` | File handling: copy, analyse and process text files |
| `week12` | Inner classes (Employee management) |
| `week13` | Spring Boot demo application |
| `week14` | Collections: HashMap, HashSet, Hashtable, TreeMap, TreeSet, List |
| `threads` | Multithreading |
| `CA1` | Continuous Assessment: Hospital system, online shopping app |
| `assignment` | Operators |
| `endsem` | End-semester programs |

## How to run

Make sure the JDK is installed:

```bash
java -version
```

Compile and run any program:

```bash
cd week5
javac *.java
java Main
```

For programs inside packages (for example `week7`), compile and run from the folder containing the package directories:

```bash
cd week7
javac app/Main.java
java app.Main
```

## Special setup

- **JDBC (`week10`)**: needs a local MySQL server with a database named `employee_db`, plus the MySQL Connector/J jar on the classpath:
  ```bash
  javac -cp ".;mysql-connector-j.jar" EmployeePayroll.java
  java -cp ".;mysql-connector-j.jar" EmployeePayroll
  ```
  Update the database username and password in the source to match your own setup. On Linux or macOS, use `:` instead of `;` in the classpath.
- **Spring Boot (`week13`)**: requires JDK 17 or later.
  ```bash
  cd week13/demo/demo
  ./mvnw spring-boot:run
  ```

## Concepts covered

Variables and data types · Control flow · Arrays and strings · Classes and objects · Inheritance · Polymorphism · Abstract classes and interfaces · Packages · Exception handling · Inner classes · File I/O · Multithreading · Collections framework · JDBC · Spring Boot basics

## Notes

Compiled `.class` files, IDE settings and build output are excluded using `.gitignore`.