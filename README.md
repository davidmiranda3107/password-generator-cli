# Password Generator CLI (Java)

A simple and secure Command-Line Password Generator built in Java.  
Features configurable rules, validation, clipboard copy, and unit tests.

## Features

- Generate passwords with configurable length and character classes:
    - Uppercase letters, lowercase letters, digits, symbols
- Password validation with rule checks:
    - Minimum length (configurable)
    - Uppercase, lowercase, digit, symbol presence
    - Common-password detection and repeated-substring detection
- Auto-copy generated password to system clipboard (if environment supports it)
- Unit tests with JUnit 5

## Project Structure
```md
src/main/java/com/david/passwordgen/
├── Main.java
├── PasswordGenerator.java
└── PasswordValidator.java

src/test/java/com/david/test/
├── PasswordGeneratorTest.java
└── PasswordValidatorTest.java
```

## How to Run

Requirements:
- Java 21+ (or your installed JDK)
- Maven (optional)
- IntelliJ IDEA or any Java IDE

Build & run:

```md
mvn clean test
mvn exec:java -Dexec.mainClass="com.david.passwordgen.Main"
```
Or run Main.java from your IDE.

## Dependencies

JUnit is used for testing:

```mvn
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.0</version>
    <scope>test</scope>
</dependency>
```

## Next Improvements (Optional / Roadmap)

- Allow saving generator presets to config file
- Add entropy estimation and strength score
- Add option to exclude ambiguous characters (like l, 1, I, O, 0)
- Add a small GUI with JavaFX
- Add more comprehensive common-password list or use external data

## Purpose
This project is part of a personal portfolio to strengthen programming fundamentals in Java and develop real, practical applications.
